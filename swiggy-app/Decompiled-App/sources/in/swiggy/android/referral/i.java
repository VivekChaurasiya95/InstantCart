package in.swiggy.android.referral;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62610a;
    public final /* synthetic */ ReferralActivity b;

    public /* synthetic */ i(ReferralActivity referralActivity, int i2) {
        this.f62610a = i2;
        this.b = referralActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62610a;
        ReferralActivity referralActivity = this.b;
        switch (i2) {
            case 0:
                if (((in.swiggy.android.composer.feature.referral.data.t) obj) instanceof in.swiggy.android.composer.feature.referral.data.s) {
                    in.swiggy.android.repositories.interfaces.b bVar = referralActivity.q;
                    if (bVar == null) {
                        Intrinsics.l("xpExperimentContext");
                        throw null;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("enable_contacts_permission_on_landing_referrer", "default").equals("true") && referralActivity.C0().v == ContactPermissionState.NOT_REQUESTED) {
                        referralActivity.F.invoke();
                    }
                } else {
                    int i3 = ReferralActivity.I;
                }
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i4 = ReferralActivity.I;
                in.swiggy.android.widget.grid.rxcards.view.di.b.A(androidx.compose.ui.graphics.i0.o(zBooleanValue ? in.swiggy.android.composer.theme.colors.a.f38995a.e() : androidx.compose.ui.graphics.a0.f7014j), referralActivity);
                in.swiggy.android.widget.grid.rxcards.view.di.b.g0(referralActivity, zBooleanValue);
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                int i5 = ReferralActivity.I;
                str.getClass();
                referralActivity.C0().p = true;
                in.swiggy.android.apputils.e eVar = referralActivity.f62521m;
                if (eVar != null) {
                    eVar.a(referralActivity, str);
                    return Unit.f87273a;
                }
                Intrinsics.l("deepLinkUtils");
                throw null;
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i6 = ReferralActivity.I;
                int i7 = ReferralSearchActivity.A;
                Intent intent = new Intent(referralActivity, (Class<?>) ReferralSearchActivity.class);
                intent.putExtra("focus_enabled", zBooleanValue2);
                referralActivity.startActivity(intent);
                return Unit.f87273a;
            case 4:
                String str2 = (String) obj;
                int i8 = ReferralActivity.I;
                str2.getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.setPackage("com.whatsapp");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                try {
                    referralActivity.startActivity(intent2);
                    break;
                } catch (ActivityNotFoundException unused) {
                    referralActivity.D0(str2);
                }
                return Unit.f87273a;
            default:
                String str3 = (String) obj;
                int i9 = ReferralActivity.I;
                str3.getClass();
                referralActivity.D0(str3);
                return Unit.f87273a;
        }
    }
}
