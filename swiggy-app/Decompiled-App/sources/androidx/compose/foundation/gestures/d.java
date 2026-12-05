package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {
    @Override // androidx.compose.foundation.gestures.c
    public final float a(float f2, float f3, float f4) {
        float fAbs = Math.abs((f3 + f2) - f2);
        boolean z = fAbs <= f4;
        float f5 = (0.3f * f4) - (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * fAbs);
        float f6 = f4 - f5;
        if (z && f6 < fAbs) {
            f5 = f4 - fAbs;
        }
        return f2 - f5;
    }
}
