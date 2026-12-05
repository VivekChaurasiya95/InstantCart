package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.fragments.quickoverlay.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29907a;

    public h(i iVar) {
        this.f29907a = iVar;
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
        i iVar = this.f29907a;
        QuickOverlayActivity quickOverlayActivity = iVar.f29908a;
        boolean z = iVar.a().F == 1;
        float y = view.getY();
        dagger.a aVar = quickOverlayActivity.y;
        if (aVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        if (y <= ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp)) {
            iVar.c();
        } else {
            v vVar = iVar.b;
            View view2 = iVar.f29909c.H.f10142e;
            view2.getClass();
            if (view2.getVisibility() == 0) {
                view2.animate().translationY(-vVar.f51505g.n(in.swiggy.android.commonsui.ui.g.dimen_74dp)).setDuration(200L).withEndAction(new com.moengage.campaigns.core.internal.ulink.d(25, iVar, view2)).start();
            }
            vVar.g3.f(true);
            vVar.f3.f(true);
        }
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !z) {
            if (Math.abs(f2) <= 0.05f) {
                iVar.a().L(3);
            } else {
                iVar.a().P.remove(this);
                quickOverlayActivity.finishAfterTransition();
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        if (i2 == 3) {
            i iVar = this.f29907a;
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(iVar.f29908a), null, null, new QuickOverlayBottomSheetBehaviorUseCase$bottomSheetCallback$1$onStateChanged$1(iVar, null), 3);
        }
    }
}
