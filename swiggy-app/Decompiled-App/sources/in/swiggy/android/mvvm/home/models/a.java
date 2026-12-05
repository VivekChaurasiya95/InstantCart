package in.swiggy.android.mvvm.home.models;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57594a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f57595c;

    public a(int i2, double d2, double d3) {
        this.f57594a = i2;
        this.b = d2;
        this.f57595c = d3;
    }

    public final int a() {
        return this.f57594a;
    }

    public final double b() {
        return this.b;
    }

    public final double c() {
        return this.f57595c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f57594a == aVar.f57594a && Double.compare(this.b, aVar.b) == 0 && Double.compare(this.f57595c, aVar.f57595c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f57595c) + a1.b(this.b, Integer.hashCode(this.f57594a) * 31, 31);
    }

    public final String toString() {
        return "BlockedUser(blockedCode=" + this.f57594a + ", latitude=" + this.b + ", longitude=" + this.f57595c + ")";
    }
}
