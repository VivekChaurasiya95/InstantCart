package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public class n extends i implements SortedMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SortedSet f23063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Multimaps$CustomListMultimap f23064f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Multimaps$CustomListMultimap multimaps$CustomListMultimap, SortedMap sortedMap) {
        super(multimaps$CustomListMultimap, sortedMap);
        this.f23064f = multimaps$CustomListMultimap;
    }

    public SortedSet b() {
        return new o(this.f23064f, d());
    }

    @Override // com.google.common.collect.i, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f23063e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f23063e = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f23048c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new n(this.f23064f, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new n(this.f23064f, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new n(this.f23064f, d().tailMap(obj));
    }
}
