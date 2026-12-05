package com.google.android.datatransport.runtime;

import androidx.compose.ui.node.c1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16741a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f16742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f16745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f16746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f16748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f16749j;

    public i(String str, Integer num, l lVar, long j2, long j3, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f16741a = str;
        this.b = num;
        this.f16742c = lVar;
        this.f16743d = j2;
        this.f16744e = j3;
        this.f16745f = map;
        this.f16746g = num2;
        this.f16747h = str2;
        this.f16748i = bArr;
        this.f16749j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f16745f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f16745f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final c1 c() {
        c1 c1Var = new c1();
        String str = this.f16741a;
        if (str == null) {
            com.google.gson.internal.c.s("Null transportName");
            return null;
        }
        c1Var.b = str;
        c1Var.f7779c = this.b;
        c1Var.f7784h = this.f16746g;
        c1Var.f7785i = this.f16747h;
        c1Var.f7786j = this.f16748i;
        c1Var.f7787k = this.f16749j;
        l lVar = this.f16742c;
        if (lVar == null) {
            com.google.gson.internal.c.s("Null encodedPayload");
            return null;
        }
        c1Var.f7780d = lVar;
        c1Var.f7781e = Long.valueOf(this.f16743d);
        c1Var.f7782f = Long.valueOf(this.f16744e);
        c1Var.f7783g = new HashMap(this.f16745f);
        return c1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f16741a.equals(iVar.f16741a)) {
                Integer num = iVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.f16742c.equals(iVar.f16742c) && this.f16743d == iVar.f16743d && this.f16744e == iVar.f16744e && this.f16745f.equals(iVar.f16745f)) {
                        Integer num3 = iVar.f16746g;
                        Integer num4 = this.f16746g;
                        if (num4 != null ? num4.equals(num3) : num3 == null) {
                            String str = iVar.f16747h;
                            String str2 = this.f16747h;
                            if (str2 != null ? str2.equals(str) : str == null) {
                                boolean z = iVar instanceof i;
                                if (Arrays.equals(this.f16748i, z ? iVar.f16748i : iVar.f16748i)) {
                                    if (Arrays.equals(this.f16749j, z ? iVar.f16749j : iVar.f16749j)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f16741a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f16742c.hashCode()) * 1000003;
        long j2 = this.f16743d;
        int i2 = (iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f16744e;
        int iHashCode3 = (((i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ this.f16745f.hashCode()) * 1000003;
        Integer num2 = this.f16746g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f16747h;
        return Arrays.hashCode(this.f16749j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f16748i)) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f16741a + ", code=" + this.b + ", encodedPayload=" + this.f16742c + ", eventMillis=" + this.f16743d + ", uptimeMillis=" + this.f16744e + ", autoMetadata=" + this.f16745f + ", productId=" + this.f16746g + ", pseudonymousId=" + this.f16747h + ", experimentIdsClear=" + Arrays.toString(this.f16748i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f16749j) + "}";
    }
}
