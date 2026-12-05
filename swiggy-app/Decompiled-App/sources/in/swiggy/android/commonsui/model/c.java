package in.swiggy.android.commonsui.model;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends in.swiggy.android.widget.grid.meals.view.di.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32300e;

    public c(int i2) {
        this.f32300e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f32300e == ((c) obj).f32300e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f32300e);
    }

    public final String toString() {
        return l.j(this.f32300e, "LocalById(resId=", ")");
    }
}
