package org.mobilenativefoundation.store.store5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f90622a;

    public l(p pVar) {
        pVar.getClass();
        this.f90622a = pVar;
    }

    @Override // org.mobilenativefoundation.store.store5.m
    public final p a() {
        return this.f90622a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.f90622a, ((l) obj).f90622a);
    }

    public final int hashCode() {
        return this.f90622a.hashCode();
    }

    public final String toString() {
        return "NoNewData(origin=" + this.f90622a + ")";
    }
}
