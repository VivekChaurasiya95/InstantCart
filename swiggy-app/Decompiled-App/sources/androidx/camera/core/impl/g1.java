package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public interface g1 extends e0 {
    @Override // androidx.camera.core.impl.e0
    default Set a() {
        return k().a();
    }

    @Override // androidx.camera.core.impl.e0
    default boolean c(c cVar) {
        return k().c(cVar);
    }

    @Override // androidx.camera.core.impl.e0
    default Object d(c cVar, Config$OptionPriority config$OptionPriority) {
        return k().d(cVar, config$OptionPriority);
    }

    @Override // androidx.camera.core.impl.e0
    default Object e(c cVar) {
        return k().e(cVar);
    }

    @Override // androidx.camera.core.impl.e0
    default void f(androidx.camera.camera2.interop.d dVar) {
        k().f(dVar);
    }

    @Override // androidx.camera.core.impl.e0
    default Set g(c cVar) {
        return k().g(cVar);
    }

    @Override // androidx.camera.core.impl.e0
    default Config$OptionPriority h(c cVar) {
        return k().h(cVar);
    }

    @Override // androidx.camera.core.impl.e0
    default Object i(c cVar, Object obj) {
        return k().i(cVar, obj);
    }

    e0 k();
}
