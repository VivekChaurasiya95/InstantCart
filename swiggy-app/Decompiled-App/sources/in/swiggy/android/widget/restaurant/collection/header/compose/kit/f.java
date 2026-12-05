package in.swiggy.android.widget.restaurant.collection.header.compose.kit;

import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f77179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k2 f77180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l2 f77181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77182h;

    public f(String str, String str2, e eVar) {
        String str3;
        str2.getClass();
        this.f77177c = str;
        this.f77178d = str2;
        this.f77179e = eVar;
        this.f77180f = new k2(1.0f);
        this.f77181g = l2.b;
        if (eVar instanceof c) {
            str3 = "restaurant_collection_header_v1";
        } else {
            if (!(eVar instanceof d)) {
                p.j();
                throw null;
            }
            str3 = "restaurant_collection_header_v2";
        }
        this.f77182h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f77177c, fVar.f77177c) && Intrinsics.e(this.f77178d, fVar.f77178d) && Intrinsics.e(this.f77179e, fVar.f77179e);
    }

    public final int hashCode() {
        return this.f77179e.hashCode() + w.b(this.f77177c.hashCode() * 31, 31, this.f77178d);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f77182h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f77181g;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77177c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77180f;
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestaurantCollectionHeaderUiItem(id=", this.f77177c, ", title=", this.f77178d, ", presentation=");
        sbW.append(this.f77179e);
        sbW.append(")");
        return sbW.toString();
    }
}
