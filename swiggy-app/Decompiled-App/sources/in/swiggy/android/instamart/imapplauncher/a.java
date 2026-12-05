package in.swiggy.android.instamart.imapplauncher;

import com.appsflyer.internal.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53949a;
    public final String b;

    public a(boolean z, String str) {
        this.f53949a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f53949a == aVar.f53949a && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f53949a) * 31);
    }

    public final String toString() {
        return k.h("ClickValueAndSource(show=", ", source=", this.b, this.f53949a, ")");
    }
}
