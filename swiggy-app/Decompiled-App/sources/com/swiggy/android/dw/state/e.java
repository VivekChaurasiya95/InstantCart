package com.swiggy.android.dw.state;

import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26327a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26328c;

    public e(ArrayList arrayList, boolean z, boolean z2) {
        this.f26327a = arrayList;
        this.b = z;
        this.f26328c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f26327a.equals(eVar.f26327a) && this.b == eVar.b && this.f26328c == eVar.f26328c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f26328c) + w.c(this.f26327a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemeChain(names=");
        sb.append(this.f26327a);
        sb.append(", cycle=");
        sb.append(this.b);
        sb.append(", depthExceeded=");
        return w.q(sb, this.f26328c, ")");
    }
}
