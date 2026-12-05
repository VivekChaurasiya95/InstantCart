package in.swiggy.android.commonsui.utils.itemanimators;

import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends in.swiggy.android.widgetlist.menufooter.di.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f32635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f32636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w1 f32637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f32638i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f32639j;

    public g(a aVar, h hVar, f1 f1Var, w1 w1Var, View view) {
        this.f32639j = aVar;
        this.f32635f = hVar;
        this.f32636g = f1Var;
        this.f32637h = w1Var;
        this.f32638i = view;
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        this.f32636g.e(null);
        w1 w1Var = this.f32637h;
        a aVar = this.f32639j;
        aVar.o(w1Var);
        WeakHashMap weakHashMap = x0.f10008a;
        View view2 = this.f32638i;
        view2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        h hVar = this.f32635f;
        aVar.c(hVar.b);
        aVar.r.remove(hVar.b);
        aVar.p();
    }

    @Override // androidx.core.view.g1
    public final void onAnimationStart(View view) {
    }
}
