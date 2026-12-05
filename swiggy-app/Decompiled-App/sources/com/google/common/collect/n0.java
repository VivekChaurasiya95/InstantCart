package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry[] f23065a;
    public int b = 0;

    public n0(int i2) {
        this.f23065a = new Map.Entry[i2];
    }

    public ImmutableMap a() {
        int i2 = this.b;
        if (i2 == 0) {
            return RegularImmutableMap.f22993h;
        }
        Map.Entry[] entryArr = this.f23065a;
        if (i2 != 1) {
            return RegularImmutableMap.o(i2, entryArr);
        }
        Map.Entry entry = entryArr[0];
        Objects.requireNonNull(entry);
        return ImmutableBiMap.o(entry.getKey(), entry.getValue());
    }

    public void b(Object obj, Object obj2) {
        int i2 = this.b + 1;
        Map.Entry[] entryArr = this.f23065a;
        if (i2 > entryArr.length) {
            this.f23065a = (Map.Entry[]) Arrays.copyOf(entryArr, in.swiggy.android.network.interceptors.v.l(entryArr.length, i2));
        }
        ImmutableMapEntry immutableMapEntry = new ImmutableMapEntry(obj, obj2);
        Map.Entry[] entryArr2 = this.f23065a;
        int i3 = this.b;
        this.b = i3 + 1;
        entryArr2[i3] = immutableMapEntry;
    }
}
