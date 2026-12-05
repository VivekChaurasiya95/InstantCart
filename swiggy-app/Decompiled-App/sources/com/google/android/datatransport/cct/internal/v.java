package com.google.android.datatransport.cct.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16697a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f16698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f16699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f16701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final QosTier f16702g;

    public v(long j2, long j3, o oVar, Integer num, String str, ArrayList arrayList, QosTier qosTier) {
        this.f16697a = j2;
        this.b = j3;
        this.f16698c = oVar;
        this.f16699d = num;
        this.f16700e = str;
        this.f16701f = arrayList;
        this.f16702g = qosTier;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        v vVar = (v) ((f0) obj);
        if (this.f16697a != vVar.f16697a || this.b != vVar.b || !this.f16698c.equals(vVar.f16698c)) {
            return false;
        }
        Integer num = vVar.f16699d;
        Integer num2 = this.f16699d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = vVar.f16700e;
        String str2 = this.f16700e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f16701f.equals(vVar.f16701f)) {
            return false;
        }
        QosTier qosTier = vVar.f16702g;
        QosTier qosTier2 = this.f16702g;
        if (qosTier2 == null) {
            return qosTier == null;
        }
        return qosTier2.equals(qosTier);
    }

    public final int hashCode() {
        long j2 = this.f16697a;
        long j3 = this.b;
        int iHashCode = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003) ^ this.f16698c.hashCode()) * 1000003;
        Integer num = this.f16699d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f16700e;
        int iHashCode3 = (((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f16701f.hashCode()) * 1000003;
        QosTier qosTier = this.f16702g;
        return iHashCode3 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f16697a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.f16698c + ", logSource=" + this.f16699d + ", logSourceName=" + this.f16700e + ", logEvents=" + this.f16701f + ", qosTier=" + this.f16702g + "}";
    }
}
