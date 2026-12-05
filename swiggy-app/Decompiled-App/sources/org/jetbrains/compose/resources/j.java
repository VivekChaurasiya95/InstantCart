package org.jetbrains.compose.resources;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90134a;

    public j(String str) {
        str.getClass();
        this.f90134a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(this.f90134a, ((j) obj).f90134a);
    }

    public final int hashCode() {
        return this.f90134a.hashCode();
    }

    public final String toString() {
        return w.D("RegionQualifier(region='", this.f90134a, "')");
    }
}
