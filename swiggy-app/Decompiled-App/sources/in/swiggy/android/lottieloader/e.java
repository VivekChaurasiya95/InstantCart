package in.swiggy.android.lottieloader;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f55604a;

    public /* synthetic */ e(int i2, List list) {
        if ((i2 & 1) == 0) {
            this.f55604a = null;
        } else {
            this.f55604a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f55604a, ((e) obj).f55604a);
    }

    public final int hashCode() {
        List list = this.f55604a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DescriptiveShimmerDataV2(lottieConfigs=", ")", this.f55604a);
    }
}
