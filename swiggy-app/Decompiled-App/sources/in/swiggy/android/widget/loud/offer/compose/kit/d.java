package in.swiggy.android.widget.loud.offer.compose.kit;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2 f74833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e2 f74834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f74836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f74837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74840k = "LoudOfferUiItem";

    public d(String str, f2 f2Var, e2 e2Var, String str2, String str3, e0 e0Var, int i2, int i3) {
        this.f74832c = str;
        this.f74833d = f2Var;
        this.f74834e = e2Var;
        this.f74835f = str2;
        this.f74836g = str3;
        this.f74837h = e0Var;
        this.f74838i = i2;
        this.f74839j = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f74832c, dVar.f74832c) && Intrinsics.e(this.f74833d, dVar.f74833d) && Intrinsics.e(this.f74834e, dVar.f74834e) && Intrinsics.e(this.f74835f, dVar.f74835f) && Intrinsics.e(this.f74836g, dVar.f74836g) && Intrinsics.e(this.f74837h, dVar.f74837h) && this.f74838i == dVar.f74838i && this.f74839j == dVar.f74839j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f74839j) + l.b(this.f74838i, h.e(this.f74837h, w.b(w.b(a1.c(this.f74834e.b, a1.c(this.f74833d.b, this.f74832c.hashCode() * 31, 31), 31), 31, this.f74835f), 31, this.f74836g), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f74840k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f74834e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74832c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f74833d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoudOfferUiItem(id=");
        sb.append(this.f74832c);
        sb.append(", widthDimension=");
        sb.append(this.f74833d);
        sb.append(", heightDimension=");
        sb.append(this.f74834e);
        sb.append(", title=");
        sb.append(this.f74835f);
        sb.append(", logoId=");
        sb.append(this.f74836g);
        sb.append(", details=");
        sb.append(this.f74837h);
        sb.append(", pageIndex=");
        return androidx.compose.ui.unit.a.h(this.f74838i, this.f74839j, ", pageCount=", ")", sb);
    }
}
