package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.klytics.transformer.b(8))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f84913a;

    public /* synthetic */ o(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f84913a = list;
        } else {
            a2.b(i2, 1, m.f84912a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f84913a, ((o) obj).f84913a);
    }

    public final int hashCode() {
        return this.f84913a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.p(new StringBuilder("SwiggyDirectionsResponse(routes="), this.f84913a, ')');
    }
}
