package org.mobilenativefoundation.store.store5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f90507a;

    public b(Object obj) {
        obj.getClass();
        this.f90507a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f90507a, ((b) obj).f90507a);
    }

    public final int hashCode() {
        return this.f90507a.hashCode() * 31;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.m(this.f90507a, "Data(value=", ", origin=null)");
    }
}
