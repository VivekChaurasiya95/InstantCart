package in.swiggy.android.compose.instamart.print.composable.common;

import android.content.Context;
import android.content.Intent;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.android.play.core.splitinstall.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.compose.instamart.print.viewmodel.n;
import in.swiggy.android.compose.instamart.print.viewmodel.p;
import in.swiggy.android.compose.instamart.print.viewmodel.q;
import in.swiggy.android.compose.instamart.print.viewmodel.r;
import in.swiggy.android.compose.instamart.print.viewmodel.t;
import in.swiggy.android.compose.instamart.print.viewmodel.u;
import in.swiggy.android.compose.instamart.print.viewmodel.v;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.print.DocumentUploadStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l {
    public static final void a(v vVar, String str, String str2, y yVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        Object j0Var;
        String str3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1951043628);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var2.g(vVar) : i0Var2.i(vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(yVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.print.v.ok_got_it_txt);
            int i5 = i4 & 14;
            int i6 = i4 & 112;
            boolean zI = i0Var2.i(yVar) | (i5 == 4 || ((i4 & 8) != 0 && i0Var2.i(vVar))) | (i6 == 32);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new PrintUploadOverlayKt$PrintUploadErrorDialog$1$1(yVar, vVar, str, null);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var2, vVar, (Function2) objU);
            boolean zI2 = i0Var2.i(yVar) | (i5 == 4 || ((i4 & 8) != 0 && i0Var2.i(vVar))) | (i6 == 32) | i0Var2.g(strA);
            Object objU2 = i0Var2.U();
            if (zI2 || objU2 == w0Var) {
                str3 = strA;
                j0Var = new j0(yVar, vVar, str, str3, 13);
                i0Var2.t0(j0Var);
            } else {
                j0Var = objU2;
                str3 = strA;
            }
            i0Var = i0Var2;
            o.l((i4 >> 3) & 126, 48, i0Var, str, str2, str3, null, (Function0) j0Var, null);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 6, vVar, str, str2, yVar);
        }
    }

    public static final void b(y yVar, final Function0 function0, m mVar, final int i2) {
        int i3;
        final int i4;
        int i5;
        final y yVar2 = yVar;
        yVar2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(18913936);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(yVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        final int i6 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(yVar2.s, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            if ((((v) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.compose.instamart.print.viewmodel.o) || (((v) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.compose.instamart.print.viewmodel.m)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.instamart.print.composable.common.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    l.b(yVar2, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    l.b(yVar2, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            final v vVar = (v) y2VarCollectAsStateWithLifecycle.getValue();
            if ((vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.o) || (vVar instanceof in.swiggy.android.compose.instamart.print.viewmodel.m)) {
                i4 = 1;
                i0Var.j0(996435924);
                i0Var.s(false);
            } else {
                if (vVar instanceof n) {
                    i0Var.j0(996437746);
                    a(vVar, "Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again", yVar2, i0Var, (i3 << 9) & 7168);
                    i0Var.s(false);
                    yVar2 = yVar;
                } else if (vVar instanceof u) {
                    i0Var.j0(996445810);
                    u uVar = (u) vVar;
                    yVar2 = yVar;
                    a(vVar, uVar.f33713a, uVar.b, yVar2, i0Var, (i3 << 9) & 7168);
                    i0Var.s(false);
                } else {
                    int i7 = i3;
                    if (vVar instanceof q) {
                        i0Var.j0(996454487);
                        int i8 = in.swiggy.android.print.v.file_count_exceeds_limit;
                        int i9 = ((q) vVar).f33710a;
                        int i10 = (i7 << 9) & 7168;
                        yVar2 = yVar;
                        a(vVar, in.swiggy.android.widget.instamart.grid.di.a.z(i8, new Object[]{Integer.valueOf(i9)}, i0Var), in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.file_count_exceeds_limit_desc, new Object[]{Integer.valueOf(i9)}, i0Var), yVar2, i0Var, i10);
                        i0Var.s(false);
                    } else if (vVar instanceof r) {
                        i0Var.j0(996466309);
                        int i11 = in.swiggy.android.print.v.total_file_size_exceeds_limit;
                        int i12 = ((r) vVar).f33711a;
                        int i13 = (i7 << 9) & 7168;
                        yVar2 = yVar;
                        a(vVar, in.swiggy.android.widget.instamart.grid.di.a.z(i11, new Object[]{Integer.valueOf(i12)}, i0Var), in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.total_file_size_exceeds_limit_desc, new Object[]{Integer.valueOf(i12)}, i0Var), yVar2, i0Var, i13);
                        i0Var.s(false);
                    } else {
                        yVar2 = yVar;
                        i0Var.j0(826054649);
                        boolean zE = com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                        boolean zI = i0Var.i(yVar2);
                        Object objU = i0Var.U();
                        if (zI || objU == androidx.compose.runtime.l.f6605a) {
                            i5 = 1;
                            PrintUploadOverlayKt$PrintUploadOverlay$2$1 printUploadOverlayKt$PrintUploadOverlay$2$1 = new PrintUploadOverlayKt$PrintUploadOverlay$2$1(0, yVar, y.class, "onCloseClicked", "onCloseClicked()V", 0);
                            yVar2 = yVar;
                            i0Var.t0(printUploadOverlayKt$PrintUploadOverlay$2$1);
                            objU = printUploadOverlayKt$PrintUploadOverlay$2$1;
                        } else {
                            i5 = 1;
                        }
                        Function0 function1 = (Function0) ((kotlin.reflect.f) objU);
                        androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-648985749, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.instamart.print.composable.common.j
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                ((Boolean) obj2).getClass();
                                m mVar2 = (m) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((androidx.compose.foundation.layout.v) obj).getClass();
                                i0 i0Var2 = (i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                    int iHashCode = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function2 = androidx.compose.ui.node.f.b;
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function2);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                                    v vVar2 = vVar;
                                    boolean z = vVar2 instanceof p;
                                    y yVar3 = yVar2;
                                    if (z) {
                                        i0Var2.j0(4446401);
                                        l.d((p) vVar2, yVar3, i0Var2, 0);
                                        i0Var2.s(false);
                                    } else {
                                        boolean z2 = vVar2 instanceof t;
                                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                                        if (z2) {
                                            i0Var2.j0(4450100);
                                            t tVar = (t) vVar2;
                                            String successLottieUrl = yVar3.a4().getSuccessLottieUrl();
                                            boolean zI2 = i0Var2.i(yVar3);
                                            Object objU2 = i0Var2.U();
                                            if (zI2 || objU2 == w0Var) {
                                                PrintUploadOverlayKt$PrintUploadOverlay$3$1$1$1 printUploadOverlayKt$PrintUploadOverlay$3$1$1$1 = new PrintUploadOverlayKt$PrintUploadOverlay$3$1$1$1(0, yVar3, y.class, "onSuccessAnimationCompleted", "onSuccessAnimationCompleted()V", 0);
                                                i0Var2.t0(printUploadOverlayKt$PrintUploadOverlay$3$1$1$1);
                                                objU2 = printUploadOverlayKt$PrintUploadOverlay$3$1$1$1;
                                            }
                                            l.c(tVar, successLottieUrl, (Function0) ((kotlin.reflect.f) objU2), i0Var2, 0);
                                            i0Var2.s(false);
                                        } else if (vVar2 instanceof in.swiggy.android.compose.instamart.print.viewmodel.l) {
                                            i0Var2.j0(4461012);
                                            List<DocumentUploadStatus> list = ((in.swiggy.android.compose.instamart.print.viewmodel.l) vVar2).f33704a;
                                            ArrayList arrayList = new ArrayList(b0.q(list, 10));
                                            for (DocumentUploadStatus documentUploadStatus : list) {
                                                arrayList.add(new in.swiggy.android.compose.instamart.print.composable.v(documentUploadStatus.f62249a.getFileName(), documentUploadStatus.b == DocumentUploadStatus.Status.SUCCESS, documentUploadStatus.f62250c));
                                            }
                                            boolean zI3 = i0Var2.i(yVar3);
                                            Object objU3 = i0Var2.U();
                                            if (zI3 || objU3 == w0Var) {
                                                PrintUploadOverlayKt$PrintUploadOverlay$3$1$3$1 printUploadOverlayKt$PrintUploadOverlay$3$1$3$1 = new PrintUploadOverlayKt$PrintUploadOverlay$3$1$3$1(0, yVar3, y.class, "onCloseClicked", "onCloseClicked()V", 0);
                                                i0Var2.t0(printUploadOverlayKt$PrintUploadOverlay$3$1$3$1);
                                                objU3 = printUploadOverlayKt$PrintUploadOverlay$3$1$3$1;
                                            }
                                            Function0 function3 = (Function0) ((kotlin.reflect.f) objU3);
                                            boolean zI4 = i0Var2.i(yVar3);
                                            Function0 function4 = function0;
                                            boolean zG = zI4 | i0Var2.g(function4);
                                            Object objU4 = i0Var2.U();
                                            if (zG || objU4 == w0Var) {
                                                objU4 = new in.swiggy.android.commonapp.search.compose.result.r(5, yVar3, function4);
                                                i0Var2.t0(objU4);
                                            }
                                            in.swiggy.android.widget.rxcards.viewmodels.rig.h.i(arrayList, function3, (Function0) objU4, null, i0Var2, 0, 8);
                                            i0Var2.s(false);
                                        } else {
                                            i0Var2.j0(4488821);
                                            i0Var2.s(false);
                                        }
                                    }
                                    i0Var2.s(true);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var);
                        i4 = i5;
                        i0Var = i0Var;
                        in.swiggy.android.dls.bottomhalfcards.h.a(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, function1, false, zE, fVarD, i0Var, 100663296, 95);
                        i0Var.s(false);
                    }
                }
                i4 = 1;
            }
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.compose.instamart.print.composable.common.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i14 = i4;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).intValue();
                    switch (i14) {
                        case 0:
                            l.b(yVar2, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            l.b(yVar2, function0, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final t tVar, final String str, Function0 function0, m mVar, final int i2) {
        final Function0 function1;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-501839234);
        int i3 = i2 | (i0Var.g(tVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.uploaded_successfully), TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.document_upload_total_format, new Object[]{Integer.valueOf(tVar.f33712a), in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.document, i0Var, tVar.f33712a)}, i0Var), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            str.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 958);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean zG = i0Var.g(fVarA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 4);
                i0Var.t0(objU);
            }
            com.airbnb.lottie.compose.c.c(value, (Function0) objU, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 5), 110.0f, 105.0f), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
            i0Var = i0Var;
            com.airbnb.lottie.j value2 = lVarG.getValue();
            Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
            boolean zG2 = i0Var.g(lVarG) | i0Var.g(fVarA) | ((i3 & 896) == 256);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                function1 = function0;
                objU2 = new PrintUploadOverlayKt$SuccessContent$1$2$1(fVarA, lVarG, null, function1);
                i0Var.t0(objU2);
            } else {
                function1 = function0;
            }
            androidx.compose.runtime.j.i(value2, fValueOf, (Function2) objU2, i0Var);
            i0Var.s(true);
        } else {
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, function1, i2) { // from class: in.swiggy.android.compose.instamart.print.composable.common.k
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f33555c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    l.c(this.f33554a, this.b, this.f33555c, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(p pVar, y yVar, m mVar, int i2) {
        String strW;
        String strZ;
        String strA;
        boolean z;
        y yVar2 = yVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-923345550);
        int i3 = i2 | (i0Var.g(pVar) ? 4 : 2) | (i0Var.i(yVar2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z2 = pVar.b;
            int i4 = pVar.f33707a;
            int i5 = pVar.f33708c;
            if (z2) {
                i0Var.j0(-1342312227);
                strW = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.validating_your_doc, i0Var, i5);
                i0Var.s(false);
            } else {
                i0Var.j0(-1342202146);
                strW = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.uploading_document, i0Var, i5);
                i0Var.s(false);
            }
            x.g(strW, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            int i6 = pVar.f33709d;
            if (z2) {
                i0Var.j0(-802594883);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.document_upload_total_format, new Object[]{Integer.valueOf(i5), in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.document, i0Var, i5)}, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-802403148);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.document_upload_counter_format, new Object[]{Integer.valueOf(i6), Integer.valueOf(i5)}, i0Var);
                i0Var.s(false);
            }
            x.g(strZ, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            String uploadHalfCardLottieUrl = yVar.a4().getUploadHalfCardLottieUrl();
            uploadHalfCardLottieUrl.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(uploadHalfCardLottieUrl), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 958);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean zG = i0Var.g(fVarA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 5);
                i0Var.t0(objU);
            }
            com.airbnb.lottie.compose.c.c(value, (Function0) objU, n2.p(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 120.0f, 100.0f), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
            float f2 = i4 / 100.0f;
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var.k(z2Var);
            i0Var.s(false);
            long jR0 = wVar.r0();
            i0Var.j0(468356887);
            w wVar2 = (w) i0Var.k(z2Var);
            i0Var.s(false);
            in.swiggy.android.nux.loginlimit.h.f(f2, jR0, wVar2.g(), 8.0f, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 192.0f), 8.0f), i0Var, 27648);
            if (z2 || i4 >= 90) {
                i0Var.j0(1052948282);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.ensuring_its_all_set_to_print);
                i0Var.s(false);
            } else if (i4 >= 50) {
                i0Var.j0(1052951629);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.file_auto_delete);
                i0Var.s(false);
            } else {
                i0Var.j0(1052953364);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.we_dont_print_offensive);
                i0Var.s(false);
            }
            x.g(strA, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.l(n2.e(nVar, 1.0f), 24.0f, 16.0f), 1.0f);
            i0Var.j0(468356887);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (w) i0Var.k(z2Var), 0.12f, 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.cancel_doc);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5);
            yVar2 = yVar;
            boolean zI = i0Var.i(yVar2);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                z = true;
                objU2 = new in.swiggy.android.compose.instamart.print.composable.m(yVar2, 1);
                i0Var.t0(objU2);
            } else {
                z = true;
            }
            x.g(strA2, textStyleV2, textColor, androidx.compose.foundation.p.k(qVarO2, false, null, null, null, (Function0) objU2, 15), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            i0Var = i0Var;
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(pVar, yVar2, i2, 21);
        }
    }

    public static final Intent e(y yVar) {
        yVar.getClass();
        in.swiggy.android.feature.a aVarA4 = yVar.a4();
        List listSplit$default = StringsKt__StringsKt.split$default(aVarA4.getAllowedMimeTypes(), new String[]{","}, false, 0, 6, null);
        boolean z = Boolean.parseBoolean(aVarA4.getAllowMultipleFiles());
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) listSplit$default.toArray(new String[0]));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
        return intent;
    }
}
