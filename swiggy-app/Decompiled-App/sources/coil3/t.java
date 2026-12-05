package coil3;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13870a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13873e;

    public t(String str, String str2, String str3, String str4, String str5) {
        this.f13870a = str;
        this.b = str2;
        this.f13871c = str3;
        this.f13872d = str4;
        this.f13873e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && ((t) obj).f13870a.equals(this.f13870a);
    }

    public final int hashCode() {
        return this.f13870a.hashCode();
    }

    public final String toString() {
        return this.f13870a;
    }
}
