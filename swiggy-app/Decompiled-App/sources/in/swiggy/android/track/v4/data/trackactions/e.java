package in.swiggy.android.track.v4.data.trackactions;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66715a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f66721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f66722i;

    public e(String str, String str2, String str3, String str4, boolean z, boolean z2, List list, Function0 function0, Function0 function1) {
        str.getClass();
        str4.getClass();
        list.getClass();
        this.f66715a = str;
        this.b = str2;
        this.f66716c = str3;
        this.f66717d = str4;
        this.f66718e = z;
        this.f66719f = z2;
        this.f66720g = list;
        this.f66721h = function0;
        this.f66722i = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66715a, eVar.f66715a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f66716c, eVar.f66716c) && Intrinsics.e(this.f66717d, eVar.f66717d) && this.f66718e == eVar.f66718e && this.f66719f == eVar.f66719f && Intrinsics.e(this.f66720g, eVar.f66720g) && Intrinsics.e(this.f66721h, eVar.f66721h) && Intrinsics.e(this.f66722i, eVar.f66722i);
    }

    public final int hashCode() {
        int iHashCode = this.f66715a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66716c;
        int iD = androidx.camera.camera2.internal.l.d(w.c(w.c(w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f66717d), 31, this.f66718e), 31, this.f66719f), 31, this.f66720g);
        Function0 function0 = this.f66721h;
        int iHashCode3 = (iD + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f66722i;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstructionChipUIState(id=", this.f66715a, ", activeImageId=", this.b, ", inactiveImageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f66716c, ", label=", this.f66717d, ", isSelected=");
        com.airbnb.lottie.compose.a.A(sbW, this.f66718e, ", isEnabled=", this.f66719f, ", incompatibleIds=");
        sbW.append(this.f66720g);
        sbW.append(", onClick=");
        sbW.append(this.f66721h);
        sbW.append(", onClickAnalytics=");
        return x0.o(sbW, this.f66722i, ")");
    }
}
