package androidx.camera.core.impl;

import android.graphics.Rect;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f1535a = new s();

    com.google.common.util.concurrent.j a(float f2);

    Rect b();

    void c(int i2);

    com.google.common.util.concurrent.j d(boolean z);

    e0 e();

    void f(e0 e0Var);

    void g(k1 k1Var);

    com.google.common.util.concurrent.j h(ArrayList arrayList, int i2, int i3);

    default com.google.common.util.concurrent.j i(int i2, int i3) {
        return androidx.camera.core.impl.utils.futures.k.c(new r());
    }

    com.google.common.util.concurrent.j j(androidx.camera.core.y yVar);

    default void k(androidx.camera.core.s0 s0Var) {
    }

    void l();
}
