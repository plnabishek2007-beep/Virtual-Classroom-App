function toggleSidebar(){document.querySelector('.sidebar')?.classList.toggle('open')}
document.addEventListener('DOMContentLoaded',()=>{document.querySelectorAll('[data-confirm]').forEach(el=>el.addEventListener('click',e=>{if(!confirm(el.dataset.confirm)){e.preventDefault()}}))})
