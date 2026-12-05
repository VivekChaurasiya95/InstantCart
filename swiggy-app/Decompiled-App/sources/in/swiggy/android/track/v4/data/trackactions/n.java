package in.swiggy.android.track.v4.data.trackactions;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66780a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f66783e;

    public n(Integer num, String str, String str2, String str3, Function0 function0) {
        str2.getClass();
        str3.getClass();
        function0.getClass();
        this.f66780a = str;
        this.b = num;
        this.f66781c = str2;
        this.f66782d = str3;
        this.f66783e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f66780a, nVar.f66780a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f66781c, nVar.f66781c) && Intrinsics.e(this.f66782d, nVar.f66782d) && Intrinsics.e(this.f66783e, nVar.f66783e);
    }

    public final int hashCode() {
        String str = this.f66780a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return this.f66783e.hashCode() + w.b(w.b((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.f66781c), 31, this.f66782d);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("FullScreenMessage(imageId=", this.f66780a, ", iconRes=", ", message=", this.b);
        androidx.compose.ui.unit.a.z(sbM, this.f66781c, ", buttonText=", this.f66782d, ", onButtonClick=");
        return x0.o(sbM, this.f66783e, ")");
    }
}
