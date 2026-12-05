package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f8127a;

    public s(u uVar) {
        this.f8127a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        u uVar = this.f8127a;
        uVar.removeCallbacks(this);
        MotionEvent motionEvent = uVar.d2;
        if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
            return;
        }
        int i2 = 7;
        if (actionMasked != 7 && actionMasked != 9) {
            i2 = 2;
        }
        uVar.I(motionEvent, i2, uVar.e2, false);
    }
}
