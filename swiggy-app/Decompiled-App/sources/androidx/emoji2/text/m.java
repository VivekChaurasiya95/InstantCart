package androidx.emoji2.text;

import android.os.Trace;
import com.google.android.gms.internal.measurement.zzir;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {
    public static final /* synthetic */ m b = new m(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10584a;

    public m(com.oplus.flashbacksdk.l lVar) {
        this.f10584a = 4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10584a) {
            case 0:
                try {
                    int i2 = androidx.core.os.l.f9807a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (i.d()) {
                        i.a().e();
                        break;
                    }
                    return;
                } finally {
                    int i3 = androidx.core.os.l.f9807a;
                    Trace.endSection();
                }
            case 1:
                return;
            case 2:
                zzir.zzc();
                return;
            case 3:
            case 4:
                return;
            case 5:
                throw null;
            default:
                try {
                    Iterator it = rx.internal.schedulers.j.f91041f.keySet().iterator();
                    while (it.hasNext()) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                        if (scheduledThreadPoolExecutor.isShutdown()) {
                            it.remove();
                        } else {
                            scheduledThreadPoolExecutor.purge();
                        }
                        break;
                    }
                    return;
                } catch (Throwable th) {
                    rx.exceptions.b.b(th);
                    rx.plugins.c.f91072d.a().getClass();
                    return;
                }
        }
    }

    public /* synthetic */ m(int i2) {
        this.f10584a = i2;
    }

    private final /* synthetic */ void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
