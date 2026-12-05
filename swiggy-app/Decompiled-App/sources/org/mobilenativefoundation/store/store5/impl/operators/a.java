package org.mobilenativefoundation.store.store5.impl.operators;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f90617a;

    public a(Object obj) {
        this.f90617a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f90617a, ((a) obj).f90617a);
    }

    public final int hashCode() {
        Object obj = this.f90617a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return l.m(this.f90617a, "Left(value=", ")");
    }
}
