package in.swiggy.android.widget.explore.full.menu.v2.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f71406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71409h;

    public e(String str, String str2, d dVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str2.getClass();
        this.f71404c = str;
        this.f71405d = str2;
        this.f71406e = dVar;
        this.f71407f = aVar;
        this.f71408g = aVar2;
        this.f71409h = "explore_full_menu_v2";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f71404c, eVar.f71404c) && Intrinsics.e(this.f71405d, eVar.f71405d) && Intrinsics.e(this.f71406e, eVar.f71406e) && Intrinsics.e(this.f71407f, eVar.f71407f) && Intrinsics.e(this.f71408g, eVar.f71408g);
    }

    public final int hashCode() {
        int iB = w.b(this.f71404c.hashCode() * 31, 31, this.f71405d);
        d dVar = this.f71406e;
        return this.f71408g.hashCode() + h.c(this.f71407f, (iB + (dVar == null ? 0 : dVar.hashCode())) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f71409h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f71408g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71404c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f71407f;
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExploreFullMenuV2UiItem(id=", this.f71404c, ", text=", this.f71405d, ", image=");
        sbW.append(this.f71406e);
        sbW.append(", widthDimension=");
        sbW.append(this.f71407f);
        sbW.append(", heightDimension=");
        sbW.append(this.f71408g);
        sbW.append(")");
        return sbW.toString();
    }
}
