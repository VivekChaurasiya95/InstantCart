package in.swiggy.android.foodcart.partialcart;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f51180a;
    public final in.swiggy.android.repositories.interfaces.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f51181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f51182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f51183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f51184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f51185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.foodcart.overlay.a f51186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ICartPageLifecycleObserver f51187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j9 f51188j;

    public d(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, in.swiggy.android.navigation.a aVar4, in.swiggy.android.foodcart.overlay.a aVar5, ICartPageLifecycleObserver iCartPageLifecycleObserver, j9 j9Var) {
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        iCartPageLifecycleObserver.getClass();
        j9Var.getClass();
        this.f51180a = sharedPreferences;
        this.b = bVar;
        this.f51181c = iFeatureFlags;
        this.f51182d = aVar;
        this.f51183e = aVar2;
        this.f51184f = aVar3;
        this.f51185g = aVar4;
        this.f51186h = aVar5;
        this.f51187i = iCartPageLifecycleObserver;
        this.f51188j = j9Var;
    }
}
