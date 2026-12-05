package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29317a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f29321f;

    public f(String str, String str2, Function0 function0, boolean z, int i2, Integer num) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        this.f29317a = str;
        this.b = str2;
        this.f29318c = function0;
        this.f29319d = z;
        this.f29320e = i2;
        this.f29321f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f29317a, fVar.f29317a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f29318c, fVar.f29318c) && this.f29319d == fVar.f29319d && this.f29320e == fVar.f29320e && Intrinsics.e(this.f29321f, fVar.f29321f);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f29320e, defpackage.w.c(androidx.activity.a.e(this.f29318c, defpackage.w.b(this.f29317a.hashCode() * 31, 31, this.b), 31), 961, this.f29319d), 31);
        Integer num = this.f29321f;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ManageAddressesRowUIState(title=", this.f29317a, ", subtitle=", this.b, ", clickAction=");
        sbW.append(this.f29318c);
        sbW.append(", showShareOption=");
        sbW.append(this.f29319d);
        sbW.append(", icon=null, iconSize=");
        sbW.append(this.f29320e);
        sbW.append(", iconDrawable=");
        sbW.append(this.f29321f);
        sbW.append(")");
        return sbW.toString();
    }
}
