package androidx.camera.core;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 extends androidx.camera.core.impl.h0 {
    public final /* synthetic */ int o = 1;
    public final Object p;

    public o1(Surface surface) {
        super(androidx.camera.core.impl.h0.f1459k, 0);
        this.p = surface;
    }

    @Override // androidx.camera.core.impl.h0
    public final com.google.common.util.concurrent.j f() {
        int i2 = this.o;
        Object obj = this.p;
        switch (i2) {
            case 0:
                return ((r1) obj).f1864f;
            default:
                return androidx.camera.core.impl.utils.futures.k.c((Surface) obj);
        }
    }

    public o1(Surface surface, Size size, int i2) {
        super(size, i2);
        this.p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(r1 r1Var, Size size) {
        super(size, 34);
        this.p = r1Var;
    }
}
