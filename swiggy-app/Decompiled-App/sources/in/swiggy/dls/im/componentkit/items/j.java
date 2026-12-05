package in.swiggy.dls.im.componentkit.items;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83852a;
    public final CreativeLottieRepeatMode b;

    public j(int i2, CreativeLottieRepeatMode creativeLottieRepeatMode) {
        creativeLottieRepeatMode.getClass();
        this.f83852a = i2;
        this.b = creativeLottieRepeatMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f83852a == jVar.f83852a && this.b == jVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f83852a) * 31);
    }

    public final String toString() {
        return "CreativeLottieAssetStyle(repeatCount=" + this.f83852a + ", repeatMode=" + this.b + ")";
    }
}
