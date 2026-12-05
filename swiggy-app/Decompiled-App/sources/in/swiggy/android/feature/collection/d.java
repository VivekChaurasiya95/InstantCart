package in.swiggy.android.feature.collection;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48030a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f48031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f48032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f48033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f48034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f48035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f48036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f48037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f48038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f48039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f48040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f48041m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;

    public /* synthetic */ d(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, int i2) {
        this.f48030a = i2;
        this.b = eVar;
        this.f48031c = eVar2;
        this.f48032d = eVar3;
        this.f48033e = eVar4;
        this.f48034f = eVar5;
        this.f48035g = eVar6;
        this.f48036h = eVar7;
        this.f48037i = eVar8;
        this.f48038j = eVar9;
        this.f48039k = eVar10;
        this.f48040l = eVar11;
        this.f48041m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f48030a;
        dagger.internal.e eVar = this.t;
        dagger.internal.e eVar2 = this.s;
        dagger.internal.e eVar3 = this.r;
        dagger.internal.e eVar4 = this.q;
        dagger.internal.e eVar5 = this.p;
        dagger.internal.e eVar6 = this.o;
        dagger.internal.e eVar7 = this.n;
        dagger.internal.e eVar8 = this.f48041m;
        dagger.internal.e eVar9 = this.f48040l;
        dagger.internal.e eVar10 = this.f48039k;
        dagger.internal.e eVar11 = this.f48038j;
        dagger.internal.e eVar12 = this.f48037i;
        dagger.internal.e eVar13 = this.f48036h;
        dagger.internal.e eVar14 = this.f48035g;
        dagger.internal.e eVar15 = this.f48034f;
        dagger.internal.e eVar16 = this.f48033e;
        dagger.internal.e eVar17 = this.f48032d;
        dagger.internal.e eVar18 = this.f48031c;
        dagger.internal.e eVar19 = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) obj;
                cVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar19.get();
                cVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar17.get();
                cVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar15.get();
                cVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar14.get();
                cVar.f30503k = (SharedPreferences) eVar13.get();
                cVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar12.get();
                cVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar11.get();
                cVar.n = (in.swiggy.android.analytics.interfaces.a) eVar10.get();
                cVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar9.get();
                cVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                cVar.q = (in.swiggy.android.repositories.interfaces.b) eVar7.get();
                cVar.r = (in.swiggy.android.analytics.impl.a) eVar6.get();
                cVar.s = (in.swiggy.android.analytics.newrelic.b) eVar5.get();
                cVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                cVar.D = dagger.internal.b.a(eVar3);
                dagger.internal.b.a(eVar2);
                cVar.E = dagger.internal.b.a(eVar);
                break;
            default:
                in.swiggy.android.feature.listing.reminderbanner.a aVar = (in.swiggy.android.feature.listing.reminderbanner.a) obj;
                aVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar19.get();
                aVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar17.get();
                aVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar15.get();
                aVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar14.get();
                aVar.f30503k = (SharedPreferences) eVar13.get();
                aVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar12.get();
                aVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar11.get();
                aVar.n = (in.swiggy.android.analytics.interfaces.a) eVar10.get();
                aVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar9.get();
                aVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar8.get();
                aVar.q = (in.swiggy.android.repositories.interfaces.b) eVar7.get();
                aVar.r = (in.swiggy.android.analytics.impl.a) eVar6.get();
                aVar.s = (in.swiggy.android.analytics.newrelic.b) eVar5.get();
                aVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                aVar.E = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                aVar.F = (in.swiggy.android.tejas.feature.crosspollination.usecase.c) eVar2.get();
                aVar.G = (in.swiggy.android.instamart.repository.k) eVar.get();
                break;
        }
    }
}
