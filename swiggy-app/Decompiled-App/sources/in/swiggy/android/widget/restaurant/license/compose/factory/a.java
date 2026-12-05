package in.swiggy.android.widget.restaurant.license.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77313a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77314c;

    public a(String str, boolean z, String str2) {
        this.f77313a = str;
        this.b = z;
        this.f77314c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f77313a.equals(aVar.f77313a) && this.b == aVar.b && this.f77314c.equals(aVar.f77314c);
    }

    public final int hashCode() {
        return this.f77314c.hashCode() + w.c(this.f77313a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(com.airbnb.lottie.compose.a.r("MenuReportIssueConfig(webViewUrl=", this.f77313a, ", showReportIssue=", this.b, ", reportIssueText="), this.f77314c, ")");
    }
}
