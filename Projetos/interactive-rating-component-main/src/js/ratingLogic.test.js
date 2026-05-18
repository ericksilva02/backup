import {
    selectRating,
    getDisplayRating,
    canSubmit
} from './ratingLogic.js';

describe('Rating Logic', () => {

    test('selectRating should return the same index', () => {
        expect(selectRating(2)).toBe(2);
    });

    test('getDisplayRating should convert index to rating number', () => {
        expect(getDisplayRating(0)).toBe(1);
        expect(getDisplayRating(4)).toBe(5);
    });

    test('canSubmit should validate rating correctly', () => {
        expect(canSubmit(undefined)).toBe(false);
        expect(canSubmit(null)).toBe(false);
        expect(canSubmit(0)).toBe(true);
        expect(canSubmit(3)).toBe(true);
    });

});