package in.swiggy.android.widget.im.cross.sell.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f73525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f73526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73529h;

    public d(String str, c cVar, h0 h0Var) {
        k2 k2Var = new k2(1.0f);
        this.f73524c = str;
        this.f73525d = cVar;
        this.f73526e = h0Var;
        this.f73527f = k2Var;
        this.f73528g = l2.b;
        this.f73529h = "im_cross_sell";
        BusinessLine businessLine = BusinessLine.HOME;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f73524c, dVar.f73524c) && Intrinsics.e(this.f73525d, dVar.f73525d) && Intrinsics.e(this.f73526e, dVar.f73526e) && Intrinsics.e(this.f73527f, dVar.f73527f) && Intrinsics.e(this.f73528g, dVar.f73528g);
    }

    public final int hashCode() {
        return this.f73528g.hashCode() + h.c(this.f73527f, (this.f73526e.hashCode() + ((this.f73525d.hashCode() + (this.f73524c.hashCode() * 31)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f73529h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f73528g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73524c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f73527f;
    }

    public final String toString() {
        return "IMCrossSellUiItem(id=" + this.f73524c + ", header=" + this.f73525d + ", row=" + this.f73526e + ", widthDimension=" + this.f73527f + ", heightDimension=" + this.f73528g + ")";
    }
}
