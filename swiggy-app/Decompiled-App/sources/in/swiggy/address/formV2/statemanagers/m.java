package in.swiggy.address.formV2.statemanagers;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28054a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28055c;

    public m(String str, String str2, String str3) {
        this.f28054a = str;
        this.b = str2;
        this.f28055c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f28054a.equals(mVar.f28054a) && this.b.equals(mVar.b) && this.f28055c.equals(mVar.f28055c);
    }

    public final int hashCode() {
        return this.f28055c.hashCode() + w.b(this.f28054a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(w.w("InitialAddressValue(addressLine1=", this.f28054a, ", addressLine2=", this.b, ", saveAs="), this.f28055c, ")");
    }
}
