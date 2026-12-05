package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends t1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7693f;

    public r(int i2, int i3, int i4) {
        this.f7693f = i4;
        switch (i4) {
            case 1:
                D0((((long) i3) & 4294967295L) | (((long) i2) << 32));
                break;
            case 2:
                D0((((long) i3) & 4294967295L) | (((long) i2) << 32));
                break;
            default:
                D0((((long) i3) & 4294967295L) | (((long) i2) << 32));
                break;
        }
    }

    @Override // androidx.compose.ui.layout.t1
    public final int g0(a aVar) {
        switch (this.f7693f) {
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.t1
    public final void z0(long j2, float f2, Function1 function1) {
        int i2 = this.f7693f;
    }

    private final void G0(long j2, float f2, Function1 function1) {
    }

    private final void I0(long j2, float f2, Function1 function1) {
    }

    private final void J0(long j2, float f2, Function1 function1) {
    }
}
