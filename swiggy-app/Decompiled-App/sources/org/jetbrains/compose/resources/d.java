package org.jetbrains.compose.resources;

import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90127a;
    public final Set b;

    public d(String str, Set set) {
        this.f90127a = str;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f90127a.equals(((d) obj).f90127a);
    }

    public final int hashCode() {
        return this.f90127a.hashCode();
    }
}
