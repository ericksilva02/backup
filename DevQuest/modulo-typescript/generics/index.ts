// Função genérica que aceita um argumento do tipo T 
// e retorna um array de valores do mesmo tipo T
function makeArray<T>(item: T): T[] {
    return [item];
 }
 
 // Uso da função com tipo number
 const numbers = makeArray(10);
 console.log(numbers); // Output: [ 10 ]

 const names = makeArray("Erick");
 console.log(names); // Output: [ 'Erick' ]
 


 //numbers.filter(n => n % 2)