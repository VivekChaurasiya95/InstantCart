package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 {
    public static final u1 b = new u1(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19324a;

    public u1(boolean z) {
        this.f19324a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && u1.class == obj.getClass() && this.f19324a == ((u1) obj).f19324a;
    }

    public final int hashCode() {
        return !this.f19324a ? 1 : 0;
    }
}
