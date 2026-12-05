package com.google.android.exoplayer2.source;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m1 f18638d = new m1(new l1[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18639a;
    public final ImmutableList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18640c;

    /* JADX WARN: Multi-variable type inference failed */
    public m1(l1... l1VarArr) {
        ImmutableList immutableListK = ImmutableList.k(l1VarArr);
        this.b = immutableListK;
        this.f18639a = l1VarArr.length;
        int i2 = 0;
        while (i2 < immutableListK.size()) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < immutableListK.size(); i4++) {
                if (((l1) immutableListK.get(i2)).equals(immutableListK.get(i4))) {
                    com.google.android.exoplayer2.util.b.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l1 a(int i2) {
        return (l1) this.b.get(i2);
    }

    public final int b(l1 l1Var) {
        int iIndexOf = this.b.indexOf(l1Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1.class == obj.getClass()) {
            m1 m1Var = (m1) obj;
            if (this.f18639a == m1Var.f18639a && this.b.equals(m1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f18640c == 0) {
            this.f18640c = this.b.hashCode();
        }
        return this.f18640c;
    }
}
