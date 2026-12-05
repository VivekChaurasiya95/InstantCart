package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f75591a;

    public o0(List list) {
        list.getClass();
        this.f75591a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0) && Intrinsics.e(this.f75591a, ((o0) obj).f75591a);
    }

    public final int hashCode() {
        return this.f75591a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DialHelp(phoneNumbers=", ")", this.f75591a);
    }
}
