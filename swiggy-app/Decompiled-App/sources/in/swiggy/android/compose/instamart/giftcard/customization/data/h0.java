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
public final class h0 {

    @NotNull
    public static final g0 Companion = new g0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f33207e = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(18)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33208a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f33209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f33210d;

    public h0(int i2, String str, e0 e0Var, List list, b0 b0Var) {
        if ((i2 & 1) == 0) {
            this.f33208a = null;
        } else {
            this.f33208a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = e0Var;
        }
        if ((i2 & 4) == 0) {
            this.f33209c = EmptyList.f87280a;
        } else {
            this.f33209c = list;
        }
        if ((i2 & 8) == 0) {
            this.f33210d = null;
        } else {
            this.f33210d = b0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.f33208a, h0Var.f33208a) && Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f33209c, h0Var.f33209c) && Intrinsics.e(this.f33210d, h0Var.f33210d);
    }

    public final int hashCode() {
        String str = this.f33208a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        e0 e0Var = this.b;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (e0Var == null ? 0 : e0Var.hashCode())) * 31, 31, this.f33209c);
        b0 b0Var = this.f33210d;
        return iD + (b0Var != null ? b0Var.hashCode() : 0);
    }

    public final String toString() {
        return "RecipientOptionDto(recipientType=" + this.f33208a + ", radioButtonInput=" + this.b + ", textInputs=" + this.f33209c + ", mobileNumber=" + this.f33210d + ")";
    }
}
