package in.swiggy.android.analytics.gtm;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30007a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30010e;

    public a(String str, String str2, String str3, String str4, long j2) {
        this.f30007a = str;
        this.b = str2;
        this.f30008c = str3;
        this.f30009d = j2;
        this.f30010e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30007a.equals(aVar.f30007a) && this.b.equals(aVar.b) && this.f30008c.equals(aVar.f30008c) && this.f30009d == aVar.f30009d && this.f30010e.equals(aVar.f30010e);
    }

    public final int hashCode() {
        return this.f30010e.hashCode() + l.c(w.b(w.b(this.f30007a.hashCode() * 31, 31, this.b), 31, this.f30008c), 31, this.f30009d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AnalyticsFlattenedData(screenName=", this.f30007a, ", objectName=", this.b, ", objectValue=");
        k.r(this.f30009d, this.f30008c, ", position=", sbW);
        return w.p(sbW, ", context=", this.f30010e, ")");
    }
}
