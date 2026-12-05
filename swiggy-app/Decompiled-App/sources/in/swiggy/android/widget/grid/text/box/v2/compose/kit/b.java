package in.swiggy.android.widget.grid.text.box.v2.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f73049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f73051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f73053i;

    public b(String str, String str2, a aVar, String str3, a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3, in.swiggy.android.widget.griddishfirst.view.di.a aVar4) {
        str2.getClass();
        str3.getClass();
        this.f73047c = str;
        this.f73048d = str2;
        this.f73049e = aVar;
        this.f73050f = str3;
        this.f73051g = aVar2;
        this.f73052h = aVar3;
        this.f73053i = aVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f73047c, bVar.f73047c) && Intrinsics.e(this.f73048d, bVar.f73048d) && Intrinsics.e(this.f73049e, bVar.f73049e) && Intrinsics.e(this.f73050f, bVar.f73050f) && Intrinsics.e(this.f73051g, bVar.f73051g) && Intrinsics.e(this.f73052h, bVar.f73052h) && Intrinsics.e(this.f73053i, bVar.f73053i);
    }

    public final int hashCode() {
        return this.f73053i.hashCode() + h.c(this.f73052h, (this.f73051g.hashCode() + w.b((this.f73049e.hashCode() + w.b(this.f73047c.hashCode() * 31, 31, this.f73048d)) * 31, 31, this.f73050f)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f73053i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f73047c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f73052h;
    }

    public final String toString() {
        StringBuilder sbW = w.w("GridTextBoxV2UiItem(id=", this.f73047c, ", text=", this.f73048d, ", headerStyle=");
        sbW.append(this.f73049e);
        sbW.append(", subText=");
        sbW.append(this.f73050f);
        sbW.append(", subTextStyle=");
        sbW.append(this.f73051g);
        sbW.append(", widthDimension=");
        sbW.append(this.f73052h);
        sbW.append(", heightDimension=");
        sbW.append(this.f73053i);
        sbW.append(")");
        return sbW.toString();
    }
}
