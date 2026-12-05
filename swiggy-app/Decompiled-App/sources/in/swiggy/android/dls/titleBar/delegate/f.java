package in.swiggy.android.dls.titleBar.delegate;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.lazy.b0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.i;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.CriticalCommsWidget;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.services.HyperServices;
import in.swiggy.android.bottombar.k;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.fragments.quickoverlay.v;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.instamart_widgets.databinding.p;
import in.swiggy.android.menupage.databinding.o;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.databinding.z;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.nux.viewmodels.loginsignup.n;
import in.swiggy.android.searchcommons.r;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenEntry;
import in.swiggy.android.track.v4.instrumentation.TrackM2Instrumentation$Source;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferItemV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DineCashOfferItem;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.r0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements k, r0, in.swiggy.android.imPdp.views.e, i, in.swiggy.android.payment.utility.b, in.swiggy.android.searchcommons.g, Callback, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45292a;
    public Object b;

    public f(int i2) {
        this.f45292a = 17;
        this.b = new LruCache(i2);
    }

    public static LinkedHashMap w(TrackM2Instrumentation$Source trackM2Instrumentation$Source, String str, l lVar) {
        LinkedHashMap linkedHashMapI = p0.i(new Pair("source", trackM2Instrumentation$Source.getValue()), new Pair("order_id", str));
        String strH = lVar.h();
        if (strH != null) {
            linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, strH);
        }
        return linkedHashMapI;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f45292a) {
            case 23:
                ((AppCompatImageView) this.b).setVisibility(8);
                break;
            case 24:
                AppCompatImageView appCompatImageView = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b) this.b).u.w;
                appCompatImageView.setImageDrawable(new ColorDrawable(appCompatImageView.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_grey_d7d7e0)));
                break;
            case 25:
                ((RecommendedMenuItem) this.b).f80996a.p.setVisibility(8);
                break;
            case 26:
                ((RestaurantListItem) this.b).getItemLogoImageView().setVisibility(4);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ImageView imageView = (ImageView) this.b;
                Context context = imageView.getContext();
                context.getClass();
                if (m.s0(context) == ThemeColorMode.Dark) {
                    imageView.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark);
                } else {
                    imageView.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                }
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                break;
            case 28:
                ((OfferItemV2) this.b).f83081d.setBackground(null);
                break;
            default:
                ((DineCashOfferItem) this.b).f83146f.setImageDrawable(null);
                break;
        }
    }

    @Override // in.swiggy.android.payment.utility.b
    public void a() {
        ((in.swiggy.android.payment.utility.juspay.b) this.b).f61790m = false;
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        switch (this.f45292a) {
            case 7:
                p pVar = (p) this.b;
                String strS = com.bumptech.glide.d.S(pVar.C);
                in.swiggy.android.instamart_widgets.instamartfeedback.b bVar = pVar.O;
                if (bVar != null && (observableField = bVar.D) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 8:
                o oVar = (o) this.b;
                String strS2 = com.bumptech.glide.d.S(oVar.x);
                in.swiggy.android.feature.search.searchbar.a aVar = oVar.y;
                if (aVar != null) {
                    aVar.f50494g.f(strS2);
                }
                break;
            case 12:
                z zVar = (z) this.b;
                String strS3 = com.bumptech.glide.d.S(zVar.C);
                n nVar = zVar.G;
                if (nVar != null && (observableField2 = nVar.X1) != null) {
                    observableField2.f(strS3);
                    break;
                }
                break;
            default:
                c0 c0Var = (c0) this.b;
                boolean zIsChecked = c0Var.H.isChecked();
                e0 e0Var = c0Var.J;
                if (e0Var != null && (observableBoolean = e0Var.e1) != null) {
                    observableBoolean.f(zIsChecked);
                    break;
                }
                break;
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public void c(Function1 function1) {
        try {
            for (r rVar : ((LruCache) this.b).snapshot().values()) {
                try {
                    rVar.getClass();
                    function1.invoke(rVar);
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public void clear() {
        try {
            ((LruCache) this.b).evictAll();
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.bottombar.k
    public void d(int i2, b0 b0Var) {
        Integer numE;
        CTA cta;
        String link;
        Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
        in.swiggy.android.feature.bottombar.f fVar = (in.swiggy.android.feature.bottombar.f) this.b;
        IFeatureFlags iFeatureFlags = fVar.f47781m;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        int i3 = 0;
        if (j.O(iFeatureFlags.getValue("disable_cross_pollination_exit_interventions"), false) || (numE = fVar.e()) == null || i2 == numE.intValue()) {
            b0Var.invoke(Boolean.TRUE);
            return;
        }
        BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.W(i2, ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).b());
        if (bottomBarInfo == null || (cta = bottomBarInfo.getCta()) == null || (link = cta.getLink()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((t) fVar.f47772d.get())).v();
        if (lifecycleOwnerV instanceof in.swiggy.android.bottombar.interfaces.b) {
            ((in.swiggy.android.bottombar.interfaces.b) lifecycleOwnerV).D0(link, bottomBarInfo.getTitle(), new in.swiggy.android.feature.bottombar.d(i3, b0Var));
        } else {
            b0Var.invoke(Boolean.TRUE);
        }
    }

    @Override // in.swiggy.android.payment.utility.b
    public void e(Map map) {
        map.getClass();
        in.swiggy.android.payment.utility.juspay.b bVar = (in.swiggy.android.payment.utility.juspay.b) this.b;
        AppCompatActivity appCompatActivity = (AppCompatActivity) bVar.f61779a.get();
        if (appCompatActivity == null || appCompatActivity.isDestroyed()) {
            return;
        }
        bVar.f61787j = map;
        List list = (List) map.get("CHECKOUT");
        JuspayAuthTokenEntry juspayAuthTokenEntry = list != null ? (JuspayAuthTokenEntry) CollectionsKt.firstOrNull(list) : null;
        String strA = juspayAuthTokenEntry != null ? juspayAuthTokenEntry.getAuthToken() : null;
        int i2 = 0;
        if (strA == null) {
            bVar.f61790m = false;
            return;
        }
        bVar.f61785h = strA;
        String strB = juspayAuthTokenEntry.getExtendedCustomerId();
        if (strB == null) {
            strB = "";
        }
        bVar.f61786i = strB;
        SharedPreferences sharedPreferences = bVar.w;
        if (sharedPreferences == null) {
            Intrinsics.l("preferences");
            throw null;
        }
        String string = sharedPreferences.getString("android_in_app_upi_issuing_psp", "YES_BIZ");
        String str = string == null ? "YES_BIZ" : string;
        String strConcat = "com.swiggy".concat("_android");
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f61780c).t();
        strT.getClass();
        in.swiggy.android.tejas.payment.model.juspay.request.l.a aVar = new in.swiggy.android.tejas.payment.model.juspay.request.l.a("com.swiggy", strConcat, strT, PaymentConstants.ENVIRONMENT.PRODUCTION, strA);
        in.swiggy.android.payment.utility.inappupi.a aVar2 = bVar.y;
        if (aVar2 == null) {
            Intrinsics.l("inAppUPIManager");
            throw null;
        }
        if (((in.swiggy.android.feature.inAppUpi.e) aVar2).d()) {
            aVar.c();
            aVar.d();
            aVar.b(str);
            aVar.a(strB);
        }
        JSONObject jSONObject = new JSONObject(m.t().c(new in.swiggy.android.tejas.payment.model.juspay.request.l(aVar)));
        HyperServices hyperServices = bVar.f61784g;
        if (hyperServices != null) {
            hyperServices.initiate(jSONObject, new in.swiggy.android.payment.utility.juspay.a(bVar, i2));
        }
        bVar.j(jSONObject);
        bVar.f61790m = false;
    }

    @Override // in.swiggy.android.searchcommons.g
    public void f(String str, r rVar) {
        str.getClass();
        if (StringsKt.T(str)) {
            return;
        }
        try {
            ((LruCache) this.b).put(str, rVar);
        } catch (Exception unused) {
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public r get(String str) {
        str.getClass();
        if (StringsKt.T(str)) {
            return null;
        }
        try {
            return (r) ((LruCache) this.b).get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public String h(in.swiggy.android.widget.compact.item.v2.compose.factory.h hVar, String str) {
        String context;
        String str2;
        AnalyticsData analyticsData = hVar.f69771d;
        Restaurant restaurant = hVar.f69770c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = hVar.b.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(hVar.f69773f)), "source_item_id", hVar.f69775h), "source_item_section", hVar.f69774g), "section", "cross sell");
        ArrayList arrayListB = ((in.swiggy.android.web.intentChooser.b) this.b).f(restaurant).getCart().B();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4);
        Map map = hVar.f69777j;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = hVar.f69780m;
        if (str5 == null) {
            str5 = "";
        }
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str5);
        String str6 = hVar.f69776i;
        if (str6 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "requestId", str6);
        }
        String str7 = hVar.f69779l;
        return str7 != null ? in.swiggy.android.searchutils.c.d(strD4, "widget_name", str7) : strD4;
    }

    public void i(int i2) {
        in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) ((IMPdpFragment) this.b).u1();
        hVar.c0.f(i2 == 800);
        Object objW = CollectionsKt.W(hVar.f52872j, hVar.f52867e);
        u uVar = objW instanceof u ? (u) objW : null;
        if (uVar != null) {
            ((in.swiggy.android.imPdp.viewmodels.z) uVar.M4.getF87262a()).f52974f.f(i2 == 800);
            if (uVar.M3 || uVar.V4 || i2 != 0) {
                return;
            }
            uVar.f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamart.pdp.f.f54034a));
            uVar.V4 = true;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f45292a) {
            case 23:
                ((AppCompatImageView) this.b).setVisibility(0);
                break;
            case 25:
                ((RecommendedMenuItem) this.b).f80996a.p.setVisibility(0);
                break;
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public boolean k(Set set) {
        set.getClass();
        try {
            if (!set.isEmpty()) {
                Set setKeySet = ((LruCache) this.b).snapshot().keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (set.contains((String) it.next())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void l(TrackM2Instrumentation$Source trackM2Instrumentation$Source, String str, l lVar, boolean z, String str2) {
        in.swiggy.android.services.track.a aVar = (in.swiggy.android.services.track.a) this.b;
        trackM2Instrumentation$Source.getClass();
        str.getClass();
        lVar.getClass();
        if (trackM2Instrumentation$Source == TrackM2Instrumentation$Source.TRACK_LAYOUT && z) {
            LinkedHashMap linkedHashMapW = w(trackM2Instrumentation$Source, str, lVar);
            linkedHashMapW.put("stage", "refresh_skipped");
            linkedHashMapW.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "Layout signal not consumed");
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    linkedHashMapW.put("track_page_state", str2);
                }
            }
            aVar.a("TrackM2ForceRefresh", linkedHashMapW);
        }
        List<ListingCardEntity> listI = lVar.i();
        if ((listI instanceof Collection) && listI.isEmpty()) {
            return;
        }
        for (ListingCardEntity listingCardEntity : listI) {
            if (!(listingCardEntity instanceof in.swiggy.android.track.v4.data.criticalcomms.model.g)) {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d) {
                    AnyMessage anyMessageA = ((in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity).a();
                    if (Intrinsics.e(anyMessageA != null ? anyMessageA.getTypeUrl() : null, CriticalCommsWidget.ADAPTER.getTypeUrl())) {
                    }
                }
            }
            List listI2 = lVar.i();
            boolean z2 = false;
            if (!(listI2 instanceof Collection) || !listI2.isEmpty()) {
                Iterator it = listI2.iterator();
                while (it.hasNext()) {
                    if (((ListingCardEntity) it.next()) instanceof in.swiggy.android.tejas.feature.listing.rdg.model.c) {
                        z2 = true;
                        break;
                    }
                }
            }
            aVar.a("TrackM2ImmersiveAds", p0.k(w(trackM2Instrumentation$Source, str, lVar), o0.b(new Pair("immersive_ads_in_response", Boolean.valueOf(z2)))));
            return;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void m(q0 q0Var, Priority priority) {
        int i2 = this.f45292a;
        priority.getClass();
        switch (i2) {
            case 4:
                v vVar = (v) this.b;
                vVar.T1 = q0Var;
                ExoPlayerProvider$Priority exoPlayerProvider$Priority = ExoPlayerProvider$Priority.Immediate;
                exoPlayerProvider$Priority.getClass();
                vVar.k3().f(vVar, exoPlayerProvider$Priority);
                break;
            case 5:
                in.swiggy.android.imOverlay.viewmodels.g gVar = (in.swiggy.android.imOverlay.viewmodels.g) this.b;
                gVar.C = q0Var;
                ExoPlayerProvider$Priority exoPlayerProvider$Priority2 = ExoPlayerProvider$Priority.Immediate;
                exoPlayerProvider$Priority2.getClass();
                gVar.k3().f(gVar, exoPlayerProvider$Priority2);
                break;
            default:
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) this.b;
                bVar.w = q0Var;
                ExoPlayerProvider$Priority exoPlayerProvider$Priority3 = priority == Priority.Immediate ? ExoPlayerProvider$Priority.Immediate : ExoPlayerProvider$Priority.Default;
                exoPlayerProvider$Priority3.getClass();
                bVar.k3().f(bVar, exoPlayerProvider$Priority3);
                break;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void n(q0 q0Var) {
        switch (this.f45292a) {
            case 4:
                v vVar = (v) this.b;
                vVar.T1 = null;
                vVar.releasePlayer();
                break;
            case 5:
                in.swiggy.android.imOverlay.viewmodels.g gVar = (in.swiggy.android.imOverlay.viewmodels.g) this.b;
                gVar.C = null;
                gVar.releasePlayer();
                break;
            default:
                in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) this.b;
                if (Intrinsics.e(bVar.w, q0Var)) {
                    bVar.w = null;
                }
                bVar.releasePlayer();
                break;
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        ((in.swiggy.android.services.network.handlers.a) this.b).getClass();
        w.i("NetworkPreHeatWorker", String.valueOf(iOException.getMessage()), iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        call.getClass();
        response.getClass();
    }

    public void t() {
        in.swiggy.android.mxn.feature.stackedwidget.g gVar = (in.swiggy.android.mxn.feature.stackedwidget.g) this.b;
        in.swiggy.android.mxn.feature.stackedwidget.n nVar = gVar.o;
        if (nVar.M.c()) {
            List listL = nVar.M.l();
            Iterator it = listL.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((TabEntity) it.next()).getData().getId(), gVar.f59160h.g())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0 || listL.isEmpty()) {
                return;
            }
            nVar.S3().T3(((TabEntity) listL.get(i2 < listL.size() + (-1) ? i2 + 1 : 0)).getData().getId());
        }
    }

    public void u() {
        in.swiggy.android.mxn.feature.stackedwidget.g gVar = (in.swiggy.android.mxn.feature.stackedwidget.g) this.b;
        in.swiggy.android.mxn.feature.stackedwidget.n nVar = gVar.o;
        if (nVar.M.c()) {
            List listL = nVar.M.l();
            Iterator it = listL.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((TabEntity) it.next()).getData().getId(), gVar.f59160h.g())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0 || listL.isEmpty()) {
                return;
            }
            nVar.S3().T3(((TabEntity) listL.get(i2 <= 0 ? listL.size() - 1 : i2 - 1)).getData().getId());
        }
    }

    public void v(in.swiggy.android.track.v4.instrumentation.d dVar, androidx.compose.ui.platform.b bVar) {
        dVar.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("order_id", dVar.f66845a), new Pair("source", dVar.b.getValue()), new Pair("stage", bVar.f8001a));
        long jElapsedRealtime = SystemClock.elapsedRealtime() - dVar.f66848e;
        if (jElapsedRealtime < 0) {
            jElapsedRealtime = 0;
        }
        linkedHashMapI.put("duration_ms", Long.valueOf(jElapsedRealtime));
        String str = dVar.f66846c;
        if (str != null) {
            linkedHashMapI.put("track_page_state", str);
        }
        String str2 = dVar.f66847d;
        if (str2 != null) {
            linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str2);
        }
        String str3 = (String) bVar.b;
        if (str3 != null) {
            linkedHashMapI.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str3);
        }
        ((in.swiggy.android.services.track.a) this.b).a("TrackM2ForceRefresh", linkedHashMapI);
    }

    public /* synthetic */ f(Object obj, int i2) {
        this.f45292a = i2;
        this.b = obj;
    }

    public /* synthetic */ f(byte b, int i2) {
        this.f45292a = i2;
    }

    public f() {
        this.f45292a = 0;
        this.b = new androidx.interpolator.view.animation.b();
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
}
