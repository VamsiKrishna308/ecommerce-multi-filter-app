/**
 * Rendered in place of the grid when the active filter combination
 * matches zero products.
 */
export default function EmptyState({ onReset }) {
  return (
    <div className="empty-state">
      <p className="empty-state__message">No items match your criteria.</p>
      <button type="button" className="button button--primary" onClick={onReset}>
        Reset filters
      </button>
    </div>
  )
}
