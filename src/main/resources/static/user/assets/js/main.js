/**
* Template Name: eBusiness
* Template URL: https://bootstrapmade.com/ebusiness-bootstrap-corporate-template/
* Updated: Jun 23 2025 with Bootstrap v5.3.6
* Author: BootstrapMade.com
* License: https://bootstrapmade.com/license/
*/

(function() {
	"use strict";

	/**
	 * Apply .scrolled class to the body as the page is scrolled down
	 */
	function toggleScrolled() {
		const selectBody = document.querySelector('body');
		const selectHeader = document.querySelector('#header');
		if (!selectHeader.classList.contains('scroll-up-sticky') && !selectHeader.classList.contains('sticky-top') && !selectHeader.classList.contains('fixed-top')) return;
		window.scrollY > 100 ? selectBody.classList.add('scrolled') : selectBody.classList.remove('scrolled');
	}

	document.addEventListener('scroll', toggleScrolled);
	window.addEventListener('load', toggleScrolled);

	/**
	 * Mobile nav toggle
	 */
	const mobileNavToggleBtn = document.querySelector('.mobile-nav-toggle');

	function mobileNavToogle() {
		document.querySelector('body').classList.toggle('mobile-nav-active');
		mobileNavToggleBtn.classList.toggle('bi-list');
		mobileNavToggleBtn.classList.toggle('bi-x');
	}
	if (mobileNavToggleBtn) {
		mobileNavToggleBtn.addEventListener('click', mobileNavToogle);
	}

	/**
	 * Hide mobile nav on same-page/hash links
	 */
	document.querySelectorAll('#navmenu a').forEach(navmenu => {
		navmenu.addEventListener('click', () => {
			if (document.querySelector('.mobile-nav-active')) {
				mobileNavToogle();
			}
		});

	});

	/**
	 * Toggle mobile nav dropdowns
	 */
	document.querySelectorAll('.navmenu .toggle-dropdown').forEach(navmenu => {
		navmenu.addEventListener('click', function(e) {
			e.preventDefault();
			this.parentNode.classList.toggle('active');
			this.parentNode.nextElementSibling.classList.toggle('dropdown-active');
			e.stopImmediatePropagation();
		});
	});

	/**
	 * Preloader
	 */
	const preloader = document.querySelector('#preloader');
	if (preloader) {
		window.addEventListener('load', () => {
			preloader.remove();
		});
	}

	/**
	 * Scroll top button
	 */
	let scrollTop = document.querySelector('.scroll-top');

	function toggleScrollTop() {
		if (scrollTop) {
			window.scrollY > 100 ? scrollTop.classList.add('active') : scrollTop.classList.remove('active');
		}
	}
	scrollTop.addEventListener('click', (e) => {
		e.preventDefault();
		window.scrollTo({
			top: 0,
			behavior: 'smooth'
		});
	});

	window.addEventListener('load', toggleScrollTop);
	document.addEventListener('scroll', toggleScrollTop);

	/**
	 * Animation on scroll function and init
	 */
	function aosInit() {
		AOS.init({
			duration: 600,
			easing: 'ease-in-out',
			once: true,
			mirror: false
		});
	}
	window.addEventListener('load', aosInit);

	/**
	 * Initiate Pure Counter
	 */
	new PureCounter();

	/**
	 * Init swiper sliders
	 */
	function initSwiper() {
		document.querySelectorAll(".init-swiper").forEach(function(swiperElement) {
			let config = JSON.parse(
				swiperElement.querySelector(".swiper-config").innerHTML.trim()
			);

			if (swiperElement.classList.contains("swiper-tab")) {
				initSwiperWithCustomPagination(swiperElement, config);
			} else {
				new Swiper(swiperElement, config);
			}
		});
	}

	window.addEventListener("load", initSwiper);

	/**
	 * Initiate glightbox
	 */
	const glightbox = GLightbox({
		selector: '.glightbox'
	});

	/**
	 * Init isotope layout and filters
	 */
	document.querySelectorAll('.isotope-layout').forEach(function(isotopeItem) {
		let layout = isotopeItem.getAttribute('data-layout') ?? 'masonry';
		let filter = isotopeItem.getAttribute('data-default-filter') ?? '*';
		let sort = isotopeItem.getAttribute('data-sort') ?? 'original-order';

		let initIsotope;
		imagesLoaded(isotopeItem.querySelector('.isotope-container'), function() {
			initIsotope = new Isotope(isotopeItem.querySelector('.isotope-container'), {
				itemSelector: '.isotope-item',
				layoutMode: layout,
				filter: filter,
				sortBy: sort
			});
		});

		isotopeItem.querySelectorAll('.isotope-filters li').forEach(function(filters) {
			filters.addEventListener('click', function() {
				isotopeItem.querySelector('.isotope-filters .filter-active').classList.remove('filter-active');
				this.classList.add('filter-active');
				initIsotope.arrange({
					filter: this.getAttribute('data-filter')
				});
				if (typeof aosInit === 'function') {
					aosInit();
				}
			}, false);
		});

	});

	/**
	 * Frequently Asked Questions Toggle
	 */
	document.querySelectorAll('.faq-item h3, .faq-item .faq-toggle, .faq-item .faq-header').forEach((faqItem) => {
		faqItem.addEventListener('click', () => {
			faqItem.parentNode.classList.toggle('faq-active');
		});
	});

	/**
	 * Auto generate the carousel indicators
	 */
	document.querySelectorAll('.carousel-indicators').forEach((carouselIndicator) => {
		carouselIndicator.closest('.carousel').querySelectorAll('.carousel-item').forEach((carouselItem, index) => {
			if (index === 0) {
				carouselIndicator.innerHTML += `<li data-bs-target="#${carouselIndicator.closest('.carousel').id}" data-bs-slide-to="${index}" class="active"></li>`;
			} else {
				carouselIndicator.innerHTML += `<li data-bs-target="#${carouselIndicator.closest('.carousel').id}" data-bs-slide-to="${index}"></li>`;
			}
		});
	});

	/**
	 * Correct scrolling position upon page load for URLs containing hash links.
	 */
	window.addEventListener('load', function(e) {
		if (window.location.hash) {
			if (document.querySelector(window.location.hash)) {
				setTimeout(() => {
					let section = document.querySelector(window.location.hash);
					let scrollMarginTop = getComputedStyle(section).scrollMarginTop;
					window.scrollTo({
						top: section.offsetTop - parseInt(scrollMarginTop),
						behavior: 'smooth'
					});
				}, 100);
			}
		}
	});

	/**
	 * Navmenu Scrollspy
	 */
	let navmenulinks = document.querySelectorAll('.navmenu a');

	function navmenuScrollspy() {
		navmenulinks.forEach(navmenulink => {
			if (!navmenulink.hash) return;
			let section = document.querySelector(navmenulink.hash);
			if (!section) return;
			let position = window.scrollY + 200;
			if (position >= section.offsetTop && position <= (section.offsetTop + section.offsetHeight)) {
				document.querySelectorAll('.navmenu a.active').forEach(link => link.classList.remove('active'));
				navmenulink.classList.add('active');
			} else {
				navmenulink.classList.remove('active');
			}
		})
	}
	window.addEventListener('load', navmenuScrollspy);
	document.addEventListener('scroll', navmenuScrollspy);

	/*chatbot*/

	$(document).ready(function() {



		const $icon = $('#chatbot-icon');
		const $popup = $('#chatbot-popup');
		const $close = $('#chatbot-close');
		const $messages = $('#chatbot-messages');
		const $input = $('#chatbot-input');
		const $send = $('#chatbot-send');

		const saved = sessionStorage.getItem('chatHistory');
		if (saved) {
			$messages.html(saved);
			$messages.scrollTop($messages[0].scrollHeight);
		}

		function cleanAIReply(reply) {
			if (!reply) return '';
			let cleaned = reply.replace(/[{}"]/g, '');         // bỏ {}, ""
			cleaned = cleaned.replace(/\\n/g, '\n').replace(/\\r/g, '\r'); // xử lý xuống dòng
			cleaned = cleaned.replace(/^reply:\s*/i, '');      // bỏ chữ "reply:" ở đầu (không phân biệt hoa thường)
			return cleaned.trim();
		}

		function saveChatToSession() {
			const messages = $('#chatbot-messages').html();
			sessionStorage.setItem('chatHistory', messages);
		}

		function appendAIMessage(message) {
		  const htmlSafe = message.replace(/\n/g, '<br>');
		  $messages.append(`<div class="chat-message bot">AI: ${htmlSafe}</div>`);
		  $messages.scrollTop($messages[0].scrollHeight);
		  saveChatToSession();
		}

		function appendUserMessage(message) {
		  const htmlSafe = message.replace(/\n/g, '<br>');
		  $messages.append(`<div class="chat-message user">Bạn: ${htmlSafe}</div>`);
		  $messages.scrollTop($messages[0].scrollHeight);
		  saveChatToSession();
		}

		$icon.click(() => {
			$popup.show();
			$icon.hide();
			$input.focus();
		});

		$close.click(() => {
			$popup.hide();
			$icon.show();
		});

		$send.click(() => {
			const message = $input.val().trim();
			if (!message) return;

			appendUserMessage(message);
			$input.val('');

			fetch('/chat', {
				method: 'POST',
				headers: { 'Content-Type': 'application/json' },
				body: JSON.stringify({ message }),
			})
				.then(response => response.text())
				.then(reply => {
					const cleanReply = cleanAIReply(reply);
					appendAIMessage(cleanReply);
				})
				.catch(() => {
					$messages.append('<div><em>Đã có lỗi xảy ra khi gửi tin nhắn.</em></div>');
				});
		});
	});


	// sau 15 phút (15*60*1000 ms) gọi logout
	setTimeout(() => {
		fetch('/logout', {
			method: 'POST',
			credentials: 'include'
		}).then(() => {
			window.location.href = '/Home'; // chuyển về Home sau logout
		});
	}, 15 * 60 * 1000);

	let timeout;

	function startLogoutTimer() {
		timeout = setTimeout(logoutUser, 15 * 60 * 1000);
	}

	function resetLogoutTimer() {
		clearTimeout(timeout);
		startLogoutTimer();
	}

	function logoutUser() {
		fetch('/logout', {
			method: 'POST',
			credentials: 'include'
		}).then(() => {
			window.location.href = '/Home';
		});
	}

	// Bắt các sự kiện người dùng
	window.onload = () => {
		startLogoutTimer();

		['click', 'mousemove', 'keydown', 'scroll', 'touchstart'].forEach(event => {
			window.addEventListener(event, resetLogoutTimer);
		});
	};


})();


