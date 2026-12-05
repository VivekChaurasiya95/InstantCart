package com.mixpanel.android.sessionreplay.network;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23715a;
    public final RequestMethod b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f23717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f23718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f23719f;

    public a(String str, RequestMethod requestMethod, byte[] bArr, List list, Map map, Long l2) {
        requestMethod.getClass();
        map.getClass();
        this.f23715a = str;
        this.b = requestMethod;
        this.f23716c = bArr;
        this.f23717d = list;
        this.f23718e = map;
        this.f23719f = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23715a.equals(aVar.f23715a) && this.b == aVar.b && Intrinsics.e(this.f23716c, aVar.f23716c) && Intrinsics.e(this.f23717d, aVar.f23717d) && Intrinsics.e(this.f23718e, aVar.f23718e) && Intrinsics.e(this.f23719f, aVar.f23719f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f23715a.hashCode() * 31)) * 31;
        byte[] bArr = this.f23716c;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        List list = this.f23717d;
        int iD = androidx.activity.a.d(this.f23718e, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        Long l2 = this.f23719f;
        return iD + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.f23716c);
        StringBuilder sb = new StringBuilder("APIRequest(endPoint=");
        sb.append(this.f23715a);
        sb.append(", method=");
        sb.append(this.b);
        sb.append(", requestBody=");
        androidx.activity.a.A(sb, string, ", queryItems=", this.f23717d, ", headers=");
        sb.append(this.f23718e);
        sb.append(", timeout=");
        sb.append(this.f23719f);
        sb.append(")");
        return sb.toString();
    }
}
