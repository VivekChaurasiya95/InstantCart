package androidx.compose.foundation.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h1 f4731e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4732a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4734d;

    static {
        int i2 = 0;
        f4731e = new h1(i2, i2, i2, 127);
    }

    public /* synthetic */ h1(int i2, int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? -1 : i2, (i5 & 2) != 0 ? null : Boolean.FALSE, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? -1 : i4);
    }

    public static h1 a(int i2, int i3, int i4, int i5) {
        int i6 = i5 & 1;
        h1 h1Var = f4731e;
        if (i6 != 0) {
            i2 = h1Var.f4732a;
        }
        Boolean bool = h1Var.b;
        if ((i5 & 4) != 0) {
            i3 = h1Var.f4733c;
        }
        if ((i5 & 8) != 0) {
            i4 = h1Var.f4734d;
        }
        return new h1(i2, bool, i3, i4);
    }

    public final androidx.compose.ui.text.input.j b(boolean z) {
        int i2 = this.f4732a;
        androidx.compose.ui.text.input.l lVar = new androidx.compose.ui.text.input.l(i2);
        if (i2 == -1) {
            lVar = null;
        }
        int i3 = lVar != null ? lVar.f8522a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i4 = this.f4733c;
        androidx.compose.ui.text.input.m mVar = new androidx.compose.ui.text.input.m(i4);
        if (i4 == 0) {
            mVar = null;
        }
        int i5 = mVar != null ? mVar.f8523a : 1;
        int i6 = this.f4734d;
        androidx.compose.ui.text.input.i iVar = i6 != -1 ? new androidx.compose.ui.text.input.i(i6) : null;
        return new androidx.compose.ui.text.input.j(z, i3, zBooleanValue, i5, iVar != null ? iVar.f8513a : 1, androidx.compose.ui.text.intl.b.f8544c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f4732a == h1Var.f4732a && Intrinsics.e(this.b, h1Var.b) && this.f4733c == h1Var.f4733c && this.f4734d == h1Var.f4734d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f4732a) * 31;
        Boolean bool = this.b;
        return androidx.camera.camera2.internal.l.b(this.f4734d, androidx.camera.camera2.internal.l.b(this.f4733c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) androidx.compose.ui.text.input.l.a(this.f4732a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) androidx.compose.ui.text.input.m.a(this.f4733c)) + ", imeAction=" + ((Object) androidx.compose.ui.text.input.i.a(this.f4734d)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }

    public h1(int i2, Boolean bool, int i3, int i4) {
        this.f4732a = i2;
        this.b = bool;
        this.f4733c = i3;
        this.f4734d = i4;
    }
}
