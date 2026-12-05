package in.swiggy.android.track.addressUpdate.handlers;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.track.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66192a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f66192a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66192a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commons.utils.contextservice.c cVar = eVar.f66196f;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), "android/static-assets/images/address_change_decline_illustration/Group%201686556661%20(2).png");
            case 1:
                in.swiggy.android.commons.utils.contextservice.c cVar2 = eVar.f66196f;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), "android/static-assets/images/Frame%201686558855.png");
            case 2:
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) eVar.f66197g).a();
                appTypeA.getClass();
                return new ObservableInt(com.bumptech.glide.d.h0(appTypeA) ? i.background_border_primary_rad_12dp_shell_app : i.background_border_orange_rad_12dp);
            case 3:
                eVar.T3(eVar.S3() == APIFailureCase.EDIT_API_FAILED ? "click-half-card-address-can-not-change-reach-out-to-help" : "click-reach-out-to-help", eVar.R3());
                eVar.n.setValue(new l(g.b));
                return Unit.f87273a;
            default:
                APIFailureCase aPIFailureCaseS3 = eVar.S3();
                MutableLiveData mutableLiveData = eVar.n;
                if (aPIFailureCaseS3 == APIFailureCase.EDIT_ELIGIBILITY_API_FAILED) {
                    eVar.T3("click-half-card-lottie-api-fail-try-again", "-");
                    mutableLiveData.setValue(new l(g.f66206c));
                } else {
                    eVar.T3(eVar.S3() == APIFailureCase.EDIT_NOT_ELIGIBLE_DE_ASSIGNED ? "click-half-card-address-can-not-change-use-current-address" : "click-current-address", eVar.R3());
                    mutableLiveData.setValue(new l(g.f66205a));
                }
                return Unit.f87273a;
        }
    }
}
