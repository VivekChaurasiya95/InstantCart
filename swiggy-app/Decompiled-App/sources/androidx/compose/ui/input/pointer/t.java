package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {
    public static final int $stable = 8;
    private boolean isAttached;
    private androidx.compose.ui.layout.c0 layoutCoordinates;

    public boolean getInterceptOutOfBoundsChildEvents() {
        return false;
    }

    public final androidx.compose.ui.layout.c0 getLayoutCoordinates$ui() {
        return this.layoutCoordinates;
    }

    public abstract boolean getShareWithSiblings();

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m6getSizeYbymL2g() {
        androidx.compose.ui.layout.c0 c0Var = this.layoutCoordinates;
        if (c0Var != null) {
            return c0Var.g();
        }
        return 0L;
    }

    public final boolean isAttached$ui() {
        return this.isAttached;
    }

    public abstract void onCancel();

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public abstract void mo7onPointerEventH0pRuoY(j jVar, PointerEventPass pointerEventPass, long j2);

    public final void setAttached$ui(boolean z) {
        this.isAttached = z;
    }

    public final void setLayoutCoordinates$ui(androidx.compose.ui.layout.c0 c0Var) {
        this.layoutCoordinates = c0Var;
    }
}
