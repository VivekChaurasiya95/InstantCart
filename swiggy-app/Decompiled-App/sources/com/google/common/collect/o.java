package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public class o extends j implements SortedSet {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Multimaps$CustomListMultimap f23068c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Multimaps$CustomListMultimap multimaps$CustomListMultimap, SortedMap sortedMap) {
        super(multimaps$CustomListMultimap, sortedMap);
        this.f23068c = multimaps$CustomListMultimap;
    }

    public SortedMap a() {
        return (SortedMap) this.f23050a;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new o(this.f23068c, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new o(this.f23068c, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new o(this.f23068c, a().tailMap(obj));
    }
}
