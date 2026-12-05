package in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose;

import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o implements r, in.swiggy.android.listingkit.interfaces.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.fliptext.a f78966a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f78969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f78970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f78971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f78972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f78973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f78974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f78975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78977m;
    public final String n;
    public final String o;
    public final Integer p;
    public final String q;
    public boolean r;
    public final String s;
    public final String t;
    public final String u;

    public b(in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar4, String str2, int i2, int i3, Map map) {
        aVar.getClass();
        b2Var.getClass();
        str.getClass();
        aVar4.getClass();
        str2.getClass();
        map.getClass();
        this.f78966a = aVar;
        this.b = b2Var;
        this.f78967c = aVar4;
        this.f78968d = str2;
        this.f78969e = i2;
        this.f78970f = i3;
        this.f78971g = map;
        String strE = aVar.a().e();
        strE = strE == null ? "" : strE;
        RemoteLottieItem remoteLottieItemG = aVar.a().g();
        String lottieUrl = remoteLottieItemG != null ? remoteLottieItemG.getLottieUrl() : null;
        String strF = aVar.a().f();
        RemoteLottieItem remoteLottieItemD = aVar.a().d();
        String lottieUrl2 = remoteLottieItemD != null ? remoteLottieItemD.getLottieUrl() : null;
        String strC = aVar.a().c();
        String strA = aVar.a().a();
        String strI = aVar.a().i();
        String strJ = aVar.a().j();
        Label.Alignment alignmentH = aVar.a().h();
        this.f78972h = i.d(i.a(new c(strE, lottieUrl, strF, lottieUrl2, strC, strA, strI, strJ, Intrinsics.e(alignmentH == null ? Label.Alignment.ALIGNMENT_CENTER.INSTANCE : alignmentH, Label.Alignment.ALIGNMENT_LEFT.INSTANCE) ? DynamicFlipTextAlignment.LEFT : DynamicFlipTextAlignment.CENTER, aVar2, aVar3)));
        this.f78973i = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 24));
        this.f78974j = str;
        this.f78975k = "click-image-card-item";
        this.f78976l = aVar.a().e();
        String strI2 = aVar.a().i();
        this.f78977m = strI2 == null ? "" : strI2;
        this.n = "";
        this.o = "";
        this.p = Integer.valueOf(i2);
        this.q = "collection";
        this.s = "impression-image-card";
        this.t = aVar.a().e();
        String strI3 = aVar.a().i();
        this.u = strI3 != null ? strI3 : "";
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.u;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.n;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.f78975k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.f78976l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.s;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f78972h;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        if ((bVar instanceof a ? (a) bVar : null) == null) {
            return;
        }
        Z0((Map) this.f78973i.getF87262a());
        in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar = this.f78966a;
        CTA ctaB = aVar.a().b();
        if (ctaB != null) {
            String type = ctaB.getType();
            CTA ctaB2 = aVar.a().b();
            String link = ctaB2 != null ? ctaB2.getLink() : null;
            if (link == null) {
                link = "";
            }
            if (StringsKt.K(link, "SWIGGY_ONE", false)) {
                link = com.airbnb.lottie.compose.a.n(link.concat(StringsKt.K(link, "?", false) ? "&" : "?"), "source_widget_type=", this.f78968d, "&source_banner_id=", aVar.a().e());
            }
            this.b.f69854a.a(new h1(type, link, null, null, null, null, null, null, 248));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f78969e);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f78974j;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.r = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f78967c;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        m((Map) this.f78973i.getF87262a());
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.f78977m;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.o;
    }
}
