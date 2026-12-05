package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f42958a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f42960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f42961e;

    public s(IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, q qVar) {
        iFeatureFlags.getClass();
        cVar.getClass();
        kVar.getClass();
        qVar.getClass();
        this.f42958a = iFeatureFlags;
        this.b = cVar;
        this.f42959c = kVar;
        this.f42960d = qVar;
        this.f42961e = LazyKt.lazy(new r(this, 0));
    }
}
