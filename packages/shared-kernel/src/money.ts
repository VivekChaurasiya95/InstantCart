/**
 * Immutable integer-minor-unit Money value object (e.g., paise for INR).
 * Avoids floating-point rounding drift across pricing, taxes, coupons, and splits.
 */
export class Money {
  readonly minor: number;
  readonly currency: string;

  private constructor(minor: number, currency: string) {
    if (!Number.isSafeInteger(minor)) {
      throw new Error(`Money minor units must be a safe integer, got: ${minor}`);
    }
    if (!currency || currency.length !== 3) {
      throw new Error(`Currency must be a 3-letter ISO code, got: ${currency}`);
    }
    this.minor = minor;
    this.currency = currency.toUpperCase();
  }

  static of(minor: number, currency = "INR"): Money {
    return new Money(minor, currency);
  }

  static zero(currency = "INR"): Money {
    return new Money(0, currency);
  }

  static fromMajor(major: number, currency = "INR"): Money {
    return new Money(Math.round(major * 100), currency);
  }

  private assertSameCurrency(other: Money): void {
    if (this.currency !== other.currency) {
      throw new Error(`Currency mismatch: ${this.currency} vs ${other.currency}`);
    }
  }

  add(other: Money): Money {
    this.assertSameCurrency(other);
    return new Money(this.minor + other.minor, this.currency);
  }

  subtract(other: Money): Money {
    this.assertSameCurrency(other);
    return new Money(this.minor - other.minor, this.currency);
  }

  multiply(factor: number): Money {
    return new Money(Math.round(this.minor * factor), this.currency);
  }

  /**
   * Distributes `this.minor` proportionally across `weights` without losing or creating paise.
   */
  allocate(weights: readonly number[]): Money[] {
    if (weights.length === 0) {
      throw new Error("Cannot allocate Money across empty weights");
    }
    const totalWeight = weights.reduce((acc, w) => acc + w, 0);
    if (totalWeight <= 0) {
      throw new Error("Total allocation weight must be positive");
    }

    let remainder = this.minor;
    const shares = weights.map((w) => {
      const share = Math.trunc((this.minor * w) / totalWeight);
      remainder -= share;
      return share;
    });

    const step = remainder >= 0 ? 1 : -1;
    let i = 0;
    while (remainder !== 0) {
      shares[i] = (shares[i] ?? 0) + step;
      remainder -= step;
      i = (i + 1) % shares.length;
    }

    return shares.map((s) => new Money(s, this.currency));
  }

  format(): string {
    const major = (this.minor / 100).toFixed(2);
    return this.currency === "INR" ? `₹${major}` : `${this.currency} ${major}`;
  }

  equals(other: Money): boolean {
    return this.minor === other.minor && this.currency === other.currency;
  }
}

