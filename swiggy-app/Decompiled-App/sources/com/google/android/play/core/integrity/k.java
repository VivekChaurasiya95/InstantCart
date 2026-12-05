package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes.dex */
public final class k extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22692a;
    public final Long b;

    public k(String str, Long l2) {
        this.f22692a = str;
        this.b = l2;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long a() {
        return this.b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String b() {
        return this.f22692a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z;
        Long l2;
        if (obj != this) {
            if (obj instanceof IntegrityTokenRequest) {
                IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
                if (!this.f22692a.equals(integrityTokenRequest.b()) || ((l2 = this.b) != null ? !l2.equals(integrityTokenRequest.a()) : integrityTokenRequest.a() != null)) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (!(obj instanceof k)) {
                return z;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f22692a.hashCode() ^ 1000003;
        Long l2 = this.b;
        return ((l2 == null ? 0 : l2.hashCode()) ^ (iHashCode * 1000003)) * 1000003;
    }

    public final String toString() {
        return ("IntegrityTokenRequest{nonce=" + this.f22692a + ", cloudProjectNumber=" + this.b).concat(", network=null").concat("}");
    }
}
