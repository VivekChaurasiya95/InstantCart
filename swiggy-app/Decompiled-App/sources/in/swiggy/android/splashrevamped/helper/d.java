package in.swiggy.android.splashrevamped.helper;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.j;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f64634a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f64635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f64636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f64637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f64638f;

    public d(IFeatureFlags iFeatureFlags, j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, Context context, in.swiggy.android.differentialapps.b bVar, d0 d0Var) {
        iFeatureFlags.getClass();
        jVar.getClass();
        cVar.getClass();
        context.getClass();
        bVar.getClass();
        this.f64634a = iFeatureFlags;
        this.b = jVar;
        this.f64635c = cVar;
        this.f64636d = context;
        this.f64637e = bVar;
        this.f64638f = d0Var;
    }

    public final void a(String str) {
        str.getClass();
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f64635c;
        int iC = bVar.b.c();
        n.w(this.f64638f, null, null, new SplashAssetPreFetcher$prefetchImageAsset$1(this, j.b(this.b, false, Integer.valueOf(bVar.b.d()), Integer.valueOf(iC), false, true, 481).b(bVar.b.c(), bVar.b.d(), str), null), 3);
    }

    public final void b(String str) {
        str.getClass();
        n.w(this.f64638f, null, null, new SplashAssetPreFetcher$prefetchLottieAsset$1(this, str, null), 3);
    }
}
