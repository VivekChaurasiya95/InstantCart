package in.swiggy.android.nux.loginsignup.notificationpermission.fragment;

import android.content.Context;
import android.widget.RelativeLayout;
import androidx.activity.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.internal.e;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.databinding.o;
import in.swiggy.android.nux.loginsignup.notificationpermission.model.DialogOptions;
import in.swiggy.android.nux.onboarding.ProgressAnimation$Progress;
import in.swiggy.android.nux.onboarding.g0;
import in.swiggy.android.nux.onboarding.i;
import in.swiggy.android.nux.onboarding.k;
import in.swiggy.android.nux.onboarding.x;
import in.swiggy.android.permission.g;
import in.swiggy.android.permission.h;
import in.swiggy.android.permission.j;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60733a;
    public final /* synthetic */ NotificationPermissionFragment b;

    public /* synthetic */ a(NotificationPermissionFragment notificationPermissionFragment, int i2) {
        this.f60733a = i2;
        this.b = notificationPermissionFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f60733a;
        NotificationPermissionFragment notificationPermissionFragment = this.b;
        switch (i2) {
            case 0:
                ProgressAnimation$Progress progressAnimation$Progress = (ProgressAnimation$Progress) obj;
                int i3 = NotificationPermissionFragment.x1;
                progressAnimation$Progress.getClass();
                Context contextRequireContext = notificationPermissionFragment.requireContext();
                contextRequireContext.getClass();
                FragmentActivity fragmentActivityRequireActivity = notificationPermissionFragment.requireActivity();
                fragmentActivityRequireActivity.getClass();
                RelativeLayout relativeLayout = ((o) notificationPermissionFragment.t1()).A;
                relativeLayout.getClass();
                g0.c(progressAnimation$Progress, contextRequireContext, fragmentActivityRequireActivity, relativeLayout);
                return Unit.f87273a;
            case 1:
                j jVar = (j) obj;
                int i4 = NotificationPermissionFragment.x1;
                if (Intrinsics.e(jVar, g.f62162a)) {
                    boolean zB1 = notificationPermissionFragment.B1();
                    boolean z = notificationPermissionFragment.p1;
                    boolean z2 = notificationPermissionFragment.A1().getBoolean("NOTIFICATION_DONT_ALLOW_DONE_ONCE", false);
                    Pair pair = new Pair("shouldShowRationalBefore", Boolean.valueOf(z));
                    Pair pair2 = new Pair("shouldShowRationalAfter", Boolean.valueOf(zB1));
                    Boolean bool = Boolean.TRUE;
                    LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair("granted", bool), new Pair("dontAllowOnce", Boolean.valueOf(z2)), new Pair("source", "permissionFragment"));
                    b bVar = notificationPermissionFragment.c1;
                    if (bVar == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    bVar.a("notification_permission", linkedHashMapI);
                    in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a aVar = (in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1();
                    boolean zE = Intrinsics.e((Boolean) aVar.f60752j.getValue(), bool);
                    MutableLiveData mutableLiveData = aVar.f60750h;
                    if (zE) {
                        mutableLiveData.setValue(new l(new i()));
                    } else {
                        mutableLiveData.postValue(new l(k.f60881a));
                        mutableLiveData.setValue(new l(x.f60997a));
                    }
                    ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).W3(DialogOptions.ALLOW);
                } else if ((jVar instanceof h) || (jVar instanceof in.swiggy.android.permission.i)) {
                    boolean zB2 = notificationPermissionFragment.B1();
                    boolean z3 = notificationPermissionFragment.p1;
                    if (!z3 && zB2) {
                        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).W3(DialogOptions.DENY);
                        notificationPermissionFragment.e1 = true;
                        e.P(notificationPermissionFragment.A1(), "NOTIFICATION_DONT_ALLOW_DONE_ONCE", Boolean.TRUE);
                    } else if (z3 && !zB2) {
                        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).W3(DialogOptions.DENY);
                        e.P(notificationPermissionFragment.A1(), "NOTIFICATION_DONT_ALLOW_DONE_ONCE", Boolean.TRUE);
                    } else if (z3 || zB2) {
                        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).W3(DialogOptions.DISMISS);
                        e.P(notificationPermissionFragment.A1(), "NOTIFICATION_DONT_ALLOW_DONE_ONCE", Boolean.TRUE);
                    } else if (!notificationPermissionFragment.e1) {
                        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).W3(DialogOptions.DISMISS);
                    }
                    ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).U3();
                }
                return Unit.f87273a;
            default:
                d0 d0Var = (d0) obj;
                int i5 = NotificationPermissionFragment.x1;
                d0Var.getClass();
                ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) notificationPermissionFragment.u1()).U3();
                d0Var.setEnabled(false);
                return Unit.f87273a;
        }
    }
}
