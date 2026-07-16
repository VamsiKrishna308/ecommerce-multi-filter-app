import CategoryFilter from './CategoryFilter.jsx'
import PriceRangeFilter from './PriceRangeFilter.jsx'
import RatingFilter from './RatingFilter.jsx'

/**
 * Sticky sidebar panel housing the three filter groups. Stateless -
 * all filter state and handlers are owned by App and passed down.
 */
export default function Sidebar({
  categories,
  filters,
  onToggleCategory,
  onPriceChange,
  onRatingChange,
  onResetFilters,
  hasActiveFilters,
}) {
  return (
    <aside className="sidebar">
      <div className="sidebar__header">
        <span className="sidebar__eyebrow">Filters</span>
        {hasActiveFilters && (
          <button type="button" className="link-button" onClick={onResetFilters}>
            Clear all
          </button>
        )}
      </div>

      <CategoryFilter
        categories={categories}
        selectedCategories={filters.categories}
        onToggle={onToggleCategory}
      />

      <PriceRangeFilter
        minPrice={filters.minPrice}
        maxPrice={filters.maxPrice}
        onChange={onPriceChange}
      />

      <RatingFilter minRating={filters.minRating} onChange={onRatingChange} />
    </aside>
  )
}
