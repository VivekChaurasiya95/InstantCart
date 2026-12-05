package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DragDetectionState$AwaitDown$AwaitTouchSlop f3397a = DragDetectionState$AwaitDown$AwaitTouchSlop.NotInitialized;
    public boolean b = false;

    public final DragDetectionState$AwaitDown$AwaitTouchSlop l() {
        return this.f3397a;
    }

    public final boolean m() {
        return this.b;
    }

    public final void n(DragDetectionState$AwaitDown$AwaitTouchSlop dragDetectionState$AwaitDown$AwaitTouchSlop) {
        this.f3397a = dragDetectionState$AwaitDown$AwaitTouchSlop;
    }

    public final void o(boolean z) {
        this.b = z;
    }
}
