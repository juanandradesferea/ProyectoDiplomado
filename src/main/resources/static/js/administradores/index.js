
let columnsAdministradores = [
    {"searchable":false, "orderable":false, "data":"id","render" : (data, type, row)=>{
            return `<p class="celda mb-0 text-center">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"nombre","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"apellidoPaterno","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"apellidoMaterno","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data == null  ? "-" : data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"correoElectronico","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"rol","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"especialidad","render" : (data, type, row)=>{
            return `<p class="celda mb-0">${data == null ? "-" : data}</p>`
        }}, // INDEX 0
    {"searchable":false, "orderable":false,"render" : (data, type, row)=>{
            return `  <a href="/administradores/detalleAdministrador/${row["id"]}" >
                      <img class="icon-datatable" src="/icons/boton-detalle.png">
                  </a>`
        }}, // INDEX 1
    { "searchable": false, "data": "habilitado", "render" :(data,type,row) =>{
            var checked = data != false ? 'checked' : ''
            return `
                <div class="celda">
                    <label class="switch mb-0">
                        <input type="checkbox" ${checked}  > 
                        <span class="slider round " id="slider_${row["id"]}" data-idElement="${row["id"]}" @click="showEnableModal" ></span>
                    </label>
                </div>
                    `
        }
    }, // INDEX 19
    {"searchable":false, "orderable":false,  "render" : (data, type, row)=>{
            return `  <a href="javascript:void(0);" id="delete_${row["id"]}" data-idElement="${row["id"]}" @click="showDeleteModal">
                      <img class="icon-datatable" src="/icons/boton-borrar.png" data-idElement="${row["id"]}">
                  </a>`
        }},// INDEX 1
];

let tablaAdministradores  = initServerSideDatatableWithData("#administradoresTable", columnsAdministradores, "/api/portalweb/administradores/", []);


const indexData = () => {
    return {
        textBtn: "Agregar administrador",
        init() {
            console.log("inicializado alpine")
            if(sessionStorage.getItem("createAdministrador")){
                showSuccessToast(administrador_create);
                sessionStorage.clear();
            }

        },
        showEnableModal(e){
            e.preventDefault()
            console.log("click modal")
            let checkboxReal = e.currentTarget.previousElementSibling;
            let hasCheck = checkboxReal.checked;
            Alpine.store('habilitarModal').titulo = "Administradores"
            Alpine.store('habilitarModal').contenido =`
                <p>¿Estás seguro que quieres ${hasCheck ? "deshabilitar" : "habilitar"}  a este administrador? </p>
            `
            console.log(e.target.dataset.idelement)
            Alpine.store("funcionesHabilitarModal").idElement = e.target.id;
            Alpine.store("funcionesHabilitarModal").isChecked = hasCheck;
            Alpine.store("funcionesHabilitarModal").method = "PATCH";
            Alpine.store("funcionesHabilitarModal").url = "/api/portalweb/administradores/" + e.target.dataset.idelement ;
            Alpine.store("habilitarModal").show()
        },
        showDeleteModal(e){
            console.log(e.target)
            Alpine.store("eliminarModal").titulo = "Administardores";
            Alpine.store("eliminarModal").contenido = `
                <p>¿Estás seguro que quieres eliminar a este administrador? </p>
            `;
            console.log(e.target.dataset.idelement)
            Alpine.store("funcionesEliminarModal").idRowElement = "administrador_" + e.target.dataset.idelement;
            Alpine.store("funcionesEliminarModal").idTableElement = "administradoresTable";

            Alpine.store("funcionesEliminarModal").method = "delete";
            Alpine.store("funcionesEliminarModal").url = "/api/portalweb/administradores/" + e.target.dataset.idelement ;
            Alpine.store("eliminarModal").show()
        },
        addFormRedirect() {
            window.location.href = "/administradores/agregarAdministrador";
        }
    }
}

// Funciones fuera de alpine


function initServerSideDatatableWithData(idDatatable,arrayColumns,apiData, hideColumns = [], idVolumetrico, sectionColumn = "") {
    return $(idDatatable).DataTable({
        //responsive: true,
        serverSide: true,
        scrollX:true,
        //processing:true,
        start: 1,
        length: 10,
        ordering: false,
        //lengthChange: false,
        dom: "tr<'row'<'col-sm-5'i><'col-sm-7'p>>", // Permite esconder el panel de búsqueda permitiendo el uso de la función search()
        ajax:{
            "url":apiData,
            "type":"GET",
            "data": function(data){
                //Aqui colocamos los filtros
                data.buscador = null ;

            },
            "cache": false,
            /* "error": (xhr, error, code) => {
              console.error("Ocurrió un error al generar el contenido de la tabla.\n\nVerifica que el atributo data de las columnas sea idéntico a los campos de la tabla.")
            } */
        },
        language:{
            url:'/js/components/traduccionDatatable.json'
        },
        columns:arrayColumns,
        columnDefs:[{
            "targets": hideColumns ,
            "visible": false,
        }],
        createdRow: function (row, data, dataIndex) {
            // Usamos el id de la fila que viene en los datos para establecer un id único en cada tr
            $(row).attr("id", "administrador_" + data.id);
        },
    });
}