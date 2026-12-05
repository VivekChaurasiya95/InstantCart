package androidx.compose.ui.unit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8724a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.unit.fontscaling.a f8725c;

    public f(float f2, float f3, androidx.compose.ui.unit.fontscaling.a aVar) {
        this.f8724a = f2;
        this.b = f3;
        this.f8725c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f8724a, fVar.f8724a) == 0 && Float.compare(this.b, fVar.b) == 0 && this.f8725c.equals(fVar.f8725c);
    }

    public final int hashCode() {
        return this.f8725c.hashCode() + a1.c(this.b, Float.hashCode(this.f8724a) * 31, 31);
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f8724a;
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return com.google.android.gms.dynamite.f.F0(4294967296L, this.f8725c.convertDpToSp(f2));
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.b;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f8724a + ", fontScale=" + this.b + ", converter=" + this.f8725c + ')';
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        if (p.a(o.b(j2), 4294967296L)) {
            return this.f8725c.convertSpToDp(o.c(j2));
        }
        defpackage.e.f("Only Sp can convert to Px");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }
}
