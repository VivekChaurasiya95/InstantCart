package org.jsoup.select;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {
    public a(List list) {
        this.f90366a.addAll(list);
        this.b = this.f90366a.size();
    }

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (!((m) this.f90366a.get(i2)).a(iVar, iVar2)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return org.jsoup.internal.b.f(" ", this.f90366a);
    }

    public a(m... mVarArr) {
        this(Arrays.asList(mVarArr));
    }
}
