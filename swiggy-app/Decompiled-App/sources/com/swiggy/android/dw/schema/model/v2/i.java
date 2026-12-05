package com.swiggy.android.dw.schema.model.v2;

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
public final class i extends y {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f26042f = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(23))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k1 f26044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f26045e;

    public i(int i2, String str, k1 k1Var, List list) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, g.f26025a.getDescriptor());
            throw null;
        }
        this.f26043c = str;
        if ((i2 & 2) == 0) {
            this.f26044d = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26044d = k1Var;
        }
        this.f26045e = (i2 & 4) == 0 ? EmptyList.f87280a : list;
    }

    public static i d(i iVar, String str, k1 k1Var, ArrayList arrayList, int i2) {
        if ((i2 & 1) != 0) {
            str = iVar.f26043c;
        }
        if ((i2 & 2) != 0) {
            k1Var = iVar.f26044d;
        }
        List list = arrayList;
        if ((i2 & 4) != 0) {
            list = iVar.f26045e;
        }
        iVar.getClass();
        str.getClass();
        k1Var.getClass();
        list.getClass();
        return new i(str, k1Var, list);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.f26043c;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26044d;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.y
    public final List c() {
        return this.f26045e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f26043c, iVar.f26043c) && Intrinsics.e(this.f26044d, iVar.f26044d) && Intrinsics.e(this.f26045e, iVar.f26045e);
    }

    public final int hashCode() {
        return this.f26045e.hashCode() + ((this.f26044d.hashCode() + (this.f26043c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxDataModel(id=");
        sb.append(this.f26043c);
        sb.append(", viewData=");
        sb.append(this.f26044d);
        sb.append(", children=");
        return androidx.appcompat.widget.a1.m(sb, this.f26045e, ")");
    }

    public i(String str, k1 k1Var, List list) {
        str.getClass();
        k1Var.getClass();
        list.getClass();
        this.f26043c = str;
        this.f26044d = k1Var;
        this.f26045e = list;
    }

    public i(String str, k1 k1Var, int i2) {
        this(str, (i2 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var, EmptyList.f87280a);
    }
}
