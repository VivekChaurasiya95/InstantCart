package in.swiggy.android.track.v4.data.trackactions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66752a;

    public m(List list) {
        list.getClass();
        this.f66752a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.f66752a, ((m) obj).f66752a);
    }

    public final int hashCode() {
        return this.f66752a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("Content(dataSet=", ")", this.f66752a);
    }
}
