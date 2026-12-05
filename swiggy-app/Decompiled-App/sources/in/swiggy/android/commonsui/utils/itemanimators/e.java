package in.swiggy.android.commonsui.utils.itemanimators;

import android.view.View;
import androidx.core.view.f1;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends in.swiggy.android.widgetlist.menufooter.di.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f32626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f32627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f32628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f32629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f32630j;

    public e(a aVar, w1 w1Var, int i2, int i3, f1 f1Var) {
        this.f32630j = aVar;
        this.f32626f = w1Var;
        this.f32627g = i2;
        this.f32628h = i3;
        this.f32629i = f1Var;
    }

    @Override // in.swiggy.android.widgetlist.menufooter.di.a, androidx.core.view.g1
    public final void onAnimationCancel(View view) {
        if (this.f32627g != 0) {
            WeakHashMap weakHashMap = x0.f10008a;
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (this.f32628h != 0) {
            WeakHashMap weakHashMap2 = x0.f10008a;
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        this.f32629i.e(null);
        a aVar = this.f32630j;
        w1 w1Var = this.f32626f;
        aVar.c(w1Var);
        aVar.p.remove(w1Var);
        aVar.p();
    }

    @Override // androidx.core.view.g1
    public final void onAnimationStart(View view) {
    }
}
