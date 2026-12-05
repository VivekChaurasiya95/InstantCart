package in.swiggy.android.cappingsdk.module;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30960a = new b();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f30961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile in.swiggy.android.cappingsdk.config.a f30962d;

    public static boolean a() {
        return b.get() && f30962d != null;
    }
}
