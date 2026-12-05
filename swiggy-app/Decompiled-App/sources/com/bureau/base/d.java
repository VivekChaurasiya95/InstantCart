package com.bureau.base;

import androidx.camera.core.impl.utils.executor.i;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f15671e;

    public d(Throwable th) {
        this.f15671e = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f15671e.equals(((d) obj).f15671e);
    }

    public final int hashCode() {
        return this.f15671e.hashCode();
    }

    public final String toString() {
        return "Failure(error=" + this.f15671e + ")";
    }
}
