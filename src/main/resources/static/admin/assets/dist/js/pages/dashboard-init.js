$(window).on('load', function () {
	// ✅ Init JQVMap nếu #map tồn tại
	if ($('#map').length) {
		$('#map').vectorMap({
			map: 'usa_en',
			backgroundColor: 'transparent',
			color: '#ffffff',
			hoverOpacity: 0.7,
			selectedColor: '#666666',
			enableZoom: true,
			showTooltip: true
		});
	}

	// ✅ Init Sparkline nếu #sparkline-1 tồn tại
	const sparkEl = document.getElementById('sparkline-1');
	if (sparkEl) {
		new Sparkline(sparkEl, { width: 100, height: 30 }).draw([4, 5, 6, 8, 7, 5, 4, 3, 2, 4]);
	}
});
