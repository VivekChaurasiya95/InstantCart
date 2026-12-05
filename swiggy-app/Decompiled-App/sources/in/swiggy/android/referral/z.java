package in.swiggy.android.referral;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62722a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ z(a0 a0Var, int i2) {
        this.f62722a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar2;
        int i2 = this.f62722a;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                if (strT3 == null) {
                    strT3 = "";
                }
                String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "flow_type", strT3), "tab", str2);
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f39164a;
                if (aVar3 != null && (cVarF = aVar3.f(9999, str, "click-see-more", "", strD)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.d(cVarF);
                }
                break;
            default:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar2 = ((l0) a0Var).f62568a;
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar2.f39164a;
                if (aVar4 != null && (cVarT = aVar4.t("referral-landing", "click-see-all-friend", "-", 9999)) != null && (aVar2 = bVar2.f39164a) != null) {
                    aVar2.d(cVarT);
                }
                break;
        }
        return Unit.f87273a;
    }
}
