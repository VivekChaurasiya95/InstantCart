package in.swiggy.android.widget.explore.full.menu.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f71378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f71381h;

    public e(String str, String str2, d dVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str2.getClass();
        this.f71376c = str;
        this.f71377d = str2;
        this.f71378e = dVar;
        this.f71379f = aVar;
        this.f71380g = aVar2;
        this.f71381h = "explore_full_menu_v1";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f71376c, eVar.f71376c) && Intrinsics.e(this.f71377d, eVar.f71377d) && Intrinsics.e(this.f71378e, eVar.f71378e) && Intrinsics.e(this.f71379f, eVar.f71379f) && Intrinsics.e(this.f71380g, eVar.f71380g);
    }

    public final int hashCode() {
        int iB = w.b(this.f71376c.hashCode() * 31, 31, this.f71377d);
        d dVar = this.f71378e;
        return this.f71380g.hashCode() + h.c(this.f71379f, (iB + (dVar == null ? 0 : dVar.hashCode())) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f71381h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f71380g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71376c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f71379f;
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExploreFullMenuUiItem(id=", this.f71376c, ", text=", this.f71377d, ", image=");
        sbW.append(this.f71378e);
        sbW.append(", widthDimension=");
        sbW.append(this.f71379f);
        sbW.append(", heightDimension=");
        sbW.append(this.f71380g);
        sbW.append(")");
        return sbW.toString();
    }
}
