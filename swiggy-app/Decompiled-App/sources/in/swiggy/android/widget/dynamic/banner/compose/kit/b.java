package in.swiggy.android.widget.dynamic.banner.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.eatapp.datamodel.a f71104f;

    public b(String str, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.dls.componentkit.eatapp.datamodel.a aVar3) {
        aVar3.getClass();
        this.f71101c = str;
        this.f71102d = aVar;
        this.f71103e = aVar2;
        this.f71104f = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f71101c, bVar.f71101c) && Intrinsics.e(this.f71102d, bVar.f71102d) && Intrinsics.e(this.f71103e, bVar.f71103e) && Intrinsics.e(this.f71104f, bVar.f71104f);
    }

    public final int hashCode() {
        return this.f71104f.hashCode() + h.c(this.f71103e, h.c(this.f71102d, this.f71101c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "dynamic_banner";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f71103e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71101c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f71102d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("DynamicBannerUiItem(id=", this.f71101c, ", widthDimension=", this.f71102d, ", heightDimension=");
        sbW.append(this.f71103e);
        sbW.append(", dataModel=");
        sbW.append(this.f71104f);
        sbW.append(")");
        return sbW.toString();
    }
}
