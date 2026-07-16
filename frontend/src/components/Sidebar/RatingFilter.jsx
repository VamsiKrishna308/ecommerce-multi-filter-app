const RATING_OPTIONS = [5, 4, 3, 2, 1]

/**
 * Minimum star rating selector, rendered as radio buttons (only one
 * threshold can be active at a time). Selecting the already-active
 * option clears the rating filter entirely.
 */
export default function RatingFilter({ minRating, onChange }) {
  return (
    <div className="filter-block">
      <h3 className="filter-block__title">Minimum Rating</h3>
      <div className="filter-block__options">
        {RATING_OPTIONS.map((stars) => (
          <label key={stars} className="radio-row">
            <input
              type="radio"
              name="minRating"
              checked={minRating === stars}
              onChange={() => onChange(minRating === stars ? null : stars)}
            />
            <span className="radio-row__box" aria-hidden="true" />
            <span className="radio-row__stars" aria-hidden="true">
              {'★'.repeat(stars)}
              <span className="radio-row__stars--muted">{'★'.repeat(5 - stars)}</span>
            </span>
            <span className="radio-row__label">&amp; up</span>
          </label>
        ))}
      </div>
    </div>
  )
}
