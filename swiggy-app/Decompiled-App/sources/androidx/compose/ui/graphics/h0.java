package androidx.compose.ui.graphics;

import androidx.compose.ui.node.g1;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/h0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/graphics/a1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class h0 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z0 f7111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f7114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7115l;

    public h0(float f2, float f3, float f4, float f5, float f6, long j2, z0 z0Var, boolean z, long j3, long j4, int i2) {
        this.b = f2;
        this.f7106c = f3;
        this.f7107d = f4;
        this.f7108e = f5;
        this.f7109f = f6;
        this.f7110g = j2;
        this.f7111h = z0Var;
        this.f7112i = z;
        this.f7113j = j3;
        this.f7114k = j4;
        this.f7115l = i2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        final a1 a1Var = new a1();
        a1Var.o = this.b;
        a1Var.p = this.f7106c;
        a1Var.q = this.f7107d;
        a1Var.r = this.f7108e;
        a1Var.s = this.f7109f;
        a1Var.t = 8.0f;
        a1Var.u = this.f7110g;
        a1Var.v = this.f7111h;
        a1Var.w = this.f7112i;
        a1Var.x = this.f7113j;
        a1Var.y = this.f7114k;
        a1Var.z = this.f7115l;
        a1Var.A = 3;
        a1Var.B = new Function1<w0, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                w0 w0Var = (w0) obj;
                a1 a1Var2 = a1Var;
                w0Var.o(a1Var2.o);
                w0Var.t(a1Var2.p);
                w0Var.b(a1Var2.q);
                w0Var.F(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.G(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.x(a1Var2.r);
                w0Var.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.m(a1Var2.s);
                float f2 = a1Var2.t;
                if (w0Var.f7442m != f2) {
                    w0Var.f7431a |= Barcode.FORMAT_PDF417;
                    w0Var.f7442m = f2;
                }
                w0Var.D(a1Var2.u);
                w0Var.y(a1Var2.v);
                w0Var.d(a1Var2.w);
                w0Var.g(null);
                w0Var.c(a1Var2.x);
                w0Var.C(a1Var2.y);
                w0Var.f(a1Var2.z);
                int i2 = a1Var2.A;
                if (w0Var.w != i2) {
                    w0Var.f7431a |= 524288;
                    w0Var.w = i2;
                }
                w0Var.e(null);
                return Unit.f87273a;
            }
        };
        return a1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Float.compare(this.b, h0Var.b) == 0 && Float.compare(this.f7106c, h0Var.f7106c) == 0 && Float.compare(this.f7107d, h0Var.f7107d) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(this.f7108e, h0Var.f7108e) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(this.f7109f, h0Var.f7109f) == 0 && Float.compare(8.0f, 8.0f) == 0 && f1.a(this.f7110g, h0Var.f7110g) && Intrinsics.e(this.f7111h, h0Var.f7111h) && this.f7112i == h0Var.f7112i && a0.d(this.f7113j, h0Var.f7113j) && a0.d(this.f7114k, h0Var.f7114k) && this.f7115l == h0Var.f7115l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(8.0f, androidx.appcompat.widget.a1.c(this.f7109f, androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(this.f7108e, androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(this.f7107d, androidx.appcompat.widget.a1.c(this.f7106c, Float.hashCode(this.b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i2 = f1.f7099c;
        int iC2 = defpackage.w.c((this.f7111h.hashCode() + androidx.camera.camera2.internal.l.c(iC, 31, this.f7110g)) * 31, 961, this.f7112i);
        int i3 = a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return androidx.camera.camera2.internal.l.b(3, androidx.camera.camera2.internal.l.b(this.f7115l, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(iC2, 31, this.f7113j), 31, this.f7114k), 31), 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        g1 g1Var;
        a1 a1Var = (a1) pVar;
        a1Var.o = this.b;
        a1Var.p = this.f7106c;
        a1Var.q = this.f7107d;
        a1Var.r = this.f7108e;
        a1Var.s = this.f7109f;
        a1Var.t = 8.0f;
        a1Var.u = this.f7110g;
        a1Var.v = this.f7111h;
        a1Var.w = this.f7112i;
        a1Var.x = this.f7113j;
        a1Var.y = this.f7114k;
        a1Var.z = this.f7115l;
        a1Var.A = 3;
        Function1 function1 = a1Var.B;
        if (a1Var.f7911a.n && (g1Var = androidx.compose.ui.node.k.g(a1Var, 2).s) != null) {
            g1Var.G1(function1, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.b);
        sb.append(", scaleY=");
        sb.append(this.f7106c);
        sb.append(", alpha=");
        sb.append(this.f7107d);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f7108e);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.f7109f);
        sb.append(", cameraDistance=8.0, transformOrigin=");
        sb.append((Object) f1.b(this.f7110g));
        sb.append(", shape=");
        sb.append(this.f7111h);
        sb.append(", clip=");
        sb.append(this.f7112i);
        sb.append(", renderEffect=null, ambientShadowColor=");
        androidx.appcompat.widget.a1.u(this.f7113j, ", spotShadowColor=", sb);
        androidx.appcompat.widget.a1.u(this.f7114k, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.f7115l + ')'));
        sb.append(", blendMode=");
        sb.append((Object) com.facebook.appevents.cloudbridge.c.h0(3));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
