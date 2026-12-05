package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55164a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f55164a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f55164a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IFeatureFlags iFeatureFlags = ((k) obj).p;
                if (iFeatureFlags != null) {
                    return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 1:
                k kVar = (k) obj;
                dagger.a aVar = kVar.n;
                if (aVar == null) {
                    Intrinsics.l("instamartWrapperUseCase");
                    throw null;
                }
                ((h1) aVar.get()).f(ViewModelKt.getViewModelScope(kVar));
                dagger.a aVar2 = kVar.n;
                if (aVar2 == null) {
                    Intrinsics.l("instamartWrapperUseCase");
                    throw null;
                }
                in.swiggy.android.imCart.crouton.f fVarA = ((h1) aVar2.get()).a();
                fVarA.t.n = false;
                return fVarA;
            case 2:
                dagger.a aVar3 = ((k) obj).f55171i;
                if (aVar3 != null) {
                    return Integer.valueOf((int) ((in.swiggy.android.mvvm.services.k) aVar3.get()).s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp));
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 3:
                IFeatureFlags iFeatureFlags2 = ((k) obj).p;
                if (iFeatureFlags2 != null) {
                    return in.swiggy.android.restaurantlistingpage.repeatitems.e.o(iFeatureFlags2).b;
                }
                Intrinsics.l("featureFlags");
                throw null;
            default:
                f fVar = ImReelsFragment.b2;
                FragmentActivity activity = ((LocationChangeFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
        }
    }
}
