package in.swiggy.android.feature.fingerprint.bureau;

import android.app.Application;
import com.google.android.play.core.integrity.d;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f48830a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f48831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f48832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f48833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f48834f;

    public a(Application application, in.swiggy.android.repositories.interfaces.a aVar, b bVar, in.swiggy.android.commoninterfaces.d dVar, IFeatureFlags iFeatureFlags) {
        application.getClass();
        this.f48830a = application;
        this.b = aVar;
        this.f48831c = bVar;
        this.f48832d = iFeatureFlags;
        this.f48833e = new AtomicBoolean(false);
        this.f48834f = new d(this);
    }
}
