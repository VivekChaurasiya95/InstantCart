package kotlin.sequences;

import defpackage.w;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f87529a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87530c;

    public t(Sequence sequence, int i2, int i3) {
        sequence.getClass();
        this.f87529a = sequence;
        this.b = i2;
        this.f87530c = i3;
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i3 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i3, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i3 >= i2) {
            return;
        }
        kotlinx.io.a.q(w.g(i3, i2, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // kotlin.sequences.e
    public final Sequence a(int i2) {
        int i3 = this.f87530c;
        int i4 = this.b;
        return i2 >= i3 - i4 ? h.f87518a : new t(this.f87529a, i4 + i2, i3);
    }

    @Override // kotlin.sequences.e
    public final Sequence b(int i2) {
        int i3 = this.f87530c;
        int i4 = this.b;
        return i2 >= i3 - i4 ? this : new t(this.f87529a, i4, i2 + i4);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.d(this);
    }
}
