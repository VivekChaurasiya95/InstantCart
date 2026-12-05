package com.bumptech.glide.load.model;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15379a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.data.d f15380c;

    public u(com.bumptech.glide.load.d dVar, List list, com.bumptech.glide.load.data.d dVar2) {
        com.bumptech.glide.e.h(dVar, "Argument must not be null");
        this.f15379a = dVar;
        com.bumptech.glide.e.h(list, "Argument must not be null");
        this.b = list;
        com.bumptech.glide.e.h(dVar2, "Argument must not be null");
        this.f15380c = dVar2;
    }

    public u(com.bumptech.glide.load.d dVar, com.bumptech.glide.load.data.d dVar2) {
        this(dVar, Collections.EMPTY_LIST, dVar2);
    }
}
