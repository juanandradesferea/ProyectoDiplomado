const storeData = () => {
    return {
        modalTitle: "Editar Administrador",
        isEspecialidad: 0,
        idAdmin:0,
        init() {
            this.idAdmin = document.querySelector("#idAdmin").value
            this.isEspecialidad =  document.querySelector("#rol").value === "2" ? 1 : 0;
        },

        showEspecialidad(e){
            console.log(e.target.value)
            this.isEspecialidad = e.target.value === "2" ? 1 : 0;
            document.querySelector("#especialidad").value = "";
        },
        showCancelModal() {
            $('#genericModal').modal('show');
        },
        cancelModal(){
            $('#genericModal').modal('hide');
        },
        acceptModal(){
            window.location.href = "/administradores/index";
        },
        reditectEdit(){
            window.location.href = "/administradores/editarAdministrador/" + this.idAdmin;
        },
        async submit(e) {
            if(!$("#formAdministrador").valid()){
                return;
            }
            const formulario = document.querySelector("#formAdministrador");
            const formData = new FormData(formulario);
            formData.append("rol", document.querySelector("#rol").value);
            formData.append("especialidad", document.querySelector("#especialidad").value);
            console.log( document.querySelector("#especialidad").value)
            const response = await fetch(formulario.action,{
                method: "PUT",
                body: formData
            });
             const result = await response.json();
            if(response.status !== 200){
                showErrorToast(result.message)
            }else{
                sessionStorage.setItem("createAdministrador", true);
                window.location.href = "/administradores/index"
            }
        }
    }
}


const rulesValidation ={
    "nombre": {
        required: true,
        maxlength: 30,
    },
    "apellidoPaterno": {
        required: true,
        maxlength: 30,
    },
    "apellidoMaterno":{
        required:true,
        maxlength: 30,
    },
    "correoElectronico": {
        required: true,
        maxlength: 100,
        email: true,
    },
    "rol": {
        required: true
    },
    "especialidad":{
        required: {
            depends: function (element) {
                return document.querySelector("#rol").value == 2 ? true : false;
            },
        },
    }


}

const messagesValidation = {
    "nombre": {
        required: campo_obligatorio,
        maxlength: campo_maxlenght(30)
    },
    "apellidoPaterno": {
        required: campo_obligatorio,
        maxlength: campo_maxlenght(30)
    },
    "apellidoMaterno": {
        required: campo_obligatorio,
        maxlength: campo_maxlenght(30)
    },
    "correoElectronico": {
        required: campo_obligatorio,
        maxlength: campo_maxlenght(100),
        email: campo_correo
    },
    "rol": {
        required: campo_obligatorio,
    },
    "especialidad": {
        required: campo_obligatorio,
    },
}

//inicializamos el formulario

initFormValidation("formAdministrador", rulesValidation, messagesValidation);