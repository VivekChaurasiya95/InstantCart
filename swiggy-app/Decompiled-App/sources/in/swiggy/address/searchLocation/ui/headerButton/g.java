package in.swiggy.address.searchLocation.ui.headerButton;

import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.transition.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:109:0x0143  */
    /* JADX WARN: Code duplicated, block: B:112:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0170  */
    /* JADX WARN: Code duplicated, block: B:120:0x0174  */
    /* JADX WARN: Code duplicated, block: B:121:0x0176  */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x017c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:129:0x0187  */
    /* JADX WARN: Code duplicated, block: B:131:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x018e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0191  */
    /* JADX WARN: Code duplicated, block: B:135:0x0194  */
    /* JADX WARN: Code duplicated, block: B:137:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:152:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:156:0x024e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0274  */
    /* JADX WARN: Code duplicated, block: B:160:0x0276  */
    /* JADX WARN: Code duplicated, block: B:164:0x0280  */
    /* JADX WARN: Code duplicated, block: B:167:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:171:0x030b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0329  */
    /* JADX WARN: Code duplicated, block: B:175:0x0382  */
    /* JADX WARN: Code duplicated, block: B:178:0x0395  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 A[PHI: r15
  0x0064: PHI (r15v21 int) = (r15v0 int), (r15v5 int), (r15v6 int) binds: [B:33:0x0062, B:43:0x007a, B:42:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    public static final void a(final q qVar, final in.swiggy.android.dls.icon.compose.b bVar, final IconColor iconColor, final String str, final String str2, int i2, TextColor textColor, androidx.compose.foundation.layout.g gVar, float f2, float f3, float f4, TextStyleV2 textStyleV2, final Function0 function0, m mVar, final int i3, final int i4, final int i5) {
        int i6;
        final int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iOrdinal;
        int i12;
        int i13;
        int i14;
        float f5;
        int i15;
        int i16;
        float f6;
        int i17;
        int i18;
        float f7;
        int i19;
        int i20;
        int i21;
        int i22;
        int iOrdinal2;
        int i23;
        int i24;
        int i25;
        boolean z;
        final androidx.compose.foundation.layout.g gVar2;
        final float f8;
        i0 i0Var;
        final float f9;
        final TextStyleV2 textStyleV3;
        final float f10;
        final TextColor textColor2;
        y1 y1VarW;
        final int i26;
        final TextColor textColor3;
        final androidx.compose.foundation.layout.g gVar3;
        final float f11;
        float f12;
        final TextStyleV2 textStyleV4;
        final float f13;
        Object objU;
        w0 w0Var;
        d0 d0Var;
        Object objU2;
        h1 h1VarB;
        Object objU3;
        androidx.compose.animation.core.b bVar2;
        float f14;
        View view;
        boolean zF;
        boolean zG;
        Object objU4;
        boolean z2;
        boolean z3;
        Object objU5;
        boolean z4;
        long jA;
        long jX1;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-711452157);
        if ((i3 & 6) == 0) {
            i6 = (i0Var2.g(qVar) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i27 = i6 | (i0Var2.g(bVar) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i27 |= i0Var2.e(iconColor == null ? -1 : iconColor.ordinal()) ? 256 : 128;
        }
        if ((i5 & 32) == 0) {
            i7 = i2;
            if (i0Var2.e(i7)) {
                i8 = 131072;
            }
            i9 = i27 | i8;
            i10 = i5 & 64;
            i11 = 1572864;
            if (i10 == 0) {
                i9 |= i11;
            } else if ((1572864 & i3) == 0) {
                if (textColor == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = textColor.ordinal();
                }
                if (i0Var2.e(iOrdinal)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i9 |= i11;
            }
            i12 = i5 & 128;
            if (i12 != 0) {
                i9 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (i0Var2.g(gVar)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i9 |= i13;
            }
            i14 = i5 & 256;
            if (i14 != 0) {
                i9 |= 100663296;
                f5 = f2;
            } else {
                f5 = f2;
                if ((i3 & 100663296) == 0) {
                    if (i0Var2.d(f5)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i9 |= i15;
                }
            }
            i16 = i5 & 512;
            if (i16 != 0) {
                i9 |= 805306368;
                f6 = f3;
            } else {
                f6 = f3;
                if ((i3 & 805306368) == 0) {
                    if (i0Var2.d(f6)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i9 |= i17;
                }
            }
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
                f7 = f4;
            } else {
                f7 = f4;
                if ((i4 & 6) == 0) {
                    if (i0Var2.d(f7)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i4 | i20;
                } else {
                    i19 = i4;
                }
            }
            i21 = i9;
            i22 = i5 & Barcode.FORMAT_PDF417;
            if (i22 != 0) {
                i19 |= 48;
            } else if ((i4 & 48) == 0) {
                if (textStyleV2 == null) {
                    iOrdinal2 = -1;
                } else {
                    iOrdinal2 = textStyleV2.ordinal();
                }
                if (i0Var2.e(iOrdinal2)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i19 |= i23;
            }
            if (i0Var2.i(function0)) {
                i24 = 256;
            } else {
                i24 = 128;
            }
            i25 = i19 | i24;
            if ((i21 & 306783379) == 306783378 || (i25 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i21 & 1, z)) {
                i0Var2.e0();
                if ((i3 & 1) != 0 || i0Var2.F()) {
                    if ((i5 & 32) != 0) {
                        i26 = 5;
                    } else {
                        i26 = i7;
                    }
                    if (i10 != 0) {
                        textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    } else {
                        textColor3 = textColor;
                    }
                    if (i12 != 0) {
                        gVar3 = k.f3589e;
                    } else {
                        gVar3 = gVar;
                    }
                    if (i14 != 0) {
                        f5 = 44.0f;
                    }
                    if (i16 != 0) {
                        f11 = 10.0f;
                    } else {
                        f11 = f6;
                    }
                    if (i18 != 0) {
                        f12 = 6.0f;
                    } else {
                        f12 = f7;
                    }
                    if (i22 != 0) {
                        textStyleV4 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                    } else {
                        textStyleV4 = textStyleV2;
                    }
                    f13 = f12;
                } else {
                    i0Var2.c0();
                    textColor3 = textColor;
                    gVar3 = gVar;
                    textStyleV4 = textStyleV2;
                    i26 = i7;
                    f5 = f5;
                    f11 = f6;
                    f13 = f7;
                }
                i0Var2.t();
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = j.l(EmptyCoroutineContext.f87364a, i0Var2);
                    i0Var2.t0(objU);
                }
                d0Var = (d0) objU;
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var2);
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(1.0f);
                    i0Var2.t0(objU3);
                }
                bVar2 = (androidx.compose.animation.core.b) objU3;
                if (((Boolean) h1VarB.getValue()).booleanValue()) {
                    f14 = 0.95f;
                } else {
                    f14 = 1.0f;
                }
                y2 y2VarB = androidx.compose.animation.core.e.b(f14, null, "scale", null, i0Var2, 3072, 22);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
                Boolean bool = (Boolean) h1VarB.getValue();
                bool.getClass();
                zG = i0Var2.g(h1VarB) | i0Var2.i(view);
                objU4 = i0Var2.U();
                if (zG || objU4 == w0Var) {
                    objU4 = new OutlinedAddressButtonKt$OutlinedAddressButton$1$1(view, h1VarB, null);
                    i0Var2.t0(objU4);
                }
                j.g(i0Var2, bool, (Function2) objU4);
                q qVarG = n2.g(qVar, f5);
                boolean zI = i0Var2.i(d0Var) | i0Var2.i(bVar2) | i0Var2.i(view);
                if ((i25 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zI;
                objU5 = i0Var2.U();
                if (z3 || objU5 == w0Var) {
                    objU5 = new d(d0Var, bVar2, view, function0, 0);
                    i0Var2.t0(objU5);
                }
                q qVarI = o.I(o.I(p.i(qVarG, lVar, null, false, null, null, (Function0) objU5, 28), ((Number) y2VarB.getValue()).floatValue()), ((Number) bVar2.d()).floatValue());
                if (zF) {
                    i0Var2.j0(794207843);
                    i0Var2.j0(468356887);
                    z4 = false;
                    jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    z4 = false;
                    i0Var2.j0(794272540);
                    i0Var2.s(false);
                    jA = a0.f7009e;
                }
                i0Var2.j0(49132942);
                x xVar = (x) i0Var2.k(y.f44895a);
                i0Var2.s(z4);
                xVar.getClass();
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
                if (zF) {
                    i0Var2.j0(794474846);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z4);
                    jX1 = wVar.m1();
                    i0Var2.s(z4);
                } else {
                    i0Var2.j0(794545309);
                    i0Var2.j0(468356887);
                    w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z4);
                    jX1 = wVar2.X1();
                    i0Var2.s(z4);
                }
                u.b(qVarI, fVarB, jA, 0L, com.facebook.appevents.j.a(jX1, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(661792831, new Function2() { // from class: in.swiggy.address.searchLocation.ui.headerButton.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        m mVar2 = (m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        i0 i0Var3 = (i0) mVar2;
                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            n nVar = n.b;
                            q qVarL = k.l(n2.c(nVar, 1.0f), f11, 12.0f);
                            i2 i2VarA = g2.a(gVar3, androidx.compose.ui.b.f6888k, i0Var3, 48);
                            int iHashCode = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarL);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function1 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            Function2 function2 = androidx.compose.ui.node.f.f7797g;
                            j.r(i0Var3, i2VarA, function2);
                            Function2 function3 = androidx.compose.ui.node.f.f7796f;
                            j.r(i0Var3, kVarM, function3);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            Function2 function4 = androidx.compose.ui.node.f.f7800j;
                            j.r(i0Var3, numValueOf, function4);
                            Function1 function5 = androidx.compose.ui.node.f.f7801k;
                            j.q(i0Var3, function5);
                            Function2 function6 = androidx.compose.ui.node.f.f7794d;
                            j.r(i0Var3, qVarD, function6);
                            q qVarG2 = n2.g(n2.z(nVar, null, 3), 20.0f);
                            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode2 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                            q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function1);
                            } else {
                                i0Var3.w0();
                            }
                            j.r(i0Var3, z0VarD, function2);
                            j.r(i0Var3, kVarM2, function3);
                            androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
                            j.r(i0Var3, qVarD2, function6);
                            q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6881d);
                            IconColor iconColor2 = iconColor;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, qVarA, iconColor2, iconColor2 != null, i0Var3, 0, 0);
                            i0Var3.s(true);
                            n1.a(i0Var3, n2.s(nVar, f13));
                            com.facebook.internal.x.g(str2, textStyleV4, textColor3, null, 1, new androidx.compose.ui.text.style.j(i26), 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8072);
                            i0Var3.s(true);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var2), i0Var2, 1769472, 8);
                f10 = f5;
                i0Var = i0Var2;
                f8 = f11;
                gVar2 = gVar3;
                f9 = f13;
                textStyleV3 = textStyleV4;
                textColor2 = textColor3;
                i7 = i26;
            } else {
                i0Var2.c0();
                gVar2 = gVar;
                f8 = f6;
                i0Var = i0Var2;
                f9 = f7;
                textStyleV3 = textStyleV2;
                f10 = f5;
                textColor2 = textColor;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.headerButton.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i3 | 1);
                        int iT2 = j.t(i4);
                        g.a(qVar, bVar, iconColor, str, str2, i7, textColor2, gVar2, f10, f8, f9, textStyleV3, function0, (m) obj, iT, iT2, i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 = i2;
        i8 = Streams.DEFAULT_BUFFER_SIZE;
        i9 = i27 | i8;
        i10 = i5 & 64;
        i11 = 1572864;
        if (i10 == 0) {
            i9 |= i11;
        } else if ((1572864 & i3) == 0) {
            if (textColor == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = textColor.ordinal();
            }
            if (i0Var2.e(iOrdinal)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i9 |= i11;
        }
        i12 = i5 & 128;
        if (i12 != 0) {
            i9 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (i0Var2.g(gVar)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i9 |= i13;
        }
        i14 = i5 & 256;
        if (i14 != 0) {
            i9 |= 100663296;
            f5 = f2;
        } else {
            f5 = f2;
            if ((i3 & 100663296) == 0) {
                if (i0Var2.d(f5)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i9 |= i15;
            }
        }
        i16 = i5 & 512;
        if (i16 != 0) {
            i9 |= 805306368;
            f6 = f3;
        } else {
            f6 = f3;
            if ((i3 & 805306368) == 0) {
                if (i0Var2.d(f6)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i9 |= i17;
            }
        }
        i18 = i5 & 1024;
        if (i18 != 0) {
            i19 = i4 | 6;
            f7 = f4;
        } else {
            f7 = f4;
            if ((i4 & 6) == 0) {
                if (i0Var2.d(f7)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
        }
        i21 = i9;
        i22 = i5 & Barcode.FORMAT_PDF417;
        if (i22 != 0) {
            i19 |= 48;
        } else if ((i4 & 48) == 0) {
            if (textStyleV2 == null) {
                iOrdinal2 = -1;
            } else {
                iOrdinal2 = textStyleV2.ordinal();
            }
            if (i0Var2.e(iOrdinal2)) {
                i23 = 32;
            } else {
                i23 = 16;
            }
            i19 |= i23;
        }
        if (i0Var2.i(function0)) {
            i24 = 256;
        } else {
            i24 = 128;
        }
        i25 = i19 | i24;
        if ((i21 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (i0Var2.Z(i21 & 1, z)) {
            i0Var2.e0();
            if ((i3 & 1) != 0) {
                if ((i5 & 32) != 0) {
                    i26 = 5;
                } else {
                    i26 = i7;
                }
                if (i10 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                if (i12 != 0) {
                    gVar3 = k.f3589e;
                } else {
                    gVar3 = gVar;
                }
                if (i14 != 0) {
                    f5 = 44.0f;
                }
                if (i16 != 0) {
                    f11 = 10.0f;
                } else {
                    f11 = f6;
                }
                if (i18 != 0) {
                    f12 = 6.0f;
                } else {
                    f12 = f7;
                }
                if (i22 != 0) {
                    textStyleV4 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                } else {
                    textStyleV4 = textStyleV2;
                }
                f13 = f12;
            } else {
                if ((i5 & 32) != 0) {
                    i26 = 5;
                } else {
                    i26 = i7;
                }
                if (i10 != 0) {
                    textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                } else {
                    textColor3 = textColor;
                }
                if (i12 != 0) {
                    gVar3 = k.f3589e;
                } else {
                    gVar3 = gVar;
                }
                if (i14 != 0) {
                    f5 = 44.0f;
                }
                if (i16 != 0) {
                    f11 = 10.0f;
                } else {
                    f11 = f6;
                }
                if (i18 != 0) {
                    f12 = 6.0f;
                } else {
                    f12 = f7;
                }
                if (i22 != 0) {
                    textStyleV4 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                } else {
                    textStyleV4 = textStyleV2;
                }
                f13 = f12;
            }
            i0Var2.t();
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU);
            }
            d0Var = (d0) objU;
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
            h1VarB = androidx.compose.foundation.interaction.e.b(lVar2, i0Var2);
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var2.t0(objU3);
            }
            bVar2 = (androidx.compose.animation.core.b) objU3;
            if (((Boolean) h1VarB.getValue()).booleanValue()) {
                f14 = 0.95f;
            } else {
                f14 = 1.0f;
            }
            y2 y2VarB2 = androidx.compose.animation.core.e.b(f14, null, "scale", null, i0Var2, 3072, 22);
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
            Boolean bool2 = (Boolean) h1VarB.getValue();
            bool2.getClass();
            zG = i0Var2.g(h1VarB) | i0Var2.i(view);
            objU4 = i0Var2.U();
            if (zG) {
                objU4 = new OutlinedAddressButtonKt$OutlinedAddressButton$1$1(view, h1VarB, null);
                i0Var2.t0(objU4);
            } else {
                objU4 = new OutlinedAddressButtonKt$OutlinedAddressButton$1$1(view, h1VarB, null);
                i0Var2.t0(objU4);
            }
            j.g(i0Var2, bool2, (Function2) objU4);
            q qVarG2 = n2.g(qVar, f5);
            boolean zI2 = i0Var2.i(d0Var) | i0Var2.i(bVar2) | i0Var2.i(view);
            if ((i25 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zI2;
            objU5 = i0Var2.U();
            if (z3) {
                objU5 = new d(d0Var, bVar2, view, function0, 0);
                i0Var2.t0(objU5);
            } else {
                objU5 = new d(d0Var, bVar2, view, function0, 0);
                i0Var2.t0(objU5);
            }
            q qVarI2 = o.I(o.I(p.i(qVarG2, lVar2, null, false, null, null, (Function0) objU5, 28), ((Number) y2VarB2.getValue()).floatValue()), ((Number) bVar2.d()).floatValue());
            if (zF) {
                i0Var2.j0(794207843);
                i0Var2.j0(468356887);
                z4 = false;
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                z4 = false;
                i0Var2.j0(794272540);
                i0Var2.s(false);
                jA = a0.f7009e;
            }
            i0Var2.j0(49132942);
            x xVar2 = (x) i0Var2.k(y.f44895a);
            i0Var2.s(z4);
            xVar2.getClass();
            androidx.compose.foundation.shape.f fVarB2 = androidx.compose.foundation.shape.g.b(12.0f);
            if (zF) {
                i0Var2.j0(794474846);
                i0Var2.j0(468356887);
                w wVar3 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(z4);
                jX1 = wVar3.m1();
                i0Var2.s(z4);
            } else {
                i0Var2.j0(794545309);
                i0Var2.j0(468356887);
                w wVar4 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(z4);
                jX1 = wVar4.X1();
                i0Var2.s(z4);
            }
            u.b(qVarI2, fVarB2, jA, 0L, com.facebook.appevents.j.a(jX1, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(661792831, new Function2() { // from class: in.swiggy.address.searchLocation.ui.headerButton.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        n nVar = n.b;
                        q qVarL = k.l(n2.c(nVar, 1.0f), f11, 12.0f);
                        i2 i2VarA = g2.a(gVar3, androidx.compose.ui.b.f6888k, i0Var3, 48);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var3, qVarL);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        j.r(i0Var3, i2VarA, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        j.r(i0Var3, kVarM, function3);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        j.r(i0Var3, numValueOf, function4);
                        Function1 function5 = androidx.compose.ui.node.f.f7801k;
                        j.q(i0Var3, function5);
                        Function2 function6 = androidx.compose.ui.node.f.f7794d;
                        j.r(i0Var3, qVarD, function6);
                        q qVarG3 = n2.g(n2.z(nVar, null, 3), 20.0f);
                        z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG3);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        j.r(i0Var3, z0VarD, function2);
                        j.r(i0Var3, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
                        j.r(i0Var3, qVarD2, function6);
                        q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6881d);
                        IconColor iconColor2 = iconColor;
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, qVarA, iconColor2, iconColor2 != null, i0Var3, 0, 0);
                        i0Var3.s(true);
                        n1.a(i0Var3, n2.s(nVar, f13));
                        com.facebook.internal.x.g(str2, textStyleV4, textColor3, null, 1, new androidx.compose.ui.text.style.j(i26), 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8072);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, 1769472, 8);
            f10 = f5;
            i0Var = i0Var2;
            f8 = f11;
            gVar2 = gVar3;
            f9 = f13;
            textStyleV3 = textStyleV4;
            textColor2 = textColor3;
            i7 = i26;
        } else {
            i0Var2.c0();
            gVar2 = gVar;
            f8 = f6;
            i0Var = i0Var2;
            f9 = f7;
            textStyleV3 = textStyleV2;
            f10 = f5;
            textColor2 = textColor;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.headerButton.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i3 | 1);
                    int iT2 = j.t(i4);
                    g.a(qVar, bVar, iconColor, str, str2, i7, textColor2, gVar2, f10, f8, f9, textStyleV3, function0, (m) obj, iT, iT2, i5);
                    return Unit.f87273a;
                }
            };
        }
    }
}
