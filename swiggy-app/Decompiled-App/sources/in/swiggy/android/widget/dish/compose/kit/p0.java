package in.swiggy.android.widget.dish.compose.kit;

import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f70937a;

    public p0(HashMap map) {
        this.f70937a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && this.f70937a.equals(((p0) obj).f70937a);
    }

    public final int hashCode() {
        return this.f70937a.hashCode();
    }

    public final String toString() {
        return "OpenMenuComboCartHostEvent(meta=" + this.f70937a + ")";
    }
}
