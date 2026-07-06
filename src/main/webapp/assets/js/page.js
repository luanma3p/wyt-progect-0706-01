/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:29:21
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:29:24
 * @FilePath: \wyt-progect-0706-01\src\main\webapp\assets\js\page.js
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
/**
 * 通用分页组件
 * 依赖: Bootstrap 5
 */
class Pagination {
    constructor(containerId, options = {}) {
        this.container = document.getElementById(containerId);
        this.currentPage = options.currentPage || 1;
        this.totalPages = options.totalPages || 1;
        this.total = options.total || 0;
        this.onChange = options.onChange || function(page) {};
    }

    render() {
        if (!this.container) return;
        if (this.totalPages <= 1) {
            this.container.innerHTML = '';
            return;
        }

        let html = '<nav><ul class="pagination justify-content-center mb-0">';

        // 上一页
        html += `<li class="page-item ${this.currentPage <= 1 ? 'disabled' : ''}">
            <a class="page-link" href="javascript:void(0)" data-page="${this.currentPage - 1}">&laquo;</a></li>`;

        // 页码
        let startPage = Math.max(1, this.currentPage - 3);
        let endPage = Math.min(this.totalPages, this.currentPage + 3);

        if (startPage > 1) {
            html += `<li class="page-item"><a class="page-link" href="javascript:void(0)" data-page="1">1</a></li>`;
            if (startPage > 2) html += '<li class="page-item disabled"><span class="page-link">...</span></li>';
        }

        for (let i = startPage; i <= endPage; i++) {
            html += `<li class="page-item ${i === this.currentPage ? 'active' : ''}">
                <a class="page-link" href="javascript:void(0)" data-page="${i}">${i}</a></li>`;
        }

        if (endPage < this.totalPages) {
            if (endPage < this.totalPages - 1) html += '<li class="page-item disabled"><span class="page-link">...</span></li>';
            html += `<li class="page-item"><a class="page-link" href="javascript:void(0)" data-page="${this.totalPages}">${this.totalPages}</a></li>`;
        }

        // 下一页
        html += `<li class="page-item ${this.currentPage >= this.totalPages ? 'disabled' : ''}">
            <a class="page-link" href="javascript:void(0)" data-page="${this.currentPage + 1}">&raquo;</a></li>`;

        html += '</ul></nav>';
        this.container.innerHTML = html;

        const self = this;
        this.container.querySelectorAll('.page-link[data-page]').forEach(link => {
            link.addEventListener('click', function() {
                const page = parseInt(this.getAttribute('data-page'));
                if (page >= 1 && page <= self.totalPages && page !== self.currentPage) {
                    self.currentPage = page;
                    self.onChange(page);
                }
            });
        });
    }

    update(page, totalPages, total) {
        this.currentPage = page;
        this.totalPages = totalPages;
        this.total = total;
        this.render();
    }
}