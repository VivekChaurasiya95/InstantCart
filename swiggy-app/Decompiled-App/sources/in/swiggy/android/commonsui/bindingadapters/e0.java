package in.swiggy.android.commonsui.bindingadapters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32172a;
    public final int b;

    public e0(String str, int i2) {
        str.getClass();
        this.f32172a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f32172a, e0Var.f32172a) && this.b == e0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f32172a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "LottieImageInfo(imageId=", this.f32172a, ", cornerRadius=", ")");
    }
}
