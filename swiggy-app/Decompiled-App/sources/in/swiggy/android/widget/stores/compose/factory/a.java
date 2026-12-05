package in.swiggy.android.widget.stores.compose.factory;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.listingkit.interfaces.c;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.grid.model.stores.e;
import in.swiggy.android.tejas.feature.home.grid.model.stores.f;
import in.swiggy.android.tejas.feature.home.grid.model.stores.g;
import in.swiggy.android.tejas.feature.home.grid.model.stores.h;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.stores.compose.kit.StoreOfferIcon;
import in.swiggy.android.widget.stores.compose.kit.d;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o implements c, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f78732a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f78735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f78736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f78737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f78740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f78741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f78743m;
    public final String n;
    public boolean o;
    public final String p;
    public final String q;
    public final String r;

    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:87:0x017a  */
    public a(h hVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar3, String str, int i2, String str2, String str3) {
        String str4;
        String strConcat;
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB;
        String strB;
        in.swiggy.android.tejas.feature.home.grid.model.stores.a aVar4;
        List listA;
        AnalyticsData analyticsData;
        Map<String, String> mapC;
        Map<String, String> extraData;
        f fVarA;
        f fVarA2;
        b2Var.getClass();
        aVar3.getClass();
        str.getClass();
        str2.getClass();
        this.f78732a = hVar;
        this.b = b2Var;
        this.f78733c = aVar3;
        this.f78734d = str;
        this.f78735e = i2;
        g gVarA = hVar.a();
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB2 = gVarA.b();
        List listA2 = bVarB2 != null ? bVarB2.a() : null;
        listA2 = listA2 == null ? EmptyList.f87280a : listA2;
        in.swiggy.android.tejas.feature.home.grid.model.stores.a aVar5 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) CollectionsKt.firstOrNull(listA2);
        StoreOfferIcon storeOfferIcon = x.q(aVar5 != null ? aVar5.a() : null, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG, true) ? StoreOfferIcon.Freebie : StoreOfferIcon.Offer;
        String str5 = gVarA.c() + "-" + str2 + "-" + Integer.valueOf(i2);
        String strD = gVarA.d();
        String strF = gVarA.f();
        String strA = gVarA.a();
        String strE = gVarA.e();
        e eVarG = gVarA.g();
        String strB2 = (eVarG == null || (fVarA2 = eVarG.a()) == null) ? null : fVarA2.b();
        strB2 = strB2 == null ? "" : strB2;
        e eVarG2 = gVarA.g();
        String strA2 = (eVarG2 == null || (fVarA = eVarG2.a()) == null) ? null : fVarA.a();
        strA2 = strA2 == null ? "" : strA2;
        if (!StringsKt.T(strB2) && !StringsKt.T(strA2)) {
            strConcat = w.m(strA2, "  •  ", strB2);
        } else {
            if (!StringsKt.T(strB2) || StringsKt.T(strA2)) {
                if (StringsKt.T(strB2)) {
                    str4 = "";
                } else {
                    strConcat = strB2.concat("  •  --");
                }
                bVarB = gVarA.b();
                if (bVarB != null) {
                    strB = bVarB.b();
                } else {
                    strB = null;
                }
                String strK = x0.k(strB != null ? strB : "");
                aVar4 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) CollectionsKt.firstOrNull(listA2);
                if (aVar4 != null || (strB = aVar4.b()) == null) {
                    listA = null;
                } else {
                    String strB3 = StringsKt.T(strB3) ? null : strB3;
                    if (strB3 != null) {
                        ListBuilder listBuilderB = z.b();
                        listBuilderB.add(new in.swiggy.android.widget.stores.compose.kit.a(strB3, storeOfferIcon));
                        in.swiggy.android.tejas.feature.home.grid.model.stores.a aVar6 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) CollectionsKt.W(1, listA2);
                        if (aVar6 != null && (strB = aVar6.b()) != null) {
                            String strB4 = StringsKt.T(strB4) ? null : strB4;
                            if (strB4 != null) {
                                listBuilderB.add(new in.swiggy.android.widget.stores.compose.kit.a(strB4, storeOfferIcon));
                            }
                        }
                        listA = z.a(listBuilderB);
                    } else {
                        listA = null;
                    }
                }
                this.f78736f = i.d(i.a(new d(str5, strD, strF, strA, strE, str4, strK, listA == null ? EmptyList.f87280a : listA, aVar, aVar2)));
                analyticsData = hVar.getAnalyticsData();
                if (analyticsData != null || (extraData = analyticsData.getExtraData()) == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, str2);
                } else {
                    mapC = extraData.isEmpty() ? null : extraData;
                    if (mapC == null) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, str2);
                    }
                }
                this.f78737g = mapC;
                this.f78738h = "click-image-card-item";
                this.f78739i = hVar.a().c();
                this.f78740j = str2;
                this.f78741k = "image_card";
                this.f78742l = hVar.a().c();
                this.f78743m = i2;
                this.n = "collection";
                this.p = "impression-image-card-item";
                this.q = hVar.a().c();
                this.r = str2;
            }
            strConcat = "--  •  ".concat(strA2);
        }
        str4 = strConcat;
        bVarB = gVarA.b();
        if (bVarB != null) {
            strB = bVarB.b();
        } else {
            strB = null;
        }
        String strK2 = x0.k(strB != null ? strB : "");
        aVar4 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) CollectionsKt.firstOrNull(listA2);
        if (aVar4 != null) {
            listA = null;
        } else {
            listA = null;
        }
        this.f78736f = i.d(i.a(new d(str5, strD, strF, strA, strE, str4, strK2, listA == null ? EmptyList.f87280a : listA, aVar, aVar2)));
        analyticsData = hVar.getAnalyticsData();
        if (analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, str2);
        } else {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str3, str2);
        }
        this.f78737g = mapC;
        this.f78738h = "click-image-card-item";
        this.f78739i = hVar.a().c();
        this.f78740j = str2;
        this.f78741k = "image_card";
        this.f78742l = hVar.a().c();
        this.f78743m = i2;
        this.n = "collection";
        this.p = "impression-image-card-item";
        this.q = hVar.a().c();
        this.r = str2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.f78741k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.f78738h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.f78739i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.n;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.f78743m);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78736f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String type;
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.widget.stores.compose.kit.b) {
            Z0(this.f78737g);
            CTA cta = this.f78732a.getCta();
            if (cta == null || (type = cta.getType()) == null) {
                return;
            }
            this.b.f69854a.a(new h1(type, cta.getLink(), null, null, null, null, null, null, 248));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer getPosition() {
        return Integer.valueOf(this.f78735e);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String j() {
        return this.f78734d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.o = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f78733c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        m(this.f78737g);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.f78740j;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.f78742l;
    }
}
