/**
 * Método para validar los datos de un formulario utilizando jquery Validation.
 * @param {string} formId
 * @param {{}} rules
 * @param {{}} messages
 */
const initFormValidation = (formId, rules, messages) => {
    return $(`#${formId}`).validate({
        ignore: [],
        rules,
        messages,
        errorElement: 'span',
        errorPlacement: function (error, element) {
            error.addClass('invalid-feedback d-block');
            element.closest('.form-group').append(error);
            element.closest('.input-group').append(error);

        },
        highlight: function (element, errorClass, validClass) {
            $(element).addClass('is-invalid');
        },
        unhighlight: function (element, errorClass, validClass) {
            $(element).removeClass('is-invalid');
        }
    });
}


const showErrorToast = (message)=>{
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
        title: message
    });
}

const showSuccessToast = (message)=>{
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
        icon: "success",
        title: message
    });
}

document.addEventListener('alpine:init', () => {
    Alpine.store('habilitarModal', {
        titulo: 'Test Title',
        contenido: '',
        show() {
            $("#modalHabilitar").modal("show")
        }
    }),
    Alpine.store('eliminarModal', {
            titulo: 'Test Title',
            contenido: '',
            show() {
                $("#modalEliminar").modal("show")
            }
    }),
    Alpine.store('funcionesHabilitarModal', {
            url: "",
            method: "",
            idElement: "",
            isChecked: "",
            seccion: '',
            estado: false,
            idRol: 1,
            ocultarModal(){
                $("#modalHabilitar").modal("hide")
            },
            async mandarPeticion() {
                let span = document.getElementById(this.idElement);
                let check = span.previousElementSibling;
                const response = await fetch(this.url,{
                    method: this.method
                });
                const result = await response.json();
                if(response.status !== 200){
                    showErrorToast(result.message)
                }else{
                    $(check).prop('checked', !this.isChecked);
                    $(check).trigger('change');
                    showSuccessToast(result.message);
                }
                $("#modalHabilitar").modal("hide")
            }
    }),
    Alpine.store('funcionesEliminarModal', {
            url: "",
            method: "",
            idTableElement: "",
            seccion: '',
            idRowElement: '',
            estado: false,
            idRol: 1,
            ocultarModal(){
                $("#modalEliminar").modal("hide")
            },
            async mandarPeticion() {
                const response = await fetch(this.url,{
                    method: this.method
                });
                const result = await response.json();
                if(response.status !== 200){
                    showErrorToast(result.message)
                }else{
                    $("#" + this.idTableElement).DataTable().ajax.reload(null, false)
                    showSuccessToast(result.message);
                }
                $("#modalEliminar").modal("hide")
            }
        })

});