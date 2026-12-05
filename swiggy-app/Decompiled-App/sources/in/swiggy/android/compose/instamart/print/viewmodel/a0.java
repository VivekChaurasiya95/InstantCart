package in.swiggy.android.compose.instamart.print.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrintPreviewDialogState$Kind f33657a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33661f;

    public a0(PrintPreviewDialogState$Kind printPreviewDialogState$Kind, String str, String str2, String str3, String str4, String str5) {
        printPreviewDialogState$Kind.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f33657a = printPreviewDialogState$Kind;
        this.b = str;
        this.f33658c = str2;
        this.f33659d = str3;
        this.f33660e = str4;
        this.f33661f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f33657a == a0Var.f33657a && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f33658c, a0Var.f33658c) && Intrinsics.e(this.f33659d, a0Var.f33659d) && Intrinsics.e(this.f33660e, a0Var.f33660e) && Intrinsics.e(this.f33661f, a0Var.f33661f);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f33657a.hashCode() * 31, 31, this.b), 31, this.f33658c), 31, this.f33659d);
        String str = this.f33660e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33661f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrintPreviewDialogState(kind=");
        sb.append(this.f33657a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", description=");
        androidx.compose.ui.unit.a.z(sb, this.f33658c, ", positiveText=", this.f33659d, ", negativeText=");
        return androidx.camera.camera2.internal.l.w(sb, this.f33660e, ", docId=", this.f33661f, ")");
    }

    public /* synthetic */ a0(PrintPreviewDialogState$Kind printPreviewDialogState$Kind, String str, String str2, String str3, String str4, int i2) {
        this(printPreviewDialogState$Kind, str, str2, str3, (i2 & 16) != 0 ? null : str4, (String) null);
    }
}
