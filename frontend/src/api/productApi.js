const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api'

/**
 * Builds a query string from the active filter/sort state.
 * Only includes parameters that are actually set, so the frontend never
 * has to reason about "empty means match all" - the backend already
 * handles that graceful null-handling on its own.
 */
function buildQueryParams({ categories, minPrice, maxPrice, minRating, sortBy }) {
  const params = new URLSearchParams()

  if (categories && categories.length > 0) {
    params.set('categories', categories.join(','))
  }
  if (minPrice !== null && minPrice !== undefined) {
    params.set('minPrice', minPrice)
  }
  if (maxPrice !== null && maxPrice !== undefined) {
    params.set('maxPrice', maxPrice)
  }
  if (minRating !== null && minRating !== undefined) {
    params.set('minRating', minRating)
  }
  if (sortBy) {
    params.set('sortBy', sortBy)
  }

  return params.toString()
}

/**
 * Fetches products matching the given filter/sort criteria.
 * Throws an Error with a user-facing message on failure so the UI layer
 * can display it without needing to know about HTTP/response details.
 */
export async function fetchProducts(filterState) {
  const queryString = buildQueryParams(filterState)
  const url = `${API_BASE_URL}/products${queryString ? `?${queryString}` : ''}`

  const response = await fetch(url)

  if (!response.ok) {
    const errorBody = await safeParseJson(response)
    throw new Error(errorBody?.message || 'Failed to load products. Please try again.')
  }

  return response.json()
}

/**
 * Fetches the distinct list of categories available in the inventory.
 */
export async function fetchCategories() {
  const response = await fetch(`${API_BASE_URL}/products/categories`)

  if (!response.ok) {
    throw new Error('Failed to load categories.')
  }

  return response.json()
}

async function safeParseJson(response) {
  try {
    return await response.json()
  } catch {
    return null
  }
}
