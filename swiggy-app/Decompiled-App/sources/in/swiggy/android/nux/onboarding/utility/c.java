package in.swiggy.android.nux.onboarding.utility;

import android.app.Activity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.k;
import androidx.compose.foundation.w;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.j;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.p000authapi.zbap;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.mvvm.viewmodels.y;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f60909a = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(2));
    public androidx.activity.result.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.nux.services.b f60910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.nux.services.a f60911d;

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void C0(in.swiggy.android.nux.services.b bVar) {
        this.f60910c = bVar;
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void Z(Activity activity) {
        if (activity != null) {
            new zbap(activity, new j()).getPhoneNumberHintIntent((GetPhoneNumberHintIntentRequest) this.f60909a.getF87262a()).g(new y(new w(this, 25), 5)).d(new y(this, 6));
        }
    }

    public final void a(Fragment fragment, final Function1 function1) {
        try {
            final BaseFragment baseFragment = (BaseFragment) fragment;
            this.b = fragment.registerForActivityResult(new k(3), new androidx.activity.result.a() { // from class: in.swiggy.android.nux.onboarding.utility.b
                @Override // androidx.activity.result.a
                public final void a(Object obj) {
                    c cVar = this.f60907a;
                    BaseFragment baseFragment2 = baseFragment;
                    Function1 function2 = function1;
                    ActivityResult activityResult = (ActivityResult) obj;
                    activityResult.getClass();
                    try {
                        int i2 = activityResult.f189a;
                        if (i2 == -1) {
                            FragmentActivity fragmentActivityRequireActivity = baseFragment2.requireActivity();
                            fragmentActivityRequireActivity.getClass();
                            String phoneNumberFromIntent = new zbap((Activity) fragmentActivityRequireActivity, new j()).getPhoneNumberFromIntent(activityResult.b);
                            phoneNumberFromIntent.getClass();
                            function2.invoke(phoneNumberFromIntent);
                        } else if (i2 == 0) {
                            in.swiggy.android.commons.utils.w.h("PhoneNumberHintDelegate", "User cancelled");
                        }
                        in.swiggy.android.nux.services.a aVar = cVar.f60911d;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                    } catch (ApiException e2) {
                        in.swiggy.android.commons.utils.w.l("PhoneNumberHintDelegate", e2);
                        in.swiggy.android.nux.services.a aVar2 = cVar.f60911d;
                        if (aVar2 != null) {
                            aVar2.invoke();
                        }
                    }
                }
            });
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("PhoneNumberHintDelegate", e2);
        }
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void v0(in.swiggy.android.nux.services.a aVar) {
        this.f60911d = aVar;
    }
}
