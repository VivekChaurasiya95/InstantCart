package in.swiggy.android.dosplitbill.presentation.mvi;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47289a;

    public g(List list) {
        list.getClass();
        this.f47289a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f47289a, ((g) obj).f47289a);
    }

    public final int hashCode() {
        return this.f47289a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ReturnResult(selectedContacts=", ")", this.f47289a);
    }
}
