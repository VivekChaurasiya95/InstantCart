package in.swiggy.android.accounts.components.ui.header;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.material.i1;
import androidx.compose.material.k1;
import androidx.compose.material.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.window.v;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static final void a(final androidx.compose.ui.q qVar, in.swiggy.android.accounts.components.data.header.c cVar, androidx.compose.runtime.m mVar, final int i2) {
        final ?? r0;
        Integer numValueOf;
        a0 a0Var;
        int i3;
        long jN;
        int i4;
        TextColor textColor;
        TextColor textColor2;
        Integer numValueOf2;
        a0 a0Var2;
        int i5;
        long jN2;
        boolean z;
        boolean z2;
        final in.swiggy.android.accounts.components.data.header.c cVar2 = cVar;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-889267335);
        int i6 = (i0Var.i(cVar2) ? 32 : 16) | i2;
        final int i7 = 0;
        if (!i0Var.Z(i6 & 1, (i6 & 19) != 18)) {
            r0 = 1;
            i0Var.c0();
        } else {
            if (cVar2 == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(qVar, cVar2, i2, i7) { // from class: in.swiggy.android.accounts.components.ui.header.a

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f29432a;
                        public final /* synthetic */ androidx.compose.ui.q b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ in.swiggy.android.accounts.components.data.header.c f29433c;

                        {
                            this.f29432a = i7;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = this.f29432a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i8) {
                                case 0:
                                    t.a(this.b, this.f29433c, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                                default:
                                    t.a(this.b, this.f29433c, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z3 = cVar2.f29305c;
            in.swiggy.android.differentialapps.b bVar = cVar2.f29308f;
            boolean z4 = cVar2.f29306d;
            if (bVar != null) {
                numValueOf = Integer.valueOf(z4 ? in.swiggy.android.commonsui.ui.f.light_black : in.swiggy.android.commonsui.ui.f.white100);
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                i0Var.j0(-804630609);
                i0Var.s(false);
                a0Var = null;
            } else {
                i0Var.j0(-804630608);
                long jN3 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, numValueOf.intValue());
                i0Var.s(false);
                a0Var = new a0(jN3);
            }
            if (a0Var != null) {
                jN = a0Var.f7017a;
            } else {
                if (z4) {
                    i0Var.j0(112593572);
                    i3 = in.swiggy.android.commonsui.ui.f.light_black;
                } else {
                    i0Var.j0(112595167);
                    i3 = in.swiggy.android.commonsui.ui.f.white100;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i3);
                i0Var.s(false);
            }
            if (bVar != null) {
                i4 = z4 ? in.swiggy.android.commonsui.ui.f.white100 : in.swiggy.android.commonsui.ui.f.swiggy_one;
            } else {
                i4 = z4 ? in.swiggy.android.commonsui.ui.f.white100 : in.swiggy.android.commonsui.ui.f.swiggy_one;
            }
            if (bVar != null) {
                textColor = z4 ? TextColor.COLOR_NEGATIVE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                if (textColor == null) {
                    if (z4) {
                        textColor = TextColor.COLOR_NEGATIVE;
                    } else {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                }
            } else if (z4) {
                textColor = TextColor.COLOR_NEGATIVE;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
            if (bVar != null) {
                textColor2 = z4 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.COLOR_PRIMARY;
                if (textColor2 == null) {
                    if (z4) {
                        textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    } else {
                        textColor2 = TextColor.COLOR_PRIMARY;
                    }
                }
            } else if (z4) {
                textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            } else {
                textColor2 = TextColor.COLOR_PRIMARY;
            }
            if (bVar != null) {
                numValueOf2 = Integer.valueOf(!z4 ? in.swiggy.android.commonsui.ui.f.red_tint : in.swiggy.android.commonsui.ui.f.transparent);
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 == null) {
                i0Var.j0(-803613809);
                i0Var.s(false);
                a0Var2 = null;
            } else {
                i0Var.j0(-803613808);
                long jN4 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, numValueOf2.intValue());
                i0Var.s(false);
                a0Var2 = new a0(jN4);
            }
            if (a0Var2 != null) {
                jN2 = a0Var2.f7017a;
            } else {
                if (z4) {
                    i0Var.j0(112627906);
                    i5 = in.swiggy.android.commonsui.ui.f.transparent;
                } else {
                    i0Var.j0(112626401);
                    i5 = in.swiggy.android.commonsui.ui.f.red_tint;
                }
                jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i5);
                i0Var.s(false);
            }
            ThemeColorMode themeColorMode = ThemeColorMode.Light;
            if (cVar2.f29304a) {
                i0Var.j0(-803172771);
                String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.get_help);
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(40.0f));
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                boolean zI = i0Var.i(cVar2);
                Object objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new com.moengage.richnotification.internal.builder.e(cVar2, 29);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarA, lVar, null, false, null, null, (Function0) objU2, 28);
                boolean zG = i0Var.g(strA);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new i1(strA, 5);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                TextColor textColor3 = textColor;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf3 = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf3, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(40.0f);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(nVar, jN, fVarB), !z4 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jN2, androidx.compose.foundation.shape.g.b(40.0f)), 14.0f, 7.0f, z3 != 0 ? 6.0f : 14.0f, 7.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int i8 = i4;
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-1001596374, new g0(textColor2, 23), i0Var), i0Var, 48);
                if (z3) {
                    i0Var.j0(769980841);
                    androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i8), androidx.compose.foundation.shape.g.b(6.0f)), 6.0f, 2.0f, 6.0f, 2.0f);
                    cVar2 = cVar;
                    z2 = false;
                    z = true;
                    x.g(String.valueOf(cVar2.b), TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor3, qVarN2, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
                    i0Var = i0Var;
                } else {
                    cVar2 = cVar;
                    z = true;
                    z2 = false;
                    i0Var.j0(764862989);
                }
                i0Var.s(z2);
                a1.x(i0Var, z, z, z2);
                r0 = z;
            } else {
                r0 = 1;
                i0Var.j0(-806516183);
                i0Var.s(false);
            }
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(qVar, cVar2, i2, r0) { // from class: in.swiggy.android.accounts.components.ui.header.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f29432a;
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.accounts.components.data.header.c f29433c;

                {
                    this.f29432a = r0;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f29432a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            t.a(this.b, this.f29433c, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                        default:
                            t.a(this.b, this.f29433c, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:111:0x0359  */
    /* JADX WARN: Code duplicated, block: B:112:0x035d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0374  */
    /* JADX WARN: Code duplicated, block: B:116:0x0377  */
    /* JADX WARN: Code duplicated, block: B:119:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0401  */
    /* JADX WARN: Code duplicated, block: B:140:0x046d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0491  */
    /* JADX WARN: Code duplicated, block: B:147:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:148:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:151:0x04da  */
    /* JADX WARN: Code duplicated, block: B:152:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:155:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:158:0x0507  */
    /* JADX WARN: Code duplicated, block: B:159:0x0514  */
    /* JADX WARN: Code duplicated, block: B:162:0x053b  */
    /* JADX WARN: Code duplicated, block: B:164:0x054d  */
    /* JADX WARN: Code duplicated, block: B:167:0x058e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x0590  */
    /* JADX WARN: Code duplicated, block: B:191:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:193:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:196:0x0734  */
    /* JADX WARN: Code duplicated, block: B:198:0x073c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0762  */
    /* JADX WARN: Code duplicated, block: B:204:0x0767  */
    /* JADX WARN: Code duplicated, block: B:208:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:211:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:216:0x081b  */
    /* JADX WARN: Code duplicated, block: B:217:0x081f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0858  */
    /* JADX WARN: Code duplicated, block: B:221:0x085c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0886  */
    /* JADX WARN: Code duplicated, block: B:225:0x088a  */
    /* JADX WARN: Code duplicated, block: B:228:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:231:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:232:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:236:0x0949  */
    /* JADX WARN: Code duplicated, block: B:238:0x0951  */
    /* JADX WARN: Code duplicated, block: B:241:0x0977  */
    /* JADX WARN: Code duplicated, block: B:244:0x097c  */
    /* JADX WARN: Code duplicated, block: B:248:0x0994  */
    /* JADX WARN: Code duplicated, block: B:249:0x0997  */
    /* JADX WARN: Code duplicated, block: B:252:0x09be  */
    /* JADX WARN: Code duplicated, block: B:255:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:259:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:260:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:265:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:268:0x0a41 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:269:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a5d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0a79 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:277:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:94:0x02aa  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final in.swiggy.android.accounts.components.data.header.b bVar, final boolean z, Haptic haptic, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        final Haptic haptic2;
        y1 y1VarW;
        Function2 function2;
        boolean z2;
        long jC;
        boolean z3;
        in.swiggy.android.accounts.components.data.header.h hVar;
        boolean z4;
        Function2 function3;
        androidx.compose.ui.g gVar;
        ThemeType themeType;
        u0 u0Var;
        Function0 function0;
        in.swiggy.android.accounts.components.data.header.h hVar2;
        int i4;
        i0 i0Var;
        androidx.compose.ui.e eVar;
        androidx.compose.foundation.layout.d dVar;
        float f2;
        androidx.compose.ui.f fVar;
        androidx.compose.foundation.layout.f fVar2;
        int i5;
        Object objU;
        final in.swiggy.android.accounts.components.data.header.h hVar3;
        boolean zI;
        Object objU2;
        int i6;
        i0 i0Var2;
        boolean z5;
        Object objU3;
        h1 h1Var;
        Object objU4;
        Object objU5;
        h1 h1Var2;
        int i7;
        h1 h1Var3;
        androidx.compose.foundation.layout.e eVar2;
        Function0 function1;
        boolean zI2;
        Object objU6;
        w0 w0Var;
        boolean z6;
        w0 w0Var2;
        boolean zI3;
        Object objU7;
        w0 w0Var3;
        TextColor textColor;
        w0 w0Var4;
        boolean zI4;
        Object objU8;
        w0 w0Var5;
        TextColor textColor2;
        in.swiggy.android.accounts.components.data.header.h hVar4;
        w0 w0Var6;
        boolean z7;
        Object objU9;
        h1 h1Var4;
        in.swiggy.android.accounts.components.data.header.h hVar5;
        boolean zI5;
        Object objU10;
        boolean zG;
        Object objU11;
        boolean zG2;
        Object objU12;
        int i8;
        long jC2;
        w0 w0Var7;
        TextStyleV2 textStyleV2;
        w0 w0Var8;
        Function0 function4;
        boolean zI6;
        Object objU13;
        w0 w0Var9;
        w0 w0Var10;
        boolean zI7;
        Object objU14;
        w0 w0Var11;
        bVar.getClass();
        ArrayList arrayList = bVar.f29303a;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1312328756);
        int i9 = (i2 & 6) == 0 ? i2 | (i0Var3.i(bVar) ? 4 : 2) : i2;
        if (i0Var3.Z(i9 & 1, (i9 & 3) != 2)) {
            final Haptic haptic3 = (i3 & 4) != 0 ? Haptic.Weak : haptic;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof in.swiggy.android.accounts.components.data.header.h) {
                    arrayList2.add(obj);
                }
            }
            in.swiggy.android.accounts.components.data.header.h hVar6 = (in.swiggy.android.accounts.components.data.header.h) CollectionsKt.firstOrNull(arrayList2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (hVar6 == null) {
                i0Var3.j0(-1501069585);
                androidx.compose.foundation.layout.r.a(nVar, i0Var3, 6);
                i0Var3.s(false);
                y1VarW = i0Var3.w();
                if (y1VarW == null) {
                    return;
                }
                final int i10 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.accounts.components.ui.header.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i10) {
                            case 0:
                                ((Integer) obj3).intValue();
                                t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            case 1:
                                ((Integer) obj3).intValue();
                                t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            case 2:
                                ((Integer) obj3).intValue();
                                t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj3).intValue();
                                t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                String str = hVar6.f29325a;
                in.swiggy.android.accounts.components.data.header.c cVar = hVar6.f29331h;
                String str2 = hVar6.f29327d;
                boolean z8 = hVar6.f29335l;
                boolean z9 = hVar6.f29329f;
                i0Var3.j0(-1572445105);
                i0Var3.s(false);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof in.swiggy.android.accounts.components.data.footer.e) {
                        arrayList3.add(obj2);
                    }
                }
                in.swiggy.android.accounts.components.data.footer.e eVar3 = (in.swiggy.android.accounts.components.data.footer.e) CollectionsKt.firstOrNull(arrayList3);
                if (eVar3 == null) {
                    i0Var3.j0(-1500914833);
                    androidx.compose.foundation.layout.r.a(nVar, i0Var3, 6);
                    i0Var3.s(false);
                    y1VarW = i0Var3.w();
                    if (y1VarW == null) {
                        return;
                    }
                    final int i11 = 2;
                    function2 = new Function2() { // from class: in.swiggy.android.accounts.components.ui.header.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            switch (i11) {
                                case 0:
                                    ((Integer) obj4).intValue();
                                    t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                case 1:
                                    ((Integer) obj4).intValue();
                                    t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                case 2:
                                    ((Integer) obj4).intValue();
                                    t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj4).intValue();
                                    t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj3, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    i0Var3.j0(-1572440144);
                    i0Var3.s(false);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (obj3 instanceof in.swiggy.android.accounts.components.data.header.o) {
                            arrayList4.add(obj3);
                        }
                    }
                    in.swiggy.android.accounts.components.data.header.o oVar = (in.swiggy.android.accounts.components.data.header.o) CollectionsKt.firstOrNull(arrayList4);
                    if (oVar == null) {
                        i0Var3.j0(-1500763057);
                        androidx.compose.foundation.layout.r.a(nVar, i0Var3, 6);
                        i0Var3.s(false);
                        y1VarW = i0Var3.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i12 = 3;
                        function2 = new Function2() { // from class: in.swiggy.android.accounts.components.ui.header.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                switch (i12) {
                                    case 0:
                                        ((Integer) obj5).intValue();
                                        t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    case 1:
                                        ((Integer) obj5).intValue();
                                        t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    case 2:
                                        ((Integer) obj5).intValue();
                                        t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj5).intValue();
                                        t.b(bVar, z, haptic3, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        Haptic haptic4 = haptic3;
                        i0Var3.j0(-1572435341);
                        i0Var3.s(false);
                        Object objU15 = i0Var3.U();
                        w0 w0Var12 = androidx.compose.runtime.l.f6605a;
                        if (objU15 == w0Var12) {
                            objU15 = androidx.compose.runtime.t.p(Boolean.FALSE);
                            i0Var3.t0(objU15);
                        }
                        h1 h1Var5 = (h1) objU15;
                        Object objU16 = i0Var3.U();
                        if (objU16 == w0Var12) {
                            objU16 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.k(0L));
                            i0Var3.t0(objU16);
                        }
                        h1 h1Var6 = (h1) objU16;
                        ThemeType themeType2 = (ThemeType) i0Var3.k(in.swiggy.android.composer.common.s.f37745a);
                        int i13 = a0.f7016l;
                        long j2 = a0.f7009e;
                        u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.p.d(nVar, j2, u0Var2), 1.0f);
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function5 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function5);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function6 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var3, z0VarD, function6);
                        Function2 function7 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var3, kVarM, function7);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function8 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var3, numValueOf, function8);
                        Function1 function9 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var3, function9);
                        Function2 function10 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var3, qVarD, function10);
                        androidx.compose.ui.q qVarY = n2.y(nVar, null, 3);
                        ThemeType themeType3 = ThemeType.TOING;
                        androidx.compose.ui.n nVar2 = nVar;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(qVarY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, themeType2 == themeType3 ? 0.0f : 20.0f, 7), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3));
                        ThemeType themeType4 = ThemeType.INSTAMART_LIGHT;
                        if (themeType2 == themeType4) {
                            i0Var3.j0(1446300167);
                            i0Var3.j0(468356887);
                            w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z2 = false;
                            i0Var3.s(false);
                            jC = wVar.X();
                            i0Var3.s(false);
                        } else {
                            z2 = false;
                            i0Var3.j0(1446358323);
                            i0Var3.s(false);
                            jC = androidx.compose.ui.graphics.i0.c(4294962917L);
                        }
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, jC, u0Var2);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, z2);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarD2);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function5);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, z0VarD2, function6);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function7);
                        androidx.activity.a.u(iHashCode2, i0Var3, function8, i0Var3, function9);
                        androidx.compose.runtime.j.r(i0Var3, qVarD3, function10);
                        Boolean boolValueOf = str2 != null ? Boolean.valueOf(str2.equals(in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG)) : null;
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.e(boolValueOf, bool)) {
                            z3 = true;
                        } else if (Intrinsics.e(str2 != null ? Boolean.valueOf(str2.equals("BLACK")) : null, bool)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z9) {
                            hVar = hVar6;
                        } else {
                            if (z3) {
                                hVar = hVar6;
                                if (hVar.f29328e) {
                                }
                                if (!z4 || z8) {
                                    i0Var3.j0(2090208319);
                                    androidx.compose.ui.q qVarB = androidx.compose.foundation.layout.w.f3660a.b(nVar2);
                                    function3 = function7;
                                    gVar = gVar2;
                                    themeType = themeType4;
                                    u0Var = u0Var2;
                                    nVar2 = nVar2;
                                    function0 = function5;
                                    hVar2 = hVar;
                                    i4 = 0;
                                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(hVar.f29330g, i0Var3, 0), "", qVarB, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                                    i0Var = i0Var3;
                                    i0Var.s(false);
                                } else {
                                    i0Var3.j0(2084942690);
                                    i0Var3.s(false);
                                    hVar2 = hVar;
                                    themeType = themeType4;
                                    u0Var = u0Var2;
                                    gVar = gVar2;
                                    function3 = function7;
                                    i4 = 0;
                                    i0Var = i0Var3;
                                    function0 = function5;
                                }
                                androidx.compose.ui.n nVar3 = nVar2;
                                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7);
                                eVar = androidx.compose.ui.b.f6890m;
                                dVar = androidx.compose.foundation.layout.k.f3587c;
                                androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, i4);
                                int iHashCode3 = Long.hashCode(i0Var.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, a0VarA, function6);
                                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                                androidx.activity.a.u(iHashCode3, i0Var, function8, i0Var, function9);
                                androidx.compose.runtime.j.r(i0Var, qVarD4, function10);
                                if (themeType2 == themeType3) {
                                    f2 = 24.0f;
                                } else {
                                    f2 = 48.0f;
                                }
                                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 5);
                                fVar = androidx.compose.ui.b.f6888k;
                                fVar2 = androidx.compose.foundation.layout.k.f3586a;
                                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                                int iHashCode4 = Long.hashCode(i0Var.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, i2VarA, function6);
                                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                                androidx.activity.a.u(iHashCode4, i0Var, function8, i0Var, function9);
                                androidx.compose.runtime.j.r(i0Var, qVarD5, function10);
                                if (z4 == 0 || z8) {
                                    i5 = in.swiggy.android.commonsui.ui.f.white;
                                } else {
                                    i5 = in.swiggy.android.commonsui.ui.f.black95;
                                }
                                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar3, 16.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4);
                                objU = i0Var.U();
                                if (objU == w0Var12) {
                                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                                }
                                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                                hVar3 = hVar2;
                                zI = i0Var.i(hVar3);
                                objU2 = i0Var.U();
                                if (!zI || objU2 == w0Var12) {
                                    i6 = 0;
                                    objU2 = new c(hVar3, i6);
                                    i0Var.t0(objU2);
                                } else {
                                    i6 = 0;
                                }
                                int i14 = i5;
                                i0Var2 = i0Var;
                                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_back_arrow_16dp, i0Var, i6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.go_back), androidx.compose.foundation.p.i(qVarO3, lVar, null, false, null, null, (Function0) objU2, 28), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i5), 5), i0Var2, 8, 56);
                                n1.a(i0Var2, j2.a(nVar3, 1.0f));
                                if (cVar == null && cVar.f29307e) {
                                    i0Var2.j0(-350179008);
                                    a(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), cVar, i0Var2, 6);
                                    z5 = false;
                                } else {
                                    z5 = false;
                                    i0Var2.j0(-357193688);
                                }
                                i0Var2.s(z5);
                                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, z5);
                                int iHashCode5 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, nVar3);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function0);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD3, function6);
                                androidx.compose.runtime.j.r(i0Var2, kVarM5, function3);
                                androidx.activity.a.u(iHashCode5, i0Var2, function8, i0Var2, function9);
                                androidx.compose.runtime.j.r(i0Var2, qVarD6, function10);
                                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar3, 4.0f, 8.0f, 16.0f, 8.0f);
                                objU3 = i0Var2.U();
                                if (objU3 == w0Var12) {
                                    h1Var = h1Var6;
                                    objU3 = new androidx.compose.foundation.text.n(8, h1Var);
                                    i0Var2.t0(objU3);
                                } else {
                                    h1Var = r35;
                                }
                                androidx.compose.ui.q qVarB2 = j1.b(qVarN, (Function1) objU3);
                                objU4 = i0Var2.U();
                                if (objU4 == w0Var12) {
                                    objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                                }
                                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU4;
                                objU5 = i0Var2.U();
                                if (objU5 == w0Var12) {
                                    h1Var2 = h1Var5;
                                    objU5 = new androidx.compose.foundation.lazy.o(12, h1Var2);
                                    i0Var2.t0(objU5);
                                } else {
                                    h1Var2 = h1Var5;
                                }
                                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarB2, lVar2, null, false, null, null, (Function0) objU5, 28);
                                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_kebab_16dp, i0Var2, 0);
                                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                                    i0Var2.j0(-1348828309);
                                    i7 = in.swiggy.android.composer.d.close_menu;
                                } else {
                                    i0Var2.j0(-1348826680);
                                    i7 = in.swiggy.android.composer.d.open_menu;
                                }
                                String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i7);
                                i0Var2.s(false);
                                h1 h1Var7 = h1Var;
                                h1Var3 = h1Var2;
                                androidx.compose.foundation.p.a(cVarA0, strA, qVarI, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i14), 5), i0Var2, 8, 56);
                                i0Var2.s(true);
                                i0Var2.s(true);
                                eVar2 = androidx.compose.foundation.layout.k.f3589e;
                                if (!z4 || z8) {
                                    function1 = function0;
                                    i0Var3 = i0Var2;
                                    Function2 function11 = function3;
                                    i0Var3.j0(277424836);
                                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r12, 1.0f));
                                    i2 i2VarA2 = g2.a(fVar2, fVar, i0Var3, 48);
                                    int iHashCode6 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM6 = i0Var3.m();
                                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var3, qVarM);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, i2VarA2, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM6, function11);
                                    androidx.activity.a.u(iHashCode6, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD7, function10);
                                    androidx.compose.ui.q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.e(r12, 1.0f)));
                                    androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var3, 0);
                                    int iHashCode7 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM7 = i0Var3.m();
                                    androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var3, qVarH);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM7, function11);
                                    androidx.activity.a.u(iHashCode7, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD8, function10);
                                    i2 i2VarA3 = g2.a(fVar2, fVar, i0Var3, 48);
                                    int iHashCode8 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM8 = i0Var3.m();
                                    androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var3, r12);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, i2VarA3, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM8, function11);
                                    androidx.activity.a.u(iHashCode8, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD9, function10);
                                    String strO = o(String.valueOf(str));
                                    zI2 = i0Var3.i(hVar3);
                                    objU6 = i0Var3.U();
                                    if (zI2) {
                                        w0Var = w0Var12;
                                    } else {
                                        w0Var = w0Var12;
                                        if (objU6 != w0Var) {
                                            z6 = false;
                                        }
                                        w0Var2 = w0Var;
                                        x.g(strO, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                        i0Var3.s(true);
                                        androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                        androidx.compose.foundation.layout.a0 a0VarA3 = z.a(eVar2, eVar, i0Var3, 6);
                                        int iHashCode9 = Long.hashCode(i0Var3.T);
                                        androidx.compose.runtime.internal.k kVarM9 = i0Var3.m();
                                        androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var3, qVarO4);
                                        i0Var3.n0();
                                        if (i0Var3.S) {
                                            i0Var3.l(function1);
                                        } else {
                                            i0Var3.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var3, a0VarA3, function6);
                                        androidx.compose.runtime.j.r(i0Var3, kVarM9, function11);
                                        androidx.activity.a.u(iHashCode9, i0Var3, function8, i0Var3, function9);
                                        androidx.compose.runtime.j.r(i0Var3, qVarD10, function10);
                                        String str3 = hVar3.b;
                                        zI3 = i0Var3.i(hVar3);
                                        objU7 = i0Var3.U();
                                        if (zI3) {
                                            w0Var3 = w0Var2;
                                        } else {
                                            w0Var3 = w0Var2;
                                            if (objU7 == w0Var3) {
                                            }
                                            androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                            TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                            if (z9) {
                                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            w0Var4 = w0Var3;
                                            x.g(str3, textStyleV3, textColor, qVarB3, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                            String str4 = hVar3.f29326c;
                                            zI4 = i0Var3.i(hVar3);
                                            objU8 = i0Var3.U();
                                            if (zI4) {
                                                w0Var5 = w0Var4;
                                            } else {
                                                w0Var5 = w0Var4;
                                                if (objU8 == w0Var5) {
                                                }
                                                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                                if (z9) {
                                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                                } else {
                                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                                }
                                                hVar4 = hVar3;
                                                w0Var6 = w0Var5;
                                                x.g(str4, textStyleV3, textColor2, qVarB4, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                                z7 = true;
                                                i0Var3.s(true);
                                                i0Var3.s(true);
                                                i0Var3.s(true);
                                                i0Var3.s(false);
                                            }
                                            final int i15 = 2;
                                            objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj4) {
                                                    int i16 = i15;
                                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                    b0 b0Var = (b0) obj4;
                                                    switch (i16) {
                                                        case 0:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                            break;
                                                        case 1:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                            break;
                                                        case 2:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                            break;
                                                        case 3:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                            break;
                                                        case 4:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                            break;
                                                        default:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var3.t0(objU8);
                                            androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                            if (z9) {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            hVar4 = hVar3;
                                            w0Var6 = w0Var5;
                                            x.g(str4, textStyleV3, textColor2, qVarB5, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                            z7 = true;
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(false);
                                        }
                                        final int i16 = 1;
                                        objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i17 = i16;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i17) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU7);
                                        androidx.compose.ui.q qVarB6 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                        TextStyleV2 textStyleV4 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        if (z9) {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        w0Var4 = w0Var3;
                                        x.g(str3, textStyleV4, textColor, qVarB6, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                        String str5 = hVar3.f29326c;
                                        zI4 = i0Var3.i(hVar3);
                                        objU8 = i0Var3.U();
                                        if (zI4) {
                                            w0Var5 = w0Var4;
                                            if (objU8 == w0Var5) {
                                            }
                                            androidx.compose.ui.q qVarB7 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                            if (z9) {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            hVar4 = hVar3;
                                            w0Var6 = w0Var5;
                                            x.g(str5, textStyleV4, textColor2, qVarB7, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                            z7 = true;
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(false);
                                        } else {
                                            w0Var5 = w0Var4;
                                        }
                                        final int i17 = 2;
                                        objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i18 = i17;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i18) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU8);
                                        androidx.compose.ui.q qVarB8 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str5, textStyleV4, textColor2, qVarB8, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    }
                                    z6 = false;
                                    final Object[] objArr = 0 == true ? 1 : 0;
                                    objU6 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i18 = objArr;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i18) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU6);
                                    w0Var2 = w0Var;
                                    x.g(strO, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                    i0Var3.s(true);
                                    androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.foundation.layout.a0 a0VarA4 = z.a(eVar2, eVar, i0Var3, 6);
                                    int iHashCode10 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM10 = i0Var3.m();
                                    androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var3, qVarO5);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA4, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM10, function11);
                                    androidx.activity.a.u(iHashCode10, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD11, function10);
                                    String str6 = hVar3.b;
                                    zI3 = i0Var3.i(hVar3);
                                    objU7 = i0Var3.U();
                                    if (zI3) {
                                        w0Var3 = w0Var2;
                                        if (objU7 == w0Var3) {
                                        }
                                        androidx.compose.ui.q qVarB9 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                        TextStyleV2 textStyleV5 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        if (z9) {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        w0Var4 = w0Var3;
                                        x.g(str6, textStyleV5, textColor, qVarB9, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                        String str7 = hVar3.f29326c;
                                        zI4 = i0Var3.i(hVar3);
                                        objU8 = i0Var3.U();
                                        if (zI4) {
                                            w0Var5 = w0Var4;
                                            if (objU8 == w0Var5) {
                                            }
                                            androidx.compose.ui.q qVarB10 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                            if (z9) {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            hVar4 = hVar3;
                                            w0Var6 = w0Var5;
                                            x.g(str7, textStyleV5, textColor2, qVarB10, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                            z7 = true;
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(false);
                                        } else {
                                            w0Var5 = w0Var4;
                                        }
                                        final int i18 = 2;
                                        objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i19 = i18;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i19) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU8);
                                        androidx.compose.ui.q qVarB11 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str7, textStyleV5, textColor2, qVarB11, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var3 = w0Var2;
                                    }
                                    final int i19 = 1;
                                    objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i110 = i19;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i110) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU7);
                                    androidx.compose.ui.q qVarB12 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV6 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str6, textStyleV6, textColor, qVarB12, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str8 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB13 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str8, textStyleV6, textColor2, qVarB13, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i110 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i111 = i110;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i111) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB14 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str8, textStyleV6, textColor2, qVarB14, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    i0Var2.j0(281084913);
                                    androidx.compose.ui.q qVarH2 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(r12));
                                    if (themeType2 == themeType) {
                                        i0Var2.j0(281228939);
                                        i0Var2.j0(468356887);
                                        w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i8 = 0;
                                        i0Var2.s(false);
                                        jC2 = wVar2.X();
                                        i0Var2.s(false);
                                    } else {
                                        i8 = 0;
                                        i0Var2.j0(281298999);
                                        i0Var2.s(false);
                                        jC2 = androidx.compose.ui.graphics.i0.c(4294962917L);
                                    }
                                    androidx.compose.ui.q qVarD12 = androidx.compose.foundation.p.d(qVarH2, jC2, u0Var);
                                    androidx.compose.foundation.layout.a0 a0VarA5 = z.a(dVar, eVar, i0Var2, i8);
                                    int iHashCode11 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
                                    androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var2, qVarD12);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function0);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, a0VarA5, function6);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM11, function3);
                                    androidx.activity.a.u(iHashCode11, i0Var2, function8, i0Var2, function9);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD13, function10);
                                    androidx.compose.ui.q qVarO6 = androidx.compose.foundation.layout.k.o(nVar3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                    i2 i2VarA4 = g2.a(fVar2, fVar, i0Var2, 48);
                                    int iHashCode12 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM12 = i0Var2.m();
                                    androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, qVarO6);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function0);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, i2VarA4, function6);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM12, function3);
                                    androidx.activity.a.u(iHashCode12, i0Var2, function8, i0Var2, function9);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD14, function10);
                                    String strO2 = o(String.valueOf(str));
                                    boolean zI8 = i0Var2.i(hVar3);
                                    Object objU17 = i0Var2.U();
                                    if (zI8) {
                                        w0Var7 = w0Var12;
                                    } else {
                                        w0Var7 = w0Var12;
                                        if (objU17 == w0Var7) {
                                        }
                                        androidx.compose.ui.q qVarA2 = j2.a(androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU17), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 4.0f, 3), 1.0f);
                                        if (themeType2 == themeType3) {
                                            textStyleV2 = TextStyleV2.HEADER1_NEUTRAL_BLACK;
                                        } else {
                                            textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                                        }
                                        w0Var8 = w0Var7;
                                        function4 = function0;
                                        i0Var3 = i0Var2;
                                        Function2 function12 = function3;
                                        x.g(strO2, textStyleV2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVarA2, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597824, 0, 8096);
                                        i0Var3.s(true);
                                        androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.o(nVar3, 16.0f, in.swiggy.android.widgetlist.menufooter.di.a.n(4.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                                        androidx.compose.foundation.layout.a0 a0VarA6 = z.a(eVar2, eVar, i0Var3, 6);
                                        int iHashCode13 = Long.hashCode(i0Var3.T);
                                        androidx.compose.runtime.internal.k kVarM13 = i0Var3.m();
                                        androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var3, qVarE2);
                                        i0Var3.n0();
                                        if (i0Var3.S) {
                                            i0Var3.l(function4);
                                        } else {
                                            i0Var3.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var3, a0VarA6, function6);
                                        androidx.compose.runtime.j.r(i0Var3, kVarM13, function12);
                                        androidx.activity.a.u(iHashCode13, i0Var3, function8, i0Var3, function9);
                                        androidx.compose.runtime.j.r(i0Var3, qVarD15, function10);
                                        String str9 = hVar3.b;
                                        zI6 = i0Var3.i(hVar3);
                                        objU13 = i0Var3.U();
                                        if (zI6) {
                                            w0Var9 = w0Var8;
                                        } else {
                                            w0Var9 = w0Var8;
                                            if (objU13 == w0Var9) {
                                            }
                                            androidx.compose.ui.q qVarB15 = androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU13);
                                            TextStyleV2 textStyleV7 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                            TextColor textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                                            w0Var10 = w0Var9;
                                            x.g(str9, textStyleV7, textColor3, qVarB15, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                                            String str10 = hVar3.f29326c;
                                            zI7 = i0Var3.i(hVar3);
                                            objU14 = i0Var3.U();
                                            if (zI7) {
                                                w0Var11 = w0Var10;
                                            } else {
                                                w0Var11 = w0Var10;
                                                if (objU14 == w0Var11) {
                                                }
                                                hVar4 = hVar3;
                                                x.g(str10, textStyleV7, textColor3, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                                z7 = true;
                                                a1.x(i0Var3, true, true, false);
                                                w0Var6 = w0Var11;
                                            }
                                            final int i20 = 5;
                                            objU14 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj4) {
                                                    int i111 = i20;
                                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                    b0 b0Var = (b0) obj4;
                                                    switch (i111) {
                                                        case 0:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                            break;
                                                        case 1:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                            break;
                                                        case 2:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                            break;
                                                        case 3:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                            break;
                                                        case 4:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                            break;
                                                        default:
                                                            b0Var.getClass();
                                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var3.t0(objU14);
                                            hVar4 = hVar3;
                                            x.g(str10, textStyleV7, textColor3, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                            z7 = true;
                                            a1.x(i0Var3, true, true, false);
                                            w0Var6 = w0Var11;
                                        }
                                        final int i21 = 4;
                                        objU13 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i111 = i21;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i111) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU13);
                                        androidx.compose.ui.q qVarB16 = androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU13);
                                        TextStyleV2 textStyleV8 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        TextColor textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                                        w0Var10 = w0Var9;
                                        x.g(str9, textStyleV8, textColor4, qVarB16, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                                        String str11 = hVar3.f29326c;
                                        zI7 = i0Var3.i(hVar3);
                                        objU14 = i0Var3.U();
                                        if (zI7) {
                                            w0Var11 = w0Var10;
                                            if (objU14 == w0Var11) {
                                            }
                                            hVar4 = hVar3;
                                            x.g(str11, textStyleV8, textColor4, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                            z7 = true;
                                            a1.x(i0Var3, true, true, false);
                                            w0Var6 = w0Var11;
                                        } else {
                                            w0Var11 = w0Var10;
                                        }
                                        final int i22 = 5;
                                        objU14 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i111 = i22;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i111) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU14);
                                        hVar4 = hVar3;
                                        x.g(str11, textStyleV8, textColor4, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                        z7 = true;
                                        a1.x(i0Var3, true, true, false);
                                        w0Var6 = w0Var11;
                                    }
                                    final int i23 = 3;
                                    objU17 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i111 = i23;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i111) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(objU17);
                                    androidx.compose.ui.q qVarA3 = j2.a(androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU17), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 4.0f, 3), 1.0f);
                                    if (themeType2 == themeType3) {
                                        textStyleV2 = TextStyleV2.HEADER1_NEUTRAL_BLACK;
                                    } else {
                                        textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                                    }
                                    w0Var8 = w0Var7;
                                    function4 = function0;
                                    i0Var3 = i0Var2;
                                    Function2 function13 = function3;
                                    x.g(strO2, textStyleV2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVarA3, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597824, 0, 8096);
                                    i0Var3.s(true);
                                    androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar3, 16.0f, in.swiggy.android.widgetlist.menufooter.di.a.n(4.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                                    androidx.compose.foundation.layout.a0 a0VarA7 = z.a(eVar2, eVar, i0Var3, 6);
                                    int iHashCode14 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM14 = i0Var3.m();
                                    androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var3, qVarE3);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function4);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA7, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM14, function13);
                                    androidx.activity.a.u(iHashCode14, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD16, function10);
                                    String str12 = hVar3.b;
                                    zI6 = i0Var3.i(hVar3);
                                    objU13 = i0Var3.U();
                                    if (zI6) {
                                        w0Var9 = w0Var8;
                                        if (objU13 == w0Var9) {
                                        }
                                        androidx.compose.ui.q qVarB17 = androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU13);
                                        TextStyleV2 textStyleV9 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        TextColor textColor5 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                                        w0Var10 = w0Var9;
                                        x.g(str12, textStyleV9, textColor5, qVarB17, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                                        String str13 = hVar3.f29326c;
                                        zI7 = i0Var3.i(hVar3);
                                        objU14 = i0Var3.U();
                                        if (zI7) {
                                            w0Var11 = w0Var10;
                                            if (objU14 == w0Var11) {
                                            }
                                            hVar4 = hVar3;
                                            x.g(str13, textStyleV9, textColor5, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                            z7 = true;
                                            a1.x(i0Var3, true, true, false);
                                            w0Var6 = w0Var11;
                                        } else {
                                            w0Var11 = w0Var10;
                                        }
                                        final int i24 = 5;
                                        objU14 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i111 = i24;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i111) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU14);
                                        hVar4 = hVar3;
                                        x.g(str13, textStyleV9, textColor5, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                        z7 = true;
                                        a1.x(i0Var3, true, true, false);
                                        w0Var6 = w0Var11;
                                    } else {
                                        w0Var9 = w0Var8;
                                    }
                                    final int i25 = 4;
                                    objU13 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i111 = i25;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i111) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU13);
                                    androidx.compose.ui.q qVarB18 = androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU13);
                                    TextStyleV2 textStyleV10 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    TextColor textColor6 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                                    w0Var10 = w0Var9;
                                    x.g(str12, textStyleV10, textColor6, qVarB18, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                                    String str14 = hVar3.f29326c;
                                    zI7 = i0Var3.i(hVar3);
                                    objU14 = i0Var3.U();
                                    if (zI7) {
                                        w0Var11 = w0Var10;
                                        if (objU14 == w0Var11) {
                                        }
                                        hVar4 = hVar3;
                                        x.g(str14, textStyleV10, textColor6, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                        z7 = true;
                                        a1.x(i0Var3, true, true, false);
                                        w0Var6 = w0Var11;
                                    } else {
                                        w0Var11 = w0Var10;
                                    }
                                    final int i26 = 5;
                                    objU14 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i111 = i26;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i111) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU14);
                                    hVar4 = hVar3;
                                    x.g(str14, textStyleV10, textColor6, androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                    z7 = true;
                                    a1.x(i0Var3, true, true, false);
                                    w0Var6 = w0Var11;
                                }
                                i0Var3.s(z7);
                                i0Var3.s(z7);
                                boolean zBooleanValue = ((Boolean) h1Var3.getValue()).booleanValue();
                                long j3 = ((androidx.compose.ui.unit.k) h1Var7.getValue()).f8732a;
                                objU9 = i0Var3.U();
                                if (objU9 == w0Var6) {
                                    h1Var4 = h1Var3;
                                    objU9 = new androidx.compose.foundation.lazy.o(13, h1Var4);
                                    i0Var3.t0(objU9);
                                } else {
                                    h1Var4 = h1Var3;
                                }
                                Function0 function14 = (Function0) objU9;
                                hVar5 = hVar4;
                                zI5 = i0Var3.i(hVar5);
                                objU10 = i0Var3.U();
                                if (zI5 || objU10 == w0Var6) {
                                    objU10 = new com.moengage.pushbase.internal.action.b(hVar5, h1Var4, false, 19);
                                    i0Var3.t0(objU10);
                                }
                                Function0 function15 = (Function0) objU10;
                                zG = i0Var3.g(oVar);
                                objU11 = i0Var3.U();
                                if (zG || objU11 == w0Var6) {
                                    objU11 = new com.moengage.pushbase.internal.action.b(oVar, h1Var4, false, 20);
                                    i0Var3.t0(objU11);
                                }
                                Function0 function16 = (Function0) objU11;
                                zG2 = i0Var3.g(eVar3);
                                objU12 = i0Var3.U();
                                if (zG2 || objU12 == w0Var6) {
                                    objU12 = new com.moengage.pushbase.internal.action.b(eVar3, h1Var4, false, 21);
                                    i0Var3.t0(objU12);
                                }
                                c(zBooleanValue, j3, function14, function15, function16, (Function0) objU12, i0Var3, 384);
                                i0Var3.s(true);
                                haptic2 = haptic4;
                            } else {
                                hVar = hVar6;
                            }
                            z4 = false;
                            if (z4) {
                                i0Var3.j0(2090208319);
                                androidx.compose.ui.q qVarB19 = androidx.compose.foundation.layout.w.f3660a.b(nVar2);
                                function3 = function7;
                                gVar = gVar2;
                                themeType = themeType4;
                                u0Var = u0Var2;
                                nVar2 = nVar2;
                                function0 = function5;
                                hVar2 = hVar;
                                i4 = 0;
                                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(hVar.f29330g, i0Var3, 0), "", qVarB19, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                                i0Var = i0Var3;
                                i0Var.s(false);
                            } else {
                                i0Var3.j0(2090208319);
                                androidx.compose.ui.q qVarB110 = androidx.compose.foundation.layout.w.f3660a.b(nVar2);
                                function3 = function7;
                                gVar = gVar2;
                                themeType = themeType4;
                                u0Var = u0Var2;
                                nVar2 = nVar2;
                                function0 = function5;
                                hVar2 = hVar;
                                i4 = 0;
                                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(hVar.f29330g, i0Var3, 0), "", qVarB110, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                                i0Var = i0Var3;
                                i0Var.s(false);
                            }
                            androidx.compose.ui.n nVar4 = nVar2;
                            androidx.compose.ui.q qVarO7 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7);
                            eVar = androidx.compose.ui.b.f6890m;
                            dVar = androidx.compose.foundation.layout.k.f3587c;
                            androidx.compose.foundation.layout.a0 a0VarA8 = z.a(dVar, eVar, i0Var, i4);
                            int iHashCode15 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM15 = i0Var.m();
                            androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var, qVarO7);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, a0VarA8, function6);
                            androidx.compose.runtime.j.r(i0Var, kVarM15, function3);
                            androidx.activity.a.u(iHashCode15, i0Var, function8, i0Var, function9);
                            androidx.compose.runtime.j.r(i0Var, qVarD17, function10);
                            if (themeType2 == themeType3) {
                                f2 = 24.0f;
                            } else {
                                f2 = 48.0f;
                            }
                            androidx.compose.ui.q qVarO8 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 5);
                            fVar = androidx.compose.ui.b.f6888k;
                            fVar2 = androidx.compose.foundation.layout.k.f3586a;
                            i2 i2VarA5 = g2.a(fVar2, fVar, i0Var, 48);
                            int iHashCode16 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM16 = i0Var.m();
                            androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarO8);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, i2VarA5, function6);
                            androidx.compose.runtime.j.r(i0Var, kVarM16, function3);
                            androidx.activity.a.u(iHashCode16, i0Var, function8, i0Var, function9);
                            androidx.compose.runtime.j.r(i0Var, qVarD18, function10);
                            if (z4 == 0) {
                                i5 = in.swiggy.android.commonsui.ui.f.white;
                            } else {
                                i5 = in.swiggy.android.commonsui.ui.f.white;
                            }
                            androidx.compose.ui.q qVarO9 = androidx.compose.foundation.layout.k.o(nVar4, 16.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4);
                            objU = i0Var.U();
                            if (objU == w0Var12) {
                                objU = androidx.camera.camera2.internal.l.e(i0Var);
                            }
                            androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU;
                            hVar3 = hVar2;
                            zI = i0Var.i(hVar3);
                            objU2 = i0Var.U();
                            if (zI) {
                                i6 = 0;
                                objU2 = new c(hVar3, i6);
                                i0Var.t0(objU2);
                            } else {
                                i6 = 0;
                                objU2 = new c(hVar3, i6);
                                i0Var.t0(objU2);
                            }
                            int i111 = i5;
                            i0Var2 = i0Var;
                            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_back_arrow_16dp, i0Var, i6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.go_back), androidx.compose.foundation.p.i(qVarO9, lVar3, null, false, null, null, (Function0) objU2, 28), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i5), 5), i0Var2, 8, 56);
                            n1.a(i0Var2, j2.a(nVar4, 1.0f));
                            if (cVar == null) {
                                z5 = false;
                                i0Var2.j0(-357193688);
                            } else {
                                z5 = false;
                                i0Var2.j0(-357193688);
                            }
                            i0Var2.s(z5);
                            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, z5);
                            int iHashCode17 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM17 = i0Var2.m();
                            androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var2, nVar4);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD4, function6);
                            androidx.compose.runtime.j.r(i0Var2, kVarM17, function3);
                            androidx.activity.a.u(iHashCode17, i0Var2, function8, i0Var2, function9);
                            androidx.compose.runtime.j.r(i0Var2, qVarD19, function10);
                            androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(nVar4, 4.0f, 8.0f, 16.0f, 8.0f);
                            objU3 = i0Var2.U();
                            if (objU3 == w0Var12) {
                                h1Var = h1Var6;
                                objU3 = new androidx.compose.foundation.text.n(8, h1Var);
                                i0Var2.t0(objU3);
                            } else {
                                h1Var = r35;
                            }
                            androidx.compose.ui.q qVarB20 = j1.b(qVarN2, (Function1) objU3);
                            objU4 = i0Var2.U();
                            if (objU4 == w0Var12) {
                                objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            androidx.compose.foundation.interaction.l lVar4 = (androidx.compose.foundation.interaction.l) objU4;
                            objU5 = i0Var2.U();
                            if (objU5 == w0Var12) {
                                h1Var2 = h1Var5;
                                objU5 = new androidx.compose.foundation.lazy.o(12, h1Var2);
                                i0Var2.t0(objU5);
                            } else {
                                h1Var2 = h1Var5;
                            }
                            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarB20, lVar4, null, false, null, null, (Function0) objU5, 28);
                            androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_kebab_16dp, i0Var2, 0);
                            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                                i0Var2.j0(-1348828309);
                                i7 = in.swiggy.android.composer.d.close_menu;
                            } else {
                                i0Var2.j0(-1348826680);
                                i7 = in.swiggy.android.composer.d.open_menu;
                            }
                            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i7);
                            i0Var2.s(false);
                            h1 h1Var8 = h1Var;
                            h1Var3 = h1Var2;
                            androidx.compose.foundation.p.a(cVarA1, strA2, qVarI2, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i111), 5), i0Var2, 8, 56);
                            i0Var2.s(true);
                            i0Var2.s(true);
                            eVar2 = androidx.compose.foundation.layout.k.f3589e;
                            if (z4) {
                                function1 = function0;
                                i0Var3 = i0Var2;
                                Function2 function17 = function3;
                                i0Var3.j0(277424836);
                                androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r12, 1.0f));
                                i2 i2VarA6 = g2.a(fVar2, fVar, i0Var3, 48);
                                int iHashCode18 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM18 = i0Var3.m();
                                androidx.compose.ui.q qVarD20 = androidx.compose.ui.j.d(i0Var3, qVarM2);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA6, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM18, function17);
                                androidx.activity.a.u(iHashCode18, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD20, function10);
                                androidx.compose.ui.q qVarH3 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.e(r12, 1.0f)));
                                androidx.compose.foundation.layout.a0 a0VarA9 = z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode19 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM19 = i0Var3.m();
                                androidx.compose.ui.q qVarD21 = androidx.compose.ui.j.d(i0Var3, qVarH3);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA9, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM19, function17);
                                androidx.activity.a.u(iHashCode19, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD21, function10);
                                i2 i2VarA7 = g2.a(fVar2, fVar, i0Var3, 48);
                                int iHashCode20 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM20 = i0Var3.m();
                                androidx.compose.ui.q qVarD22 = androidx.compose.ui.j.d(i0Var3, r12);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA7, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM20, function17);
                                androidx.activity.a.u(iHashCode20, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD22, function10);
                                String strO3 = o(String.valueOf(str));
                                zI2 = i0Var3.i(hVar3);
                                objU6 = i0Var3.U();
                                if (zI2) {
                                    w0Var = w0Var12;
                                    if (objU6 != w0Var) {
                                        z6 = false;
                                    }
                                    w0Var2 = w0Var;
                                    x.g(strO3, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                    i0Var3.s(true);
                                    androidx.compose.ui.q qVarO10 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.foundation.layout.a0 a0VarA10 = z.a(eVar2, eVar, i0Var3, 6);
                                    int iHashCode110 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM110 = i0Var3.m();
                                    androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var3, qVarO10);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA10, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM110, function17);
                                    androidx.activity.a.u(iHashCode110, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD110, function10);
                                    String str15 = hVar3.b;
                                    zI3 = i0Var3.i(hVar3);
                                    objU7 = i0Var3.U();
                                    if (zI3) {
                                        w0Var3 = w0Var2;
                                        if (objU7 == w0Var3) {
                                        }
                                        androidx.compose.ui.q qVarB111 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                        TextStyleV2 textStyleV11 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        if (z9) {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        w0Var4 = w0Var3;
                                        x.g(str15, textStyleV11, textColor, qVarB111, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                        String str16 = hVar3.f29326c;
                                        zI4 = i0Var3.i(hVar3);
                                        objU8 = i0Var3.U();
                                        if (zI4) {
                                            w0Var5 = w0Var4;
                                            if (objU8 == w0Var5) {
                                            }
                                            androidx.compose.ui.q qVarB112 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                            if (z9) {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            hVar4 = hVar3;
                                            w0Var6 = w0Var5;
                                            x.g(str16, textStyleV11, textColor2, qVarB112, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                            z7 = true;
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(false);
                                        } else {
                                            w0Var5 = w0Var4;
                                        }
                                        final int i112 = 2;
                                        objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i113 = i112;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i113) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU8);
                                        androidx.compose.ui.q qVarB113 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str16, textStyleV11, textColor2, qVarB113, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var3 = w0Var2;
                                    }
                                    final int i113 = 1;
                                    objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i114 = i113;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i114) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU7);
                                    androidx.compose.ui.q qVarB114 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV12 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str15, textStyleV12, textColor, qVarB114, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str17 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB115 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str17, textStyleV12, textColor2, qVarB115, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i114 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i115 = i114;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i115) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB116 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str17, textStyleV12, textColor2, qVarB116, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var = w0Var12;
                                }
                                z6 = false;
                                final int objArr2 = 0 == true ? 1 : 0;
                                objU6 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i115 = objArr2;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i115) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU6);
                                w0Var2 = w0Var;
                                x.g(strO3, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                i0Var3.s(true);
                                androidx.compose.ui.q qVarO11 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.foundation.layout.a0 a0VarA11 = z.a(eVar2, eVar, i0Var3, 6);
                                int iHashCode111 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM111 = i0Var3.m();
                                androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var3, qVarO11);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA11, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM111, function17);
                                androidx.activity.a.u(iHashCode111, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD111, function10);
                                String str18 = hVar3.b;
                                zI3 = i0Var3.i(hVar3);
                                objU7 = i0Var3.U();
                                if (zI3) {
                                    w0Var3 = w0Var2;
                                    if (objU7 == w0Var3) {
                                    }
                                    androidx.compose.ui.q qVarB117 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV13 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str18, textStyleV13, textColor, qVarB117, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str19 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB118 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str19, textStyleV13, textColor2, qVarB118, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i115 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i116 = i115;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i116) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB119 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str19, textStyleV13, textColor2, qVarB119, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var3 = w0Var2;
                                }
                                final int i116 = 1;
                                objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i117 = i116;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i117) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU7);
                                androidx.compose.ui.q qVarB1110 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV14 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str18, textStyleV14, textColor, qVarB1110, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str110 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB1111 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str110, textStyleV14, textColor2, qVarB1111, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i117 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i118 = i117;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i118) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB1112 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str110, textStyleV14, textColor2, qVarB1112, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                function1 = function0;
                                i0Var3 = i0Var2;
                                Function2 function18 = function3;
                                i0Var3.j0(277424836);
                                androidx.compose.ui.q qVarM3 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r12, 1.0f));
                                i2 i2VarA8 = g2.a(fVar2, fVar, i0Var3, 48);
                                int iHashCode112 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM112 = i0Var3.m();
                                androidx.compose.ui.q qVarD23 = androidx.compose.ui.j.d(i0Var3, qVarM3);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA8, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM112, function18);
                                androidx.activity.a.u(iHashCode112, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD23, function10);
                                androidx.compose.ui.q qVarH4 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.e(r12, 1.0f)));
                                androidx.compose.foundation.layout.a0 a0VarA12 = z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode113 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM113 = i0Var3.m();
                                androidx.compose.ui.q qVarD24 = androidx.compose.ui.j.d(i0Var3, qVarH4);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA12, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM113, function18);
                                androidx.activity.a.u(iHashCode113, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD24, function10);
                                i2 i2VarA9 = g2.a(fVar2, fVar, i0Var3, 48);
                                int iHashCode21 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM21 = i0Var3.m();
                                androidx.compose.ui.q qVarD25 = androidx.compose.ui.j.d(i0Var3, r12);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA9, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM21, function18);
                                androidx.activity.a.u(iHashCode21, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD25, function10);
                                String strO4 = o(String.valueOf(str));
                                zI2 = i0Var3.i(hVar3);
                                objU6 = i0Var3.U();
                                if (zI2) {
                                    w0Var = w0Var12;
                                    if (objU6 != w0Var) {
                                        z6 = false;
                                    }
                                    w0Var2 = w0Var;
                                    x.g(strO4, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                    i0Var3.s(true);
                                    androidx.compose.ui.q qVarO12 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.foundation.layout.a0 a0VarA13 = z.a(eVar2, eVar, i0Var3, 6);
                                    int iHashCode114 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM114 = i0Var3.m();
                                    androidx.compose.ui.q qVarD112 = androidx.compose.ui.j.d(i0Var3, qVarO12);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function1);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA13, function6);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM114, function18);
                                    androidx.activity.a.u(iHashCode114, i0Var3, function8, i0Var3, function9);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD112, function10);
                                    String str111 = hVar3.b;
                                    zI3 = i0Var3.i(hVar3);
                                    objU7 = i0Var3.U();
                                    if (zI3) {
                                        w0Var3 = w0Var2;
                                        if (objU7 == w0Var3) {
                                        }
                                        androidx.compose.ui.q qVarB1113 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                        TextStyleV2 textStyleV15 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                        if (z9) {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        w0Var4 = w0Var3;
                                        x.g(str111, textStyleV15, textColor, qVarB1113, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                        String str112 = hVar3.f29326c;
                                        zI4 = i0Var3.i(hVar3);
                                        objU8 = i0Var3.U();
                                        if (zI4) {
                                            w0Var5 = w0Var4;
                                            if (objU8 == w0Var5) {
                                            }
                                            androidx.compose.ui.q qVarB1114 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                            if (z9) {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                            } else {
                                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                            }
                                            hVar4 = hVar3;
                                            w0Var6 = w0Var5;
                                            x.g(str112, textStyleV15, textColor2, qVarB1114, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                            z7 = true;
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(true);
                                            i0Var3.s(false);
                                        } else {
                                            w0Var5 = w0Var4;
                                        }
                                        final int i118 = 2;
                                        objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                int i119 = i118;
                                                in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                                b0 b0Var = (b0) obj4;
                                                switch (i119) {
                                                    case 0:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 1:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    case 2:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                    case 3:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                        break;
                                                    case 4:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                        break;
                                                    default:
                                                        b0Var.getClass();
                                                        y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var3.t0(objU8);
                                        androidx.compose.ui.q qVarB1115 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str112, textStyleV15, textColor2, qVarB1115, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var3 = w0Var2;
                                    }
                                    final int i119 = 1;
                                    objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i1110 = i119;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i1110) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU7);
                                    androidx.compose.ui.q qVarB1116 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV16 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str111, textStyleV16, textColor, qVarB1116, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str113 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB1117 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str113, textStyleV16, textColor2, qVarB1117, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i1110 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i1111 = i1110;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i1111) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB1118 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str113, textStyleV16, textColor2, qVarB1118, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var = w0Var12;
                                }
                                z6 = false;
                                final int objArr3 = 0 == true ? 1 : 0;
                                objU6 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1111 = objArr3;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1111) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU6);
                                w0Var2 = w0Var;
                                x.g(strO4, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                i0Var3.s(true);
                                androidx.compose.ui.q qVarO13 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.foundation.layout.a0 a0VarA14 = z.a(eVar2, eVar, i0Var3, 6);
                                int iHashCode115 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM115 = i0Var3.m();
                                androidx.compose.ui.q qVarD113 = androidx.compose.ui.j.d(i0Var3, qVarO13);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA14, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM115, function18);
                                androidx.activity.a.u(iHashCode115, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD113, function10);
                                String str114 = hVar3.b;
                                zI3 = i0Var3.i(hVar3);
                                objU7 = i0Var3.U();
                                if (zI3) {
                                    w0Var3 = w0Var2;
                                    if (objU7 == w0Var3) {
                                    }
                                    androidx.compose.ui.q qVarB1119 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV17 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str114, textStyleV17, textColor, qVarB1119, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str115 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB11110 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str115, textStyleV17, textColor2, qVarB11110, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i1111 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i1112 = i1111;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i1112) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB11111 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str115, textStyleV17, textColor2, qVarB11111, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var3 = w0Var2;
                                }
                                final int i1112 = 1;
                                objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1113 = i1112;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1113) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU7);
                                androidx.compose.ui.q qVarB11112 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV18 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str114, textStyleV18, textColor, qVarB11112, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str116 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB11113 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str116, textStyleV18, textColor2, qVarB11113, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i1113 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1114 = i1113;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1114) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB11114 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str116, textStyleV18, textColor2, qVarB11114, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            }
                            i0Var3.s(z7);
                            i0Var3.s(z7);
                            boolean zBooleanValue2 = ((Boolean) h1Var3.getValue()).booleanValue();
                            long j4 = ((androidx.compose.ui.unit.k) h1Var8.getValue()).f8732a;
                            objU9 = i0Var3.U();
                            if (objU9 == w0Var6) {
                                h1Var4 = h1Var3;
                                objU9 = new androidx.compose.foundation.lazy.o(13, h1Var4);
                                i0Var3.t0(objU9);
                            } else {
                                h1Var4 = h1Var3;
                            }
                            Function0 function19 = (Function0) objU9;
                            hVar5 = hVar4;
                            zI5 = i0Var3.i(hVar5);
                            objU10 = i0Var3.U();
                            if (zI5) {
                                objU10 = new com.moengage.pushbase.internal.action.b(hVar5, h1Var4, false, 19);
                                i0Var3.t0(objU10);
                            } else {
                                objU10 = new com.moengage.pushbase.internal.action.b(hVar5, h1Var4, false, 19);
                                i0Var3.t0(objU10);
                            }
                            Function0 function110 = (Function0) objU10;
                            zG = i0Var3.g(oVar);
                            objU11 = i0Var3.U();
                            if (zG) {
                                objU11 = new com.moengage.pushbase.internal.action.b(oVar, h1Var4, false, 20);
                                i0Var3.t0(objU11);
                            } else {
                                objU11 = new com.moengage.pushbase.internal.action.b(oVar, h1Var4, false, 20);
                                i0Var3.t0(objU11);
                            }
                            Function0 function111 = (Function0) objU11;
                            zG2 = i0Var3.g(eVar3);
                            objU12 = i0Var3.U();
                            if (zG2) {
                                objU12 = new com.moengage.pushbase.internal.action.b(eVar3, h1Var4, false, 21);
                                i0Var3.t0(objU12);
                            } else {
                                objU12 = new com.moengage.pushbase.internal.action.b(eVar3, h1Var4, false, 21);
                                i0Var3.t0(objU12);
                            }
                            c(zBooleanValue2, j4, function19, function110, function111, (Function0) objU12, i0Var3, 384);
                            i0Var3.s(true);
                            haptic2 = haptic4;
                        }
                        z4 = true;
                        if (z4) {
                            i0Var3.j0(2090208319);
                            androidx.compose.ui.q qVarB1120 = androidx.compose.foundation.layout.w.f3660a.b(nVar2);
                            function3 = function7;
                            gVar = gVar2;
                            themeType = themeType4;
                            u0Var = u0Var2;
                            nVar2 = nVar2;
                            function0 = function5;
                            hVar2 = hVar;
                            i4 = 0;
                            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(hVar.f29330g, i0Var3, 0), "", qVarB1120, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            i0Var = i0Var3;
                            i0Var.s(false);
                        } else {
                            i0Var3.j0(2090208319);
                            androidx.compose.ui.q qVarB1121 = androidx.compose.foundation.layout.w.f3660a.b(nVar2);
                            function3 = function7;
                            gVar = gVar2;
                            themeType = themeType4;
                            u0Var = u0Var2;
                            nVar2 = nVar2;
                            function0 = function5;
                            hVar2 = hVar;
                            i4 = 0;
                            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(hVar.f29330g, i0Var3, 0), "", qVarB1121, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            i0Var = i0Var3;
                            i0Var.s(false);
                        }
                        androidx.compose.ui.n nVar5 = nVar2;
                        androidx.compose.ui.q qVarO14 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7);
                        eVar = androidx.compose.ui.b.f6890m;
                        dVar = androidx.compose.foundation.layout.k.f3587c;
                        androidx.compose.foundation.layout.a0 a0VarA15 = z.a(dVar, eVar, i0Var, i4);
                        int iHashCode116 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM116 = i0Var.m();
                        androidx.compose.ui.q qVarD114 = androidx.compose.ui.j.d(i0Var, qVarO14);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, a0VarA15, function6);
                        androidx.compose.runtime.j.r(i0Var, kVarM116, function3);
                        androidx.activity.a.u(iHashCode116, i0Var, function8, i0Var, function9);
                        androidx.compose.runtime.j.r(i0Var, qVarD114, function10);
                        if (themeType2 == themeType3) {
                            f2 = 24.0f;
                        } else {
                            f2 = 48.0f;
                        }
                        androidx.compose.ui.q qVarO15 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 5);
                        fVar = androidx.compose.ui.b.f6888k;
                        fVar2 = androidx.compose.foundation.layout.k.f3586a;
                        i2 i2VarA10 = g2.a(fVar2, fVar, i0Var, 48);
                        int iHashCode117 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM117 = i0Var.m();
                        androidx.compose.ui.q qVarD115 = androidx.compose.ui.j.d(i0Var, qVarO15);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA10, function6);
                        androidx.compose.runtime.j.r(i0Var, kVarM117, function3);
                        androidx.activity.a.u(iHashCode117, i0Var, function8, i0Var, function9);
                        androidx.compose.runtime.j.r(i0Var, qVarD115, function10);
                        if (z4 == 0) {
                            i5 = in.swiggy.android.commonsui.ui.f.white;
                        } else {
                            i5 = in.swiggy.android.commonsui.ui.f.white;
                        }
                        androidx.compose.ui.q qVarO16 = androidx.compose.foundation.layout.k.o(nVar5, 16.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4);
                        objU = i0Var.U();
                        if (objU == w0Var12) {
                            objU = androidx.camera.camera2.internal.l.e(i0Var);
                        }
                        androidx.compose.foundation.interaction.l lVar5 = (androidx.compose.foundation.interaction.l) objU;
                        hVar3 = hVar2;
                        zI = i0Var.i(hVar3);
                        objU2 = i0Var.U();
                        if (zI) {
                            i6 = 0;
                            objU2 = new c(hVar3, i6);
                            i0Var.t0(objU2);
                        } else {
                            i6 = 0;
                            objU2 = new c(hVar3, i6);
                            i0Var.t0(objU2);
                        }
                        int i1114 = i5;
                        i0Var2 = i0Var;
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_back_arrow_16dp, i0Var, i6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.go_back), androidx.compose.foundation.p.i(qVarO16, lVar5, null, false, null, null, (Function0) objU2, 28), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i5), 5), i0Var2, 8, 56);
                        n1.a(i0Var2, j2.a(nVar5, 1.0f));
                        if (cVar == null) {
                            z5 = false;
                            i0Var2.j0(-357193688);
                        } else {
                            z5 = false;
                            i0Var2.j0(-357193688);
                        }
                        i0Var2.s(z5);
                        z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar, z5);
                        int iHashCode118 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM118 = i0Var2.m();
                        androidx.compose.ui.q qVarD116 = androidx.compose.ui.j.d(i0Var2, nVar5);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD5, function6);
                        androidx.compose.runtime.j.r(i0Var2, kVarM118, function3);
                        androidx.activity.a.u(iHashCode118, i0Var2, function8, i0Var2, function9);
                        androidx.compose.runtime.j.r(i0Var2, qVarD116, function10);
                        androidx.compose.ui.q qVarN3 = androidx.compose.foundation.layout.k.n(nVar5, 4.0f, 8.0f, 16.0f, 8.0f);
                        objU3 = i0Var2.U();
                        if (objU3 == w0Var12) {
                            h1Var = h1Var6;
                            objU3 = new androidx.compose.foundation.text.n(8, h1Var);
                            i0Var2.t0(objU3);
                        } else {
                            h1Var = r35;
                        }
                        androidx.compose.ui.q qVarB21 = j1.b(qVarN3, (Function1) objU3);
                        objU4 = i0Var2.U();
                        if (objU4 == w0Var12) {
                            objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar6 = (androidx.compose.foundation.interaction.l) objU4;
                        objU5 = i0Var2.U();
                        if (objU5 == w0Var12) {
                            h1Var2 = h1Var5;
                            objU5 = new androidx.compose.foundation.lazy.o(12, h1Var2);
                            i0Var2.t0(objU5);
                        } else {
                            h1Var2 = h1Var5;
                        }
                        androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(qVarB21, lVar6, null, false, null, null, (Function0) objU5, 28);
                        androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_kebab_16dp, i0Var2, 0);
                        if (((Boolean) h1Var2.getValue()).booleanValue()) {
                            i0Var2.j0(-1348828309);
                            i7 = in.swiggy.android.composer.d.close_menu;
                        } else {
                            i0Var2.j0(-1348826680);
                            i7 = in.swiggy.android.composer.d.open_menu;
                        }
                        String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i7);
                        i0Var2.s(false);
                        h1 h1Var9 = h1Var;
                        h1Var3 = h1Var2;
                        androidx.compose.foundation.p.a(cVarA2, strA3, qVarI3, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i1114), 5), i0Var2, 8, 56);
                        i0Var2.s(true);
                        i0Var2.s(true);
                        eVar2 = androidx.compose.foundation.layout.k.f3589e;
                        if (z4) {
                            function1 = function0;
                            i0Var3 = i0Var2;
                            Function2 function112 = function3;
                            i0Var3.j0(277424836);
                            androidx.compose.ui.q qVarM4 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r12, 1.0f));
                            i2 i2VarA11 = g2.a(fVar2, fVar, i0Var3, 48);
                            int iHashCode119 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM119 = i0Var3.m();
                            androidx.compose.ui.q qVarD26 = androidx.compose.ui.j.d(i0Var3, qVarM4);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA11, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM119, function112);
                            androidx.activity.a.u(iHashCode119, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD26, function10);
                            androidx.compose.ui.q qVarH5 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.e(r12, 1.0f)));
                            androidx.compose.foundation.layout.a0 a0VarA16 = z.a(dVar, eVar, i0Var3, 0);
                            int iHashCode1110 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM1110 = i0Var3.m();
                            androidx.compose.ui.q qVarD27 = androidx.compose.ui.j.d(i0Var3, qVarH5);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA16, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM1110, function112);
                            androidx.activity.a.u(iHashCode1110, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD27, function10);
                            i2 i2VarA12 = g2.a(fVar2, fVar, i0Var3, 48);
                            int iHashCode22 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM22 = i0Var3.m();
                            androidx.compose.ui.q qVarD28 = androidx.compose.ui.j.d(i0Var3, r12);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA12, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM22, function112);
                            androidx.activity.a.u(iHashCode22, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD28, function10);
                            String strO5 = o(String.valueOf(str));
                            zI2 = i0Var3.i(hVar3);
                            objU6 = i0Var3.U();
                            if (zI2) {
                                w0Var = w0Var12;
                                if (objU6 != w0Var) {
                                    z6 = false;
                                }
                                w0Var2 = w0Var;
                                x.g(strO5, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                i0Var3.s(true);
                                androidx.compose.ui.q qVarO17 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.foundation.layout.a0 a0VarA17 = z.a(eVar2, eVar, i0Var3, 6);
                                int iHashCode1111 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM1111 = i0Var3.m();
                                androidx.compose.ui.q qVarD117 = androidx.compose.ui.j.d(i0Var3, qVarO17);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA17, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM1111, function112);
                                androidx.activity.a.u(iHashCode1111, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD117, function10);
                                String str117 = hVar3.b;
                                zI3 = i0Var3.i(hVar3);
                                objU7 = i0Var3.U();
                                if (zI3) {
                                    w0Var3 = w0Var2;
                                    if (objU7 == w0Var3) {
                                    }
                                    androidx.compose.ui.q qVarB11115 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV19 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str117, textStyleV19, textColor, qVarB11115, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str118 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB11116 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str118, textStyleV19, textColor2, qVarB11116, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i1115 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i1116 = i1115;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i1116) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB11117 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str118, textStyleV19, textColor2, qVarB11117, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var3 = w0Var2;
                                }
                                final int i1116 = 1;
                                objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1117 = i1116;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1117) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU7);
                                androidx.compose.ui.q qVarB11118 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV110 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str117, textStyleV110, textColor, qVarB11118, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str119 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB11119 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str119, textStyleV110, textColor2, qVarB11119, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i1117 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1118 = i1117;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1118) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB111110 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str119, textStyleV110, textColor2, qVarB111110, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var = w0Var12;
                            }
                            z6 = false;
                            final int objArr4 = 0 == true ? 1 : 0;
                            objU6 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i1118 = objArr4;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i1118) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU6);
                            w0Var2 = w0Var;
                            x.g(strO5, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                            i0Var3.s(true);
                            androidx.compose.ui.q qVarO18 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                            androidx.compose.foundation.layout.a0 a0VarA18 = z.a(eVar2, eVar, i0Var3, 6);
                            int iHashCode1112 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM1112 = i0Var3.m();
                            androidx.compose.ui.q qVarD118 = androidx.compose.ui.j.d(i0Var3, qVarO18);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA18, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM1112, function112);
                            androidx.activity.a.u(iHashCode1112, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD118, function10);
                            String str1110 = hVar3.b;
                            zI3 = i0Var3.i(hVar3);
                            objU7 = i0Var3.U();
                            if (zI3) {
                                w0Var3 = w0Var2;
                                if (objU7 == w0Var3) {
                                }
                                androidx.compose.ui.q qVarB111111 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV111 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str1110, textStyleV111, textColor, qVarB111111, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str1111 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB111112 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str1111, textStyleV111, textColor2, qVarB111112, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i1118 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i1119 = i1118;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i1119) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB111113 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str1111, textStyleV111, textColor2, qVarB111113, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var3 = w0Var2;
                            }
                            final int i1119 = 1;
                            objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11110 = i1119;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i11110) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU7);
                            androidx.compose.ui.q qVarB111114 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                            TextStyleV2 textStyleV112 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                            if (z9) {
                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            } else {
                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                            }
                            w0Var4 = w0Var3;
                            x.g(str1110, textStyleV112, textColor, qVarB111114, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                            String str1112 = hVar3.f29326c;
                            zI4 = i0Var3.i(hVar3);
                            objU8 = i0Var3.U();
                            if (zI4) {
                                w0Var5 = w0Var4;
                                if (objU8 == w0Var5) {
                                }
                                androidx.compose.ui.q qVarB111115 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str1112, textStyleV112, textColor2, qVarB111115, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var5 = w0Var4;
                            }
                            final int i11110 = 2;
                            objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11111 = i11110;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i11111) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU8);
                            androidx.compose.ui.q qVarB111116 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                            if (z9) {
                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            } else {
                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                            }
                            hVar4 = hVar3;
                            w0Var6 = w0Var5;
                            x.g(str1112, textStyleV112, textColor2, qVarB111116, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                            z7 = true;
                            i0Var3.s(true);
                            i0Var3.s(true);
                            i0Var3.s(true);
                            i0Var3.s(false);
                        } else {
                            function1 = function0;
                            i0Var3 = i0Var2;
                            Function2 function113 = function3;
                            i0Var3.j0(277424836);
                            androidx.compose.ui.q qVarM5 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(r12, 1.0f));
                            i2 i2VarA13 = g2.a(fVar2, fVar, i0Var3, 48);
                            int iHashCode1113 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM1113 = i0Var3.m();
                            androidx.compose.ui.q qVarD29 = androidx.compose.ui.j.d(i0Var3, qVarM5);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA13, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM1113, function113);
                            androidx.activity.a.u(iHashCode1113, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD29, function10);
                            androidx.compose.ui.q qVarH6 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.e(r12, 1.0f)));
                            androidx.compose.foundation.layout.a0 a0VarA19 = z.a(dVar, eVar, i0Var3, 0);
                            int iHashCode1114 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM1114 = i0Var3.m();
                            androidx.compose.ui.q qVarD210 = androidx.compose.ui.j.d(i0Var3, qVarH6);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA19, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM1114, function113);
                            androidx.activity.a.u(iHashCode1114, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD210, function10);
                            i2 i2VarA14 = g2.a(fVar2, fVar, i0Var3, 48);
                            int iHashCode23 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM23 = i0Var3.m();
                            androidx.compose.ui.q qVarD211 = androidx.compose.ui.j.d(i0Var3, r12);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA14, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM23, function113);
                            androidx.activity.a.u(iHashCode23, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD211, function10);
                            String strO6 = o(String.valueOf(str));
                            zI2 = i0Var3.i(hVar3);
                            objU6 = i0Var3.U();
                            if (zI2) {
                                w0Var = w0Var12;
                                if (objU6 != w0Var) {
                                    z6 = false;
                                }
                                w0Var2 = w0Var;
                                x.g(strO6, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                                i0Var3.s(true);
                                androidx.compose.ui.q qVarO19 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.foundation.layout.a0 a0VarA110 = z.a(eVar2, eVar, i0Var3, 6);
                                int iHashCode1115 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM1115 = i0Var3.m();
                                androidx.compose.ui.q qVarD119 = androidx.compose.ui.j.d(i0Var3, qVarO19);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA110, function6);
                                androidx.compose.runtime.j.r(i0Var3, kVarM1115, function113);
                                androidx.activity.a.u(iHashCode1115, i0Var3, function8, i0Var3, function9);
                                androidx.compose.runtime.j.r(i0Var3, qVarD119, function10);
                                String str1113 = hVar3.b;
                                zI3 = i0Var3.i(hVar3);
                                objU7 = i0Var3.U();
                                if (zI3) {
                                    w0Var3 = w0Var2;
                                    if (objU7 == w0Var3) {
                                    }
                                    androidx.compose.ui.q qVarB111117 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                    TextStyleV2 textStyleV113 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                    if (z9) {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    w0Var4 = w0Var3;
                                    x.g(str1113, textStyleV113, textColor, qVarB111117, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                    String str1114 = hVar3.f29326c;
                                    zI4 = i0Var3.i(hVar3);
                                    objU8 = i0Var3.U();
                                    if (zI4) {
                                        w0Var5 = w0Var4;
                                        if (objU8 == w0Var5) {
                                        }
                                        androidx.compose.ui.q qVarB111118 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                        if (z9) {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        } else {
                                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                        }
                                        hVar4 = hVar3;
                                        w0Var6 = w0Var5;
                                        x.g(str1114, textStyleV113, textColor2, qVarB111118, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                        z7 = true;
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(true);
                                        i0Var3.s(false);
                                    } else {
                                        w0Var5 = w0Var4;
                                    }
                                    final int i11111 = 2;
                                    objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            int i11112 = i11111;
                                            in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                            b0 b0Var = (b0) obj4;
                                            switch (i11112) {
                                                case 0:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 1:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                case 2:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                                case 3:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                    break;
                                                case 4:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                    break;
                                                default:
                                                    b0Var.getClass();
                                                    y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU8);
                                    androidx.compose.ui.q qVarB111119 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str1114, textStyleV113, textColor2, qVarB111119, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var3 = w0Var2;
                                }
                                final int i11112 = 1;
                                objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i11113 = i11112;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i11113) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU7);
                                androidx.compose.ui.q qVarB1111110 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV114 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str1113, textStyleV114, textColor, qVarB1111110, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str1115 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB1111111 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str1115, textStyleV114, textColor2, qVarB1111111, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i11113 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i11114 = i11113;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i11114) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB1111112 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str1115, textStyleV114, textColor2, qVarB1111112, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var = w0Var12;
                            }
                            z6 = false;
                            final int objArr5 = 0 == true ? 1 : 0;
                            objU6 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11114 = objArr5;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i11114) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU6);
                            w0Var2 = w0Var;
                            x.g(strO6, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(j2.a(androidx.compose.ui.semantics.r.b(r12, z6, (Function1) objU6), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                            i0Var3.s(true);
                            androidx.compose.ui.q qVarO110 = androidx.compose.foundation.layout.k.o(r12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                            androidx.compose.foundation.layout.a0 a0VarA111 = z.a(eVar2, eVar, i0Var3, 6);
                            int iHashCode1116 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM1116 = i0Var3.m();
                            androidx.compose.ui.q qVarD1110 = androidx.compose.ui.j.d(i0Var3, qVarO110);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA111, function6);
                            androidx.compose.runtime.j.r(i0Var3, kVarM1116, function113);
                            androidx.activity.a.u(iHashCode1116, i0Var3, function8, i0Var3, function9);
                            androidx.compose.runtime.j.r(i0Var3, qVarD1110, function10);
                            String str1116 = hVar3.b;
                            zI3 = i0Var3.i(hVar3);
                            objU7 = i0Var3.U();
                            if (zI3) {
                                w0Var3 = w0Var2;
                                if (objU7 == w0Var3) {
                                }
                                androidx.compose.ui.q qVarB1111113 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                                TextStyleV2 textStyleV115 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                                if (z9) {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                w0Var4 = w0Var3;
                                x.g(str1116, textStyleV115, textColor, qVarB1111113, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                                String str1117 = hVar3.f29326c;
                                zI4 = i0Var3.i(hVar3);
                                objU8 = i0Var3.U();
                                if (zI4) {
                                    w0Var5 = w0Var4;
                                    if (objU8 == w0Var5) {
                                    }
                                    androidx.compose.ui.q qVarB1111114 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                    if (z9) {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                    } else {
                                        textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                    }
                                    hVar4 = hVar3;
                                    w0Var6 = w0Var5;
                                    x.g(str1117, textStyleV115, textColor2, qVarB1111114, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                    z7 = true;
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    i0Var3.s(false);
                                } else {
                                    w0Var5 = w0Var4;
                                }
                                final int i11114 = 2;
                                objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        int i11115 = i11114;
                                        in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                        b0 b0Var = (b0) obj4;
                                        switch (i11115) {
                                            case 0:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 1:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            case 2:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                            case 3:
                                                b0Var.getClass();
                                                y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                                break;
                                            case 4:
                                                b0Var.getClass();
                                                y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                                break;
                                            default:
                                                b0Var.getClass();
                                                y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU8);
                                androidx.compose.ui.q qVarB1111115 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str1117, textStyleV115, textColor2, qVarB1111115, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var3 = w0Var2;
                            }
                            final int i11115 = 1;
                            objU7 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11116 = i11115;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i11116) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU7);
                            androidx.compose.ui.q qVarB1111116 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU7);
                            TextStyleV2 textStyleV116 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                            if (z9) {
                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            } else {
                                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                            }
                            w0Var4 = w0Var3;
                            x.g(str1116, textStyleV116, textColor, qVarB1111116, 1, null, 0, false, null, false, null, null, null, i0Var3, 24624, 0, 8160);
                            String str1118 = hVar3.f29326c;
                            zI4 = i0Var3.i(hVar3);
                            objU8 = i0Var3.U();
                            if (zI4) {
                                w0Var5 = w0Var4;
                                if (objU8 == w0Var5) {
                                }
                                androidx.compose.ui.q qVarB1111117 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                                if (z9) {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                } else {
                                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                                }
                                hVar4 = hVar3;
                                w0Var6 = w0Var5;
                                x.g(str1118, textStyleV116, textColor2, qVarB1111117, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                                z7 = true;
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                w0Var5 = w0Var4;
                            }
                            final int i11116 = 2;
                            objU8 = new Function1() { // from class: in.swiggy.android.accounts.components.ui.header.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11117 = i11116;
                                    in.swiggy.android.accounts.components.data.header.h hVar7 = hVar3;
                                    b0 b0Var = (b0) obj4;
                                    switch (i11117) {
                                        case 0:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 1:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        case 2:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                        case 3:
                                            b0Var.getClass();
                                            y.h(b0Var, "USERNAME. " + hVar7.f29325a);
                                            break;
                                        case 4:
                                            b0Var.getClass();
                                            y.h(b0Var, "PHONE NUMBER. " + hVar7.b);
                                            break;
                                        default:
                                            b0Var.getClass();
                                            y.h(b0Var, "EMAIL. " + hVar7.f29326c);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU8);
                            androidx.compose.ui.q qVarB1111118 = androidx.compose.ui.semantics.r.b(r12, false, (Function1) objU8);
                            if (z9) {
                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            } else {
                                textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                            }
                            hVar4 = hVar3;
                            w0Var6 = w0Var5;
                            x.g(str1118, textStyleV116, textColor2, qVarB1111118, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
                            z7 = true;
                            i0Var3.s(true);
                            i0Var3.s(true);
                            i0Var3.s(true);
                            i0Var3.s(false);
                        }
                        i0Var3.s(z7);
                        i0Var3.s(z7);
                        boolean zBooleanValue3 = ((Boolean) h1Var3.getValue()).booleanValue();
                        long j5 = ((androidx.compose.ui.unit.k) h1Var9.getValue()).f8732a;
                        objU9 = i0Var3.U();
                        if (objU9 == w0Var6) {
                            h1Var4 = h1Var3;
                            objU9 = new androidx.compose.foundation.lazy.o(13, h1Var4);
                            i0Var3.t0(objU9);
                        } else {
                            h1Var4 = h1Var3;
                        }
                        Function0 function114 = (Function0) objU9;
                        hVar5 = hVar4;
                        zI5 = i0Var3.i(hVar5);
                        objU10 = i0Var3.U();
                        if (zI5) {
                            objU10 = new com.moengage.pushbase.internal.action.b(hVar5, h1Var4, false, 19);
                            i0Var3.t0(objU10);
                        } else {
                            objU10 = new com.moengage.pushbase.internal.action.b(hVar5, h1Var4, false, 19);
                            i0Var3.t0(objU10);
                        }
                        Function0 function115 = (Function0) objU10;
                        zG = i0Var3.g(oVar);
                        objU11 = i0Var3.U();
                        if (zG) {
                            objU11 = new com.moengage.pushbase.internal.action.b(oVar, h1Var4, false, 20);
                            i0Var3.t0(objU11);
                        } else {
                            objU11 = new com.moengage.pushbase.internal.action.b(oVar, h1Var4, false, 20);
                            i0Var3.t0(objU11);
                        }
                        Function0 function116 = (Function0) objU11;
                        zG2 = i0Var3.g(eVar3);
                        objU12 = i0Var3.U();
                        if (zG2) {
                            objU12 = new com.moengage.pushbase.internal.action.b(eVar3, h1Var4, false, 21);
                            i0Var3.t0(objU12);
                        } else {
                            objU12 = new com.moengage.pushbase.internal.action.b(eVar3, h1Var4, false, 21);
                            i0Var3.t0(objU12);
                        }
                        c(zBooleanValue3, j5, function114, function115, function116, (Function0) objU12, i0Var3, 384);
                        i0Var3.s(true);
                        haptic2 = haptic4;
                    }
                }
            }
            y1VarW.f6839d = function2;
        }
        i0Var3.c0();
        haptic2 = haptic;
        y1VarW = i0Var3.w();
        if (y1VarW != null) {
            final int i27 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.accounts.components.ui.header.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    switch (i27) {
                        case 0:
                            ((Integer) obj5).intValue();
                            t.b(bVar, z, haptic2, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        case 1:
                            ((Integer) obj5).intValue();
                            t.b(bVar, z, haptic2, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        case 2:
                            ((Integer) obj5).intValue();
                            t.b(bVar, z, haptic2, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj5).intValue();
                            t.b(bVar, z, haptic2, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void c(final boolean z, final long j2, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, androidx.compose.runtime.m mVar, final int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(634412581);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.f(j2) ? 32 : 16) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z) {
                i0Var.j0(-95843111);
                in.swiggy.android.composer.common.w.a(androidx.compose.ui.b.f6880c, j2, function0, new v(30, false, false, false), androidx.compose.runtime.internal.g.d(557089908, new i(function1, function2, function3), i0Var), i0Var, (i3 & 112) | 28038, 0);
            } else {
                i0Var.j0(-97466333);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, j2, function0, function1, function2, function3, i2) { // from class: in.swiggy.android.accounts.components.ui.header.j

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f29449a;
                public final /* synthetic */ long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f29450c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f29451d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f29452e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f29453f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(385);
                    t.c(this.f29449a, this.b, this.f29450c, this.f29451d, this.f29452e, this.f29453f, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(in.swiggy.android.accounts.components.data.header.e eVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        final in.swiggy.android.accounts.components.data.header.e eVar2 = eVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-35344404);
        int i3 = i2 | (i0Var.g(eVar2) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            final Haptic haptic2 = Haptic.Weak;
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            j0 j0Var = (j0) i0Var.k(k0.f44780a);
            Function0 function0 = eVar2.f29315e;
            boolean z = eVar2.f29316f;
            function0.invoke();
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.app_update);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarI = androidx.transition.o.I(androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.foundation.p.d(nVar2, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_item_in_app_update)), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), ((Number) y2VarB.getValue()).floatValue());
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(qVarI, androidx.compose.foundation.shape.g.b(20.0f)), 1.0f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.divider_color), androidx.compose.foundation.shape.g.b(20.0f));
            boolean zI = i0Var.i(view) | ((i3 & 14) == 4);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                final int i4 = 0;
                objU2 = new Function0() { // from class: in.swiggy.android.accounts.components.ui.header.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        in.swiggy.android.accounts.components.data.header.e eVar3 = eVar2;
                        Haptic haptic3 = haptic2;
                        View view2 = view;
                        switch (i5) {
                            case 0:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic3);
                                eVar3.f29314d.invoke();
                                break;
                            default:
                                in.swiggy.android.widget.grid.meals.view.di.a.C(view2, haptic3);
                                eVar3.f29314d.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, (Function0) objU2, 28);
            boolean zG = i0Var.g(strA);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = new i1(strA, 7);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarI2, (Function1) objU3);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarA, 16.0f);
            androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar3, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            haptic = haptic2;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_app_update_available, i0Var, 0), "", androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar3, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            eVar2 = eVar;
            i0Var = i0Var;
            x.g(eVar2.f29312a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            if (z) {
                nVar = nVar2;
                i0Var.j0(-743810330);
            } else {
                i0Var.j0(-738268274);
                nVar = nVar2;
                x.g(eVar2.f29313c, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            }
            i0Var.s(false);
            i0Var.s(true);
            if (z) {
                i0Var.j0(-1091485726);
                x.g(eVar2.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.z(nVar, null, 3), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
                i0Var.s(false);
            } else {
                i0Var.j0(-1090191321);
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.z(nVar, null, 3), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d))), com.google.android.gms.dynamite.f.b0(i0Var).X(), u0Var), 12.0f, 8.0f);
                in.swiggy.android.commons.utils.c.p(eVar2.b, qVarL, com.google.android.gms.dynamite.f.b0(i0Var).I(), in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var, 14), null, 0L, null, 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1367e, false, i0Var, 0, 0, 196592);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        Haptic haptic3 = haptic;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(eVar2, haptic3, i2, 21);
        }
    }

    public static final void e(String str, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1607057707);
        int i3 = i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            x.g(str, textStyleV2, textColor, in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.i(qVarE, (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28), 16.0f, 8.0f), str), 0, new androidx.compose.ui.text.style.j(1), 0, false, null, false, null, null, null, i0Var, 438, 0, 8144);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(i2, str, function0);
        }
    }

    public static final void f(in.swiggy.android.accounts.components.data.header.g gVar, float f2, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        float f3;
        float f4;
        String str = gVar.f29322a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(249106784);
        int i3 = i2 | (i0Var.g(gVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | 384;
        boolean z = false;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            if (((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue()) {
                f3 = 0.95f;
                f4 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, "scale", null, i0Var, 3072, 22);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.double_tap_to_open, new Object[]{str}, i0Var);
            String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.double_tap_to_open, new Object[]{str}, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.transition.o.I(n2.s(in.swiggy.android.menu.header.s.l(nVar, strZ2), f2), ((Number) y2VarB.getValue()).floatValue()), androidx.compose.foundation.shape.g.b(20.0f));
            c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.composer.common.f.f37664d, f4);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarA, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(20.0f));
            int i4 = in.swiggy.android.composer.d.test_tag_item_my_vouchers;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG2 = h2.g(qVarG, in.swiggy.android.widget.instamart.grid.di.a.z(i4, new Object[]{lowerCase}, i0Var));
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new i1(strZ, 9);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarG2, (Function1) objU2);
            boolean zI = i0Var.i(view) | ((i3 & 14) == 4);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.gestures.h(21, view, haptic3, gVar);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarA2, lVar, null, false, null, null, (Function0) objU3, 28), 10.0f, 12.0f, 12.0f, 12.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(hVar, eVar, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(gVar.f29324d, i0Var, 0), "", n2.s(nVar, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var = i0Var;
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar2 = nVar;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 2, 2, null);
            i0Var.j0(1906170155);
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                androidx.compose.ui.n nVar3 = nVar2;
                i0 i0Var2 = i0Var;
                x.g((String) it.next(), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar3, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                it = it;
                z = z;
                i0Var = i0Var2;
                nVar2 = nVar3;
            }
            a1.x(i0Var, z, true, true);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(gVar, f2, haptic2, i2, 2);
        }
    }

    public static final void g(in.swiggy.android.accounts.components.data.header.l lVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-705329167);
        int i4 = i2 | (i0Var.i(lVar) ? 4 : 2) | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar2, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.c(androidx.transition.o.I(n2.e(nVar, 1.0f), ((Number) y2VarB.getValue()).floatValue()), new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(new a0(in.swiggy.android.composer.theme.colors.a.b), new a0(in.swiggy.android.composer.theme.colors.a.f38996c))), androidx.compose.foundation.shape.g.b(16.0f), 4), androidx.compose.foundation.shape.g.b(16.0f));
            boolean zI = i0Var.i(view) | i0Var.i(lVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                i3 = 24;
                objU2 = new androidx.compose.foundation.gestures.h(i3, view, haptic3, lVar);
                i0Var.t0(objU2);
            } else {
                i3 = 24;
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarA, lVar2, null, false, null, null, (Function0) objU2, 28);
            boolean zI2 = i0Var.i(lVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new coil3.disk.a(lVar, 14);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3), 8.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_one_blck_badge, i0Var, 0), "", new v2(fVar), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.q qVarA2 = j2.a(androidx.compose.foundation.layout.k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(new v2(fVar)), 1.0f);
            String text = lVar.f29354a.getText();
            if (text == null) {
                text = "";
            }
            x.g(text, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, qVarA2, 2, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            i0Var = i0Var;
            v2 v2Var = new v2(fVar);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_cl_right_arrow, i0Var, 0);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, "", v2Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.i(), 5), i0Var, 56, 56);
            i0Var.s(true);
            i0Var.s(true);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(lVar, haptic2, i2, 24);
        }
    }

    public static final void h(in.swiggy.android.accounts.components.data.header.n nVar, float f2, Haptic haptic, androidx.compose.runtime.m mVar, int i2, int i3) {
        float f3;
        int i4;
        i0 i0Var;
        Haptic haptic2;
        float f4;
        Function2 function2;
        Function1 function1;
        Haptic haptic3;
        Function2 function3;
        androidx.compose.ui.n nVar2;
        String str = nVar.b;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-245878972);
        int i5 = i2 | (i0Var2.i(nVar) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            f3 = f2;
        } else {
            f3 = f2;
            i4 = i5 | (i0Var2.d(f3) ? 32 : 16);
        }
        int i7 = i4 | 384;
        boolean z = false;
        if (i0Var2.Z(i7 & 1, (i7 & 147) != 146)) {
            float f5 = i6 != 0 ? 0.0f : f3;
            Haptic haptic4 = Haptic.Weak;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var = i0Var2;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var2).getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            int i8 = in.swiggy.android.composer.d.double_tap_to_open;
            Integer num = nVar.f29366g;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i8, new Object[]{str}, i0Var);
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.transition.o.I(n2.s(nVar3, f5), ((Number) y2VarB.getValue()).floatValue()), androidx.compose.foundation.shape.g.b(20.0f));
            c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.composer.common.f.f37664d, 1.0f);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarA, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(20.0f));
            int i9 = in.swiggy.android.composer.d.test_tag_item_manage_addresses;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG2 = h2.g(qVarG, in.swiggy.android.widget.instamart.grid.di.a.z(i9, new Object[]{lowerCase}, i0Var));
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new i1(strZ, 10);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarG2, (Function1) objU2);
            boolean zI = i0Var.i(view) | i0Var.i(nVar);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.gestures.h(27, view, haptic4, nVar);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarA2, lVar, null, false, null, null, (Function0) objU3, 28), 10.0f, 12.0f, 12.0f, 12.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(hVar, eVar, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            if (num != null) {
                i0Var.j0(-654385337);
                function2 = function5;
                haptic3 = haptic4;
                function3 = function4;
                nVar2 = nVar3;
                function1 = function7;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), "", n2.s(nVar3, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
            } else {
                function2 = function5;
                function1 = function7;
                haptic3 = haptic4;
                function3 = function4;
                nVar2 = nVar3;
                i0Var.j0(-658661880);
            }
            i0Var.s(false);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 2, 2, null);
            i0Var.j0(-844744825);
            for (Iterator it = listSplit$default.iterator(); it.hasNext(); it = it) {
                i0 i0Var3 = i0Var;
                x.g((String) it.next(), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar2, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                z = z;
                i0Var = i0Var3;
                nVar2 = nVar2;
            }
            a1.x(i0Var, z, true, true);
            haptic2 = haptic3;
            f4 = f5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            haptic2 = haptic;
            f4 = f3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(nVar, f4, haptic2, i2, i3, 1);
        }
    }

    public static final void i(in.swiggy.android.accounts.components.data.header.t tVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        String icon;
        String str;
        Lazy lazy = tVar.r;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-665629897);
        int i3 = (i0Var.i(tVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = h2.g(androidx.compose.foundation.p.d(nVar, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_item_swiggy_refer_and_earn));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            z2 z2VarA = androidx.compose.material.y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean zI = ((i3 & 112) == 32) | i0Var.i(tVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new r(function0, tVar, 0);
                i0Var.t0(objU2);
            }
            float f2 = 0.0f;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarG, lVar, z2VarA, false, null, null, (Function0) objU2, 28), 16.0f, in.swiggy.android.composer.utils.a.b(4.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarO, 1.0f, wVar.K(), androidx.compose.foundation.shape.g.b(16.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
            swiggy.android.tejas.feature.referral.model.a aVar = tVar.f29399m;
            float f3 = zBooleanValue ? 0.0f : 16.0f;
            if (!zBooleanValue) {
                f2 = 16.0f;
            }
            androidx.compose.foundation.layout.z2.a(n2.g(nVar, 80.0f), null, false, androidx.compose.runtime.internal.g.d(1994337795, new androidx.compose.foundation.contextmenu.i(9, androidx.compose.foundation.shape.g.c(16.0f, 16.0f, f2, f3), tVar), i0Var), i0Var, 3078, 6);
            if (((Boolean) lazy.getF87262a()).booleanValue()) {
                i0Var.j0(-1812289986);
                String str2 = "";
                if (aVar == null || (icon = aVar.getIcon()) == null) {
                    icon = "";
                }
                if (aVar != null && (str = aVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String()) != null) {
                    str2 = str;
                }
                k(icon, str2, i0Var, 0);
            } else {
                i0Var.j0(-1833543307);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(tVar, function0, i2, 12);
        }
    }

    public static final void j(androidx.compose.ui.q qVar, in.swiggy.android.accounts.components.data.header.t tVar, Function0 function0, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        androidx.compose.ui.q qVar3;
        androidx.compose.ui.n nVar;
        boolean z;
        char c2;
        Integer num = tVar.f29398l;
        i0 i0Var = (i0) mVar;
        i0Var.l0(84458959);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            qVar2 = qVar;
        } else if ((i2 & 6) == 0) {
            qVar2 = qVar;
            i4 = (i0Var.g(qVar2) ? 4 : 2) | i2;
        } else {
            qVar2 = qVar;
            i4 = i2;
        }
        int i6 = i4 | (i0Var.i(tVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i6 |= i0Var.i(function0) ? 256 : 128;
        }
        int i7 = i6;
        if (i0Var.Z(i7 & 1, (i7 & 147) != 146)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVar4 = i5 != 0 ? nVar2 : qVar2;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            int iS = dVar.S(80.0f);
            int iS2 = dVar.S(84.0f);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.e(qVar4, 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), androidx.compose.ui.graphics.i0.b);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(h2.g(androidx.compose.ui.draw.n.a(androidx.transition.o.I(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), ((Number) y2VarB.getValue()).floatValue()), fVarB), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_item_swiggy_refer_and_earn)), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var).K(), fVarB);
            boolean zI = ((i7 & 896) == 256) | i0Var.i(tVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new r(function0, tVar, 1);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, (Function0) objU2, 28);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarH = a1.h(1.0f, n2.c(androidx.compose.foundation.layout.k.o(nVar2, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), true);
            androidx.compose.ui.q qVar5 = qVar4;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            if (num != null) {
                i0Var.j0(-196442222);
                z = false;
                nVar = nVar2;
                c2 = 0;
                k1.b(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, n2.o(nVar2, tVar.f29397k), 0L, i0Var, 56, 8);
            } else {
                nVar = nVar2;
                z = false;
                c2 = 0;
                i0Var.j0(-219979375);
            }
            i0Var.s(z);
            boolean z2 = z;
            x.g(tVar.f29388a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0 i0Var2 = i0Var;
            if (tVar.n) {
                i0Var2.j0(-195755882);
                androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(nVar, com.google.android.gms.dynamite.f.b0(i0Var2).X(), androidx.compose.foundation.shape.g.b(16.0f));
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.new_text), TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.l(qVarD5, 5.0f, 2.0f), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                i0Var2 = i0Var2;
            } else {
                i0Var2.j0(-219979375);
            }
            i0Var2.s(z2);
            i0Var2.s(true);
            i0 i0Var3 = i0Var2;
            x.g(tVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
            i0Var3.s(true);
            String strJ = in.swiggy.android.commons.utils.imageutil.g.j((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b), tVar.p, iS, iS2, false, false, false, BusinessLine.Food, false, false, 1728);
            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
            androidx.compose.ui.q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.o(qVar5, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 80.0f), 84.0f);
            int i8 = in.swiggy.android.commonsui.ui.h.green_placeholder;
            in.swiggy.android.composer.common.g.f(strJ, iS, iS2, androidx.compose.ui.layout.o.f7679a, i8, i8, "", qVarG, in.swiggy.android.commons.utils.imageutil.g.f(tVar.p, z2, null, 56), i0Var3, 1575936);
            i0Var = i0Var3;
            i0Var.s(true);
            qVar3 = qVar5;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(qVar3, tVar, function0, i2, i3, 4);
        }
    }

    public static final void k(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        String str3;
        int i3;
        int i4;
        boolean z;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1472200989);
        int i6 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i6 & 1, (i6 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.c(n2.e(nVar, 1.0f), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(in.swiggy.android.composer.theme.colors.a.f38999f), new a0(in.swiggy.android.composer.theme.colors.a.f39000g)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 3), 4), 10.0f, 10.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (str.length() > 0) {
                i0Var.j0(1099203531);
                i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6887j, i0Var, 0);
                i4 = i6;
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                i5 = 14;
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, null, 12.0f, 12.0f, null, null, null, i0Var, (i4 & 14) | 3456, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
                i0Var.s(true);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                z = false;
                i0Var.s(false);
                d0Var.getClass();
                n1.a(i0Var, n2.s(nVar, 4.0f));
            } else {
                i4 = i6;
                z = false;
                i5 = 14;
                i0Var.j0(1071095273);
            }
            i0Var.s(z);
            str3 = str2;
            x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 2, null, 2, false, null, false, null, null, null, i0Var, ((i4 >> 3) & i5) | 1597872, 0, 8104);
            i3 = 1;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            str3 = str2;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, i3, str, str3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(in.swiggy.android.accounts.components.data.header.r rVar, float f2, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        float f3;
        float f4;
        Function2 function2;
        Function1 function1;
        Function0 function0;
        Function2 function3;
        Haptic haptic3;
        androidx.compose.ui.n nVar;
        String str = rVar.f29382a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1756399469);
        int i3 = i2 | (i0Var.g(rVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | 384;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Haptic haptic4 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            if (((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue()) {
                f3 = 0.95f;
                f4 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, "scale", null, i0Var, 3072, 22);
            int i5 = in.swiggy.android.composer.d.double_tap_to_open;
            Integer num = rVar.f29385e;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i5, new Object[]{str}, i0Var);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.transition.o.I(n2.s(nVar2, f2), ((Number) y2VarB.getValue()).floatValue()), androidx.compose.foundation.shape.g.b(20.0f));
            c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.composer.common.f.f37664d, f4);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarA, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(20.0f));
            int i6 = in.swiggy.android.composer.d.test_tag_item_manage_addresses;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG2 = h2.g(qVarG, in.swiggy.android.widget.instamart.grid.di.a.z(i6, new Object[]{lowerCase}, i0Var));
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new i1(strZ, 11);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarG2, (Function1) objU2);
            boolean zI = i0Var.i(view) | ((i3 & 14) == 4);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new m(i4, view, haptic4, rVar);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarA2, lVar, null, false, null, null, (Function0) objU3, 28);
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarI, 10.0f, 12.0f, 12.0f, 12.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(hVar, eVar, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            if (num != null) {
                i0Var.j0(1167926405);
                function3 = function5;
                nVar = nVar2;
                function0 = function4;
                function1 = function8;
                haptic3 = haptic4;
                function2 = function6;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), "", n2.s(nVar2, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
            } else {
                function2 = function6;
                function1 = function8;
                function0 = function4;
                function3 = function5;
                haptic3 = haptic4;
                nVar = nVar2;
                i0Var.j0(1163616165);
            }
            i0Var.s(false);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 2, 2, null);
            i0Var.j0(1200536222);
            for (Iterator it = listSplit$default.iterator(); it.hasNext(); it = it) {
                i0 i0Var2 = i0Var;
                x.g((String) it.next(), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                i4 = i4;
                nVar = nVar;
                i0Var = i0Var2;
            }
            a1.x(i0Var, i4, true, true);
            haptic2 = haptic3;
        } else {
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(rVar, f2, haptic2, i2, 3);
        }
    }

    public static final void m(in.swiggy.android.accounts.components.data.header.t tVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1012153946);
        int i3 = (i0Var.i(tVar) ? 4 : 2) | i2 | 48;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            haptic = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            ThemeColorMode themeColorMode = tVar.o;
            if (themeColorMode == null) {
                themeColorMode = ThemeColorMode.Light;
            }
            com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1944464081, new androidx.compose.foundation.j(23, tVar, view, haptic), i0Var), i0Var, 48);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(tVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new SwiggyReferralAccountSectionKt$SwiggyReferralAccountSection$2$1(tVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(tVar, haptic, i2, i4);
        }
    }

    public static final void n(in.swiggy.android.accounts.components.data.header.w wVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.accounts.components.data.header.w wVar2 = wVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1461390043);
        int i4 = 2;
        int i5 = i2 | (i0Var.g(wVar2) ? 4 : 2) | 48;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            Haptic haptic2 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.unboxing_data_color);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = h2.g(androidx.compose.foundation.p.d(nVar, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_item_unboxing_details));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            z2 z2VarA = androidx.compose.material.y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean zI = ((i5 & 14) == 4) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new m(i4, view, haptic2, wVar2);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarG, lVar, z2VarA, false, null, null, (Function0) objU2, 28), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.composer.utils.a.b(16.0f), 2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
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
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40);
            androidx.compose.ui.q qVarE = n2.e(n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 16.0f), 1.0f);
            boolean zF = i0Var.f(jN2);
            Object objU3 = i0Var.U();
            if (zF || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.text.c(jN2, 5);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarE, (Function1) objU3);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.s(true);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.q qVarA2 = n2.a(n2.s(n2.g(nVar, 48.0f), 48.0f), 48.0f, 48.0f);
            String str = wVar2.f29407d;
            i0Var.k0(604399723);
            coil.compose.j jVarH = coil.compose.b.h(str, i0Var, 8);
            i0Var.s(false);
            androidx.compose.ui.n nVar2 = nVar;
            haptic = haptic2;
            androidx.compose.foundation.p.a(jVarH, null, qVarA2, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 432, 120);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            x.g(wVar.f29405a, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            if (StringsKt.T(wVar.b)) {
                i3 = 11234894;
                i0Var.j0(11234894);
            } else {
                i0Var.j0(15724159);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(6.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar2 = nVar2;
                i3 = 11234894;
                x.g(wVar.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, qVarO3, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            }
            i0Var.s(false);
            if (StringsKt.T(wVar.f29406c)) {
                i0Var.j0(i3);
            } else {
                i0Var.j0(16169660);
                x.g(wVar.f29406c, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(10.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            }
            i0Var.s(false);
            i0Var.s(true);
            wVar2 = wVar;
            in.swiggy.android.commons.utils.c.p(IconTextView.r(10), new v2(androidx.compose.ui.b.f6888k), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var, 13), null, 0L, null, 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f, false, i0Var, 0, 0, 196592);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        Haptic haptic3 = haptic;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(wVar2, haptic3, i2, 2);
        }
    }

    public static final String o(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return CollectionsKt.b0(new Regex("(?<=[ .])").i(lowerCase), "", null, null, new e(0), 30);
    }
}
