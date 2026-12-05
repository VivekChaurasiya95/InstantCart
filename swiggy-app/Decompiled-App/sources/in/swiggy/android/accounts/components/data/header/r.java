package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f29385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f29386f;

    public r(String str, String str2, int i2, Integer num, Function0 function0) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        this.f29382a = str;
        this.b = str2;
        this.f29383c = "";
        this.f29384d = i2;
        this.f29385e = num;
        this.f29386f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f29382a, rVar.f29382a) && Intrinsics.e(this.b, rVar.b) && this.f29383c.equals(rVar.f29383c) && this.f29384d == rVar.f29384d && Intrinsics.e(this.f29385e, rVar.f29385e) && Intrinsics.e(this.f29386f, rVar.f29386f);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f29384d, defpackage.w.b(defpackage.w.b(this.f29382a.hashCode() * 31, 31, this.b), 961, this.f29383c), 31);
        Integer num = this.f29385e;
        return this.f29386f.hashCode() + ((iB + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SwiggyPayRowUIState(title=", this.f29382a, ", testTag=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.y(sbW, this.f29383c, ", icon=null, iconSize=", this.f29384d, ", iconDrawable=");
        sbW.append(this.f29385e);
        sbW.append(", clickAction=");
        sbW.append(this.f29386f);
        sbW.append(")");
        return sbW.toString();
    }
}
