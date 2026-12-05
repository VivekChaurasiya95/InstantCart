package in.swiggy.android.mvvm.home.viewmodel;

import androidx.databinding.ObservableFloat;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57855a;
    public final /* synthetic */ w b;

    public /* synthetic */ r(w wVar, int i2) {
        this.f57855a = i2;
        this.b = wVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        String strValueOf;
        int i3 = this.f57855a;
        w wVar = this.b;
        nVar.getClass();
        switch (i3) {
            case 0:
                u1 u1Var = wVar.y5;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                wVar.y5 = kotlinx.coroutines.n.w(viewModelScope, dVar.f87714d, null, new HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$1(wVar, null), 2);
                boolean z = wVar.v5().k2.b;
                wVar.Z3.postValue(Boolean.valueOf(z));
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), dVar, null, new HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2(wVar, z, null), 2);
                break;
            case 1:
                if (wVar.K5()) {
                    u1 u1Var2 = wVar.y;
                    if (u1Var2 != null) {
                        u1Var2.e(null);
                    }
                    kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(wVar);
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    wVar.y = kotlinx.coroutines.n.w(viewModelScope2, kotlinx.coroutines.internal.m.f88127a, null, new HomeActivityViewModel$mroCartCroutonVisibilityCallback$1$onPropertyChanged$1(wVar, null), 2);
                }
                break;
            case 2:
                if (wVar.x3.b && wVar.B3.b && wVar.v3.b) {
                    Object obj = wVar.a5().get();
                    obj.getClass();
                    in.swiggy.android.overlays.imRatingCrouton.util.a.i((in.swiggy.android.analytics.interfaces.a) obj, "ux4-home-page");
                    break;
                }
                break;
            case 3:
                ObservableFloat observableFloat = wVar.G3;
                if (observableFloat.b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).B;
                    FeedbackLaunchItem feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).z;
                    if (feedbackLaunchItem != null) {
                        wVar.R4().a(new in.swiggy.android.mvvm.home.s(feedbackLaunchItem, (int) observableFloat.b));
                        strValueOf = String.valueOf(feedbackLaunchItem.getOrderJobId());
                    } else if (feedbackOrder != null) {
                        wVar.R4().a(new in.swiggy.android.mvvm.home.y(feedbackOrder, (int) observableFloat.b));
                        strValueOf = feedbackOrder.mOrderId;
                    } else {
                        strValueOf = "";
                    }
                    wVar.u3.f(false);
                    Object obj2 = wVar.M4().get();
                    obj2.getClass();
                    in.swiggy.android.launchApi.consumers.b.g((in.swiggy.android.launchApi.consumers.b) obj2, false, 2);
                    in.swiggy.android.analytics.gtm.c cVarT = ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).t("restaurant-listing", "click-rating-scale", strValueOf, (int) observableFloat.b);
                    cVarT.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).d(cVarT);
                }
                break;
            case 4:
                w.a4(wVar);
                break;
            default:
                w.a4(wVar);
                break;
        }
    }
}
