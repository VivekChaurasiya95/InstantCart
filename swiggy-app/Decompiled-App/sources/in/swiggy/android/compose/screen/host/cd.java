package in.swiggy.android.compose.screen.host;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class cd implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34756a;

    public cd(HashMap map) {
        this.f34756a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cd) && this.f34756a.equals(((cd) obj).f34756a);
    }

    public final int hashCode() {
        return this.f34756a.hashCode();
    }

    public final String toString() {
        return "OpenMenuComboCart(meta=" + this.f34756a + ")";
    }
}
