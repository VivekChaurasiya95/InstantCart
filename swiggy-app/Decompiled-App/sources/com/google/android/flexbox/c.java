package com.google.android.flexbox;

import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19984a;
    public int b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        int i2 = this.b;
        int i3 = cVar.b;
        return i2 != i3 ? i2 - i3 : this.f19984a - cVar.f19984a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Order{order=");
        sb.append(this.b);
        sb.append(", index=");
        return w.o(sb, this.f19984a, '}');
    }
}
