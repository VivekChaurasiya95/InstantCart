package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class EmptyImmutableSetMultimap extends ImmutableSetMultimap<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EmptyImmutableSetMultimap f22931d = new EmptyImmutableSetMultimap(RegularImmutableMap.f22993h, 0);
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f22931d;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.e1
    public final Map b() {
        return this.map;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: d */
    public final ImmutableMap b() {
        return this.map;
    }
}
