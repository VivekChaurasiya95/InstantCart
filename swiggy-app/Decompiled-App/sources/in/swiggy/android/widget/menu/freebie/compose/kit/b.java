package in.swiggy.android.widget.menu.freebie.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f75332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f75333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75334g;

    public b(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, a aVar3) {
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f75330c = str;
        this.f75331d = aVar;
        this.f75332e = aVar2;
        this.f75333f = aVar3;
        this.f75334g = "MenuFreebieUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f75330c, bVar.f75330c) && Intrinsics.e(this.f75331d, bVar.f75331d) && Intrinsics.e(this.f75332e, bVar.f75332e) && Intrinsics.e(this.f75333f, bVar.f75333f);
    }

    public final int hashCode() {
        return this.f75333f.hashCode() + h.c(this.f75332e, h.c(this.f75331d, this.f75330c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f75334g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f75332e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f75330c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f75331d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("MenuFreebieUiItem(id=", this.f75330c, ", widthDimension=", this.f75331d, ", heightDimension=");
        sbW.append(this.f75332e);
        sbW.append(", data=");
        sbW.append(this.f75333f);
        sbW.append(")");
        return sbW.toString();
    }
}
