const editData = () => {
    return {
        isEdit: 0,
        valueFieldName: "",
        textH1 :"",
        modalTitle: "Editar especialidad",
        idElement :"",
        init() {
            this.valueFieldName = document.querySelector("#nombre").value;
            this.textH1 = "Detalle Especialidad";
            this.idElement = document.querySelector("#idElement")
            console.log(this.idElement)
        },
        toogleEdit(){
            this.isEdit = !this.isEdit;
            this.textH1 =  this.isEdit ? "Editar Especialidad" : "Detalle Especialidad";
        },
        showCancelModal() {
            console.log("se dio click")
            $('#genericModal').modal('show');
        },
        cancelModal(){
            $('#genericModal').modal('hide');
        },
        acceptModal(){
            $('#genericModal').modal('hide');
            this.isEdit = 0;
            document.querySelector("#nombre").value = this.valueFieldName;
        },

        async submit(e) {
            if(!$("#formEspecialidad").valid()){
                return;
            }
            const formulario = document.querySelector("#formEspecialidad");
            const formData = new FormData(formulario);
            const response = await fetch(formulario.action,{
                method: "PUT",
                body: formData
            });

             const result = await response.json();

            if(response.status !== 200){
                showErrorToast(result.message)
            }else{
                sessionStorage.setItem("updateEspecialidad", true);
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