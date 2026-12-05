package in.swiggy.android.mxn.feature.home.swiggyonenba;

import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c f59032a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.c f59033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f59039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f59040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f59041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public w f59042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f59043m;
    public in.swiggy.android.cappingsdk.b n;
    public in.swiggy.android.analytics.newrelic.b o;
    public dagger.b p;
    public final ArrayList q;
    public final in.swiggy.swiggy.mxn_kit.common.d r;

    public f(in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c cVar, GridLayout gridLayout, in.swiggy.android.mxn.grid.basevm.c cVar2, String str, String str2, in.swiggy.android.mvvm.e eVar, String str3) {
        gridLayout.getClass();
        str.getClass();
        str2.getClass();
        eVar.getClass();
        this.f59032a = cVar;
        this.b = gridLayout;
        this.f59033c = cVar2;
        this.f59034d = str;
        this.f59035e = str2;
        this.f59036f = eVar;
        this.f59037g = str3;
        this.q = new ArrayList();
        this.r = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, cVar.getItemStyle().getWidth(), cVar.getItemStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
    }

    public final void a() {
        in.swiggy.android.mvvm.e eVar = this.f59036f;
        in.swiggy.swiggy.mxn_kit.common.d dVar = this.r;
        eVar.g(dVar);
        int i2 = 0;
        for (Object obj : this.f59032a.getInfo()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.a) obj;
            int iE = dVar.e();
            dVar.d();
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f59038h;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            k kVar = this.f59039i;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f59041k;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f59040j;
            if (dVar2 == null) {
                Intrinsics.l("fontService");
                throw null;
            }
            w wVar = this.f59042l;
            if (wVar == null) {
                Intrinsics.l("lowEndDeviceLottieFallbackUtils");
                throw null;
            }
            p pVar = this.f59043m;
            if (pVar == null) {
                Intrinsics.l("lottieThumbnailUtils");
                throw null;
            }
            in.swiggy.android.cappingsdk.b bVar = this.n;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            in.swiggy.android.analytics.newrelic.b bVar2 = this.o;
            if (bVar2 == null) {
                Intrinsics.l("newrelic");
                throw null;
            }
            d dVar3 = new d(aVar, iE, this.f59033c, this.f59034d, i2, this.f59035e, aVar2, kVar, cVar, dVar2, this.f59037g, bVar, wVar, pVar, bVar2);
            dagger.b bVar3 = this.p;
            if (bVar3 == null) {
                Intrinsics.l("swiggyOneNBAItemViewModelMemberInjector");
                throw null;
            }
            bVar3.injectMembers(dVar3);
            dVar3.init();
            this.q.add(dVar3);
            i2 = i3;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.r.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.r.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.b.getRows() * this.r.d();
    }
}
