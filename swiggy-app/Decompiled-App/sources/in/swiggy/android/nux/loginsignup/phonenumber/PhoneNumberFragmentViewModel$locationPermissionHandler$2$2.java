package in.swiggy.android.nux.loginsignup.phonenumber;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.nux.onboarding.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PhoneNumberFragmentViewModel$locationPermissionHandler$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public PhoneNumberFragmentViewModel$locationPermissionHandler$2$2(k kVar) {
        super(0, kVar, i.class, "launchNextScreen", "launchNextScreen()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVar = (i) this.receiver;
        SharedPreferences sharedPreferences = iVar.s;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        sharedPreferences.edit().remove("nuxLocationSetupInProgress").apply();
        boolean zK = ((in.swiggy.android.commons.utils.contextservice.b) iVar.R3()).K();
        MutableLiveData mutableLiveData = iVar.R;
        if (zK) {
            mutableLiveData.postValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.nux.onboarding.k.f60881a));
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(x.f60997a));
        } else {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.o(iVar.W, in.swiggy.android.nux.f.phoneNumberFragmentV3, in.swiggy.android.nux.f.action_phoneNumberFragmentV3_to_notificationPermission)));
        }
        return Unit.f87273a;
    }
}
