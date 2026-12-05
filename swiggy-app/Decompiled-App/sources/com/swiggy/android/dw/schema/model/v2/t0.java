package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.h5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t0 extends y {

    @NotNull
    public static final s0 Companion = new s0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f26111h = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(9)), null, null};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k1 f26113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f26114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26116g;

    public t0(int i2, String str, k1 k1Var, List list, h5 h5Var, com.swiggy.android.dw.schema.properties.f fVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, r0.f26098a.getDescriptor());
            throw null;
        }
        this.f26112c = str;
        if ((i2 & 2) == 0) {
            this.f26113d = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26113d = k1Var;
        }
        this.f26114e = (i2 & 4) == 0 ? EmptyList.f87280a : list;
        if ((i2 & 8) == 0) {
            h5.Companion.getClass();
            this.f26115f = 1;
        } else {
            this.f26115f = h5Var.f26177a;
        }
        if ((i2 & 16) != 0) {
            this.f26116g = fVar.f26159a;
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            this.f26116g = 1;
        }
    }

    public static t0 d(t0 t0Var, String str, k1 k1Var, ArrayList arrayList, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            str = t0Var.f26112c;
        }
        String str2 = str;
        if ((i4 & 2) != 0) {
            k1Var = t0Var.f26113d;
        }
        k1 k1Var2 = k1Var;
        List list = arrayList;
        if ((i4 & 4) != 0) {
            list = t0Var.f26114e;
        }
        List list2 = list;
        if ((i4 & 8) != 0) {
            i2 = t0Var.f26115f;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            i3 = t0Var.f26116g;
        }
        t0Var.getClass();
        str2.getClass();
        k1Var2.getClass();
        list2.getClass();
        return new t0(str2, k1Var2, list2, i5, i3);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.f26112c;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26113d;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.y
    public final List c() {
        return this.f26114e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f26112c, t0Var.f26112c) && Intrinsics.e(this.f26113d, t0Var.f26113d) && Intrinsics.e(this.f26114e, t0Var.f26114e) && this.f26115f == t0Var.f26115f && this.f26116g == t0Var.f26116g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26116g) + androidx.camera.camera2.internal.l.b(this.f26115f, androidx.camera.camera2.internal.l.d((this.f26113d.hashCode() + (this.f26112c.hashCode() * 31)) * 31, 31, this.f26114e), 31);
    }

    public final String toString() {
        String strA = h5.a(this.f26115f);
        String strA2 = com.swiggy.android.dw.schema.properties.f.a(this.f26116g);
        StringBuilder sb = new StringBuilder("StackDataModel(id=");
        sb.append(this.f26112c);
        sb.append(", viewData=");
        sb.append(this.f26113d);
        sb.append(", children=");
        androidx.activity.a.B(sb, this.f26114e, ", orientation=", strA, ", contentAlignment=");
        return androidx.camera.camera2.internal.l.v(sb, strA2, ")");
    }

    public t0(String str, k1 k1Var, List list, int i2, int i3) {
        str.getClass();
        k1Var.getClass();
        list.getClass();
        this.f26112c = str;
        this.f26113d = k1Var;
        this.f26114e = list;
        this.f26115f = i2;
        this.f26116g = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t0(String str, k1 k1Var, int i2) {
        k1 k1Var2 = (i2 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var;
        EmptyList emptyList = EmptyList.f87280a;
        h5.Companion.getClass();
        com.swiggy.android.dw.schema.properties.f.Companion.getClass();
        this(str, k1Var2, emptyList, 1, 1);
    }
}
