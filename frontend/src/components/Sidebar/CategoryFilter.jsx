/**
 * Renders the category checklist. Purely presentational - it only reports
 * user interactions upward; the parent owns the actual filter state.
 */
export default function CategoryFilter({ categories, selectedCategories, onToggle }) {
  return (
    <div className="filter-block">
      <h3 className="filter-block__title">Category</h3>
      <div className="filter-block__options">
        {categories.map((category) => {
          const isChecked = selectedCategories.includes(category)
          return (
            <label key={category} className="checkbox-row">
              <input
                type="checkbox"
                checked={isChecked}
                onChange={() => onToggle(category)}
              />
              <span className="checkbox-row__box" aria-hidden="true" />
              <span className="checkbox-row__label">{category}</span>
            </label>
          )
        })}
        {categories.length === 0 && (
          <p className="filter-block__empty">No categories available</p>
        )}
      </div>
    </div>
  )
}
