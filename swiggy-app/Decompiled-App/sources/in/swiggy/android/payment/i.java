package in.swiggy.android.payment;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61755a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61756c;

    public i(boolean z, String str, String str2) {
        this.f61755a = z;
        this.b = str;
        this.f61756c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f61755a == iVar.f61755a && this.b.equals(iVar.b) && this.f61756c.equals(iVar.f61756c);
    }

    public final int hashCode() {
        return this.f61756c.hashCode() + w.b(Boolean.hashCode(this.f61755a) * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("WalletMetadata(isLimitless=", ", corporateEmail=", this.b, this.f61755a, ", partnerId="), this.f61756c, ")");
    }
}
