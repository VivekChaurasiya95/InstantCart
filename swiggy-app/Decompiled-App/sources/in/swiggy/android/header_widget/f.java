package in.swiggy.android.header_widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.g2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.r;
import androidx.databinding.ObservableField;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.work.impl.model.p;
import app.rive.Result;
import coil.request.k;
import coil.request.s;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.activities.z;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.header_widget.analytics.PmmHeaderAnalyticsEvent$Interaction;
import in.swiggy.android.header_widget.data.GlobalPMMHeaderTitleType;
import in.swiggy.android.header_widget.data.PmmAnimationSequence;
import in.swiggy.android.header_widget.data.PmmVisualState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:288:0x0616  */
    /* JADX WARN: Code duplicated, block: B:430:0x088c  */
    /* JADX WARN: Code duplicated, block: B:432:0x0890  */
    /* JADX WARN: Code duplicated, block: B:433:0x0893  */
    /* JADX WARN: Code duplicated, block: B:438:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:442:0x08da  */
    /* JADX WARN: Code duplicated, block: B:445:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:447:0x08f5  */
    /* JADX WARN: Code duplicated, block: B:451:0x0908  */
    /* JADX WARN: Code duplicated, block: B:454:0x0918  */
    /* JADX WARN: Code duplicated, block: B:456:0x092a  */
    /* JADX WARN: Code duplicated, block: B:457:0x092d  */
    /* JADX WARN: Code duplicated, block: B:459:0x094b  */
    /* JADX WARN: Code duplicated, block: B:462:0x0977  */
    /* JADX WARN: Code duplicated, block: B:463:0x0979  */
    /* JADX WARN: Code duplicated, block: B:465:0x097c  */
    /* JADX WARN: Code duplicated, block: B:468:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:470:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:473:0x09df  */
    /* JADX WARN: Code duplicated, block: B:479:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:483:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:486:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:490:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:500:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:510:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:511:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:517:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:520:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:521:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:527:0x0aef  */
    /* JADX WARN: Code duplicated, block: B:531:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:534:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:535:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:541:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:544:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:551:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:555:0x0b8c  */
    /* JADX WARN: Code duplicated, block: B:561:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:565:0x0bbd  */
    public static final void a(p0 p0Var, Function0 function0, p0 p0Var2, p0 p0Var3, ObservableField observableField, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, Function1 function10, Function1 function11, Function1 function12, Function2 function13, final in.swiggy.android.header_widget.analytics.b bVar, int i2, boolean z, boolean z2, m mVar, int i3) {
        Function1 function14;
        i0 i0Var;
        Function0 function15;
        int i4;
        Function1 function16;
        h1 h1VarA0;
        h1 h1Var;
        h1 h1VarA1;
        ContextThemeWrapper contextThemeWrapper;
        h1 h1VarO;
        y2 y2VarCollectAsStateWithLifecycle;
        g gVar;
        String str;
        long jW;
        long jW2;
        int iO;
        in.swiggy.android.tejas.feature.header.model.b bVar2;
        String strA;
        Result.Loading loading;
        long j2;
        in.swiggy.android.header_widget.data.c cVar;
        Result.Loading loading2;
        Result.Loading loading3;
        PmmAnimationSequence pmmAnimationSequence;
        in.swiggy.android.tejas.feature.header.model.d dVar;
        AnimationSequence animationSequenceB;
        boolean z3;
        boolean z4;
        Object objU;
        h1 h1Var2;
        boolean zI;
        Object objU2;
        boolean zG;
        Object objU3;
        Integer numValueOf;
        boolean zI2;
        Object objU4;
        String string;
        StringBuilder sb;
        boolean z5;
        String string2;
        float fD;
        Object objU5;
        h1 h1Var3;
        boolean zG2;
        Object objU6;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objU7;
        boolean z9;
        boolean z10;
        Object objU8;
        final int i5;
        int i6;
        int i7;
        Object objU9;
        int i8;
        int i9;
        Object objU10;
        final int i10;
        boolean zI3;
        Object objU11;
        int i11;
        int i12;
        Object objU12;
        int i13;
        int i14;
        Object objU13;
        boolean z11;
        boolean z12;
        Object objU14;
        boolean zI4;
        Object objU15;
        String str2;
        String str3;
        PmmVisualState pmmVisualState;
        in.swiggy.android.tejas.feature.header.model.g gVarE;
        in.swiggy.android.tejas.feature.header.model.g gVarE2;
        in.swiggy.android.tejas.feature.header.model.f fVarC;
        in.swiggy.android.tejas.feature.header.model.e eVarE;
        BottomBarBackgroundDetails selectedBackgroundDetails;
        final Function0 function17 = function1;
        final Function0 function18 = function3;
        p0Var.getClass();
        p0Var2.getClass();
        p0Var3.getClass();
        observableField.getClass();
        bVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(495940412);
        int i15 = i3 | (i0Var2.i(p0Var) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(p0Var2) ? 256 : 128) | (i0Var2.i(p0Var3) ? 2048 : 1024) | (i0Var2.i(observableField) ? 16384 : 8192);
        boolean zI5 = i0Var2.i(function17);
        int i16 = Streams.DEFAULT_BUFFER_SIZE;
        int i17 = i15 | (zI5 ? 131072 : 65536) | (i0Var2.i(function2) ? 1048576 : 524288) | (i0Var2.i(function18) ? 8388608 : 4194304) | (i0Var2.i(function4) ? 67108864 : 33554432) | (i0Var2.i(function5) ? 536870912 : 268435456);
        int i18 = (i0Var2.i(function6) ? 4 : 2) | (i0Var2.i(function7) ? 32 : 16) | (i0Var2.i(function8) ? 256 : 128) | (i0Var2.i(function9) ? 2048 : 1024) | (i0Var2.i(function10) ? 16384 : 8192);
        if (i0Var2.i(function11)) {
            i16 = 131072;
        }
        int i19 = i18 | i16 | (i0Var2.i(function12) ? 1048576 : 524288) | (i0Var2.i(function13) ? 8388608 : 4194304) | (i0Var2.i(bVar) ? 67108864 : 33554432) | (i0Var2.e(i2) ? 536870912 : 268435456);
        int i20 = (i0Var2.h(z) ? 4 : 2) | (i0Var2.g(in.swiggy.android.header_widget.tooltip_manager.a.f51821a) ? 32 : 16) | (i0Var2.h(z2) ? 256 : 128);
        if (i0Var2.Z(i17 & 1, ((i17 & 306783379) == 306783378 && (i19 & 306783379) == 306783378 && (i20 & 147) == 146) ? false : true)) {
            in.swiggy.android.commonapp_kit.feature.header.g gVar2 = (in.swiggy.android.commonapp_kit.feature.header.g) FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, i17 & 14, 7).getValue();
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b());
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(p0Var2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, (i17 >> 6) & 14, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(p0Var3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, (i17 >> 9) & 14, 7);
            in.swiggy.android.commonapp_kit.feature.header.h hVar = (in.swiggy.android.commonapp_kit.feature.header.h) function0.invoke();
            ObservableField observableField2 = hVar != null ? ((in.swiggy.android.discovery.viewmodels.i) hVar).Q : null;
            if (observableField2 == null) {
                i0Var2.j0(-125223565);
                i0Var2.v();
                h1VarA0 = null;
            } else {
                i0Var2.j0(-142586802);
                h1VarA0 = in.swiggy.android.nux.fragments.b.a0(observableField2, i0Var2);
                i0Var2.v();
            }
            h1 h1Var4 = h1VarA0;
            w0 w0Var = l.f6605a;
            if (h1Var4 == null) {
                i0Var2.j0(-125201337);
                Object objU16 = i0Var2.U();
                if (objU16 == w0Var) {
                    objU16 = t.p("");
                    i0Var2.t0(objU16);
                }
                h1Var = (h1) objU16;
                i0Var2.v();
            } else {
                i0Var2.j0(-142587914);
                i0Var2.v();
                h1Var = h1Var4;
            }
            h1 h1Var5 = h1Var;
            ObservableField observableField3 = hVar != null ? ((in.swiggy.android.discovery.viewmodels.i) hVar).R : null;
            if (observableField3 == null) {
                i0Var2.j0(-125102541);
                i0Var2.v();
                h1VarA1 = null;
            } else {
                i0Var2.j0(-142582898);
                h1VarA1 = in.swiggy.android.nux.fragments.b.a0(observableField3, i0Var2);
                i0Var2.v();
            }
            if (h1VarA1 == null) {
                i0Var2.j0(-125080313);
                Object objU17 = i0Var2.U();
                if (objU17 == w0Var) {
                    objU17 = t.p("");
                    i0Var2.t0(objU17);
                }
                h1VarA1 = (h1) objU17;
            } else {
                i0Var2.j0(-142584165);
            }
            i0Var2.v();
            int i21 = i17 >> 12;
            observableField.getClass();
            Object objE = observableField.e();
            h1 h1Var6 = h1VarA1;
            Object objU18 = i0Var2.U();
            if (objU18 == w0Var) {
                objU18 = t.p(objE);
                i0Var2.t0(objU18);
            }
            h1 h1Var7 = (h1) objU18;
            boolean zI6 = i0Var2.i(observableField);
            Object objU19 = i0Var2.U();
            if (zI6 || objU19 == w0Var) {
                objU19 = new h(observableField, h1Var7, 1);
                i0Var2.t0(objU19);
            }
            androidx.compose.runtime.j.e(h1Var7, (Function1) objU19, i0Var2);
            BusinessLine businessLineB = b(y2VarCollectAsStateWithLifecycle2);
            boolean zE = ((i20 & 896) == 256) | i0Var2.e(businessLineB == null ? -1 : businessLineB.ordinal()) | i0Var2.g(context);
            Object objU20 = i0Var2.U();
            if (zE || objU20 == w0Var) {
                if (b(y2VarCollectAsStateWithLifecycle2) == BusinessLine.Dineout) {
                    ThemeType themeType = z2 ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                    themeType.getClass();
                    int i22 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                    contextThemeWrapper = new ContextThemeWrapper(context, i22 != 1 ? i22 != 2 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark : q.Theme_Swiggy_Dineout_Light);
                } else {
                    contextThemeWrapper = null;
                }
                i0Var2.t0(contextThemeWrapper);
                objU20 = contextThemeWrapper;
            }
            ContextThemeWrapper contextThemeWrapper2 = (ContextThemeWrapper) objU20;
            BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) h1Var7.getValue();
            Integer numC = c(contextThemeWrapper2, bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.getSelectedTextColor() : null, null);
            BottomBarItemThemeConfig bottomBarItemThemeConfig2 = (BottomBarItemThemeConfig) h1Var7.getValue();
            Integer numC2 = c(contextThemeWrapper2, (bottomBarItemThemeConfig2 == null || (selectedBackgroundDetails = bottomBarItemThemeConfig2.getSelectedBackgroundDetails()) == null) ? null : selectedBackgroundDetails.getColor(), null);
            MutableLiveData mutableLiveData = hVar != null ? ((in.swiggy.android.discovery.viewmodels.i) hVar).F : null;
            if (mutableLiveData == null) {
                i0Var2.j0(-123940816);
                i0Var2.v();
                h1VarO = null;
            } else {
                i0Var2.j0(-142545423);
                h1VarO = coil3.network.g.O(mutableLiveData, Boolean.FALSE, i0Var2, 48);
                i0Var2.v();
            }
            if (h1VarO == null) {
                i0Var2.j0(-123907676);
                Object objU21 = i0Var2.U();
                if (objU21 == w0Var) {
                    objU21 = t.p(Boolean.FALSE);
                    i0Var2.t0(objU21);
                }
                h1VarO = (h1) objU21;
                i0Var2.v();
            } else {
                i0Var2.j0(-142546555);
                i0Var2.v();
            }
            e0 e0Var = hVar != null ? ((in.swiggy.android.discovery.viewmodels.i) hVar).v0 : null;
            if (e0Var == null) {
                i0Var2.j0(-123822520);
                i0Var2.v();
                y2VarCollectAsStateWithLifecycle = null;
            } else {
                i0Var2.j0(-142541607);
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                i0Var2.v();
            }
            if (y2VarCollectAsStateWithLifecycle == null) {
                i0Var2.j0(-123781382);
                Object objU22 = i0Var2.U();
                if (objU22 == w0Var) {
                    objU22 = t.p(new in.swiggy.android.commonapp_kit.feature.header.a((Boolean) null, (String) null, (String) null, 15));
                    i0Var2.t0(objU22);
                }
                y2VarCollectAsStateWithLifecycle = (h1) objU22;
                i0Var2.v();
            } else {
                h1VarO = h1VarO;
                i0Var2.j0(-142542326);
                i0Var2.v();
            }
            BusinessLine businessLineB2 = b(y2VarCollectAsStateWithLifecycle2);
            in.swiggy.android.commonapp_kit.feature.header.a aVar = (in.swiggy.android.commonapp_kit.feature.header.a) y2VarCollectAsStateWithLifecycle.getValue();
            aVar.getClass();
            y2 y2Var = y2VarCollectAsStateWithLifecycle;
            boolean z13 = businessLineB2 == BusinessLine.Instamart && Intrinsics.e(aVar.b, Boolean.TRUE) && aVar.f31832c != null;
            BusinessLine businessLineB3 = b(y2VarCollectAsStateWithLifecycle2);
            in.swiggy.android.commonapp_kit.feature.header.a aVar2 = (in.swiggy.android.commonapp_kit.feature.header.a) y2Var.getValue();
            boolean zBooleanValue = ((Boolean) h1VarO.getValue()).booleanValue();
            boolean z14 = z13;
            String str4 = (String) h1Var5.getValue();
            String str5 = (String) h1Var6.getValue();
            String string3 = context.getResources().getString(j.location_defaulting_error_title);
            string3.getClass();
            String string4 = context.getResources().getString(j.location_defaulting_error_subtitle);
            string4.getClass();
            aVar2.getClass();
            str4.getClass();
            str5.getClass();
            string3.getClass();
            string4.getClass();
            if (zBooleanValue) {
                gVar = new g(string3, string4);
            } else if (businessLineB3 == BusinessLine.Instamart && Intrinsics.e(aVar2.b, Boolean.TRUE) && (str = aVar2.f31832c) != null) {
                String str6 = aVar2.f31833d;
                if (str6 == null) {
                    str6 = "";
                }
                gVar = new g(StringsKt.u0(str + " " + str6).toString(), w.n("To ", str4, ComposeSessionReplayConstants.Formats.COLON_SPACE, str5));
            } else {
                gVar = new g(str4, str5);
            }
            boolean z15 = b(y2VarCollectAsStateWithLifecycle2) == BusinessLine.Dineout;
            boolean z16 = z15 && z2;
            if (b(y2VarCollectAsStateWithLifecycle2) == BusinessLine.Events) {
                i0Var2.j0(-142511359);
                i0Var2.v();
                int i23 = a0.f7016l;
                jW = com.google.android.material.shape.e.w();
            } else if (z15) {
                i0Var2.j0(-142509873);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jW = wVar.B();
                i0Var2.v();
            } else if (numC != null) {
                i0Var2.j0(-142508044);
                i0Var2.v();
                jW = androidx.compose.ui.graphics.i0.b(numC.intValue());
            } else if (((Boolean) y2VarCollectAsStateWithLifecycle3.getValue()).booleanValue()) {
                i0Var2.j0(-142506335);
                i0Var2.v();
                int i24 = a0.f7016l;
                jW = com.google.android.material.shape.e.w();
            } else {
                i0Var2.j0(-142505439);
                i0Var2.v();
                int i25 = a0.f7016l;
                jW = a0.b;
            }
            i0 i0Var3 = i0Var2;
            long j3 = jW;
            float f2 = 0.12f;
            if (z16) {
                iO = androidx.compose.ui.graphics.i0.o(a0.c(0.12f, j3, 14));
                gVar = gVar;
                i0Var3 = i0Var3;
            } else {
                if (((Boolean) y2VarCollectAsStateWithLifecycle3.getValue()).booleanValue()) {
                    int i26 = a0.f7016l;
                    jW2 = com.google.android.material.shape.e.w();
                } else {
                    int i27 = a0.f7016l;
                    jW2 = a0.b;
                    f2 = 0.06f;
                }
                iO = androidx.compose.ui.graphics.i0.o(a0.c(f2, jW2, 14));
            }
            BottomBarItemThemeConfig bottomBarItemThemeConfig3 = (BottomBarItemThemeConfig) h1Var7.getValue();
            Integer numC3 = c(contextThemeWrapper2, bottomBarItemThemeConfig3 != null ? bottomBarItemThemeConfig3.getBackgroundOverlayColor() : null, Integer.valueOf(iO));
            if (numC3 != null) {
                iO = numC3.intValue();
            }
            long jB = androidx.compose.ui.graphics.i0.b(iO);
            BusinessLine businessLineB4 = b(y2VarCollectAsStateWithLifecycle2);
            GlobalPMMHeaderTitleType globalPMMHeaderTitleType = (businessLineB4 != null ? e.f51814a[businessLineB4.ordinal()] : -1) == 1 ? GlobalPMMHeaderTitleType.INSTAMART : GlobalPMMHeaderTitleType.DEFAULT;
            boolean z17 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.e;
            in.swiggy.android.commonapp_kit.feature.header.e eVar = z17 ? (in.swiggy.android.commonapp_kit.feature.header.e) gVar2 : null;
            in.swiggy.android.tejas.feature.header.model.d dVarB = eVar != null ? eVar.b() : null;
            in.swiggy.android.header_widget.data.b bVar3 = (dVarB == null || (eVarE = dVarB.e()) == null) ? null : new in.swiggy.android.header_widget.data.b(eVarE.c(), eVarE.a(), eVarE.b());
            boolean z18 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.d;
            if (!z18) {
                boolean z19 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c;
            }
            if (z18) {
                strA = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).f31838a.a();
            } else if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                strA = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).f31835a.a();
            } else if (z17) {
                in.swiggy.android.tejas.feature.header.model.b bVarC = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar2).b().c();
                if (bVarC != null) {
                    strA = bVarC.a();
                } else {
                    strA = null;
                }
            } else if (!(gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.f) || (bVar2 = ((in.swiggy.android.commonapp_kit.feature.header.f) gVar2).b) == null) {
                strA = null;
            } else {
                strA = bVar2.a();
            }
            in.swiggy.android.commonapp_kit.feature.header.f fVar = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.f ? (in.swiggy.android.commonapp_kit.feature.header.f) gVar2 : null;
            String strA2 = (fVar == null || (gVarE2 = fVar.e()) == null || (fVarC = gVarE2.c()) == null) ? null : ((Boolean) y2VarCollectAsStateWithLifecycle3.getValue()).booleanValue() ? fVarC.a() : fVarC.b();
            String strB = (fVar == null || (gVarE = fVar.e()) == null) ? null : gVarE.b();
            boolean z20 = z15;
            i0 i0Var4 = i0Var3;
            boolean zG3 = i0Var4.g(strB) | i0Var4.i(hVar) | i0Var4.i(context);
            Object objU23 = i0Var4.U();
            if (zG3 || objU23 == w0Var) {
                loading = null;
                objU23 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$surgeIconDrawable$2$1(strB, hVar, context, null);
                i0Var4.t0(objU23);
            } else {
                loading = null;
            }
            in.swiggy.android.commonapp_kit.feature.header.f fVar2 = fVar;
            in.swiggy.android.header_widget.data.c cVar2 = fVar2 != null ? new in.swiggy.android.header_widget.data.c(fVar2.e().a(), fVar2.e().d(), (Drawable) t.s(loading, strB, (Function2) objU23, i0Var4, 6).getValue(), fVar2.d(), fVar2.b(), numC2) : null;
            boolean zG4 = ((i19 & 57344) == 16384) | i0Var4.g(strA2);
            Object objU24 = i0Var4.U();
            if (zG4 || objU24 == w0Var) {
                objU24 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$10$1(function10, strA2, null);
                i0Var4.t0(objU24);
            }
            androidx.compose.runtime.j.g(i0Var4, strA2, (Function2) objU24);
            Boolean boolValueOf = Boolean.valueOf(cVar2 == null);
            boolean zI7 = ((i19 & 458752) == 131072) | i0Var4.i(cVar2);
            Object objU25 = i0Var4.U();
            if (zI7 || objU25 == w0Var) {
                objU25 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$11$1(cVar2, function11, null);
                i0Var4.t0(objU25);
            }
            androidx.compose.runtime.j.g(i0Var4, boolValueOf, (Function2) objU25);
            Boolean boolValueOf2 = Boolean.valueOf(cVar2 != null);
            a0 a0VarA = a0.a(j3);
            boolean zI8 = ((i19 & 3670016) == 1048576) | i0Var4.i(cVar2) | i0Var4.f(j3);
            Object objU26 = i0Var4.U();
            if (zI8 || objU26 == w0Var) {
                in.swiggy.android.header_widget.data.c cVar3 = cVar2;
                j2 = j3;
                objU26 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$12$1(cVar3, function12, j2, null);
                cVar = cVar3;
                i0Var4.t0(objU26);
            } else {
                cVar = cVar2;
                j2 = j3;
            }
            androidx.compose.runtime.j.i(boolValueOf2, a0VarA, (Function2) objU26, i0Var4);
            boolean zG5 = i0Var4.g(strA) | i0Var4.i(hVar) | i0Var4.i(context);
            Object objU27 = i0Var4.U();
            if (zG5 || objU27 == w0Var) {
                loading2 = null;
                objU27 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$pmmIconDrawable$2$1(strA, hVar, context, null);
                i0Var4.t0(objU27);
            } else {
                loading2 = null;
            }
            h1 h1VarS = t.s(loading2, strA, (Function2) objU27, i0Var4, 6);
            in.swiggy.android.tejas.feature.header.model.a aVarA = gVar2.a();
            String strA3 = aVarA != null ? aVarA.a() : null;
            boolean zG6 = i0Var4.g(strA3) | i0Var4.i(hVar) | i0Var4.i(context);
            Object objU28 = i0Var4.U();
            if (zG6 || objU28 == w0Var) {
                loading3 = null;
                objU28 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$profileIconDrawable$2$1(strA3, hVar, context, null);
                i0Var4.t0(objU28);
            } else {
                loading3 = null;
            }
            h1 h1VarS2 = t.s(loading3, strA3, (Function2) objU28, i0Var4, 6);
            boolean z21 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.d;
            List listB = z21 ? ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).f31838a.b() : gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c ? ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).f31835a.b() : kotlin.collections.a0.g();
            boolean z22 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.f;
            if (!z22) {
                boolean z23 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.d;
                if (z23) {
                    dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).b;
                } else if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                    dVar = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).b;
                } else {
                    pmmAnimationSequence = PmmAnimationSequence.NONE;
                }
                if (dVar != null && (animationSequenceB = dVar.b()) != null) {
                    boolean z24 = !z23 ? !(gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) || ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).f31835a.b().isEmpty() : ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).f31838a.b().isEmpty();
                    switch (e.f51815c[animationSequenceB.ordinal()]) {
                        case 1:
                        case 2:
                            pmmAnimationSequence = PmmAnimationSequence.LOGO_ELONGATED;
                            break;
                        case 3:
                        case 4:
                            pmmAnimationSequence = PmmAnimationSequence.LOGO_ELONGATED_LOGO;
                            break;
                        case 5:
                            pmmAnimationSequence = PmmAnimationSequence.LOGO_STANDALONE;
                            break;
                        case 6:
                            pmmAnimationSequence = !z24 ? PmmAnimationSequence.LOGO_STANDALONE : PmmAnimationSequence.ELONGATED_STANDALONE;
                            break;
                        default:
                            p.j();
                            pmmAnimationSequence = null;
                            break;
                    }
                } else {
                    pmmAnimationSequence = PmmAnimationSequence.NONE;
                }
            } else {
                pmmAnimationSequence = ((in.swiggy.android.commonapp_kit.feature.header.f) gVar2).b != null ? PmmAnimationSequence.LOGO_STANDALONE : PmmAnimationSequence.NONE;
            }
            PmmAnimationSequence pmmAnimationSequence2 = pmmAnimationSequence;
            if (z21) {
                z4 = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).f31840d;
            } else {
                if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                    z4 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).f31837d;
                } else {
                    z3 = z22;
                }
                objU = i0Var4.U();
                if (objU == w0Var) {
                    if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                        pmmVisualState = PmmVisualState.ELONGATED;
                    } else {
                        pmmVisualState = PmmVisualState.LOGO;
                    }
                    objU = t.p(pmmVisualState);
                    i0Var4.t0(objU);
                }
                h1Var2 = (h1) objU;
                BusinessLine businessLineB5 = b(y2VarCollectAsStateWithLifecycle2);
                zI = i0Var4.i(bVar) | i0Var4.i(gVar2);
                objU2 = i0Var4.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$13$1(bVar, gVar2, null);
                    i0Var4.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var4, businessLineB5, (Function2) objU2);
                Drawable drawable = (Drawable) h1VarS2.getValue();
                zG = i0Var4.g(h1VarS2) | i0Var4.i(bVar);
                objU3 = i0Var4.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$14$1(bVar, h1VarS2, null);
                    i0Var4.t0(objU3);
                }
                androidx.compose.runtime.j.g(i0Var4, drawable, (Function2) objU3);
                if (fVar2 != null) {
                    numValueOf = Integer.valueOf(fVar2.b());
                } else {
                    numValueOf = null;
                }
                zI2 = i0Var4.i(fVar2) | i0Var4.i(bVar);
                objU4 = i0Var4.U();
                if (zI2 || objU4 == w0Var) {
                    objU4 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$15$1(fVar2, bVar, null);
                    i0Var4.t0(objU4);
                }
                androidx.compose.runtime.j.g(i0Var4, numValueOf, (Function2) objU4);
                if (z14) {
                    String str7 = ((in.swiggy.android.commonapp_kit.feature.header.a) y2Var.getValue()).f31832c;
                    str2 = ((in.swiggy.android.commonapp_kit.feature.header.a) y2Var.getValue()).f31833d;
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    string = StringsKt.u0(str7 + " " + str3).toString();
                } else {
                    string = "";
                }
                sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder("Selected address is ");
                g gVar3 = gVar;
                String str8 = gVar3.f51816a;
                sb2.append(str8);
                sb2.append(", ");
                String str9 = gVar3.b;
                sb2.append(str9);
                sb.append(sb2.toString());
                if (string.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    sb.append(", delivery in ".concat(string));
                }
                string2 = sb.toString();
                Drawable drawable2 = (Drawable) h1VarS.getValue();
                Drawable drawable3 = (Drawable) h1VarS2.getValue();
                boolean zBooleanValue2 = ((Boolean) h1VarO.getValue()).booleanValue();
                if (z) {
                    i0Var4.j0(-142275842);
                    i0Var4.v();
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    i0Var4.j0(-142273327);
                    WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
                    fD = z2.h(com.moengage.core.internal.utils.a.q(i0Var4).f3697f, i0Var4).d();
                    i0Var4.v();
                }
                in.swiggy.android.header_widget.data.a aVar3 = new in.swiggy.android.header_widget.data.a(str8, str9, globalPMMHeaderTitleType, listB, drawable2, drawable3, j2, jB, pmmAnimationSequence2, z3, zBooleanValue2, numC, numC2, z17, bVar3, cVar, fD);
                objU5 = i0Var4.U();
                if (objU5 == w0Var) {
                    objU5 = t.p(Boolean.FALSE);
                    i0Var4.t0(objU5);
                }
                h1Var3 = (h1) objU5;
                androidx.compose.ui.q qVarD = n.b;
                if (z20 || z17 || cVar != null) {
                    i0Var4.j0(-113165246);
                    i0Var4.v();
                } else {
                    i0Var4.j0(-113283821);
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var4.s(false);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar2.K1(), androidx.compose.ui.graphics.i0.b);
                    i0Var4.v();
                }
                zG2 = i0Var4.g(string2);
                objU6 = i0Var4.U();
                if (zG2 || objU6 == w0Var) {
                    objU6 = new c(string2, 0);
                    i0Var4.t0(objU6);
                }
                androidx.compose.ui.q qVarB = r.b(qVarD, false, (Function1) objU6);
                if ((i19 & 1879048192) == 536870912) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i19 & 29360128) == 8388608) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | z6;
                objU7 = i0Var4.U();
                if (!z8 || objU7 == w0Var) {
                    i4 = i2;
                    objU7 = new g2(i4, function13, h1Var3, 9);
                    i0Var4.t0(objU7);
                } else {
                    i4 = i2;
                }
                androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU7);
                boolean zI9 = i0Var4.i(bVar);
                if ((i17 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zI9 | z9;
                objU8 = i0Var4.U();
                if (!z10 || objU8 == w0Var) {
                    function17 = function1;
                    i5 = 0;
                    objU8 = new Function0() { // from class: in.swiggy.android.header_widget.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i28 = i5;
                            Function0 function19 = function17;
                            in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                            switch (i28) {
                                case 0:
                                    bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                    function19.invoke();
                                    break;
                                default:
                                    bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                    function19.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var4.t0(objU8);
                } else {
                    function17 = function1;
                    i5 = 0;
                }
                Function0 function19 = (Function0) objU8;
                int i28 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
                if ((i17 & 3670016) == 1048576) {
                    i6 = 1;
                } else {
                    i6 = i5;
                }
                i7 = i28 | i6;
                objU9 = i0Var4.U();
                if (i7 == 0 || objU9 == w0Var) {
                    objU9 = new j0(gVar2, function2, h1Var2, bVar, 29);
                    i0Var4.t0(objU9);
                }
                Function0 function20 = (Function0) objU9;
                boolean zI10 = i0Var4.i(bVar);
                if ((i17 & 29360128) == 8388608) {
                    i8 = 1;
                } else {
                    i8 = i5;
                }
                i9 = i8 | (zI10 ? 1 : 0);
                objU10 = i0Var4.U();
                if (i9 == 0 || objU10 == w0Var) {
                    i10 = 1;
                    function18 = function3;
                    objU10 = new Function0() { // from class: in.swiggy.android.header_widget.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i29 = i10;
                            Function0 function110 = function18;
                            in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                            switch (i29) {
                                case 0:
                                    bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                    function110.invoke();
                                    break;
                                default:
                                    bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                    function110.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var4.t0(objU10);
                } else {
                    i10 = 1;
                    function18 = function3;
                }
                Function0 function21 = (Function0) objU10;
                zI3 = i0Var4.i(gVar2) | i0Var4.i(bVar);
                objU11 = i0Var4.U();
                if (zI3 || objU11 == w0Var) {
                    objU11 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(8, gVar2, h1Var2, bVar);
                    i0Var4.t0(objU11);
                }
                Function1 function22 = (Function1) objU11;
                int i29 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
                if ((i17 & 1879048192) == 536870912) {
                    i11 = i10;
                } else {
                    i11 = i5;
                }
                i12 = i11 | i29;
                objU12 = i0Var4.U();
                if (i12 == 0 || objU12 == w0Var) {
                    function15 = function5;
                    objU12 = new in.swiggy.android.feature.collection.compose.b(15, gVar2, bVar, function15);
                    i0Var4.t0(objU12);
                } else {
                    function15 = function5;
                }
                Function0 function23 = (Function0) objU12;
                int i30 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
                if ((i19 & 14) == 4) {
                    i13 = i10;
                } else {
                    i13 = 0;
                }
                i14 = i13 | i30;
                objU13 = i0Var4.U();
                if (i14 == 0 || objU13 == w0Var) {
                    function16 = function6;
                    objU13 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(9, gVar2, bVar, function16);
                    i0Var4.t0(objU13);
                } else {
                    function16 = function6;
                }
                Function1 function24 = (Function1) objU13;
                boolean zI11 = i0Var4.i(gVar2) | i0Var4.i(bVar);
                if ((i19 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zI11 | z11;
                objU14 = i0Var4.U();
                if (!z12 || objU14 == w0Var) {
                    function14 = function8;
                    objU14 = new in.swiggy.android.feature.collection.compose.b(16, gVar2, bVar, function14);
                    i0Var4.t0(objU14);
                } else {
                    function14 = function8;
                }
                Function0 function25 = (Function0) objU14;
                zI4 = i0Var4.i(gVar2) | i0Var4.i(bVar);
                objU15 = i0Var4.U();
                if (zI4 || objU15 == w0Var) {
                    objU15 = new in.swiggy.android.feature.home.b(24, gVar2, bVar);
                    i0Var4.t0(objU15);
                }
                in.swiggy.android.header_widget.ui.q.i(aVar3, function19, function20, function21, function4, function22, function23, function24, function7, function25, function9, function11, (Function0) objU15, qVarB2, i0Var4, (i21 & 57344) | ((i19 << 21) & 234881024), ((i19 >> 9) & 14) | ((i19 >> 12) & 112) | ((i20 << 6) & 7168));
                i0Var = i0Var4;
            }
            z3 = z4;
            objU = i0Var4.U();
            if (objU == w0Var) {
                if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                    pmmVisualState = PmmVisualState.ELONGATED;
                } else {
                    pmmVisualState = PmmVisualState.LOGO;
                }
                objU = t.p(pmmVisualState);
                i0Var4.t0(objU);
            }
            h1Var2 = (h1) objU;
            BusinessLine businessLineB6 = b(y2VarCollectAsStateWithLifecycle2);
            zI = i0Var4.i(bVar) | i0Var4.i(gVar2);
            objU2 = i0Var4.U();
            if (zI) {
                objU2 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$13$1(bVar, gVar2, null);
                i0Var4.t0(objU2);
            } else {
                objU2 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$13$1(bVar, gVar2, null);
                i0Var4.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var4, businessLineB6, (Function2) objU2);
            Drawable drawable4 = (Drawable) h1VarS2.getValue();
            zG = i0Var4.g(h1VarS2) | i0Var4.i(bVar);
            objU3 = i0Var4.U();
            if (zG) {
                objU3 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$14$1(bVar, h1VarS2, null);
                i0Var4.t0(objU3);
            } else {
                objU3 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$14$1(bVar, h1VarS2, null);
                i0Var4.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var4, drawable4, (Function2) objU3);
            if (fVar2 != null) {
                numValueOf = Integer.valueOf(fVar2.b());
            } else {
                numValueOf = null;
            }
            zI2 = i0Var4.i(fVar2) | i0Var4.i(bVar);
            objU4 = i0Var4.U();
            if (zI2) {
                objU4 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$15$1(fVar2, bVar, null);
                i0Var4.t0(objU4);
            } else {
                objU4 = new GlobalPMMHeaderBridgeKt$GlobalPMMHeaderBridge$15$1(fVar2, bVar, null);
                i0Var4.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var4, numValueOf, (Function2) objU4);
            if (z14) {
                String str10 = ((in.swiggy.android.commonapp_kit.feature.header.a) y2Var.getValue()).f31832c;
                str2 = ((in.swiggy.android.commonapp_kit.feature.header.a) y2Var.getValue()).f31833d;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                string = StringsKt.u0(str10 + " " + str3).toString();
            } else {
                string = "";
            }
            sb = new StringBuilder();
            StringBuilder sb3 = new StringBuilder("Selected address is ");
            g gVar4 = gVar;
            String str11 = gVar4.f51816a;
            sb3.append(str11);
            sb3.append(", ");
            String str12 = gVar4.b;
            sb3.append(str12);
            sb.append(sb3.toString());
            if (string.length() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                sb.append(", delivery in ".concat(string));
            }
            string2 = sb.toString();
            Drawable drawable5 = (Drawable) h1VarS.getValue();
            Drawable drawable6 = (Drawable) h1VarS2.getValue();
            boolean zBooleanValue3 = ((Boolean) h1VarO.getValue()).booleanValue();
            if (z) {
                i0Var4.j0(-142275842);
                i0Var4.v();
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var4.j0(-142273327);
                WeakHashMap weakHashMap2 = androidx.compose.foundation.layout.y2.v;
                fD = z2.h(com.moengage.core.internal.utils.a.q(i0Var4).f3697f, i0Var4).d();
                i0Var4.v();
            }
            in.swiggy.android.header_widget.data.a aVar4 = new in.swiggy.android.header_widget.data.a(str11, str12, globalPMMHeaderTitleType, listB, drawable5, drawable6, j2, jB, pmmAnimationSequence2, z3, zBooleanValue3, numC, numC2, z17, bVar3, cVar, fD);
            objU5 = i0Var4.U();
            if (objU5 == w0Var) {
                objU5 = t.p(Boolean.FALSE);
                i0Var4.t0(objU5);
            }
            h1Var3 = (h1) objU5;
            androidx.compose.ui.q qVarD2 = n.b;
            if (z20) {
                i0Var4.j0(-113165246);
                i0Var4.v();
            } else {
                i0Var4.j0(-113165246);
                i0Var4.v();
            }
            zG2 = i0Var4.g(string2);
            objU6 = i0Var4.U();
            if (zG2) {
                objU6 = new c(string2, 0);
                i0Var4.t0(objU6);
            } else {
                objU6 = new c(string2, 0);
                i0Var4.t0(objU6);
            }
            androidx.compose.ui.q qVarB3 = r.b(qVarD2, false, (Function1) objU6);
            if ((i19 & 1879048192) == 536870912) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((i19 & 29360128) == 8388608) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | z6;
            objU7 = i0Var4.U();
            if (z8) {
                i4 = i2;
                objU7 = new g2(i4, function13, h1Var3, 9);
                i0Var4.t0(objU7);
            } else {
                i4 = i2;
                objU7 = new g2(i4, function13, h1Var3, 9);
                i0Var4.t0(objU7);
            }
            androidx.compose.ui.q qVarB4 = j1.b(qVarB3, (Function1) objU7);
            boolean zI12 = i0Var4.i(bVar);
            if ((i17 & 458752) == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = zI12 | z9;
            objU8 = i0Var4.U();
            if (z10) {
                function17 = function1;
                i5 = 0;
                objU8 = new Function0() { // from class: in.swiggy.android.header_widget.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i210 = i5;
                        Function0 function110 = function17;
                        in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                        switch (i210) {
                            case 0:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function110.invoke();
                                break;
                            default:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function110.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var4.t0(objU8);
            } else {
                function17 = function1;
                i5 = 0;
                objU8 = new Function0() { // from class: in.swiggy.android.header_widget.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i210 = i5;
                        Function0 function110 = function17;
                        in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                        switch (i210) {
                            case 0:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function110.invoke();
                                break;
                            default:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function110.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var4.t0(objU8);
            }
            Function0 function110 = (Function0) objU8;
            int i210 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
            if ((i17 & 3670016) == 1048576) {
                i6 = 1;
            } else {
                i6 = i5;
            }
            i7 = i210 | i6;
            objU9 = i0Var4.U();
            if (i7 == 0) {
                objU9 = new j0(gVar2, function2, h1Var2, bVar, 29);
                i0Var4.t0(objU9);
            } else {
                objU9 = new j0(gVar2, function2, h1Var2, bVar, 29);
                i0Var4.t0(objU9);
            }
            Function0 function26 = (Function0) objU9;
            boolean zI13 = i0Var4.i(bVar);
            if ((i17 & 29360128) == 8388608) {
                i8 = 1;
            } else {
                i8 = i5;
            }
            i9 = i8 | (zI13 ? 1 : 0);
            objU10 = i0Var4.U();
            if (i9 == 0) {
                i10 = 1;
                function18 = function3;
                objU10 = new Function0() { // from class: in.swiggy.android.header_widget.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i211 = i10;
                        Function0 function111 = function18;
                        in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                        switch (i211) {
                            case 0:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function111.invoke();
                                break;
                            default:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function111.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var4.t0(objU10);
            } else {
                i10 = 1;
                function18 = function3;
                objU10 = new Function0() { // from class: in.swiggy.android.header_widget.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i211 = i10;
                        Function0 function111 = function18;
                        in.swiggy.android.header_widget.analytics.b bVar4 = bVar;
                        switch (i211) {
                            case 0:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.d(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function111.invoke();
                                break;
                            default:
                                bVar4.g(new in.swiggy.android.header_widget.analytics.c(PmmHeaderAnalyticsEvent$Interaction.CLICK));
                                function111.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var4.t0(objU10);
            }
            Function0 function27 = (Function0) objU10;
            zI3 = i0Var4.i(gVar2) | i0Var4.i(bVar);
            objU11 = i0Var4.U();
            if (zI3) {
                objU11 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(8, gVar2, h1Var2, bVar);
                i0Var4.t0(objU11);
            } else {
                objU11 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(8, gVar2, h1Var2, bVar);
                i0Var4.t0(objU11);
            }
            Function1 function28 = (Function1) objU11;
            int i211 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
            if ((i17 & 1879048192) == 536870912) {
                i11 = i10;
            } else {
                i11 = i5;
            }
            i12 = i11 | i211;
            objU12 = i0Var4.U();
            if (i12 == 0) {
                function15 = function5;
                objU12 = new in.swiggy.android.feature.collection.compose.b(15, gVar2, bVar, function15);
                i0Var4.t0(objU12);
            } else {
                function15 = function5;
                objU12 = new in.swiggy.android.feature.collection.compose.b(15, gVar2, bVar, function15);
                i0Var4.t0(objU12);
            }
            Function0 function29 = (Function0) objU12;
            int i31 = (i0Var4.i(gVar2) ? 1 : 0) | (i0Var4.i(bVar) ? 1 : 0);
            if ((i19 & 14) == 4) {
                i13 = i10;
            } else {
                i13 = 0;
            }
            i14 = i13 | i31;
            objU13 = i0Var4.U();
            if (i14 == 0) {
                function16 = function6;
                objU13 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(9, gVar2, bVar, function16);
                i0Var4.t0(objU13);
            } else {
                function16 = function6;
                objU13 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(9, gVar2, bVar, function16);
                i0Var4.t0(objU13);
            }
            Function1 function210 = (Function1) objU13;
            boolean zI14 = i0Var4.i(gVar2) | i0Var4.i(bVar);
            if ((i19 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zI14 | z11;
            objU14 = i0Var4.U();
            if (z12) {
                function14 = function8;
                objU14 = new in.swiggy.android.feature.collection.compose.b(16, gVar2, bVar, function14);
                i0Var4.t0(objU14);
            } else {
                function14 = function8;
                objU14 = new in.swiggy.android.feature.collection.compose.b(16, gVar2, bVar, function14);
                i0Var4.t0(objU14);
            }
            Function0 function211 = (Function0) objU14;
            zI4 = i0Var4.i(gVar2) | i0Var4.i(bVar);
            objU15 = i0Var4.U();
            if (zI4) {
                objU15 = new in.swiggy.android.feature.home.b(24, gVar2, bVar);
                i0Var4.t0(objU15);
            } else {
                objU15 = new in.swiggy.android.feature.home.b(24, gVar2, bVar);
                i0Var4.t0(objU15);
            }
            in.swiggy.android.header_widget.ui.q.i(aVar4, function110, function26, function27, function4, function28, function29, function210, function7, function211, function9, function11, (Function0) objU15, qVarB4, i0Var4, (i21 & 57344) | ((i19 << 21) & 234881024), ((i19 >> 9) & 14) | ((i19 >> 12) & 112) | ((i20 << 6) & 7168));
            i0Var = i0Var4;
        } else {
            function14 = function8;
            i0Var = i0Var2;
            function15 = function5;
            i4 = i2;
            function16 = function6;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.e(new b(p0Var, function0, p0Var2, p0Var3, observableField, function17, function2, function18, function4, function15, function16, function7, function14, function9, function10, function11, function12, function13, bVar, i4, z, z2, i3));
        }
    }

    public static final BusinessLine b(y2 y2Var) {
        return (BusinessLine) y2Var.getValue();
    }

    public static final Integer c(ContextThemeWrapper contextThemeWrapper, String str, Integer num) {
        int iN;
        if (str == null) {
            return null;
        }
        if (contextThemeWrapper != null && in.swiggy.android.dlsutils.e.i(str)) {
            iN = in.swiggy.android.feature.logout.a.g0(contextThemeWrapper, in.swiggy.android.dlsutils.e.f(str, "button_background_primary"));
        } else if (num != null) {
            iN = num.intValue();
            try {
                iN = Color.parseColor(str);
            } catch (Exception unused) {
            }
        } else {
            iN = in.swiggy.android.foodcartcommons.services.c.N(str, 0);
        }
        return Integer.valueOf(iN);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Context context, String str, ContinuationImpl continuationImpl) {
        GlobalPMMHeaderBridgeKt$loadDrawable$1 globalPMMHeaderBridgeKt$loadDrawable$1;
        if (continuationImpl instanceof GlobalPMMHeaderBridgeKt$loadDrawable$1) {
            globalPMMHeaderBridgeKt$loadDrawable$1 = (GlobalPMMHeaderBridgeKt$loadDrawable$1) continuationImpl;
            int i2 = globalPMMHeaderBridgeKt$loadDrawable$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                globalPMMHeaderBridgeKt$loadDrawable$1.b = i2 - Integer.MIN_VALUE;
            } else {
                globalPMMHeaderBridgeKt$loadDrawable$1 = new GlobalPMMHeaderBridgeKt$loadDrawable$1(continuationImpl);
            }
        } else {
            globalPMMHeaderBridgeKt$loadDrawable$1 = new GlobalPMMHeaderBridgeKt$loadDrawable$1(continuationImpl);
        }
        Object objC = globalPMMHeaderBridgeKt$loadDrawable$1.f51750a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = globalPMMHeaderBridgeKt$loadDrawable$1.b;
        try {
            if (i3 == 0) {
                kotlin.l.b(objC);
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = str;
                iVar.n = Boolean.FALSE;
                k kVarB = iVar.b();
                coil.g gVarA = coil.a.a(context);
                globalPMMHeaderBridgeKt$loadDrawable$1.b = 1;
                objC = gVarA.c(kVarB, globalPMMHeaderBridgeKt$loadDrawable$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objC);
            }
            coil.request.l lVar = (coil.request.l) objC;
            s sVar = lVar instanceof s ? (s) lVar : null;
            if (sVar != null) {
                return sVar.f13379a;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final y e(in.swiggy.android.commonapp_kit.feature.header.g gVar, PmmVisualState pmmVisualState, PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        Pair pair;
        if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
            in.swiggy.android.commonapp_kit.feature.header.d dVar = (in.swiggy.android.commonapp_kit.feature.header.d) gVar;
            pair = new Pair(dVar.b, dVar.f31838a);
        } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
            in.swiggy.android.commonapp_kit.feature.header.c cVar = (in.swiggy.android.commonapp_kit.feature.header.c) gVar;
            pair = new Pair(cVar.b, cVar.f31835a);
        } else {
            pair = null;
        }
        in.swiggy.android.tejas.feature.header.model.d dVar2 = pair != null ? (in.swiggy.android.tejas.feature.header.model.d) pair.f87263a : null;
        in.swiggy.android.tejas.feature.header.model.b bVar = pair != null ? (in.swiggy.android.tejas.feature.header.model.b) pair.b : null;
        if (dVar2 == null || bVar == null) {
            return null;
        }
        int i2 = e.b[pmmVisualState.ordinal()];
        if (i2 == 1) {
            return new in.swiggy.android.header_widget.analytics.g(dVar2, bVar, pmmHeaderAnalyticsEvent$Interaction);
        }
        if (i2 == 2) {
            return new in.swiggy.android.header_widget.analytics.f(dVar2, bVar, pmmHeaderAnalyticsEvent$Interaction);
        }
        p.j();
        return null;
    }

    public static void f(ComposeView composeView, p0 p0Var, Function0 function0, p0 p0Var2, p0 p0Var3, ObservableField observableField, Function0 function1, Function0 function2, Function0 function3, Function0 function4, z zVar, Function1 function5, in.swiggy.android.activities.w wVar, Function1 function6, Function0 function7, in.swiggy.android.activities.w wVar2, in.swiggy.android.activities.w wVar3, in.swiggy.android.activities.w wVar4, Function2 function8, in.swiggy.android.header_widget.analytics.b bVar, int i2, boolean z, boolean z2, int i3) {
        Function0 gVar = (i3 & 512) != 0 ? new in.swiggy.android.food.pmm.g(19) : zVar;
        Function1 jVar = (i3 & Barcode.FORMAT_PDF417) != 0 ? new in.swiggy.android.fragments.j(9) : wVar;
        Function1 jVar2 = (i3 & 16384) != 0 ? new in.swiggy.android.fragments.j(10) : wVar2;
        Function1 jVar3 = (32768 & i3) != 0 ? new in.swiggy.android.fragments.j(11) : wVar3;
        Function1 jVar4 = (65536 & i3) != 0 ? new in.swiggy.android.fragments.j(12) : wVar4;
        Function2 function9 = (131072 & i3) != 0 ? null : function8;
        boolean z3 = (1048576 & i3) == 0;
        boolean z4 = (i3 & 8388608) != 0 ? false : z2;
        composeView.getClass();
        p0Var.getClass();
        p0Var2.getClass();
        p0Var3.getClass();
        observableField.getClass();
        bVar.getClass();
        d dVar = new d(composeView, p0Var2, z4, p0Var, function0, p0Var3, observableField, function1, function2, function3, function4, gVar, function5, jVar, function6, function7, jVar2, jVar3, jVar4, function9, bVar, i2, z3);
        if (z) {
            composeView.post(new in.swiggy.android.commonsui.bindingadapters.b(28, composeView, dVar));
        } else {
            dVar.invoke();
        }
    }
}
