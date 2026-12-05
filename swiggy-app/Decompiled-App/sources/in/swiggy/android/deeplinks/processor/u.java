package in.swiggy.android.deeplinks.processor;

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
public final class u {

    @NotNull
    public static final t Companion = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f41453c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.dash.timeline.list.viewModel.f(23))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41454a;
    public final List b;

    public /* synthetic */ u(int i2, List list, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, s.f41452a.getDescriptor());
            throw null;
        }
        this.f41454a = z;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final boolean b() {
        return this.f41454a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f41454a == uVar.f41454a && Intrinsics.e(this.b, uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f41454a) * 31);
    }

    public final String toString() {
        return "LandingComposeMigrationConfig(enabled=" + this.f41454a + ", collectionIds=" + this.b + ")";
    }
}
