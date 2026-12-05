package in.swiggy.android.screenshotcapture.internal.recording;

import android.view.MotionEvent;
import androidx.compose.runtime.s0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements curtains.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f63120a;

    public g(h hVar) {
        this.f63120a = hVar;
    }

    @Override // curtains.f
    public final curtains.d intercept(MotionEvent motionEvent, Function1 function1) {
        s0 s0Var = (s0) function1;
        motionEvent.getClass();
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 0) {
            this.f63120a.f63130k = true;
        }
        return (curtains.d) s0Var.invoke(motionEvent);
    }
}
