package in.swiggy.android.referral;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModelKt;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62668a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f62671e;

    public /* synthetic */ u(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f62668a = i2;
        this.b = obj;
        this.f62669c = obj2;
        this.f62670d = obj3;
        this.f62671e = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        int i2 = this.f62668a;
        Object obj = this.f62671e;
        Object obj2 = this.f62670d;
        Object obj3 = this.f62669c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj4;
                c0 c0Var = (c0) obj3;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
                h1Var.setValue(in.swiggy.android.composer.feature.referral.data.d.f38179a);
                snapshotStateList.getClass();
                snapshotStateList2.getClass();
                o oVar = c0Var.b;
                List listA = oVar.a();
                if (listA != null) {
                    List list = listA;
                    arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((in.swiggy.android.composer.feature.referral.data.b) it.next()).b);
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(c0Var.f62589c.b(new in.swiggy.android.tejas.feature.referral.model.c(oVar.f62641h, arrayList)), new ReferralSearchViewModel$makePhoneNoPostApiCall$1$1(3, null), 1), new ReferralSearchViewModel$makePhoneNoPostApiCall$1$2(c0Var, listA, snapshotStateList, snapshotStateList2, h1Var, null), 3), ViewModelKt.getViewModelScope(c0Var));
                } else {
                    h1Var.setValue(in.swiggy.android.composer.feature.referral.data.h.f38225a);
                }
                break;
            default:
                a0 a0Var = (a0) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                String strT3 = a0Var.T3();
                in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = a0Var.f62568a;
                bVar.getClass();
                if (str == null) {
                    str = "";
                }
                String strB = in.swiggy.android.searchutils.c.b("{}", "error_title", str);
                if (str2 == null) {
                    str2 = "";
                }
                String strD = in.swiggy.android.searchutils.c.d(strB, AuthorizationResponseParser.ERROR_DESCRIPTION, str2);
                if (str3 == null) {
                    str3 = "";
                }
                String strD2 = in.swiggy.android.searchutils.c.d(strD, "click-error-cta", str3);
                if (strT3 == null) {
                    strT3 = "";
                }
                String strD3 = in.swiggy.android.searchutils.c.d(strD2, "flow_type", strT3);
                in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
                if (aVar2 != null && (cVarF = aVar2.f(9999, "referral-landing", "click-error-contact-cta", "", strD3)) != null && (aVar = bVar.f39164a) != null) {
                    aVar.d(cVarF);
                }
                break;
        }
        return Unit.f87273a;
    }
}
