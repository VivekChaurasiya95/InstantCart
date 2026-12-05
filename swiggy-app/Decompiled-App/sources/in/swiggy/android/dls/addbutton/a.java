package in.swiggy.android.dls.addbutton;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f43939a;
    public final Integer b;

    public a(b bVar, Integer num) {
        this.f43939a = bVar;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f43939a.equals(aVar.f43939a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(1, Integer.hashCode(this.f43939a.f43940a) * 31, 31);
        Integer num = this.b;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "AddButtonLottieData(dataType=" + this.f43939a + ", quantityValue=1, backgroundColor=" + this.b + ")";
    }
}
