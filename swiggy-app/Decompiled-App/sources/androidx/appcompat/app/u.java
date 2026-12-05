package androidx.appcompat.app;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f318a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, int i2) {
        this.f318a = i2;
        this.b = obj;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f318a) {
            case 0:
                n0 n0Var = (n0) this.b;
                if ((n0Var.Z & 1) != 0) {
                    n0Var.w(0);
                }
                if ((n0Var.Z & 4096) != 0) {
                    n0Var.w(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                }
                n0Var.Y = false;
                n0Var.Z = 0;
                return;
            case 1:
                synchronized (this) {
                    ((androidx.databinding.z) this.b).f10140c = false;
                    break;
                }
                while (true) {
                    Reference referencePoll = androidx.databinding.z.u.poll();
                    if (referencePoll == null) {
                        boolean zIsAttachedToWindow = ((androidx.databinding.z) this.b).f10142e.isAttachedToWindow();
                        androidx.databinding.z zVar = (androidx.databinding.z) this.b;
                        if (zIsAttachedToWindow) {
                            zVar.j();
                            return;
                        }
                        View view = zVar.f10142e;
                        androidx.databinding.u uVar = androidx.databinding.z.v;
                        view.removeOnAttachStateChangeListener(uVar);
                        ((androidx.databinding.z) this.b).f10142e.addOnAttachStateChangeListener(uVar);
                        return;
                    }
                    if (referencePoll instanceof androidx.databinding.d0) {
                        ((androidx.databinding.d0) referencePoll).a();
                    }
                }
                break;
            case 2:
                com.bumptech.glide.o oVar = (com.bumptech.glide.o) this.b;
                oVar.f15524c.s(oVar);
                return;
            case 3:
                androidx.work.impl.model.j jVar = (androidx.work.impl.model.j) this.b;
                while (true) {
                    try {
                        jVar.y((com.bumptech.glide.load.engine.c) ((ReferenceQueue) jVar.f12630c).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 4:
                Context context = (Context) this.b;
                AtomicReference atomicReference = com.google.android.play.core.splitcompat.a.f22752e;
                try {
                    com.google.android.play.core.splitinstall.p pVarB = com.google.android.play.core.splitinstall.p.b(context);
                    synchronized (pVarB) {
                        pVarB.f22814f = true;
                        pVarB.a();
                    }
                    return;
                } catch (SecurityException unused2) {
                    LogInstrumentation.e("SplitCompat", "Failed to set broadcast receiver to always on.");
                    return;
                }
            case 5:
                try {
                    ((com.google.android.play.core.splitcompat.a) this.b).f22753a.b();
                    return;
                } catch (Exception e2) {
                    LogInstrumentation.e("SplitCompat", "Failed to cleanup splitcompat storage", e2);
                    return;
                }
            case 6:
                com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.ulink.g.f23915c;
                com.moengage.campaigns.core.internal.observers.j jVar2 = (com.moengage.campaigns.core.internal.observers.j) this.b;
                com.moengage.campaigns.core.internal.ulink.g gVarY = com.moengage.pushbase.a.y(jVar2.f23896c);
                Context applicationContext = jVar2.b.getApplicationContext();
                applicationContext.getClass();
                gVarY.d(applicationContext);
                return;
            case 7:
                com.moengage.pushbase.internal.observers.e eVar = (com.moengage.pushbase.internal.observers.e) this.b;
                new com.moengage.core.internal.initialisation.b(eVar.b, 4).a(eVar.f24710a, false);
                return;
            default:
                curtains.internal.c cVar = (curtains.internal.c) this.b;
                ViewTreeObserver viewTreeObserver = cVar.b.getViewTreeObserver();
                viewTreeObserver.getClass();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnDrawListener(cVar);
                    return;
                }
                return;
        }
    }
}
