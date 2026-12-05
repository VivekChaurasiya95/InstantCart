package androidx.loader.content;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.impl.utils.futures.j;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Handler f10890f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.c f10894e;
    public volatile ModernAsyncTask$Status b = ModernAsyncTask$Status.PENDING;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f10892c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f10893d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10891a = new c(this, new b(this, 0));

    public a(com.google.android.gms.auth.api.signin.internal.c cVar) {
        this.f10894e = cVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (a.class) {
            try {
                if (f10890f == null) {
                    f10890f = new Handler(Looper.getMainLooper());
                }
                handler = f10890f;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new j(this, obj, false, 4));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10894e.b();
    }
}
