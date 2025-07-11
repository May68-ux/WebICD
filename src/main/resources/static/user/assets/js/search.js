function bindSearch(inputId, tableId) {
    const input = document.getElementById(inputId);
    if (!input) return;

    const filter = input.value.toLowerCase();
    const table = document.getElementById(tableId);
    if (!table) return;

    const trs = table.getElementsByTagName("tr");

    for (let i = 1; i < trs.length; i++) {  // Bỏ dòng header (i=0)
        const tds = trs[i].getElementsByTagName("td");
        let match = false;
        for (let j = 0; j < tds.length; j++) {
            if (tds[j].innerText.toLowerCase().includes(filter)) {
                match = true;
                break;
            }
        }
        trs[i].style.display = match ? "" : "none";
    }
}

function bindFilterTable(inputId, tableId) {
    const input = document.getElementById(inputId);
    if (!input) return;

    input.addEventListener('input', () => {
        filterTable(inputId, tableId);
    });
}

// Tự động gọi khi load trang nếu muốn (có thể bỏ nếu gọi thủ công)
document.addEventListener("DOMContentLoaded", () => {
    // Ví dụ:
    // bindFilterTable('searchInput', 'myTable');
});
