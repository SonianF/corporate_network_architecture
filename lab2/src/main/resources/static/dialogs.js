function toggleEditMode() {
    document.body.classList.toggle('edit-mode');
}
function openDialog(button) {
    const dialog = document.getElementById('recordDialog');
    const form = dialog.querySelector('form');
    form.reset();
    form.action = button.dataset.url;
    dialog.querySelector('h2').textContent = button.dataset.heading;
    for (const field of form.querySelectorAll('[data-field]')) {
        if (button.dataset[field.dataset.field] !== undefined) {
            field.value = button.dataset[field.dataset.field];
        }
    }
    dialog.showModal();
}
function closeDialog() {
    document.getElementById('recordDialog').close();
}
