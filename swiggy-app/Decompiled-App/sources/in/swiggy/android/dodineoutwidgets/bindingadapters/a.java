package in.swiggy.android.dodineoutwidgets.bindingadapters;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46531a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46534e;

    public a(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
        int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
        this.f46531a = dimensionPixelSize;
        this.b = dimensionPixelSize2;
        this.f46532c = dimensionPixelSize3;
        this.f46533d = dimensionPixelSize4;
        this.f46534e = dimensionPixelSize5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f46531a == aVar.f46531a && this.b == aVar.b && this.f46532c == aVar.f46532c && this.f46533d == aVar.f46533d && this.f46534e == aVar.f46534e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46534e) + l.b(this.f46533d, l.b(this.f46532c, l.b(this.b, Integer.hashCode(this.f46531a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ChipDimensions(heightPx=", ", hPaddingPx=", this.f46531a, this.b, ", vPaddingPx=");
        l.B(this.f46532c, this.f46533d, ", logoSizePx=", ", logoTextGapPx=", sbU);
        return l.r(sbU, this.f46534e, ")");
    }
}
