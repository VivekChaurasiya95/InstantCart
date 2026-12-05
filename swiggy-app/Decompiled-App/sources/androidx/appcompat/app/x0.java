package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.h1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 extends h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f335d;

    public /* synthetic */ x0(z0 z0Var, int i2) {
        this.f334c = i2;
        this.f335d = z0Var;
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        View view2;
        int i2 = this.f334c;
        z0 z0Var = this.f335d;
        switch (i2) {
            case 0:
                if (z0Var.o && (view2 = z0Var.f347g) != null) {
                    view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    z0Var.f344d.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                z0Var.f344d.setVisibility(8);
                z0Var.f344d.setTransitioning(false);
                z0Var.s = null;
                com.airbnb.lottie.network.f fVar = z0Var.f351k;
                if (fVar != null) {
                    fVar.g(z0Var.f350j);
                    z0Var.f350j = null;
                    z0Var.f351k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = z0Var.f343c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    androidx.core.view.m0.c(actionBarOverlayLayout);
                }
                break;
            default:
                z0Var.s = null;
                z0Var.f344d.requestLayout();
                break;
        }
    }
}
