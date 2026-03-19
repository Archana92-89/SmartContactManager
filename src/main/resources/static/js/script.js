comsole.log("this is script file")
console.log("this is script file")
function search() {

    let query = document.getElementById("search-input").value;

    if(query == "") {
        document.getElementById("search-result").innerHTML = "";
        return;
    }

    fetch(`/user/search/${query}`)
        .then(response => response.json())
        .then(data => {

            let html = `<div class="list-group">`;

            data.forEach(contact => {
                html += `<a href="/user/${contact.id}/contact" class="list-group-item">
                            ${contact.name}
                         </a>`;
            });

            html += `</div>`;

            document.getElementById("search-result").innerHTML = html;
        });
}