package in.swiggy.android.screenshotcapture.internal.config;

import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f63061a;
    public final Lazy b;

    public a(dagger.a aVar) {
        aVar.getClass();
        this.f63061a = aVar;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 27));
    }

    public final in.swiggy.android.screenshotcapture.kit.a a() {
        return (in.swiggy.android.screenshotcapture.kit.a) this.b.getF87262a();
    }
}
