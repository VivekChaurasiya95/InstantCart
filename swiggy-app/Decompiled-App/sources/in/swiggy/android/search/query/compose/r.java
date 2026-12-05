package in.swiggy.android.search.query.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63475a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f63477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f63478e;

    public r(String str, boolean z, boolean z2, long j2, q qVar) {
        str.getClass();
        this.f63475a = str;
        this.b = z;
        this.f63476c = z2;
        this.f63477d = j2;
        this.f63478e = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f63475a, rVar.f63475a) && this.b == rVar.b && this.f63476c == rVar.f63476c && this.f63477d == rVar.f63477d && this.f63478e.equals(rVar.f63478e);
    }

    public final int hashCode() {
        return Integer.hashCode(200) + w.c((this.f63478e.hashCode() + androidx.camera.camera2.internal.l.c(w.c(w.c(this.f63475a.hashCode() * 31, 31, this.b), 31, this.f63476c), 31, this.f63477d)) * 31, 31, true);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("SearchQueryPresentation(query=", this.f63475a, ", isFocused=", this.b, ", clearVisible=");
        sbR.append(this.f63476c);
        sbR.append(", cursorRequestId=");
        sbR.append(this.f63477d);
        sbR.append(", hint=");
        sbR.append(this.f63478e);
        sbR.append(", voiceVisible=true, maxLength=200)");
        return sbR.toString();
    }
}
