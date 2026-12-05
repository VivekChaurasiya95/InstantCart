package in.swiggy.android.dodigitalmenu.usecase;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46261a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46262c;

    public k(boolean z, String str, int i2) {
        str.getClass();
        this.f46261a = z;
        this.b = str;
        this.f46262c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f46261a == kVar.f46261a && Intrinsics.e(this.b, kVar.b) && this.f46262c == kVar.f46262c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46262c) + w.b(Boolean.hashCode(this.f46261a) * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.mlkit_genai_prompt.a.h("QuickActionResult(isSuccess=", ", message=", this.b, this.f46261a, ", statusCode="), this.f46262c, ")");
    }
}
