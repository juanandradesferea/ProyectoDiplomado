const storeData = () => {
    return {
        modalTitle: "Nueva especialidad",
        init() {
            const parametros = new URLSearchParams(window.location.search);
            console.log(parametros.get("error"))

            if(parametros.get("error") != null){
                Swal.mixin({
                    toast: true,
                    position: "top-end",
                    showConfirmButton: false,
                    timer: 3000,
                    timerProgressBar: true,
                    didOpen: (toast) => {
                        toast.onmouseenter = Swal.stopTimer;
                        toast.onmouseleave = Swal.resumeTimer;
                    }
                }).fire({
                    icon: "error",
                    title: parametros.get("message")
                });
            }

        },
        showCancelModal() {
            console.log("se dio click")
            $('#genericModal').modal('show');
        },
        cancelModal(){
            $('#genericModal').modal('hide');
        },
        acceptModal(){
            window.location.href = "/catalogos/index";
        },

        submit(e) {
            if(!$("#formRol").valid()){
                return;
            }
            e.target.submit();
        }
    }
}


const rulesValidation ={
    "nombre": {
        required: true,
        maxlength: 30,
    }
}

const messagesValidation = {
    "nombre": {
        required: "El campo nombre es requerido",
        maxlength: "El nombre no puede tener más de 30 caracteres"
    }
}

//inicializamos el formulario

initFormValidation("formRol", rulesValidation, messagesValidation);