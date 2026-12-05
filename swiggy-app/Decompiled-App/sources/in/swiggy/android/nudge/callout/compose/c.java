package in.swiggy.android.nudge.callout.compose;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.d;
import androidx.work.impl.model.p;
import com.facebook.appevents.internal.e;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.nudge.callout.compose.internal.f;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import in.swiggy.dls.common_component_kit.model.k;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final void a(k kVar, q qVar, NudgeCallOutStyle nudgeCallOutStyle, ThemeColorMode themeColorMode, boolean z, m mVar, int i2, int i3) {
        boolean z2;
        kVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1275483378);
        int i4 = i2 | (i0Var.g(kVar) ? 4 : 2);
        int i5 = 1794048 | i4;
        int i6 = i3 & 128;
        if (i6 != 0) {
            i5 = 14376960 | i4;
        } else if ((i2 & 12582912) == 0) {
            i5 |= i0Var.h(z) ? 8388608 : 4194304;
        }
        if (i0Var.Z(i5 & 1, (4793491 & i5) != 4793490)) {
            boolean z3 = i6 != 0 ? false : z;
            e.e(themeColorMode, g.d(-1074792711, new b(kVar, qVar, nudgeCallOutStyle, z3, 0), i0Var), i0Var, 54);
            z2 = z3;
        } else {
            i0Var.c0();
            z2 = z;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.icon.compose.a(kVar, qVar, nudgeCallOutStyle, themeColorMode, z2, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:205:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:206:0x0301  */
    /* JADX WARN: Code duplicated, block: B:208:0x030f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0312  */
    /* JADX WARN: Code duplicated, block: B:212:0x0316  */
    /* JADX WARN: Code duplicated, block: B:213:0x0318  */
    /* JADX WARN: Code duplicated, block: B:217:0x0327  */
    /* JADX WARN: Code duplicated, block: B:221:0x0367  */
    /* JADX WARN: Code duplicated, block: B:224:0x038c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0390  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:229:0x0410  */
    /* JADX WARN: Code duplicated, block: B:230:0x0421  */
    /* JADX WARN: Code duplicated, block: B:231:0x0431  */
    /* JADX WARN: Code duplicated, block: B:232:0x0439  */
    /* JADX WARN: Code duplicated, block: B:233:0x0449  */
    /* JADX WARN: Code duplicated, block: B:240:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:246:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:257:0x050f  */
    /* JADX WARN: Code duplicated, block: B:259:0x051b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0557  */
    /* JADX WARN: Code duplicated, block: B:264:0x055b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0580  */
    /* JADX WARN: Code duplicated, block: B:268:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:271:0x05df  */
    /* JADX WARN: Code duplicated, block: B:273:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:275:0x062b  */
    /* JADX WARN: Code duplicated, block: B:280:0x063d  */
    /* JADX WARN: Code duplicated, block: B:283:0x064d  */
    /* JADX WARN: Code duplicated, block: B:284:0x0656  */
    /* JADX WARN: Code duplicated, block: B:287:0x065d  */
    /* JADX WARN: Code duplicated, block: B:288:0x0670  */
    /* JADX WARN: Code duplicated, block: B:292:0x068b  */
    /* JADX WARN: Code duplicated, block: B:295:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:297:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:300:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:302:0x0703  */
    /* JADX WARN: Code duplicated, block: B:303:0x070f  */
    /* JADX WARN: Code duplicated, block: B:306:0x0734  */
    /* JADX WARN: Code duplicated, block: B:308:0x073a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0763  */
    /* JADX WARN: Code duplicated, block: B:311:0x076b  */
    /* JADX WARN: Code duplicated, block: B:312:0x0780  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(k kVar, q qVar, NudgeCallOutStyle nudgeCallOutStyle, boolean z, m mVar, int i2) {
        k kVar2;
        y1 y1VarW;
        b bVar;
        float f2;
        float f3;
        f fVar;
        float fIntValue;
        float f4;
        androidx.compose.foundation.shape.f fVarD;
        androidx.compose.foundation.shape.f fVarC;
        Boolean bool;
        boolean z2;
        boolean z3;
        long jQ;
        String str;
        boolean z4;
        boolean z5;
        boolean zG;
        Object objU;
        Function0 function0;
        List listJ;
        GradientDrawable.Orientation orientation;
        List list;
        m0 m0VarW;
        long j2;
        long jQ2;
        long jQ3;
        long jQ4;
        String strQ;
        d dVar;
        androidx.compose.ui.unit.g gVar;
        boolean zI;
        Object objU2;
        int iB;
        n nVar;
        Object objU3;
        int i3;
        q qVar2;
        Function0 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function5;
        Function2 function6;
        Function2 function7;
        androidx.compose.ui.unit.g gVar2;
        NudgeVariant nudgeVariant;
        Function1 function8;
        Function2 function9;
        i0 i0Var;
        Function0 function10;
        Function2 function11;
        Function2 function12;
        long j3;
        long j4;
        long j5;
        m0 m0Var;
        int i4;
        boolean z6;
        q qVarG;
        q qVarF;
        n nVar2;
        q qVarK;
        boolean zG2;
        Object objU4;
        NudgeVariant nudgeVariant2;
        u0 u0Var;
        w wVar;
        long j6;
        boolean z7;
        boolean z8 = z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1626321153);
        int i5 = i2 | (i0Var2.g(kVar) ? 4 : 2) | (i0Var2.g(qVar) ? 32 : 16) | (i0Var2.e(nudgeCallOutStyle.ordinal()) ? 256 : 128) | (i0Var2.i(null) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(null) ? 16384 : 8192) | (i0Var2.i(null) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.h(z8) ? 1048576 : 524288);
        if (i0Var2.Z(i5 & 1, (599187 & i5) != 599186)) {
            int i6 = i5 & 14;
            boolean z9 = i6 == 4;
            Object objU5 = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (z9 || objU5 == w0Var) {
                objU5 = t.p(Boolean.TRUE);
                i0Var2.t0(objU5);
            }
            h1 h1Var = (h1) objU5;
            boolean z10 = i6 == 4;
            Object objU6 = i0Var2.U();
            if (z10 || objU6 == w0Var) {
                objU6 = j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU6);
            }
            q2 q2Var = (q2) objU6;
            boolean z11 = i6 == 4;
            Object objU7 = i0Var2.U();
            if (z11 || objU7 == w0Var) {
                objU7 = androidx.compose.animation.core.c.a(kVar.v == NudgeVariant.NUDGE_CALLOUT_VARIANT_V2 ? 0.0f : 1.0f);
                i0Var2.t0(objU7);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU7;
            boolean z12 = i6 == 4;
            Object objU8 = i0Var2.U();
            if (z12 || objU8 == w0Var) {
                objU8 = androidx.compose.animation.core.c.a(1.0f);
                i0Var2.t0(objU8);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU8;
            d dVar2 = (d) i0Var2.k(i1.f8066h);
            NudgeVariant nudgeVariant3 = kVar.v;
            String str2 = kVar.f79667j;
            String str3 = kVar.f79669l;
            in.swiggy.dls.common_component_kit.model.g gVar3 = kVar.f79664g;
            Boolean bool2 = kVar.f79663f;
            boolean zI2 = (i6 == 4) | i0Var2.i(bVar2);
            Object objU9 = i0Var2.U();
            if (zI2 || objU9 == w0Var) {
                objU9 = new NudgeCallOutKt$NudgeCallOutBody$1$1(kVar, bVar2, null);
                i0Var2.t0(objU9);
            }
            j.g(i0Var2, nudgeVariant3, (Function2) objU9);
            in.swiggy.dls.common_component_kit.model.a aVar = kVar.x;
            boolean zI3 = (i6 == 4) | i0Var2.i(bVar3) | i0Var2.g(h1Var) | ((i5 & 458752) == 131072);
            Object objU10 = i0Var2.U();
            if (zI3 || objU10 == w0Var) {
                objU10 = new NudgeCallOutKt$NudgeCallOutBody$2$1(kVar, bVar3, h1Var, null);
                i0Var2.t0(objU10);
            }
            j.g(i0Var2, aVar, (Function2) objU10);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                in.swiggy.dls.common_component_kit.model.l lVar = kVar.w;
                if (lVar == null) {
                    fVar = new f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    float f5 = lVar.f79673d;
                    float f6 = lVar.f79672c;
                    float f7 = lVar.f79671a;
                    float f8 = lVar.b;
                    if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f7 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f6 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f2 = f8;
                        if (kVar.y) {
                            f3 = 2.0f * f2;
                        }
                        fVar = new f(f3, f7, f6, f5);
                    } else {
                        f2 = f8;
                    }
                    f3 = f2;
                    fVar = new f(f3, f7, f6, f5);
                }
                nudgeCallOutStyle.getClass();
                NudgeCallOutStyle nudgeCallOutStyle2 = NudgeCallOutStyle.Embedded;
                if (nudgeCallOutStyle == nudgeCallOutStyle2) {
                    float f9 = a.b;
                    fIntValue = 42.0f;
                } else if (nudgeVariant3 == NudgeVariant.NUDGE_CALLOUT_VARIANT_V2) {
                    float f10 = a.b;
                    fIntValue = 80.0f;
                } else if (bool2.equals(Boolean.TRUE)) {
                    int i7 = gVar3.b;
                    Integer numValueOf = Integer.valueOf(i7);
                    if (i7 <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        fIntValue = numValueOf.intValue();
                    } else {
                        float f11 = a.b;
                        fIntValue = 46.0f;
                    }
                } else {
                    float f12 = a.b;
                    fIntValue = 54.0f;
                }
                float f13 = fIntValue;
                NudgeVariant nudgeVariant4 = NudgeVariant.NUDGE_CALLOUT_VARIANT_V2;
                if (nudgeVariant3 == nudgeVariant4) {
                    fVarC = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    gVar3 = gVar3;
                    fVar = fVar;
                    f4 = f13;
                } else {
                    CornerRadius cornerRadius = kVar.f79670m;
                    f4 = f13;
                    Float f14 = cornerRadius.b;
                    Float f15 = cornerRadius.f79598a;
                    Float f16 = cornerRadius.f79600d;
                    Float f17 = cornerRadius.f79599c;
                    int i8 = in.swiggy.android.nudge.callout.compose.internal.e.f60492a[nudgeCallOutStyle.ordinal()];
                    if (i8 == 1) {
                        gVar3 = gVar3;
                        fVar = fVar;
                        fVarD = androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f16 != null ? f16.floatValue() : a.f60472h, f17 != null ? f17.floatValue() : a.f60472h, 3);
                    } else if (i8 == 2) {
                        gVar3 = gVar3;
                        fVar = fVar;
                        fVarC = androidx.compose.foundation.shape.g.c(f15 != null ? f15.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f14 != null ? f14.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f16 != null ? f16.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f17 != null ? f17.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else {
                        if (i8 != 3) {
                            p.j();
                            return;
                        }
                        fVarC = androidx.compose.foundation.shape.g.c(f15 != null ? f15.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f14 != null ? f14.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f16 != null ? f16.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f17 != null ? f17.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    bool = Boolean.TRUE;
                    if (bool2.equals(bool) || nudgeCallOutStyle == nudgeCallOutStyle2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (nudgeCallOutStyle == NudgeCallOutStyle.Standalone || bool2.equals(bool) || nudgeVariant3 == nudgeVariant4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    jQ = i.Q(kVar.q, a.f60466a, i0Var2);
                    str = kVar.n.f79612a;
                    if (str != null || StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        i0Var2.j0(1794570614);
                        i0Var2.s(false);
                        function0 = null;
                    } else {
                        i0Var2.j0(1794570615);
                        if ((i5 & 7168) == 2048) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (i6 != 4) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        zG = z4 | z5 | i0Var2.g(str);
                        objU = i0Var2.U();
                        if (zG || objU == w0Var) {
                            objU = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(22, kVar, str);
                            i0Var2.t0(objU);
                        }
                        i0Var2.s(false);
                        function0 = (Function0) objU;
                    }
                    in.swiggy.dls.common_component_kit.model.i iVar = kVar.f79668k;
                    listJ = a0.j(new androidx.compose.ui.graphics.a0(i.k0(iVar.f79650a)), new androidx.compose.ui.graphics.a0(i.k0(iVar.b)));
                    orientation = iVar.f79651c;
                    if (listJ.size() == 1) {
                        listJ = a0.j(listJ.get(0), listJ.get(0));
                    }
                    list = listJ;
                    switch (in.swiggy.android.nudge.callout.compose.internal.e.b[orientation.ordinal()]) {
                        case 1:
                            m0VarW = com.moengage.pushbase.a.W(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 2:
                            m0VarW = com.moengage.pushbase.a.W(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 3:
                            m0VarW = com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 4:
                            m0VarW = com.moengage.pushbase.a.z(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 5:
                            m0VarW = new m0(0, 0L, 9187343241974906880L, null, list);
                            break;
                        case 6:
                            m0VarW = new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list));
                            break;
                        case 7:
                            m0VarW = new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), null, list);
                            break;
                        case 8:
                            m0VarW = new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, list);
                            break;
                        default:
                            p.j();
                            return;
                    }
                    int i9 = androidx.compose.ui.graphics.a0.f7016l;
                    j2 = androidx.compose.ui.graphics.a0.f7014j;
                    jQ2 = i.Q(str2, j2, i0Var2);
                    jQ3 = i.Q(str3, androidx.compose.ui.graphics.a0.f7009e, i0Var2);
                    jQ4 = i.Q(str3, jQ3, i0Var2);
                    strQ = i.q(kVar.f79662e, gVar3, true);
                    if (nudgeVariant3 == nudgeVariant4 || q2Var.i() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        dVar = dVar2;
                        gVar = null;
                    } else {
                        dVar = dVar2;
                        gVar = new androidx.compose.ui.unit.g(dVar.o0(((Number) bVar2.d()).floatValue() * q2Var.i()));
                    }
                    f fVar2 = fVar;
                    float f18 = fVar2.b;
                    float f19 = fVar2.f60493a;
                    float f20 = fVar2.f60494c;
                    float f21 = fVar2.f60495d;
                    q qVarN = androidx.compose.foundation.layout.k.n(qVar, f18, f19, f20, f21);
                    zI = i0Var2.i(bVar3) | i0Var2.g(dVar);
                    objU2 = i0Var2.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.dls.span.d(28, bVar3, dVar);
                        i0Var2.t0(objU2);
                    }
                    q qVarH = androidx.compose.ui.graphics.i0.h(qVarN, (Function1) objU2);
                    iB = androidx.compose.ui.unit.g.b(f19, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    nVar = n.b;
                    if (iB >= 0 || androidx.compose.ui.unit.g.b(f18, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) < 0 || androidx.compose.ui.unit.g.b(f20, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) < 0 || androidx.compose.ui.unit.g.b(f21, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) < 0) {
                        i0Var2.j0(1795967444);
                        objU3 = i0Var2.U();
                        if (objU3 == w0Var) {
                            objU3 = new in.swiggy.android.mxn.feature.reels.analytics.a(13);
                            i0Var2.t0(objU3);
                        }
                        q qVarH2 = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU3);
                        i3 = 0;
                        i0Var2.s(false);
                        qVar2 = qVarH2;
                    } else {
                        i0Var2.j0(1796050803);
                        i3 = 0;
                        i0Var2.s(false);
                        qVar2 = nVar;
                    }
                    q qVarThen = qVarH.then(qVar2);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, i3);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    function2 = androidx.compose.ui.node.f.f7797g;
                    j.r(i0Var2, a0VarA, function2);
                    function3 = androidx.compose.ui.node.f.f7796f;
                    j.r(i0Var2, kVarM, function3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode);
                    function4 = androidx.compose.ui.node.f.f7800j;
                    j.r(i0Var2, numValueOf2, function4);
                    function5 = androidx.compose.ui.node.f.f7801k;
                    j.q(i0Var2, function5);
                    function6 = androidx.compose.ui.node.f.f7794d;
                    j.r(i0Var2, qVarD, function6);
                    if (z2) {
                        i0Var2.j0(1582056379);
                        androidx.compose.ui.unit.g gVar4 = gVar;
                        function7 = function4;
                        gVar2 = gVar4;
                        nudgeVariant = nudgeVariant4;
                        function8 = function5;
                        function9 = function6;
                        i0Var = i0Var2;
                        function10 = function1;
                        function11 = function2;
                        function12 = function3;
                        j3 = jQ4;
                        j4 = jQ2;
                        j5 = j2;
                        m0Var = m0VarW;
                        i4 = 1575286413;
                        androidx.camera.core.impl.utils.p.g(jQ, kVar.t, null, i0Var, 0);
                        i0Var.s(false);
                    } else {
                        androidx.compose.ui.unit.g gVar5 = gVar;
                        function7 = function4;
                        gVar2 = gVar5;
                        nudgeVariant = r1;
                        function8 = function5;
                        function9 = function6;
                        i0Var = i0Var2;
                        function10 = function1;
                        function11 = function2;
                        function12 = function3;
                        j3 = jQ4;
                        j4 = jQ2;
                        j5 = j2;
                        m0Var = m0VarW;
                        i4 = 1575286413;
                        if (nudgeCallOutStyle != nudgeCallOutStyle2) {
                            i0Var.j0(1582246440);
                            h.D(nVar, a.f60471g, i0Var, false);
                        } else {
                            i0Var.j0(1575286413);
                            i0Var.s(false);
                        }
                    }
                    if (z3) {
                        i0Var.j0(1582393969);
                        r.a(androidx.compose.foundation.p.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -a.o, 1, n2.g(n2.e(nVar, 1.0f), a.n)), com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(j5), new androidx.compose.ui.graphics.a0(a.p)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 6);
                        z6 = false;
                    } else {
                        z6 = false;
                        i0Var.j0(i4);
                    }
                    i0Var.s(z6);
                    if (nudgeVariant3 == nudgeVariant || gVar2 == null) {
                        qVarG = nVar;
                    } else {
                        qVarG = n2.g(nVar, gVar2.f8729a);
                    }
                    q qVarA = androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f).then(qVarG), fVarD);
                    if (z3) {
                        qVarF = androidx.compose.foundation.p.f(nVar, a.b, a.f60467c, fVarD);
                    } else {
                        qVarF = nVar;
                    }
                    q qVarThen2 = qVarA.then(qVarF);
                    if (function0 != null) {
                        nVar2 = nVar;
                        qVarK = androidx.compose.foundation.p.k(nVar, false, null, null, null, function0, 15);
                    } else {
                        nVar2 = nVar;
                        qVarK = nVar;
                    }
                    q qVarI = n2.i(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen2.then(qVarK));
                    zG2 = i0Var.g(q2Var);
                    objU4 = i0Var.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.menupage.service.a(q2Var, 24);
                        i0Var.t0(objU4);
                    }
                    q qVarH3 = f0.h(qVarI, (Function1) objU4);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarH3);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function10);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD, function11);
                    j.r(i0Var, kVarM2, function12);
                    androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
                    j.r(i0Var, qVarD2, function9);
                    kVar2 = kVar;
                    nudgeVariant2 = kVar2.v;
                    u0Var = androidx.compose.ui.graphics.i0.b;
                    wVar = w.f3660a;
                    if (nudgeVariant2 == nudgeVariant) {
                        i0Var.j0(416480955);
                        r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), i.Q(str2, i.Q(str3, jQ3, i0Var), i0Var), u0Var), i0Var, 0);
                        if (strQ == null) {
                            i0Var.j0(416781189);
                            i0Var.s(false);
                            z7 = false;
                            i0Var2 = i0Var;
                        } else {
                            i0Var.j0(416781190);
                            i0Var2 = i0Var;
                            coil.compose.l.a(strQ, null, wVar.b(nVar2), null, null, o.f7679a, null, i0Var2, 1572912, 952);
                            z7 = false;
                            i0Var2.s(false);
                        }
                        i0Var2.s(z7);
                    } else {
                        i0Var2 = i0Var;
                        if (strQ != null) {
                            i0Var2.j0(417161126);
                            r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), j3, u0Var), i0Var2, 0);
                            coil.compose.l.a(strQ, null, wVar.b(nVar2), null, null, o.f7679a, null, i0Var2, 1572912, 952);
                            i0Var2.s(false);
                        } else {
                            j6 = j4;
                            if (androidx.compose.ui.graphics.a0.d(j6, j5)) {
                                i0Var2.j0(1676042913);
                                r.a(androidx.compose.foundation.p.c(wVar.b(nVar2), m0Var, null, 6), i0Var2, 0);
                                i0Var2.s(false);
                            } else {
                                i0Var2.j0(1676039265);
                                r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), j6, u0Var), i0Var2, 0);
                                i0Var2.s(false);
                            }
                        }
                    }
                    int i10 = i5 >> 9;
                    z8 = z;
                    in.swiggy.android.nudge.callout.compose.internal.d.a(kVar2, n2.e(nVar2, 1.0f), z8, i0Var2, 384 | i6 | (i10 & 112) | (i10 & 7168));
                    i0Var2.s(true);
                    i0Var2.s(true);
                }
                fVarD = fVarC;
                bool = Boolean.TRUE;
                if (bool2.equals(bool)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (nudgeCallOutStyle == NudgeCallOutStyle.Standalone) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                jQ = i.Q(kVar.q, a.f60466a, i0Var2);
                str = kVar.n.f79612a;
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                if (str == null) {
                    i0Var2.j0(1794570614);
                    i0Var2.s(false);
                    function0 = null;
                } else {
                    i0Var2.j0(1794570615);
                    if ((i5 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i6 != 4) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    zG = z4 | z5 | i0Var2.g(str);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(22, kVar, str);
                        i0Var2.t0(objU);
                    } else {
                        objU = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(22, kVar, str);
                        i0Var2.t0(objU);
                    }
                    i0Var2.s(false);
                    function0 = (Function0) objU;
                }
                in.swiggy.dls.common_component_kit.model.i iVar2 = kVar.f79668k;
                listJ = a0.j(new androidx.compose.ui.graphics.a0(i.k0(iVar2.f79650a)), new androidx.compose.ui.graphics.a0(i.k0(iVar2.b)));
                orientation = iVar2.f79651c;
                if (listJ.size() == 1) {
                    listJ = a0.j(listJ.get(0), listJ.get(0));
                }
                list = listJ;
                switch (in.swiggy.android.nudge.callout.compose.internal.e.b[orientation.ordinal()]) {
                    case 1:
                        m0VarW = com.moengage.pushbase.a.W(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 2:
                        m0VarW = com.moengage.pushbase.a.W(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 3:
                        m0VarW = com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 4:
                        m0VarW = com.moengage.pushbase.a.z(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        break;
                    case 5:
                        m0VarW = new m0(0, 0L, 9187343241974906880L, null, list);
                        break;
                    case 6:
                        m0VarW = new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list));
                        break;
                    case 7:
                        m0VarW = new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), null, list);
                        break;
                    case 8:
                        m0VarW = new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, list);
                        break;
                    default:
                        p.j();
                        return;
                }
                int i11 = androidx.compose.ui.graphics.a0.f7016l;
                j2 = androidx.compose.ui.graphics.a0.f7014j;
                jQ2 = i.Q(str2, j2, i0Var2);
                jQ3 = i.Q(str3, androidx.compose.ui.graphics.a0.f7009e, i0Var2);
                jQ4 = i.Q(str3, jQ3, i0Var2);
                strQ = i.q(kVar.f79662e, gVar3, true);
                if (nudgeVariant3 == nudgeVariant4) {
                    dVar = dVar2;
                    gVar = null;
                } else {
                    dVar = dVar2;
                    gVar = null;
                }
                f fVar3 = fVar;
                float f110 = fVar3.b;
                float f111 = fVar3.f60493a;
                float f22 = fVar3.f60494c;
                float f23 = fVar3.f60495d;
                q qVarN2 = androidx.compose.foundation.layout.k.n(qVar, f110, f111, f22, f23);
                zI = i0Var2.i(bVar3) | i0Var2.g(dVar);
                objU2 = i0Var2.U();
                if (zI) {
                    objU2 = new in.swiggy.android.dls.span.d(28, bVar3, dVar);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new in.swiggy.android.dls.span.d(28, bVar3, dVar);
                    i0Var2.t0(objU2);
                }
                q qVarH4 = androidx.compose.ui.graphics.i0.h(qVarN2, (Function1) objU2);
                iB = androidx.compose.ui.unit.g.b(f111, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                nVar = n.b;
                if (iB >= 0) {
                    i0Var2.j0(1795967444);
                    objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.mxn.feature.reels.analytics.a(13);
                        i0Var2.t0(objU3);
                    }
                    q qVarH5 = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU3);
                    i3 = 0;
                    i0Var2.s(false);
                    qVar2 = qVarH5;
                } else {
                    i0Var2.j0(1795967444);
                    objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = new in.swiggy.android.mxn.feature.reels.analytics.a(13);
                        i0Var2.t0(objU3);
                    }
                    q qVarH6 = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU3);
                    i3 = 0;
                    i0Var2.s(false);
                    qVar2 = qVarH6;
                }
                q qVarThen3 = qVarH4.then(qVar2);
                androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, i3);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarThen3);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                j.r(i0Var2, a0VarA2, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                j.r(i0Var2, kVarM3, function3);
                Integer numValueOf3 = Integer.valueOf(iHashCode3);
                function4 = androidx.compose.ui.node.f.f7800j;
                j.r(i0Var2, numValueOf3, function4);
                function5 = androidx.compose.ui.node.f.f7801k;
                j.q(i0Var2, function5);
                function6 = androidx.compose.ui.node.f.f7794d;
                j.r(i0Var2, qVarD3, function6);
                if (z2) {
                    i0Var2.j0(1582056379);
                    androidx.compose.ui.unit.g gVar6 = gVar;
                    function7 = function4;
                    gVar2 = gVar6;
                    nudgeVariant = nudgeVariant4;
                    function8 = function5;
                    function9 = function6;
                    i0Var = i0Var2;
                    function10 = function1;
                    function11 = function2;
                    function12 = function3;
                    j3 = jQ4;
                    j4 = jQ2;
                    j5 = j2;
                    m0Var = m0VarW;
                    i4 = 1575286413;
                    androidx.camera.core.impl.utils.p.g(jQ, kVar.t, null, i0Var, 0);
                    i0Var.s(false);
                } else {
                    androidx.compose.ui.unit.g gVar7 = gVar;
                    function7 = function4;
                    gVar2 = gVar7;
                    nudgeVariant = r1;
                    function8 = function5;
                    function9 = function6;
                    i0Var = i0Var2;
                    function10 = function1;
                    function11 = function2;
                    function12 = function3;
                    j3 = jQ4;
                    j4 = jQ2;
                    j5 = j2;
                    m0Var = m0VarW;
                    i4 = 1575286413;
                    if (nudgeCallOutStyle != nudgeCallOutStyle2) {
                        i0Var.j0(1582246440);
                        h.D(nVar, a.f60471g, i0Var, false);
                    } else {
                        i0Var.j0(1575286413);
                        i0Var.s(false);
                    }
                }
                if (z3) {
                    i0Var.j0(1582393969);
                    r.a(androidx.compose.foundation.p.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -a.o, 1, n2.g(n2.e(nVar, 1.0f), a.n)), com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(j5), new androidx.compose.ui.graphics.a0(a.p)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 6);
                    z6 = false;
                } else {
                    z6 = false;
                    i0Var.j0(i4);
                }
                i0Var.s(z6);
                if (nudgeVariant3 == nudgeVariant) {
                    qVarG = nVar;
                } else {
                    qVarG = nVar;
                }
                q qVarA2 = androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f).then(qVarG), fVarD);
                if (z3) {
                    qVarF = androidx.compose.foundation.p.f(nVar, a.b, a.f60467c, fVarD);
                } else {
                    qVarF = nVar;
                }
                q qVarThen4 = qVarA2.then(qVarF);
                if (function0 != null) {
                    nVar2 = nVar;
                    qVarK = androidx.compose.foundation.p.k(nVar, false, null, null, null, function0, 15);
                } else {
                    nVar2 = nVar;
                    qVarK = nVar;
                }
                q qVarI2 = n2.i(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen4.then(qVarK));
                zG2 = i0Var.g(q2Var);
                objU4 = i0Var.U();
                if (zG2) {
                    objU4 = new in.swiggy.android.menupage.service.a(q2Var, 24);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new in.swiggy.android.menupage.service.a(q2Var, 24);
                    i0Var.t0(objU4);
                }
                q qVarH7 = f0.h(qVarI2, (Function1) objU4);
                z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarH7);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function10);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD2, function11);
                j.r(i0Var, kVarM4, function12);
                androidx.activity.a.u(iHashCode4, i0Var, function7, i0Var, function8);
                j.r(i0Var, qVarD4, function9);
                kVar2 = kVar;
                nudgeVariant2 = kVar2.v;
                u0Var = androidx.compose.ui.graphics.i0.b;
                wVar = w.f3660a;
                if (nudgeVariant2 == nudgeVariant) {
                    i0Var.j0(416480955);
                    r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), i.Q(str2, i.Q(str3, jQ3, i0Var), i0Var), u0Var), i0Var, 0);
                    if (strQ == null) {
                        i0Var.j0(416781189);
                        i0Var.s(false);
                        z7 = false;
                        i0Var2 = i0Var;
                    } else {
                        i0Var.j0(416781190);
                        i0Var2 = i0Var;
                        coil.compose.l.a(strQ, null, wVar.b(nVar2), null, null, o.f7679a, null, i0Var2, 1572912, 952);
                        z7 = false;
                        i0Var2.s(false);
                    }
                    i0Var2.s(z7);
                } else {
                    i0Var2 = i0Var;
                    if (strQ != null) {
                        i0Var2.j0(417161126);
                        r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), j3, u0Var), i0Var2, 0);
                        coil.compose.l.a(strQ, null, wVar.b(nVar2), null, null, o.f7679a, null, i0Var2, 1572912, 952);
                        i0Var2.s(false);
                    } else {
                        j6 = j4;
                        if (androidx.compose.ui.graphics.a0.d(j6, j5)) {
                            i0Var2.j0(1676039265);
                            r.a(androidx.compose.foundation.p.d(wVar.b(nVar2), j6, u0Var), i0Var2, 0);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(1676042913);
                            r.a(androidx.compose.foundation.p.c(wVar.b(nVar2), m0Var, null, 6), i0Var2, 0);
                            i0Var2.s(false);
                        }
                    }
                }
                int i12 = i5 >> 9;
                z8 = z;
                in.swiggy.android.nudge.callout.compose.internal.d.a(kVar2, n2.e(nVar2, 1.0f), z8, i0Var2, 384 | i6 | (i12 & 112) | (i12 & 7168));
                i0Var2.s(true);
                i0Var2.s(true);
            } else {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    bVar = new b(kVar, qVar, nudgeCallOutStyle, z, i2, 2);
                }
            }
            y1VarW.f6839d = bVar;
        }
        kVar2 = kVar;
        i0Var2.c0();
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            bVar = new b(kVar2, qVar, nudgeCallOutStyle, z8, i2, 3);
            y1VarW.f6839d = bVar;
        }
    }
}
