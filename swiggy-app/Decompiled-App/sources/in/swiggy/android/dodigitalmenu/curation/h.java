package in.swiggy.android.dodigitalmenu.curation;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45879a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f45882e;

    public h(String str, String str2, int i2, String str3, boolean z) {
        this.f45879a = z;
        this.b = str;
        this.f45880c = str2;
        this.f45881d = str3;
        this.f45882e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f45879a == hVar.f45879a && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f45880c, hVar.f45880c) && Intrinsics.e(this.f45881d, hVar.f45881d) && this.f45882e == hVar.f45882e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f45882e) + w.b(w.b(w.b(Boolean.hashCode(this.f45879a) * 31, 31, this.b), 31, this.f45880c), 31, this.f45881d);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("DigitalMenuLlmCurationConfig(enabled=", ", headerAsset=", this.b, this.f45879a, ", aiDisclaimer=");
        androidx.compose.ui.unit.a.z(sbH, this.f45880c, ", aiInfoMessage=", this.f45881d, ", maxSuggestions=");
        return androidx.camera.camera2.internal.l.r(sbH, this.f45882e, ")");
    }

    public /* synthetic */ h() {
        this("", "", 8, "", false);
    }
}
