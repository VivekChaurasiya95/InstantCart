package in.swiggy.android.widget.menu.combo.item.compose.kit;

import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f75003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75004g;

    public e(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, d dVar) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f75000c = str;
        this.f75001d = aVar;
        this.f75002e = aVar2;
        this.f75003f = dVar;
        this.f75004g = "menu_combo_header";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f75000c, eVar.f75000c) && Intrinsics.e(this.f75001d, eVar.f75001d) && Intrinsics.e(this.f75002e, eVar.f75002e) && Intrinsics.e(this.f75003f, eVar.f75003f);
    }

    public final int hashCode() {
        return this.f75003f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f75002e, com.swiggy.gandalf.widgets.v2.h.c(this.f75001d, this.f75000c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75004g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75002e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75000c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75001d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("MenuComboHeaderUiItem(id=", this.f75000c, ", widthDimension=", this.f75001d, ", heightDimension=");
        sbW.append(this.f75002e);
        sbW.append(", data=");
        sbW.append(this.f75003f);
        sbW.append(")");
        return sbW.toString();
    }
}
