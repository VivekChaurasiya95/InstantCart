package androidx.compose.foundation;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements androidx.compose.ui.graphics.z0 {
    public static final z0 b = new z0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f5334c = new z0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5335a;

    public /* synthetic */ z0(int i2) {
        this.f5335a = i2;
    }

    @Override // androidx.compose.ui.graphics.z0
    public final androidx.compose.ui.graphics.i0 a(long j2, LayoutDirection layoutDirection, androidx.compose.ui.unit.d dVar) {
        switch (this.f5335a) {
            case 0:
                float fS = dVar.S(30.0f);
                return new androidx.compose.ui.graphics.p0(new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -fS, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) + fS));
            default:
                float fS2 = dVar.S(30.0f);
                return new androidx.compose.ui.graphics.p0(new androidx.compose.ui.geometry.c(-fS2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (j2 >> 32)) + fS2, Float.intBitsToFloat((int) (j2 & 4294967295L))));
        }
    }
}
