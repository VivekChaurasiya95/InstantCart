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
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f32848c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32849a;
    public final List b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f32848c = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new g(0)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new g(1))};
    }

    public /* synthetic */ j(int i2, List list, List list2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, h.f32847a.getDescriptor());
            throw null;
        }
        this.f32849a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f32849a, jVar.f32849a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        List list = this.f32849a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "ErrorPagesData(templates=" + this.f32849a + ", errorMessages=" + this.b + ")";
    }
}
