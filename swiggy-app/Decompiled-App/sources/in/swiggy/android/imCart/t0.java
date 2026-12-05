package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class t0 {

    @NotNull
    public static final s0 Companion = new s0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52455a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52457d;

    public /* synthetic */ t0(String str, String str2, int i2, String str3, boolean z) {
        this.f52455a = (i2 & 1) == 0 ? false : z;
        this.b = (i2 & 2) == 0 ? "120000" : str;
        if ((i2 & 4) == 0) {
            this.f52456c = "1000";
        } else {
            this.f52456c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f52457d = "https://stores.swiggy.com/connect";
        } else {
            this.f52457d = str3;
        }
    }

    public final boolean a() {
        return this.f52455a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f52455a == t0Var.f52455a && Intrinsics.e(this.b, t0Var.b) && Intrinsics.e(this.f52456c, t0Var.f52456c) && Intrinsics.e(this.f52457d, t0Var.f52457d);
    }

    public final int hashCode() {
        return this.f52457d.hashCode() + defpackage.w.b(defpackage.w.b(Boolean.hashCode(this.f52455a) * 31, 31, this.b), 31, this.f52456c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(com.google.android.gms.internal.mlkit_genai_prompt.a.h("UrlPreheatingFeatureFlagConfig(urlPreheatingEnabled=", ", timeoutMs=", this.b, this.f52455a, ", delayMs="), this.f52456c, ", preheatUrl=", this.f52457d, ")");
    }

    public t0() {
        this.f52455a = false;
        this.b = "120000";
        this.f52456c = "1000";
        this.f52457d = "https://stores.swiggy.com/connect";
    }
}
