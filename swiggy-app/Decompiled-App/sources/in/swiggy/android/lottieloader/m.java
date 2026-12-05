package in.swiggy.android.lottieloader;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55624a;
    public final int b;

    public m(int i2, int i3) {
        this.f55624a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f55624a == mVar.f55624a && this.b == mVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f55624a) * 31);
    }

    public final String toString() {
        return w.l("LottieRepeatProperties(repeatCount=", ", repeatMode=", this.f55624a, this.b, ")");
    }
}
