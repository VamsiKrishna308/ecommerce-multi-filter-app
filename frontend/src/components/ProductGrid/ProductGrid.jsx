import ProductCard from './ProductCard.jsx'
import EmptyState from './EmptyState.jsx'
import SortDropdown from '../SortDropdown.jsx'

/**
 * The main right-hand inventory panel: result count + sort dropdown header,
 * followed by either the product grid or the "no matches" empty state.
 * Purely presentational - products already arrive filtered and sorted
 * from the backend.
 */
export default function ProductGrid({ products, totalCount, sortBy, onSortChange, onReset, isLoading, error }) {
  return (
    <section className="inventory">
      <div className="inventory__header">
        <p className="inventory__count">
          {isLoading ? 'Loading products…' : `${totalCount} ${totalCount === 1 ? 'item' : 'items'} found`}
        </p>
        <SortDropdown sortBy={sortBy} onChange={onSortChange} />
      </div>

      {error && <p className="inventory__error">{error}</p>}

      {!error && !isLoading && products.length === 0 && <EmptyState onReset={onReset} />}

      {!error && products.length > 0 && (
        <div className="product-grid">
          {products.map((product) => (
            <ProductCard key={product.id} product={product} />
          ))}
        </div>
      )}
    </section>
  )
}
