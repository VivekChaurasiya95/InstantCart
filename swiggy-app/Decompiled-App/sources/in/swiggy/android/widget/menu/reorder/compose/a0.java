package in.swiggy.android.widget.menu.reorder.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f75716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k2 f75719i = new k2(1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l2 f75720j = l2.b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f75721k = "MenuReorderUiItem";

    public a0(String str, String str2, String str3, List list, boolean z, boolean z2) {
        this.f75713c = str;
        this.f75714d = str2;
        this.f75715e = str3;
        this.f75716f = list;
        this.f75717g = z;
        this.f75718h = z2;
    }

    public static a0 n(a0 a0Var, ArrayList arrayList, boolean z, int i2) {
        String str = a0Var.f75713c;
        String str2 = a0Var.f75714d;
        String str3 = a0Var.f75715e;
        if ((i2 & 16) != 0) {
            z = a0Var.f75717g;
        }
        boolean z2 = a0Var.f75718h;
        str.getClass();
        return new a0(str, str2, str3, arrayList, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f75713c, a0Var.f75713c) && Intrinsics.e(this.f75714d, a0Var.f75714d) && Intrinsics.e(this.f75715e, a0Var.f75715e) && Intrinsics.e(this.f75716f, a0Var.f75716f) && this.f75717g == a0Var.f75717g && this.f75718h == a0Var.f75718h;
    }

    public final int hashCode() {
        int iHashCode = this.f75713c.hashCode() * 31;
        String str = this.f75714d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75715e;
        return Boolean.hashCode(this.f75718h) + defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f75716f), 31, this.f75717g);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75721k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75720j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75713c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75719i;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuReorderUiItem(id=", this.f75713c, ", title=", this.f75714d, ", subtitle=");
        androidx.activity.a.A(sbW, this.f75715e, ", items=", this.f75716f, ", useTallCards=");
        return com.appsflyer.internal.k.k(sbW, this.f75717g, ", showTopSeparator=", this.f75718h, ")");
    }
}
