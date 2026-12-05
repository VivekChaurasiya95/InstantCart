package in.swiggy.android.discovery.utils.cache;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f43129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mndutils.e f43130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.d f43131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mndutils.locationintelligence.a f43132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f43133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f43134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f43135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f43136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.discovery.food.d f43137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f43138m;

    public d(f fVar, in.swiggy.android.mndutils.e eVar, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.mndutils.locationintelligence.a aVar, n nVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, dagger.a aVar2, dagger.a aVar3) {
        fVar.getClass();
        eVar.getClass();
        dVar.getClass();
        aVar.getClass();
        nVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f43129d = fVar;
        this.f43130e = eVar;
        this.f43131f = dVar;
        this.f43132g = aVar;
        this.f43133h = nVar;
        this.f43134i = bVar;
        this.f43135j = aVar2;
        this.f43136k = aVar3;
        this.f43138m = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 9));
    }

    public static void R3() {
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.a();
    }

    public final in.swiggy.android.tejas.feature.discovery.food.d S3() {
        in.swiggy.android.tejas.feature.discovery.food.d dVar = this.f43137l;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("foodDiscoveryStoreManager");
        throw null;
    }
}
