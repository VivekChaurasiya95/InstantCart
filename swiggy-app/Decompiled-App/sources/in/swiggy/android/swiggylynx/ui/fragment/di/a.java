package in.swiggy.android.swiggylynx.ui.fragment.di;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.repositories.cart.interfaces.f;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.swiggylynx.plugin.dinersCart.i;
import in.swiggy.koordinates.compass.core.b;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f65950a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f65951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f65952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f65953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f65954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f65955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f65956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFoodCartMetadataService f65957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f65958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f65959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f65960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65961m;
    public final k n;
    public final IFeatureFlags o;
    public final androidx.camera.view.c p;
    public final in.swiggy.android.swiggylynx.plugin.dinersCart.g q;
    public final in.swiggy.android.searchresults.guidedsearch.d r;
    public final i s;
    public final in.swiggy.android.swiggylynx.plugin.dinersCart.b t;
    public final in.swiggy.android.swiggylynx.plugin.dinersCart.a u;
    public final in.swiggy.android.dependencyconfig.g v;
    public final in.swiggy.android.repositories.cart.interfaces.c w;
    public final f x;

    public a(OkHttpClient okHttpClient, in.swiggy.android.repositories.interfaces.a aVar, b bVar, in.swiggy.android.analytics.impl.a aVar2, SharedPreferences sharedPreferences, c cVar, d dVar, in.swiggy.android.navigation.a aVar3, IFoodCartMetadataService iFoodCartMetadataService, g gVar, in.swiggy.android.deeplink.c cVar2, j jVar, in.swiggy.android.analytics.newrelic.b bVar2, k kVar, IFeatureFlags iFeatureFlags, androidx.camera.view.c cVar3, in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar2, in.swiggy.android.searchresults.guidedsearch.d dVar2, i iVar, in.swiggy.android.swiggylynx.plugin.dinersCart.b bVar3, in.swiggy.android.swiggylynx.plugin.dinersCart.a aVar4, in.swiggy.android.dependencyconfig.g gVar3, in.swiggy.android.repositories.cart.interfaces.c cVar4, f fVar) {
        okHttpClient.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        dVar.getClass();
        iFoodCartMetadataService.getClass();
        gVar.getClass();
        cVar2.getClass();
        bVar2.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        gVar2.getClass();
        iVar.getClass();
        bVar3.getClass();
        aVar4.getClass();
        cVar4.getClass();
        fVar.getClass();
        this.f65950a = okHttpClient;
        this.b = aVar;
        this.f65951c = bVar;
        this.f65952d = aVar2;
        this.f65953e = sharedPreferences;
        this.f65954f = cVar;
        this.f65955g = dVar;
        this.f65956h = aVar3;
        this.f65957i = iFoodCartMetadataService;
        this.f65958j = gVar;
        this.f65959k = cVar2;
        this.f65960l = jVar;
        this.f65961m = bVar2;
        this.n = kVar;
        this.o = iFeatureFlags;
        this.p = cVar3;
        this.q = gVar2;
        this.r = dVar2;
        this.s = iVar;
        this.t = bVar3;
        this.u = aVar4;
        this.v = gVar3;
        this.w = cVar4;
        this.x = fVar;
    }

    public final c a() {
        return this.f65954f;
    }

    public final d b() {
        return this.f65955g;
    }

    public final IFoodCartMetadataService c() {
        return this.f65957i;
    }

    public final in.swiggy.android.navigation.a d() {
        return this.f65956h;
    }

    public final OkHttpClient e() {
        return this.f65950a;
    }

    public final k f() {
        return this.n;
    }

    public final SharedPreferences g() {
        return this.f65953e;
    }
}
