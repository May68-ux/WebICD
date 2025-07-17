(function() {
    "use strict";

    let forms = document.querySelectorAll('.php-email-form');

    forms.forEach(function(e) {
        e.addEventListener('submit', function(event) {
            event.preventDefault();

            let thisForm = this;
            let action = thisForm.getAttribute('action');
            let recaptcha = thisForm.getAttribute('data-recaptcha-site-key');

            if (!action) {
                showToast('The form action property is not set!', 'danger');
                return;
            }

            thisForm.querySelector('.loading').classList.add('d-block');
            thisForm.querySelector('.error-message').classList.remove('d-block');
            thisForm.querySelector('.sent-message').classList.remove('d-block');

            let formData = new FormData(thisForm);

            // Reset reCAPTCHA trước khi lấy token mới
            if (recaptcha) {
                if (typeof grecaptcha !== "undefined") {
                    grecaptcha.ready(function() {
                        // Đảm bảo reset reCAPTCHA mỗi lần gửi form
                        grecaptcha.reset();

                        // Thực hiện lấy token mới
                        grecaptcha.execute(recaptcha, { action: 'php_email_form_submit' })
                            .then(function(token) {
                                // Nếu có token cũ, xóa nó và thêm token mới vào formData
                                if (formData.has('recaptcha-response')) {
                                    formData.delete('recaptcha-response');
                                }
                                formData.set('recaptcha-response', token);

                                // Gửi form sau khi có token mới
                                php_email_form_submit(thisForm, action, formData);
                            })
                            .catch(function(error) {
                                showToast('reCAPTCHA error: ' + error, 'danger');

                                // Sau khi bị lỗi, reload trang sau 5 giây
                                setTimeout(function() {
                                    window.location.reload();
                                }, 5000); // 5000ms = 5 giây
                            });
                    });
                } else {
                    showToast('The reCaptcha javascript API URL is not loaded!', 'danger');

                    // Nếu lỗi, reload trang sau 5 giây
                    setTimeout(function() {
                        window.location.reload();
                    }, 5000); // 5000ms = 5 giây
                }
            } else {
                // Nếu không cần reCAPTCHA, gửi form trực tiếp
                php_email_form_submit(thisForm, action, formData);
            }
        });
    });

    function php_email_form_submit(thisForm, action, formData) {
        fetch(action, {
            method: 'POST',
            body: formData,
            headers: { 'X-Requested-With': 'XMLHttpRequest' }
        })
        .then(response => {
            if (response.ok) {
                return response.text();
            } else {
                // Bỏ qua chi tiết lỗi và chỉ thông báo lỗi chung
                throw new Error('There was an error sending your message. Please try again later.');
            }
        })
        .then(data => {
            thisForm.querySelector('.loading').classList.remove('d-block');
            if (data.trim() == 'OK') {
                showToast('Your message has been sent successfully!', 'success');
                thisForm.reset();

                // Thêm setTimeout để reload lại trang sau 5 giây
                setTimeout(function() {
                    window.location.reload(); // reload lại trang
                }, 5000); // 5000ms = 5 giây
            } else {
                showToast('Failed to send message. Please try again later.', 'danger');

                // Sau khi gửi thất bại, reload trang sau 5 giây
                setTimeout(function() {
                    window.location.reload();
                }, 5000); // 5000ms = 5 giây
            }
        })
        .catch((error) => {
            // Thay vì in ra chi tiết lỗi, chỉ hiển thị thông báo lỗi người dùng dễ hiểu
            showToast('Have something error, try again!', 'danger');

            // Sau khi có lỗi, reload trang sau 5 giây
            setTimeout(function() {
                window.location.reload();
            }, 5000); // 5000ms = 5 giây
        });
    }

    // Hàm hiển thị toast
    function showToast(message, type) {
        Toastify({
            text: message,
            duration: 3000,
            close: true,
            gravity: 'top',
            position: 'right',
            backgroundColor: type === 'success' ? '#4CAF50' : '#F44336', // Màu xanh cho thành công, đỏ cho lỗi
            stopOnFocus: true,
        }).showToast();
    }

})();
