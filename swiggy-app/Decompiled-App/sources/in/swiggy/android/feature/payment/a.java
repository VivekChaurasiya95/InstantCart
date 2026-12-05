package in.swiggy.android.feature.payment;

import com.appsflyer.internal.k;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49689a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f49690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49691d;

    public a(String str, boolean z, boolean z2, boolean z3) {
        this.f49689a = z;
        this.b = str;
        this.f49690c = z2;
        this.f49691d = z3;
    }

    public final boolean a() {
        return this.f49691d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f49689a == aVar.f49689a && this.b.equals(aVar.b) && this.f49690c == aVar.f49690c && this.f49691d == aVar.f49691d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f49691d) + w.c(w.c(w.b(Boolean.hashCode(this.f49689a) * 31, 31, this.b), 31, true), 31, this.f49690c);
    }

    public final String toString() {
        return k.k(com.google.android.gms.internal.mlkit_genai_prompt.a.h("PaymentExtras(launchHalfCard=", ", triggeredFrom=", this.b, this.f49689a, ", fromDeeplink=true, closeAfterTxn="), this.f49690c, ", openInAppUpi=", this.f49691d, ")");
    }
}
