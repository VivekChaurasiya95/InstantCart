package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.g f17895a;

    public l1(com.google.android.exoplayer2.util.g gVar) {
        this.f17895a = gVar;
    }

    public final boolean a(int i2) {
        return this.f17895a.f19712a.get(i2);
    }

    public final boolean b(int... iArr) {
        for (int i2 : iArr) {
            if (this.f17895a.f19712a.get(i2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            return this.f17895a.equals(((l1) obj).f17895a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17895a.hashCode();
    }
}
