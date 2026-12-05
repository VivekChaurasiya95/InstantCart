package in.swiggy.android.track.v4.data.orderdetailssummarywidget.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66533a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66538g;

    public b(String str, String str2, String str3, String str4, String str5, String str6, List list) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        this.f66533a = str;
        this.b = str2;
        this.f66534c = str3;
        this.f66535d = str4;
        this.f66536e = str5;
        this.f66537f = str6;
        this.f66538g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66533a, bVar.f66533a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f66534c, bVar.f66534c) && Intrinsics.e(this.f66535d, bVar.f66535d) && Intrinsics.e(this.f66536e, bVar.f66536e) && Intrinsics.e(this.f66537f, bVar.f66537f) && Intrinsics.e(this.f66538g, bVar.f66538g);
    }

    public final int hashCode() {
        return this.f66538g.hashCode() + w.b(w.b(w.b(w.b(w.b(this.f66533a.hashCode() * 31, 31, this.b), 31, this.f66534c), 31, this.f66535d), 31, this.f66536e), 31, this.f66537f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("OrderItemGroupEntity(leftTitleText=", this.f66533a, ", leftTitleColor=", this.b, ", rightTitleText=");
        androidx.compose.ui.unit.a.z(sbW, this.f66534c, ", rightTitleColor=", this.f66535d, ", subTitleText=");
        androidx.compose.ui.unit.a.z(sbW, this.f66536e, ", subTitleColor=", this.f66537f, ", items=");
        return a1.m(sbW, this.f66538g, ")");
    }
}
