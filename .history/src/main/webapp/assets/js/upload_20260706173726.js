/**
 * 文件上传组件
 * 依赖: Bootstrap 5
 */
class ImageUploader {
    constructor(containerId, options = {}) {
        this.container = document.getElementById(containerId);
        this.maxFiles = options.maxFiles || 5;
        this.maxSize = options.maxSize || 5 * 1024 * 1024; // 5MB
        this.acceptTypes = options.acceptTypes || ['image/jpeg', 'image/png', 'image/gif', 'image/webp'];
        this.uploadedUrls = [];
        this.uploading = false;
        this.init();
    }

    init() {
        this.render();
        this.bindEvents();
    }

    render() {
        this.container.innerHTML = `
            <div class="upload-area border rounded-3 p-4 text-center" style="min-height: 130px; background: #fafbfc;">
                <div class="preview-container d-flex flex-wrap gap-2 mb-3" id="${this.container.id}-preview"></div>
                <label class="btn btn-outline-primary btn-sm">
                    <i class="bi bi-cloud-upload"></i> 选择图片
                    <input type="file" id="${this.container.id}-input"
                           accept="image/jpeg,image/png,image/gif,image/webp"
                           multiple hidden>
                </label>
                <small class="text-muted d-block mt-2">支持 JPG/PNG/GIF/WebP，单张不超过2MB，最多${this.maxFiles}张</small>
                <div class="upload-progress mt-2 d-none" id="${this.container.id}-progress">
                    <div class="progress" style="height: 5px;">
                        <div class="progress-bar progress-bar-striped progress-bar-animated" style="width: 0%"></div>
                    </div>
                </div>
            </div>`;
    }

    bindEvents() {
        const input = document.getElementById(`${this.container.id}-input`);
        input.addEventListener('change', (e) => this.handleFiles(e.target.files));
    }

    handleFiles(files) {
        const remaining = this.maxFiles - this.uploadedUrls.length;
        const toUpload = Array.from(files).slice(0, remaining);

        if (files.length > remaining) {
            showToast(`最多只能上传${this.maxFiles}张图片，已自动截取前${remaining}张`, 'warning');
        }

        toUpload.forEach(file => {
            if (!this.acceptTypes.includes(file.type)) {
                showToast('不支持的文件类型: ' + file.name, 'warning');
                return;
            }
            if (file.size > this.maxSize) {
                showToast('文件过大: ' + file.name + ' (超过2MB)', 'warning');
                return;
            }
            this.uploadFile(file);
        });
    }

    async uploadFile(file) {
        this.uploading = true;
        const formData = new FormData();
        formData.append('file', file);

        const progressBar = document.querySelector(`#${this.container.id}-progress .progress-bar`);
        const progressDiv = document.getElementById(`${this.container.id}-progress`);
        if (progressDiv) progressDiv.classList.remove('d-none');
        if (progressBar) progressBar.style.width = '50%';

        try {
            const result = await ApiClient.upload('/api/file/upload', formData);
            if (result && result.code === 200) {
                this.uploadedUrls.push(result.data.url);
                this.updatePreview();
                showToast('图片上传成功', 'success');
            } else {
                showToast('上传失败: ' + (result ? result.message : '未知错误'), 'error');
            }
        } catch (error) {
            showToast('上传失败: ' + file.name, 'error');
        } finally {
            this.uploading = false;
            if (progressDiv) progressDiv.classList.add('d-none');
            if (progressBar) progressBar.style.width = '0%';
        }
    }

    updatePreview() {
        const preview = document.getElementById(`${this.container.id}-preview`);
        preview.innerHTML = this.uploadedUrls.map((url, index) => `
            <div class="position-relative" style="width: 100px; height: 100px;">
                <img src="${url}" class="border rounded-2 w-100 h-100" style="object-fit: cover;">
                <button type="button" class="btn-close position-absolute top-0 end-0 bg-danger bg-opacity-75 rounded-circle p-1"
                        style="width: 18px; height: 18px; font-size: 8px; margin: 2px;"
                        onclick="window._uploader_${this.container.id}.removeUrl(${index})"></button>
            </div>
        `).join('');
        window['_uploader_' + this.container.id] = this;
    }

    removeUrl(index) {
        this.uploadedUrls.splice(index, 1);
        this.updatePreview();
    }

    getUrls() {
        return [...this.uploadedUrls];
    }

    clear() {
        this.uploadedUrls = [];
        this.updatePreview();
    }
}