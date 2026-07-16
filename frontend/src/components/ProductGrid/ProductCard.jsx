function StarRating({ rating }) {
  const fullStars = Math.round(rating)
  return (
    <span className="star-rating" title={`${rating.toFixed(1)} out of 5`}>
      <span className="star-rating__filled">{'★'.repeat(fullStars)}</span>
      <span className="star-rating__empty">{'★'.repeat(5 - fullStars)}</span>
      <span className="star-rating__value">{rating.toFixed(1)}</span>
    </span>
  )
}

/**
 * A single product card in the inventory grid: thumbnail, name,
 * star rating, and a receipt-style price tag.
 */
export default function ProductCard({ product }) {
  return (
    <article className="product-card">
      <div className="product-card__image-wrap">
        <img
          src={product.imageUrl}
          alt={product.name}
          loading="lazy"
          className="product-card__image"
        />
        <span className="product-card__category">{product.category}</span>
      </div>

      <div className="product-card__body">
        <h3 className="product-card__name">{product.name}</h3>
        <StarRating rating={product.rating} />
      </div>

      <div className="product-card__footer">
        <span className="price-tag price-tag--card">${product.price.toFixed(2)}</span>
      </div>
    </article>
  )
}
