package kotlinx.coroutines.flow;

import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f88061a;
    public final long b;

    public o0(long j2, long j3) {
        this.f88061a = j2;
        this.b = j3;
        if (j2 < 0) {
            kotlinx.io.a.q(defpackage.w.h(j2, "stopTimeout(", " ms) cannot be negative"));
            throw null;
        }
        if (j3 >= 0) {
            return;
        }
        kotlinx.io.a.q(defpackage.w.h(j3, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    @Override // kotlinx.coroutines.flow.m0
    public final g a(kotlinx.coroutines.flow.internal.v vVar) {
        return i.i(new q(i.v(vVar, new StartedWhileSubscribed$command$1(this, null)), new StartedWhileSubscribed$command$2(2, null), 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f88061a == o0Var.f88061a && this.b == o0Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f88061a) * 31);
    }

    public final String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        long j2 = this.f88061a;
        if (j2 > 0) {
            listBuilder.add("stopTimeout=" + j2 + "ms");
        }
        long j3 = this.b;
        if (j3 < Long.MAX_VALUE) {
            listBuilder.add("replayExpiration=" + j3 + "ms");
        }
        return androidx.camera.camera2.internal.l.t(new StringBuilder("SharingStarted.WhileSubscribed("), CollectionsKt.b0(kotlin.collections.z.a(listBuilder), null, null, null, null, 63), ')');
    }
}
