package in.swiggy.android.composer.feature.referral.ui.toing;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import app.rive.Artboard;
import app.rive.ArtboardKt;
import app.rive.RememberRiveWorkerKt;
import app.rive.Result;
import app.rive.RiveFile;
import app.rive.RiveFileKt;
import app.rive.RiveFileSource;
import app.rive.RiveInitializationException;
import app.rive.RiveKt;
import app.rive.ViewModelInstance;
import app.rive.ViewModelInstanceKt;
import app.rive.ViewModelSource;
import app.rive.core.CommandQueue;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.Fit;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.composer.feature.referral.data.j0;
import in.swiggy.android.composer.feature.referral.data.l0;
import in.swiggy.android.composer.feature.referral.data.m0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralDataKt;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l {
    public static final void a(h0 h0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1554870489);
        int i3 = (i0Var.i(h0Var) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.c0();
        } else if (Intrinsics.e(h0Var.b.getMediaType(), ContactSyncReferralDataKt.MEDIA_TYPE_RIVE)) {
            i0Var.j0(-418072548);
            e(h0Var, function1, i0Var, i3 & 126);
            i0Var.s(false);
        } else {
            i0Var.j0(-75201460);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(h0Var, function1, i2, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(in.swiggy.android.composer.feature.referral.data.i0 i0Var, final k0 k0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) throws RiveInitializationException {
        i0 i0Var2;
        boolean z;
        final int i3;
        Object obj;
        final int i4;
        Object obj2;
        boolean z2;
        boolean z3;
        int i5;
        Object referralMediaViewKt$ReferralMediaViewV3$2$4$1;
        MediaReferralData mediaReferralData = i0Var.b;
        function1.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1758570404);
        int i6 = i2 | (i0Var3.g(i0Var) ? 4 : 2) | (i0Var3.g(k0Var) ? 32 : 16) | (i0Var3.i(function1) ? 256 : 128);
        if (i0Var3.Z(i6 & 1, (i6 & 147) != 146)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(i0Var.f38237a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            DisplayMetrics displayMetrics = ((Resources) i0Var3.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics();
            boolean zD = i0Var3.d(mediaReferralData.getConfig().getAspectRatio());
            Object objU = i0Var3.U();
            Object obj3 = androidx.compose.runtime.l.f6605a;
            Object obj4 = objU;
            if (zD || objU == obj3) {
                Object objValueOf = Float.valueOf(mediaReferralData.getConfig().getAspectRatio() * displayMetrics.widthPixels);
                i0Var3.t0(objValueOf);
                obj4 = objValueOf;
            }
            float fFloatValue = ((Number) obj4).floatValue();
            boolean z4 = ((m0) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.composer.feature.referral.data.k0;
            boolean z5 = ((m0) y2VarCollectAsStateWithLifecycle.getValue()) instanceof j0;
            m0 m0Var = (m0) y2VarCollectAsStateWithLifecycle.getValue();
            l0 l0Var = m0Var instanceof l0 ? (l0) m0Var : null;
            in.swiggy.android.rive.p pVar = l0Var != null ? l0Var.f38250a : null;
            int i7 = displayMetrics.widthPixels;
            m0 m0Var2 = (m0) y2VarCollectAsStateWithLifecycle.getValue();
            boolean zG = i0Var3.g(y2VarCollectAsStateWithLifecycle);
            int i8 = i6 & 112;
            boolean z6 = zG | (i8 == 32);
            Object objU2 = i0Var3.U();
            Object obj5 = objU2;
            if (z6 || objU2 == obj3) {
                Object referralMediaViewKt$ReferralMediaViewV3$1$1 = new ReferralMediaViewKt$ReferralMediaViewV3$1$1(k0Var, y2VarCollectAsStateWithLifecycle, null);
                i0Var3.t0(referralMediaViewKt$ReferralMediaViewV3$1$1);
                obj5 = referralMediaViewKt$ReferralMediaViewV3$1$1;
            }
            androidx.compose.runtime.j.g(i0Var3, m0Var2, (Function2) obj5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), fFloatValue / displayMetrics.density);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z4) {
                i0Var3.j0(1209546284);
                z = false;
                d(i0Var3, 0);
            } else {
                z = false;
                i0Var3.j0(1192913048);
            }
            i0Var3.s(z);
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(nVar, z5 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int i9 = (int) fFloatValue;
            boolean z7 = (i8 == 32) | ((i6 & 896) == 256);
            Object objU3 = i0Var3.U();
            Object obj6 = objU3;
            if (z7 || objU3 == obj3) {
                Object l0Var2 = new in.swiggy.android.compose.search.result.l0(19, function1, k0Var);
                i0Var3.t0(l0Var2);
                obj6 = l0Var2;
            }
            Function1 function2 = (Function1) obj6;
            boolean z8 = i8 == 32;
            Object objU4 = i0Var3.U();
            if (z8 || objU4 == obj3) {
                i3 = 0;
                Object obj7 = new Function0() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i10 = i3;
                        k0 k0Var2 = k0Var;
                        switch (i10) {
                            case 0:
                                k0Var2.b.l(null, in.swiggy.android.composer.feature.referral.data.z.f38317a);
                                break;
                            default:
                                k0Var2.b.l(null, in.swiggy.android.composer.feature.referral.data.x.f38313a);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(obj7);
                obj = obj7;
            } else {
                i3 = 0;
                obj = objU4;
            }
            Function0 function3 = (Function0) obj;
            int i10 = i8 == 32 ? 1 : i3;
            Object objU5 = i0Var3.U();
            if (i10 != 0 || objU5 == obj3) {
                i4 = 1;
                Object obj8 = new Function0() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = i4;
                        k0 k0Var2 = k0Var;
                        switch (i11) {
                            case 0:
                                k0Var2.b.l(null, in.swiggy.android.composer.feature.referral.data.z.f38317a);
                                break;
                            default:
                                k0Var2.b.l(null, in.swiggy.android.composer.feature.referral.data.x.f38313a);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(obj8);
                obj2 = obj8;
            } else {
                i4 = 1;
                obj2 = objU5;
            }
            i0 i0Var4 = i0Var3;
            int i11 = i4;
            c(qVarJ, mediaReferralData, i7, i9, z5, function2, function3, (Function0) obj2, i0Var4, 0);
            if (pVar != null) {
                i0Var4.j0(1210267499);
                boolean z9 = i8 == 32 ? i11 == true ? 1 : 0 : false;
                Object objU6 = i0Var4.U();
                if (z9 || objU6 == obj3) {
                    i5 = i6;
                    referralMediaViewKt$ReferralMediaViewV3$2$4$1 = new ReferralMediaViewKt$ReferralMediaViewV3$2$4$1(0, k0Var, k0.class, "onRiveSetupFailed", "onRiveSetupFailed()V", 0);
                    i0Var4.t0(referralMediaViewKt$ReferralMediaViewV3$2$4$1);
                } else {
                    referralMediaViewKt$ReferralMediaViewV3$2$4$1 = objU6;
                    i5 = i6;
                }
                h(fFloatValue, pVar, k0Var, mediaReferralData, function1, (Function0) ((kotlin.reflect.f) referralMediaViewKt$ReferralMediaViewV3$2$4$1), i0Var4, ((i5 << 3) & 896) | ((i5 << 6) & 57344));
                z3 = false;
                z2 = i11;
            } else {
                z2 = i11 == true ? 1 : 0;
                z3 = false;
                i0Var4.j0(1192913048);
            }
            i0Var4.s(z3);
            i0Var4.s(z2);
            i0Var2 = i0Var4;
        } else {
            i0Var3.c0();
            i0Var2 = i0Var3;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(i0Var, k0Var, function1, i2, 11);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, MediaReferralData mediaReferralData, int i2, int i3, boolean z, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.m mVar, int i4) {
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1982112917);
        int i5 = i4 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.i(mediaReferralData) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function0) ? 1048576 : 524288) | (i0Var.i(function2) ? 8388608 : 4194304);
        if (i0Var.Z(i5 & 1, (4793491 & i5) != 4793490)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            String strM = in.swiggy.android.commons.utils.imageutil.g.m(i2, i3, 480, null, mediaReferralData.getThumbnail(), false, true, false, false);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.referral_media_content_desc);
            androidx.compose.ui.q qVarThen = qVar.then(n2.f3607c);
            boolean zI = i0Var.i(view) | i0Var.i(mediaReferralData) | ((458752 & i5) == 131072);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                in.swiggy.android.composer.feature.referral.ui.t tVar = new in.swiggy.android.composer.feature.referral.ui.t(view, mediaReferralData, function1, false, 4);
                i0Var.t0(tVar);
                objU = tVar;
            }
            int i6 = i5 >> 3;
            in.swiggy.android.composer.common.g.g(strM, i2, i3, androidx.compose.ui.layout.o.f7679a, a.f38627a, strA, androidx.compose.foundation.p.i(qVarThen, null, null, z, null, null, (Function0) objU, 24), null, function2, function0, i0Var, (i6 & 896) | (i6 & 112) | 27648 | (234881024 & (i5 << 3)) | ((i5 << 9) & 1879048192), 128);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(qVar, mediaReferralData, i2, i3, z, function1, function0, function2, i4);
        }
    }

    public static final void d(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1611913212);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, eVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_ticket_printer, i0Var, 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 12.0f));
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.toing_printer), TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r6v18, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r6v20, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    public static final void e(h0 h0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        ?? r12;
        ?? r6;
        boolean z;
        final int i3;
        ?? r13;
        boolean z2;
        ?? r7;
        final h0 h0Var2 = h0Var;
        Function1 function2 = function1;
        in.swiggy.android.referral.i0 i0Var = h0Var2.f38235k;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-492258271);
        int i4 = (i0Var2.i(h0Var2) ? 4 : 2) | i2 | (i0Var2.i(function2) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            MediaReferralData mediaReferralData = h0Var2.b;
            DisplayMetrics displayMetrics = ((Resources) i0Var2.k(AndroidCompositionLocals_androidKt.f7933c)).getDisplayMetrics();
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var2.f38226a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            int i5 = displayMetrics.widthPixels;
            boolean zD = i0Var2.d(mediaReferralData.getConfig().getAspectRatio());
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = Float.valueOf(mediaReferralData.getConfig().getAspectRatio() * displayMetrics.widthPixels);
                i0Var2.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            boolean z3 = ((m0) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.composer.feature.referral.data.k0;
            boolean z4 = ((m0) y2VarCollectAsStateWithLifecycle.getValue()) instanceof j0;
            m0 m0Var = (m0) y2VarCollectAsStateWithLifecycle.getValue();
            l0 l0Var = m0Var instanceof l0 ? (l0) m0Var : null;
            in.swiggy.android.rive.p pVar = l0Var != null ? l0Var.f38250a : null;
            m0 m0Var2 = (m0) y2VarCollectAsStateWithLifecycle.getValue();
            boolean zG = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(h0Var2);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new ReferralMediaViewKt$ReferralRiveView$1$1(h0Var2, y2VarCollectAsStateWithLifecycle, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, m0Var2, (Function2) objU2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), fFloatValue / displayMetrics.density);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z3) {
                i0Var2.j0(87240591);
                z = false;
                d(i0Var2, 0);
            } else {
                z = false;
                i0Var2.j0(82126459);
            }
            i0Var2.s(z);
            androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(nVar, z4 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int i6 = (int) fFloatValue;
            h0Var2 = h0Var;
            boolean zI = ((i4 & 112) == 32) | i0Var2.i(h0Var2);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                objU3 = new in.swiggy.android.compose.search.result.l0(20, function2, h0Var2);
                i0Var2.t0(objU3);
            }
            Function1 function3 = (Function1) objU3;
            boolean zI2 = i0Var2.i(h0Var2);
            Object objU4 = i0Var2.U();
            if (zI2 || objU4 == w0Var) {
                final int i7 = 1;
                objU4 = new Function0() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i8 = i7;
                        h0 h0Var3 = h0Var2;
                        switch (i8) {
                            case 0:
                                h0Var3.f38234j.invoke();
                                break;
                            default:
                                h0Var3.f38233i.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU4);
            }
            Function0 function4 = (Function0) objU4;
            boolean zI3 = i0Var2.i(h0Var2);
            Object objU5 = i0Var2.U();
            if (zI3 || objU5 == w0Var) {
                i3 = 0;
                objU5 = new Function0() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i8 = i3;
                        h0 h0Var3 = h0Var2;
                        switch (i8) {
                            case 0:
                                h0Var3.f38234j.invoke();
                                break;
                            default:
                                h0Var3.f38233i.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU5);
            } else {
                i3 = 0;
            }
            int i8 = i3;
            c(qVarJ, mediaReferralData, i5, i6, z4, function3, function4, (Function0) objU5, i0Var2, 0);
            if (pVar != null) {
                i0Var2.j0(87998510);
                if (h0Var2.f38232h) {
                    i0Var2.j0(88034966);
                    ?? r8 = i0Var2;
                    ?? r14 = i8;
                    z2 = true;
                    g(fFloatValue, pVar, h0Var2, mediaReferralData, function2, i0Var, r8, ((i4 << 6) & 896) | (57344 & (i4 << 9)));
                    r8.s(r14);
                    h0Var2 = h0Var;
                    function2 = function1;
                    r7 = r8;
                    r13 = r14;
                } else {
                    ?? r15 = i8;
                    z2 = true;
                    i0Var2.j0(88426806);
                    h0Var2 = h0Var;
                    function2 = function1;
                    ?? r9 = i0Var2;
                    f(fFloatValue, pVar, h0Var2, mediaReferralData, function2, i0Var, r9, ((i4 << 6) & 896) | ((i4 << 9) & 57344));
                    r9.s(r15);
                    r7 = r9;
                    r13 = r15;
                }
            } else {
                i0 i0Var3 = i0Var2;
                r13 = i8;
                z2 = true;
                i0Var3.j0(82126459);
                r7 = i0Var3;
            }
            r7.s(r13);
            r7.s(z2);
            r6 = r7;
            r12 = r13;
        } else {
            r12 = 0;
            i0Var2.c0();
            r6 = i0Var2;
        }
        y1 y1VarW = r6.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(h0Var2, function2, i2, r12);
        }
    }

    public static final void f(float f2, in.swiggy.android.rive.p pVar, h0 h0Var, MediaReferralData mediaReferralData, Function1 function1, in.swiggy.android.referral.i0 i0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function2;
        i0 i0Var2;
        function1.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-839852261);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.i(pVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.i(h0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var3.i(mediaReferralData) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function2 = function1;
            i3 |= i0Var3.i(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var3.i(i0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var3.Z(i3 & 1, (74899 & i3) != 74898)) {
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var3.U();
            if (z || objU2 == w0Var) {
                objU2 = new com.swiggy.android.dw.renderer.compose.view.u(f2, i4);
                i0Var3.t0(objU2);
            }
            Function1 function3 = (Function1) objU2;
            boolean zI = i0Var3.i(pVar) | i0Var3.i(h0Var) | i0Var3.i(mediaReferralData) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072);
            Object objU3 = i0Var3.U();
            if (zI || objU3 == w0Var) {
                androidx.compose.material.z zVar = new androidx.compose.material.z(pVar, h0Var, i0Var, h1Var, mediaReferralData, function2, 3);
                i0Var3.t0(zVar);
                objU3 = zVar;
            }
            i0Var2 = i0Var3;
            androidx.compose.ui.viewinterop.g.a(function3, null, (Function1) objU3, i0Var2, 0, 2);
        } else {
            i0Var2 = i0Var3;
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(f2, pVar, h0Var, mediaReferralData, function1, i0Var, i2, 1);
        }
    }

    public static final void g(final float f2, final in.swiggy.android.rive.p pVar, final h0 h0Var, final MediaReferralData mediaReferralData, Function1 function1, in.swiggy.android.referral.i0 i0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        final Function1 function2;
        in.swiggy.android.referral.i0 i0Var2;
        i0 i0Var3;
        function1.getClass();
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(1352661532);
        if ((i2 & 6) == 0) {
            i3 = (i0Var4.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var4.i(pVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var4.i(h0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var4.i(mediaReferralData) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function2 = function1;
            i3 |= i0Var4.i(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if ((196608 & i2) == 0) {
            i0Var2 = i0Var;
            i3 |= i0Var4.i(i0Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            i0Var2 = i0Var;
        }
        if (i0Var4.Z(i3 & 1, (74899 & i3) != 74898)) {
            boolean zI = ((i3 & 14) == 4) | i0Var4.i(pVar) | i0Var4.i(h0Var) | i0Var4.i(mediaReferralData) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072);
            Object objU = i0Var4.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                final in.swiggy.android.referral.i0 i0Var5 = i0Var2;
                Function1 function3 = new Function1() { // from class: in.swiggy.android.composer.feature.referral.ui.toing.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        in.swiggy.android.rive.p pVar2 = pVar;
                        h0 h0Var2 = h0Var;
                        in.swiggy.android.referral.i0 i0Var6 = i0Var5;
                        float f3 = f2;
                        MediaReferralData mediaReferralData2 = mediaReferralData;
                        Function1 function4 = function2;
                        Context context = (Context) obj;
                        context.getClass();
                        try {
                            RiveAnimationView riveAnimationView = new RiveAnimationView(context, null, 2, null);
                            riveAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) f3));
                            riveAnimationView.setVisibility(8);
                            try {
                                in.swiggy.android.rive.o.g(riveAnimationView);
                                coil3.svg.internal.a aVar = pVar2.f62943a;
                                in.swiggy.android.rive.r rVar = aVar instanceof in.swiggy.android.rive.r ? (in.swiggy.android.rive.r) aVar : null;
                                riveAnimationView.setAssetLoader(null);
                                riveAnimationView.addEventListener(new i(riveAnimationView, h0Var2, mediaReferralData2, function4));
                                if (rVar != null) {
                                    riveAnimationView.setRiveBytes(rVar.b, pVar2.b, pVar2.f62944c, pVar2.f62945d, pVar2.f62946e, pVar2.f62947f, pVar2.f62948g, pVar2.f62949h, pVar2.f62950i);
                                }
                                for (Pair pair : pVar2.f62951j) {
                                    riveAnimationView.setTextRunValue((String) pair.f87263a, (String) pair.b);
                                }
                                HashMap map = new HashMap();
                                map.put("isSuccess", "true");
                                map.put("asset", pVar2.f62953l);
                                pVar2.f62952k.a("rive_render", map);
                                h0Var2.f38228d.invoke("create-ticket");
                                h0Var2.f38230f.invoke(Boolean.TRUE);
                                riveAnimationView.setVisibility(0);
                                return riveAnimationView;
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.k(e2);
                                in.swiggy.android.rive.o.g(riveAnimationView);
                                in.swiggy.android.rive.o.e(pVar2);
                                i0Var6.invoke();
                                return riveAnimationView;
                            }
                        } catch (Throwable th) {
                            in.swiggy.android.commons.utils.w.l("ReferralRiveView", new Exception("RiveAnimationView failed to initialize", th));
                            i0Var6.invoke();
                            View view = new View(context);
                            view.setVisibility(8);
                            return view;
                        }
                    }
                };
                i0Var4.t0(function3);
                objU = function3;
            }
            Function1 function4 = (Function1) objU;
            Object objU2 = i0Var4.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.result.overlays.x(28);
                i0Var4.t0(objU2);
            }
            i0Var3 = i0Var4;
            androidx.compose.ui.viewinterop.g.a(function4, null, (Function1) objU2, i0Var3, 384, 2);
        } else {
            i0Var3 = i0Var4;
            i0Var3.c0();
        }
        y1 y1VarW = i0Var3.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(f2, pVar, h0Var, mediaReferralData, function1, i0Var, i2, 0);
        }
    }

    public static final void h(float f2, in.swiggy.android.rive.p pVar, k0 k0Var, MediaReferralData mediaReferralData, Function1 function1, Function0 function0, androidx.compose.runtime.m mVar, int i2) throws RiveInitializationException {
        int i3;
        k0 k0Var2;
        i0 i0Var;
        byte[] bArrM41constructorimpl;
        boolean z;
        boolean z2;
        Object contain;
        Object referralMediaViewKt$RiveAndroidViewV3$3$1;
        int i4;
        ViewModelInstance viewModelInstance;
        boolean z3;
        function1.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-793971046);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(pVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(k0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(mediaReferralData) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            CommandQueue commandQueueRememberRiveWorker = RememberRiveWorkerKt.rememberRiveWorker(false, i0Var2, 0, 1);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zG = i0Var2.g(pVar);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                coil3.svg.internal.a aVar = pVar.f62943a;
                if (aVar instanceof in.swiggy.android.rive.r) {
                    bArrM41constructorimpl = RiveFileSource.Bytes.m41constructorimpl(((in.swiggy.android.rive.r) aVar).b);
                } else {
                    if (!(aVar instanceof in.swiggy.android.rive.s)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    bArrM41constructorimpl = null;
                }
                objU = bArrM41constructorimpl != null ? RiveFileSource.Bytes.m40boximpl(bArrM41constructorimpl) : null;
                i0Var2.t0(objU);
            }
            RiveFileSource.Bytes bytes = (RiveFileSource.Bytes) objU;
            byte[] bArrM46unboximpl = bytes != null ? bytes.m46unboximpl() : null;
            if (bArrM46unboximpl != null) {
                i0Var2.j0(-805839214);
                Result<RiveFile> resultRememberRiveFile = RiveFileKt.rememberRiveFile(RiveFileSource.Bytes.m40boximpl(bArrM46unboximpl), commandQueueRememberRiveWorker, i0Var2, CommandQueue.$stable << 3);
                if (resultRememberRiveFile instanceof Result.Error) {
                    i0Var2.j0(-805830565);
                    HashMap map = new HashMap();
                    map.put("isSuccess", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    map.put("asset", pVar.f62953l);
                    pVar.f62952k.a("rive_render", map);
                    Unit unit = Unit.f87273a;
                    boolean z4 = (i3 & 458752) == 131072;
                    Object objU2 = i0Var2.U();
                    if (z4 || objU2 == w0Var) {
                        objU2 = new ReferralMediaViewKt$RiveAndroidViewV3$1$1(function0, null);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU2);
                    z2 = false;
                    i0Var2.s(false);
                } else {
                    z2 = false;
                    if (Intrinsics.e(resultRememberRiveFile, Result.Loading.INSTANCE)) {
                        i0Var2.j0(-805662793);
                        i0Var2.s(false);
                    } else {
                        if (!(resultRememberRiveFile instanceof Result.Success)) {
                            throw defpackage.w.y(1498025840, i0Var2, false);
                        }
                        i0Var2.j0(-805496447);
                        RiveFile riveFile = (RiveFile) ((Result.Success) resultRememberRiveFile).getValue();
                        String str = pVar.b;
                        Fit fit = pVar.f62948g;
                        Artboard artboardRememberArtboard = ArtboardKt.rememberArtboard(riveFile, str, i0Var2, 0, 0);
                        boolean zE = i0Var2.e(fit.ordinal());
                        Object objU3 = i0Var2.U();
                        if (zE || objU3 == w0Var) {
                            switch (k.f38653a[fit.ordinal()]) {
                                case 1:
                                    contain = app.rive.Fit.Fill.INSTANCE;
                                    break;
                                case 2:
                                    contain = new app.rive.Fit.Contain(null, 1, null);
                                    break;
                                case 3:
                                    contain = new app.rive.Fit.Cover(null, 1, null);
                                    break;
                                case 4:
                                    contain = new app.rive.Fit.FitWidth(null, 1, null);
                                    break;
                                case 5:
                                    contain = new app.rive.Fit.FitHeight(null, 1, null);
                                    break;
                                case 6:
                                    contain = new app.rive.Fit.None(null, 1, null);
                                    break;
                                case 7:
                                    contain = new app.rive.Fit.ScaleDown(null, 1, null);
                                    break;
                                case 8:
                                    contain = new app.rive.Fit.Layout(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, null);
                                    break;
                                default:
                                    androidx.work.impl.model.p.j();
                                    return;
                            }
                            objU3 = contain;
                            i0Var2.t0(objU3);
                        }
                        app.rive.Fit fit2 = (app.rive.Fit) objU3;
                        ViewModelInstance viewModelInstanceRememberViewModelInstance = ViewModelInstanceKt.rememberViewModelInstance(riveFile, ViewModelSource.DefaultForArtboard.m89defaultInstanceimpl(ViewModelSource.DefaultForArtboard.m88constructorimpl(artboardRememberArtboard)), i0Var2, 0, 0);
                        List list = pVar.f62951j;
                        boolean zI = i0Var2.i(pVar) | i0Var2.i(viewModelInstanceRememberViewModelInstance);
                        Object objU4 = i0Var2.U();
                        if (zI || objU4 == w0Var) {
                            objU4 = new ReferralMediaViewKt$RiveAndroidViewV3$2$1(pVar, viewModelInstanceRememberViewModelInstance, null);
                            i0Var2.t0(objU4);
                        }
                        int i5 = ViewModelInstance.$stable;
                        androidx.compose.runtime.j.i(viewModelInstanceRememberViewModelInstance, list, (Function2) objU4, i0Var2);
                        int i6 = i3 & 896;
                        boolean zI2 = ((i3 & 57344) == 16384) | i0Var2.i(viewModelInstanceRememberViewModelInstance) | i0Var2.i(view) | i0Var2.i(mediaReferralData) | (i6 == 256);
                        Object objU5 = i0Var2.U();
                        if (zI2 || objU5 == w0Var) {
                            i4 = i6;
                            viewModelInstance = viewModelInstanceRememberViewModelInstance;
                            k0Var2 = k0Var;
                            z3 = true;
                            referralMediaViewKt$RiveAndroidViewV3$3$1 = new ReferralMediaViewKt$RiveAndroidViewV3$3$1(mediaReferralData, viewModelInstance, view, k0Var2, function1, null);
                            i0Var2.t0(referralMediaViewKt$RiveAndroidViewV3$3$1);
                        } else {
                            k0Var2 = k0Var;
                            referralMediaViewKt$RiveAndroidViewV3$3$1 = objU5;
                            viewModelInstance = viewModelInstanceRememberViewModelInstance;
                            i4 = i6;
                            z3 = true;
                        }
                        androidx.compose.runtime.j.g(i0Var2, viewModelInstance, (Function2) referralMediaViewKt$RiveAndroidViewV3$3$1);
                        Unit unit2 = Unit.f87273a;
                        boolean zI3 = i0Var2.i(pVar) | (i4 == 256 ? z3 : false);
                        Object objU6 = i0Var2.U();
                        if (zI3 || objU6 == w0Var) {
                            objU6 = new ReferralMediaViewKt$RiveAndroidViewV3$4$1(pVar, k0Var2, null);
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.runtime.j.g(i0Var2, unit2, (Function2) objU6);
                        androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), f2);
                        Object objU7 = i0Var2.U();
                        if (objU7 == w0Var) {
                            objU7 = new in.swiggy.android.compose.search.result.overlays.x(27);
                            i0Var2.t0(objU7);
                        }
                        z = false;
                        RiveKt.Rive(riveFile, androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU7), false, artboardRememberArtboard, null, viewModelInstance, fit2, 0, null, null, i0Var2, (Artboard.$stable << 9) | (i5 << 15) | (app.rive.Fit.$stable << 18), 916);
                        i0Var = i0Var2;
                        i0Var.s(false);
                    }
                }
                z = z2;
                k0Var2 = k0Var;
                i0Var = i0Var2;
            } else {
                k0Var2 = k0Var;
                i0Var = i0Var2;
                z = false;
                i0Var.j0(-824228600);
            }
            i0Var.s(z);
        } else {
            k0Var2 = k0Var;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(f2, pVar, k0Var2, mediaReferralData, function1, function0, i2, 2);
        }
    }

    public static final void i(String str, Function1 function1, Function1 function2) {
        if (Intrinsics.e(str, "create_ticket")) {
            function2.invoke("create-ticket");
            function1.invoke("share-ticket");
        }
    }
}
