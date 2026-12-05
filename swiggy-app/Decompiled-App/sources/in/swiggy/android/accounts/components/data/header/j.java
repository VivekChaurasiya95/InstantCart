package in.swiggy.android.accounts.components.data.header;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29341a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f29343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y2 f29347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y2 f29348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f29349j;

    public j(String str, String str2, Function0 function0, u uVar, int i2, int i3, boolean z, h1 h1Var, h1 h1Var2, List list) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        h1Var.getClass();
        h1Var2.getClass();
        list.getClass();
        this.f29341a = str;
        this.b = str2;
        this.f29342c = function0;
        this.f29343d = uVar;
        this.f29344e = i2;
        this.f29345f = i3;
        this.f29346g = z;
        this.f29347h = h1Var;
        this.f29348i = h1Var2;
        this.f29349j = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f29341a, jVar.f29341a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f29342c, jVar.f29342c) && this.f29343d.equals(jVar.f29343d) && this.f29344e == jVar.f29344e && this.f29345f == jVar.f29345f && this.f29346g == jVar.f29346g && Intrinsics.e(this.f29347h, jVar.f29347h) && Intrinsics.e(this.f29348i, jVar.f29348i) && Intrinsics.e(this.f29349j, jVar.f29349j);
    }

    public final int hashCode() {
        return this.f29349j.hashCode() + ((this.f29348i.hashCode() + ((this.f29347h.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f29345f, androidx.camera.camera2.internal.l.b(this.f29344e, (this.f29343d.hashCode() + androidx.activity.a.e(this.f29342c, defpackage.w.b(this.f29341a.hashCode() * 31, 31, this.b), 31)) * 31, 31), 31), 31, this.f29346g)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("NonSuperV3RowUIState(title=", this.f29341a, ", subtitle=", this.b, ", clickAction=");
        sbW.append(this.f29342c);
        sbW.append(", tag=");
        sbW.append(this.f29343d);
        sbW.append(", expiredBackground=");
        androidx.camera.camera2.internal.l.B(this.f29344e, this.f29345f, ", oneIcon=", ", dropDown=", sbW);
        sbW.append(this.f29346g);
        sbW.append(", expanded=");
        sbW.append(this.f29347h);
        sbW.append(", showDivider=");
        sbW.append(this.f29348i);
        sbW.append(", dropDownItems=");
        sbW.append(this.f29349j);
        sbW.append(")");
        return sbW.toString();
    }
}
