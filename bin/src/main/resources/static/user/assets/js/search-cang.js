function bindSearchCang() {
		let debounceTimer;
		const input = document.getElementById('searchCang');
		if (!input) return;

		input.addEventListener('input', function () {
			const keyword = this.value;

			clearTimeout(debounceTimer);
			debounceTimer = setTimeout(() => {
				fetch(`/api/cang/search?keyword=${encodeURIComponent(keyword)}`)
					.then(response => response.json())
					.then(data => {
						const tbody = document.getElementById('cangTableBody');
						tbody.innerHTML = "";

						if (data.length === 0) {
							tbody.innerHTML = "<tr><td colspan='3'>🚫 Không tìm thấy dữ liệu</td></tr>";
							return;
						}

						data.forEach(item => {
							const row = document.createElement("tr");
							row.innerHTML = `
									<td>${item.maCang}</td>
									<td>${item.tenCang}</td>
									<td>${item.UNLocode}</td>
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