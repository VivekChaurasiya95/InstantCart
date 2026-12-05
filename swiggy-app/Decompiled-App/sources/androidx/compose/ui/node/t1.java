package androidx.compose.ui.node;

import androidx.compose.ui.input.pointer.PointerEventPass;

/* JADX INFO: loaded from: classes.dex */
public interface t1 extends i {
    default boolean D() {
        return false;
    }

    default boolean G0() {
        return false;
    }

    default void K0() {
        k0();
    }

    default long Z() {
        int i2 = a2.b;
        return z1.b();
    }

    default void g() {
        k0();
    }

    void k0();

    void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2);
}
