package in.swiggy.android.widget.stores.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78756i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f78757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f78758k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f78759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f78760m;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        androidx.compose.ui.unit.a.w(str2, str3, str4, str5, str7);
        list.getClass();
        this.f78750c = str;
        this.f78751d = str2;
        this.f78752e = str3;
        this.f78753f = str4;
        this.f78754g = str5;
        this.f78755h = str6;
        this.f78756i = str7;
        this.f78757j = list;
        this.f78758k = aVar;
        this.f78759l = aVar2;
        this.f78760m = c.f78749a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f78750c, dVar.f78750c) && Intrinsics.e(this.f78751d, dVar.f78751d) && Intrinsics.e(this.f78752e, dVar.f78752e) && Intrinsics.e(this.f78753f, dVar.f78753f) && Intrinsics.e(this.f78754g, dVar.f78754g) && Intrinsics.e(this.f78755h, dVar.f78755h) && Intrinsics.e(this.f78756i, dVar.f78756i) && Intrinsics.e(this.f78757j, dVar.f78757j) && Intrinsics.e(this.f78758k, dVar.f78758k) && Intrinsics.e(this.f78759l, dVar.f78759l);
    }

    public final int hashCode() {
        return this.f78759l.hashCode() + h.c(this.f78758k, l.d(w.b(w.b(w.b(w.b(w.b(w.b(this.f78750c.hashCode() * 31, 31, this.f78751d), 31, this.f78752e), 31, this.f78753f), 31, this.f78754g), 31, this.f78755h), 31, this.f78756i), 31, this.f78757j), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f78760m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f78759l;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78750c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f78758k;
    }

    public final String toString() {
        StringBuilder sbW = w.w("StoresUiItem(id=", this.f78750c, ", imageId=", this.f78751d, ", name=");
        androidx.compose.ui.unit.a.z(sbW, this.f78752e, ", description=", this.f78753f, ", locality=");
        androidx.compose.ui.unit.a.z(sbW, this.f78754g, ", deliveryInfo=", this.f78755h, ", offerHeader=");
        androidx.activity.a.A(sbW, this.f78756i, ", offers=", this.f78757j, ", widthDimension=");
        sbW.append(this.f78758k);
        sbW.append(", heightDimension=");
        sbW.append(this.f78759l);
        sbW.append(")");
        return sbW.toString();
    }
}
