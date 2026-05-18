const itensPerguntasERespostas = document.querySelectorAll(".item");

itensPerguntasERespostas.forEach(item => {
    item.addEventListener("click", () => {

        document.querySelector(".ativo")?.classList.remove("ativo");
        item.classList.add("ativo");
        
    });
});