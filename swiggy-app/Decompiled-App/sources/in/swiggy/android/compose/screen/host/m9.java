package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class m9 implements r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35247a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f35250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f35251f;

    public m9(String str, String str2, boolean z, int i2, List list, Integer num) {
        str.getClass();
        list.getClass();
        this.f35247a = str;
        this.b = str2;
        this.f35248c = z;
        this.f35249d = i2;
        this.f35250e = list;
        this.f35251f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9)) {
            return false;
        }
        m9 m9Var = (m9) obj;
        return Intrinsics.e(this.f35247a, m9Var.f35247a) && Intrinsics.e(this.b, m9Var.b) && this.f35248c == m9Var.f35248c && this.f35249d == m9Var.f35249d && Intrinsics.e(this.f35250e, m9Var.f35250e) && Intrinsics.e(this.f35251f, m9Var.f35251f);
    }

    public final int hashCode() {
        int iHashCode = this.f35247a.hashCode() * 31;
        String str = this.b;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.f35249d, defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f35248c), 31), 31, this.f35250e);
        Integer num = this.f35251f;
        return iD + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ClassicOffer(message=", this.f35247a, ", badgeUrl=", this.b, ", isLocked=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f35248c, ", confettiRequestKey=", this.f35249d, ", emphasizedRanges=");
        sbW.append(this.f35250e);
        sbW.append(", badgeType=");
        sbW.append(this.f35251f);
        sbW.append(")");
        return sbW.toString();
    }
}
