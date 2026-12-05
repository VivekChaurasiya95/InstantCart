package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.utils.u;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.dodigitalmenu.databinding.q;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46190a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ a(Fragment fragment, int i2) {
        this.f46190a = i2;
        this.b = fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Context applicationContext;
        SideNavigationMenuBarWidget sideNavigationMenuBarWidget;
        int i2 = this.f46190a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) fragment;
                if (doDigitalMenuFragment.c1 == null) {
                    return;
                }
                doDigitalMenuFragment.c1 = null;
                try {
                    kotlin.k kVar = Result.b;
                    Context contextRequireContext = doDigitalMenuFragment.requireContext();
                    contextRequireContext.getClass();
                    in.swiggy.android.orderdetails.utils.b.a0(contextRequireContext, doDigitalMenuFragment.getString(in.swiggy.dls.dodigitalmenu.f.dm_live_verify_table_first), 0);
                    return;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th);
                    return;
                }
            case 1:
                DoDigitalMenuFragment doDigitalMenuFragment2 = (DoDigitalMenuFragment) fragment;
                if (doDigitalMenuFragment2.x1 != null) {
                    doDigitalMenuFragment2.x1 = null;
                    Context context = doDigitalMenuFragment2.getF30397e();
                    if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                        return;
                    }
                    com.bumptech.glide.d.H(applicationContext, new in.swiggy.android.notificationkit.pushnotification.h("cold_call_waiter_timeout", null));
                    return;
                }
                return;
            case 2:
                j jVar = DoDigitalMenuFragment.Companion;
                in.swiggy.android.dodigitalmenu.viewmodel.i iVar = (in.swiggy.android.dodigitalmenu.viewmodel.i) ((e0) ((DoDigitalMenuFragment) fragment).u1()).I2.getValue();
                if (iVar == null || iVar.s) {
                    return;
                }
                iVar.s = true;
                try {
                    AnalyticsData analyticsData = iVar.f46423l;
                    if (analyticsData == null) {
                        analyticsData = iVar.f46422k;
                    }
                    if (analyticsData == null) {
                        return;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar = iVar.f46416e;
                    String screenName = analyticsData.getScreenName();
                    if (screenName.length() == 0) {
                        screenName = iVar.f46417f;
                    }
                    iVar.f46416e.a(aVar.f(1, screenName, analyticsData.getImpressionObjectName(), analyticsData.getValue(), iVar.S3(analyticsData.getContext())));
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                q qVar = ((DoDigitalMenuFragment) fragment).c0;
                if (qVar == null || (sideNavigationMenuBarWidget = qVar.D) == null) {
                    return;
                }
                sideNavigationMenuBarWidget.i();
                return;
            case 4:
                DoDigitalMenuFragment doDigitalMenuFragment3 = (DoDigitalMenuFragment) fragment;
                j jVar2 = DoDigitalMenuFragment.Companion;
                ((e0) doDigitalMenuFragment3.u1()).L4();
                View view = doDigitalMenuFragment3.e2;
                ViewParent parent = view != null ? view.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(doDigitalMenuFragment3.e2);
                }
                doDigitalMenuFragment3.C1();
                g gVar = doDigitalMenuFragment3.U1;
                if (gVar != null) {
                    gVar.invoke();
                }
                doDigitalMenuFragment3.U1 = null;
                return;
            default:
                DoDigitalMenuSearchFragment doDigitalMenuSearchFragment = (DoDigitalMenuSearchFragment) fragment;
                in.swiggy.dls.dodigitalmenu.databinding.g gVar2 = doDigitalMenuSearchFragment.Q;
                if (gVar2 == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                gVar2.y.requestFocus();
                Context contextRequireContext2 = doDigitalMenuSearchFragment.requireContext();
                in.swiggy.dls.dodigitalmenu.databinding.g gVar3 = doDigitalMenuSearchFragment.Q;
                if (gVar3 == null) {
                    Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                    throw null;
                }
                SwiggyEditText swiggyEditText = gVar3.y;
                if (contextRequireContext2 == null || swiggyEditText == null) {
                    return;
                }
                new Handler().postDelayed(new u(swiggyEditText, 0), 200L);
                return;
        }
    }
}
