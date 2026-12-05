package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22901a;

    public Present(Object obj) {
        this.f22901a = obj;
    }

    @Override // com.google.common.base.Optional
    public final Object b() {
        return this.f22901a;
    }

    @Override // com.google.common.base.Optional
    public final boolean c() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.f22901a.equals(((Present) obj).f22901a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22901a.hashCode() + 1502476572;
    }

    public final String toString() {
        return androidx.activity.a.o(new StringBuilder("Optional.of("), this.f22901a, ")");
    }
}
