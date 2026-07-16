const SORT_OPTIONS = [
  { code: 'default', label: 'Featured' },
  { code: 'price_asc', label: 'Price: Low to High' },
  { code: 'price_desc', label: 'Price: High to Low' },
  { code: 'top_rated', label: 'Top Rated First' },
]

/**
 * "Sort By" dropdown. Sends the raw sort code to the backend - the
 * frontend never interprets what the sort actually means.
 */
export default function SortDropdown({ sortBy, onChange }) {
  return (
    <label className="sort-dropdown">
      <span className="sort-dropdown__label">Sort by</span>
      <select
        className="sort-dropdown__select"
        value={sortBy}
        onChange={(event) => onChange(event.target.value)}
      >
        {SORT_OPTIONS.map((option) => (
          <option key={option.code} value={option.code}>
            {option.label}
          </option>
        ))}
      </select>
    </label>
  )
}
