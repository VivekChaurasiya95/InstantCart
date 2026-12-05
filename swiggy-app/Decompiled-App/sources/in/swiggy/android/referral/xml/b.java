package in.swiggy.android.referral.xml;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.compose.runtime.w2;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import in.swiggy.android.referral.ContactPermissionState;
import in.swiggy.android.referral.a0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62682a;
    public final /* synthetic */ ReferralXMLActivity b;

    public /* synthetic */ b(ReferralXMLActivity referralXMLActivity, int i2) {
        this.f62682a = i2;
        this.b = referralXMLActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        com.facebook.appevents.cloudbridge.c m2Var;
        int i2 = this.f62682a;
        ReferralXMLActivity referralXMLActivity = this.b;
        switch (i2) {
            case 0:
                ContactPermissionState contactPermissionState = (ContactPermissionState) obj;
                List list = (List) obj2;
                int i3 = ReferralXMLActivity.F;
                contactPermissionState.getClass();
                int size = list != null ? list.size() / 50 : 0;
                referralXMLActivity.C0().v = contactPermissionState;
                in.swiggy.android.referral.d.l1(referralXMLActivity.C0(), list, size, EmptyList.f87280a);
                a0.v4(referralXMLActivity.C0(), !referralXMLActivity.w, 3);
                if (referralXMLActivity.w) {
                    ((w2) referralXMLActivity.C0().u).setValue(Boolean.TRUE);
                    referralXMLActivity.C0().t4(contactPermissionState.getType());
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i4 = ReferralXMLActivity.F;
                Window window = referralXMLActivity.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (window != null && decorView != null) {
                    v vVar = new v(decorView);
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 35) {
                        m2Var = new o2(window, vVar);
                    } else if (i5 >= 30) {
                        m2Var = new n2(window, vVar);
                    } else {
                        m2Var = i5 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var.B();
                    m2Var.Z(zBooleanValue);
                }
                if (zBooleanValue2) {
                    referralXMLActivity.C0().q = zBooleanValue;
                }
                break;
        }
        return Unit.f87273a;
    }
}
