package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3559a;

    public /* synthetic */ e(int i2) {
        this.f3559a = i2;
    }

    @Override // androidx.compose.foundation.layout.j
    public final void a(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, int[] iArr2) {
        switch (this.f3559a) {
            case 0:
                k.p(i2, iArr, iArr2, false);
                break;
            case 1:
                k.q(i2, iArr, iArr2, false);
                break;
            case 2:
                k.r(i2, iArr, iArr2, false);
                break;
            default:
                k.s(i2, iArr, iArr2, false);
                break;
        }
    }

    @Override // androidx.compose.foundation.layout.g, androidx.compose.foundation.layout.j
    public final float e() {
        switch (this.f3559a) {
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final String toString() {
        switch (this.f3559a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }

    @Override // androidx.compose.foundation.layout.g
    public final void z(androidx.compose.ui.unit.d dVar, int i2, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.f3559a) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    k.p(i2, iArr, iArr2, true);
                } else {
                    k.p(i2, iArr, iArr2, false);
                }
                break;
            case 1:
                if (layoutDirection != LayoutDirection.Ltr) {
                    k.q(i2, iArr, iArr2, true);
                } else {
                    k.q(i2, iArr, iArr2, false);
                }
                break;
            case 2:
                if (layoutDirection != LayoutDirection.Ltr) {
                    k.r(i2, iArr, iArr2, true);
                } else {
                    k.r(i2, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    k.s(i2, iArr, iArr2, true);
                } else {
                    k.s(i2, iArr, iArr2, false);
                }
                break;
        }
    }
}
