package in.swiggy.android.accounts.fragmentservices.impl;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.t0;
import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.s;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.z;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogLevel;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.collection.s0;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.mndutils.model.k;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.perfkit.perfprofiling.network.NetworkProfile;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.screenshotcapture.kit.y;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.dish.compose.kit.DishFirstCartMutation;
import in.swiggy.android.widget.dish.compose.kit.p;
import in.swiggy.android.widget.dish.compose.kit.q;
import in.swiggy.android.widget.dish.compose.kit.r;
import in.swiggy.android.widget.grid.dish.first.compose.factory.b0;
import in.swiggy.android.widget.grid.dish.first.compose.factory.i;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import in.swiggy.android.widget.grid.dish.first.compose.factory.l;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.imageloading.b, in.swiggy.android.widgetitem.dishfirst.analytics.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29597a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f29598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f29600e;

    public e(float f2, float f3, float f4, float f5) {
        this.f29597a = 13;
        androidx.compose.material.pullrefresh.a aVar = new androidx.compose.material.pullrefresh.a(f2, f3);
        androidx.compose.material.pullrefresh.a aVar2 = new androidx.compose.material.pullrefresh.a(f4, f5);
        if (f2 == f4 && f3 == f5) {
            com.google.gson.internal.c.t("Start and end points cannot be the same");
            throw null;
        }
        double radians = Math.toRadians(60.0d);
        float f6 = aVar.f5831a - aVar2.f5831a;
        double d2 = f6 * f6;
        double d3 = aVar.b - aVar2.b;
        float fSqrt = (((float) Math.sqrt((d3 * d3) + d2)) / 2.0f) / ((float) Math.sin(radians / 2.0d));
        float degrees = (float) Math.toDegrees(Math.atan(((double) (((float) (Math.tan(radians / 4.0d) * 1.3333333730697632d)) * fSqrt)) / ((double) fSqrt)));
        androidx.compose.material.pullrefresh.a aVar3 = new androidx.compose.material.pullrefresh.a((aVar.f5831a + aVar2.f5831a) / 2.0f, (aVar.b + aVar2.b) / 2.0f);
        androidx.compose.material.pullrefresh.a aVarA = A(60.0f, aVar3, aVar2);
        this.f29598c = A(degrees, aVar2, aVarA);
        this.b = z(aVarA, aVar3, p());
        this.f29599d = z(aVar, aVar2, o());
        this.f29600e = z(aVar, aVar2, p());
    }

    public static androidx.compose.material.pullrefresh.a A(float f2, androidx.compose.material.pullrefresh.a aVar, androidx.compose.material.pullrefresh.a aVar2) {
        double radians = Math.toRadians(f2);
        androidx.compose.material.pullrefresh.a aVar3 = new androidx.compose.material.pullrefresh.a();
        aVar3.f5831a = (aVar2.b - aVar.b) * ((float) Math.tan(radians)) * (-1.0f);
        float fTan = (float) Math.tan(radians);
        float f3 = aVar2.f5831a;
        float f4 = aVar.f5831a;
        float f5 = (f3 - f4) * fTan;
        aVar3.b = f5;
        aVar3.f5831a += f4;
        aVar3.b = f5 + aVar.b;
        return aVar3;
    }

    public static /* synthetic */ void I(e eVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, q0 q0Var, b0 b0Var, Function2 function2, int i2) {
        Function0 qVar = b0Var;
        if ((i2 & 4) != 0) {
            qVar = new q(14);
        }
        if ((i2 & 8) != 0) {
            function2 = new in.swiggy.android.dosplitbill.presentation.ui.c(28);
        }
        eVar.H(aVar, q0Var, qVar, function2);
    }

    public static int M(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -618857213) {
            return !str.equals("moderate") ? 0 : 1;
        }
        if (iHashCode != 3202466) {
            return (iHashCode == 1952151455 && str.equals(LogLevel.CRITICAL)) ? 3 : 0;
        }
        return !str.equals("high") ? 0 : 2;
    }

    public static void a(e eVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, c0 c0Var, Function0 function0, Function0 function1, String str, boolean z, Function1 function2, Function1 function3, int i2) {
        String str2 = (i2 & 16) != 0 ? MenuItem.NON_VEG : str;
        boolean z2 = (i2 & 32) != 0 ? true : z;
        boolean z3 = (i2 & 64) != 0;
        boolean z4 = (i2 & 128) != 0;
        Function1 function4 = (i2 & 512) != 0 ? null : function3;
        eVar.getClass();
        aVar.getClass();
        c0Var.getClass();
        function2.getClass();
        function2.invoke(new p(new r(aVar, DishFirstCartMutation.ADD_OR_INCREMENT, str2, z2, z3, function0, new i(z4, c0Var, eVar, aVar, 0), new j(function4, eVar, aVar, function1, 0))));
    }

    public static /* synthetic */ void l(e eVar, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, q0 q0Var, Function0 function0, String str, Function1 function1, int i2) {
        if ((i2 & 4) != 0) {
            function0 = new q(13);
        }
        Function0 function2 = function0;
        if ((i2 & 8) != 0) {
            str = MenuItem.NON_VEG;
        }
        eVar.j(aVar, q0Var, function2, str, (i2 & 16) != 0, function1);
    }

    public static String t(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        if (aVar.getComboItems() == null) {
            return CollectionsKt.b0(a0.j(aVar.getMenuItem().getRestaurant().mId, aVar.getMenuItem().getMenuItem().mId), "~", null, null, null, 62);
        }
        String str = aVar.getMenuItem().getRestaurant().mId;
        List comboItems = aVar.getComboItems();
        if (comboItems != null) {
            Iterator it = comboItems.iterator();
            while (it.hasNext()) {
                str = ((Object) str) + "~" + ((ListingMenuItem) it.next()).getMenuItem().mId;
            }
        }
        str.getClass();
        return str;
    }

    public static androidx.compose.material.pullrefresh.a z(androidx.compose.material.pullrefresh.a aVar, androidx.compose.material.pullrefresh.a aVar2, androidx.compose.material.pullrefresh.a aVar3) {
        androidx.compose.material.pullrefresh.a aVar4 = new androidx.compose.material.pullrefresh.a();
        float f2 = aVar.f5831a;
        float f3 = aVar2.f5831a;
        if (f2 == f3) {
            aVar4.b = aVar3.b;
            aVar4.f5831a = f2 - (aVar3.f5831a - f2);
            return aVar4;
        }
        float f4 = aVar.b;
        float f5 = aVar2.b;
        float f6 = (f4 - f5) / (f2 - f3);
        float f7 = f5 - (f3 * f6);
        float f8 = aVar3.f5831a;
        float f9 = aVar3.b;
        float fA = (a1.a(f9, f7, f6, f8) / ((f6 * f6) + 1.0f)) * 2.0f;
        aVar4.f5831a = fA - f8;
        aVar4.b = (2.0f * f7) + ((fA * f6) - f9);
        return aVar4;
    }

    public void B(AnalyticsData analyticsData, String str, boolean z) {
        String screenName;
        String context;
        String value;
        String clickObjectName = null;
        if (z) {
            if (analyticsData != null) {
                clickObjectName = analyticsData.getImpressionObjectName();
            }
        } else if (analyticsData != null) {
            clickObjectName = analyticsData.getClickObjectName();
        }
        if (clickObjectName == null) {
            clickObjectName = "booking-cta";
        }
        String str2 = clickObjectName;
        String str3 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value;
        String str4 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
        String str5 = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str : screenName;
        Object obj = this.b;
        in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) obj).f(9999, str5, str2, str3, str4);
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    public in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.f C(String str, boolean z, boolean z2) {
        h hVarB;
        if (x.x(str, "http://", false) || x.x(str, "https://", false)) {
            hVarB = (in.swiggy.android.commonapp.search.compose.result.filters.i) this.f29600e;
        } else {
            in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) this.f29599d;
            hVarB = z2 ? in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, 0, 0, true, false, 496) : in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
        }
        return new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.f(str, new in.swiggy.android.dls.imageloading.a(hVarB, new t0(this, z)));
    }

    public void D(AppCompatActivity appCompatActivity, ThemeType themeType) {
        Context applicationContext;
        Context applicationContext2;
        Context applicationContext3;
        Context applicationContext4;
        themeType.getClass();
        in.swiggy.android.commonsui.notificationpermission.a aVar = (in.swiggy.android.commonsui.notificationpermission.a) this.b;
        aVar.getClass();
        String string = null;
        String string2 = (appCompatActivity == null || (applicationContext4 = appCompatActivity.getApplicationContext()) == null) ? null : applicationContext4.getString(n.turn_on_permission);
        String string3 = (appCompatActivity == null || (applicationContext3 = appCompatActivity.getApplicationContext()) == null) ? null : applicationContext3.getString(n.turn_on_notification_description);
        String string4 = (appCompatActivity == null || (applicationContext2 = appCompatActivity.getApplicationContext()) == null) ? null : applicationContext2.getString(n.cta_settings);
        if (appCompatActivity != null && (applicationContext = appCompatActivity.getApplicationContext()) != null) {
            string = applicationContext.getString(n.cancel);
        }
        CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string2, string3, string4, string, themeType, 832);
        customDialogV4N.Q = new org.jose4j.jwa.e(18, customDialogV4N, aVar, appCompatActivity);
        if (appCompatActivity != null) {
            try {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                if (supportFragmentManager != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, supportFragmentManager, in.swiggy.android.commonsui.notificationpermission.a.f32306a, false);
                }
            } catch (Exception e2) {
                w.l(in.swiggy.android.commonsui.notificationpermission.a.b, e2);
            }
        }
    }

    public void E(MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        mutableLiveData.observe((SearchOnReorderActivity) this.b, new m(new in.swiggy.android.discovery.reorder.i(this, 0)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    public String F(String str) {
        String str2;
        boolean zResolve;
        str.getClass();
        Iterator it = ((List) ((Lazy) this.f29600e).getF87262a()).iterator();
        while (true) {
            str2 = null;
            if (it.hasNext()) {
                in.swiggy.android.discovery.tabs.transformers.a aVar = (in.swiggy.android.discovery.tabs.transformers.a) it.next();
                int i2 = aVar.f42620a;
                str.getClass();
                switch (i2) {
                    case 0:
                        zResolve = ((CollectionLinkResolver) ((dagger.a) aVar.b).get()).resolve(str);
                        break;
                    case 1:
                        zResolve = ((DiscoveryScreenResolver) aVar.b).resolve(str);
                        break;
                    default:
                        zResolve = ((DashWebLinkResolver) aVar.b).resolve(str);
                        break;
                }
                if (zResolve) {
                    int i3 = aVar.f42620a;
                    str.getClass();
                    switch (i3) {
                        case 0:
                            ArrayList arrayList = ((s0) ((CollectionViewPagerFragment) ((in.swiggy.android.discovery.tabs.c) ((dagger.a) aVar.f42621c).get())).u1()).S3().T3().f57220a;
                            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((k) it2.next()).b);
                            }
                            if (arrayList2.contains(str)) {
                                str2 = str;
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = ((s0) ((CollectionViewPagerFragment) ((in.swiggy.android.discovery.tabs.c) aVar.f42621c)).u1()).S3().T3().f57220a;
                            ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, 10));
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(((k) it3.next()).b);
                            }
                            if (arrayList4.contains(str)) {
                                str2 = str;
                            }
                            break;
                        default:
                            ArrayList arrayList5 = ((s0) ((CollectionViewPagerFragment) ((in.swiggy.android.discovery.tabs.c) aVar.f42621c)).u1()).S3().T3().f57220a;
                            ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(arrayList5, 10));
                            Iterator it4 = arrayList5.iterator();
                            while (it4.hasNext()) {
                                arrayList6.add(((k) it4.next()).b);
                            }
                            if (arrayList6.contains(str)) {
                                str2 = str;
                            }
                            break;
                    }
                    if (str2 != null) {
                    }
                }
            }
        }
        return str2;
    }

    public void G(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, Function0 function0) {
        final ObservableBoolean customizationSheetDismissCallback = d(aVar).getCustomizationSheetDismissCallback();
        if (customizationSheetDismissCallback == null) {
            return;
        }
        final in.swiggy.android.floatingcta.c cVar = new in.swiggy.android.floatingcta.c(2, function0);
        customizationSheetDismissCallback.z(cVar);
        ((io.reactivex.internal.disposables.a) this.f29600e).b(io.reactivex.disposables.c.b(new io.reactivex.functions.a() { // from class: in.swiggy.android.widget.grid.dish.first.compose.factory.k
            @Override // io.reactivex.functions.a
            public final void run() {
                customizationSheetDismissCallback.y3(cVar);
            }
        }));
    }

    public void H(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, c0 c0Var, Function0 function0, Function2 function2) {
        io.reactivex.d dVarSubscribeMenuItemChanged;
        MenuComboItem data;
        c0Var.getClass();
        function0.getClass();
        function2.getClass();
        String id = null;
        ((q0) c0Var).l(null, Integer.valueOf(N(aVar)));
        ICartService iCartServiceD = d(aVar);
        List comboItems = aVar.getComboItems();
        if (comboItems == null || comboItems.isEmpty()) {
            dVarSubscribeMenuItemChanged = iCartServiceD.subscribeMenuItemChanged(aVar.getMenuItem().getMenuItem().mId);
        } else {
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            if (menuComboEntity != null && (data = menuComboEntity.getData()) != null) {
                id = data.getId();
            }
            dVarSubscribeMenuItemChanged = iCartServiceD.subscribeComboItemChanged(id);
        }
        io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) this.f29600e;
        androidx.activity.compose.c cVar = new androidx.activity.compose.c(c0Var, this, aVar, function2, function0, 19);
        int i2 = 1;
        aVar2.b(dVarSubscribeMenuItemChanged.l(new l(i2, cVar), new in.swiggy.android.widget.dish.compose.factory.d(i2, new in.swiggy.android.widget.grid.dish.first.compose.b0(2))));
    }

    public void J(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, IFeatureFlags iFeatureFlags, Function1 function1) {
        iFeatureFlags.getClass();
        ICartService iCartServiceD = d(aVar);
        function1.invoke(Boolean.valueOf(h0.u(aVar.getMenuItem().getRestaurant(), iCartServiceD, iFeatureFlags)));
        ((io.reactivex.internal.disposables.a) this.f29600e).b(iCartServiceD.subscribeToCartItemChanged().l(new l(0, new j(function1, aVar, iCartServiceD, iFeatureFlags)), new in.swiggy.android.widget.dish.compose.factory.d(2, new in.swiggy.android.widget.grid.dish.first.compose.b0(3))));
    }

    public Map L(String str) {
        if (!((in.swiggy.android.perfkit.memory.d) this.f29599d).f61930a) {
            return p0.c();
        }
        in.swiggy.android.perfkit.memory.c cVarM = m(str);
        if (cVarM == null) {
            return p0.c();
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / FileUtils.ONE_MB;
        return b(jFreeMemory, Long.valueOf(jFreeMemory - cVarM.b));
    }

    public int N(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        aVar.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = d(aVar).getCart();
        List comboItems = aVar.getComboItems();
        if (comboItems == null || comboItems.isEmpty()) {
            return cart.c0(aVar.getMenuItem().getMenuItem());
        }
        MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
        return cart.k(menuComboEntity != null ? menuComboEntity.getData() : null);
    }

    public void O(CTA cta, String str, String str2, AnalyticsData analyticsData, HashMap map) {
        String link;
        String link2;
        in.swiggy.android.analytics.impl.a aVar = (in.swiggy.android.analytics.impl.a) this.f29598c;
        str.getClass();
        str2.getClass();
        if (str2.equals("DO-Event-Detail") && analyticsData != null) {
            B(analyticsData, str2, false);
            if (map != null) {
                aVar.k("s_EDP_bookticket_click", map);
                return;
            }
            return;
        }
        in.swiggy.android.analytics.gtm.c cVarQ = q(cta, str, str2, false);
        if (cVarQ == null) {
            return;
        }
        ((in.swiggy.android.analytics.interfaces.a) this.b).d(cVarQ);
        if (cta != null && (link2 = cta.getLink()) != null && x.x(link2, "swiggydiners://buydeal", false) && !StringsKt.T(str)) {
            aVar.getClass();
            try {
                if (aVar.a().f29959f.b()) {
                    in.swiggy.android.analytics.appsflyer.b bVarA = aVar.a();
                    bVarA.getClass();
                    if (!str.isEmpty()) {
                        HashMap map2 = new HashMap();
                        map2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str);
                        bVarA.a("do_booking_cta_click", map2);
                    }
                }
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
            aVar.k("Dineout_GuestSelection_view", p0.e(new Pair("rid", str), new Pair("Rx Name", (String) this.f29599d), new Pair("Rx Area & City", (String) this.f29600e)));
        }
        if (cta == null || (link = cta.getLink()) == null || !x.x(link, "swiggydiners://pay", false) || StringsKt.T(str)) {
            return;
        }
        aVar.e(str);
    }

    public void P(AnalyticsData analyticsData, CTA cta, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (Intrinsics.e(str2, "DO-Event-Detail") && analyticsData != null) {
            B(analyticsData, str2, true);
            return;
        }
        in.swiggy.android.analytics.gtm.c cVarQ = q(cta, str, str2, true);
        if (cVarQ == null) {
            return;
        }
        ((in.swiggy.android.analytics.interfaces.a) this.b).a(cVarQ);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    public MapBuilder b(long j2, Long l2) {
        in.swiggy.android.perfkit.memory.f fVar;
        String str;
        String str2;
        in.swiggy.android.perfkit.memory.e eVar = (in.swiggy.android.perfkit.memory.e) this.f29598c;
        Integer num = eVar.f61931a;
        if (num != null) {
            int iIntValue = num.intValue();
            long jMax = Math.max(0L, SystemClock.elapsedRealtime() - eVar.b);
            if (jMax <= 300000) {
                fVar = new in.swiggy.android.perfkit.memory.f(iIntValue, jMax);
            } else {
                fVar = null;
            }
        } else {
            fVar = null;
        }
        MapBuilder mapBuilder = new MapBuilder();
        in.swiggy.android.perfkit.memory.a aVar = (in.swiggy.android.perfkit.memory.a) ((Lazy) ((androidx.work.impl.model.m) this.b).b).getF87262a();
        int i2 = aVar.b;
        String str3 = "high";
        if (i2 <= 0) {
            str = "unknown";
        } else if (aVar.f61927c || i2 <= 128) {
            str = "low";
        } else {
            str = i2 <= 256 ? "medium" : "high";
        }
        mapBuilder.put("deviceMemoryTier", str);
        int i3 = ((in.swiggy.android.perfkit.memory.a) ((Lazy) ((androidx.work.impl.model.m) this.b).b).getF87262a()).b;
        long j3 = i3 > 0 ? (100 * j2) / ((long) i3) : 0L;
        Integer numValueOf = fVar != null ? Integer.valueOf(fVar.f61932a) : null;
        if ((numValueOf != null && numValueOf.intValue() == 15) || (numValueOf != null && numValueOf.intValue() == 80)) {
            str2 = LogLevel.CRITICAL;
        } else if ((numValueOf != null && numValueOf.intValue() == 10) || (numValueOf != null && numValueOf.intValue() == 60)) {
            str2 = "high";
        } else {
            str2 = ((numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 40) || (numValueOf != null && numValueOf.intValue() == 20)) ? "moderate" : "none";
        }
        if (j3 >= 90) {
            str3 = LogLevel.CRITICAL;
        } else if (j3 < 80) {
            str3 = j3 >= 70 ? "moderate" : "none";
        }
        if (M(str2) < M(str3)) {
            str2 = str3;
        }
        mapBuilder.put("recentMemoryPressure", str2);
        if (l2 != null) {
            mapBuilder.put("javaHeapDeltaMb", Long.valueOf(l2.longValue()));
        }
        mapBuilder.put("javaHeapUsedMb", Long.valueOf(j2));
        if (fVar != null) {
            mapBuilder.put("lastTrimMemoryLevel", Integer.valueOf(fVar.f61932a));
            mapBuilder.put("lastTrimMemoryAgeMs", Long.valueOf(fVar.b));
        }
        AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.memory.b.f61928a;
        mapBuilder.put("sessionStartedAfterRecentLmk", Boolean.valueOf(in.swiggy.android.perfkit.memory.b.b));
        return mapBuilder.b();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        int i2 = this.f29597a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) this.f29599d;
                d0 d0Var = (d0) this.f29598c;
                f fVar = (f) obj;
                in.swiggy.android.commons.utils.a aVar = fVar.r;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                    in.swiggy.android.commons.utils.a aVar2 = fVar.r;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (!com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
                        fVar.c0(d0Var, function0, "", "");
                        return;
                    }
                }
                fVar.c0(d0Var, function0, "_", "_");
                return;
            case 14:
                k0 k0Var = (k0) obj;
                k0Var.S((String) this.f29598c, (String) this.f29599d, null, true);
                k0Var.k();
                return;
            default:
                Restaurant restaurant = (Restaurant) this.f29598c;
                in.swiggy.android.foodcartcommons.services.b bVar = (in.swiggy.android.foodcartcommons.services.b) this.f29600e;
                try {
                    in.swiggy.grouporder.m mVar = bVar.f51317i;
                    if (mVar != null) {
                        mVar.c();
                    }
                    break;
                } catch (Exception e2) {
                    String str = in.swiggy.android.foodcartcommons.services.b.s;
                    w.l("b", e2);
                }
                bVar.f51321m = false;
                MenuItem menuItem = (MenuItem) obj;
                if (menuItem != null) {
                    bVar.A(menuItem, restaurant, MenuItem.NON_VEG, null);
                    return;
                }
                MenuComboItem menuComboItem = (MenuComboItem) this.f29599d;
                if (menuComboItem != null) {
                    bVar.d(menuComboItem, restaurant, MenuItem.NON_VEG);
                    return;
                }
                return;
        }
    }

    public ICartService d(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = aVar.getMenuItem().getRestaurant().mId;
        if (str == null) {
            str = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        switch (this.f29597a) {
            case 0:
                ((CustomDialogV4) this.f29600e).dismiss();
                break;
            case 14:
                ((k0) this.b).S((String) this.f29600e, (String) this.f29599d, null, true);
                break;
            default:
                ((in.swiggy.android.foodcartcommons.services.b) this.f29600e).f51321m = false;
                break;
        }
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData f(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, WidgetType widgetType, String str, HashMap map) throws JSONException {
        LinkedHashMap linkedHashMapI;
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsData;
        Map map2 = (Map) this.f29599d;
        String strN = n(aVar);
        switch (widgetType == null ? -1 : in.swiggy.android.widgetitem.dishfirst.analytics.b.f79432a[widgetType.ordinal()]) {
            case 1:
                if (map2 != null) {
                    linkedHashMapI = new LinkedHashMap(map2);
                    linkedHashMapI.put("item_card_type", "small");
                } else {
                    linkedHashMapI = p0.i(new Pair("item_card_type", "small"));
                }
                linkedHashMap = linkedHashMapI;
                break;
            case 2:
                if (map2 == null) {
                    linkedHashMapI = p0.i(new Pair("item_card_type", "large"));
                    linkedHashMap = linkedHashMapI;
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                    linkedHashMap2.put("item_card_type", "large");
                    linkedHashMap = linkedHashMap2;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                if (map2 != null) {
                    linkedHashMapI = new LinkedHashMap(map2);
                    linkedHashMapI.put("item_card_type", "small");
                } else {
                    linkedHashMapI = p0.i(new Pair("item_card_type", "small"));
                }
                linkedHashMap = linkedHashMapI;
                break;
            default:
                linkedHashMapI = map2 != null ? new LinkedHashMap(map2) : new LinkedHashMap();
                linkedHashMap = linkedHashMapI;
                break;
        }
        linkedHashMap.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, aVar.getMenuItem().getRestaurant().mId);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("section", str);
        MenuItemOfferCategory menuItemOfferCategory = aVar.getMenuItem().getMenuItem().offerCategory;
        in.swiggy.android.discovery.b.D(menuItemOfferCategory != null ? menuItemOfferCategory.name() : null, new in.swiggy.android.widget.rig.compose.q0(5, linkedHashMap, aVar));
        if (map != null && !map.isEmpty()) {
            linkedHashMap.putAll(map);
        }
        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, aVar.getMenuItem().getMenuItem().priceComparisonComms);
        return (!Intrinsics.e((String) this.f29598c, "DO-QR-Menu-Page") || (analyticsData = (AnalyticsData) this.f29600e) == null) ? new AnalyticsData((String) this.f29598c, t(aVar), strN, "impression-favorite-dish-item", "click-favorite-dish-item", Integer.valueOf(i2), "dish_first", linkedHashMap) : analyticsData;
    }

    public in.swiggy.android.screenshotcapture.kit.q g(String str, in.swiggy.android.screenshotcapture.kit.b bVar, long j2, int i2, int i3, in.swiggy.android.screenshotcapture.kit.a aVar) {
        str.getClass();
        bVar.getClass();
        aVar.getClass();
        Object obj = ((dagger.a) this.f29598c).get();
        obj.getClass();
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) obj);
        bVar2.u();
        Object obj2 = ((dagger.a) this.f29599d).get();
        obj2.getClass();
        Object obj3 = ((dagger.a) this.f29600e).get();
        obj3.getClass();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) obj3;
        String str2 = bVar.f63327a;
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = in.swiggy.android.analytics.gtm.b.b;
        }
        String str3 = str2;
        CaptureTrigger captureTrigger = bVar.b;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar2;
        String strJ = fVar.J();
        String str4 = strJ == null ? "" : strJ;
        String strG = fVar.G();
        String str5 = strG == null ? "" : strG;
        String strS = z.s();
        String str6 = strS == null ? "" : strS;
        String upperCase = Build.MANUFACTURER.toUpperCase();
        String str7 = upperCase == null ? "" : upperCase;
        String str8 = Build.VERSION.RELEASE;
        return new in.swiggy.android.screenshotcapture.kit.q(str, j2, str3, captureTrigger, str4, str5, str6, str7, str8 == null ? "" : str8, Build.VERSION.SDK_INT, "4.122.0", 1895, bVar2.D(), i2, i3, ((Application) this.b).getResources().getDisplayMetrics().densityDpi, p0.k(bVar.f63329d, p0.c()), new y(aVar.f63315a, aVar.b), aVar.y);
    }

    public in.swiggy.android.tejas.feature.dataplatform.model.a h(in.swiggy.android.screenshotcapture.kit.k kVar, String str) {
        long j2;
        synchronized ("gtm_sequence_number") {
            try {
                j2 = ((SharedPreferences) this.b).contains("gtm_sequence_number") ? 1 + ((SharedPreferences) this.b).getLong("gtm_sequence_number", 0L) : 1L;
                ((SharedPreferences) this.b).edit().putLong("gtm_sequence_number", j2).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
        in.swiggy.android.tejas.feature.dataplatform.model.c cVar = new in.swiggy.android.tejas.feature.dataplatform.model.c(j2, androidx.compose.ui.unit.a.g(), "apps-service", System.currentTimeMillis(), "1.0.1", "ScreenshotsEvent");
        com.google.android.play.core.integrity.d dVar = (com.google.android.play.core.integrity.d) this.f29600e;
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f29599d;
        in.swiggy.android.screenshotcapture.kit.q qVar = kVar.f63355h;
        String str2 = kVar.f63349a;
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.f29598c)).t();
        if (strT == null) {
            strT = "";
        }
        if (strT.length() == 0) {
            strT = "0";
        }
        String str3 = strT;
        String str4 = qVar.f63365e;
        List listJ = a0.j(qVar.f63368h, qVar.f63367g);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
        String str5 = qVar.f63363c;
        long j3 = qVar.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("IST"));
        String str6 = simpleDateFormat.format(new Date(j3));
        str6.getClass();
        String strValueOf = String.valueOf(qVar.f63372l);
        String str7 = qVar.f63369i;
        String str8 = qVar.f63366f;
        in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar;
        String strY = com.google.android.gms.dynamite.f.Y(dVar2.a());
        double d2 = dVar.d();
        double dE = dVar.e();
        String strZ = com.google.android.gms.dynamite.f.Z(dVar2.a());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : qVar.s.entrySet()) {
            String str9 = (String) entry.getKey();
            kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) entry.getValue();
            str9.getClass();
            lVar.getClass();
        }
        return new in.swiggy.android.tejas.feature.dataplatform.model.a(cVar, new in.swiggy.android.screenshotcapture.internal.dataplatform.a(str2, str3, str4, strB0, str5, j3, str6, strValueOf, str7, str, str8, strY, d2, dE, strZ, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap)));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData i(String str, AnalyticsData analyticsData) {
        analyticsData.getClass();
        return new AnalyticsData(analyticsData.getScreenName(), analyticsData.getValue(), str, "impression_horizontal_end", "click-item", null, null, (Map) this.f29599d, 96, null);
    }

    public void j(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, c0 c0Var, Function0 function0, String str, boolean z, Function1 function1) {
        c0Var.getClass();
        function0.getClass();
        str.getClass();
        function1.getClass();
        function1.invoke(new p(new r(aVar, DishFirstCartMutation.DECREMENT, str, function0, new i(z, c0Var, this, aVar, 1), null, 152)));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.analytics.a
    public AnalyticsData k(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, Map map) {
        aVar.getClass();
        return new AnalyticsData((String) this.f29598c, t(aVar), n(aVar), null, "click-favorite-dish-item-rx-name", Integer.valueOf(i2), null, map, 72, null);
    }

    public in.swiggy.android.perfkit.memory.c m(String str) {
        AtomicReference atomicReference = (AtomicReference) this.f29600e;
        while (true) {
            in.swiggy.android.perfkit.memory.c cVar = (in.swiggy.android.perfkit.memory.c) atomicReference.get();
            if (cVar == null) {
                break;
            }
            if (!cVar.f61929a.equals(str)) {
                cVar = null;
            }
            if (cVar == null) {
                break;
            }
            while (!atomicReference.compareAndSet(cVar, null)) {
                if (atomicReference.get() != cVar) {
                }
            }
            return cVar;
        }
        return null;
    }

    public String n(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar) {
        GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) this.b;
        if (aVar.getComboItems() != null) {
            return "";
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        LinkedHashMap linkedHashMapF = p0.f(new Pair("t", gridDishFirstSection.getTheme()), new Pair("collid", gridDishFirstSection.getCollectionId()), new Pair("Favorite", String.valueOf(aVar.getMenuItem().getRestaurant().isFavourite)));
        aVar2.getClass();
        return CollectionsKt.b0(linkedHashMapF.entrySet(), "~", null, null, new in.swiggy.android.swiggylynx.plugin.cart.h(20), 30);
    }

    public androidx.compose.material.pullrefresh.a o() {
        androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("controlPoint1");
        throw null;
    }

    public androidx.compose.material.pullrefresh.a p() {
        androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) this.f29598c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("controlPoint2");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    public in.swiggy.android.analytics.gtm.c q(CTA cta, String str, String str2, boolean z) {
        String str3;
        String str4;
        String strD;
        String str5;
        CtaMetaInfo meta;
        String link;
        String link2;
        boolean zX = false;
        boolean zX2 = (cta == null || (link2 = cta.getLink()) == null) ? false : x.x(link2, "swiggydiners://buydeal", false);
        if (cta != null && (link = cta.getLink()) != null) {
            zX = x.x(link, "swiggydiners://pay", false);
        }
        Object obj = this.b;
        String link3 = null;
        if (zX2) {
            if (cta != null && (meta = cta.getMeta()) != null) {
                link3 = meta.getLottieUrl();
            }
            return ((in.swiggy.android.analytics.interfaces.a) obj).f(9999, str2, "book_a_table", z ? "book_a_table_view" : "book_a_table_click", androidx.camera.camera2.internal.l.q("{ \"restaurantId\": \"", str, "\", \"dealCategory\": \"", (link3 == null || link3.length() == 0) ? "reservation" : "peakTimeAccess", "\" }"));
        }
        if (!zX) {
            return null;
        }
        link3 = cta != null ? cta.getLink() : null;
        if (link3 == null || StringsKt.T(link3)) {
            if (z) {
                str3 = "pay_bill_view";
            } else {
                str3 = "pay_bill_click";
            }
            str4 = str3;
            strD = defpackage.w.D("{ \"restaurantId\": \"", str, "\" }");
            str5 = "pay_bill_btn";
        } else {
            try {
                String queryParameter = Uri.parse(link3).getQueryParameter("subPage");
                if (queryParameter == null || !queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    if (z) {
                        str3 = "pay_bill_view";
                    } else {
                        str3 = "pay_bill_click";
                    }
                    str4 = str3;
                    strD = defpackage.w.D("{ \"restaurantId\": \"", str, "\" }");
                    str5 = "pay_bill_btn";
                } else {
                    strD = defpackage.w.D("{ \"restaurantId\": \"", str, "\", \"payment_flow\": \"Scan QR\" }");
                    str5 = "scan-qr-paybill-btn";
                    str4 = "scan_qr_paybill_click";
                }
            } catch (Exception unused) {
            }
        }
        return ((in.swiggy.android.analytics.interfaces.a) obj).f(9999, str2, str5, str4, strD);
    }

    public NetworkProfile r() {
        return ((in.swiggy.android.perfkit.perfprofiling.network.d) v(4)).f61985g;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        int i2 = this.f29597a;
        Object obj = this.b;
        switch (i2) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str = (String) this.f29598c;
                ((s) obj).put(str, drawable);
                if (Intrinsics.e((String) ((h1) this.f29599d).getValue(), str)) {
                    ((h1) this.f29600e).setValue(drawable);
                }
                break;
            default:
                if (((Boolean) ((Function0) this.f29599d).invoke()).booleanValue()) {
                    ((ImageView) obj).setImageDrawable(drawable);
                    ((Function0) this.f29598c).invoke();
                    break;
                }
                break;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        switch (this.f29597a) {
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                break;
            default:
                ((Function0) this.f29600e).invoke();
                break;
        }
    }

    public in.swiggy.android.perfkit.perfprofiling.base.a v(int i2) {
        Object aVar;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.f29599d;
        String str = (String) this.f29598c;
        Context context = (Context) this.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f29600e;
        Integer numValueOf = Integer.valueOf(i2);
        Object obj = linkedHashMap.get(numValueOf);
        if (obj == null) {
            if (i2 == 0) {
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.frame.a(context, str, jVar, 1);
            } else if (i2 == 1) {
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.frame.a(context, str, jVar, 0);
            } else if (i2 == 2) {
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.memory.a(context, jVar);
            } else if (i2 == 3) {
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.storage.a(jVar);
            } else if (i2 == 4) {
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.network.d(context, jVar);
            } else {
                if (i2 != 5) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "NO SUCH PERFORMANCE CLASS EXISTS: "));
                    return null;
                }
                context.getClass();
                str.getClass();
                aVar = new in.swiggy.android.perfkit.perfprofiling.battery.b(context, jVar);
            }
            obj = aVar;
            linkedHashMap.put(numValueOf, obj);
        }
        in.swiggy.android.perfkit.perfprofiling.base.a aVar2 = (in.swiggy.android.perfkit.perfprofiling.base.a) obj;
        try {
            if (System.currentTimeMillis() - aVar2.f61965e >= aVar2.a() * 1000.0f || aVar2.b == PerformanceLevel.UNKNOWN) {
                aVar2.f61965e = System.currentTimeMillis();
                in.swiggy.android.perfkit.perfprofiling.base.b bVarD = aVar2.d();
                PerformanceLevel performanceLevel = bVarD.f61966a;
                boolean z = aVar2.f61963c.getValue() != performanceLevel;
                if (z) {
                    aVar2.b = performanceLevel;
                    aVar2.f61963c.k(performanceLevel);
                    aVar2.f61962a.y(aVar2.c(), performanceLevel, bVarD.b);
                }
                in.swiggy.android.perfkit.perfprofiling.utils.a aVarB = aVar2.b();
                aVarB.getClass();
                performanceLevel.getClass();
                if (aVarB.b && z) {
                    aVarB.c("PERFORMANCE LEVEL: " + performanceLevel.name());
                }
            }
        } catch (Exception e2) {
            aVar2.b().b(e2);
        }
        return aVar2;
    }

    public PerformanceLevel w(int i2) {
        return v(i2).b;
    }

    public androidx.compose.material.pullrefresh.a x() {
        androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) this.f29599d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("reflectedControlPoint1");
        throw null;
    }

    public androidx.compose.material.pullrefresh.a y() {
        androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) this.f29600e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("reflectedControlPoint2");
        throw null;
    }

    private final void K() {
    }

    public e(Function2 function2, Function0 function0, Function0 function1, Function2 function3) {
        this.f29597a = 23;
        this.b = function2;
        this.f29599d = function0;
        this.f29598c = function1;
        this.f29600e = function3;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f29597a = i2;
        this.b = obj;
        this.f29598c = obj2;
        this.f29599d = obj3;
        this.f29600e = obj4;
    }

    public e(androidx.work.impl.model.m mVar, in.swiggy.android.perfkit.memory.e eVar, in.swiggy.android.perfkit.memory.d dVar) {
        this.f29597a = 19;
        this.b = mVar;
        this.f29598c = eVar;
        this.f29599d = dVar;
        this.f29600e = new AtomicReference();
    }

    public e(in.swiggy.android.discovery.tabs.transformers.a aVar, in.swiggy.android.discovery.tabs.transformers.a aVar2, dagger.a aVar3) {
        this.f29597a = 9;
        aVar3.getClass();
        this.b = aVar;
        this.f29598c = aVar2;
        this.f29599d = aVar3;
        this.f29600e = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 7));
    }

    public e(in.swiggy.android.instamart.repository.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.mvvm.services.k kVar) {
        this.f29597a = 5;
        iVar.getClass();
        jVar.getClass();
        kVar.getClass();
        this.b = iVar;
        this.f29598c = jVar;
        this.f29599d = kVar;
        this.f29600e = LazyKt.lazy(new in.swiggy.android.compose.cartcrouton.f(this, 16));
    }

    public e(GridDishFirstSection gridDishFirstSection, String str, Map map, AnalyticsData analyticsData) {
        this.f29597a = 28;
        gridDishFirstSection.getClass();
        str.getClass();
        this.b = gridDishFirstSection;
        this.f29598c = str;
        this.f29599d = map;
        this.f29600e = analyticsData;
    }

    public e(in.swiggy.android.mvvm.services.k kVar) {
        this.f29597a = 12;
        kVar.getClass();
        this.b = kVar;
    }

    public e(SearchOnReorderActivity searchOnReorderActivity, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.menupage.d dVar, IFeatureFlags iFeatureFlags) {
        this.f29597a = 8;
        dVar.getClass();
        iFeatureFlags.getClass();
        this.b = searchOnReorderActivity;
        this.f29598c = aVar;
        this.f29599d = dVar;
        this.f29600e = iFeatureFlags;
    }

    public e(Context context, String str, in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar) {
        this.f29597a = 20;
        context.getClass();
        str.getClass();
        this.b = context;
        this.f29598c = str;
        this.f29599d = jVar;
        this.f29600e = new LinkedHashMap();
        PerformanceClass.Companion.getClass();
        Iterator it = in.swiggy.android.perfkit.perfprofiling.constants.a.b().iterator();
        while (it.hasNext()) {
            v(((Number) it.next()).intValue());
        }
    }

    public e(AppCompatActivity appCompatActivity, AppType appType, in.swiggy.android.permission.d dVar, in.swiggy.android.swiggylynx.plugin.irctcplugin.c cVar) {
        ThemeType themeType;
        Context applicationContext;
        MutableLiveData mutableLiveData;
        in.swiggy.android.permission.c cVar2;
        MutableLiveData mutableLiveData2;
        this.f29597a = 4;
        appType.getClass();
        this.b = new in.swiggy.android.commonsui.notificationpermission.a();
        this.f29598c = appCompatActivity;
        this.f29599d = appType;
        this.f29600e = cVar;
        if (Build.VERSION.SDK_INT < 33) {
            if ((appCompatActivity == null || (applicationContext = appCompatActivity.getApplicationContext()) == null) ? false : new androidx.core.app.a1(applicationContext).b.areNotificationsEnabled()) {
                cVar.invoke(Boolean.TRUE);
                return;
            }
            if (in.swiggy.android.commonsui.notificationpermission.b.f32307a[appType.ordinal()] == 1) {
                themeType = ThemeType.INSTAMART_LIGHT;
            } else {
                themeType = ThemeType.DEFAULT;
            }
            D(appCompatActivity, themeType);
            return;
        }
        if (appCompatActivity != null) {
            if (dVar != null && (mutableLiveData2 = dVar.f62156f) != null) {
                mutableLiveData2.removeObservers(appCompatActivity);
            }
            if (dVar != null && (cVar2 = dVar.f62154d) != null) {
                cVar2.invoke();
            }
            if (dVar == null || (mutableLiveData = dVar.f62156f) == null) {
                return;
            }
            mutableLiveData.observe(appCompatActivity, new in.swiggy.android.activities.l(3, new coil3.disk.a(this, 28)));
        }
    }

    public e(LifecycleOwner lifecycleOwner, androidx.activity.result.b bVar, FragmentActivity fragmentActivity) {
        this.f29597a = 10;
        lifecycleOwner.getClass();
        this.b = lifecycleOwner;
        this.f29598c = bVar;
        this.f29599d = fragmentActivity;
        this.f29600e = new MutableLiveData();
    }

    public e(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2) {
        this.f29597a = 11;
        aVar.getClass();
        aVar2.getClass();
        this.b = aVar;
        this.f29598c = aVar2;
        this.f29599d = "";
        this.f29600e = "";
    }

    public e(Application application, dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        this.f29597a = 22;
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.b = application;
        this.f29598c = aVar;
        this.f29599d = aVar2;
        this.f29600e = aVar3;
    }

    public e(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.j jVar, Context context, IFeatureFlags iFeatureFlags) {
        this.f29597a = 1;
        cVar.getClass();
        jVar.getClass();
        context.getClass();
        iFeatureFlags.getClass();
        this.b = cVar;
        this.f29598c = jVar;
        this.f29599d = context;
        this.f29600e = iFeatureFlags;
    }

    public e(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2, com.google.android.play.core.integrity.d dVar) {
        this.f29597a = 21;
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.b = sharedPreferences;
        this.f29598c = aVar;
        this.f29599d = aVar2;
        this.f29600e = dVar;
    }

    public e(SharedPreferences sharedPreferences, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        this.f29597a = 26;
        sharedPreferences.getClass();
        iVar.getClass();
        jVar.getClass();
        this.b = sharedPreferences;
        this.f29598c = iVar;
        this.f29599d = jVar;
        this.f29600e = new in.swiggy.android.commonapp.search.compose.result.filters.i(7);
    }

    public e(in.swiggy.android.navigation.a aVar, SharedPreferences sharedPreferences, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.compass.defaulting.d dVar) {
        this.f29597a = 7;
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        this.b = aVar;
        this.f29598c = sharedPreferences;
        this.f29599d = bVar;
        this.f29600e = dVar;
    }

    public e(dagger.a aVar, dagger.a aVar2, in.swiggy.android.tejas.feature.settings.repository.a aVar3, in.swiggy.android.feature.featureFlags.v2.d dVar, in.swiggy.android.feature.featureFlags.v2.usecase.a aVar4) {
        this.f29597a = 18;
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        dVar.getClass();
        aVar4.getClass();
        this.b = aVar;
        this.f29598c = aVar2;
        this.f29599d = aVar3;
        this.f29600e = aVar4;
    }

    public e(AppCompatActivity appCompatActivity, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.imOverlay.dagger.screenNavigation.a aVar) {
        this.f29597a = 17;
        appCompatActivity.getClass();
        kVar.getClass();
        aVar.getClass();
        this.b = appCompatActivity;
        this.f29598c = kVar;
        this.f29599d = aVar;
    }

    public e(ICartServiceProvider iCartServiceProvider, b2 b2Var, in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar, io.reactivex.internal.disposables.a aVar) {
        this.f29597a = 25;
        iCartServiceProvider.getClass();
        b2Var.getClass();
        aVar.getClass();
        this.b = iCartServiceProvider;
        this.f29598c = b2Var;
        this.f29599d = gVar;
        this.f29600e = aVar;
    }

    public e() {
        this.f29597a = 24;
        this.b = new int[2];
        this.f29598c = new Point();
        this.f29599d = new Point();
        this.f29600e = new Point();
    }

    public e(in.swiggy.android.compose.search.result.veg.e eVar, in.swiggy.android.commonapp.search.compose.result.r rVar, in.swiggy.android.compose.search.result.k0 k0Var) {
        this.f29597a = 3;
        eVar.getClass();
        this.b = eVar;
        this.f29598c = rVar;
        this.f29599d = k0Var;
    }

    public e(Function0 function0, ImageView imageView, Function0 function1, Function0 function2) {
        this.f29597a = 29;
        this.f29599d = function0;
        this.b = imageView;
        this.f29598c = function1;
        this.f29600e = function2;
    }

    public e(in.swiggy.android.foodcartcommons.services.b bVar, MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem) {
        this.f29597a = 15;
        this.f29600e = bVar;
        this.b = menuItem;
        this.f29598c = restaurant;
        this.f29599d = menuComboItem;
    }
}
