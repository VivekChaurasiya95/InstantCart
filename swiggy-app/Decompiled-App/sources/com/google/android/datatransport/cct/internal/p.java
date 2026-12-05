package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
public final class p extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f16677a;
    public final ComplianceData$ProductIdOrigin b;

    public p(s sVar, ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin) {
        this.f16677a = sVar;
        this.b = complianceData$ProductIdOrigin;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            d0 d0Var = this.f16677a;
            if (d0Var != null ? d0Var.equals(((p) a0Var).f16677a) : ((p) a0Var).f16677a == null) {
                ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.b;
                if (complianceData$ProductIdOrigin != null ? complianceData$ProductIdOrigin.equals(((p) a0Var).b) : ((p) a0Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        d0 d0Var = this.f16677a;
        int iHashCode = ((d0Var == null ? 0 : d0Var.hashCode()) ^ 1000003) * 1000003;
        ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin = this.b;
        return iHashCode ^ (complianceData$ProductIdOrigin != null ? complianceData$ProductIdOrigin.hashCode() : 0);
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f16677a + ", productIdOrigin=" + this.b + "}";
    }
}
