package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38133a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f38135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38136e;

    public a(String str, String str2, String str3, a1 a1Var) {
        this.f38133a = str;
        this.b = str2;
        this.f38134c = str3;
        this.f38135d = a1Var;
        this.f38136e = ((n) a1Var.b.get(0)).f38253a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f38133a.equals(aVar.f38133a) && this.b.equals(aVar.b) && this.f38134c.equals(aVar.f38134c) && this.f38135d.equals(aVar.f38135d);
    }

    public final int hashCode() {
        return this.f38135d.hashCode() + defpackage.w.b(defpackage.w.b(this.f38133a.hashCode() * 31, 31, this.b), 31, this.f38134c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("BannerDataModel(title=", this.f38133a, ", subtitle=", this.b, ", imageId=");
        sbW.append(this.f38134c);
        sbW.append(", cta=");
        sbW.append(this.f38135d);
        sbW.append(")");
        return sbW.toString();
    }
}
