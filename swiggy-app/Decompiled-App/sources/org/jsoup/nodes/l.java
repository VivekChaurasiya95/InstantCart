package org.jsoup.nodes;

import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Elements f90287i;

    public l(org.jsoup.parser.g gVar, b bVar) {
        super(gVar, null, bVar);
        this.f90287i = new Elements();
    }

    @Override // org.jsoup.nodes.i
    /* JADX INFO: renamed from: C */
    public final i clone() {
        return (l) super.clone();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.n
    /* JADX INFO: renamed from: clone */
    public final Object h() {
        return (l) super.clone();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.n
    public final n h() {
        return (l) super.clone();
    }

    @Override // org.jsoup.nodes.n
    public final void w(n nVar) {
        super.w(nVar);
        this.f90287i.remove(nVar);
    }
}
