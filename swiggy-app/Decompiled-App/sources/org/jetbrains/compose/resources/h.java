package org.jetbrains.compose.resources;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90133a;

    public h(String str) {
        str.getClass();
        this.f90133a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(this.f90133a, ((h) obj).f90133a);
    }

    public final int hashCode() {
        return this.f90133a.hashCode();
    }

    public final String toString() {
        return w.D("LanguageQualifier(language='", this.f90133a, "')");
    }
}
