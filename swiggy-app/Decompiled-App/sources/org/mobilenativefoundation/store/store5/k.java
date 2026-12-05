package org.mobilenativefoundation.store.store5;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f90621a;

    public k(o oVar) {
        this.f90621a = oVar;
    }

    @Override // org.mobilenativefoundation.store.store5.m
    public final p a() {
        return this.f90621a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f90621a.equals(((k) obj).f90621a);
    }

    public final int hashCode() {
        return this.f90621a.hashCode();
    }

    public final String toString() {
        return "Loading(origin=" + this.f90621a + ")";
    }
}
