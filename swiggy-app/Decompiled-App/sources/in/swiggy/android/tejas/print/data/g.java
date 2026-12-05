package in.swiggy.android.tejas.print.data;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends f {
    private final int currentValue;
    private final int maxValue;
    private final int minValue;

    public g(int i2, int i3, int i4) {
        super(0);
        this.currentValue = i2;
        this.minValue = i3;
        this.maxValue = i4;
    }

    public final int a() {
        return this.currentValue;
    }

    public final int b() {
        return this.maxValue;
    }

    public final int c() {
        return this.minValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.currentValue == gVar.currentValue && this.minValue == gVar.minValue && this.maxValue == gVar.maxValue;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxValue) + androidx.camera.camera2.internal.l.b(this.minValue, Integer.hashCode(this.currentValue) * 31, 31);
    }

    public final String toString() {
        int i2 = this.currentValue;
        int i3 = this.minValue;
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("StepperConfig(currentValue=", ", minValue=", i2, i3, ", maxValue="), this.maxValue, ")");
    }
}
