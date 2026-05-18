export function selectRating(index) {
    return index;
}

export function getDisplayRating(index) {
    return index + 1;
}

export function canSubmit(rating) {
    return rating !== undefined && rating !== null;
}