package org.mobilenativefoundation.store.store5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f90620a;
    public final p b;

    public j(Throwable th, p pVar) {
        th.getClass();
        this.f90620a = th;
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
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f90620a, jVar.f90620a) && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f90620a.hashCode() * 31);
    }

    public final String toString() {
        return "Exception(error=" + this.f90620a + ", origin=" + this.b + ")";
    }
}
