package in.swiggy.android.appscanner;

import in.swiggy.android.accounts.servicelines.o;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class g extends com.swiggy.lynx.model.request.f {

    @NotNull
    public static final f Companion = new f();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new o(26))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30207a;

    public g(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f30207a = list;
        } else {
            a2.b(i2, 1, e.f30206a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f30207a, ((g) obj).f30207a);
    }

    public final int hashCode() {
        return this.f30207a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("InstalledAppsPayload(apps=", ")", this.f30207a);
    }

    public g(List list) {
        list.getClass();
        this.f30207a = list;
    }
}
