package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f57421a;

    public x2(ArrayList arrayList) {
        this.f57421a = arrayList;
    }

    public final List a() {
        return this.f57421a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x2) && Intrinsics.e(this.f57421a, ((x2) obj).f57421a);
    }

    public final int hashCode() {
        List list = this.f57421a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("SetTabConfig(tabConfig=", ")", this.f57421a);
    }
}
