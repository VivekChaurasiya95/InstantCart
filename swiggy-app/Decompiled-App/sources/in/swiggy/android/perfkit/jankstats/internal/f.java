package in.swiggy.android.perfkit.jankstats.internal;

import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f61884a;

    public f(Fragment fragment) {
        this.f61884a = fragment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f61884a.equals(((f) obj).f61884a);
    }

    public final int hashCode() {
        return this.f61884a.hashCode();
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.l(this.f61884a, "Resolved(fragment=", ")");
    }
}
