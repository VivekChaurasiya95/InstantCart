package in.swiggy.android.perfkit;

import android.app.Application;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f61853e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static e f61854f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f61855a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.perfkit.crashrecovery.b f61856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.perfkit.utils.b f61857d;

    public e(Application application) {
        application.getClass();
        this.f61855a = application;
        this.b = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(7));
        in.swiggy.android.perfkit.utils.b bVar = new in.swiggy.android.perfkit.utils.b();
        com.facebook.appevents.c.f15951c = bVar;
        this.f61857d = bVar;
    }
}
