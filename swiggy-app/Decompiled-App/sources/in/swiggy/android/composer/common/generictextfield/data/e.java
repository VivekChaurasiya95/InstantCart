package in.swiggy.android.composer.common.generictextfield.data;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends in.swiggy.android.widget.list.label.di.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37699d;

    public e(String str) {
        this.f37699d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f37699d.equals(((e) obj).f37699d);
    }

    public final int hashCode() {
        return this.f37699d.hashCode();
    }

    public final String toString() {
        return w.D("Invalid(error=", this.f37699d, ")");
    }
}
