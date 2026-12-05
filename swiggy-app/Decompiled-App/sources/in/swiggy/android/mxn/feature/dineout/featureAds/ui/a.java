package in.swiggy.android.mxn.feature.dineout.featureAds.ui;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.databinding.q;
import androidx.recyclerview.widget.v0;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58589a;
    public final /* synthetic */ AnimatedFeaturedDineoutWidget b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mxn.feature.dineout.featureAds.model.a f58590c;

    public a(AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget, in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar) {
        this.f58589a = 1;
        this.b = animatedFeaturedDineoutWidget;
        this.f58590c = aVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        q qVar;
        ObservableBoolean observableBoolean;
        int i3 = this.f58589a;
        AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = this.b;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = this.f58590c;
        switch (i3) {
            case 0:
                boolean z = aVar.f58569j.b;
                in.swiggy.android.mxn.databinding.a aVar2 = animatedFeaturedDineoutWidget.f58583k;
                int currentItem = aVar2.y.getCurrentItem();
                v0 adapter = aVar2.y.getAdapter();
                Object objW = null;
                in.swiggy.android.commonsui.ui.binding.a aVar3 = adapter instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter : null;
                if (aVar3 != null && (qVar = aVar3.f32406i) != null) {
                    int size = qVar.size();
                    if (aVar3.f32403f) {
                        currentItem %= size;
                    }
                    objW = CollectionsKt.W(currentItem, qVar);
                }
                AnimatedFeaturedDineoutWidget.s(objW, z, animatedFeaturedDineoutWidget.f58583k.y.getCurrentItem());
                break;
            case 1:
                Object currentVisibleItem = animatedFeaturedDineoutWidget.getCurrentVisibleItem();
                if (currentVisibleItem instanceof in.swiggy.android.mxn.feature.reels.b) {
                    if ((!aVar.f58571l.b) && (observableBoolean = aVar.f58569j) != null && observableBoolean.b) {
                        ((in.swiggy.android.mxn.feature.reels.b) currentVisibleItem).w(animatedFeaturedDineoutWidget.f58583k.y.getCurrentItem());
                    } else {
                        ((in.swiggy.android.mxn.feature.reels.b) currentVisibleItem).v();
                    }
                }
                break;
            default:
                ObservableBoolean observableBoolean2 = aVar.f58570k;
                if (observableBoolean2 != null) {
                    boolean z2 = observableBoolean2.b;
                    animatedFeaturedDineoutWidget.f58581i = z2;
                    if (z2) {
                        animatedFeaturedDineoutWidget.t();
                    } else if (aVar.f58566g) {
                        animatedFeaturedDineoutWidget.r();
                        animatedFeaturedDineoutWidget.q(aVar.f58561a);
                    }
                }
                break;
        }
    }

    public /* synthetic */ a(in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar, AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget, int i2) {
        this.f58589a = i2;
        this.f58590c = aVar;
        this.b = animatedFeaturedDineoutWidget;
    }
}
