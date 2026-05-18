const nome = "Beto"; // Como seria escrito no JavaScript
let nome: string = "Beto"; // Como é escrito no TypesCript

let idade = 42;
let idade: number = 42;

const mandouEmail = true;
let mandouEmail: boolean = true;

let idades: number[] = [12, 22, 39]; // Array de números no TypeScript
let nomes: string[] = ['Roberto', 'Ricardo', 'Raphael']; // Array de strings no TypeScript
let idades: Array<number> = [12, 22, 39]; // Forma mais genérica (generics) 

let obj: any = {x:0}; // Any é um tipo especial do TypeScript que usamos quando não queremos erros de verificação de tipos

// Objeto no TypeScript ↓

function imprimirCoordenadas(pt: { x: number; y: number }) {
 console.log("The coordinate's x value is " + pt.x);
 console.log("The coordinate's y value is " + pt.y);
}
imprimirCoordenadas({ x: 3, y: 7 });