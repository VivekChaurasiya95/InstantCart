package androidx.compose.foundation.gestures;

import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes.dex */
public final class k implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f3386a;

    public k(l lVar) {
        this.f3386a = lVar;
    }

    @Override // androidx.compose.foundation.gestures.v0
    public final float a(float f2) {
        if (Float.isNaN(f2)) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        l lVar = this.f3386a;
        float fFloatValue = ((Number) lVar.f3390a.invoke(Float.valueOf(f2))).floatValue();
        ((w2) lVar.f3393e).setValue(Boolean.valueOf(fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        ((w2) lVar.f3394f).setValue(Boolean.valueOf(fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        return fFloatValue;
    }
}
