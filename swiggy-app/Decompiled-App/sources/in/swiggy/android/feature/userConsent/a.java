package in.swiggy.android.feature.userConsent;

import in.swiggy.android.listingkit.interfaces.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50540a;
    public final /* synthetic */ UserPhoneNumberConsentActivity b;

    public /* synthetic */ a(UserPhoneNumberConsentActivity userPhoneNumberConsentActivity, int i2) {
        this.f50540a = i2;
        this.b = userPhoneNumberConsentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        in.swiggy.android.feature.userConsent.ui.c cVar;
        in.swiggy.android.feature.userConsent.ui.a aVar;
        int i2 = this.f50540a;
        UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = UserPhoneNumberConsentActivity.A;
                dagger.a aVar2 = userPhoneNumberConsentActivity.w;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                k.v((k) obj, "deeplink", "swiggy://webviewV2?webview_url=https://www.swiggy.com/privacy-policy", null, 4);
                return Unit.f87273a;
            case 1:
                int i4 = UserPhoneNumberConsentActivity.A;
                userPhoneNumberConsentActivity.onBackPressed();
                ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity.D0()).U3();
                return Unit.f87273a;
            case 2:
                int i5 = UserPhoneNumberConsentActivity.A;
                q0 q0Var = ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity.D0()).f50571l;
                do {
                    value = q0Var.getValue();
                    cVar = (in.swiggy.android.feature.userConsent.ui.c) value;
                    aVar = cVar.f50547d;
                } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a(cVar, false, aVar != null ? new in.swiggy.android.feature.userConsent.ui.a(false, aVar.b) : null, false, 23)));
                return Unit.f87273a;
            default:
                int i6 = UserPhoneNumberConsentActivity.A;
                dagger.a aVar3 = userPhoneNumberConsentActivity.w;
                if (aVar3 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                k.v((k) obj2, "deeplink", "swiggy://webviewV2?webview_url=https://www.swiggy.com/terms-and-conditions", null, 4);
                return Unit.f87273a;
        }
    }
}
