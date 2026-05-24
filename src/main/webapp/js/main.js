/**
 * ============================================
 * HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ - MAIN JAVASCRIPT
 * Xử lý sidebar toggle, search realtime, form validation,
 * delete confirmation, Chart.js, DataTables
 * ============================================
 */

// ==========================================
// SIDEBAR TOGGLE (Responsive)
// ==========================================
document.addEventListener('DOMContentLoaded', function() {
    const sidebarToggle = document.getElementById('sidebarToggle');
    const sidebar = document.getElementById('sidebar');
    const overlay = document.getElementById('sidebarOverlay');

    if (sidebarToggle) {
        sidebarToggle.addEventListener('click', function() {
            sidebar.classList.toggle('show');
            if (overlay) overlay.classList.toggle('show');
        });
    }

    if (overlay) {
        overlay.addEventListener('click', function() {
            sidebar.classList.remove('show');
            overlay.classList.remove('show');
        });
    }

    // ==========================================
    // AUTO-HIDE ALERTS AFTER 5 SECONDS
    // ==========================================
    const alerts = document.querySelectorAll('.alert-dismissible');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-10px)';
            setTimeout(function() {
                alert.remove();
            }, 400);
        }, 5000);
    });

    // ==========================================
    // SEARCH REALTIME (Debounce 400ms)
    // ==========================================
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        let debounceTimer;
        searchInput.addEventListener('input', function() {
            clearTimeout(debounceTimer);
            const keyword = this.value.trim();

            debounceTimer = setTimeout(function() {
                if (keyword.length >= 1 || keyword.length === 0) {
                    // Gửi request tìm kiếm
                    const currentUrl = window.location.pathname;
                    window.location.href = currentUrl + '?action=search&keyword=' + encodeURIComponent(keyword);
                }
            }, 400);
        });

        // Ngăn submit form khi nhấn Enter
        searchInput.addEventListener('keydown', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                const keyword = this.value.trim();
                const currentUrl = window.location.pathname;
                window.location.href = currentUrl + '?action=search&keyword=' + encodeURIComponent(keyword);
            }
        });
    }

    // ==========================================
    // DELETE CONFIRMATION
    // ==========================================
    const deleteButtons = document.querySelectorAll('.btn-delete');
    deleteButtons.forEach(function(btn) {
        btn.addEventListener('click', function(e) {
            e.preventDefault();
            const url = this.getAttribute('href') || this.dataset.url;
            const name = this.dataset.name || 'mục này';

            if (confirm('Bạn có chắc chắn muốn xóa "' + name + '" không?\nHành động này không thể hoàn tác!')) {
                window.location.href = url;
            }
        });
    });

    // ==========================================
    // FORM VALIDATION
    // ==========================================
    const forms = document.querySelectorAll('.needs-validation');
    forms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            if (!form.checkValidity()) {
                e.preventDefault();
                e.stopPropagation();
            }
            form.classList.add('was-validated');
        });
    });

    // ==========================================
    // TÍNH TỔNG TIỀN TỰ ĐỘNG CHO HÓA ĐƠN
    // ==========================================
    const roomFeeInput = document.getElementById('roomFee');
    const electricFeeInput = document.getElementById('electricFee');
    const waterFeeInput = document.getElementById('waterFee');
    const totalAmountDisplay = document.getElementById('totalAmount');

    function calculateTotal() {
        if (roomFeeInput && electricFeeInput && waterFeeInput && totalAmountDisplay) {
            const roomFee = parseFloat(roomFeeInput.value) || 0;
            const electricFee = parseFloat(electricFeeInput.value) || 0;
            const waterFee = parseFloat(waterFeeInput.value) || 0;
            const total = roomFee + electricFee + waterFee;
            totalAmountDisplay.textContent = total.toLocaleString('vi-VN') + ' đ';
        }
    }

    if (roomFeeInput) roomFeeInput.addEventListener('input', calculateTotal);
    if (electricFeeInput) electricFeeInput.addEventListener('input', calculateTotal);
    if (waterFeeInput) waterFeeInput.addEventListener('input', calculateTotal);

    // Tính lần đầu nếu có giá trị sẵn
    calculateTotal();

    // ==========================================
    // ACTIVE SIDEBAR LINK
    // ==========================================
    const currentPath = window.location.pathname;
    const navLinks = document.querySelectorAll('.sidebar-nav .nav-link');
    navLinks.forEach(function(link) {
        const href = link.getAttribute('href');
        if (href && currentPath.includes(href.split('?')[0]) && href !== '#') {
            // Remove active from all
            navLinks.forEach(function(l) { l.classList.remove('active'); });
            link.classList.add('active');
        }
    });
});

// ==========================================
// INITIALIZE CHART.JS CHARTS
// ==========================================
function initDashboardCharts(monthLabels, monthData, availableRooms, fullRooms) {
    // Biểu đồ doanh thu theo tháng (Bar Chart)
    const revenueCtx = document.getElementById('revenueChart');
    if (revenueCtx) {
        new Chart(revenueCtx.getContext('2d'), {
            type: 'bar',
            data: {
                labels: monthLabels,
                datasets: [{
                    label: 'Doanh thu (VNĐ)',
                    data: monthData,
                    backgroundColor: [
                        'rgba(78, 115, 223, 0.8)',
                        'rgba(28, 200, 138, 0.8)',
                        'rgba(54, 185, 204, 0.8)',
                        'rgba(246, 194, 62, 0.8)',
                        'rgba(231, 74, 59, 0.8)',
                        'rgba(133, 135, 150, 0.8)'
                    ],
                    borderRadius: 8,
                    borderSkipped: false,
                    maxBarThickness: 50
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false },
                    tooltip: {
                        callbacks: {
                            label: function(context) {
                                return context.parsed.y.toLocaleString('vi-VN') + ' VNĐ';
                            }
                        }
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: {
                            callback: function(value) {
                                return (value / 1000000).toFixed(1) + 'M';
                            }
                        },
                        grid: { color: 'rgba(0,0,0,0.05)' }
                    },
                    x: {
                        grid: { display: false }
                    }
                }
            }
        });
    }

    // Biểu đồ trạng thái phòng (Doughnut)
    const roomCtx = document.getElementById('roomChart');
    if (roomCtx) {
        new Chart(roomCtx.getContext('2d'), {
            type: 'doughnut',
            data: {
                labels: ['Còn chỗ', 'Đầy'],
                datasets: [{
                    data: [availableRooms, fullRooms],
                    backgroundColor: [
                        'rgba(28, 200, 138, 0.85)',
                        'rgba(231, 74, 59, 0.85)'
                    ],
                    borderWidth: 0,
                    cutout: '70%'
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: {
                        position: 'bottom',
                        labels: {
                            padding: 20,
                            usePointStyle: true,
                            font: { size: 12, family: 'Inter' }
                        }
                    }
                }
            }
        });
    }
}

// ==========================================
// FORMAT CURRENCY VNĐ
// ==========================================
function formatCurrency(amount) {
    return new Intl.NumberFormat('vi-VN', {
        style: 'currency',
        currency: 'VND'
    }).format(amount);
}
