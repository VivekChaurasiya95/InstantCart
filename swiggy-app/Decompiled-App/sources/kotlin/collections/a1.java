package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a1 {
    public static final void a(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            kotlinx.io.a.q(i2 != i3 ? defpackage.w.l("Both size ", " and step ", i2, i3, " must be greater than zero.") : androidx.camera.camera2.internal.l.j(i2, "size ", " must be greater than zero."));
        }
    }

    public static final Iterator b(Iterator it, int i2, int i3, boolean z, boolean z2) {
        it.getClass();
        return !it.hasNext() ? i0.f87341a : kotlin.sequences.o.a(new SlidingWindowKt$windowedIterator$1(i2, i3, it, z2, z, null));
    }
}
