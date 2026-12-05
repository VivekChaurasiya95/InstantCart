package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16689a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f16690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f16692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f16694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g0 f16695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f16696i;

    public u(long j2, Integer num, a0 a0Var, long j3, byte[] bArr, String str, long j4, g0 g0Var, b0 b0Var) {
        this.f16689a = j2;
        this.b = num;
        this.f16690c = a0Var;
        this.f16691d = j3;
        this.f16692e = bArr;
        this.f16693f = str;
        this.f16694g = j4;
        this.f16695h = g0Var;
        this.f16696i = b0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            u uVar = (u) e0Var;
            if (this.f16689a == uVar.f16689a) {
                Integer num = uVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    a0 a0Var = uVar.f16690c;
                    a0 a0Var2 = this.f16690c;
                    if (a0Var2 != null ? a0Var2.equals(a0Var) : a0Var == null) {
                        if (this.f16691d == uVar.f16691d) {
                            if (Arrays.equals(this.f16692e, e0Var instanceof u ? ((u) e0Var).f16692e : uVar.f16692e)) {
                                String str = uVar.f16693f;
                                String str2 = this.f16693f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.f16694g == uVar.f16694g) {
                                        g0 g0Var = uVar.f16695h;
                                        g0 g0Var2 = this.f16695h;
                                        if (g0Var2 != null ? g0Var2.equals(g0Var) : g0Var == null) {
                                            b0 b0Var = uVar.f16696i;
                                            b0 b0Var2 = this.f16696i;
                                            if (b0Var2 != null ? b0Var2.equals(b0Var) : b0Var == null) {
                                                return true;
                                            }
                                        }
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
        long j2 = this.f16689a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i2 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        a0 a0Var = this.f16690c;
        int iHashCode2 = (iHashCode ^ (a0Var == null ? 0 : a0Var.hashCode())) * 1000003;
        long j3 = this.f16691d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f16692e)) * 1000003;
        String str = this.f16693f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j4 = this.f16694g;
        int i3 = (iHashCode4 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        g0 g0Var = this.f16695h;
        int iHashCode5 = (i3 ^ (g0Var == null ? 0 : g0Var.hashCode())) * 1000003;
        b0 b0Var = this.f16696i;
        return iHashCode5 ^ (b0Var != null ? b0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f16689a + ", eventCode=" + this.b + ", complianceData=" + this.f16690c + ", eventUptimeMs=" + this.f16691d + ", sourceExtension=" + Arrays.toString(this.f16692e) + ", sourceExtensionJsonProto3=" + this.f16693f + ", timezoneOffsetSeconds=" + this.f16694g + ", networkConnectionInfo=" + this.f16695h + ", experimentIds=" + this.f16696i + "}";
    }
}
