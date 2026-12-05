package in.swiggy.matchhours.ui.compose;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Typeface;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.s0;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.compose.r;
import com.airbnb.lottie.compose.t;
import com.airbnb.lottie.compose.u;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.compose.screen.host.v0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.widget.rig.compose.q0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c f85289a = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c(6);

    public static final void a(final i iVar, final in.swiggy.matchhours_kit.state.f fVar, final boolean z, final Function0 function0, final t tVar, final q qVar, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        int i3;
        n nVar;
        boolean z2;
        com.airbnb.lottie.compose.f fVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1325908880);
        int i4 = (i2 & 6) == 0 ? (i0Var.i(iVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= (32768 & i2) == 0 ? i0Var.g(tVar) : i0Var.i(tVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = fVar.a().f85344a;
            MediaCreativeType mediaCreativeTypeA = eVar != null ? eVar.a() : null;
            MediaCreativeType mediaCreativeType = MediaCreativeType.Lottie;
            n nVar2 = o.b;
            w0 w0Var = l.f6605a;
            if (mediaCreativeTypeA != mediaCreativeType) {
                i0Var.j0(663138508);
                coil.compose.l.b(iVar.f85291c, null, qVar, com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.ic_floaty_placeholder, i0Var, 0), com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.ic_floaty_placeholder, i0Var, 0), null, null, null, null, nVar2, null, i0Var, ((i4 >> 9) & 896) | 36912, 6, 15328);
                boolean z3 = (i4 & 7168) == 2048;
                Object objU = i0Var.U();
                if (z3 || objU == w0Var) {
                    objU = new MatchHourFloatyKt$MatchHourAnchor$1$1(function0, null);
                    i0Var.t0(objU);
                }
                j.g(i0Var, fVar, (Function2) objU);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2() { // from class: in.swiggy.matchhours.ui.compose.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).intValue();
                                h.a(iVar, fVar, z, function0, tVar, qVar, (m) obj, j.t(i2 | 1));
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                h.a(iVar, fVar, z, function0, tVar, qVar, (m) obj, j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                int i6 = i4;
                i0Var.j0(642289458);
                i0Var.s(false);
                Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                String str = iVar.f85291c;
                str.getClass();
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new r(str), null, i0Var, 0, 62);
                MapBuilder mapBuilderB = null;
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), !z, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Intrinsics.e(fVar.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE) ? 1 : 2, i0Var, 696);
                boolean z4 = fVar.a().f85351i != null;
                boolean zG = i0Var.g(lVarG.getValue()) | i0Var.g(context) | i0Var.h(z4);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    com.airbnb.lottie.j value = lVarG.getValue();
                    if (value == null) {
                        mapBuilderB = null;
                    } else if (!value.f14294f.isEmpty() && (z4 || value.f14296h.e() <= 0)) {
                        in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                        MapBuilder mapBuilder = new MapBuilder();
                        for (com.airbnb.lottie.model.c cVar : value.f14294f.values()) {
                            Typeface typefaceCreate = cVar.f14346d;
                            String str2 = cVar.f14345c;
                            String str3 = cVar.f14344a;
                            if (typefaceCreate == null) {
                                typefaceCreate = aVar.a(str3);
                            }
                            str2.getClass();
                            boolean zK = StringsKt.K(str2, "Italic", false);
                            in.swiggy.android.dls.utils.a aVar2 = aVar;
                            boolean zK2 = StringsKt.K(str2, "Bold", false);
                            if (zK && zK2) {
                                i3 = 3;
                            } else if (zK) {
                                i3 = 2;
                            } else {
                                i3 = zK2 ? 1 : 0;
                            }
                            if (typefaceCreate.getStyle() != i3) {
                                typefaceCreate = Typeface.create(typefaceCreate, i3);
                                typefaceCreate.getClass();
                            }
                            String str4 = cVar.b;
                            str4.getClass();
                            mapBuilder.put(str4, typefaceCreate);
                            mapBuilder.put(str3 + "-" + str2, typefaceCreate);
                            aVar = aVar2;
                        }
                        mapBuilderB = mapBuilder.b();
                    }
                    i0Var.t0(mapBuilderB);
                    objU2 = mapBuilderB;
                }
                Map map = (Map) objU2;
                Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean zG2 = ((i6 & 896) == 256) | i0Var.g(fVarA) | ((i6 & 7168) == 2048);
                Object objU3 = i0Var.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new MatchHourFloatyKt$MatchHourAnchor$3$1(z, function0, fVarA, null);
                    i0Var.t0(objU3);
                }
                j.i(fValueOf, boolValueOf, (Function2) objU3, i0Var);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                if (lVarG.getValue() == null) {
                    i0Var.j0(494182844);
                    z2 = false;
                    fVar2 = fVarA;
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.ic_floaty_placeholder, i0Var, 0), null, n2.f3607c, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    nVar = nVar2;
                } else {
                    nVar = nVar2;
                    z2 = false;
                    fVar2 = fVarA;
                    i0Var.j0(471746284);
                }
                i0Var.s(z2);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                k0 k0Var = n2.f3607c;
                boolean zG3 = i0Var.g(fVar2);
                Object objU4 = i0Var.U();
                if (zG3 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.compose.search.cart.b(fVar2, 10);
                    i0Var.t0(objU4);
                }
                com.airbnb.lottie.compose.c.c(value2, (Function0) objU4, k0Var, false, false, false, false, null, false, tVar, null, nVar, false, false, map, null, false, i0Var, 1073742208 | ((i6 << 15) & 1879048192), 48, 112120);
                i0Var = i0Var;
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 1;
            function2 = new Function2() { // from class: in.swiggy.matchhours.ui.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i7) {
                        case 0:
                            ((Integer) obj2).intValue();
                            h.a(iVar, fVar, z, function0, tVar, qVar, (m) obj, j.t(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            h.a(iVar, fVar, z, function0, tVar, qVar, (m) obj, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(final in.swiggy.matchhours_kit.state.f fVar, final boolean z, final boolean z2, final Function0 function0, final q qVar, m mVar, final int i2) {
        i0 i0Var;
        h1 h1Var;
        TextColor textColorP;
        Object failure;
        String strL;
        String strK;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1149081850);
        int i3 = i2 | (i0Var2.i(fVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.h(z2) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Long l2 = ((fVar instanceof in.swiggy.matchhours_kit.state.d) || (fVar instanceof in.swiggy.matchhours_kit.state.a)) ? fVar.a().f85347e : null;
            if (l2 == null || fVar.a().f85355m || !z) {
                y1 y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    final int i4 = 1;
                    y1VarW.f6839d = new Function2(fVar, z, z2, function0, qVar, i2, i4) { // from class: in.swiggy.matchhours.ui.compose.c

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f85270a;
                        public final /* synthetic */ in.swiggy.matchhours_kit.state.f b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f85271c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ boolean f85272d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f85273e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ q f85274f;

                        {
                            this.f85270a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f85270a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = j.t(1);
                                    h.b(this.b, this.f85271c, this.f85272d, this.f85273e, this.f85274f, (m) obj, iT);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT2 = j.t(1);
                                    h.b(this.b, this.f85271c, this.f85272d, this.f85273e, this.f85274f, (m) obj, iT2);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean zF = i0Var2.f(l2.longValue());
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zF || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(in.swiggy.android.dovoucher.di.a.j(e(l2.longValue())));
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var2);
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zG = i0Var2.g(l2) | ((i3 & 896) == 256) | i0Var2.g(h1Var2) | i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                h1Var = h1Var2;
                objU2 = new MatchHourFloatyKt$MatchHourCountdown$2$1(z2, l2, h1Var, h1VarW, null);
                i0Var2.t0(objU2);
            } else {
                h1Var = h1Var2;
            }
            j.i(l2, boolValueOf, (Function2) objU2, i0Var2);
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = fVar.a().f85344a;
            if (eVar == null || (strK = eVar.k()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(strK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE)) == null) {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            }
            TextColor textColor = textColorP;
            long jE = androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var2);
            boolean zG2 = i0Var2.g(fVar) | i0Var2.f(jE);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                try {
                    kotlin.k kVar = Result.b;
                    in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar2 = fVar.a().f85344a;
                    failure = (eVar2 == null || (strL = eVar2.l()) == null) ? null : new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strL)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                a0 a0Var = (a0) (failure instanceof Result.Failure ? null : failure);
                if (a0Var != null) {
                    jE = a0Var.f7017a;
                }
                objU3 = com.google.android.gms.internal.ads.a.c(jE, i0Var2);
            }
            long j2 = ((a0) objU3).f7017a;
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            int i5 = dVar.i(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, new y0(3.0f, j2, (((long) Float.floatToRawIntBits(3.0f)) << 32) | (((long) Float.floatToRawIntBits(3.0f)) & 4294967295L)), 57343));
            try {
                dVar.c((String) h1Var.getValue());
                dVar.f(i5);
                i0Var = i0Var2;
                x.d(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_55dp), 1, qVar), dVar.j(), TextStyleV2.BODY2_NEUTRAL_BLACK, textColor, 1, new androidx.compose.ui.text.style.j(3), 2, false, null, null, false, i0Var, 1597824, 1920);
            } catch (Throwable th2) {
                dVar.f(i5);
                throw th2;
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i6 = 0;
            y1VarW2.f6839d = new Function2(fVar, z, z2, function0, qVar, i2, i6) { // from class: in.swiggy.matchhours.ui.compose.c

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f85270a;
                public final /* synthetic */ in.swiggy.matchhours_kit.state.f b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f85271c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f85272d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f85273e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ q f85274f;

                {
                    this.f85270a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f85270a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = j.t(1);
                            h.b(this.b, this.f85271c, this.f85272d, this.f85273e, this.f85274f, (m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = j.t(1);
                            h.b(this.b, this.f85271c, this.f85272d, this.f85273e, this.f85274f, (m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x019d  */
    public static final void c(final i iVar, final a aVar, final q qVar, m mVar, final int i2) {
        i0 i0Var;
        i iVar2;
        y1 y1VarW;
        Function2 function2;
        u uVarE;
        List listM;
        androidx.compose.animation.core.b bVar;
        androidx.compose.animation.core.b bVar2;
        h1 h1Var;
        androidx.compose.animation.core.b bVar3;
        androidx.compose.animation.core.b bVar4;
        androidx.compose.animation.core.b bVar5;
        androidx.compose.animation.core.b bVar6;
        androidx.compose.animation.core.b bVar7;
        in.swiggy.matchhours_kit.state.f fVar;
        h1 h1Var2;
        i0 i0Var2;
        h1 h1Var3;
        final int i3;
        final int i4;
        iVar.getClass();
        aVar.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-109799451);
        int i5 = i2 | (i0Var3.i(iVar) ? 4 : 2) | (i0Var3.g(aVar) ? 32 : 16) | (i0Var3.g(qVar) ? 256 : 128);
        if (i0Var3.Z(i5 & 1, (i5 & 147) != 146)) {
            in.swiggy.matchhours_kit.state.f fVar2 = iVar.f85290a;
            if (fVar2 == null) {
                y1VarW = i0Var3.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                function2 = new Function2(iVar, aVar, qVar, i2, i6) { // from class: in.swiggy.matchhours.ui.compose.b

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f85267a;
                    public final /* synthetic */ i b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ a f85268c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ q f85269d;

                    {
                        this.f85267a = i6;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = this.f85267a;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i7) {
                            case 0:
                                h.c(this.b, this.f85268c, this.f85269d, mVar2, j.t(9));
                                break;
                            default:
                                h.c(this.b, this.f85268c, this.f85269d, mVar2, j.t(9));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                h1 h1VarW = androidx.compose.runtime.t.w(aVar, i0Var3);
                in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = fVar2.a().f85344a;
                v0 v0Var = ((a) h1VarW.getValue()).f85265f;
                i0Var3.j0(-766933777);
                Resources resources = ((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b)).getResources();
                h1 h1VarW2 = androidx.compose.runtime.t.w(v0Var, i0Var3);
                Object objU = i0Var3.U();
                w0 w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = new g(h1VarW2);
                    i0Var3.t0(objU);
                }
                g gVar = (g) objU;
                boolean zG = i0Var3.g(fVar2);
                Object objU2 = i0Var3.U();
                if (zG || objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(p0.c());
                    i0Var3.t0(objU2);
                }
                h1 h1Var4 = (h1) objU2;
                boolean zI = i0Var3.i(fVar2) | i0Var3.i(resources) | i0Var3.g(h1Var4);
                Object objU3 = i0Var3.U();
                if (zI || objU3 == w0Var) {
                    in.swiggy.android.widget.grid.dish.first.compose.factory.j jVar = new in.swiggy.android.widget.grid.dish.first.compose.factory.j(fVar2, gVar, resources, h1Var4, 12);
                    i0Var3.t0(jVar);
                    objU3 = jVar;
                }
                j.e(fVar2, (Function1) objU3, i0Var3);
                boolean z = fVar2 instanceof in.swiggy.matchhours_kit.state.c;
                int i7 = ((z || (fVar2 instanceof in.swiggy.matchhours_kit.state.e)) && (Intrinsics.e(fVar2.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE) || Intrinsics.e(fVar2.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE))) ? 100 : 0;
                if (((Map) h1Var4.getValue()).isEmpty()) {
                    i0Var3.j0(-454153680);
                    i0Var3.s(false);
                    uVarE = null;
                } else {
                    i0Var3.j0(-479436907);
                    i0Var3.g0(-291744229, (Map) h1Var4.getValue());
                    String str = b0.M;
                    String[] strArr = {"**"};
                    boolean zG2 = i0Var3.g(h1Var4);
                    Object objU4 = i0Var3.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(16, h1Var4);
                        i0Var3.t0(objU4);
                    }
                    uVarE = com.airbnb.lottie.compose.b.e(str, strArr, (Function1) objU4, i0Var3);
                    i0Var3.s(false);
                    i0Var3.s(false);
                }
                PointF pointF = b0.f14127a;
                u[] uVarArr = (u[]) kotlin.collections.x.v(new u[]{uVarE, com.airbnb.lottie.compose.b.d(3, Integer.valueOf(i7), new String[]{"overlay_icon"}, i0Var3, 6)}).toArray(new u[0]);
                t tVarC = com.airbnb.lottie.compose.b.c((u[]) Arrays.copyOf(uVarArr, uVarArr.length), i0Var3);
                i0Var3.s(false);
                if (z) {
                    in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar2 = ((in.swiggy.matchhours_kit.state.c) fVar2).f85358c.f85344a;
                    if (eVar2 != null) {
                        listM = eVar2.g();
                    } else {
                        listM = null;
                    }
                } else if (fVar2 instanceof in.swiggy.matchhours_kit.state.d) {
                    in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar3 = ((in.swiggy.matchhours_kit.state.d) fVar2).f85359c.f85344a;
                    if (eVar3 != null) {
                        listM = eVar3.h();
                    } else {
                        listM = null;
                    }
                } else if (fVar2 instanceof in.swiggy.matchhours_kit.state.a) {
                    in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar4 = ((in.swiggy.matchhours_kit.state.a) fVar2).f85356c.f85344a;
                    if (eVar4 != null) {
                        listM = eVar4.e();
                    } else {
                        listM = null;
                    }
                } else {
                    if (fVar2 instanceof in.swiggy.matchhours_kit.state.e) {
                        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar5 = ((in.swiggy.matchhours_kit.state.e) fVar2).f85360c.f85344a;
                        if (eVar5 != null) {
                            listM = eVar5.m();
                        }
                    } else if (!fVar2.equals(in.swiggy.matchhours_kit.state.b.f85357c)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    listM = null;
                }
                String str2 = listM != null ? (String) CollectionsKt.W(0, listM) : null;
                String str3 = listM != null ? (String) CollectionsKt.W(1, listM) : null;
                Pair pair = new Pair(str2, str3);
                Object objU5 = i0Var3.U();
                if (objU5 == w0Var) {
                    objU5 = androidx.compose.animation.core.c.a(1.0f);
                    i0Var3.t0(objU5);
                }
                androidx.compose.animation.core.b bVar8 = (androidx.compose.animation.core.b) objU5;
                Object objU6 = i0Var3.U();
                if (objU6 == w0Var) {
                    objU6 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var3.t0(objU6);
                }
                androidx.compose.animation.core.b bVar9 = (androidx.compose.animation.core.b) objU6;
                Object objU7 = i0Var3.U();
                if (objU7 == w0Var) {
                    objU7 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var3.t0(objU7);
                }
                androidx.compose.animation.core.b bVar10 = (androidx.compose.animation.core.b) objU7;
                Object objU8 = i0Var3.U();
                if (objU8 == w0Var) {
                    objU8 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var3.t0(objU8);
                }
                androidx.compose.animation.core.b bVar11 = (androidx.compose.animation.core.b) objU8;
                Object objU9 = i0Var3.U();
                if (objU9 == w0Var) {
                    objU9 = androidx.compose.animation.core.c.a(0.1f);
                    i0Var3.t0(objU9);
                }
                androidx.compose.animation.core.b bVar12 = (androidx.compose.animation.core.b) objU9;
                Object objU10 = i0Var3.U();
                if (objU10 == w0Var) {
                    objU10 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var3.t0(objU10);
                }
                androidx.compose.animation.core.b bVar13 = (androidx.compose.animation.core.b) objU10;
                Object objU11 = i0Var3.U();
                if (objU11 == w0Var) {
                    objU11 = androidx.compose.animation.core.c.a(0.1f);
                    i0Var3.t0(objU11);
                }
                androidx.compose.animation.core.b bVar14 = (androidx.compose.animation.core.b) objU11;
                Object objU12 = i0Var3.U();
                if (objU12 == w0Var) {
                    objU12 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var3.t0(objU12);
                }
                androidx.compose.animation.core.b bVar15 = (androidx.compose.animation.core.b) objU12;
                String str4 = str3;
                Object objU13 = i0Var3.U();
                if (objU13 == w0Var) {
                    objU13 = androidx.compose.runtime.t.p(0);
                    i0Var3.t0(objU13);
                }
                h1 h1Var5 = (h1) objU13;
                boolean zG3 = i0Var3.g(fVar2);
                Object objU14 = i0Var3.U();
                if (zG3 || objU14 == w0Var) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    objU14 = androidx.compose.runtime.t.p(str2);
                    i0Var3.t0(objU14);
                }
                h1 h1Var6 = (h1) objU14;
                boolean zG4 = i0Var3.g(fVar2);
                Object objU15 = i0Var3.U();
                if (zG4 || objU15 == w0Var) {
                    if (str4 == null) {
                        str4 = "";
                    }
                    objU15 = androidx.compose.runtime.t.p(str4);
                    i0Var3.t0(objU15);
                }
                h1 h1Var7 = (h1) objU15;
                boolean zG5 = i0Var3.g(fVar2);
                Object objU16 = i0Var3.U();
                if (zG5 || objU16 == w0Var) {
                    objU16 = com.airbnb.lottie.compose.a.c(!Intrinsics.e(fVar2.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE), i0Var3);
                }
                h1 h1Var8 = (h1) objU16;
                boolean zG6 = i0Var3.g(fVar2);
                Object objU17 = i0Var3.U();
                if (zG6 || objU17 == w0Var) {
                    objU17 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var3.t0(objU17);
                }
                h1 h1Var9 = (h1) objU17;
                boolean zG7 = i0Var3.g(h1VarW) | i0Var3.i(fVar2);
                Object objU18 = i0Var3.U();
                if (zG7 || objU18 == w0Var) {
                    objU18 = new MatchHourFloatyKt$MatchHourFloaty$1$1(fVar2, h1VarW, null);
                    i0Var3.t0(objU18);
                }
                j.g(i0Var3, fVar2, (Function2) objU18);
                Boolean boolValueOf = Boolean.valueOf(iVar.b);
                Boolean boolValueOf2 = Boolean.valueOf(iVar.f85294f);
                boolean zI2 = i0Var3.i(iVar) | i0Var3.g(h1Var9) | i0Var3.i(bVar8) | i0Var3.i(bVar9) | i0Var3.i(bVar10) | i0Var3.i(bVar11) | i0Var3.i(bVar12) | i0Var3.i(bVar13) | i0Var3.i(bVar14) | i0Var3.g(h1VarW) | i0Var3.i(fVar2) | i0Var3.g(h1Var6) | i0Var3.g(pair) | i0Var3.g(h1Var7) | i0Var3.i(bVar15);
                Object objU19 = i0Var3.U();
                if (zI2 || objU19 == w0Var) {
                    bVar = bVar10;
                    bVar2 = bVar8;
                    h1Var = h1VarW;
                    bVar3 = bVar9;
                    objU19 = new MatchHourFloatyKt$MatchHourFloaty$2$1(iVar, bVar2, bVar3, bVar, bVar11, bVar12, bVar13, bVar14, fVar2, pair, bVar15, h1Var9, h1Var, h1Var6, h1Var7, null);
                    bVar4 = bVar11;
                    bVar5 = bVar12;
                    bVar6 = bVar13;
                    bVar7 = bVar14;
                    fVar = fVar2;
                    h1Var2 = h1Var6;
                    i0Var2 = i0Var3;
                    i0Var2.t0(objU19);
                } else {
                    i0Var2 = i0Var3;
                    bVar6 = bVar13;
                    bVar7 = bVar14;
                    h1Var2 = h1Var6;
                    bVar = bVar10;
                    bVar4 = bVar11;
                    fVar = fVar2;
                    bVar2 = bVar8;
                    bVar5 = bVar12;
                    h1Var = h1VarW;
                    bVar3 = bVar9;
                }
                j.h(boolValueOf, boolValueOf2, fVar, (Function2) objU19, i0Var2);
                float fJ = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.offer_container_width);
                float fJ2 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.offer_container_height);
                float fJ3 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.anchor_asset_width);
                float fJ4 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.anchor_asset_height);
                float fJ5 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.anchor_asset_touch_area_width);
                float fJ6 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.matchhours.a.anchor_asset_touch_area_height);
                float fJ7 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_10dp);
                float fJ8 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_10dp);
                float fJ9 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_9dp);
                final in.swiggy.matchhours_kit.state.f fVar3 = fVar;
                float fJ10 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_18dp);
                float fJ11 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_6dp);
                float fJ12 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_12dp);
                float fJ13 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_17dp);
                float fJ14 = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.commonsui.ui.g.dimen_36dp);
                float f2 = (fJ4 - fJ9) - fJ6;
                float f3 = fJ8 + f2;
                float f4 = (f2 - fJ12) - fJ10;
                q qVarG = n2.g(n2.s(qVar, fJ + fJ7), fJ4);
                Object objU20 = i0Var2.U();
                if (objU20 == w0Var) {
                    h1Var3 = h1Var5;
                    objU20 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(17, h1Var3);
                    i0Var2.t0(objU20);
                } else {
                    h1Var3 = r25;
                }
                q qVarH = f0.h(qVarG, (Function1) objU20);
                boolean zI3 = i0Var2.i(bVar2);
                Object objU21 = i0Var2.U();
                if (zI3 || objU21 == w0Var) {
                    objU21 = new q0(17, bVar2, h1Var3);
                    i0Var2.t0(objU21);
                }
                q qVarH2 = androidx.compose.ui.graphics.i0.h(qVarH, (Function1) objU21);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarH2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                final h1 h1Var10 = h1Var;
                j.r(i0Var2, z0VarD, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                j.r(i0Var2, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                j.r(i0Var2, numValueOf, function5);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                j.q(i0Var2, function1);
                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                j.r(i0Var2, qVarD, function6);
                androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6880c;
                w wVar = w.f3660a;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                q qVarG2 = n2.g(n2.s(n1.g(wVar.a(nVar, gVar3), -fJ7, f3), fJ), fJ2);
                boolean zI4 = i0Var2.i(bVar3) | i0Var2.i(bVar);
                Object objU22 = i0Var2.U();
                if (zI4 || objU22 == w0Var) {
                    objU22 = new in.swiggy.android.compose.search.result.overlays.i0(bVar3, bVar, 3);
                    i0Var2.t0(objU22);
                }
                q qVarH3 = androidx.compose.ui.graphics.i0.h(qVarG2, (Function1) objU22);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                j.r(i0Var2, z0VarD2, function3);
                j.r(i0Var2, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function1);
                j.r(i0Var2, qVarD2, function6);
                i0 i0Var4 = i0Var2;
                iVar2 = iVar;
                coil.compose.l.b(iVar.f85292d, null, n2.f3607c, com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.bg_ipl_floaty_expand, i0Var2, 0), com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.bg_ipl_floaty_expand, i0Var2, 0), null, null, null, null, o.b, null, i0Var4, 37296, 6, 15328);
                d((String) h1Var2.getValue(), fVar3, eVar, ((Number) bVar4.d()).floatValue(), ((Number) bVar5.d()).floatValue(), i0Var4, 0);
                d((String) h1Var7.getValue(), fVar3, eVar, ((Number) bVar6.d()).floatValue(), ((Number) bVar7.d()).floatValue(), i0Var4, 0);
                i0Var4.s(true);
                boolean z2 = iVar2.f85294f;
                boolean zG8 = i0Var4.g(h1Var8);
                Object objU23 = i0Var4.U();
                if (zG8 || objU23 == w0Var) {
                    objU23 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(12, h1Var8);
                    i0Var4.t0(objU23);
                }
                a(iVar2, fVar3, z2, (Function0) objU23, tVarC, n2.p(wVar.a(nVar, gVar3), fJ3, fJ4), i0Var4, (i5 & 14) | MessageValidator.MAX_MESSAGE_LEN);
                Object objU24 = i0Var4.U();
                if (objU24 == w0Var) {
                    objU24 = androidx.camera.camera2.internal.l.e(i0Var4);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU24;
                androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6886i;
                q qVarP = n2.p(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -fJ9, 1, wVar.a(nVar, gVar4)), fJ5, fJ6);
                boolean zG9 = i0Var4.g(h1Var10) | i0Var4.i(fVar3);
                Object objU25 = i0Var4.U();
                if (zG9 || objU25 == w0Var) {
                    i3 = 0;
                    objU25 = new Function0() { // from class: in.swiggy.matchhours.ui.compose.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i3;
                            h1 h1Var11 = h1Var10;
                            in.swiggy.matchhours_kit.state.f fVar4 = fVar3;
                            switch (i8) {
                                case 0:
                                    ((a) h1Var11.getValue()).b.invoke(fVar4);
                                    break;
                                default:
                                    ((a) h1Var11.getValue()).f85262c.invoke(fVar4);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var4.t0(objU25);
                } else {
                    i3 = 0;
                }
                androidx.compose.foundation.layout.r.a(p.i(qVarP, lVar, null, false, null, null, (Function0) objU25, 28), i0Var4, i3);
                String str5 = iVar2.f85293e;
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.ic_close_ipl, i0Var4, i3);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.matchhours.b.ic_close_ipl, i0Var4, i3);
                q qVarJ = y.j(n2.o(n1.g(wVar.a(nVar, gVar3), -fJ11, f4), fJ10), ((Number) bVar15.d()).floatValue());
                Object objU26 = i0Var4.U();
                if (objU26 == w0Var) {
                    objU26 = androidx.camera.camera2.internal.l.e(i0Var4);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU26;
                boolean zG10 = i0Var4.g(h1Var10) | i0Var4.i(fVar3);
                Object objU27 = i0Var4.U();
                if (zG10 || objU27 == w0Var) {
                    i4 = 1;
                    objU27 = new Function0() { // from class: in.swiggy.matchhours.ui.compose.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i4;
                            h1 h1Var11 = h1Var10;
                            in.swiggy.matchhours_kit.state.f fVar4 = fVar3;
                            switch (i8) {
                                case 0:
                                    ((a) h1Var11.getValue()).b.invoke(fVar4);
                                    break;
                                default:
                                    ((a) h1Var11.getValue()).f85262c.invoke(fVar4);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var4.t0(objU27);
                } else {
                    i4 = 1;
                }
                coil.compose.l.b(str5, null, p.i(qVarJ, lVar2, null, false, null, null, (Function0) objU27, 28), cVarA0, cVarA1, null, null, null, null, null, null, i0Var4, 36912, 0, 16352);
                i0Var = i0Var4;
                b(fVar3, ((Boolean) h1Var8.getValue()).booleanValue(), iVar2.f85294f, ((a) h1Var10.getValue()).f85263d, androidx.compose.ui.draw.h.d(n1.g(wVar.a(nVar, gVar4), -fJ13, -(fJ9 + fJ14)), -15.0f), i0Var, 0);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var3;
        iVar2 = iVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            final i iVar3 = iVar2;
            function2 = new Function2(iVar3, aVar, qVar, i2, i8) { // from class: in.swiggy.matchhours.ui.compose.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f85267a;
                public final /* synthetic */ i b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ a f85268c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f85269d;

                {
                    this.f85267a = i8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f85267a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            h.c(this.b, this.f85268c, this.f85269d, mVar2, j.t(9));
                            break;
                        default:
                            h.c(this.b, this.f85268c, this.f85269d, mVar2, j.t(9));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    public static final void d(final String str, final in.swiggy.matchhours_kit.state.f fVar, final in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar, final float f2, final float f3, m mVar, final int i2) {
        TextStyle textStyleL;
        TextColor textColorP;
        boolean z;
        TextInfoV2 textInfoV2J;
        String color;
        DlsFont dlsFontZ;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1281644817);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(fVar) ? 32 : 16) | (i0Var.i(eVar) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.d(f3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean zE = Intrinsics.e(fVar.a().f85354l, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE);
            TextInfoV2 textInfoV2J2 = eVar != null ? eVar.j() : null;
            TextStyleV2 textStyleV2L0 = zE ? TextStyleV2.BODY2_NEUTRAL_BLACK : TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD;
            LabelFont font = textInfoV2J2 != null ? textInfoV2J2.getFont() : null;
            if (font == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font, null)) == null) {
                textStyleL = null;
            } else {
                if (dlsFontZ == DlsFont.NOT_FOUND) {
                    dlsFontZ = null;
                }
                if (dlsFontZ != null) {
                    textStyleL = in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ);
                } else {
                    textStyleL = null;
                }
            }
            if (textStyleL != null) {
                textStyleV2L0 = com.facebook.appevents.c.I0(textStyleL);
            } else if (font != null) {
                textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(font, null));
            }
            if (eVar == null || (textInfoV2J = eVar.j()) == null || (color = textInfoV2J.getColor()) == null || (textColorP = in.swiggy.android.instamart_widgets.di.a.P(color, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE)) == null) {
                textColorP = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.matchhours.a.offer_text_width);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_22dp);
            float fJ3 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_36dp);
            float fJ4 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_35dp);
            float fJ5 = (kotlin.jvm.internal.m.j(i0Var, in.swiggy.matchhours.a.offer_container_height) - fJ2) - fJ3;
            long j2 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_BLACK, i0Var).b.f8385c;
            com.google.android.gms.dynamite.f.M(j2);
            long jF0 = com.google.android.gms.dynamite.f.F0(j2 & 1095216660480L, androidx.compose.ui.unit.o.c(j2) * 1.076923f);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            if ((eVar != null ? eVar.j() : null) != null) {
                dVar.c(str);
            } else if (zE) {
                int iH = dVar.h(new c0(0, jF0, null, 507));
                try {
                    int i4 = dVar.i(new s0(0L, 0L, null, new androidx.compose.ui.text.font.p(1), null, null, null, com.google.android.gms.dynamite.f.F0(4294967296L, -0.35f), null, null, null, 0L, null, null, 65399));
                    try {
                        dVar.c(str);
                        dVar.f(i4);
                        dVar.f(iH);
                    } catch (Throwable th) {
                        dVar.f(i4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    dVar.f(iH);
                    throw th2;
                }
            } else {
                int i5 = dVar.i(new s0(0L, 0L, null, new androidx.compose.ui.text.font.p(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527));
                try {
                    dVar.c(str);
                    dVar.f(i5);
                } catch (Throwable th3) {
                    dVar.f(i5);
                    throw th3;
                }
            }
            androidx.compose.ui.text.h hVarJ = dVar.j();
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            q qVarJ = y.j(n2.p(n1.g(androidx.compose.ui.n.b, fJ4, fJ2), fJ, fJ5), f2);
            boolean zD = i0Var.d(fJ) | ((57344 & i3) == 16384);
            Object objU = i0Var.U();
            if (zD || objU == l.f6605a) {
                z = true;
                objU = new in.swiggy.android.dls.compose.imagecard.e(fJ, f3, 1);
                i0Var.t0(objU);
            } else {
                z = true;
            }
            q qVarF = n1.f(qVarJ, (Function1) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            x.d(null, hVarJ, textStyleV2L0, textColorP, 2, null, 2, false, null, null, false, i0Var, 1597440, 1953);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, fVar, eVar, f2, f3, i2) { // from class: in.swiggy.matchhours.ui.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f85282a;
                public final /* synthetic */ in.swiggy.matchhours_kit.state.f b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e f85283c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f85284d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f85285e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    h.d(this.f85282a, this.b, this.f85283c, this.f85284d, this.f85285e, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final long e(long j2) {
        if (j2 < 1000000000000L) {
            j2 *= 1000;
        }
        long jCurrentTimeMillis = j2 - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            return 0L;
        }
        return jCurrentTimeMillis;
    }
}
