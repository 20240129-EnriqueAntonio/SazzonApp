function addPlatillo(pName, pPrice, pDescription){
    //clonamos el template original
    let template = document.getElementById("platillo-template").content.cloneNode(true); 

    // OBTENER NOMBRE, PRECIO Y DESCRIPCION 
    template.querySelector(".name").textContent = pName;
    template.querySelector(".price").textContent = pPrice;
    template.querySelector(".description").textContent = pDescription;

    document.getElementById("listaMenu").appendChild(template);
        
}

 // --- evento del formulario (manual) ---
    document.getElementById("formPlatillo").addEventListener("submit", (e) => {
    e.preventDefault();
    const nombre = document.getElementById("name-form").value;
    const precio = document.getElementById("price-form").value;
    const descripcion = document.getElementById("desc-form").value;
    addPlatillo(nombre, precio, descripcion);
    e.target.reset();
    });

// Evento del formulario



// --- endpoint para recibir datos desde Android ---
// en el futuro

addPlatillo("fddd","dfdf","defdtegsretghtdhgdhthtrhsff");

