package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import defpackage.w;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends o implements r, in.swiggy.android.listingkit.interfaces.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExploreEntity f68724a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f68726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f68727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f68728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f68729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f68730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map f68733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f68734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f68735m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public boolean w;

    public h(ExploreEntity exploreEntity, in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar, int i2, boolean z, Map map, String str, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, j jVar, i iVar, k kVar, Function0 function0, HashMap map2) {
        Dimension height;
        Dimension width;
        str.getClass();
        aVar.getClass();
        b2Var.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        function0.getClass();
        this.f68724a = exploreEntity;
        this.b = map;
        this.f68725c = aVar;
        this.f68726d = b2Var;
        this.f68727e = function0;
        this.f68728f = map2;
        String strK = w.k("explore_full_menu_", bVar.getCollectionId());
        String text = exploreEntity.getText();
        String str2 = (String) CollectionsKt.firstOrNull(exploreEntity.getImageIds());
        this.f68729g = kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.e(strK, text, str2 == null ? "" : str2, this.f68730h, this.f68731i, this.f68732j)));
        this.f68730h = new in.swiggy.android.dls.imageloading.a(j.b(jVar, false, Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_86dp)), true, false, 497), i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2));
        FavouriteItemStyle favouriteItemStyle = bVar.getFavouriteItemStyle();
        this.f68731i = (favouriteItemStyle == null || (width = favouriteItemStyle.getWidth()) == null) ? new e2(94.0f) : in.swiggy.android.orderdetails.utils.b.n0(width);
        FavouriteItemStyle favouriteItemStyle2 = bVar.getFavouriteItemStyle();
        this.f68732j = (favouriteItemStyle2 == null || (height = favouriteItemStyle2.getHeight()) == null) ? new e2(174.0f) : in.swiggy.android.orderdetails.utils.b.n0(height);
        this.f68734l = str;
        this.f68735m = i2;
        String strM = w.m(bVar.getCollectionId(), "~", bVar.getTheme());
        this.n = z ? "impression-stacked-widgets-item-see-all" : "impression-favorite-restaurant-item-see-all";
        this.o = strM;
        this.p = "see-all";
        this.q = z ? "click-stacked-widgets-item-see-all" : "click-favorite-restaurant-item-see-all";
        this.r = strM;
        this.s = "see-all";
        this.t = "see-all";
        this.u = bVar.getCollectionId();
        this.v = "collection";
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.w;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.n;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.v;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f68729g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.d) {
            Map map = this.f68733k;
            if (map != null) {
                Z0(map);
            }
            CTA cta = this.f68724a.getCta();
            CTA cta2 = null;
            if (cta == null) {
                cta = null;
            }
            if (cta != null) {
                String link = cta.getLink();
                if (link != null && !StringsKt.T(link)) {
                    cta2 = cta;
                }
                if (cta2 != null) {
                    this.f68726d.f69854a.a(new h1(cta2.getType(), cta2.getLink(), null, (ArrayList) this.f68727e.invoke(), this.f68728f, null, null, null, 224));
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f68735m);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f68734l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.w = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f68725c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        Map map = this.b;
        this.f68733k = map;
        m(map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.s;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.u;
    }
}
