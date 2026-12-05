package in.swiggy.dls.componentkit.nuggets.logocard;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.nuggets.a f81240a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f81241c;

    public b(in.swiggy.dls.componentkit.nuggets.a aVar, String str, a aVar2) {
        this.f81240a = aVar;
        this.b = str;
        this.f81241c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81240a.equals(bVar.f81240a) && Intrinsics.e(this.b, bVar.b) && this.f81241c.equals(bVar.f81241c);
    }

    public final int hashCode() {
        int iHashCode = this.f81240a.f81204a.hashCode() * 31;
        String str = this.b;
        return this.f81241c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LogoChicletCardDataModel(imageType=" + this.f81240a + ", oneLabel=" + this.b + ", offerData=" + this.f81241c + ")";
    }
}
