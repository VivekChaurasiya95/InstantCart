package in.swiggy.android.mxn.feature.floatingwidget.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.activity.compose.h;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import in.swiggy.android.dls.imageloading.f;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.NudgePriority;
import in.swiggy.android.nudgeFramework.NudgeTargetScreen;
import in.swiggy.android.nudgeFramework.NudgeType;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import in.swiggy.android.nudgeFramework.network.models.d;
import in.swiggy.android.nudgeFramework.network.models.e;
import in.swiggy.android.nudgeFramework.network.models.g;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.trackkit.models.TrackFTUEToolTipData;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.dish.compose.kit.u;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.search.error.compose.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58853a;

    public /* synthetic */ a(int i2) {
        this.f58853a = i2;
    }

    public static void Q(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, AnalyticsData analyticsData, u uVar, Function1 function1) {
        analyticsData.getClass();
        function1.getClass();
        List listA = aVar.getComboItems();
        if (listA == null || listA.isEmpty()) {
            function1.invoke(new n0(aVar.getMenuItem().getMenuItem(), aVar.getMenuItem().getRestaurant(), analyticsData, aVar, uVar, 8));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7  */
    public static in.swiggy.android.nudgeFramework.b R(List list) {
        NudgeTargetScreen nudgeTargetScreen;
        NudgeTargetScreen nudgeTargetScreen2;
        NudgePriority nudgePriority;
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            d notificationBody = eVar.getNotificationBody();
            if (eVar.getNudgeId() != null) {
                NudgeType nudgeType = null;
                if ((notificationBody != null ? notificationBody.getTargetScreen() : null) != null && notificationBody.getNudgeData() != null && notificationBody.getNudgeType() != null && notificationBody.getTriggerName() != null) {
                    String targetScreen = notificationBody.getTargetScreen();
                    int iHashCode = targetScreen.hashCode();
                    if (iHashCode != -156094500) {
                        if (iHashCode != 237722572) {
                            if (iHashCode == 2115742540 && targetScreen.equals("MENU_SCREEN")) {
                                nudgeTargetScreen = NudgeTargetScreen.MENU_SCREEN;
                                nudgeTargetScreen2 = nudgeTargetScreen;
                            } else {
                                nudgeTargetScreen2 = null;
                            }
                        } else if (targetScreen.equals("HOME_SCREEN")) {
                            nudgeTargetScreen = NudgeTargetScreen.HOME_SCREEN;
                            nudgeTargetScreen2 = nudgeTargetScreen;
                        } else {
                            nudgeTargetScreen2 = null;
                        }
                    } else if (targetScreen.equals("POST_ORDER_SCREEN")) {
                        nudgeTargetScreen = NudgeTargetScreen.POST_ORDER_SCREEN;
                        nudgeTargetScreen2 = nudgeTargetScreen;
                    } else {
                        nudgeTargetScreen2 = null;
                    }
                    String nudgeType2 = notificationBody.getNudgeType();
                    if (Intrinsics.e(nudgeType2, "SUBTLE")) {
                        nudgeType = NudgeType.SUBTLE;
                    } else if (Intrinsics.e(nudgeType2, "LOUD")) {
                        nudgeType = NudgeType.LOUD;
                    }
                    NudgeType nudgeType3 = nudgeType;
                    if (nudgeTargetScreen2 != null && nudgeType3 != null) {
                        g nudgeData = notificationBody.getNudgeData();
                        String nudgeId = eVar.getNudgeId();
                        String title = nudgeData.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                        String img = nudgeData.getImg();
                        String body = nudgeData.getCom.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY java.lang.String();
                        String triggerName = notificationBody.getTriggerName();
                        NudgeCta ctaPrimary = nudgeData.getCtaPrimary();
                        String targetAddressId = notificationBody.getTargetAddressId();
                        String nudgePriority2 = notificationBody.getNudgePriority();
                        if (nudgePriority2 != null) {
                            switch (nudgePriority2) {
                                case "MEDIUM":
                                    nudgePriority = NudgePriority.MEDIUM;
                                    break;
                                case "LOW":
                                    nudgePriority = NudgePriority.LOW;
                                    break;
                                case "HIGH":
                                    nudgePriority = NudgePriority.HIGH;
                                    break;
                                case "HIGHEST":
                                    nudgePriority = NudgePriority.HIGHEST;
                                    break;
                                default:
                                    nudgePriority = NudgePriority.LOW;
                                    break;
                            }
                        } else {
                            nudgePriority = NudgePriority.LOW;
                        }
                        arrayListS.add(new Nudge(nudgeId, title, img, body, targetAddressId, nudgeType3, nudgeTargetScreen2, triggerName, ctaPrimary, nudgePriority));
                    }
                }
            }
        }
        return new in.swiggy.android.nudgeFramework.b(arrayListS);
    }

    public static h0 a(c cVar) {
        String str;
        in.swiggy.android.widget.search.error.compose.a aVar = cVar.b;
        in.swiggy.android.widget.search.error.compose.b bVar = aVar.f78118e;
        boolean z = false;
        if (bVar != null && (str = bVar.f78120a) != null && str.length() > 0) {
            z = true;
        }
        return new h0(i.d(i.a(new in.swiggy.android.widget.search.error.compose.d(cVar.f78121a, aVar))), new h(z, cVar, 7), new in.swiggy.android.widget.restaurant.commons.i(22), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    public static f0 b(a aVar, Map map, ItemWidgetType itemWidgetType, int i2, int i3, int i4, String str, String str2, kotlin.jvm.functions.d dVar, a0 a0Var, k kVar, int i5, int i6, GridItemOrdering gridItemOrdering, Function0 function0, HashMap map2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2, boolean z) {
        itemWidgetType.getClass();
        str.getClass();
        str2.getClass();
        kVar.getClass();
        return new f0(map, itemWidgetType, i2, i3, i4, str, str2, dVar, a0Var, kVar, i5, i6, gridItemOrdering, function0, map2, aVar2, z);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    public static void d(Activity activity, Order order, String str, String str2, boolean z) {
        String str3;
        activity.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "track"));
        Intent intent = new Intent(activity, (Class<?>) TrackOrderActivity.class);
        intent.addFlags(603979776);
        if (order != null) {
            intent.putExtra("trackOrderJson", order.toString());
            if (order.isBulkOrder.booleanValue()) {
                List<Order> list = order.childOrders;
                list.getClass();
                if (list.isEmpty()) {
                    str3 = order.mOrderId;
                    str3.getClass();
                } else {
                    List<Order> list2 = order.childOrders;
                    list2.getClass();
                    Order order2 = (Order) j.K(0, list2);
                    if (order2 == null || (str3 = order2.mOrderId) == null) {
                        str3 = order.mOrderId;
                    }
                    str3.getClass();
                }
            } else {
                str3 = order.mOrderId;
                str3.getClass();
            }
            intent.putExtra("TrackOrderActivityorderId", str3);
        }
        intent.putExtra("launchScreen", str2);
        intent.putExtra("launchedFrom", str);
        intent.putExtra("showAskRating", z);
        activity.startActivity(intent);
    }

    public static void f(Activity activity, String str, String str2) {
        activity.getClass();
        h(activity, str, TrackOrderType.INSTAMART, str2);
    }

    public static void h(Activity activity, String str, TrackOrderType trackOrderType, String str2) {
        activity.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "track"));
        Intent intent = new Intent(activity, (Class<?>) TrackOrderActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(603979776);
        if (str != null) {
            intent.putExtra("TrackOrderActivityorderId", str);
        }
        intent.putExtra("showAskRating", true);
        if (trackOrderType != null) {
            intent.putExtra("TrackOrderActivityorderType", trackOrderType.toString());
        }
        if (str2 != null) {
            intent.putExtra("TrackOrderActivityreturnId", str2);
        }
        activity.startActivity(intent);
    }

    public static void i(AppCompatActivity appCompatActivity, String str, TrackOrderStatusPnData trackOrderStatusPnData, TrackFTUEToolTipData trackFTUEToolTipData) {
        appCompatActivity.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = appCompatActivity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "track"));
        Intent intent = new Intent(appCompatActivity, (Class<?>) TrackOrderActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(603979776);
        if (str != null) {
            intent.putExtra("TrackOrderActivityorderId", str);
        }
        if (trackOrderStatusPnData != null) {
            intent.putExtra("trackOrderStatusPnData", trackOrderStatusPnData);
        }
        if (trackFTUEToolTipData != null) {
            intent.putExtra("trackFTUEToolTipData", trackFTUEToolTipData);
        }
        intent.putExtra("showAskRating", true);
        appCompatActivity.startActivity(intent);
    }

    public static /* synthetic */ void k(Activity activity, String str, TrackOrderType trackOrderType, int i2) {
        if ((i2 & 4) != 0) {
            trackOrderType = null;
        }
        h(activity, str, trackOrderType, null);
    }

    public static void l(Activity activity, String str) {
        activity.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "track"));
        Intent intent = new Intent(activity, (Class<?>) TrackOrderActivity.class);
        intent.addFlags(603979776);
        if (str != null) {
            intent.putExtra("TrackOrderActivityorderKey", str);
        }
        intent.putExtra("showAskRating", true);
        activity.startActivity(intent);
    }

    public static FaqBottomSheetFragment m(ReferralFaqModel referralFaqModel) {
        FaqBottomSheetFragment faqBottomSheetFragment = new FaqBottomSheetFragment();
        faqBottomSheetFragment.b2.C(faqBottomSheetFragment, FaqBottomSheetFragment.d2[0], referralFaqModel);
        return faqBottomSheetFragment;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f58853a;
    }

    public in.swiggy.android.perfkit.perfprofiling.db.a c(Context context, in.swiggy.android.perfkit.perfprofiling.utils.a aVar) {
        in.swiggy.android.perfkit.perfprofiling.db.a aVar2;
        context.getClass();
        aVar.getClass();
        in.swiggy.android.perfkit.perfprofiling.db.a aVar3 = in.swiggy.android.perfkit.perfprofiling.db.a.f61972d;
        if (aVar3 != null) {
            return aVar3;
        }
        synchronized (this) {
            aVar2 = in.swiggy.android.perfkit.perfprofiling.db.a.f61972d;
            if (aVar2 == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                aVar2 = new in.swiggy.android.perfkit.perfprofiling.db.a(applicationContext, aVar);
                in.swiggy.android.perfkit.perfprofiling.db.a.f61972d = aVar2;
            }
        }
        return aVar2;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f58853a;
    }

    public /* synthetic */ a(boolean z, int i2) {
        this.f58853a = i2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void C() {
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void G() {
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void L() {
    }

    private final void N() {
    }

    private final void O() {
    }

    private final void P() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    private final void v() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void y() {
    }

    private final void z() {
    }
}
