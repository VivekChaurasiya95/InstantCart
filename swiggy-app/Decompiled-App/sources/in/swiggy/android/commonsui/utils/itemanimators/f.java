package in.swiggy.android.commonsui.utils.itemanimators;

import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends in.swiggy.android.widgetlist.menufooter.di.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f32631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f32632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w1 f32633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f32634i;

    public f(a aVar, h hVar, f1 f1Var, w1 w1Var) {
        this.f32634i = aVar;
        this.f32631f = hVar;
        this.f32632g = f1Var;
        this.f32633h = w1Var;
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        this.f32632g.e(null);
        w1 w1Var = this.f32633h;
        a aVar = this.f32634i;
        aVar.o(w1Var);
        WeakHashMap weakHashMap = x0.f10008a;
        view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        h hVar = this.f32631f;
        aVar.c(hVar.f32640a);
        aVar.r.remove(hVar.f32640a);
        aVar.p();
    }

    @Override // androidx.core.view.g1
    public final void onAnimationStart(View view) {
    }
}
