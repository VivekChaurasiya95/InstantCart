package in.swiggy.android.nux.feature.fraudDetection;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f60586c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f60587a;
    public final List b;

    public d(int i2, List list, boolean z) {
        this.f60587a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f60587a == dVar.f60587a && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f60587a) * 31);
    }

    public final String toString() {
        return "VirtualEnvironmentDetectionConfig(isFeatureEnabled=" + this.f60587a + ", suspiciousLibsPattern=" + this.b + ")";
    }

    public d() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f60587a = false;
        this.b = emptyList;
    }
}
