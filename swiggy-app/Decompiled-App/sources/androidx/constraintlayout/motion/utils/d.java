package androidx.constraintlayout.motion.utils;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f9204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.constraintlayout.widget.a f9205h;

    @Override // androidx.constraintlayout.motion.utils.g
    public final void c(androidx.constraintlayout.widget.a aVar) {
        this.f9205h = aVar;
    }

    @Override // androidx.constraintlayout.motion.utils.g
    public final void d(View view, float f2) {
        float[] fArr = this.f9204g;
        fArr[0] = a(f2);
        com.facebook.appevents.ml.g.N(this.f9205h, view, fArr);
    }
}
