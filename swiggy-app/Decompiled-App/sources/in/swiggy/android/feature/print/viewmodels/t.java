package in.swiggy.android.feature.print.viewmodels;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements androidx.viewpager2.widget.k, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f49841a;

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        ((u) this.f49841a).invoke(obj);
    }

    @Override // androidx.viewpager2.widget.k
    public void c(View view, float f2) {
        v vVar = (v) this.f49841a;
        float fFloatValue = ((Number) vVar.n.getF87262a()).floatValue() + vVar.f49850k;
        float fAbs = ((1.0f - Math.abs(f2)) * 0.2f) + 0.8f;
        view.setScaleX(fAbs);
        view.setScaleY(fAbs);
        view.setAlpha(((1.0f - Math.abs(f2)) * 0.5f) + 0.5f);
        view.setTranslationX((-fFloatValue) * f2);
    }
}
