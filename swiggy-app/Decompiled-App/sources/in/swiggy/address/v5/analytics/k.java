package in.swiggy.address.v5.analytics;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f28960c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.address.searchLocation.ui.addressComponent.e(7))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28961a;
    public final List b;

    public /* synthetic */ k(int i2, List list, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, i.f28959a.getDescriptor());
            throw null;
        }
        this.f28961a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f28961a == kVar.f28961a && Intrinsics.e(this.b, kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f28961a) * 31);
    }

    public final String toString() {
        return "PoiContext(insidePoi=" + this.f28961a + ", poiInfo=" + this.b + ")";
    }

    public k(boolean z, List list) {
        list.getClass();
        this.f28961a = z;
        this.b = list;
    }
}
