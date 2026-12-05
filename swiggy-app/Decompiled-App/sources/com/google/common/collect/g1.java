package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 extends s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f23040a = NaturalOrdering.f22977a;

    @Override // com.google.common.collect.s1
    public final Map a() {
        return new TreeMap(this.f23040a);
    }
}
