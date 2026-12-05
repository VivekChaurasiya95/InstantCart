package com.payu.threedsbase.data;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25263a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25264c;

    public e(String str, int i2, Object obj) {
        this.f25263a = i2;
        this.b = str;
        this.f25264c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f25263a == eVar.f25263a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f25264c, eVar.f25264c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f25263a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.f25264c;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PayU3DS2Response(status=");
        sb.append(this.f25263a);
        sb.append(", errorMessage=");
        sb.append(this.b);
        sb.append(", result=");
        return l.s(sb, this.f25264c, ')');
    }
}
