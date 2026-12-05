package in.swiggy.android.overlays.trackCrouton.logs;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f61519c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.mxn.grid.nativemxn.i(26)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61520a;
    public final String b;

    public /* synthetic */ h(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, f.f61518a.getDescriptor());
            throw null;
        }
        this.f61520a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f61520a, hVar.f61520a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61520a.hashCode() * 31);
    }

    public final String toString() {
        return "OverlayLog(orderId=" + this.f61520a + ", croutonSource=" + this.b + ")";
    }

    public h(arrow.core.d dVar, String str) {
        str.getClass();
        this.f61520a = dVar;
        this.b = str;
    }
}
