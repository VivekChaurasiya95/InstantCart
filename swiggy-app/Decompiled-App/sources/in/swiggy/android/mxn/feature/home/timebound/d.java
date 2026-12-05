package in.swiggy.android.mxn.feature.home.timebound;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e;
import in.swiggy.android.mndutils.interfaces.p;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59068m;
    public final in.swiggy.android.commons.utils.contextservice.c n;
    public final String o;
    public final p p;
    public final Map q;
    public final float r;
    public final float s;
    public final in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b t;
    public final String u;
    public final String v;
    public final String w;
    public final HashMap x;
    public final Lazy y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c cVar, String str, in.swiggy.android.commons.utils.contextservice.c cVar2, String str2, p pVar, Map map) {
        super(aVar, "impression-DMWS-store-offer", "-", str, "-", "-", "-", 0);
        aVar.getClass();
        str.getClass();
        cVar2.getClass();
        str2.getClass();
        pVar.getClass();
        this.f59066k = aVar;
        this.f59067l = i2;
        this.f59068m = i3;
        this.n = cVar2;
        this.o = str2;
        this.p = pVar;
        this.q = map;
        float f2 = i2;
        this.r = 0.075f * f2;
        this.s = f2 * 0.15f;
        in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b bVarA = cVar.a();
        this.t = bVarA;
        this.u = bVarA.d();
        String widgetId = cVar.getWidgetId();
        this.v = bVarA.b();
        String strC = bVarA.c();
        Locale locale = Locale.ROOT;
        this.w = o6.q(locale, strC, locale);
        this.x = p0.e(new Pair("widgetId", widgetId));
        this.y = LazyKt.lazy(new e(10, cVar, this));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return 0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f59066k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return null;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
    }
}
