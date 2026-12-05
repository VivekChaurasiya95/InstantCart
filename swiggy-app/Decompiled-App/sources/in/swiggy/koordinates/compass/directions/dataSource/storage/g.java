package in.swiggy.koordinates.compass.directions.dataSource.storage;

import java.util.ArrayList;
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
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f84932c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.klytics.transformer.b(9))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84933a;
    public final List b;

    public /* synthetic */ g(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, e.f84931a.getDescriptor());
            throw null;
        }
        this.f84933a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f84933a, gVar.f84933a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84933a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoredPolyLineMeta(id=");
        sb.append(this.f84933a);
        sb.append(", polylinePoints=");
        return androidx.activity.a.p(sb, this.b, ')');
    }

    public g(String str, ArrayList arrayList) {
        str.getClass();
        this.f84933a = str;
        this.b = arrayList;
    }
}
