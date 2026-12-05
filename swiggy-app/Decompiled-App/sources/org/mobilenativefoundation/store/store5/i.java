package org.mobilenativefoundation.store.store5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f90518a;
    public final p b;

    public i(Object obj, p pVar) {
        pVar.getClass();
        this.f90518a = obj;
        this.b = pVar;
    }

    @Override // org.mobilenativefoundation.store.store5.m
    public final p a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f90518a, iVar.f90518a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        Object obj = this.f90518a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "Data(value=" + this.f90518a + ", origin=" + this.b + ")";
    }
}
