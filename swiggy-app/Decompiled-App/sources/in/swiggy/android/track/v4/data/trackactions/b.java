package in.swiggy.android.track.v4.data.trackactions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66700a;

    public b(List list) {
        list.getClass();
        this.f66700a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f66700a, ((b) obj).f66700a);
    }

    public final int hashCode() {
        return this.f66700a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ActionableInfoPanelUIState(items=", ")", this.f66700a);
    }
}
