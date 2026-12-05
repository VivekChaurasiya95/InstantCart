package in.swiggy.android.dish.crosssell;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menu.header.t;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43366a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f43376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f43377m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;

    public /* synthetic */ e(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, int i2) {
        this.f43366a = i2;
        this.b = eVar;
        this.f43367c = eVar2;
        this.f43368d = eVar3;
        this.f43369e = eVar4;
        this.f43370f = eVar5;
        this.f43371g = eVar6;
        this.f43372h = eVar7;
        this.f43373i = eVar8;
        this.f43374j = eVar9;
        this.f43375k = eVar10;
        this.f43376l = eVar11;
        this.f43377m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43366a;
        dagger.internal.e eVar = this.s;
        dagger.internal.e eVar2 = this.r;
        dagger.internal.e eVar3 = this.q;
        dagger.internal.e eVar4 = this.p;
        dagger.internal.e eVar5 = this.o;
        dagger.internal.e eVar6 = this.n;
        dagger.internal.e eVar7 = this.f43377m;
        dagger.internal.e eVar8 = this.f43376l;
        dagger.internal.e eVar9 = this.f43375k;
        dagger.internal.e eVar10 = this.f43374j;
        dagger.internal.e eVar11 = this.f43373i;
        dagger.internal.e eVar12 = this.f43372h;
        dagger.internal.e eVar13 = this.f43371g;
        dagger.internal.e eVar14 = this.f43370f;
        dagger.internal.e eVar15 = this.f43369e;
        dagger.internal.e eVar16 = this.f43368d;
        dagger.internal.e eVar17 = this.f43367c;
        dagger.internal.e eVar18 = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dVar.v = (in.swiggy.android.commons.utils.contextservice.c) eVar18.get();
                dVar.w = (in.swiggy.android.analytics.interfaces.a) eVar17.get();
                dVar.x = (dagger.b) eVar16.get();
                dVar.y = (in.swiggy.android.cartkit.interfaces.a) eVar15.get();
                dVar.z = (k) eVar14.get();
                dVar.B = (in.swiggy.android.mvvm.services.k) eVar13.get();
                dVar.C = (ICartServiceProvider) eVar12.get();
                dVar.E = (in.swiggy.android.repositories.interfaces.b) eVar11.get();
                dVar.F = (SharedPreferences) eVar10.get();
                dVar.G = dagger.internal.b.a(eVar9);
                dVar.H = (f) eVar8.get();
                dVar.I = (in.swiggy.android.mvvm.services.k) eVar7.get();
                dVar.J = dagger.internal.b.a(eVar6);
                dVar.K = dagger.internal.b.a(eVar5);
                dVar.L = dagger.internal.b.a(eVar4);
                dVar.M = dagger.internal.b.a(eVar3);
                dVar.u = (in.swiggy.android.listingkit.handlers.a) eVar2.get();
                dVar.A = (in.swiggy.android.dishkit.interfaces.a) eVar.get();
                break;
            case 1:
                in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) obj;
                fVar.b = (dagger.b) eVar18.get();
                fVar.f50293c = (dagger.b) eVar17.get();
                fVar.f50294d = (dagger.b) eVar16.get();
                fVar.f50295e = (dagger.b) eVar15.get();
                fVar.f50296f = (dagger.b) eVar14.get();
                fVar.f50297g = (dagger.b) eVar13.get();
                fVar.f50298h = (dagger.b) eVar12.get();
                fVar.f50299i = (dagger.b) eVar11.get();
                fVar.f50300j = (in.swiggy.android.mvvm.services.k) eVar10.get();
                fVar.f50301k = (SharedPreferences) eVar9.get();
                fVar.f50302l = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                fVar.f50303m = (j) eVar7.get();
                fVar.n = (i) eVar6.get();
                fVar.p = (in.swiggy.android.smart_filters.f) eVar5.get();
                fVar.s = (c0) eVar4.get();
                fVar.c1 = (IFeatureFlags) eVar3.get();
                fVar.D1((in.swiggy.android.listingkit.handlers.c) eVar2.get());
                fVar.d2 = (in.swiggy.android.facets.a) eVar.get();
                break;
            case 2:
                in.swiggy.android.feature.search.instamart.b bVar = (in.swiggy.android.feature.search.instamart.b) obj;
                bVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar18.get();
                bVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar16.get();
                bVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar14.get();
                bVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar13.get();
                bVar.f30503k = (SharedPreferences) eVar12.get();
                bVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar11.get();
                bVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar10.get();
                bVar.n = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                bVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                bVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                bVar.q = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                bVar.r = (in.swiggy.android.analytics.impl.a) eVar5.get();
                bVar.s = (in.swiggy.android.analytics.newrelic.b) eVar4.get();
                bVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                bVar.A = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                k kVar = (k) eVar.get();
                kVar.getClass();
                bVar.z = kVar;
                break;
            case 3:
                in.swiggy.android.feature.search.srp.improductdescription.c cVar = (in.swiggy.android.feature.search.srp.improductdescription.c) obj;
                cVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar18.get();
                cVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar16.get();
                cVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar14.get();
                cVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar13.get();
                cVar.f30503k = (SharedPreferences) eVar12.get();
                cVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar11.get();
                cVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar10.get();
                cVar.n = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                cVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                cVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                cVar.q = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                cVar.r = (in.swiggy.android.analytics.impl.a) eVar5.get();
                cVar.s = (in.swiggy.android.analytics.newrelic.b) eVar4.get();
                cVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                cVar.w = (j) eVar2.get();
                cVar.x = (i) eVar.get();
                break;
            case 4:
                t tVar = (t) obj;
                tVar.U1 = (in.swiggy.android.mvvm.services.k) eVar18.get();
                tVar.V1 = (IMroCartService) eVar17.get();
                tVar.W1 = (ICartOperationsService) eVar16.get();
                tVar.Y1 = (in.swiggy.android.repositories.interfaces.b) eVar15.get();
                tVar.Z1 = (in.swiggy.android.analytics.interfaces.a) eVar14.get();
                tVar.a2 = (in.swiggy.android.commons.utils.contextservice.c) eVar13.get();
                tVar.b2 = (in.swiggy.koordinates.compass.core.b) eVar12.get();
                tVar.c2 = (in.swiggy.android.repositories.interfaces.a) eVar10.get();
                tVar.d2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar8.get();
                tVar.e2 = (in.swiggy.android.menu.impl.a) eVar7.get();
                tVar.f2 = (in.swiggy.android.swiggylocation.reverseGeocode.a) eVar6.get();
                tVar.g2 = (h1) eVar5.get();
                tVar.h2 = (in.swiggy.android.nudgeFramework.d) eVar4.get();
                dagger.internal.b.a(eVar3);
                dagger.internal.b.a(eVar2);
                tVar.i2 = (in.swiggy.android.swiggylocation.base.a) eVar.get();
                break;
            case 5:
                in.swiggy.android.nux.loginlimit.f fVar2 = (in.swiggy.android.nux.loginlimit.f) obj;
                fVar2.f30499g = (in.swiggy.koordinates.compass.core.b) eVar18.get();
                fVar2.f30500h = (in.swiggy.android.compass.defaulting.d) eVar16.get();
                fVar2.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar14.get();
                fVar2.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar13.get();
                fVar2.f30503k = (SharedPreferences) eVar12.get();
                fVar2.f30504l = (in.swiggy.android.mvvm.services.k) eVar11.get();
                fVar2.f30505m = (in.swiggy.android.mvvm.services.k) eVar10.get();
                fVar2.n = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                fVar2.o = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                fVar2.p = (in.swiggy.android.commons.utils.contextservice.c) eVar7.get();
                fVar2.q = (in.swiggy.android.repositories.interfaces.b) eVar6.get();
                fVar2.r = (in.swiggy.android.analytics.impl.a) eVar5.get();
                fVar2.s = (in.swiggy.android.analytics.newrelic.b) eVar4.get();
                fVar2.t = (in.swiggy.android.commonsui.view.fonts.d) eVar3.get();
                fVar2.E = (l) eVar2.get();
                break;
            default:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar2 = (in.swiggy.android.widget.grid.rxcards.favourite.c) obj;
                cVar2.v = (in.swiggy.android.commons.utils.contextservice.c) eVar18.get();
                cVar2.w = (in.swiggy.android.mvvm.services.k) eVar17.get();
                cVar2.x = (in.swiggy.android.analytics.interfaces.a) eVar16.get();
                cVar2.y = (in.swiggy.android.repositories.interfaces.b) eVar15.get();
                cVar2.z = (SharedPreferences) eVar14.get();
                cVar2.A = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar12.get();
                cVar2.B = (j) eVar11.get();
                cVar2.C = (i) eVar10.get();
                cVar2.D = (k) eVar9.get();
                cVar2.E = (io.reactivex.internal.disposables.a) eVar8.get();
                cVar2.F = (IFeatureFlags) eVar7.get();
                cVar2.G = (dagger.b) eVar6.get();
                cVar2.H = (c0) eVar5.get();
                cVar2.I = (in.swiggy.android.analytics.newrelic.b) eVar4.get();
                cVar2.J = (in.swiggy.android.widget.grid.rxcards.dependencies.a) eVar3.get();
                cVar2.K = (Optional) eVar2.get();
                cVar2.L = (Map) eVar.get();
                break;
        }
    }
}
