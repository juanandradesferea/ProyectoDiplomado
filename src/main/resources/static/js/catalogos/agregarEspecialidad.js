const storeData = () => {
    return {
        modalTitle: "Nueva especialidad",
        init() {
            const parametros = new URLSearchParams(window.location.search);
            console.log(parametros.get("error"))

            if(parametros.get("error") != null){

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

        async submit(e) {
            if(!$("#formEspecialidad").valid()){
                return;
            }
            const formulario = document.querySelector("#formEspecialidad");
            const formData = new FormData(formulario);
            const response = await fetch(formulario.action,{
                method: "POST",
                body: formData
            });

             const result = await response.json();

            if(response.status !== 200){
                showErrorToast(result.message)
            }else{
                sessionStorage.setItem("createEspecialidad", true);
                window.location.href = "/catalogos/index"

            }




            console.log(result)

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
        required: campo_obligatorio,
        maxlength: campo_maxlenght(30)
    }
}

//inicializamos el formulario

initFormValidation("formEspecialidad", rulesValidation, messagesValidation);