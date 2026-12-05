package in.swiggy.android.widget.restaurant.address.compose.kit;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f76777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76778g;

    public b(String str, a aVar) {
        k2 k2Var = new k2(1.0f);
        str.getClass();
        this.f76774c = str;
        this.f76775d = k2Var;
        this.f76776e = l2.b;
        this.f76777f = aVar;
        this.f76778g = "RestaurantAddressUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76774c, bVar.f76774c) && Intrinsics.e(this.f76775d, bVar.f76775d) && Intrinsics.e(this.f76776e, bVar.f76776e) && Intrinsics.e(this.f76777f, bVar.f76777f);
    }

    public final int hashCode() {
        return this.f76777f.hashCode() + h.c(this.f76776e, h.c(this.f76775d, this.f76774c.hashCode() * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f76778g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76776e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76774c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76775d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("RestaurantAddressUiItem(id=", this.f76774c, ", widthDimension=", this.f76775d, ", heightDimension=");
        sbW.append(this.f76776e);
        sbW.append(", data=");
        sbW.append(this.f76777f);
        sbW.append(")");
        return sbW.toString();
    }
}
