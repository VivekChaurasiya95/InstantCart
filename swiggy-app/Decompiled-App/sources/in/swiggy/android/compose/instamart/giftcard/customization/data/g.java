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
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f33203d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(17)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f33204a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f33205c;

    public g(int i2, t0 t0Var, List list, q qVar) {
        if ((i2 & 1) == 0) {
            this.f33204a = null;
        } else {
            this.f33204a = t0Var;
        }
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list;
        }
        if ((i2 & 4) == 0) {
            this.f33205c = null;
        } else {
            this.f33205c = qVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f33204a, gVar.f33204a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f33205c, gVar.f33205c);
    }

    public final int hashCode() {
        t0 t0Var = this.f33204a;
        int iD = androidx.camera.camera2.internal.l.d((t0Var == null ? 0 : t0Var.hashCode()) * 31, 31, this.b);
        q qVar = this.f33205c;
        return iD + (qVar != null ? qVar.hashCode() : 0);
    }

    public final String toString() {
        return "CustomizeItemWidgetDto(themeSelector=" + this.f33204a + ", recipientOptions=" + this.b + ", message=" + this.f33205c + ")";
    }
}
