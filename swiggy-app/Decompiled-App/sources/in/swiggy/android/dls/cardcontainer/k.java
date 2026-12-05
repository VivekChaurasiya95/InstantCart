package in.swiggy.android.dls.cardcontainer;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {
    public final CardThemeColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f44056c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(CardThemeColor cardThemeColor, float f2) {
        super(f2);
        cardThemeColor.getClass();
        this.b = cardThemeColor;
        this.f44056c = f2;
    }

    @Override // in.swiggy.android.dls.cardcontainer.p
    public final float a() {
        return this.f44056c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.b == kVar.b && Float.compare(this.f44056c, kVar.f44056c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f44056c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Custom(color=" + this.b + ", width=" + this.f44056c + ")";
    }

    public /* synthetic */ k(CardThemeColor cardThemeColor) {
        this(cardThemeColor, 1.0f);
    }
}
