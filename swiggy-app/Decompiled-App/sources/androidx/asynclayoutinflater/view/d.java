package androidx.asynclayoutinflater.view;

import android.os.Message;
import android.util.Log;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f890c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayBlockingQueue f891a;
    public androidx.core.util.d b;

    static {
        d dVar = new d();
        dVar.f891a = new ArrayBlockingQueue(10);
        dVar.b = new androidx.core.util.d(10);
        f890c = dVar;
        dVar.start();
    }

    /* JADX INFO: Infinite loop detected, blocks: 17, insns: 0 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                c cVar = (c) this.f891a.take();
                try {
                    cVar.f888d = cVar.f886a.f892a.inflate(cVar.f887c, cVar.b, false);
                } catch (RuntimeException e2) {
                    Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e2);
                }
                Message.obtain(cVar.f886a.b, 0, cVar).sendToTarget();
            } catch (InterruptedException e3) {
                Log.w("AsyncLayoutInflater", e3);
            }
        }
    }
}
