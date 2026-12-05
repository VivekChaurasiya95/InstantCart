package in.swiggy.android.commonsui.view.illustration;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f32844c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32845a;
    public final List b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f32844c = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.clusterwidget.themedrop.a(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.clusterwidget.themedrop.a(29))};
    }

    public /* synthetic */ f(int i2, List list, List list2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.f32843a.getDescriptor());
            throw null;
        }
        this.f32845a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f32845a, fVar.f32845a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        List list = this.f32845a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "ErrorMessage(errorCodes=" + this.f32845a + ", messages=" + this.b + ")";
    }
}
