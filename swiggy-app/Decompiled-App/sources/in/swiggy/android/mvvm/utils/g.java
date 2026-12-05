package in.swiggy.android.mvvm.utils;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f57957a;

    public g(AppCompatActivity appCompatActivity) {
        this.f57957a = appCompatActivity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f57957a.equals(((g) obj).f57957a);
    }

    public final int hashCode() {
        return this.f57957a.hashCode();
    }

    public final String toString() {
        return "ActivityOwner(lifeCycleOwner=" + this.f57957a + ")";
    }
}
