package in.swiggy.android.mediabucketizer.model;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.feature.featureFlags.v2.constants.d(5))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f55629a;

    public /* synthetic */ c(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.f55629a = map;
        } else {
            a2.b(i2, 1, a.f55628a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f55629a, ((c) obj).f55629a);
    }

    public final int hashCode() {
        return this.f55629a.hashCode();
    }

    public final String toString() {
        return "MediaBuckets(buckets=" + this.f55629a + ")";
    }

    public c(Map map) {
        this.f55629a = map;
    }
}
