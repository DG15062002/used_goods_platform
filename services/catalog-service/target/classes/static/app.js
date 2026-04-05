const STORAGE_KEY = "usedgoods.sellerId";

function getOrCreateSellerId() {
  let id = localStorage.getItem(STORAGE_KEY);
  if (!id) {
    id = crypto.randomUUID();
    localStorage.setItem(STORAGE_KEY, id);
  }
  return id;
}

function buildAttributes(form) {
  const brand = form.brand.value.trim();
  const condition = form.condition.value.trim();
  const attrs = {};
  if (brand) attrs.brand = brand;
  if (condition) attrs.condition = condition;
  return attrs;
}

async function createListing(form) {
  const priceRaw = form.price.value.trim();
  const price = priceRaw === "" ? null : Number(priceRaw);
  const body = {
    sellerId: getOrCreateSellerId(),
    category: form.category.value,
    title: form.title.value.trim(),
    description: form.description.value.trim(),
    price,
    attributes: buildAttributes(form),
  };

  const res = await fetch("/api/v1/listings", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(body),
  });

  if (!res.ok) {
    const text = await res.text();
    throw new Error(text || res.statusText);
  }
  return res.json();
}

function buildQuery(filters) {
  const params = new URLSearchParams();
  const cat = filters.filterCategory.value;
  const min = filters.minPrice.value.trim();
  const max = filters.maxPrice.value.trim();
  if (cat) params.set("category", cat);
  if (min) params.set("minPrice", min);
  if (max) params.set("maxPrice", max);
  const q = params.toString();
  return q ? `?${q}` : "";
}

async function loadListings(filtersForm) {
  const q = buildQuery(filtersForm);
  const res = await fetch(`/api/v1/listings${q}`);
  if (!res.ok) throw new Error(await res.text());
  return res.json();
}

function renderListings(container, items) {
  container.innerHTML = "";
  if (!items.length) {
    container.innerHTML = "<li class=\"empty\">No listings match.</li>";
    return;
  }

  for (const item of items) {
    const li = document.createElement("li");
    li.className = "listing-card";
    const attrs = item.attributes && Object.keys(item.attributes).length
      ? Object.entries(item.attributes)
          .map(([k, v]) => `<span class=\"tag\">${escapeHtml(k)}: ${escapeHtml(String(v))}</span>`)
          .join(" ")
      : "<span class=\"tag muted\">no extra attributes</span>";

    li.innerHTML = `
      <div class="listing-top">
        <strong>${escapeHtml(item.title)}</strong>
        <span class="price">$${escapeHtml(String(item.price))}</span>
      </div>
      <div class="meta">
        <span class="pill">${escapeHtml(item.category)}</span>
        <span class="muted">${escapeHtml(item.status)}</span>
      </div>
      <p class="desc">${escapeHtml(item.description)}</p>
      <div class="attrs">${attrs}</div>
      <p class="id-line muted">id: <code>${escapeHtml(item.id)}</code></p>
    `;
    container.appendChild(li);
  }
}

function escapeHtml(s) {
  return s
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll("\"", "&quot;");
}

const createForm = document.getElementById("create-form");
const createStatus = document.getElementById("create-status");
const filterForm = document.getElementById("filter-form");
const listStatus = document.getElementById("list-status");
const listingsEl = document.getElementById("listings");

createForm.addEventListener("submit", async (e) => {
  e.preventDefault();
  createStatus.textContent = "Creating…";
  createStatus.className = "status";
  try {
    await createListing(createForm);
    createStatus.textContent = "Created.";
    createStatus.className = "status ok";
    createForm.reset();
    await refresh();
  } catch (err) {
    createStatus.textContent = err.message || "Failed.";
    createStatus.className = "status err";
  }
});

filterForm.addEventListener("submit", async (e) => {
  e.preventDefault();
  await refresh();
});

document.getElementById("refresh").addEventListener("click", refresh);

async function refresh() {
  listStatus.textContent = "Loading…";
  listStatus.className = "status";
  try {
    const data = await loadListings(filterForm);
    renderListings(listingsEl, data);
    listStatus.textContent = `${data.length} listing(s).`;
    listStatus.className = "status ok";
  } catch (err) {
    listStatus.textContent = err.message || "Failed to load.";
    listStatus.className = "status err";
  }
}

refresh();
