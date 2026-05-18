import {
    selectRating,
    getDisplayRating,
    canSubmit
} from './ratingLogic.js'

let rates = document.querySelectorAll('.btn');
let btnSubmit = document.querySelector('.btn-submit');
let mainContainer = document.querySelector('.main-container');
let thankYouContainer = document.querySelector('.thank-you');
let thankYouParagraph = document.querySelector('.paragraph');
let btnRateAgain = document.querySelector('.btn-rate-again');

let chosenNumber = null;

rates.forEach((rate, index) => {
    rate.addEventListener('click', () => {
        chosenNumber = selectRating(index);
    });
});

btnSubmit.addEventListener('click', () => {
    if (canSubmit(chosenNumber)) {
        mainContainer.classList.add('hidden');
        thankYouContainer.classList.remove('hidden');

        thankYouParagraph.textContent = `You selected ${getDisplayRating(chosenNumber)} out of 5`;
    } else {
        alert("Please select a rating before submitting your review!");
    }
});

function handleRateAgainClick() {
    mainContainer.classList.remove('hidden');
    thankYouContainer.classList.add('hidden');
    chosenNumber = undefined;
}

btnRateAgain.addEventListener('click', handleRateAgainClick);