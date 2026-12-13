
let columnsEspecialidades = [
    {"searchable":false, "orderable":false, "data":"id","render" : (data, type, row)=>{
            return `<p class="celda mb-0 text-center">${data}</p>`
        }}, // INDEX 0
    {"searchable":true, "orderable":false, "data":"nombre","render" : (data, type, row)=>{
            let string = (data.length > 25) ? data.slice(0, 25) + '...' : data;
            return `<p class="celda mb-0">${string}</p>`
        }}, // INDEX 0
    {"searchable":false, "orderable":false,"render" : (data, type, row)=>{
            return `  <a href="/catalogos/detalleEspecialidad/${row["id"]}" >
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

let tablaEspecialidades  = initServerSideDatatableWithData("#especialidadesTable", columnsEspecialidades, "/api/portalweb/especialidades/", []);


const indexData = () => {
    return {
        especialidadActivo: 1,
        textBtn: "Agregar especialidad",
        init() {
            console.log("inicializado alpine")
            if(sessionStorage.getItem("createEspecialidad")){
                showSuccessToast(catalogo_especialidad_create);
                sessionStorage.clear();
                this.especialidadActivo = 1
            }

            if(sessionStorage.getItem("updateRol")){
                showSuccessToast(catalogo_especialidad_updated);
                sessionStorage.clear();
                this.especialidadActivo = 1
            }


        },
        tab(tab){
          this.especialidadActivo = tab == 1 ? 1 : 0;
          this.textBtn = tab == 1 ? "Agregar especialidad" : "Agregar Rol";
        },
        showEnableModal(e){
            e.preventDefault()
            console.log("click modal")
            let checkboxReal = e.currentTarget.previousElementSibling;
            let hasCheck = checkboxReal.checked;
            Alpine.store('habilitarModal').titulo = "Especialidades"
            Alpine.store('habilitarModal').contenido =`
                <p>¿Estás seguro que quieres ${hasCheck ? "deshabilitar" : "habilitar"} esta especialidad? </p>
            `
            console.log(e.target.dataset.idelement)
            Alpine.store("funcionesHabilitarModal").idElement = e.target.id;
            Alpine.store("funcionesHabilitarModal").isChecked = hasCheck;
            Alpine.store("funcionesHabilitarModal").method = "PATCH";
            Alpine.store("funcionesHabilitarModal").url = "/api/portalweb/especialidades/" + e.target.dataset.idelement ;
            Alpine.store("habilitarModal").show()
        },
        showDeleteModal(e){
            console.log(e.target)
            Alpine.store("eliminarModal").titulo = "Especialiades";
            Alpine.store("eliminarModal").contenido = `
                <p>¿Estás seguro que quieres eliminar esta especialidad? </p>
            `;
            console.log(e.target.dataset.idelement)
            Alpine.store("funcionesEliminarModal").idRowElement = "especialidad_" + e.target.dataset.idelement;
            Alpine.store("funcionesEliminarModal").idTableElement = "especialidadesTable";

            Alpine.store("funcionesEliminarModal").method = "DELETE";
            Alpine.store("funcionesEliminarModal").url = "/api/portalweb/especialidades/" + e.target.dataset.idelement ;
            Alpine.store("eliminarModal").show()
        },


        addFormRedirect() {
            window.location.href = this.especialidadActivo ? "/catalogos/agregarEspecialidad" : "/catalogos/agregarRol";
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
            $(row).attr("id", "especialidad_" + data.id);
        },
    });
}