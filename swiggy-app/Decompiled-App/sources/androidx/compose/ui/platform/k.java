package androidx.compose.ui.platform;

import android.os.Trace;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8074a;
    public final /* synthetic */ u b;

    public /* synthetic */ k(u uVar, int i2) {
        this.f8074a = i2;
        this.b = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8074a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                kotlin.collections.r rVar = uVar.f8142i;
                Class cls = u.u2;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!rVar.isEmpty()) {
                    try {
                        ((Function0) rVar.removeLast()).invoke();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            default:
                uVar.l2 = false;
                MotionEvent motionEvent = uVar.d2;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    uVar.H(motionEvent);
                    return;
                } else {
                    defpackage.e.f("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
