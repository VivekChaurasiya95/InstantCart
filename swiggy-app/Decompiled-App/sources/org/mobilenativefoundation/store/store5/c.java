package org.mobilenativefoundation.store.store5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f90508a;

    public c(Throwable th) {
        th.getClass();
        this.f90508a = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f90508a, ((c) obj).f90508a);
    }

    public final int hashCode() {
        return this.f90508a.hashCode();
    }

    public final String toString() {
        return "Exception(error=" + this.f90508a + ")";
    }
}
