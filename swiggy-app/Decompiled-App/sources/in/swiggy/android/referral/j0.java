package in.swiggy.android.referral;

import android.os.Handler;
import android.os.Looper;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62613a;
    public final /* synthetic */ l0 b;

    public /* synthetic */ j0(l0 l0Var, int i2) {
        this.f62613a = i2;
        this.b = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar2;
        int i2 = this.f62613a;
        l0 l0Var = this.b;
        switch (i2) {
            case 0:
                l0Var.c4(l0Var.T3(), (String) obj);
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = l0Var.f62568a;
                bVar.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarG = aVar3.g(str, "impression-invite-friend-section", "-", "-")) != null && (aVar = bVar.f39164a) != null) {
                    aVar.a(cVarG);
                }
                break;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = l0Var.f62568a;
                bVar2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarT = aVar4.t(str2, "click-invite-friend", "", 9999)) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.d(cVarT);
                }
                break;
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                l0Var.h4(str3, l0Var.T3());
                break;
            case 4:
                String str4 = (String) obj;
                str4.getClass();
                l0Var.g4(str4, l0Var.T3());
                break;
            case 5:
                l0Var.b4(l0Var.T3(), (String) obj);
                break;
            case 6:
                ReferralMediaCta referralMediaCta = (ReferralMediaCta) obj;
                referralMediaCta.getClass();
                new Handler(Looper.getMainLooper()).post(new in.swiggy.android.commonsui.utils.itemanimators.c(l0Var, referralMediaCta, false, 5));
                break;
            case 7:
                String str5 = (String) obj;
                str5.getClass();
                l0Var.e4(str5);
                break;
            case 8:
                String str6 = (String) obj;
                str6.getClass();
                l0Var.d4(str6);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                HashMap map = new HashMap();
                map.put("rive_status", zBooleanValue ? "shown" : "fallback");
                l0Var.y.a("rive_asset_loading", map);
                break;
        }
        return Unit.f87273a;
    }
}
