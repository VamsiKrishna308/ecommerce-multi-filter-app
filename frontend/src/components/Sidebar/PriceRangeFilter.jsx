const ABSOLUTE_MIN = 0
const ABSOLUTE_MAX = 1000
const STEP = 5

/**
 * Dual-point price range slider. Two native range inputs are stacked on the
 * same track; the visual fill between them is computed from their percentage
 * position. Reports the [min, max] bounds upward on every adjustment.
 */
export default function PriceRangeFilter({ minPrice, maxPrice, onChange }) {
  const currentMin = minPrice ?? ABSOLUTE_MIN
  const currentMax = maxPrice ?? ABSOLUTE_MAX

  const minPercent = ((currentMin - ABSOLUTE_MIN) / (ABSOLUTE_MAX - ABSOLUTE_MIN)) * 100
  const maxPercent = ((currentMax - ABSOLUTE_MIN) / (ABSOLUTE_MAX - ABSOLUTE_MIN)) * 100

  function handleMinChange(event) {
    const nextMin = Math.min(Number(event.target.value), currentMax - STEP)
    onChange(nextMin, currentMax)
  }

  function handleMaxChange(event) {
    const nextMax = Math.max(Number(event.target.value), currentMin + STEP)
    onChange(currentMin, nextMax)
  }

  return (
    <div className="filter-block">
      <h3 className="filter-block__title">Price Range</h3>

      <div className="price-values">
        <span className="price-tag">${currentMin}</span>
        <span className="price-values__sep">–</span>
        <span className="price-tag">${currentMax}</span>
      </div>

      <div className="range-slider">
        <div className="range-slider__track" />
        <div
          className="range-slider__fill"
          style={{ left: `${minPercent}%`, width: `${Math.max(maxPercent - minPercent, 0)}%` }}
        />
        <input
          type="range"
          className="range-slider__input"
          min={ABSOLUTE_MIN}
          max={ABSOLUTE_MAX}
          step={STEP}
          value={currentMin}
          onChange={handleMinChange}
          aria-label="Minimum price"
        />
        <input
          type="range"
          className="range-slider__input"
          min={ABSOLUTE_MIN}
          max={ABSOLUTE_MAX}
          step={STEP}
          value={currentMax}
          onChange={handleMaxChange}
          aria-label="Maximum price"
        />
      </div>
    </div>
  )
}
