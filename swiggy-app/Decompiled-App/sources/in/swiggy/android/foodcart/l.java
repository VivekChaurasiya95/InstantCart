package in.swiggy.android.foodcart;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51153a;
    public final /* synthetic */ ViewCartLynxActivity b;

    public /* synthetic */ l(ViewCartLynxActivity viewCartLynxActivity, int i2) {
        this.f51153a = i2;
        this.b = viewCartLynxActivity;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        BottomSheetBehavior bottomSheetBehaviorR4;
        in.swiggy.android.listingkit.interfaces.k kVar;
        in.swiggy.android.foodcart.viewmodels.b bVar;
        ObservableBoolean observableBoolean;
        int i3 = this.f51153a;
        ViewCartLynxActivity viewCartLynxActivity = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.foodcart.viewmodels.b bVar2 = viewCartLynxActivity.g1;
                if (bVar2 != null && (bottomSheetBehaviorR4 = bVar2.r4()) != null && bottomSheetBehaviorR4.F == 3) {
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewCartLynxActivity);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$1(viewCartLynxActivity, null), 2);
                }
                kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewCartLynxActivity), o0.f88175a, null, new ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2(viewCartLynxActivity, null), 2);
                return;
            case 1:
                ViewCartLynxActivity viewCartLynxActivity2 = this.b;
                viewCartLynxActivity2.A0 = false;
                viewCartLynxActivity2.p0 = true;
                in.swiggy.android.foodcart.viewmodels.b bVar3 = viewCartLynxActivity2.g1;
                if (bVar3 != null && (kVar = (in.swiggy.android.listingkit.interfaces.k) bVar3.p4().get()) != null && (bVar = viewCartLynxActivity2.g1) != null) {
                    in.swiggy.android.cartkit.interfaces.a aVar = viewCartLynxActivity2.T;
                    if (aVar == null) {
                        Intrinsics.l("mroCartCommunicationService");
                        throw null;
                    }
                    androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f(null, viewCartLynxActivity2, kVar, aVar, viewCartLynxActivity2.p1, null, null, null, null);
                    in.swiggy.android.dish.impl.a aVar2 = bVar.A1;
                    if (aVar2 == null) {
                        Intrinsics.l("dishClickNavigationService");
                        throw null;
                    }
                    fVar.o(aVar2.b);
                }
                ViewCartLynxActivity.x1.z(viewCartLynxActivity2.e1);
                ViewCartLynxActivity.T1.z(viewCartLynxActivity2.c1);
                return;
            default:
                boolean z = ViewCartLynxActivity.T1.b;
                viewCartLynxActivity.p0 = z;
                in.swiggy.android.foodcart.viewmodels.b bVar4 = viewCartLynxActivity.g1;
                if (bVar4 == null || (observableBoolean = bVar4.H) == null) {
                    return;
                }
                observableBoolean.f(z);
                return;
        }
    }
}
