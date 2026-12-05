package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60874a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60876d;

    public /* synthetic */ d(int i2, int i3, int i4, int i5, String str) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, b.f60872a.getDescriptor());
            throw null;
        }
        this.f60874a = i3;
        this.b = str;
        this.f60875c = i4;
        this.f60876d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f60874a == dVar.f60874a && Intrinsics.e(this.b, dVar.b) && this.f60875c == dVar.f60875c && this.f60876d == dVar.f60876d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60876d) + androidx.camera.camera2.internal.l.b(this.f60875c, defpackage.w.b(Integer.hashCode(this.f60874a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f60875c, this.f60876d, ", minPhoneLength=", ")", androidx.compose.ui.unit.a.n(this.f60874a, "CountryConfig(countryCode=", ", countryName=", this.b, ", maxPhoneLength="));
    }
}
