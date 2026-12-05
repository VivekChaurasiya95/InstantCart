package in.swiggy.android.discovery.datamanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.databinding.ObservableBoolean;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moengage.core.internal.data.reports.l;
import com.moengage.core.internal.repository.e;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.usecases.w;
import in.swiggy.android.discovery.utils.cache.n;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ContextualTriggerGroupedEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ShimmerCommsGroupedEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemsOrientation;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarVariant;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.DineoutScenesXP;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.InstamartScreenXP;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.feature.model.IMMigrationDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.discovery.pageskeleton.datamanager.b {
    public final q0 A;
    public final j0 B;
    public final j0 C;
    public final io.reactivex.processors.c D;
    public boolean E;
    public boolean F;
    public i G;
    public final Lazy H;
    public final ObservableBoolean I;
    public volatile w J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f41785a;
    public final in.swiggy.android.commons.utils.gson.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f41786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.model.c f41788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f41790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f41791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f41792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f41793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f41794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CommonAppApplication f41795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f41796m;
    public final in.swiggy.android.deeplink.interfaces.b n;
    public final in.swiggy.android.commons.utils.a o;
    public String p;
    public HashSet q;
    public final ReentrantLock r;
    public final ReentrantLock s;
    public i t;
    public boolean u;
    public boolean v;
    public String w;
    public in.swiggy.koordinates.core.e x;
    public boolean y;
    public boolean z;

    public c(SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.gson.c cVar, d dVar, in.swiggy.android.analytics.interfaces.a aVar, androidx.work.impl.model.c cVar2, in.swiggy.android.commons.utils.contextservice.c cVar3, dagger.a aVar2, IFeatureFlags iFeatureFlags, n nVar, in.swiggy.android.analytics.newrelic.b bVar, e eVar, in.swiggy.android.apps.swiggy.a aVar3, SwiggyApplication swiggyApplication, k kVar, in.swiggy.android.deeplink.interfaces.b bVar2, in.swiggy.android.commons.utils.a aVar4) {
        sharedPreferences.getClass();
        aVar.getClass();
        cVar3.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        nVar.getClass();
        bVar.getClass();
        swiggyApplication.getClass();
        kVar.getClass();
        bVar2.getClass();
        aVar4.getClass();
        this.f41785a = sharedPreferences;
        this.b = cVar;
        this.f41786c = dVar;
        this.f41787d = aVar;
        this.f41788e = cVar2;
        this.f41789f = cVar3;
        this.f41790g = aVar2;
        this.f41791h = iFeatureFlags;
        this.f41792i = nVar;
        this.f41793j = bVar;
        this.f41794k = eVar;
        this.f41795l = swiggyApplication;
        this.f41796m = kVar;
        this.n = bVar2;
        this.o = aVar4;
        this.r = new ReentrantLock();
        this.s = new ReentrantLock();
        this.v = true;
        this.A = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 4);
        this.B = j0VarB;
        this.C = j0VarB;
        this.D = new io.reactivex.processors.c();
        this.H = LazyKt.lazy(new l(this, 28));
        this.I = new ObservableBoolean(false);
    }

    public static i E(i iVar) {
        ArrayList arrayList = new ArrayList();
        List<ListingCardEntity> listG = iVar.g();
        if (listG != null) {
            for (ListingCardEntity listingCardEntity : listG) {
                if ((listingCardEntity instanceof SearchBarEntity) || (listingCardEntity instanceof ContextualTriggerGroupedEntity) || (listingCardEntity instanceof ShimmerCommsGroupedEntity)) {
                    arrayList.add(listingCardEntity);
                }
            }
        }
        return new i(arrayList, UxVersion.UX_VERSION_UX4, iVar.f(), p0.c(), p0.c(), p0.c(), p0.c(), p0.c(), 512);
    }

    public final boolean A() {
        String value = this.f41791h.getValue("native_instamart_offers_page_enabled");
        if (value == null) {
            value = "true";
        }
        return j.O(value, false);
    }

    public final boolean B() {
        String value = this.f41791h.getValue("native_instamart_reorder_page_enabled");
        if (value == null) {
            value = "true";
        }
        return j.O(value, false);
    }

    public final boolean C() {
        String value = this.f41791h.getValue("native_instamart_search_page_enabled_v2");
        if (value == null) {
            value = "true";
        }
        return j.O(value, false);
    }

    public final boolean D() {
        BottomBarEntity bottomBarEntity;
        List listH = h();
        if (listH == null) {
            listH = EmptyList.f87280a;
        }
        return (listH.size() == 1 || (bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(listH)) == null || bottomBarEntity.getBottomBarVariant() != BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2) ? false : true;
    }

    public final void F(boolean z) {
        boolean z2;
        synchronized (this.s) {
            z2 = false;
            this.z = false;
            q0 q0Var = this.A;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
        }
        synchronized (this.r) {
            if (z) {
                this.t = null;
                this.E = true;
            }
        }
        if (!((in.swiggy.android.commons.utils.contextservice.b) this.f41789f).J() && z) {
            z2 = true;
        }
        this.y = z2;
    }

    public final void G(i iVar) {
        List<ListingCardEntity> listG;
        SharedPreferences sharedPreferences = this.f41785a;
        com.facebook.appevents.internal.e.P(sharedPreferences, "instamart_available", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (!in.swiggy.android.widget.list.expandable.cta.di.a.A(this.f41791h) || (listG = iVar.g()) == null) {
            return;
        }
        for (ListingCardEntity listingCardEntity : listG) {
            if (listingCardEntity instanceof BottomBarEntity) {
                String link = ((BottomBarEntity) listingCardEntity).getData().getCta().getLink();
                if (link == null) {
                    link = "";
                }
                if (StringsKt.K(link, "instamart", false)) {
                    com.facebook.appevents.internal.e.P(sharedPreferences, "instamart_available", "true");
                    return;
                }
            }
        }
    }

    public final BottomBarItemsOrientation a() {
        BottomBarItemsOrientation layoutOrientation;
        ArrayList arrayListH = h();
        if (arrayListH != null) {
            if (arrayListH.size() != 2 || D()) {
                BottomBarEntity bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayListH);
                layoutOrientation = bottomBarEntity != null ? bottomBarEntity.getLayoutOrientation() : null;
            } else {
                layoutOrientation = BottomBarItemsOrientation.HORIZONTAL;
            }
            if (layoutOrientation != null) {
                return layoutOrientation;
            }
        }
        return BottomBarItemsOrientation.VERTICAL;
    }

    public final i b() {
        String str = "";
        String string = this.f41785a.getString("page_skeleton_response", "");
        try {
            kotlin.k kVar = Result.b;
            if (string != null && string.length() != 0) {
                if (this.E) {
                    this.E = false;
                    in.swiggy.android.analytics.interfaces.a aVar = this.f41787d;
                    String str2 = this.w;
                    if (str2 == null) {
                        str2 = "-";
                    }
                    this.f41787d.a(aVar.f(9999, "ux4-home-page", "page-skeleton-saved-response", string, str2));
                }
                i iVar = (i) this.b.a(string, i.class);
                if (iVar.i() == UxVersion.UX_VERSION_UX4 && !((SharedPreferences) this.f41788e.f12620a).contains("skeleton_cache_version")) {
                    return E(iVar);
                }
                Map mapE = iVar.e();
                if (mapE == null) {
                    InstamartScreenXP instamartScreenXP = InstamartScreenXP.HOME;
                    Boolean bool = Boolean.FALSE;
                    mapE = p0.g(new Pair(instamartScreenXP, bool), new Pair(InstamartScreenXP.Offers, bool), new Pair(InstamartScreenXP.Categories, bool), new Pair(InstamartScreenXP.Handpicked, bool));
                }
                String strF = iVar.f();
                if (strF != null) {
                    str = strF;
                }
                return i.a(iVar, str, mapE, iVar.h());
            }
            return k();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            if (Result.a(new Result.Failure(th)) != null) {
                return k();
            }
            p.e();
            return null;
        }
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.a c() {
        boolean z;
        List<ListingCardEntity> listG = j().g();
        boolean z2 = false;
        if (listG != null) {
            boolean z3 = false;
            z = false;
            for (ListingCardEntity listingCardEntity : listG) {
                if (listingCardEntity instanceof BottomBarEntity) {
                    BottomBarEntity bottomBarEntity = (BottomBarEntity) listingCardEntity;
                    String link = bottomBarEntity.getData().getCta().getLink();
                    if (link == null) {
                        link = "";
                    }
                    if (StringsKt.K(link, "instamart", false)) {
                        z3 = true;
                    } else {
                        String link2 = bottomBarEntity.getData().getCta().getLink();
                        if (StringsKt.K(link2 != null ? link2 : "", "go", false)) {
                            z = true;
                        }
                    }
                }
            }
            z2 = z3;
        } else {
            z = false;
        }
        return new in.swiggy.android.discovery.pageskeleton.datamanager.a(z2, z);
    }

    public final int d(BottomBarInfo bottomBarInfo) {
        ItemStyle itemStyle;
        ArrayList arrayListH = h();
        int size = arrayListH != null ? arrayListH.size() : 0;
        BottomBarItemsOrientation layoutOrientation = null;
        Dimension height = (bottomBarInfo == null || (itemStyle = bottomBarInfo.getItemStyle()) == null) ? null : itemStyle.getHeight();
        Context applicationContext = this.f41795l.getApplicationContext();
        applicationContext.getClass();
        int iD = in.swiggy.android.widget.list.expandable.cta.di.a.D(height, applicationContext);
        if (size == 2) {
            BottomBarItemsOrientation bottomBarItemsOrientation = BottomBarItemsOrientation.VERTICAL;
            List listG = j().g();
            if (listG != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (obj instanceof BottomBarEntity) {
                        arrayList.add(obj);
                    }
                }
                BottomBarEntity bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayList);
                if (bottomBarEntity != null) {
                    layoutOrientation = bottomBarEntity.getLayoutOrientation();
                }
            }
            if (layoutOrientation == null) {
                layoutOrientation = BottomBarItemsOrientation.VERTICAL;
            }
            if (bottomBarItemsOrientation != layoutOrientation) {
                return (int) (((double) iD) * 1.1d);
            }
        }
        return iD;
    }

    public final int e() {
        LabelFont selectedTextStyle;
        int iN;
        BottomBarEntity bottomBarEntity;
        ArrayList arrayListH = h();
        BottomBarInfo data = (arrayListH == null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(arrayListH)) == null) ? null : bottomBarEntity.getData();
        BottomBarItemsOrientation bottomBarItemsOrientationA = a();
        if (data == null || (selectedTextStyle = data.getSelectedTextStyle()) == null) {
            selectedTextStyle = LabelFont.V2Body3NeutralRegular;
        }
        TextStyleV2 textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(selectedTextStyle, null));
        Context applicationContext = this.f41795l.getApplicationContext();
        applicationContext.getClass();
        Resources resources = this.f41795l.getResources();
        resources.getClass();
        int iD = androidx.work.impl.utils.a.d(textStyleV2L0, applicationContext, resources);
        if (D()) {
            iN = 0;
        } else {
            BottomBarItemsOrientation bottomBarItemsOrientation = BottomBarItemsOrientation.VERTICAL;
            k kVar = this.f41796m;
            iN = bottomBarItemsOrientationA == bottomBarItemsOrientation ? kVar.n(g.dimen_26dp) : kVar.n(g.dimen_32dp);
        }
        if (b.f41784a[bottomBarItemsOrientationA.ordinal()] != 1) {
            return d(data) + iN;
        }
        Context applicationContext2 = this.f41795l.getApplicationContext();
        applicationContext2.getClass();
        if (!com.facebook.appevents.c.b || !com.facebook.appevents.c.f15950a || !com.facebook.appevents.c.E(applicationContext2)) {
            return d(data) + iD + iN;
        }
        int iD2 = d(data);
        Context applicationContext3 = this.f41795l.getApplicationContext();
        applicationContext3.getClass();
        boolean zE = com.facebook.appevents.c.E(applicationContext3);
        if (com.facebook.appevents.c.f15950a && zE) {
            iD2 /= 2;
        }
        return this.f41796m.n(g.dimen_10dp) + iD2 + iN;
    }

    public final String f(String str) {
        String str2;
        str.getClass();
        synchronized (this.r) {
            HashSet hashSetC0 = this.q;
            if (hashSetC0 == null) {
                Object objB = this.b.b(this.f41785a.getString("android_q_food_sla_time_enable", "{\"restaurantIds\": [],\n\"slaString\": \"\"}"), Map.class);
                objB.getClass();
                Map map = (Map) objB;
                Object obj = map.get("restaurantIds");
                obj.getClass();
                List listJ = u.j(obj);
                Object obj2 = map.get("slaString");
                obj2.getClass();
                this.p = (String) obj2;
                hashSetC0 = CollectionsKt.C0(listJ);
                this.q = hashSetC0;
            }
            str2 = hashSetC0.contains(str) ? this.p : null;
        }
        return str2;
    }

    public final String g() {
        Object next;
        BottomBarInfo data;
        CTA cta;
        String link;
        String strT;
        List<String> listPathSegments;
        List listG = j().g();
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (obj instanceof BottomBarEntity) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!com.facebook.appevents.cloudbridge.c.C(((BottomBarEntity) next).getData().getCta().getLink()));
        BottomBarEntity bottomBarEntity = (BottomBarEntity) next;
        if (bottomBarEntity == null || (data = bottomBarEntity.getData()) == null || (cta = data.getCta()) == null || (link = cta.getLink()) == null) {
            return null;
        }
        if (x.x(link, "swiggy://", false)) {
            strT = x.t(link, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(link, "toing://", false)) {
            strT = x.t(link, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(link, "instamart://", false) ? x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(link, "swiggy://", false) || x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(link, "instamart://", false) || x.x(link, "swiggydiners://", false) || x.x(link, "toing://", false)) {
            try {
                int length = link.length();
                int iQ = StringsKt.Q(link, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && link.charAt(iQ + 1) == '/' && link.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = link.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    link.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        if (httpUrlV != null) {
            return httpUrlV.queryParameter("pathways_enabled");
        }
        return null;
    }

    public final ArrayList h() {
        List listG = j().g();
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (obj instanceof BottomBarEntity) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public final String i() {
        BottomBarEntity bottomBarEntity;
        String link;
        CTA cta;
        Object next;
        BottomBarInfo data;
        ArrayList arrayListH = h();
        BottomBarInfo data2 = null;
        if (arrayListH != null) {
            Iterator it = arrayListH.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((BottomBarEntity) next).getData().getPreSelectedTab());
            BottomBarEntity bottomBarEntity2 = (BottomBarEntity) next;
            if (bottomBarEntity2 != null && (data = bottomBarEntity2.getData()) != null) {
                data2 = data;
            } else if (arrayListH != null && (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(0, arrayListH)) != null) {
                data2 = bottomBarEntity.getData();
            }
        } else if (arrayListH != null) {
            data2 = bottomBarEntity.getData();
        }
        if (data2 == null || (cta = data2.getCta()) == null || (link = cta.getLink()) == null) {
            link = "";
        }
        return ((in.swiggy.android.deeplinks.a) this.n).e(link);
    }

    public final i j() {
        this.v = false;
        synchronized (this.r) {
            i iVar = this.t;
            if (iVar != null) {
                this.F = false;
                return iVar;
            }
            this.F = true;
            d.f(this.f41793j, this.u, this.v);
            if (this.G == null) {
                this.G = b();
            }
            i iVar2 = this.G;
            iVar2.getClass();
            return iVar2;
        }
    }

    public final i k() {
        String string = this.f41785a.getString("default_page_skeleton_info", "{\n  \"statusMessage\": \"done successfully\",\n  \"version\": \"UX_VERSION_UX4\"\n}");
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.tejas.feature.discovery.pageskeleton.model.k kVar2 = (in.swiggy.android.tejas.feature.discovery.pageskeleton.model.k) this.b.a(string, in.swiggy.android.tejas.feature.discovery.pageskeleton.model.k.class);
            if (this.E) {
                this.E = false;
                in.swiggy.android.analytics.interfaces.a aVar = this.f41787d;
                String str = this.w;
                if (str == null) {
                    str = "-";
                }
                this.f41787d.a(aVar.f(9999, "ux4-home-page", "page-skeleton-wp-response", string, str));
            }
            kVar2.getClass();
            return in.swiggy.android.tejas.feature.discovery.pageskeleton.model.l.b(kVar2);
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            if (Result.a(new Result.Failure(th)) != null) {
                return new i(new ArrayList(), UxVersion.UX_VERSION_UX3, false, "", p0.c(), p0.c(), p0.c(), p0.c(), p0.c(), true);
            }
            p.e();
            return null;
        }
    }

    public final Pair l() {
        List<ListingCardEntity> listG = j().g();
        if (listG != null) {
            for (ListingCardEntity listingCardEntity : listG) {
                if (listingCardEntity instanceof SearchBarEntity) {
                    SearchBarEntity searchBarEntity = (SearchBarEntity) listingCardEntity;
                    SearchBarItem data = searchBarEntity.getData();
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = searchBarEntity.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = searchBarEntity.getWidgetId();
                    aVar.getClass();
                    return new Pair(data, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    public final BottomBarItemThemeConfig m() {
        BottomBarInfo data;
        BottomBarEntity bottomBarEntity;
        Object next;
        ArrayList arrayListH = h();
        if (arrayListH != null) {
            Iterator it = arrayListH.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((BottomBarEntity) next).getData().getPreSelectedTab());
            BottomBarEntity bottomBarEntity2 = (BottomBarEntity) next;
            if (bottomBarEntity2 == null || (data = bottomBarEntity2.getData()) == null) {
                if (arrayListH != null || (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(0, arrayListH)) == null) {
                    data = null;
                } else {
                    data = bottomBarEntity.getData();
                }
            }
        } else if (arrayListH != null) {
            data = null;
        } else {
            data = null;
        }
        BottomBarItemThemeConfig lightThemeConfigs = data != null ? data.getLightThemeConfigs() : null;
        if (lightThemeConfigs != null || data == null) {
            return lightThemeConfigs;
        }
        String selectedTextColor = data.getSelectedTextColor();
        String unSelectedTextColor = data.getUnSelectedTextColor();
        if (selectedTextColor == null || selectedTextColor.length() == 0 || unSelectedTextColor == null || unSelectedTextColor.length() == 0) {
            return null;
        }
        int i2 = 31;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        return new BottomBarItemThemeConfig(new BottomBarBackgroundDetails(str, str2, str3, str4, str5, i2, defaultConstructorMarker), new BottomBarBackgroundDetails(str, str2, str3, str4, str5, i2, defaultConstructorMarker), new StrokeDetails(0, 0, ""), new StrokeDetails(0, 0, ""), selectedTextColor, unSelectedTextColor, "", new IconOpacity(null, null, 3, null));
    }

    public final void n(i iVar) {
        List listG = iVar.g();
        in.swiggy.android.analytics.newrelic.b bVar = this.f41793j;
        if (listG == null || listG.isEmpty()) {
            bVar.getClass();
            HashMap map = new HashMap();
            map.put("error_type", "empty_skeleton_cards");
            bVar.a("app_launch_apis_call_event", map);
        }
        if (iVar.e().isEmpty()) {
            bVar.getClass();
            HashMap map2 = new HashMap();
            map2.put("error_type", "empty_im");
            bVar.a("app_launch_apis_call_event", map2);
        }
        if (iVar.b().isEmpty()) {
            bVar.getClass();
            HashMap map3 = new HashMap();
            map3.put("error_type", "empty_rn");
            bVar.a("app_launch_apis_call_event", map3);
        }
    }

    public final void o() {
        this.I.f(u());
        this.B.a(new in.swiggy.android.discovery.pageskeleton.datamanager.c(j()));
    }

    public final IMMigrationDataModel p() {
        IFeatureFlags iFeatureFlags = this.f41791h;
        if (!j.O(iFeatureFlags.getValue("im_native_migration"), j.O("true", false))) {
            return new IMMigrationDataModel(false, false, false, false, false, false);
        }
        try {
            String value = iFeatureFlags.getValue("android_im_native_migration_v2");
            if (value == null) {
                value = "{\"categoryListing\":true,\"campaignCollection\":true,\"mxn\":true,\"collection\":true,\"pdp\":true,\"recipe\":false}";
            }
            Object objA = this.b.a(value, IMMigrationDataModel.class);
            objA.getClass();
            return (IMMigrationDataModel) objA;
        } catch (Exception unused) {
            return new IMMigrationDataModel(false, false, false, false, false, false);
        }
    }

    public final boolean q() {
        boolean z;
        synchronized (this.s) {
            z = this.z;
        }
        return z;
    }

    public final boolean r() {
        return ((Boolean) j().c().getOrDefault(DineoutScenesXP.SCENES_REVAMP_ENABLED, Boolean.FALSE)).booleanValue();
    }

    public final boolean s(String str) {
        return ((Boolean) j().d().getOrDefault(str, Boolean.FALSE)).booleanValue();
    }

    public final boolean t() {
        return j.O(g(), false);
    }

    public final boolean u() {
        List listH = h();
        if (listH == null) {
            listH = EmptyList.f87280a;
        }
        BottomBarEntity bottomBarEntity = (BottomBarEntity) CollectionsKt.firstOrNull(listH);
        if (bottomBarEntity != null) {
            return bottomBarEntity.getBottomBarVariant() == BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR || bottomBarEntity.getBottomBarVariant() == BottomBarVariant.BOTTOM_BAR_VARIANT_TOP_NAVIGATION_BAR_V2;
        }
        return false;
    }

    public final boolean v() {
        String value = this.f41791h.getValue("native_instamart_categories_page_enabled");
        if (value == null) {
            value = "true";
        }
        return j.O(value, false);
    }

    public final boolean w() {
        return A() || y() || v() || B() || C() || x() || z();
    }

    public final boolean x() {
        String value = this.f41791h.getValue("native_instamart_handpicked_page_enabled");
        if (value == null) {
            value = "true";
        }
        return j.O(value, false);
    }

    public final boolean y() {
        String value = this.f41791h.getValue("native_instamart_home_page_enabled");
        return j.O(value != null ? value : "native_instamart_home_page_enabled", false);
    }

    public final boolean z() {
        return p().getCollection() || p().getCategoryListing() || p().getCampaignCollection() || p().getMxn() || p().getPdp();
    }
}
