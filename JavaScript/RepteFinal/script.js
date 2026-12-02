/* Repte final: Web d'una acadèmia interactiva

🔁 Reutilitza

La web creada a HTML i CSS.
Requisits
Cursos

    » Botó per mostrar o ocultar la informació dels cursos.

Preguntes freqüents

    » Sistema d'acordió.

Formulari

    » Validació de camps obligatoris.

Tema clar/fosc

    » Botó que canviï l'aspecte de la pàgina.

Comptador

    » Mostrar el nombre total de cursos disponibles.

Conceptes treballats

    » Variables
    » Funcions
    » Condicionals
    » Arrays
    » Events
    » DOM
    » Manipulació d'elements

*/

const btnTema = document.getElementById("btnTema");

function aplicarTema(oscuro) {
  document.body.classList.toggle("dark", oscuro);
  btnTema.textContent = oscuro ? "Mode Clar" : "Mode Fosc";
  localStorage.setItem("tema", oscuro ? "dark" : "light");
}

// Al cargar, recupera la preferencia guardada
aplicarTema(localStorage.getItem("tema") === "dark");

btnTema.addEventListener("click", () => {
  aplicarTema(!document.body.classList.contains("dark"));
});




// botón de mostrar los cursos
const btnToggle = document.getElementById("btnToggle");
const section = document.getElementById("hidden");

btnToggle.addEventListener("click", () => {
  section.classList.toggle("hidden");

  // Cambia el texto del botón según el estado
  btnToggle.textContent = section.classList.contains("hidden")
    ? "Mostrar"
    : "Ocultar";
});

// FAQS (ocultar, desplegar, acordeon) extraido de https://www.diegoamorin.com/acordeon-html-css-js/

const faqHeads = document.querySelectorAll(".faq .head");

faqHeads.forEach((faqHead) => {
    // Asignamos el evento click a cada .head
    faqHead.addEventListener("click", () => {
        // Obtenemos el nodo padre del .head, es decir .faq
        const faq = faqHead.parentNode;
        // Obtenemos el elemento contiguo al .head, es decir .content
        const faqContent = faqHead.nextElementSibling;

        // toggle() permite quitar o asignar la clase "active" al .faq
        faq.classList.toggle("active");

        // Si faq tiene la clase "active" entonces asignas al .content una altura
        // esta altura es el alto del contenido que esta oculto + 30px
        if (faq.classList.contains("active")) {
            faqContent.style.height = (faqContent.scrollHeight + 30) + "px";
        } else {
            // caso contrario, tendrá una altura de 0px
            faqContent.style.height = "0px";
        }
    });
});
