package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82703a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DoTextInfoV2 f82706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f82707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f82708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f82710i;

    public c(DoTextInfoV2 doTextInfoV2, String str, String str2, boolean z, DoTextInfoV2 doTextInfoV3, Integer num, Integer num2, String str3) {
        str.getClass();
        this.f82703a = doTextInfoV2;
        this.b = str;
        this.f82704c = str2;
        this.f82705d = z;
        this.f82706e = doTextInfoV3;
        this.f82707f = num;
        this.f82708g = num2;
        this.f82709h = str3;
        this.f82710i = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f82703a.equals(cVar.f82703a) && Intrinsics.e(this.b, cVar.b) && this.f82704c.equals(cVar.f82704c) && this.f82705d == cVar.f82705d && this.f82706e.equals(cVar.f82706e) && Intrinsics.e(this.f82707f, cVar.f82707f) && Intrinsics.e(this.f82708g, cVar.f82708g) && Intrinsics.e(this.f82709h, cVar.f82709h) && this.f82710i == cVar.f82710i;
    }

    public final int hashCode() {
        int iA = n0.a(this.f82706e, w.c(w.b(w.b(this.f82703a.hashCode() * 31, 31, this.b), 31, this.f82704c), 31, this.f82705d), 31);
        Integer num = this.f82707f;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f82708g;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f82709h;
        return Integer.hashCode(this.f82710i) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        boolean z = this.f82705d;
        int i2 = this.f82710i;
        StringBuilder sb = new StringBuilder("InventoryDetails(title=");
        sb.append(this.f82703a);
        sb.append(", displayFee=");
        sb.append(this.b);
        sb.append(", strikeThroughFee=");
        androidx.compose.ui.unit.a.A(sb, this.f82704c, ", isSoldOut=", z, ", soldOutText=");
        sb.append(this.f82706e);
        sb.append(", min=");
        sb.append(this.f82707f);
        sb.append(", max=");
        a1.y(this.f82708g, ", discountText=", this.f82709h, ", initialValue=", sb);
        return l.r(sb, i2, ")");
    }
}
