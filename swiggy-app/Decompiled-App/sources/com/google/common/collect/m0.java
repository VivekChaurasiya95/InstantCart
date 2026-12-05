package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends androidx.compose.foundation.lazy.layout.v0 {
    public ImmutableListMultimap J() {
        ImmutableMap singletonImmutableBiMap;
        Set<Map.Entry> setEntrySet = ((LinkedHashMap) this.b).entrySet();
        if (setEntrySet.isEmpty()) {
            return EmptyImmutableListMultimap.f22930d;
        }
        Map.Entry[] entryArr = new Map.Entry[setEntrySet.size()];
        int size = 0;
        int i2 = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            ImmutableList immutableListJ = ImmutableList.j((Collection) entry.getValue());
            if (!immutableListJ.isEmpty()) {
                int i3 = i2 + 1;
                if (i3 > entryArr.length) {
                    entryArr = (Map.Entry[]) Arrays.copyOf(entryArr, in.swiggy.android.network.interceptors.v.l(entryArr.length, i3));
                }
                entryArr[i2] = new ImmutableMapEntry(key, immutableListJ);
                size += immutableListJ.size();
                i2 = i3;
            }
        }
        if (i2 == 0) {
            singletonImmutableBiMap = RegularImmutableMap.f22993h;
        } else if (i2 != 1) {
            singletonImmutableBiMap = RegularImmutableMap.o(i2, entryArr);
        } else {
            Map.Entry entry2 = entryArr[0];
            Objects.requireNonNull(entry2);
            singletonImmutableBiMap = new SingletonImmutableBiMap(entry2.getKey(), entry2.getValue());
        }
        return new ImmutableListMultimap(singletonImmutableBiMap, size);
    }

    public ImmutableSetMultimap K() {
        ImmutableMap singletonImmutableBiMap;
        Set<Map.Entry> setEntrySet = ((LinkedHashMap) this.b).entrySet();
        if (setEntrySet.isEmpty()) {
            return EmptyImmutableSetMultimap.f22931d;
        }
        Map.Entry[] entryArr = new Map.Entry[setEntrySet.size()];
        int size = 0;
        int i2 = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            ImmutableSet immutableSetL = ImmutableSet.l((Collection) entry.getValue());
            if (!immutableSetL.isEmpty()) {
                int i3 = i2 + 1;
                if (i3 > entryArr.length) {
                    entryArr = (Map.Entry[]) Arrays.copyOf(entryArr, in.swiggy.android.network.interceptors.v.l(entryArr.length, i3));
                }
                entryArr[i2] = new ImmutableMapEntry(key, immutableSetL);
                size += immutableSetL.size();
                i2 = i3;
            }
        }
        if (i2 == 0) {
            singletonImmutableBiMap = RegularImmutableMap.f22993h;
        } else if (i2 != 1) {
            singletonImmutableBiMap = RegularImmutableMap.o(i2, entryArr);
        } else {
            Map.Entry entry2 = entryArr[0];
            Objects.requireNonNull(entry2);
            singletonImmutableBiMap = new SingletonImmutableBiMap(entry2.getKey(), entry2.getValue());
        }
        return new ImmutableSetMultimap(singletonImmutableBiMap, size);
    }
}
