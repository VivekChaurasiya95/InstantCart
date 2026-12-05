package in.swiggy.android.menucommons.datamodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f56059a;

    public f1(List list) {
        list.getClass();
        this.f56059a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && Intrinsics.e(this.f56059a, ((f1) obj).f56059a);
    }

    public final int hashCode() {
        return this.f56059a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("UpdateRequestContext(requestContext=", ")", this.f56059a);
    }
}
