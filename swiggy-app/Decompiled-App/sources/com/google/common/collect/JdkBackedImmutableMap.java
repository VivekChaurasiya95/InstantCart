package com.google.common.collect;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class JdkBackedImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient HashMap f22971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableList f22972f;

    public JdkBackedImmutableMap(HashMap map, ImmutableList immutableList) {
        this.f22971e = map;
        this.f22972f = immutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableMap n(int i2, Map.Entry[] entryArr) {
        HashMap map = new HashMap(in.swiggy.android.instamart_widgets.di.a.j(i2));
        for (int i3 = 0; i3 < i2; i3++) {
            Map.Entry entry = entryArr[i3];
            Objects.requireNonNull(entry);
            ImmutableMap immutableMap = RegularImmutableMap.f22993h;
            ImmutableMapEntry immutableMapEntryR = RegularImmutableMap.r(entry, entry.getKey(), entry.getValue());
            entryArr[i3] = immutableMapEntryR;
            Object objPut = map.put(immutableMapEntryR.getKey(), entryArr[i3].getValue());
            if (objPut != null) {
                throw ImmutableMap.b(entryArr[i3], PayU3DS2Constants.KEY, entryArr[i3].getKey() + "=" + objPut);
            }
        }
        return new JdkBackedImmutableMap(map, ImmutableList.i(i2, entryArr));
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet d() {
        return new ImmutableMapEntrySet.RegularEntrySet(this, this.f22972f);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet e() {
        return new ImmutableMapKeySet(this);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableCollection f() {
        return new ImmutableMapValues(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        this.f22972f.forEach(new b0(biConsumer, 1));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        return this.f22971e.get(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22972f.size();
    }
}
