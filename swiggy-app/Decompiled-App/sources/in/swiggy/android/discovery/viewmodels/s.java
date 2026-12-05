package in.swiggy.android.discovery.viewmodels;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43292a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f43293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f43294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f43295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f43296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f43297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f43298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f43299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f43300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f43301k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f43302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f43303m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;

    public /* synthetic */ s(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, dagger.internal.e eVar22, dagger.internal.e eVar23, int i2) {
        this.f43292a = i2;
        this.b = eVar;
        this.f43293c = eVar2;
        this.f43294d = eVar3;
        this.f43295e = eVar4;
        this.f43296f = eVar5;
        this.f43297g = eVar6;
        this.f43298h = eVar7;
        this.f43299i = eVar8;
        this.f43300j = eVar9;
        this.f43301k = eVar10;
        this.f43302l = eVar11;
        this.f43303m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.u = eVar20;
        this.v = eVar21;
        this.w = eVar22;
        this.x = eVar23;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f43292a;
        dagger.internal.e eVar = this.v;
        dagger.internal.e eVar2 = this.u;
        dagger.internal.e eVar3 = this.x;
        dagger.internal.e eVar4 = this.t;
        dagger.internal.e eVar5 = this.s;
        dagger.internal.e eVar6 = this.r;
        dagger.internal.e eVar7 = this.q;
        dagger.internal.e eVar8 = this.p;
        dagger.internal.e eVar9 = this.o;
        dagger.internal.e eVar10 = this.n;
        dagger.internal.e eVar11 = this.f43303m;
        dagger.internal.e eVar12 = this.f43302l;
        dagger.internal.e eVar13 = this.f43301k;
        dagger.internal.e eVar14 = this.f43300j;
        dagger.internal.e eVar15 = this.f43299i;
        dagger.internal.e eVar16 = this.f43298h;
        dagger.internal.e eVar17 = this.f43297g;
        dagger.internal.e eVar18 = this.f43296f;
        dagger.internal.e eVar19 = this.f43295e;
        dagger.internal.e eVar20 = this.f43294d;
        dagger.internal.e eVar21 = this.f43293c;
        dagger.internal.e eVar22 = this.b;
        switch (i2) {
            case 0:
                r rVar = (r) obj;
                rVar.b = (dagger.b) eVar22.get();
                rVar.f50293c = (dagger.b) eVar21.get();
                rVar.f50294d = (dagger.b) eVar20.get();
                rVar.f50295e = (dagger.b) eVar19.get();
                rVar.f50296f = (dagger.b) eVar18.get();
                rVar.f50297g = (dagger.b) eVar17.get();
                rVar.f50298h = (dagger.b) eVar16.get();
                rVar.f50299i = (dagger.b) eVar15.get();
                rVar.f50300j = (in.swiggy.android.mvvm.services.k) eVar14.get();
                rVar.f50301k = (SharedPreferences) eVar13.get();
                rVar.f50302l = (in.swiggy.android.analytics.interfaces.a) eVar12.get();
                rVar.f50303m = (in.swiggy.android.commonsui.utils.dls.j) eVar11.get();
                rVar.n = (in.swiggy.android.commonsui.utils.dls.i) eVar10.get();
                rVar.p = (in.swiggy.android.smart_filters.f) eVar9.get();
                rVar.s = (c0) eVar8.get();
                rVar.c1 = (IFeatureFlags) eVar7.get();
                rVar.d2 = (in.swiggy.android.facets.a) eVar6.get();
                rVar.u2 = (MutableLiveData) eVar5.get();
                rVar.v2 = (dagger.b) eVar4.get();
                rVar.w2 = (in.swiggy.android.repositories.listing.d) eVar2.get();
                rVar.x2 = (IFeatureFlags) eVar.get();
                rVar.y2 = (in.swiggy.android.commons.utils.a) this.w.get();
                rVar.m3 = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                break;
            case 1:
                y yVar = (y) obj;
                yVar.b = (dagger.b) eVar22.get();
                yVar.f50293c = (dagger.b) eVar21.get();
                yVar.f50294d = (dagger.b) eVar20.get();
                yVar.f50295e = (dagger.b) eVar19.get();
                yVar.f50296f = (dagger.b) eVar18.get();
                yVar.f50297g = (dagger.b) eVar17.get();
                yVar.f50298h = (dagger.b) eVar16.get();
                yVar.f50299i = (dagger.b) eVar15.get();
                yVar.f50300j = (in.swiggy.android.mvvm.services.k) eVar14.get();
                yVar.f50301k = (SharedPreferences) eVar13.get();
                yVar.f50302l = (in.swiggy.android.analytics.interfaces.a) eVar12.get();
                yVar.f50303m = (in.swiggy.android.commonsui.utils.dls.j) eVar11.get();
                yVar.n = (in.swiggy.android.commonsui.utils.dls.i) eVar10.get();
                yVar.p = (in.swiggy.android.smart_filters.f) eVar9.get();
                yVar.s = (c0) eVar8.get();
                yVar.c1 = (IFeatureFlags) eVar7.get();
                yVar.d2 = (in.swiggy.android.facets.a) eVar6.get();
                yVar.u2 = (MutableLiveData) eVar5.get();
                yVar.v2 = (dagger.b) eVar4.get();
                yVar.w2 = (in.swiggy.android.repositories.listing.d) eVar2.get();
                yVar.x2 = (IFeatureFlags) eVar.get();
                yVar.y2 = (in.swiggy.android.commons.utils.a) this.w.get();
                yVar.j3 = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                break;
            case 2:
                in.swiggy.android.feature.header.location.e eVar23 = (in.swiggy.android.feature.header.location.e) obj;
                eVar23.f30499g = (in.swiggy.koordinates.compass.core.b) eVar22.get();
                eVar23.f30500h = (in.swiggy.android.compass.defaulting.d) eVar20.get();
                eVar23.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar18.get();
                eVar23.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar17.get();
                eVar23.f30503k = (SharedPreferences) eVar16.get();
                eVar23.f30504l = (in.swiggy.android.mvvm.services.k) eVar15.get();
                eVar23.f30505m = (in.swiggy.android.mvvm.services.k) eVar14.get();
                eVar23.n = (in.swiggy.android.analytics.interfaces.a) eVar13.get();
                eVar23.o = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                eVar23.p = (in.swiggy.android.commons.utils.contextservice.c) eVar11.get();
                eVar23.q = (in.swiggy.android.repositories.interfaces.b) eVar10.get();
                eVar23.r = (in.swiggy.android.analytics.impl.a) eVar9.get();
                eVar23.s = (in.swiggy.android.analytics.newrelic.b) eVar8.get();
                eVar23.t = (in.swiggy.android.commonsui.view.fonts.d) eVar7.get();
                eVar23.y = (in.swiggy.android.analytics.firebase.b) eVar6.get();
                break;
            case 3:
                in.swiggy.android.mvvm.viewmodels.settings.d dVar = (in.swiggy.android.mvvm.viewmodels.settings.d) obj;
                dVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar22.get();
                dVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar20.get();
                dVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar18.get();
                dVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar17.get();
                dVar.f30503k = (SharedPreferences) eVar16.get();
                dVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar15.get();
                dVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar14.get();
                dVar.n = (in.swiggy.android.analytics.interfaces.a) eVar13.get();
                dVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar12.get();
                dVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar11.get();
                dVar.q = (in.swiggy.android.repositories.interfaces.b) eVar10.get();
                dVar.r = (in.swiggy.android.analytics.impl.a) eVar9.get();
                dVar.s = (in.swiggy.android.analytics.newrelic.b) eVar8.get();
                dVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar7.get();
                dVar.E = (IFeatureFlags) eVar6.get();
                dVar.F = (in.swiggy.android.differentialapps.b) eVar5.get();
                dVar.G = (in.swiggy.android.tejas.feature.user.h) eVar4.get();
                dVar.H = (in.swiggy.android.tejas.feature.user.l) eVar2.get();
                dVar.I = (in.swiggy.android.tejas.feature.user.r) eVar.get();
                dVar.J = (SharedPreferences) this.w.get();
                dVar.K = (in.swiggy.android.mvvm.viewmodels.settings.b) eVar3.get();
                break;
            default:
                e eVar24 = (e) obj;
                eVar24.b = (dagger.b) eVar22.get();
                eVar24.f50293c = (dagger.b) eVar21.get();
                eVar24.f50294d = (dagger.b) eVar20.get();
                eVar24.f50295e = (dagger.b) eVar19.get();
                eVar24.f50296f = (dagger.b) eVar18.get();
                eVar24.f50297g = (dagger.b) eVar17.get();
                eVar24.f50298h = (dagger.b) eVar16.get();
                eVar24.f50299i = (dagger.b) eVar15.get();
                eVar24.f50300j = (in.swiggy.android.mvvm.services.k) eVar14.get();
                eVar24.f50301k = (SharedPreferences) eVar13.get();
                eVar24.f50302l = (in.swiggy.android.analytics.interfaces.a) eVar12.get();
                eVar24.f50303m = (in.swiggy.android.commonsui.utils.dls.j) eVar11.get();
                eVar24.n = (in.swiggy.android.commonsui.utils.dls.i) eVar10.get();
                eVar24.p = (in.swiggy.android.smart_filters.f) eVar9.get();
                eVar24.s = (c0) eVar8.get();
                eVar24.c1 = (IFeatureFlags) eVar7.get();
                eVar24.D1((in.swiggy.android.listingkit.handlers.c) eVar6.get());
                eVar24.d2 = (in.swiggy.android.facets.a) eVar5.get();
                eVar24.u2 = (MutableLiveData) eVar4.get();
                eVar24.v2 = (dagger.b) ((dagger.internal.c) eVar3).f27364a;
                eVar24.w2 = (in.swiggy.android.repositories.listing.d) eVar2.get();
                eVar24.x2 = (IFeatureFlags) eVar.get();
                eVar24.y2 = (in.swiggy.android.commons.utils.a) this.w.get();
                break;
        }
    }

    public s(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.c cVar, dagger.internal.e eVar20, dagger.internal.e eVar21, dagger.internal.e eVar22) {
        this.f43292a = 4;
        this.b = eVar;
        this.f43293c = eVar2;
        this.f43294d = eVar3;
        this.f43295e = eVar4;
        this.f43296f = eVar5;
        this.f43297g = eVar6;
        this.f43298h = eVar7;
        this.f43299i = eVar8;
        this.f43300j = eVar9;
        this.f43301k = eVar10;
        this.f43302l = eVar11;
        this.f43303m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.x = cVar;
        this.u = eVar20;
        this.v = eVar21;
        this.w = eVar22;
    }
}
