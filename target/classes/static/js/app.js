const API = '/api/v1/products';
const $ = (id) => document.getElementById(id);

async function request(url, options = {}) {
  const response = await fetch(url, {
    ...options,
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) }
  });
  if (!response.ok) {
    let message = `Request failed (${response.status})`;
    try {
      const body = await response.json();
      message = Object.values(body).join(', ') || body.error || message;
    } catch (_) {}
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}

function showAlert(message, type = 'success') {
  $('alertBox').innerHTML = `<div class="alert alert-${type} alert-dismissible fade show" role="alert">
    ${escapeHtml(message)}<button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button></div>`;
}
function escapeHtml(value) {
  return String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
}

async function loadProducts(url = API) {
  try {
    const products = await request(url);
    renderProducts(products);
    updateStats(products);
  } catch (error) {
    showAlert(error.message, 'danger');
    $('productTable').innerHTML = '<tr><td colspan="7" class="text-center">Unable to load products. Check the server and database.</td></tr>';
  }
}

function updateStats(products) {
  $('totalProducts').textContent = products.length;
  $('totalStock').textContent = products.reduce((sum, p) => sum + Number(p.quantity), 0);
  $('lowStock').textContent = products.filter(p => Number(p.quantity) < 5).length;
}

function renderProducts(products) {
  if (!products.length) {
    $('productTable').innerHTML = '<tr><td colspan="7" class="text-center text-muted">No products found.</td></tr>';
    return;
  }
  $('productTable').innerHTML = products.map(p => `
    <tr>
      <td>${p.productId}</td><td class="fw-semibold">${escapeHtml(p.productName)}</td>
      <td>${escapeHtml(p.category)}</td><td>₹${Number(p.price).toFixed(2)}</td><td>${p.quantity}</td>
      <td>${p.quantity < 5 ? '<span class="badge bg-danger">Low stock</span>' : '<span class="badge bg-success">In stock</span>'}</td>
      <td class="text-nowrap">
        <button class="btn btn-sm btn-outline-primary me-1" onclick="editProduct(${p.productId})">Edit</button>
        <button class="btn btn-sm btn-outline-danger" onclick="deleteProduct(${p.productId})">Delete</button>
      </td>
    </tr>`).join('');
}

$('productForm').addEventListener('submit', async (event) => {
  event.preventDefault();
  const id = $('productId').value;
  const product = {
    productName: $('productName').value.trim(),
    category: $('category').value.trim(),
    price: Number($('price').value),
    quantity: Number($('quantity').value)
  };
  if (!product.productName || !product.category || !Number.isFinite(product.price) ||
      product.price <= 0 || !Number.isInteger(product.quantity) || product.quantity < 0) {
    showAlert('Enter a name, category, price greater than zero and a non-negative whole quantity.', 'warning');
    return;
  }
  try {
    await request(id ? `${API}/${id}` : API, {
      method: id ? 'PUT' : 'POST', body: JSON.stringify(product)
    });
    showAlert(id ? 'Product updated successfully.' : 'Product added successfully.');
    resetForm();
    await loadProducts();
  } catch (error) { showAlert(error.message, 'danger'); }
});

async function editProduct(id) {
  try {
    const p = await request(`${API}/${id}`);
    $('productId').value = p.productId;
    $('productName').value = p.productName;
    $('category').value = p.category;
    $('price').value = p.price;
    $('quantity').value = p.quantity;
    $('formTitle').textContent = `Edit Product #${id}`;
    $('saveButton').textContent = 'Update Product';
    window.scrollTo({ top: 0, behavior: 'smooth' });
  } catch (error) { showAlert(error.message, 'danger'); }
}
async function deleteProduct(id) {
  if (!confirm(`Are you sure you want to delete product #${id}?`)) return;
  try {
    await request(`${API}/${id}`, { method: 'DELETE' });
    showAlert('Product deleted successfully.');
    await loadProducts();
  } catch (error) { showAlert(error.message, 'danger'); }
}
function resetForm() {
  $('productForm').reset();
  $('productId').value = '';
  $('formTitle').textContent = 'Add New Product';
  $('saveButton').textContent = 'Save Product';
}
$('resetButton').addEventListener('click', resetForm);
$('allButton').addEventListener('click', () => loadProducts());
$('searchButton').addEventListener('click', () => {
  const keyword = $('searchInput').value.trim();
  if (!keyword) return loadProducts();
  loadProducts(`${API}/reports/search?${new URLSearchParams({ keyword })}`);
});
$('categoryButton').addEventListener('click', () => {
  const category = $('categoryFilter').value.trim();
  if (!category) return showAlert('Enter a category to filter.', 'warning');
  loadProducts(`${API}/reports/category?${new URLSearchParams({ category })}`);
});
$('priceButton').addEventListener('click', () => {
  const minPrice = $('minPriceFilter').value;
  if (!minPrice || Number(minPrice) <= 0) return showAlert('Enter a minimum price greater than zero.', 'warning');
  loadProducts(`${API}/reports/price?${new URLSearchParams({ minPrice })}`);
});
$('topButton').addEventListener('click', () => {
  const limit = Number($('topLimit').value);
  if (!Number.isInteger(limit) || limit < 1 || limit > 100) return showAlert('Top stock limit must be from 1 to 100.', 'warning');
  loadProducts(`${API}/reports/top-stock?${new URLSearchParams({ limit })}`);
});

loadProducts();
