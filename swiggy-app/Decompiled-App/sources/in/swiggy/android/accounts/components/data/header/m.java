package in.swiggy.android.accounts.components.data.header;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29355a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f29356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f29358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f29359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y2 f29360g;

    public m(String str, String str2, u uVar, int i2, List list, Function0 function0, h1 h1Var) {
        str.getClass();
        str2.getClass();
        list.getClass();
        function0.getClass();
        h1Var.getClass();
        this.f29355a = str;
        this.b = str2;
        this.f29356c = uVar;
        this.f29357d = i2;
        this.f29358e = list;
        this.f29359f = function0;
        this.f29360g = h1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f29355a, mVar.f29355a) && Intrinsics.e(this.b, mVar.b) && this.f29356c.equals(mVar.f29356c) && this.f29357d == mVar.f29357d && Intrinsics.e(this.f29358e, mVar.f29358e) && Intrinsics.e(this.f29359f, mVar.f29359f) && Intrinsics.e(this.f29360g, mVar.f29360g);
    }

    public final int hashCode() {
        return this.f29360g.hashCode() + androidx.activity.a.e(this.f29359f, androidx.camera.camera2.internal.l.d(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f29357d, (this.f29356c.hashCode() + defpackage.w.b(this.f29355a.hashCode() * 31, 31, this.b)) * 31, 31), 31, false), 31, this.f29358e), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OneBlackRowUIState(title=", this.f29355a, ", subtitle=", this.b, ", tag=");
        sbW.append(this.f29356c);
        sbW.append(", oneIcon=");
        sbW.append(this.f29357d);
        sbW.append(", dropDown=false, dropDownItem=");
        sbW.append(this.f29358e);
        sbW.append(", clickAction=");
        sbW.append(this.f29359f);
        sbW.append(", expanded=");
        sbW.append(this.f29360g);
        sbW.append(")");
        return sbW.toString();
    }
}
