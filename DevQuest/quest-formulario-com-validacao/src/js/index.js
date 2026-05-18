const inputs = document.querySelectorAll('.input');
const requiredsField = document.querySelectorAll('.obrigatorio');
const submitButton = document.querySelector('.botao-enviar');

inputs.forEach((input, index) => {
    input.addEventListener('change', () => {

        filledInput(input, index);

    });
});

submitButton.addEventListener('click', event => {
    event.preventDefault();

    inputNotFilled();
});

function filledInput(input, index) {
    const filledIlnput = input.value.trim() !== "";
    const requiredField = requiredsField[index];

    if (filledIlnput) {
        input.classList.add('campo-preenchido');
        requiredField.classList.remove('ativo');
    } else {
        input.classList.remove('campo-preenchido');
        input.classList.remove('campo-obrigatorio');
    }
}

function inputNotFilled() {
    inputs.forEach((input, index) => {
        const emptyInput = input.value.trim() === "";
        const requiredField = requiredsField[index];

        if (emptyInput) {
            input.classList.add('campo-obrigatorio');
            requiredField.classList.add('ativo');
        } else {
            input.classList.remove('campo-obrigatorio');
            requiredField.classList.remove('ativo');
        }
    });
}