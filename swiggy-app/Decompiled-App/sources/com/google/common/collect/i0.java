package com.google.common.collect;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends n0 {
    @Override // com.google.common.collect.n0
    public final ImmutableMap a() {
        int i2 = this.b;
        if (i2 == 0) {
            return RegularImmutableBiMap.f22980k;
        }
        Map.Entry[] entryArr = this.f23065a;
        boolean z = true;
        if (i2 == 1) {
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            return new SingletonImmutableBiMap(entry.getKey(), entry.getValue());
        }
        RegularImmutableBiMap regularImmutableBiMap = RegularImmutableBiMap.f22980k;
        com.google.android.gms.dynamite.f.P(i2, entryArr.length);
        int iP = in.swiggy.android.feature.logout.a.p(i2);
        int i3 = iP - 1;
        ImmutableMapEntry[] immutableMapEntryArr = new ImmutableMapEntry[iP];
        ImmutableMapEntry[] immutableMapEntryArr2 = new ImmutableMapEntry[iP];
        Map.Entry[] entryArr2 = i2 == entryArr.length ? entryArr : new ImmutableMapEntry[i2];
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            Map.Entry entry2 = entryArr[i4];
            Objects.requireNonNull(entry2);
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            com.google.android.play.core.appupdate.b.L(key, value);
            int iHashCode = key.hashCode();
            int iHashCode2 = value.hashCode();
            int iJ0 = in.swiggy.android.feature.logout.a.j0(iHashCode) & i3;
            int iJ1 = in.swiggy.android.feature.logout.a.j0(iHashCode2) & i3;
            ImmutableMapEntry immutableMapEntry = immutableMapEntryArr[iJ0];
            boolean z2 = z;
            ImmutableMapEntry immutableMapEntry2 = immutableMapEntryArr2[iJ1];
            try {
                RegularImmutableMap.n(key, value, immutableMapEntry);
                int i6 = 0;
                int i7 = i4;
                ImmutableMapEntry immutableMapEntryB = immutableMapEntry2;
                while (immutableMapEntryB != null) {
                    ImmutableMapEntry[] immutableMapEntryArr3 = immutableMapEntryArr;
                    if (value.equals(immutableMapEntryB.b)) {
                        throw ImmutableMap.b(entry2, "value", immutableMapEntryB);
                    }
                    int i8 = i6 + 1;
                    ImmutableMapEntry[] immutableMapEntryArr4 = immutableMapEntryArr2;
                    if (i8 > 8) {
                        throw new RegularImmutableMap.BucketOverflowException();
                    }
                    immutableMapEntryB = immutableMapEntryB.b();
                    immutableMapEntryArr2 = immutableMapEntryArr4;
                    i6 = i8;
                    immutableMapEntryArr = immutableMapEntryArr3;
                }
                ImmutableMapEntry[] immutableMapEntryArr5 = immutableMapEntryArr;
                ImmutableMapEntry[] immutableMapEntryArr6 = immutableMapEntryArr2;
                ImmutableMapEntry immutableMapEntryR = (immutableMapEntry2 == null && immutableMapEntry == null) ? RegularImmutableMap.r(entry2, key, value) : new ImmutableMapEntry.NonTerminalImmutableBiMapEntry(key, value, immutableMapEntry, immutableMapEntry2);
                immutableMapEntryArr5[iJ0] = immutableMapEntryR;
                immutableMapEntryArr6[iJ1] = immutableMapEntryR;
                entryArr2[i7] = immutableMapEntryR;
                i5 += iHashCode ^ iHashCode2;
                i4 = i7 + 1;
                z = z2;
                immutableMapEntryArr2 = immutableMapEntryArr6;
                immutableMapEntryArr = immutableMapEntryArr5;
            } catch (RegularImmutableMap.BucketOverflowException unused) {
                HashMap map = new HashMap(in.swiggy.android.instamart_widgets.di.a.j(i2));
                HashMap map2 = new HashMap(in.swiggy.android.instamart_widgets.di.a.j(i2));
                for (int i9 = 0; i9 < i2; i9++) {
                    Map.Entry entry3 = entryArr[i9];
                    Objects.requireNonNull(entry3);
                    ImmutableMap immutableMap = RegularImmutableMap.f22993h;
                    ImmutableMapEntry immutableMapEntryR2 = RegularImmutableMap.r(entry3, entry3.getKey(), entry3.getValue());
                    entryArr[i9] = immutableMapEntryR2;
                    Object objPutIfAbsent = map.putIfAbsent(immutableMapEntryR2.getKey(), immutableMapEntryR2.getValue());
                    if (objPutIfAbsent != null) {
                        throw ImmutableMap.b(immutableMapEntryR2.getKey() + "=" + objPutIfAbsent, PayU3DS2Constants.KEY, entryArr[i9]);
                    }
                    Object objPutIfAbsent2 = map2.putIfAbsent(immutableMapEntryR2.getValue(), immutableMapEntryR2.getKey());
                    if (objPutIfAbsent2 != null) {
                        throw ImmutableMap.b(objPutIfAbsent2 + "=" + immutableMapEntryR2.getValue(), "value", entryArr[i9]);
                    }
                }
                return new JdkBackedImmutableBiMap(ImmutableList.i(i2, entryArr), map, map2);
            }
        }
        return new RegularImmutableBiMap(immutableMapEntryArr, immutableMapEntryArr2, entryArr2, i3, i5);
    }
}
