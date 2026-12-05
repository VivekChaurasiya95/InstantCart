package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35824a;
    public static final /* synthetic */ int b = 0;

    static {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        f35824a = androidx.compose.ui.graphics.a0.f7009e;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0244  */
    /* JADX WARN: Code duplicated, block: B:87:0x0268  */
    /* JADX WARN: Code duplicated, block: B:90:0x0293  */
    public static final void a(h0 h0Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        Object objC;
        String str;
        androidx.compose.runtime.w0 w0Var;
        String str2;
        boolean z;
        Object objU;
        String str3 = h0Var.f34990c;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(40791569);
        int i3 = i2 | (i0Var.g(h0Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            String str4 = h0Var.b;
            boolean zG = i0Var.g(str3);
            Object objU2 = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU2 == w0Var2) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = new androidx.compose.ui.graphics.a0(in.swiggy.android.listingkit.e.O(str3));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Object a0Var = new androidx.compose.ui.graphics.a0(f35824a);
                if (failure instanceof Result.Failure) {
                    failure = a0Var;
                }
                objC = com.google.android.gms.internal.ads.a.c(((androidx.compose.ui.graphics.a0) failure).f7017a, i0Var);
            } else {
                objC = objU2;
            }
            long j2 = ((androidx.compose.ui.graphics.a0) objC).f7017a;
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, j2, androidx.compose.ui.graphics.i0.b);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var2) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD, (androidx.compose.foundation.interaction.l) objU3, null, false, null, null, function1, 28);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            String str5 = h0Var.f34989a;
            str5.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str5), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 958);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var2) {
                objU4 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU4;
            com.airbnb.lottie.j value = lVarG.getValue();
            Throwable thB = lVarG.b();
            Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
            boolean zG2 = i0Var.g(lVarG) | ((i3 & 57344) == 16384) | i0Var.g(fVarA) | ((i3 & 112) == 32);
            Object objU5 = i0Var.U();
            if (zG2 || objU5 == w0Var2) {
                str = null;
                LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1 landingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1 = new LandingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1(lVarG, function3, function0, fVarA, h1Var, null);
                i0Var.t0(landingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1);
                objU5 = landingCollectionFtueOverlayKt$LandingCollectionFtueOverlay$2$1$1;
            } else {
                str = null;
            }
            androidx.compose.runtime.j.h(value, thB, fValueOf, (Function2) objU5, i0Var);
            com.airbnb.lottie.j value2 = lVarG.getValue();
            boolean zG3 = i0Var.g(fVarA);
            Object objU6 = i0Var.U();
            if (zG3 || objU6 == w0Var2) {
                objU6 = new d(fVarA, 2);
                i0Var.t0(objU6);
            }
            com.airbnb.lottie.compose.c.c(value2, (Function0) objU6, k0Var, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var, 384, 48, 129016);
            i0Var = i0Var;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            boolean zG4 = i0Var.g(str4) | i0Var.g(dVar);
            Object objU7 = i0Var.U();
            if (zG4) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU7 == w0Var) {
                }
                str2 = (String) objU7;
                if (str2 != null) {
                    i0Var.j0(-930727818);
                    androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, 7), 200.0f, 56.0f);
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    coil.compose.l.a(str2, null, androidx.compose.foundation.p.i(qVarP, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function2, 28), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                    z = false;
                } else {
                    z = false;
                    i0Var.j0(-935466633);
                }
                i0Var.s(z);
                i0Var.s(true);
            }
            String str6 = !StringsKt.T(str4) ? str4 : str;
            String strA = str6 != null ? in.swiggy.android.widget.compose.kit.r.a(dVar.S(200.0f), dVar.S(56.0f), 224, BusinessLine.Food, str6, true, false, false, false) : str;
            i0Var.t0(strA);
            objU7 = strA;
            str2 = (String) objU7;
            if (str2 != null) {
                i0Var.j0(-930727818);
                androidx.compose.ui.q qVarP2 = androidx.compose.foundation.layout.n2.p(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, 7), 200.0f, 56.0f);
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                coil.compose.l.a(str2, null, androidx.compose.foundation.p.i(qVarP2, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function2, 28), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                z = false;
            } else {
                z = false;
                i0Var.j0(-935466633);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new zd(h0Var, function0, function1, function2, function3, i2, 1);
        }
    }
}
