package com.payu.threedsbase.data;

import com.payu.threedsbase.enums.DeviceSeverity;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25261a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceSeverity f25262c;

    public d(String str, String str2, DeviceSeverity deviceSeverity) {
        this.f25261a = str;
        this.b = str2;
        this.f25262c = deviceSeverity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f25261a.equals(dVar.f25261a) && this.b.equals(dVar.b) && this.f25262c == dVar.f25262c;
    }

    public final int hashCode() {
        int iB = w.b(this.f25261a.hashCode() * 31, 31, this.b);
        DeviceSeverity deviceSeverity = this.f25262c;
        return iB + (deviceSeverity == null ? 0 : deviceSeverity.hashCode());
    }

    public final String toString() {
        return "PayU3DS2DeviceWarning(id=" + this.f25261a + ", message=" + this.b + ", severity=" + this.f25262c + ')';
    }
}
