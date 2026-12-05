package org.jsoup.select;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c {
    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (((m) this.f90366a.get(i2)).a(iVar, iVar2)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return org.jsoup.internal.b.f(", ", this.f90366a);
    }
}
