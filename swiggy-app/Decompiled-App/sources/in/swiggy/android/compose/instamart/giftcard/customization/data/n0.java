package in.swiggy.android.compose.instamart.giftcard.customization.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class n0 {

    @NotNull
    public static final m0 Companion = new m0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f33221e = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(19))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33222a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33224d;

    public n0(int i2, String str, String str2, String str3, List list) {
        if ((i2 & 1) == 0) {
            this.f33222a = null;
        } else {
            this.f33222a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33223c = null;
        } else {
            this.f33223c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f33224d = EmptyList.f87280a;
        } else {
            this.f33224d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f33222a, n0Var.f33222a) && Intrinsics.e(this.b, n0Var.b) && Intrinsics.e(this.f33223c, n0Var.f33223c) && Intrinsics.e(this.f33224d, n0Var.f33224d);
    }

    public final int hashCode() {
        String str = this.f33222a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33223c;
        return this.f33224d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return com.swiggy.gandalf.widgets.v2.h.q(defpackage.w.w("ThemeMapDto(themeId=", this.f33222a, ", thumbnailUrl=", this.b, ", creativeUrl="), this.f33223c, ", messages=", this.f33224d, ")");
    }
}
