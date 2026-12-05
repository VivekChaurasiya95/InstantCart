package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.f2;
import com.swiggy.android.dw.schema.properties.g2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o extends m1 {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f26075f;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Icon f26077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g2 f26078e;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26075f = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(25)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(26))};
    }

    public /* synthetic */ o(int i2, String str, k1 k1Var, Icon icon, g2 g2Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, m.f26070a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26076c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26076c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26077d = null;
        } else {
            this.f26077d = icon;
        }
        this.f26078e = (i2 & 8) == 0 ? new f2("#000000") : g2Var;
    }

    public static o c(o oVar, String str, k1 k1Var, Icon icon, g2 g2Var, int i2) {
        if ((i2 & 1) != 0) {
            str = oVar.b;
        }
        if ((i2 & 2) != 0) {
            k1Var = oVar.f26076c;
        }
        if ((i2 & 4) != 0) {
            icon = oVar.f26077d;
        }
        if ((i2 & 8) != 0) {
            g2Var = oVar.f26078e;
        }
        oVar.getClass();
        str.getClass();
        k1Var.getClass();
        g2Var.getClass();
        return new o(str, k1Var, icon, g2Var);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26076c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f26076c, oVar.f26076c) && this.f26077d == oVar.f26077d && Intrinsics.e(this.f26078e, oVar.f26078e);
    }

    public final int hashCode() {
        int iHashCode = (this.f26076c.hashCode() + (this.b.hashCode() * 31)) * 31;
        Icon icon = this.f26077d;
        return ((f2) this.f26078e).b.hashCode() + ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public final String toString() {
        return "IconDataModel(id=" + this.b + ", viewData=" + this.f26076c + ", icon=" + this.f26077d + ", tint=" + this.f26078e + ")";
    }

    public o(String str, k1 k1Var, Icon icon, g2 g2Var) {
        str.getClass();
        this.b = str;
        this.f26076c = k1Var;
        this.f26077d = icon;
        this.f26078e = g2Var;
    }
}
