package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.l1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface p {
    int a();

    boolean b(int i2, long j2);

    boolean c(int i2, long j2);

    default boolean d(long j2, com.google.android.exoplayer2.source.chunk.e eVar, List list) {
        return false;
    }

    void disable();

    o0 e(int i2);

    int f(int i2);

    void g(float f2);

    Object h();

    default void i() {
    }

    int j(int i2);

    l1 k();

    default void l(boolean z) {
    }

    int length();

    void m();

    int n(long j2, List list);

    int o(o0 o0Var);

    void p(long j2, long j3, long j4, List list, com.google.android.exoplayer2.source.chunk.l[] lVarArr);

    int q();

    o0 r();

    int s();

    default void t() {
    }
}
