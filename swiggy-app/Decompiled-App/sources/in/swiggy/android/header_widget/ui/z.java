package in.swiggy.android.header_widget.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.collection.p0;
import androidx.collection.y;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.graphics.vector.x;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.vector.k0;
import androidx.compose.ui.graphics.vector.m0;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f51930a = new androidx.compose.animation.core.s(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.2f);
    public static final androidx.compose.animation.core.s b = new androidx.compose.animation.core.s(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f);

    public static final void a(in.swiggy.android.header_widget.data.a aVar, final boolean z, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        TypedArray typedArrayObtainAttributes;
        TypedArray typedArray;
        w0 w0Var;
        Object aVar2;
        boolean z2;
        TypedArray typedArrayObtainAttributes2;
        boolean z3;
        long j2 = aVar.f51800g;
        Drawable drawable = aVar.f51799f;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-389210811);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = in.swiggy.android.header_widget.i.avd_menu_to_close;
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Resources resources = (Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c);
            Resources.Theme theme = context.getTheme();
            boolean zE = i0Var.e(i5);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var2) {
                XmlResourceParser xml = resources.getXml(i5);
                in.swiggy.android.widget.grid.meals.view.di.a.G(xml);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                int[] iArr = androidx.compose.animation.graphics.vector.compat.a.f2738a;
                if (theme == null || (typedArrayObtainAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0)) == null) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr);
                }
                TypedArray typedArray2 = typedArrayObtainAttributes;
                try {
                    int resourceId = typedArray2.getResourceId(0, 0);
                    ArrayList arrayList = new ArrayList();
                    String str = "animated-vector";
                    xml.next();
                    while (true) {
                        if (in.swiggy.android.widget.grid.meals.view.di.a.q(xml)) {
                            typedArray = typedArray2;
                            break;
                        }
                        typedArray = typedArray2;
                        if (xml.getEventType() == 3) {
                            try {
                                if (Intrinsics.e(xml.getName(), str)) {
                                    break;
                                }
                            } catch (Throwable th) {
                                th = th;
                                typedArray.recycle();
                                throw th;
                            }
                        }
                        if (xml.getEventType() == 2 && Intrinsics.e(xml.getName(), "target")) {
                            int[] iArr2 = androidx.compose.animation.graphics.vector.compat.a.b;
                            if (theme == null || (typedArrayObtainAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0)) == null) {
                                typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                            }
                            TypedArray typedArray3 = typedArrayObtainAttributes2;
                            try {
                                String string = typedArray3.getString(0);
                                if (string == null) {
                                    string = "";
                                }
                                androidx.compose.animation.graphics.vector.b bVar = new androidx.compose.animation.graphics.vector.b(string, androidx.compose.animation.graphics.res.d.a(typedArray3.getResourceId(1, 0), theme, resources));
                                typedArray3.recycle();
                                arrayList.add(bVar);
                            } catch (Throwable th2) {
                                typedArray3.recycle();
                                throw th2;
                            }
                        }
                        xml.next();
                        attributeSetAsAttributeSet = attributeSetAsAttributeSet;
                        typedArray2 = typedArray;
                        str = str;
                        w0Var2 = w0Var2;
                    }
                    w0Var = w0Var2;
                    TypedValue typedValue = new TypedValue();
                    z2 = true;
                    resources.getValue(resourceId, typedValue, true);
                    XmlResourceParser xml2 = resources.getXml(resourceId);
                    int next = xml2.next();
                    while (next != 2 && next != 1) {
                        next = xml2.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    aVar2 = new androidx.compose.animation.graphics.vector.a(kotlin.jvm.internal.u.S(theme, resources, xml2, typedValue.changingConfigurations).f8182a, arrayList);
                    typedArray.recycle();
                    i0Var.t0(aVar2);
                } catch (Throwable th3) {
                    th = th3;
                    typedArray = typedArray2;
                }
            } else {
                aVar2 = objU;
                w0Var = w0Var2;
                z2 = true;
            }
            final androidx.compose.animation.graphics.vector.a aVar3 = (androidx.compose.animation.graphics.vector.a) aVar2;
            int i6 = i4 & 112;
            androidx.compose.ui.graphics.vector.f fVar = aVar3.f2730a;
            boolean z4 = z2;
            w0 w0Var3 = w0Var;
            k0 k0VarG = m0.g(fVar.b, fVar.f7311c, fVar.f7312d, fVar.f7313e, fVar.f7310a, fVar.f7315g, fVar.f7316h, androidx.compose.runtime.internal.g.d(-1895266590, new kotlin.jvm.functions.d() { // from class: androidx.compose.animation.graphics.res.a
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    androidx.compose.animation.graphics.vector.a aVar4 = aVar3;
                    androidx.compose.ui.graphics.vector.f fVar2 = aVar4.f2730a;
                    ((Float) obj).getClass();
                    ((Float) obj2).getClass();
                    m mVar2 = (m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                        q1 q1VarJ = u1.j(Boolean.valueOf(z), fVar2.f7310a, i0Var2, 0, 0);
                        long[] jArr = androidx.collection.w0.f2204a;
                        p0 p0Var = new p0();
                        i0Var2.j0(-285052463);
                        ArrayList arrayList2 = aVar4.b;
                        int size = arrayList2.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            androidx.compose.animation.graphics.vector.b bVar2 = (androidx.compose.animation.graphics.vector.b) arrayList2.get(i7);
                            androidx.compose.animation.graphics.vector.e eVar = bVar2.b;
                            String str2 = bVar2.f2733a;
                            int i8 = aVar4.f2731c;
                            i0Var2.j0(-675540879);
                            Object objU2 = i0Var2.U();
                            if (objU2 == l.f6605a) {
                                objU2 = new x();
                                i0Var2.t0(objU2);
                            }
                            x xVar = (x) objU2;
                            eVar.a(q1VarJ, xVar, i8, i0Var2, 0);
                            i0Var2.s(false);
                            x xVar2 = (x) p0Var.g(str2);
                            if (xVar2 != null) {
                                y2 y2Var = xVar.f2777a;
                                if (y2Var != null) {
                                    xVar2.f2777a = y2Var;
                                }
                                y2 y2Var2 = xVar.b;
                                if (y2Var2 != null) {
                                    xVar2.b = y2Var2;
                                }
                                y2 y2Var3 = xVar.f2778c;
                                if (y2Var3 != null) {
                                    xVar2.f2778c = y2Var3;
                                }
                                y2 y2Var4 = xVar.f2779d;
                                if (y2Var4 != null) {
                                    xVar2.f2779d = y2Var4;
                                }
                                y2 y2Var5 = xVar.f2780e;
                                if (y2Var5 != null) {
                                    xVar2.f2780e = y2Var5;
                                }
                                y2 y2Var6 = xVar.f2781f;
                                if (y2Var6 != null) {
                                    xVar2.f2781f = y2Var6;
                                }
                                y2 y2Var7 = xVar.f2782g;
                                if (y2Var7 != null) {
                                    xVar2.f2782g = y2Var7;
                                }
                                y2 y2Var8 = xVar.f2783h;
                                if (y2Var8 != null) {
                                    xVar2.f2783h = y2Var8;
                                }
                                y2 y2Var9 = xVar.f2784i;
                                if (y2Var9 != null) {
                                    xVar2.f2784i = y2Var9;
                                }
                                y2 y2Var10 = xVar.f2785j;
                                if (y2Var10 != null) {
                                    xVar2.f2785j = y2Var10;
                                }
                                y2 y2Var11 = xVar.f2786k;
                                if (y2Var11 != null) {
                                    xVar2.f2786k = y2Var11;
                                }
                                y2 y2Var12 = xVar.f2787l;
                                if (y2Var12 != null) {
                                    xVar2.f2787l = y2Var12;
                                }
                                y2 y2Var13 = xVar.f2788m;
                                if (y2Var13 != null) {
                                    xVar2.f2788m = y2Var13;
                                }
                                y2 y2Var14 = xVar.n;
                                if (y2Var14 != null) {
                                    xVar2.n = y2Var14;
                                }
                                y2 y2Var15 = xVar.o;
                                if (y2Var15 != null) {
                                    xVar2.o = y2Var15;
                                }
                                y2 y2Var16 = xVar.p;
                                if (y2Var16 != null) {
                                    xVar2.p = y2Var16;
                                }
                            } else {
                                p0Var.m(str2, xVar);
                            }
                        }
                        i0Var2.s(false);
                        f.f2729a.invoke(fVar2.f7314f, new y(p0Var), i0Var2, 0);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var);
            i0Var = i0Var;
            boolean z5 = drawable != null ? z4 : false;
            float f2 = z5 ? 54.0f : 40.0f;
            final float f3 = f2;
            final y2 y2VarB = androidx.compose.animation.core.e.b(z ? 1.0f : 0.0f, z ? androidx.compose.animation.core.c.i(600, 0, f51930a, 2) : androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, b, 2), "profileProgress", null, i0Var, 3072, 20);
            final long j3 = aVar.f51801h;
            final long jC = androidx.compose.ui.graphics.a0.c(0.4f, j2, 14);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var3) {
                objU2 = com.google.android.gms.internal.ads.a.c(androidx.compose.ui.graphics.a0.c(0.1f, androidx.compose.ui.graphics.a0.f7009e, 14), i0Var);
            }
            final long j4 = ((androidx.compose.ui.graphics.a0) objU2).f7017a;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var3) {
                objU3 = com.google.android.gms.internal.ads.a.c(androidx.compose.ui.graphics.a0.c(0.4f, androidx.compose.ui.graphics.a0.f7009e, 14), i0Var);
            }
            final long j5 = ((androidx.compose.ui.graphics.a0) objU3).f7017a;
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            Object objU4 = i0Var.U();
            if (objU4 == w0Var3) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, f3), 32.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            boolean zG = i0Var.g(y2VarB) | i0Var.d(f3);
            Object objU5 = i0Var.U();
            if (zG || objU5 == w0Var3) {
                objU5 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.header_widget.ui.x
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        b1 b1Var = (b1) obj;
                        y0 y0Var = (y0) obj2;
                        b1Var.getClass();
                        y0Var.getClass();
                        float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
                        int iS = b1Var.S(in.swiggy.android.widget.list.expandable.cta.di.a.H(f3, 32.0f, fFloatValue));
                        if (iS < 0) {
                            iS = 0;
                        }
                        int iS2 = b1Var.S(in.swiggy.android.widget.list.expandable.cta.di.a.H(32.0f, 32.0f, fFloatValue));
                        if (iS2 < 0) {
                            iS2 = 0;
                        }
                        if (!((iS >= 0) & (iS2 >= 0))) {
                            androidx.compose.ui.unit.j.a("width and height must be >= 0");
                        }
                        return b1Var.c0(iS, iS2, kotlin.collections.p0.c(), new u(y0Var.R(androidx.compose.ui.unit.c.h(iS, iS, iS2, iS2)), 2));
                    }
                };
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarF = f0.f(nVar, (kotlin.jvm.functions.c) objU5);
            boolean zG2 = i0Var.g(y2VarB) | i0Var.f(j3) | i0Var.f(jC);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var3) {
                objU6 = new Function1() { // from class: in.swiggy.android.header_widget.ui.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
                        float fV0 = dVar.v0(in.swiggy.android.widget.list.expandable.cta.di.a.H(24.0f, 16.0f, fFloatValue));
                        long jK = androidx.compose.ui.graphics.i0.k(fFloatValue, j3, j4);
                        long jK2 = androidx.compose.ui.graphics.i0.k(fFloatValue, jC, j5);
                        float fV1 = dVar.v0(0.5f);
                        float f4 = fV1 / 2.0f;
                        androidx.compose.ui.graphics.drawscope.d.T(dVar, jK, 0L, 0L, (((long) Float.floatToRawIntBits(fV0)) & 4294967295L) | (Float.floatToRawIntBits(fV0) << 32), null, 246);
                        float f5 = fV0 - f4;
                        androidx.compose.ui.graphics.drawscope.d.T(dVar, jK2, (((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)) - fV1)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) - fV1)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), new androidx.compose.ui.graphics.drawscope.h(fV1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 224);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(androidx.compose.ui.draw.h.a(qVarF, (Function1) objU6), lVar, null, false, null, null, function0, 28);
            boolean z6 = i6 == 32;
            Object objU7 = i0Var.U();
            if (z6 || objU7 == w0Var3) {
                objU7 = new androidx.compose.foundation.k(z, 7);
                i0Var.t0(objU7);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU7);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            if (z5) {
                i0Var.j0(921330577);
                coil.compose.j jVarH = coil.compose.b.h(drawable, i0Var, 0);
                boolean zG3 = i0Var.g(y2VarB);
                Object objU8 = i0Var.U();
                if (zG3 || objU8 == w0Var3) {
                    objU8 = new t(y2VarB, 1);
                    i0Var.t0(objU8);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(f0.f(nVar, (kotlin.jvm.functions.c) objU8), androidx.compose.foundation.shape.g.a(50));
                boolean zG4 = i0Var.g(y2VarB);
                Object objU9 = i0Var.U();
                if (zG4 || objU9 == w0Var3) {
                    objU9 = new m(y2VarB, 4);
                    i0Var.t0(objU9);
                }
                androidx.compose.foundation.p.a(jVarH, "Subscription badge", androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU9), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24624, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var;
                boolean zG5 = i0Var.g(y2VarB) | i0Var.d(4.0f);
                Object objU10 = i0Var.U();
                if (zG5 || objU10 == w0Var3) {
                    objU10 = new t(y2VarB, 2);
                    i0Var.t0(objU10);
                }
                n1.a(i0Var, f0.f(nVar, (kotlin.jvm.functions.c) objU10));
                z3 = false;
            } else {
                z3 = false;
                i0Var.j0(914093069);
            }
            i0Var.s(z3);
            androidx.compose.ui.q qVarO = n2.o(nVar, 16.0f);
            boolean zG6 = i0Var.g(y2VarB) | i0Var.f(j2) | i0Var.i(k0VarG);
            Object objU11 = i0Var.U();
            if (zG6 || objU11 == w0Var3) {
                com.swiggy.android.dw.renderer.compose.view.w wVar = new com.swiggy.android.dw.renderer.compose.view.w(y2VarB, j2, k0VarG, 5);
                i0Var.t0(wVar);
                objU11 = wVar;
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.a(qVarO, (Function1) objU11), i0Var, z3);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(aVar, z, function0, qVar2, i2, 7);
        }
    }
}
