package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f77751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f77752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f77755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k2 f77756i = new k2(1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l2 f77757j = l2.b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f77758k = "rig_base";

    public m(String str, c cVar, ArrayList arrayList, boolean z, String str2, Function1 function1) {
        this.f77750c = str;
        this.f77751d = cVar;
        this.f77752e = arrayList;
        this.f77753f = z;
        this.f77754g = str2;
        this.f77755h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f77750c, mVar.f77750c) && Intrinsics.e(this.f77751d, mVar.f77751d) && Intrinsics.e(this.f77752e, mVar.f77752e) && this.f77753f == mVar.f77753f && Intrinsics.e(this.f77754g, mVar.f77754g) && Intrinsics.e(this.f77755h, mVar.f77755h);
    }

    public final int hashCode() {
        return this.f77755h.hashCode() + defpackage.w.b(defpackage.w.c(androidx.activity.a.c(this.f77752e, (this.f77751d.hashCode() + (this.f77750c.hashCode() * 31)) * 31, 31), 31, this.f77753f), 31, this.f77754g);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f77758k;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f77757j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77750c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77756i;
    }

    public final String toString() {
        return "RigBaseUiItem(id=" + this.f77750c + ", header=" + this.f77751d + ", nestedDishSlots=" + this.f77752e + ", isPartOfCollection=" + this.f77753f + ", accessibilityLabel=" + this.f77754g + ", onNestedImpression=" + this.f77755h + ")";
    }
}
