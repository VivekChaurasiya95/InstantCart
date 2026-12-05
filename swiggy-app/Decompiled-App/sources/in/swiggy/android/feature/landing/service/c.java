package in.swiggy.android.feature.landing.service;

import in.swiggy.android.databinding.i0;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LandingCollectionFragment f49301a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f49302c;

    public c(LandingCollectionFragment landingCollectionFragment) {
        landingCollectionFragment.getClass();
        this.f49301a = landingCollectionFragment;
        this.f49302c = LazyKt.lazy(new a(this, 0));
    }

    public final i0 a() {
        return (i0) this.f49302c.getF87262a();
    }
}
