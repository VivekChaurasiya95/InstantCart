package in.swiggy.android.widget.restaurant.license.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f77333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f77334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f77335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77336g;

    public c(String str, b bVar) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        this.f77332c = str;
        this.f77333d = k2Var;
        this.f77334e = l2.b;
        this.f77335f = bVar;
        this.f77336g = "RestaurantLicenseUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f77332c, cVar.f77332c) && Intrinsics.e(this.f77333d, cVar.f77333d) && Intrinsics.e(this.f77334e, cVar.f77334e) && Intrinsics.e(this.f77335f, cVar.f77335f);
    }

    public final int hashCode() {
        return this.f77335f.hashCode() + h.c(this.f77334e, h.c(this.f77333d, this.f77332c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f77336g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f77334e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77332c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77333d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("RestaurantLicenseUiItem(id=", this.f77332c, ", widthDimension=", this.f77333d, ", heightDimension=");
        sbW.append(this.f77334e);
        sbW.append(", data=");
        sbW.append(this.f77335f);
        sbW.append(")");
        return sbW.toString();
    }
}
