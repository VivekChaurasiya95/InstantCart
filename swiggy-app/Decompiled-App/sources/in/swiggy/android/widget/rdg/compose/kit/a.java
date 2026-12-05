package in.swiggy.android.widget.rdg.compose.kit;

import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.a f76635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76637g;

    public a(String str, in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar) {
        this.f76634d = str;
        this.f76635e = aVar;
        l2 l2Var = l2.b;
        this.f76636f = l2Var;
        this.f76637g = l2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f76634d, aVar.f76634d) && Intrinsics.e(this.f76635e, aVar.f76635e) && Intrinsics.e(this.f76636f, aVar.f76636f) && Intrinsics.e(this.f76637g, aVar.f76637g);
    }

    public final int hashCode() {
        return this.f76637g.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f76636f, (this.f76635e.hashCode() + (this.f76634d.hashCode() * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76637g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76634d;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76636f;
    }

    @Override // in.swiggy.android.widget.rdg.compose.kit.h
    public final in.swiggy.android.widget.grid.dish.first.compose.kit.a n() {
        return this.f76635e;
    }

    @Override // in.swiggy.android.widget.rdg.compose.kit.h
    public final String o() {
        t tVar = (t) CollectionsKt.firstOrNull(this.f76635e.u);
        if (tVar != null) {
            return tVar.f72260a;
        }
        return null;
    }

    public final String toString() {
        return "RdgBasicDishUiItem(id=" + this.f76634d + ", data=" + this.f76635e + ", widthDimension=" + this.f76636f + ", heightDimension=" + this.f76637g + ")";
    }
}
