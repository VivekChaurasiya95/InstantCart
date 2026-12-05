package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsKeyboardType f44416a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f44419e;

    public /* synthetic */ p(DlsKeyboardType dlsKeyboardType, k kVar, int i2) {
        this((i2 & 1) != 0 ? DlsKeyboardType.Default : dlsKeyboardType, (i2 & 2) != 0 ? 0 : 3, (i2 & 4) != 0 ? 1 : 7, 1, (i2 & 16) != 0 ? null : kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f44416a == pVar.f44416a && this.b == pVar.b && this.f44417c == pVar.f44417c && this.f44418d == pVar.f44418d && Intrinsics.e(this.f44419e, pVar.f44419e);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f44418d, androidx.camera.camera2.internal.l.b(this.f44417c, androidx.camera.camera2.internal.l.b(this.b, this.f44416a.hashCode() * 31, 31), 31), 31);
        k kVar = this.f44419e;
        return iB + (kVar == null ? 0 : kVar.hashCode());
    }

    public final String toString() {
        String strA = androidx.compose.ui.text.input.l.a(this.b);
        String strA2 = androidx.compose.ui.text.input.i.a(this.f44417c);
        String strA3 = androidx.compose.ui.focus.e.a(this.f44418d);
        StringBuilder sb = new StringBuilder("KeyboardConfig(keyboardType=");
        sb.append(this.f44416a);
        sb.append(", keyboardCapitalization=");
        sb.append(strA);
        sb.append(", imeAction=");
        androidx.compose.ui.unit.a.z(sb, strA2, ", imeActionFocusDirection=", strA3, ", imeActionClickListeners=");
        sb.append(this.f44419e);
        sb.append(")");
        return sb.toString();
    }

    public p(DlsKeyboardType dlsKeyboardType, int i2, int i3, int i4, k kVar) {
        dlsKeyboardType.getClass();
        this.f44416a = dlsKeyboardType;
        this.b = i2;
        this.f44417c = i3;
        this.f44418d = i4;
        this.f44419e = kVar;
    }
}
