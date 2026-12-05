package in.swiggy.android.accounts.components.data.header;

import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29372a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f29374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y2 f29379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y2 f29380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f29381k;

    public q(String str, String str2, String str3, u uVar, Function0 function0, int i2, boolean z, boolean z2, h1 h1Var, h1 h1Var2, List list) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        h1Var.getClass();
        h1Var2.getClass();
        list.getClass();
        this.f29372a = str;
        this.b = str2;
        this.f29373c = str3;
        this.f29374d = uVar;
        this.f29375e = function0;
        this.f29376f = i2;
        this.f29377g = z;
        this.f29378h = z2;
        this.f29379i = h1Var;
        this.f29380j = h1Var2;
        this.f29381k = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f29372a, qVar.f29372a) && Intrinsics.e(this.b, qVar.b) && Intrinsics.e(this.f29373c, qVar.f29373c) && this.f29374d.equals(qVar.f29374d) && Intrinsics.e(this.f29375e, qVar.f29375e) && this.f29376f == qVar.f29376f && this.f29377g == qVar.f29377g && this.f29378h == qVar.f29378h && Intrinsics.e(this.f29379i, qVar.f29379i) && Intrinsics.e(this.f29380j, qVar.f29380j) && Intrinsics.e(this.f29381k, qVar.f29381k);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f29372a.hashCode() * 31, 31, this.b);
        String str = this.f29373c;
        return this.f29381k.hashCode() + ((this.f29380j.hashCode() + ((this.f29379i.hashCode() + defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f29376f, androidx.activity.a.e(this.f29375e, (this.f29374d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31), 31, this.f29377g), 31, this.f29378h)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SuperV3RowUIState(title=", this.f29372a, ", subTitle=", this.b, ", superType=");
        sbW.append(this.f29373c);
        sbW.append(", tag=");
        sbW.append(this.f29374d);
        sbW.append(", clickAction=");
        sbW.append(this.f29375e);
        sbW.append(", oneIcon=");
        sbW.append(this.f29376f);
        sbW.append(", unboxingUiPresent=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29377g, ", dropDown=", this.f29378h, ", expanded=");
        sbW.append(this.f29379i);
        sbW.append(", showDivider=");
        sbW.append(this.f29380j);
        sbW.append(", dropDownItems=");
        return a1.m(sbW, this.f29381k, ")");
    }
}
