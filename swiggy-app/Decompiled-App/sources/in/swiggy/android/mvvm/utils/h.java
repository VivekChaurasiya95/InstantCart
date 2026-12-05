package in.swiggy.android.mvvm.utils;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class h extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f57958a;

    public h(Fragment fragment) {
        this.f57958a = fragment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f57958a.equals(((h) obj).f57958a);
    }

    public final int hashCode() {
        return this.f57958a.hashCode();
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.l(this.f57958a, "FragmentOwner(lifeCycleOwner=", ")");
    }
}
