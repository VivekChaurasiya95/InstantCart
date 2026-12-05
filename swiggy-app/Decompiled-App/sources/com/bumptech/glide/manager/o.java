package com.bumptech.glide.manager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15512a;

    public o(q qVar) {
        this.f15512a = qVar;
    }

    @Override // com.bumptech.glide.manager.b
    public final void a(boolean z) {
        ArrayList arrayList;
        com.bumptech.glide.util.n.a();
        synchronized (this.f15512a) {
            arrayList = new ArrayList((HashSet) this.f15512a.f15518d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(z);
        }
    }
}
