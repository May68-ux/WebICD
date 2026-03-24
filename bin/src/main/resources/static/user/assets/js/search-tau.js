function bindSearchTau() {
	let debounceTimer;
	const input = document.getElementById('searchTau');
	if (!input) return;

	input.addEventListener('input', function () {
		const keyword = this.value;

		clearTimeout(debounceTimer);
		debounceTimer = setTimeout(() => {
			fetch(`/api/tau/search?keyword=${encodeURIComponent(keyword)}`)
				.then(response => response.json())
				.then(data => {
					const tbody = document.getElementById('tauTableBody');
					if (!tbody) return;

					tbody.innerHTML = "";

					if (data.length === 0) {
						tbody.innerHTML = "<tr><td colspan='3'>🚫 Không tìm thấy dữ liệu</td></tr>";
						return;
					}

					data.forEach(item => {
						const row = document.createElement("tr");
						row.innerHTML = `
							<td>${item.maTau}</td>
							<td>${item.tenTau}</td>
							<td>${item.CSign}</td>
						`;
						tbody.appendChild(row);
					});
				})
				.catch(err => {
					console.error("Lỗi khi tìm kiếm:", err);
				});
		}, 300);
	});
}

// Tự động gọi sau khi load toàn trang
document.addEventListener("DOMContentLoaded", function () {
	bindSearchTau();
});
