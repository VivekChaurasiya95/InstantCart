package in.swiggy.android.mxn.grid.model;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridScrollEffectConfig$EffectType f59422a;
    public final int b;

    public b(GridScrollEffectConfig$EffectType gridScrollEffectConfig$EffectType, int i2) {
        gridScrollEffectConfig$EffectType.getClass();
        this.f59422a = gridScrollEffectConfig$EffectType;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f59422a == bVar.f59422a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f59422a.hashCode() * 31);
    }

    public final String toString() {
        return "GridScrollEffectConfig(effectType=" + this.f59422a + ", animationDurationMs=" + this.b + ")";
    }

    public /* synthetic */ b(GridScrollEffectConfig$EffectType gridScrollEffectConfig$EffectType) {
        this(gridScrollEffectConfig$EffectType, 0);
    }
}
