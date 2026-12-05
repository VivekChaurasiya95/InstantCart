package in.swiggy.android.dash.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.q1;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f40723a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DashOrderDetails f40725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FeedbackLaunchItem f40726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f40727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f40728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f40729h;

    public b(a aVar, int i2, String str, DashOrderDetails dashOrderDetails, SharedPreferences sharedPreferences, FeedbackLaunchItem feedbackLaunchItem, Integer num, String str2, Boolean bool) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.f40723a = aVar;
        this.b = i2;
        this.f40724c = str;
        this.f40725d = dashOrderDetails;
        this.f40726e = feedbackLaunchItem;
        this.f40727f = num;
        this.f40728g = str2;
        this.f40729h = bool;
    }

    public final void a() {
        DashOrderDetails dashOrderDetails = this.f40725d;
        String str = this.f40724c;
        a aVar = this.f40723a;
        int i2 = this.b;
        if (i2 == 10) {
            if (dashOrderDetails != null) {
                DashActivity dashActivity = aVar.f40722a;
                dashActivity.getClass();
                q1 q1VarBeginTransaction = dashActivity.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction.getClass();
                if (dashActivity.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                    OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("ORDER_DETAILS", dashOrderDetails);
                    bundle.putBoolean("REFUNDS", true);
                    orderDetailsFragment.setArguments(bundle);
                    q1VarBeginTransaction.g(j.container, orderDetailsFragment, "OrderDetailsFragment", 1);
                    q1VarBeginTransaction.d("OrderDetailsFragment");
                } else {
                    dashActivity.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                return;
            }
            DashActivity dashActivity2 = aVar.f40722a;
            dashActivity2.getClass();
            q1 q1VarBeginTransaction2 = dashActivity2.getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction2.getClass();
            if (dashActivity2.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                OrderDetailsFragment orderDetailsFragment2 = new OrderDetailsFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("ORDER_ID", str);
                bundle2.putBoolean("REFUNDS", true);
                orderDetailsFragment2.setArguments(bundle2);
                q1VarBeginTransaction2.g(j.container, orderDetailsFragment2, "OrderDetailsFragment", 1);
                q1VarBeginTransaction2.d("OrderDetailsFragment");
            } else {
                dashActivity2.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
            return;
        }
        switch (i2) {
            case 2:
                if (dashOrderDetails != null) {
                    DashActivity dashActivity3 = aVar.f40722a;
                    dashActivity3.getClass();
                    q1 q1VarBeginTransaction3 = dashActivity3.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction3.getClass();
                    if (dashActivity3.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment") == null) {
                        TimeLineFragment timeLineFragment = new TimeLineFragment();
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("arg_order_details", dashOrderDetails);
                        timeLineFragment.setArguments(bundle3);
                        q1VarBeginTransaction3.g(j.container, timeLineFragment, "in.swiggy.android.dash.timeline.TimeLineFragment", 1);
                        q1VarBeginTransaction3.d("in.swiggy.android.dash.timeline.TimeLineFragment");
                    } else {
                        dashActivity3.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.timeline.TimeLineFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                    return;
                }
                if (str == null) {
                    aVar.getClass();
                    return;
                }
                DashActivity dashActivity4 = aVar.f40722a;
                dashActivity4.getClass();
                q1 q1VarBeginTransaction4 = dashActivity4.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction4.getClass();
                if (dashActivity4.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment") == null) {
                    TimeLineFragment timeLineFragment2 = new TimeLineFragment();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("arg_order_id", str);
                    bundle4.putBoolean("arg_push_appsflyer_event", false);
                    timeLineFragment2.setArguments(bundle4);
                    q1VarBeginTransaction4.g(j.container, timeLineFragment2, "in.swiggy.android.dash.timeline.TimeLineFragment", 1);
                    q1VarBeginTransaction4.d("in.swiggy.android.dash.timeline.TimeLineFragment");
                } else {
                    dashActivity4.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.timeline.TimeLineFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                return;
            case 3:
                if (dashOrderDetails != null) {
                    DashActivity dashActivity5 = aVar.f40722a;
                    dashActivity5.getClass();
                    q1 q1VarBeginTransaction5 = dashActivity5.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction5.getClass();
                    if (dashActivity5.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                        OrderDetailsFragment orderDetailsFragment3 = new OrderDetailsFragment();
                        Bundle bundle5 = new Bundle();
                        bundle5.putParcelable("ORDER_DETAILS", dashOrderDetails);
                        orderDetailsFragment3.setArguments(bundle5);
                        q1VarBeginTransaction5.g(j.container, orderDetailsFragment3, "OrderDetailsFragment", 1);
                        q1VarBeginTransaction5.d("OrderDetailsFragment");
                    } else {
                        dashActivity5.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction5).p(true);
                    return;
                }
                DashActivity dashActivity6 = aVar.f40722a;
                dashActivity6.getClass();
                q1 q1VarBeginTransaction6 = dashActivity6.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction6.getClass();
                if (dashActivity6.getSupportFragmentManager().findFragmentByTag("OrderDetailsFragment") == null) {
                    OrderDetailsFragment orderDetailsFragment4 = new OrderDetailsFragment();
                    Bundle bundle6 = new Bundle();
                    bundle6.putString("ORDER_ID", str);
                    orderDetailsFragment4.setArguments(bundle6);
                    q1VarBeginTransaction6.g(j.container, orderDetailsFragment4, "OrderDetailsFragment", 1);
                    q1VarBeginTransaction6.d("OrderDetailsFragment");
                } else {
                    dashActivity6.getSupportFragmentManager().popBackStack("OrderDetailsFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction6).p(true);
                return;
            case 4:
                DashActivity dashActivity7 = aVar.f40722a;
                if (str != null) {
                    in.swiggy.android.navigation.a aVar2 = aVar.b;
                    if (aVar2 == null) {
                        Intrinsics.l("navigationContext");
                        throw null;
                    }
                    aVar2.h(dashActivity7, str, this.f40729h);
                }
                dashActivity7.finish();
                return;
            case 5:
                if (this.f40726e == null || this.f40727f == null) {
                    return;
                }
                DashActivity dashActivity8 = aVar.f40722a;
                dashActivity8.getClass();
                q1 q1VarBeginTransaction7 = dashActivity8.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction7.getClass();
                if (dashActivity8.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.feedback.FeedbackFragment") == null) {
                    q1VarBeginTransaction7.g(j.container, new FeedbackFragment(), "in.swiggy.android.dash.feedback.FeedbackFragment", 1);
                    q1VarBeginTransaction7.d("in.swiggy.android.dash.feedback.FeedbackFragment");
                } else {
                    dashActivity8.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.feedback.FeedbackFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction7).p(true);
                return;
            case 6:
                if (this.f40728g == null) {
                    aVar.getClass();
                    return;
                }
                DashActivity dashActivity9 = aVar.f40722a;
                dashActivity9.getClass();
                q1 q1VarBeginTransaction8 = dashActivity9.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction8.getClass();
                if (dashActivity9.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment") == null) {
                    q1VarBeginTransaction8.g(j.container, new TimeLineFragment(), "in.swiggy.android.dash.timeline.TimeLineFragment", 1);
                    q1VarBeginTransaction8.d("in.swiggy.android.dash.timeline.TimeLineFragment");
                } else {
                    dashActivity9.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.timeline.TimeLineFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction8).p(true);
                return;
            case 7:
                if (str == null) {
                    aVar.getClass();
                    return;
                }
                DashActivity dashActivity10 = aVar.f40722a;
                dashActivity10.getClass();
                q1 q1VarBeginTransaction9 = dashActivity10.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction9.getClass();
                if (dashActivity10.getSupportFragmentManager().findFragmentByTag("in.swiggy.android.dash.timeline.TimeLineFragment") == null) {
                    TimeLineFragment timeLineFragment3 = new TimeLineFragment();
                    Bundle bundle7 = new Bundle();
                    bundle7.putString("arg_order_id", str);
                    bundle7.putBoolean("arg_push_appsflyer_event", true);
                    timeLineFragment3.setArguments(bundle7);
                    q1VarBeginTransaction9.g(j.container, timeLineFragment3, "in.swiggy.android.dash.timeline.TimeLineFragment", 1);
                    q1VarBeginTransaction9.d("in.swiggy.android.dash.timeline.TimeLineFragment");
                } else {
                    dashActivity10.getSupportFragmentManager().popBackStack("in.swiggy.android.dash.timeline.TimeLineFragment", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction9).p(true);
                return;
            default:
                return;
        }
    }
}
