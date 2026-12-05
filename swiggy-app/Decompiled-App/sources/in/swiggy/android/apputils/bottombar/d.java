package in.swiggy.android.apputils.bottombar;

import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.feature.fingerprint.e;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f30292a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f30293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f30294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f30295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f30297g;

    public d(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, a aVar5, in.swiggy.android.commons.utils.a aVar6) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        this.f30292a = aVar;
        this.b = aVar2;
        this.f30293c = aVar3;
        this.f30294d = aVar4;
        this.f30295e = aVar5;
        this.f30296f = aVar6;
        this.f30297g = LazyKt.lazy(new l(this, 16));
    }

    public final BottomBarInfo a() {
        Object next;
        Iterator it = b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((BottomBarInfo) next).getPreSelectedTab()) {
                return (BottomBarInfo) next;
            }
        }
        next = null;
        return (BottomBarInfo) next;
    }

    public final List b() {
        ArrayList arrayList;
        List listG = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) ((b) this.f30295e).f30291a.get())).j().g();
        if (listG != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof BottomBarEntity) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((BottomBarEntity) it.next()).getData());
            }
            arrayList = new ArrayList(arrayList3);
        } else {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty()) {
            CTA cta = new CTA("swiggy://restaurantList", "Food", "DEEPLINK", null, null, null, null, null, null, null, null, null, 4088, null);
            CreativeType creativeType = CreativeType.IMAGE;
            LottieRepeatMode lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
            arrayList.add(0, new BottomBarInfo(BottomBarType.TYPE_EXPANDABLE_HORIZONTAL, "Food", "", "", "", "", "", cta, null, "", null, null, null, false, false, creativeType, "", "", new LottieStyle(0, lottieRepeatMode), new LottieStyle(0, lottieRepeatMode), null, null, null, null, null, null, null, null, null, null, null, null, null, null, -807400448, 3, null));
        }
        int size = arrayList.size();
        Lazy lazy = this.f30297g;
        if (size <= ((Number) lazy.getF87262a()).intValue()) {
            return arrayList;
        }
        in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) this.b.get();
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String link = ((BottomBarInfo) it2.next()).getCta().getLink();
            if (link == null) {
                link = "";
            }
            arrayList4.add(link);
        }
        bVar.a("bottom_bar_tab_count_exceeded", p0.i(new Pair("tabs", CollectionsKt.E0(arrayList4)), new Pair("tabs_size", Integer.valueOf(arrayList.size()))));
        return arrayList.subList(0, ((Number) lazy.getF87262a()).intValue());
    }

    public final String c() {
        Object next;
        String link;
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) this.f30296f).a())) {
            return "swiggy://stores/instamart";
        }
        Iterator it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            link = ((BottomBarInfo) next).getCta().getLink();
            if (link == null) {
                link = "";
            }
        } while (!StringsKt.K(link, "swiggy://home", false));
        BottomBarInfo bottomBarInfo = (BottomBarInfo) next;
        if (bottomBarInfo == null) {
            return "swiggy://restaurantList";
        }
        String link2 = bottomBarInfo.getCta().getLink();
        return link2 == null ? "" : link2;
    }

    public final String d() {
        CTA cta;
        String link;
        BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.firstOrNull(b());
        return (bottomBarInfo == null || (cta = bottomBarInfo.getCta()) == null || (link = cta.getLink()) == null) ? "swiggy://restaurantList" : link;
    }

    public final boolean e() {
        List listB = b();
        if (!(listB instanceof Collection) || !listB.isEmpty()) {
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                String link = ((BottomBarInfo) it.next()).getCta().getLink();
                if (link == null) {
                    link = "";
                }
                if (StringsKt.K(link, "swiggy://home", false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002b A[RETURN] */
    public final boolean f() {
        for (Object obj : b()) {
            if (e.W(((BottomBarInfo) obj).getCta().getLink())) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0036 A[RETURN] */
    public final boolean g() {
        for (Object obj : b()) {
            c cVar = (c) this.f30293c.get();
            String link = ((BottomBarInfo) obj).getCta().getLink();
            cVar.getClass();
            if (c.b(link)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }
}
