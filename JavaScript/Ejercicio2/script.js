/* Exercici 2: Interaccionar amb botons

🔁 Reutilitza

"Llista d'hobbies"
Requisits

Afegir tres botons:

    » Mostrar un missatge.
    » Canviar el color de fons de la pàgina.
    » Mostrar el nombre d'hobbies que hi ha a la llista.

Conceptes

    » querySelector()
    » addEventListener()
    » Funcions

*/

// Botón para mostrar el mensaje (permanece oculto con css hasta que se pulsa)
document.getElementById("messageButton").addEventListener("click", () => {
document.getElementById("message").style.visibility = "visible";
});


//El siguiente botón iba a hacer que cambiase a un color fijo pero Claudio me ayudó a randomizarlo y mola

document.getElementById("colorButton").addEventListener("click", () => {
    const color = "#" + Math.floor(Math.random() * 0xffffff)
        .toString(16)
        .padStart(6, "0");
    document.documentElement.style.backgroundColor = color;
    document.body.style.backgroundColor = color;
});

// Botón que 
document.getElementById("countButton").addEventListener("click", () => {
    const count = document.querySelectorAll("#movies li").length;
    document.getElementById("output").textContent = 'The list has ${count} items.';
});