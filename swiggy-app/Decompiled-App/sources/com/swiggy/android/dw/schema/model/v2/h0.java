package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.x7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h0 extends m1 {

    @NotNull
    public static final g0 Companion = new g0();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26040f;

    public /* synthetic */ h0(int i2, String str, k1 k1Var, String str2, String str3, int i3) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, f0.f26024a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26037c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(16.0f), new x7(16.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139);
        } else {
            this.f26037c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26038d = null;
        } else {
            this.f26038d = str2;
        }
        if ((i2 & 8) == 0) {
            this.f26039e = null;
        } else {
            this.f26039e = str3;
        }
        if ((i2 & 16) == 0) {
            this.f26040f = 1;
        } else {
            this.f26040f = i3;
        }
    }

    public static h0 c(h0 h0Var, String str, k1 k1Var, String str2, String str3, int i2, int i3) {
        if ((i3 & 1) != 0) {
            str = h0Var.b;
        }
        String str4 = str;
        if ((i3 & 2) != 0) {
            k1Var = h0Var.f26037c;
        }
        k1 k1Var2 = k1Var;
        if ((i3 & 4) != 0) {
            str2 = h0Var.f26038d;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            str3 = h0Var.f26039e;
        }
        String str6 = str3;
        if ((i3 & 16) != 0) {
            i2 = h0Var.f26040f;
        }
        h0Var.getClass();
        str4.getClass();
        k1Var2.getClass();
        return new h0(str4, k1Var2, str5, str6, i2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26037c;
    }

    public final h0 d() {
        com.swiggy.android.dw.schema.properties.b1 b1Var;
        int i2 = this.f26040f;
        String str = this.f26038d;
        if (str == null) {
            String str2 = this.f26039e;
            Float fG = str2 != null ? kotlin.text.w.g(str2) : null;
            boolean z = Intrinsics.e(str2, "Too Few Ratings") || Intrinsics.e(str2, "--") || (fG != null && Intrinsics.c(fG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            boolean z2 = Intrinsics.e(str2, "NEW") || (fG != null && fG.floatValue() >= 3.0f && fG.floatValue() < 4.0f);
            boolean z3 = fG != null && fG.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fG.floatValue() < 3.0f;
            boolean z4 = fG != null && fG.floatValue() >= 4.0f && fG.floatValue() <= 5.0f;
            com.swiggy.android.dw.schema.utils.b bVar = i2 == 2 ? com.swiggy.android.dw.schema.utils.b.f26304e : com.swiggy.android.dw.schema.utils.b.f26305f;
            String str3 = (String) bVar.f18889c;
            if (z) {
                str = bVar.f18888a;
            } else if (z3) {
                str = bVar.b;
            } else {
                str = (!z2 && z4) ? (String) bVar.f18890d : str3;
            }
        }
        k1 k1Var = this.f26037c;
        if (i2 == 2) {
            c8 c8Var = k1Var.f26052c;
            x7 x7Var = c8Var instanceof x7 ? (x7) c8Var : null;
            float f2 = x7Var != null ? x7Var.b / 2.0f : 0.0f;
            b1Var = new com.swiggy.android.dw.schema.properties.b1(f2, f2, f2, f2);
        } else {
            b1Var = new com.swiggy.android.dw.schema.properties.b1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        return c(this, null, k1.b(k1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, i2 == 2 ? new e5(2.4f, 2.4f, 2.4f, 3.2f) : new e5(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, b1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2 == 2 ? new com.swiggy.android.dw.schema.properties.a0(str) : null, 2087679), str, null, 0, 25);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f26037c, h0Var.f26037c) && Intrinsics.e(this.f26038d, h0Var.f26038d) && Intrinsics.e(this.f26039e, h0Var.f26039e) && this.f26040f == h0Var.f26040f;
    }

    public final int hashCode() {
        int iHashCode = (this.f26037c.hashCode() + (this.b.hashCode() * 31)) * 31;
        String str = this.f26038d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26039e;
        return Integer.hashCode(this.f26040f) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingDataModel(id=");
        sb.append(this.b);
        sb.append(", viewData=");
        sb.append(this.f26037c);
        sb.append(", tint=");
        androidx.compose.ui.unit.a.z(sb, this.f26038d, ", ratingValue=", this.f26039e, ", ratingType=");
        return androidx.camera.camera2.internal.l.r(sb, this.f26040f, ")");
    }

    public h0(String str, k1 k1Var, String str2, String str3, int i2) {
        str.getClass();
        this.b = str;
        this.f26037c = k1Var;
        this.f26038d = str2;
        this.f26039e = str3;
        this.f26040f = i2;
    }

    public /* synthetic */ h0(String str, String str2, int i2) {
        this(str, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(16.0f), new x7(16.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139), null, (i2 & 8) != 0 ? null : str2, 1);
    }
}
