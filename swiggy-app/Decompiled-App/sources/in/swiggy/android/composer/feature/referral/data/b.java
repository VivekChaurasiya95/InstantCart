package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38145a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f38150g;

    public b(String str, String str2, int i2) {
        in.swiggy.android.compose.search.screen.m mVar = new in.swiggy.android.compose.search.screen.m(10);
        this.f38145a = str;
        this.b = str2;
        this.f38146c = i2;
        this.f38147d = null;
        this.f38148e = true;
        this.f38149f = null;
        this.f38150g = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38145a.equals(bVar.f38145a) && this.b.equals(bVar.b) && this.f38146c == bVar.f38146c && Intrinsics.e(this.f38147d, bVar.f38147d) && this.f38148e == bVar.f38148e && Intrinsics.e(this.f38149f, bVar.f38149f) && this.f38150g.equals(bVar.f38150g);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f38146c, defpackage.w.b(this.f38145a.hashCode() * 31, 31, this.b), 31);
        String str = this.f38147d;
        int iC = defpackage.w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38148e);
        String str2 = this.f38149f;
        return this.f38150g.hashCode() + ((iC + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.f38147d;
        boolean z = this.f38148e;
        String str2 = this.f38149f;
        StringBuilder sbW = defpackage.w.w("ContactItemState(name=", this.f38145a, ", number=", this.b, ", id=");
        androidx.compose.ui.unit.a.x(sbW, this.f38146c, ", cta=", str, ", isEnabled=");
        androidx.compose.ui.unit.a.B(sbW, z, ", clickedCta=", str2, ", logClickEvent=");
        return com.swiggy.assure.v1.x0.o(sbW, this.f38150g, ")");
    }
}
