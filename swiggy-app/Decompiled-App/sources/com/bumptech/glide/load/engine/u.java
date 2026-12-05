package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15289a;

    public u(ArrayList arrayList) {
        this.f15289a = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f15289a.iterator();
    }
}
