package in.swiggy.android.giftingCartKit.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51680a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51682d;

    public /* synthetic */ g(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, e.f51679a.getDescriptor());
            throw null;
        }
        this.f51680a = str;
        this.b = str2;
        this.f51681c = str3;
        this.f51682d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f51680a, gVar.f51680a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f51681c, gVar.f51681c) && Intrinsics.e(this.f51682d, gVar.f51682d);
    }

    public final int hashCode() {
        return this.f51682d.hashCode() + w.b(w.b(this.f51680a.hashCode() * 31, 31, this.b), 31, this.f51681c);
    }

    public final String toString() {
        return l.w(w.w("GiftingReplaceCartImpressionModel(headertext=", this.f51680a, ", subtext=", this.b, ", olditem="), this.f51681c, ", newitem=", this.f51682d, ")");
    }

    public g(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f51680a = str;
        this.b = str2;
        this.f51681c = str3;
        this.f51682d = str4;
    }
}
