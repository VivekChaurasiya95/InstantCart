package org.jsoup.nodes;

import org.jsoup.helper.ChangeNotifyingArrayList;

/* JADX INFO: loaded from: classes8.dex */
final class Element$NodeList extends ChangeNotifyingArrayList<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f90263a;

    public Element$NodeList(i iVar, int i2) {
        super(i2);
        this.f90263a = iVar;
    }

    @Override // org.jsoup.helper.ChangeNotifyingArrayList
    public final void a() {
        this.f90263a.f90282d = null;
    }
}
