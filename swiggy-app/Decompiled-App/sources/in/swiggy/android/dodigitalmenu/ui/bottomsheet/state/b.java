package in.swiggy.android.dodigitalmenu.ui.bottomsheet.state;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import defpackage.w;
import in.swiggy.android.dochatbot.viewmodels.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46111a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f46114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f46115f;

    public b(String str, String str2, String str3, String str4, Function0 function0, int i2) {
        long jC = i0.c(4278216125L);
        function0 = (i2 & 128) != 0 ? new f(8) : function0;
        str.getClass();
        this.f46111a = str;
        this.b = str2;
        this.f46112c = str3;
        this.f46113d = str4;
        this.f46114e = jC;
        this.f46115f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46111a, bVar.f46111a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f46112c, bVar.f46112c) && Intrinsics.e(this.f46113d, bVar.f46113d) && a0.d(this.f46114e, bVar.f46114e) && Intrinsics.e(this.f46115f, bVar.f46115f);
    }

    public final int hashCode() {
        int iHashCode = this.f46111a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f46112c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f46113d;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        int i2 = a0.f7016l;
        u uVar = v.b;
        return this.f46115f.hashCode() + l.c(iHashCode4, 29791, this.f46114e);
    }

    public final String toString() {
        String strJ = a0.j(this.f46114e);
        StringBuilder sbW = w.w("ShowTablePinState(tablePin=", this.f46111a, ", title=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f46112c, ", buttonText=", this.f46113d, ", buttonBackgroundColor=");
        sbW.append(strJ);
        sbW.append(", pinTextColor=null, iconColor=null, onDismiss=");
        sbW.append(this.f46115f);
        sbW.append(")");
        return sbW.toString();
    }
}
