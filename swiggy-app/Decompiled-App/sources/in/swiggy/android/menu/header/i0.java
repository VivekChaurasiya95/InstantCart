package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55887a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f55888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f55889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f55890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f55891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f55892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f55893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f55894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f55895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f55896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f55897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f55898m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;

    public /* synthetic */ i0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, int i2) {
        this.f55887a = i2;
        this.b = eVar;
        this.f55888c = eVar2;
        this.f55889d = eVar3;
        this.f55890e = eVar4;
        this.f55891f = eVar5;
        this.f55892g = eVar6;
        this.f55893h = eVar7;
        this.f55894i = eVar8;
        this.f55895j = eVar9;
        this.f55896k = eVar10;
        this.f55897l = eVar11;
        this.f55898m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.u = eVar20;
        this.v = eVar21;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f55887a;
        dagger.internal.e eVar = this.v;
        dagger.internal.e eVar2 = this.u;
        dagger.internal.e eVar3 = this.t;
        dagger.internal.e eVar4 = this.s;
        dagger.internal.e eVar5 = this.r;
        dagger.internal.e eVar6 = this.q;
        dagger.internal.e eVar7 = this.p;
        dagger.internal.e eVar8 = this.o;
        dagger.internal.e eVar9 = this.n;
        dagger.internal.e eVar10 = this.f55898m;
        dagger.internal.e eVar11 = this.f55897l;
        dagger.internal.e eVar12 = this.f55896k;
        dagger.internal.e eVar13 = this.f55895j;
        dagger.internal.e eVar14 = this.f55894i;
        dagger.internal.e eVar15 = this.f55893h;
        dagger.internal.e eVar16 = this.f55892g;
        dagger.internal.e eVar17 = this.f55891f;
        dagger.internal.e eVar18 = this.f55890e;
        dagger.internal.e eVar19 = this.f55889d;
        dagger.internal.e eVar20 = this.f55888c;
        dagger.internal.e eVar21 = this.b;
        switch (i2) {
            case 0:
                h0 h0Var = (h0) obj;
                h0Var.n = (in.swiggy.android.mvvm.services.k) eVar21.get();
                h0Var.o = (in.swiggy.android.analytics.interfaces.a) eVar20.get();
                h0Var.p = (in.swiggy.android.repositories.interfaces.b) eVar19.get();
                h0Var.q = (SharedPreferences) eVar18.get();
                h0Var.r = (in.swiggy.android.repositories.saveablecontexts.d) eVar17.get();
                h0Var.t = (h1) eVar16.get();
                h0Var.u = (in.swiggy.android.repositories.interfaces.a) eVar15.get();
                h0Var.v = (in.swiggy.android.commons.utils.contextservice.c) eVar14.get();
                h0Var.w = (dagger.b) eVar13.get();
                h0Var.x = (in.swiggy.android.widget.restaurant.commons.services.i) eVar12.get();
                h0Var.y = (dagger.b) eVar11.get();
                h0Var.z = (dagger.b) eVar10.get();
                h0Var.A = (in.swiggy.android.menu.impl.a) eVar9.get();
                h0Var.B = (in.swiggy.android.apputils.configurablerating.b) eVar8.get();
                h0Var.C = (IMroCartService) eVar7.get();
                h0Var.D = (IFeatureFlags) eVar6.get();
                h0Var.F = (in.swiggy.android.cappingsdk.b) eVar5.get();
                h0Var.G = dagger.internal.b.a(eVar4);
                h0Var.H = dagger.internal.b.a(eVar3);
                h0Var.s = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                h0Var.E = (in.swiggy.android.menucommons.intefaces.a) eVar.get();
                break;
            case 1:
                in.swiggy.android.mxn.feature.stackedwidget.n nVar = (in.swiggy.android.mxn.feature.stackedwidget.n) obj;
                nVar.t = (dagger.b) eVar21.get();
                nVar.u = (dagger.b) eVar20.get();
                nVar.v = (in.swiggy.android.mndutils.h) eVar19.get();
                nVar.w = dagger.internal.b.a(eVar18);
                nVar.x = (IFeatureFlags) eVar17.get();
                nVar.y = (in.swiggy.android.mxn_common.helpers.d) eVar16.get();
                nVar.z = (in.swiggy.android.commonsui.utils.dls.i) eVar15.get();
                nVar.A = (in.swiggy.android.commonsui.utils.dls.j) eVar14.get();
                nVar.B = (in.swiggy.android.commons.utils.a) eVar13.get();
                nVar.C = dagger.internal.b.a(eVar12);
                nVar.D = (in.swiggy.android.differentialapps.b) eVar11.get();
                nVar.E = (in.swiggy.android.viewmodelfactoryutils.b) eVar10.get();
                nVar.F = (in.swiggy.android.listingkit.utils.f) eVar7.get();
                nVar.G = dagger.internal.b.a(eVar6);
                nVar.H = dagger.internal.b.a(eVar5);
                nVar.L = (in.swiggy.android.mxn.grid.nativemxn.j) eVar4.get();
                nVar.I = (in.swiggy.android.listingkit.handlers.c) eVar3.get();
                nVar.J = (in.swiggy.android.commonsui.lifecycle.a) eVar2.get();
                nVar.K = ((Boolean) eVar.get()).booleanValue();
                break;
            case 2:
                in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) obj;
                iVar.f69315m = (in.swiggy.android.dynamicwidget.common.theme.d) eVar21.get();
                iVar.n = (in.swiggy.android.analytics.interfaces.a) eVar20.get();
                iVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar19.get();
                iVar.p = dagger.internal.b.a(eVar17);
                iVar.q = (in.swiggy.android.listingkit.interfaces.k) eVar16.get();
                iVar.r = (in.swiggy.android.mxn.grid.nativemxn.j) eVar15.get();
                iVar.s = (dagger.b) eVar14.get();
                iVar.t = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) eVar13.get();
                iVar.u = (in.swiggy.android.widget.clustercard.itemwidget.factory.b) eVar12.get();
                iVar.v = (Set) eVar11.get();
                iVar.w = dagger.internal.b.a(eVar10);
                iVar.x = (SharedPreferences) eVar9.get();
                iVar.A = dagger.internal.b.a(eVar8);
                iVar.B = dagger.internal.b.a(eVar7);
                iVar.C = dagger.internal.b.a(eVar6);
                iVar.D = (in.swiggy.android.widget.clustercard.kit.b) eVar5.get();
                iVar.E = (in.swiggy.android.instamart.alerts.b) eVar4.get();
                iVar.F = (in.swiggy.android.listingkit.utils.k) eVar3.get();
                iVar.G = (in.swiggy.android.listingkit.utils.f) eVar2.get();
                iVar.H = (IFeatureFlags) eVar.get();
                break;
            default:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.l lVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.l) obj;
                lVar.f78666l = (in.swiggy.android.commonsui.utils.dls.j) eVar21.get();
                lVar.f78667m = (in.swiggy.android.commonsui.utils.dls.i) eVar20.get();
                lVar.n = dagger.internal.b.a(eVar19);
                lVar.o = (SharedPreferences) eVar18.get();
                lVar.p = dagger.internal.b.a(eVar17);
                lVar.q = dagger.internal.b.a(eVar16);
                lVar.r = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) eVar15.get();
                lVar.s = dagger.internal.b.a(eVar14);
                lVar.t = dagger.internal.b.a(eVar13);
                lVar.u = (in.swiggy.android.instamart.repository.g) eVar12.get();
                lVar.v = (in.swiggy.android.analytics.newrelic.b) eVar11.get();
                lVar.w = dagger.internal.b.a(eVar10);
                lVar.x = (dagger.b) eVar9.get();
                lVar.y = (dagger.b) eVar8.get();
                lVar.z = (dagger.b) eVar7.get();
                lVar.A = (dagger.b) eVar6.get();
                lVar.B = dagger.internal.b.a(eVar5);
                lVar.D = (in.swiggy.android.widget.stackedDiscovery.utils.c) eVar4.get();
                lVar.Z1 = (IFeatureFlags) eVar3.get();
                lVar.C = (in.swiggy.android.listingkit.handlers.c) eVar2.get();
                lVar.E = (in.swiggy.android.commonsui.lifecycle.a) eVar.get();
                break;
        }
    }
}
