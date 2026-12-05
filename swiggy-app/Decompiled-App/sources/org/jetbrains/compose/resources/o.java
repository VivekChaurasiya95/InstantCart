package org.jetbrains.compose.resources;

import defpackage.w;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f90140a;
    public final String b;

    public o(EmptySet emptySet, String str) {
        emptySet.getClass();
        this.f90140a = emptySet;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f90140a, oVar.f90140a) && this.b.equals(oVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(-1L) + androidx.camera.camera2.internal.l.c(w.b(this.f90140a.hashCode() * 31, 31, this.b), 31, -1L);
    }

    public final String toString() {
        return "ResourceItem(qualifiers=" + this.f90140a + ", path=" + this.b + ", offset=-1, size=-1)";
    }
}
