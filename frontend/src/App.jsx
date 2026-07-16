import { useEffect, useState, useCallback } from 'react'
import Sidebar from './components/Sidebar/Sidebar.jsx'
import ProductGrid from './components/ProductGrid/ProductGrid.jsx'
import { fetchProducts, fetchCategories } from './api/productApi.js'

const INITIAL_FILTERS = {
  categories: [],
  minPrice: null,
  maxPrice: null,
  minRating: null,
  sortBy: 'default',
}

export default function App() {
  const [categories, setCategories] = useState([])
  const [filters, setFilters] = useState(INITIAL_FILTERS)
  const [products, setProducts] = useState([])
  const [totalCount, setTotalCount] = useState(0)
  const [isLoading, setIsLoading] = useState(true)
  const [error, setError] = useState(null)

  // Load the category list once on mount to populate the sidebar checklist.
  useEffect(() => {
    fetchCategories()
      .then(setCategories)
      .catch(() => setCategories([]))
  }, [])

  // Instant state feedback: every filter/sort change re-queries the backend,
  // which owns all filtering, sorting, and validation logic.
  useEffect(() => {
    let isCancelled = false
    setIsLoading(true)
    setError(null)

    fetchProducts(filters)
      .then((data) => {
        if (isCancelled) return
        setProducts(data.products)
        setTotalCount(data.totalCount)
      })
      .catch((err) => {
        if (isCancelled) return
        setError(err.message)
        setProducts([])
        setTotalCount(0)
      })
      .finally(() => {
        if (!isCancelled) setIsLoading(false)
      })

    return () => {
      isCancelled = true
    }
  }, [filters])

  const toggleCategory = useCallback((category) => {
    setFilters((prev) => {
      const isSelected = prev.categories.includes(category)
      const nextCategories = isSelected
        ? prev.categories.filter((c) => c !== category)
        : [...prev.categories, category]
      return { ...prev, categories: nextCategories }
    })
  }, [])

  const handlePriceChange = useCallback((minPrice, maxPrice) => {
    setFilters((prev) => ({ ...prev, minPrice, maxPrice }))
  }, [])

  const handleRatingChange = useCallback((minRating) => {
    setFilters((prev) => ({ ...prev, minRating }))
  }, [])

  const handleSortChange = useCallback((sortBy) => {
    setFilters((prev) => ({ ...prev, sortBy }))
  }, [])

  const handleResetFilters = useCallback(() => {
    setFilters(INITIAL_FILTERS)
  }, [])

  const hasActiveFilters =
    filters.categories.length > 0 ||
    filters.minPrice !== null ||
    filters.maxPrice !== null ||
    filters.minRating !== null

  return (
    <div className="app-shell">
      <header className="app-header">
        <span className="app-header__mark">MRKT</span>
        <span className="app-header__tagline">Product Catalog</span>
      </header>

      <div className="app-layout">
        <Sidebar
          categories={categories}
          filters={filters}
          onToggleCategory={toggleCategory}
          onPriceChange={handlePriceChange}
          onRatingChange={handleRatingChange}
          onResetFilters={handleResetFilters}
          hasActiveFilters={hasActiveFilters}
        />

        <ProductGrid
          products={products}
          totalCount={totalCount}
          sortBy={filters.sortBy}
          onSortChange={handleSortChange}
          onReset={handleResetFilters}
          isLoading={isLoading}
          error={error}
        />
      </div>
    </div>
  )
}
