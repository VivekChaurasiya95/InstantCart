package in.swiggy.android.mvvm.recyclerview.adapter;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57892a;
    public final int b;

    public a(int i2, int i3) {
        this.f57892a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f57892a == aVar.f57892a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f57892a) * 31);
    }

    public final String toString() {
        return w.l("BindingLayoutData(bindingVariable=", ", layoutId=", this.f57892a, this.b, ")");
    }
}
