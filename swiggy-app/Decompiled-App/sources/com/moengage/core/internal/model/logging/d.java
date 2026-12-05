package com.moengage.core.internal.model.logging;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24349a;
    public final String b;

    public d(String str, String str2) {
        this.f24349a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f24349a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f24349a.equals(dVar.f24349a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f24349a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogData(key=");
        sb.append(this.f24349a);
        sb.append(", value=");
        return l.t(sb, this.b, ')');
    }
}
