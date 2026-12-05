package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f75146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f75147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f75148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p0 f75149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f75150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f75153k;

    public r(String str, n nVar, o oVar, List list, p0 p0Var, p0 p0Var2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str.getClass();
        nVar.getClass();
        oVar.getClass();
        list.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f75145c = str;
        this.f75146d = nVar;
        this.f75147e = oVar;
        this.f75148f = list;
        this.f75149g = p0Var;
        this.f75150h = p0Var2;
        this.f75151i = aVar;
        this.f75152j = aVar2;
        this.f75153k = "menu_cross_sell";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f75145c, rVar.f75145c) && Intrinsics.e(this.f75146d, rVar.f75146d) && Intrinsics.e(this.f75147e, rVar.f75147e) && Intrinsics.e(this.f75148f, rVar.f75148f) && Intrinsics.e(this.f75149g, rVar.f75149g) && Intrinsics.e(this.f75150h, rVar.f75150h) && Intrinsics.e(this.f75151i, rVar.f75151i) && Intrinsics.e(this.f75152j, rVar.f75152j);
    }

    public final int hashCode() {
        return this.f75152j.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f75151i, (this.f75150h.hashCode() + ((this.f75149g.hashCode() + androidx.camera.camera2.internal.l.d((this.f75147e.hashCode() + ((this.f75146d.hashCode() + (this.f75145c.hashCode() * 31)) * 31)) * 31, 31, this.f75148f)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75153k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75152j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75145c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75151i;
    }

    public final String toString() {
        return "MenuCrossSellUiItem(id=" + this.f75145c + ", header=" + this.f75146d + ", presentation=" + this.f75147e + ", dishes=" + this.f75148f + ", expanded=" + this.f75149g + ", isExiting=" + this.f75150h + ", widthDimension=" + this.f75151i + ", heightDimension=" + this.f75152j + ")";
    }

    public /* synthetic */ r(String str, n nVar, o oVar, List list, e0 e0Var) {
        this(str, nVar, oVar, list, e0Var, kotlinx.coroutines.flow.i.a(Boolean.FALSE), new k2(1.0f), l2.b);
    }
}
