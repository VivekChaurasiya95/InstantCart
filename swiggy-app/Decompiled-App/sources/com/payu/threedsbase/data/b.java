package com.payu.threedsbase.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25251a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25253d;

    public b(String str, String str2, String str3, String str4) {
        this.f25251a = str;
        this.b = str2;
        this.f25252c = str3;
        this.f25253d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f25251a.equals(bVar.f25251a) && this.b.equals(bVar.b) && this.f25252c.equals(bVar.f25252c) && this.f25253d.equals(bVar.f25253d);
    }

    public final int hashCode() {
        return this.f25253d.hashCode() + w.b(w.b(this.f25251a.hashCode() * 31, 31, this.b), 31, this.f25252c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChallengeParameter(acsSignedContent=");
        sb.append(this.f25251a);
        sb.append(", acsRefNumber=");
        sb.append(this.b);
        sb.append(", acsTransactionID=");
        sb.append(this.f25252c);
        sb.append(", threeDSServerTransactionID=");
        return l.t(sb, this.f25253d, ')');
    }
}
