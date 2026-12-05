package in.swiggy.android.gridsectionfactory.annotations;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f51704a;
    public final in.swiggy.android.mvvm.recyclerview.adapter.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutFor f51705c;

    public a(Class cls, in.swiggy.android.mvvm.recyclerview.adapter.a aVar, LayoutFor layoutFor) {
        layoutFor.getClass();
        this.f51704a = cls;
        this.b = aVar;
        this.f51705c = layoutFor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51704a, aVar.f51704a) && Intrinsics.e(this.b, aVar.b) && this.f51705c == aVar.f51705c;
    }

    public final int hashCode() {
        return this.f51705c.hashCode() + ((this.b.hashCode() + (this.f51704a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BindingLayoutValue(vm=" + this.f51704a + ", bindingLayoutData=" + this.b + ", layoutFor=" + this.f51705c + ")";
    }

    public /* synthetic */ a(Class cls, in.swiggy.android.mvvm.recyclerview.adapter.a aVar) {
        this(cls, aVar, LayoutFor.BOTH);
    }
}
