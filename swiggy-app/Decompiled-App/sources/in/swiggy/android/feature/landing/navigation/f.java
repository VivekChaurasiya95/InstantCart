package in.swiggy.android.feature.landing.navigation;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49271a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49273d;

    public f(String str, String str2, String str3, boolean z) {
        this.f49271a = z;
        this.b = str;
        this.f49272c = str2;
        this.f49273d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f49271a == fVar.f49271a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f49272c, fVar.f49272c) && Intrinsics.e(this.f49273d, fVar.f49273d);
    }

    public final int hashCode() {
        return this.f49273d.hashCode() + w.b(w.b(Boolean.hashCode(this.f49271a) * 31, 31, this.b), 31, this.f49272c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(com.google.android.gms.internal.mlkit_genai_prompt.a.h("ExpandCollapsePlanOfferHeader(showOfferHeader=", ", title=", this.b, this.f49271a, ", titleColor="), this.f49272c, ", backgroundColor=", this.f49273d, ")");
    }

    public /* synthetic */ f() {
        this("", "", "", false);
    }
}
