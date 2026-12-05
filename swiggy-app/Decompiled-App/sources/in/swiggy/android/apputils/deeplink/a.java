package in.swiggy.android.apputils.deeplink;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30317a;
    public final DeeplinkSource b;

    public a(String str, DeeplinkSource deeplinkSource) {
        str.getClass();
        deeplinkSource.getClass();
        this.f30317a = str;
        this.b = deeplinkSource;
    }

    public final String a() {
        return this.f30317a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30317a, aVar.f30317a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f30317a.hashCode() * 31);
    }

    public final String toString() {
        return "DeeplinkProcessorData(deeplink=" + this.f30317a + ", source=" + this.b + ")";
    }
}
