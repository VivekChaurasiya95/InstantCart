package org.jetbrains.compose.resources;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f90136a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThemeQualifier f90137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DensityQualifier f90138d;

    public l(h hVar, j jVar, ThemeQualifier themeQualifier, DensityQualifier densityQualifier) {
        themeQualifier.getClass();
        densityQualifier.getClass();
        this.f90136a = hVar;
        this.b = jVar;
        this.f90137c = themeQualifier;
        this.f90138d = densityQualifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f90136a.equals(lVar.f90136a) && this.b.equals(lVar.b) && this.f90137c == lVar.f90137c && this.f90138d == lVar.f90138d;
    }

    public final int hashCode() {
        return this.f90138d.hashCode() + ((this.f90137c.hashCode() + w.b(this.f90136a.f90133a.hashCode() * 31, 31, this.b.f90134a)) * 31);
    }
}
