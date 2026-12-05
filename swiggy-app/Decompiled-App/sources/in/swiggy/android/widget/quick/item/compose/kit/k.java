package in.swiggy.android.widget.quick.item.compose.kit;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f76548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76549g;

    public k(j jVar) {
        k2 k2Var = new k2(1.0f);
        this.f76545c = "quick_item_collection_empty";
        this.f76546d = k2Var;
        this.f76547e = l2.b;
        this.f76548f = jVar;
        this.f76549g = "quick_item_collection_empty";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f76545c, kVar.f76545c) && Intrinsics.e(this.f76546d, kVar.f76546d) && Intrinsics.e(this.f76547e, kVar.f76547e) && Intrinsics.e(this.f76548f, kVar.f76548f);
    }

    public final int hashCode() {
        return this.f76548f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f76547e, com.swiggy.gandalf.widgets.v2.h.c(this.f76546d, this.f76545c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f76549g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76547e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76545c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76546d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("QuickItemCollectionEmptyUiItem(id=", this.f76545c, ", widthDimension=", this.f76546d, ", heightDimension=");
        sbW.append(this.f76547e);
        sbW.append(", data=");
        sbW.append(this.f76548f);
        sbW.append(")");
        return sbW.toString();
    }
}
