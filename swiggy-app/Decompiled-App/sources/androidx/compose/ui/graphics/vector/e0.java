package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.y1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static final void a(final String str, final float f2, final float f3, final float f4, final float f5, final float f6, final float f7, final float f8, final List list, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.runtime.internal.f fVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1851426205);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.d(f3) ? 256 : 128) | (i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.d(f5) ? 16384 : 8192) | (i0Var.d(f6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.d(f7) ? 1048576 : 524288) | (i0Var.d(f8) ? 8388608 : 4194304) | (i0Var.i(list) ? 67108864 : 33554432);
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = VectorComposeKt$Group$1$1.b;
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            if (!(i0Var.f6539a instanceof c0)) {
                androidx.compose.runtime.t.m();
                throw null;
            }
            i0Var.h0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, str, VectorComposeKt$Group$2$1.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f2), VectorComposeKt$Group$2$2.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f3), VectorComposeKt$Group$2$3.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f4), VectorComposeKt$Group$2$4.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f5), VectorComposeKt$Group$2$5.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f6), VectorComposeKt$Group$2$6.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f7), VectorComposeKt$Group$2$7.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f8), VectorComposeKt$Group$2$8.b);
            androidx.compose.runtime.j.r(i0Var, list, VectorComposeKt$Group$2$9.b);
            fVar2 = fVar;
            defpackage.w.B(6, fVar2, i0Var, true);
        } else {
            fVar2 = fVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(str, f2, f3, f4, f5, f6, f7, f8, list, fVar2, i2) { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Group$4
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f7227c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f7228d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f7229e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f7230f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f7231g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f7232h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ float f7233i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ List f7234j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f7235k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(805306369);
                    e0.a(this.b, this.f7227c, this.f7228d, this.f7229e, this.f7230f, this.f7231g, this.f7232h, this.f7233i, this.f7234j, this.f7235k, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final List list, final int i2, final String str, final androidx.compose.ui.graphics.w wVar, final float f2, final androidx.compose.ui.graphics.w wVar2, final float f3, final float f4, final int i3, final int i4, final float f5, final float f6, final float f7, final float f8, androidx.compose.runtime.m mVar, final int i5) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1478270750);
        int i6 = i5 | (i0Var.i(list) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.g(str) ? 256 : 128) | (i0Var.g(wVar) ? 2048 : 1024) | (i0Var.d(f2) ? 16384 : 8192) | (i0Var.g(wVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.d(f3) ? 1048576 : 524288) | (i0Var.d(f4) ? 8388608 : 4194304) | (i0Var.e(i3) ? 67108864 : 33554432) | (i0Var.e(i4) ? 536870912 : 268435456);
        if (i0Var.Z(i6 & 1, ((i6 & 306783379) == 306783378 && (((((i0Var.d(f5) ? (char) 4 : (char) 2) | (i0Var.d(f6) ? ' ' : (char) 16)) | (i0Var.d(f7) ? (char) 256 : (char) 128)) | (i0Var.d(f8) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = VectorComposeKt$Path$1$1.b;
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            if (!(i0Var.f6539a instanceof c0)) {
                androidx.compose.runtime.t.m();
                throw null;
            }
            i0Var.h0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, str, VectorComposeKt$Path$2$1.b);
            androidx.compose.runtime.j.r(i0Var, list, VectorComposeKt$Path$2$2.b);
            androidx.compose.runtime.j.r(i0Var, new androidx.compose.ui.graphics.r0(i2), VectorComposeKt$Path$2$3.b);
            androidx.compose.runtime.j.r(i0Var, wVar, VectorComposeKt$Path$2$4.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f2), VectorComposeKt$Path$2$5.b);
            androidx.compose.runtime.j.r(i0Var, wVar2, VectorComposeKt$Path$2$6.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f3), VectorComposeKt$Path$2$7.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f4), VectorComposeKt$Path$2$8.b);
            androidx.compose.runtime.j.r(i0Var, new androidx.compose.ui.graphics.d1(i4), VectorComposeKt$Path$2$9.b);
            androidx.compose.runtime.j.r(i0Var, new androidx.compose.ui.graphics.c1(i3), VectorComposeKt$Path$2$10.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f5), VectorComposeKt$Path$2$11.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f6), VectorComposeKt$Path$2$12.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f7), VectorComposeKt$Path$2$13.b);
            androidx.compose.runtime.j.r(i0Var, Float.valueOf(f8), VectorComposeKt$Path$2$14.b);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(list, i2, str, wVar, f2, wVar2, f3, f4, i3, i4, f5, f6, f7, f8, i5) { // from class: androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f7236c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f7237d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.w f7238e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f7239f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.w f7240g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f7241h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ float f7242i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f7243j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ int f7244k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ float f7245l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ float f7246m;
                public final /* synthetic */ float n;
                public final /* synthetic */ float o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(1);
                    e0.b(this.b, this.f7236c, this.f7237d, this.f7238e, this.f7239f, this.f7240g, this.f7241h, this.f7242i, this.f7243j, this.f7244k, this.f7245l, this.f7246m, this.n, this.o, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
