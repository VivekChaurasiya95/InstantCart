package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.l1;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.exoplayer2.extractor.mp3.d f19287c = new com.google.android.exoplayer2.extractor.mp3.d(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f19288a;
    public final ImmutableList b;

    public t(l1 l1Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= l1Var.f18629a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f19288a = l1Var;
        this.b = ImmutableList.j(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f19288a.equals(tVar.f19288a) && this.b.equals(tVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.f19288a.hashCode();
    }

    public t(l1 l1Var) {
        this.f19288a = l1Var;
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < l1Var.f18629a) {
            Integer numValueOf = Integer.valueOf(i2);
            int i4 = i3 + 1;
            if (objArrCopyOf.length < i4) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i4));
            }
            objArrCopyOf[i3] = numValueOf;
            i2++;
            i3 = i4;
        }
        this.b = ImmutableList.i(i3, objArrCopyOf);
    }
}
