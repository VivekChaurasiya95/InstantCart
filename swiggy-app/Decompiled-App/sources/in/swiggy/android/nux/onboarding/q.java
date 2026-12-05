package in.swiggy.android.nux.onboarding;

/* JADX INFO: loaded from: classes.dex */
public final class q extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60891a;
    public final boolean b;

    public q(String str, boolean z) {
        this.f60891a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f60891a.equals(qVar.f60891a) && this.b == qVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + defpackage.w.c(this.f60891a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("LaunchOtpFragmentV3FromPhoneNumberFragmentV3(phoneNumber=", this.f60891a, ", isInternationalNumber=", this.b, ", skipSmsTrigger=true)");
    }
}
