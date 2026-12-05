package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f68753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68755h;

    public e(String str, String str2, String str3, in.swiggy.android.dls.imageloading.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.widget.griddishfirst.view.di.a aVar3) {
        str2.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f68750c = str;
        this.f68751d = str2;
        this.f68752e = str3;
        this.f68753f = aVar;
        this.f68754g = aVar2;
        this.f68755h = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f68750c, eVar.f68750c) && Intrinsics.e(this.f68751d, eVar.f68751d) && Intrinsics.e(this.f68752e, eVar.f68752e) && Intrinsics.e(this.f68753f, eVar.f68753f) && Intrinsics.e(this.f68754g, eVar.f68754g) && Intrinsics.e(this.f68755h, eVar.f68755h);
    }

    public final int hashCode() {
        return this.f68755h.hashCode() + h.c(this.f68754g, x0.b(this.f68753f, w.b(w.b(this.f68750c.hashCode() * 31, 31, this.f68751d), 31, this.f68752e), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f68755h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f68750c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f68754g;
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExploreFullMenuUiItem(id=", this.f68750c, ", text=", this.f68751d, ", assetId=");
        sbW.append(this.f68752e);
        sbW.append(", drawableImageBuilder=");
        sbW.append(this.f68753f);
        sbW.append(", widthDimension=");
        sbW.append(this.f68754g);
        sbW.append(", heightDimension=");
        sbW.append(this.f68755h);
        sbW.append(")");
        return sbW.toString();
    }
}
