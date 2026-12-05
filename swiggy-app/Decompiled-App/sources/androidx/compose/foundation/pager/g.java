package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.w1;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:112:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0181  */
    /* JADX WARN: Code duplicated, block: B:124:0x0186  */
    /* JADX WARN: Code duplicated, block: B:126:0x0189  */
    /* JADX WARN: Code duplicated, block: B:127:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x0196  */
    /* JADX WARN: Code duplicated, block: B:134:0x0199  */
    /* JADX WARN: Code duplicated, block: B:137:0x019e  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:147:0x01db  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:160:0x0271  */
    /* JADX WARN: Code duplicated, block: B:163:0x028a  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    public static final void a(final f0 f0Var, final androidx.compose.ui.q qVar, a2 a2Var, l lVar, int i2, float f2, androidx.compose.ui.f fVar, androidx.compose.foundation.gestures.snapping.f fVar2, boolean z, Function1 function1, androidx.compose.ui.input.nestedscroll.a aVar, androidx.compose.foundation.gestures.snapping.j jVar, androidx.compose.foundation.e eVar, final androidx.compose.runtime.internal.f fVar3, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        a2 a2Var2;
        int i6;
        l lVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f3;
        int i12;
        int i13;
        androidx.compose.ui.f fVar4;
        int i14;
        androidx.compose.foundation.gestures.snapping.f fVarZ;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z2;
        boolean z3;
        final boolean z4;
        final androidx.compose.ui.input.nestedscroll.a aVar2;
        final androidx.compose.foundation.e eVar2;
        final float f4;
        final a2 a2Var3;
        final l lVar3;
        final androidx.compose.ui.f fVar5;
        final Function1 function2;
        final androidx.compose.foundation.gestures.snapping.f fVar6;
        final int i23;
        final androidx.compose.foundation.gestures.snapping.j jVar2;
        y1 y1VarW;
        a2 a2VarA;
        l lVar4;
        androidx.compose.ui.f fVar7;
        f0 f0Var2;
        int i24;
        boolean z5;
        Function1 function3;
        Orientation orientation;
        int i25;
        Object objU;
        int i26;
        androidx.compose.foundation.gestures.snapping.j jVar3;
        androidx.compose.foundation.e eVar3;
        l lVar5;
        int i27;
        a2 a2Var4;
        androidx.compose.ui.f fVar8;
        float f5;
        androidx.compose.foundation.gestures.snapping.f fVar9;
        boolean z6;
        androidx.compose.ui.input.nestedscroll.a aVar3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1860873769);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.g(f0Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i28 = i4 & 4;
        if (i28 == 0) {
            if ((i3 & 384) == 0) {
                a2Var2 = a2Var;
                i5 |= i0Var.g(a2Var2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    lVar2 = lVar;
                    if (i0Var.g(lVar2)) {
                        i7 = Barcode.FORMAT_PDF417;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        i9 = i2;
                        if (i0Var.e(i9)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i5 |= i10;
                    }
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        i5 |= 196608;
                        f3 = f2;
                    } else {
                        f3 = f2;
                        if ((i3 & 196608) == 0) {
                            if (i0Var.d(f3)) {
                                i12 = 131072;
                            } else {
                                i12 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i5 |= i12;
                        }
                    }
                    i13 = i4 & 64;
                    if (i13 != 0) {
                        if ((i3 & 1572864) == 0) {
                            fVar4 = fVar;
                            if (i0Var.g(fVar4)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i5 |= i14;
                        }
                        if ((i3 & 12582912) == 0) {
                            if ((i4 & 128) == 0) {
                                fVarZ = fVar2;
                                int i29 = i0Var.g(fVarZ) ? 8388608 : 4194304;
                                i5 |= i29;
                            } else {
                                fVarZ = fVar2;
                            }
                            i5 |= i29;
                        } else {
                            fVarZ = fVar2;
                        }
                        i15 = i4 & 256;
                        if (i15 != 0) {
                            if ((i3 & 100663296) == 0) {
                                if (i0Var.h(z)) {
                                    i16 = 67108864;
                                } else {
                                    i16 = 33554432;
                                }
                                i5 |= i16;
                            }
                            i17 = i5 | 805306368;
                            i18 = i4 & 1024;
                            if (i18 != 0) {
                                i21 = 24582;
                                i19 = 24576;
                            } else {
                                i19 = 24576;
                                if (i0Var.i(function1)) {
                                    i20 = 4;
                                } else {
                                    i20 = 2;
                                }
                                i21 = 24576 | i20;
                            }
                            i22 = i21 | 1424;
                            z2 = true;
                            if ((i17 & 306783379) == 306783378 || (i22 & 9363) != 9362) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (i0Var.Z(i17 & 1, z3)) {
                                i0Var.e0();
                                if ((i3 & 1) != 0 || i0Var.F()) {
                                    if (i28 != 0) {
                                        a2VarA = androidx.compose.foundation.layout.k.a();
                                    } else {
                                        a2VarA = a2Var2;
                                    }
                                    if (i6 != 0) {
                                        lVar4 = j.f4395a;
                                    } else {
                                        lVar4 = lVar2;
                                    }
                                    if (i8 != 0) {
                                        i9 = 0;
                                    }
                                    if (i11 != 0) {
                                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    }
                                    if (i13 != 0) {
                                        fVar7 = androidx.compose.ui.b.f6888k;
                                    } else {
                                        fVar7 = fVar4;
                                    }
                                    if ((i4 & 128) != 0) {
                                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                        f0Var2 = f0Var;
                                        i24 = i17 & (-29360129);
                                    } else {
                                        f0Var2 = f0Var;
                                        i24 = i17;
                                    }
                                    if (i15 != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = z;
                                    }
                                    if (i18 != 0) {
                                        function3 = null;
                                    } else {
                                        function3 = function1;
                                    }
                                    orientation = Orientation.Horizontal;
                                    i25 = (i24 & 14) | 432;
                                    a2 a2Var5 = a2VarA;
                                    if ((((i25 & 14) ^ 6) > 4 || !i0Var.g(f0Var2)) && (i25 & 6) != 4) {
                                    }
                                    objU = i0Var.U();
                                    if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                                        objU = new a(f0Var2, orientation);
                                        i0Var.t0(objU);
                                    }
                                    androidx.compose.foundation.e eVarA = w1.a(i0Var);
                                    i26 = i22 & (-7281);
                                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                    eVar3 = eVarA;
                                    lVar5 = lVar4;
                                    i27 = i9;
                                    a2Var4 = a2Var5;
                                    fVar8 = fVar7;
                                    f5 = f3;
                                    fVar9 = fVarZ;
                                    z6 = z5;
                                    aVar3 = (a) objU;
                                } else {
                                    i0Var.c0();
                                    i24 = (i4 & 128) != 0 ? i17 & (-29360129) : i17;
                                    i26 = i22 & (-7281);
                                    function3 = function1;
                                    jVar3 = jVar;
                                    eVar3 = eVar;
                                    a2Var4 = a2Var2;
                                    lVar5 = lVar2;
                                    i27 = i9;
                                    fVar8 = fVar4;
                                    aVar3 = aVar;
                                    f5 = f3;
                                    fVar9 = fVarZ;
                                    z6 = z;
                                }
                                i0Var.t();
                                int i30 = i24 >> 6;
                                int i31 = i24 << 12;
                                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i30 & 458752) | (i30 & 3670016) | (i31 & 234881024) | (i31 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i30) | 1769472);
                                float f6 = f5;
                                fVar6 = fVar9;
                                lVar3 = lVar5;
                                z4 = z6;
                                i23 = i27;
                                fVar5 = fVar8;
                                jVar2 = jVar3;
                                eVar2 = eVar3;
                                f4 = f6;
                                Function1 function4 = function3;
                                aVar2 = aVar3;
                                function2 = function4;
                                a2Var3 = a2Var4;
                            } else {
                                i0Var.c0();
                                z4 = z;
                                aVar2 = aVar;
                                eVar2 = eVar;
                                f4 = f3;
                                a2Var3 = a2Var2;
                                lVar3 = lVar2;
                                fVar5 = fVar4;
                                function2 = function1;
                                fVar6 = fVarZ;
                                i23 = i9;
                                jVar2 = jVar;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i5 |= 100663296;
                        i17 = i5 | 805306368;
                        i18 = i4 & 1024;
                        if (i18 != 0) {
                            i21 = 24582;
                            i19 = 24576;
                        } else {
                            i19 = 24576;
                            if (i0Var.i(function1)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i21 = 24576 | i20;
                        }
                        i22 = i21 | 1424;
                        z2 = true;
                        if ((i17 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (i0Var.Z(i17 & 1, z3)) {
                            i0Var.e0();
                            if ((i3 & 1) != 0) {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var6 = a2VarA;
                                z2 = ((i25 & 14) ^ 6) > 4 ? false : false;
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA2 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA2;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var6;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            } else {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var7 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA3 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA3;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var7;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            }
                            i0Var.t();
                            int i32 = i24 >> 6;
                            int i33 = i24 << 12;
                            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i32 & 458752) | (i32 & 3670016) | (i33 & 234881024) | (i33 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i32) | 1769472);
                            float f7 = f5;
                            fVar6 = fVar9;
                            lVar3 = lVar5;
                            z4 = z6;
                            i23 = i27;
                            fVar5 = fVar8;
                            jVar2 = jVar3;
                            eVar2 = eVar3;
                            f4 = f7;
                            Function1 function5 = function3;
                            aVar2 = aVar3;
                            function2 = function5;
                            a2Var3 = a2Var4;
                        } else {
                            i0Var.c0();
                            z4 = z;
                            aVar2 = aVar;
                            eVar2 = eVar;
                            f4 = f3;
                            a2Var3 = a2Var2;
                            lVar3 = lVar2;
                            fVar5 = fVar4;
                            function2 = function1;
                            fVar6 = fVarZ;
                            i23 = i9;
                            jVar2 = jVar;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 1572864;
                    fVar4 = fVar;
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            fVarZ = fVar2;
                            if (i0Var.g(fVarZ)) {
                            }
                            i5 |= i29;
                        } else {
                            fVarZ = fVar2;
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i15 = i4 & 256;
                    if (i15 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (i0Var.h(z)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i5 |= i16;
                        }
                        i17 = i5 | 805306368;
                        i18 = i4 & 1024;
                        if (i18 != 0) {
                            i21 = 24582;
                            i19 = 24576;
                        } else {
                            i19 = 24576;
                            if (i0Var.i(function1)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i21 = 24576 | i20;
                        }
                        i22 = i21 | 1424;
                        z2 = true;
                        if ((i17 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (i0Var.Z(i17 & 1, z3)) {
                            i0Var.e0();
                            if ((i3 & 1) != 0) {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var8 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA4 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA4;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var8;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            } else {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var9 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA5 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA5;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var9;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            }
                            i0Var.t();
                            int i34 = i24 >> 6;
                            int i35 = i24 << 12;
                            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i34 & 458752) | (i34 & 3670016) | (i35 & 234881024) | (i35 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i34) | 1769472);
                            float f8 = f5;
                            fVar6 = fVar9;
                            lVar3 = lVar5;
                            z4 = z6;
                            i23 = i27;
                            fVar5 = fVar8;
                            jVar2 = jVar3;
                            eVar2 = eVar3;
                            f4 = f8;
                            Function1 function6 = function3;
                            aVar2 = aVar3;
                            function2 = function6;
                            a2Var3 = a2Var4;
                        } else {
                            i0Var.c0();
                            z4 = z;
                            aVar2 = aVar;
                            eVar2 = eVar;
                            f4 = f3;
                            a2Var3 = a2Var2;
                            lVar3 = lVar2;
                            fVar5 = fVar4;
                            function2 = function1;
                            fVar6 = fVarZ;
                            i23 = i9;
                            jVar2 = jVar;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 100663296;
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var10 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA6 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA6;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var10;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var11 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA7 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA7;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var11;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i36 = i24 >> 6;
                        int i37 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i36 & 458752) | (i36 & 3670016) | (i37 & 234881024) | (i37 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i36) | 1769472);
                        float f9 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f9;
                        Function1 function7 = function3;
                        aVar2 = aVar3;
                        function2 = function7;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 24576;
                i9 = i2;
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (i0Var.d(f3)) {
                            i12 = 131072;
                        } else {
                            i12 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    if ((i3 & 1572864) == 0) {
                        fVar4 = fVar;
                        if (i0Var.g(fVar4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            fVarZ = fVar2;
                            if (i0Var.g(fVarZ)) {
                            }
                            i5 |= i29;
                        } else {
                            fVarZ = fVar2;
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i15 = i4 & 256;
                    if (i15 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (i0Var.h(z)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i5 |= i16;
                        }
                        i17 = i5 | 805306368;
                        i18 = i4 & 1024;
                        if (i18 != 0) {
                            i21 = 24582;
                            i19 = 24576;
                        } else {
                            i19 = 24576;
                            if (i0Var.i(function1)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i21 = 24576 | i20;
                        }
                        i22 = i21 | 1424;
                        z2 = true;
                        if ((i17 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (i0Var.Z(i17 & 1, z3)) {
                            i0Var.e0();
                            if ((i3 & 1) != 0) {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var12 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA8 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA8;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var12;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            } else {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var13 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA9 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA9;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var13;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            }
                            i0Var.t();
                            int i38 = i24 >> 6;
                            int i39 = i24 << 12;
                            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i38 & 458752) | (i38 & 3670016) | (i39 & 234881024) | (i39 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i38) | 1769472);
                            float f10 = f5;
                            fVar6 = fVar9;
                            lVar3 = lVar5;
                            z4 = z6;
                            i23 = i27;
                            fVar5 = fVar8;
                            jVar2 = jVar3;
                            eVar2 = eVar3;
                            f4 = f10;
                            Function1 function8 = function3;
                            aVar2 = aVar3;
                            function2 = function8;
                            a2Var3 = a2Var4;
                        } else {
                            i0Var.c0();
                            z4 = z;
                            aVar2 = aVar;
                            eVar2 = eVar;
                            f4 = f3;
                            a2Var3 = a2Var2;
                            lVar3 = lVar2;
                            fVar5 = fVar4;
                            function2 = function1;
                            fVar6 = fVarZ;
                            i23 = i9;
                            jVar2 = jVar;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 100663296;
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var14 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA10 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA10;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var14;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var15 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA11 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA11;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var15;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i310 = i24 >> 6;
                        int i311 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i310 & 458752) | (i310 & 3670016) | (i311 & 234881024) | (i311 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i310) | 1769472);
                        float f11 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f11;
                        Function1 function9 = function3;
                        aVar2 = aVar3;
                        function2 = function9;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                fVar4 = fVar;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var16 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA12 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA12;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var16;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var17 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA13 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA13;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var17;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i312 = i24 >> 6;
                        int i313 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i312 & 458752) | (i312 & 3670016) | (i313 & 234881024) | (i313 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i312) | 1769472);
                        float f12 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f12;
                        Function1 function10 = function3;
                        aVar2 = aVar3;
                        function2 = function10;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var18 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA14 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA14;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var18;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var19 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA15 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA15;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var19;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i314 = i24 >> 6;
                    int i315 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i314 & 458752) | (i314 & 3670016) | (i315 & 234881024) | (i315 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i314) | 1769472);
                    float f13 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f13;
                    Function1 function11 = function3;
                    aVar2 = aVar3;
                    function2 = function11;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 3072;
            lVar2 = lVar;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    i9 = i2;
                    if (i0Var.e(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (i0Var.d(f3)) {
                            i12 = 131072;
                        } else {
                            i12 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    if ((i3 & 1572864) == 0) {
                        fVar4 = fVar;
                        if (i0Var.g(fVar4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            fVarZ = fVar2;
                            if (i0Var.g(fVarZ)) {
                            }
                            i5 |= i29;
                        } else {
                            fVarZ = fVar2;
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i15 = i4 & 256;
                    if (i15 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (i0Var.h(z)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i5 |= i16;
                        }
                        i17 = i5 | 805306368;
                        i18 = i4 & 1024;
                        if (i18 != 0) {
                            i21 = 24582;
                            i19 = 24576;
                        } else {
                            i19 = 24576;
                            if (i0Var.i(function1)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i21 = 24576 | i20;
                        }
                        i22 = i21 | 1424;
                        z2 = true;
                        if ((i17 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (i0Var.Z(i17 & 1, z3)) {
                            i0Var.e0();
                            if ((i3 & 1) != 0) {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var110 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA16 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA16;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var110;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            } else {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var111 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA17 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA17;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var111;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            }
                            i0Var.t();
                            int i316 = i24 >> 6;
                            int i317 = i24 << 12;
                            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i316 & 458752) | (i316 & 3670016) | (i317 & 234881024) | (i317 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i316) | 1769472);
                            float f14 = f5;
                            fVar6 = fVar9;
                            lVar3 = lVar5;
                            z4 = z6;
                            i23 = i27;
                            fVar5 = fVar8;
                            jVar2 = jVar3;
                            eVar2 = eVar3;
                            f4 = f14;
                            Function1 function12 = function3;
                            aVar2 = aVar3;
                            function2 = function12;
                            a2Var3 = a2Var4;
                        } else {
                            i0Var.c0();
                            z4 = z;
                            aVar2 = aVar;
                            eVar2 = eVar;
                            f4 = f3;
                            a2Var3 = a2Var2;
                            lVar3 = lVar2;
                            fVar5 = fVar4;
                            function2 = function1;
                            fVar6 = fVarZ;
                            i23 = i9;
                            jVar2 = jVar;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 100663296;
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var112 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA18 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA18;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var112;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var113 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA19 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA19;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var113;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i318 = i24 >> 6;
                        int i319 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i318 & 458752) | (i318 & 3670016) | (i319 & 234881024) | (i319 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i318) | 1769472);
                        float f15 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f15;
                        Function1 function13 = function3;
                        aVar2 = aVar3;
                        function2 = function13;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                fVar4 = fVar;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var114 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA110 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA110;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var114;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var115 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA111 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA111;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var115;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i3110 = i24 >> 6;
                        int i3111 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3110 & 458752) | (i3110 & 3670016) | (i3111 & 234881024) | (i3111 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3110) | 1769472);
                        float f16 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f16;
                        Function1 function14 = function3;
                        aVar2 = aVar3;
                        function2 = function14;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var116 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA112 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA112;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var116;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var117 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA113 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA113;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var117;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3112 = i24 >> 6;
                    int i3113 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3112 & 458752) | (i3112 & 3670016) | (i3113 & 234881024) | (i3113 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3112) | 1769472);
                    float f17 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f17;
                    Function1 function15 = function3;
                    aVar2 = aVar3;
                    function2 = function15;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 24576;
            i9 = i2;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (i0Var.d(f3)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                if ((i3 & 1572864) == 0) {
                    fVar4 = fVar;
                    if (i0Var.g(fVar4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var118 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA114 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA114;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var118;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var119 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA115 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA115;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var119;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i3114 = i24 >> 6;
                        int i3115 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3114 & 458752) | (i3114 & 3670016) | (i3115 & 234881024) | (i3115 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3114) | 1769472);
                        float f18 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f18;
                        Function1 function16 = function3;
                        aVar2 = aVar3;
                        function2 = function16;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1110 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA116 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA116;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1110;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1111 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA117 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA117;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1111;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3116 = i24 >> 6;
                    int i3117 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3116 & 458752) | (i3116 & 3670016) | (i3117 & 234881024) | (i3117 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3116) | 1769472);
                    float f19 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f19;
                    Function1 function17 = function3;
                    aVar2 = aVar3;
                    function2 = function17;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            fVar4 = fVar;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    fVarZ = fVar2;
                    if (i0Var.g(fVarZ)) {
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i5 |= i29;
            } else {
                fVarZ = fVar2;
            }
            i15 = i4 & 256;
            if (i15 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (i0Var.h(z)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i5 |= i16;
                }
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1112 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA118 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA118;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1112;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1113 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA119 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA119;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1113;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3118 = i24 >> 6;
                    int i3119 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3118 & 458752) | (i3118 & 3670016) | (i3119 & 234881024) | (i3119 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3118) | 1769472);
                    float f110 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f110;
                    Function1 function18 = function3;
                    aVar2 = aVar3;
                    function2 = function18;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            i17 = i5 | 805306368;
            i18 = i4 & 1024;
            if (i18 != 0) {
                i21 = 24582;
                i19 = 24576;
            } else {
                i19 = 24576;
                if (i0Var.i(function1)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = 24576 | i20;
            }
            i22 = i21 | 1424;
            z2 = true;
            if ((i17 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var.Z(i17 & 1, z3)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1114 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA1110 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA1110;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1114;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                } else {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1115 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA1111 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA1111;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1115;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                }
                i0Var.t();
                int i31110 = i24 >> 6;
                int i31111 = i24 << 12;
                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31110 & 458752) | (i31110 & 3670016) | (i31111 & 234881024) | (i31111 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31110) | 1769472);
                float f111 = f5;
                fVar6 = fVar9;
                lVar3 = lVar5;
                z4 = z6;
                i23 = i27;
                fVar5 = fVar8;
                jVar2 = jVar3;
                eVar2 = eVar3;
                f4 = f111;
                Function1 function19 = function3;
                aVar2 = aVar3;
                function2 = function19;
                a2Var3 = a2Var4;
            } else {
                i0Var.c0();
                z4 = z;
                aVar2 = aVar;
                eVar2 = eVar;
                f4 = f3;
                a2Var3 = a2Var2;
                lVar3 = lVar2;
                fVar5 = fVar4;
                function2 = function1;
                fVar6 = fVarZ;
                i23 = i9;
                jVar2 = jVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 384;
        a2Var2 = a2Var;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                lVar2 = lVar;
                if (i0Var.g(lVar2)) {
                    i7 = Barcode.FORMAT_PDF417;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    i9 = i2;
                    if (i0Var.e(i9)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i3 & 196608) == 0) {
                        if (i0Var.d(f3)) {
                            i12 = 131072;
                        } else {
                            i12 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    if ((i3 & 1572864) == 0) {
                        fVar4 = fVar;
                        if (i0Var.g(fVar4)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i3 & 12582912) == 0) {
                        if ((i4 & 128) == 0) {
                            fVarZ = fVar2;
                            if (i0Var.g(fVarZ)) {
                            }
                            i5 |= i29;
                        } else {
                            fVarZ = fVar2;
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i15 = i4 & 256;
                    if (i15 != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (i0Var.h(z)) {
                                i16 = 67108864;
                            } else {
                                i16 = 33554432;
                            }
                            i5 |= i16;
                        }
                        i17 = i5 | 805306368;
                        i18 = i4 & 1024;
                        if (i18 != 0) {
                            i21 = 24582;
                            i19 = 24576;
                        } else {
                            i19 = 24576;
                            if (i0Var.i(function1)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i21 = 24576 | i20;
                        }
                        i22 = i21 | 1424;
                        z2 = true;
                        if ((i17 & 306783379) == 306783378) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (i0Var.Z(i17 & 1, z3)) {
                            i0Var.e0();
                            if ((i3 & 1) != 0) {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var1116 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA1112 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA1112;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var1116;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            } else {
                                if (i28 != 0) {
                                    a2VarA = androidx.compose.foundation.layout.k.a();
                                } else {
                                    a2VarA = a2Var2;
                                }
                                if (i6 != 0) {
                                    lVar4 = j.f4395a;
                                } else {
                                    lVar4 = lVar2;
                                }
                                if (i8 != 0) {
                                    i9 = 0;
                                }
                                if (i11 != 0) {
                                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                }
                                if (i13 != 0) {
                                    fVar7 = androidx.compose.ui.b.f6888k;
                                } else {
                                    fVar7 = fVar4;
                                }
                                if ((i4 & 128) != 0) {
                                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                    f0Var2 = f0Var;
                                    i24 = i17 & (-29360129);
                                } else {
                                    f0Var2 = f0Var;
                                    i24 = i17;
                                }
                                if (i15 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z;
                                }
                                if (i18 != 0) {
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                }
                                orientation = Orientation.Horizontal;
                                i25 = (i24 & 14) | 432;
                                a2 a2Var1117 = a2VarA;
                                if (((i25 & 14) ^ 6) > 4) {
                                }
                                objU = i0Var.U();
                                if (z2) {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                } else {
                                    objU = new a(f0Var2, orientation);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.foundation.e eVarA1113 = w1.a(i0Var);
                                i26 = i22 & (-7281);
                                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                                eVar3 = eVarA1113;
                                lVar5 = lVar4;
                                i27 = i9;
                                a2Var4 = a2Var1117;
                                fVar8 = fVar7;
                                f5 = f3;
                                fVar9 = fVarZ;
                                z6 = z5;
                                aVar3 = (a) objU;
                            }
                            i0Var.t();
                            int i31112 = i24 >> 6;
                            int i31113 = i24 << 12;
                            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31112 & 458752) | (i31112 & 3670016) | (i31113 & 234881024) | (i31113 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31112) | 1769472);
                            float f112 = f5;
                            fVar6 = fVar9;
                            lVar3 = lVar5;
                            z4 = z6;
                            i23 = i27;
                            fVar5 = fVar8;
                            jVar2 = jVar3;
                            eVar2 = eVar3;
                            f4 = f112;
                            Function1 function110 = function3;
                            aVar2 = aVar3;
                            function2 = function110;
                            a2Var3 = a2Var4;
                        } else {
                            i0Var.c0();
                            z4 = z;
                            aVar2 = aVar;
                            eVar2 = eVar;
                            f4 = f3;
                            a2Var3 = a2Var2;
                            lVar3 = lVar2;
                            fVar5 = fVar4;
                            function2 = function1;
                            fVar6 = fVarZ;
                            i23 = i9;
                            jVar2 = jVar;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 100663296;
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var1118 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA1114 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA1114;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var1118;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var1119 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA1115 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA1115;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var1119;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i31114 = i24 >> 6;
                        int i31115 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31114 & 458752) | (i31114 & 3670016) | (i31115 & 234881024) | (i31115 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31114) | 1769472);
                        float f113 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f113;
                        Function1 function111 = function3;
                        aVar2 = aVar3;
                        function2 = function111;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                fVar4 = fVar;
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var11110 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA1116 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA1116;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var11110;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var11111 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA1117 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA1117;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var11111;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i31116 = i24 >> 6;
                        int i31117 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31116 & 458752) | (i31116 & 3670016) | (i31117 & 234881024) | (i31117 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31116) | 1769472);
                        float f114 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f114;
                        Function1 function112 = function3;
                        aVar2 = aVar3;
                        function2 = function112;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11112 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA1118 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA1118;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11112;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11113 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA1119 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA1119;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11113;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i31118 = i24 >> 6;
                    int i31119 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31118 & 458752) | (i31118 & 3670016) | (i31119 & 234881024) | (i31119 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31118) | 1769472);
                    float f115 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f115;
                    Function1 function113 = function3;
                    aVar2 = aVar3;
                    function2 = function113;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 24576;
            i9 = i2;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (i0Var.d(f3)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                if ((i3 & 1572864) == 0) {
                    fVar4 = fVar;
                    if (i0Var.g(fVar4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var11114 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA11110 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA11110;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var11114;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var11115 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA11111 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA11111;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var11115;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i311110 = i24 >> 6;
                        int i311111 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i311110 & 458752) | (i311110 & 3670016) | (i311111 & 234881024) | (i311111 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i311110) | 1769472);
                        float f116 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f116;
                        Function1 function114 = function3;
                        aVar2 = aVar3;
                        function2 = function114;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11116 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA11112 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA11112;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11116;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11117 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA11113 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA11113;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11117;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i311112 = i24 >> 6;
                    int i311113 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i311112 & 458752) | (i311112 & 3670016) | (i311113 & 234881024) | (i311113 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i311112) | 1769472);
                    float f117 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f117;
                    Function1 function115 = function3;
                    aVar2 = aVar3;
                    function2 = function115;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            fVar4 = fVar;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    fVarZ = fVar2;
                    if (i0Var.g(fVarZ)) {
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i5 |= i29;
            } else {
                fVarZ = fVar2;
            }
            i15 = i4 & 256;
            if (i15 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (i0Var.h(z)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i5 |= i16;
                }
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11118 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA11114 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA11114;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11118;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var11119 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA11115 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA11115;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var11119;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i311114 = i24 >> 6;
                    int i311115 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i311114 & 458752) | (i311114 & 3670016) | (i311115 & 234881024) | (i311115 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i311114) | 1769472);
                    float f118 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f118;
                    Function1 function116 = function3;
                    aVar2 = aVar3;
                    function2 = function116;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            i17 = i5 | 805306368;
            i18 = i4 & 1024;
            if (i18 != 0) {
                i21 = 24582;
                i19 = 24576;
            } else {
                i19 = 24576;
                if (i0Var.i(function1)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = 24576 | i20;
            }
            i22 = i21 | 1424;
            z2 = true;
            if ((i17 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var.Z(i17 & 1, z3)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var111110 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA11116 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA11116;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var111110;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                } else {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var111111 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA11117 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA11117;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var111111;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                }
                i0Var.t();
                int i311116 = i24 >> 6;
                int i311117 = i24 << 12;
                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i311116 & 458752) | (i311116 & 3670016) | (i311117 & 234881024) | (i311117 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i311116) | 1769472);
                float f119 = f5;
                fVar6 = fVar9;
                lVar3 = lVar5;
                z4 = z6;
                i23 = i27;
                fVar5 = fVar8;
                jVar2 = jVar3;
                eVar2 = eVar3;
                f4 = f119;
                Function1 function117 = function3;
                aVar2 = aVar3;
                function2 = function117;
                a2Var3 = a2Var4;
            } else {
                i0Var.c0();
                z4 = z;
                aVar2 = aVar;
                eVar2 = eVar;
                f4 = f3;
                a2Var3 = a2Var2;
                lVar3 = lVar2;
                fVar5 = fVar4;
                function2 = function1;
                fVar6 = fVarZ;
                i23 = i9;
                jVar2 = jVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 3072;
        lVar2 = lVar;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                i9 = i2;
                if (i0Var.e(i9)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i5 |= i10;
            }
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
                f3 = f2;
            } else {
                f3 = f2;
                if ((i3 & 196608) == 0) {
                    if (i0Var.d(f3)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                if ((i3 & 1572864) == 0) {
                    fVar4 = fVar;
                    if (i0Var.g(fVar4)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i3 & 12582912) == 0) {
                    if ((i4 & 128) == 0) {
                        fVarZ = fVar2;
                        if (i0Var.g(fVarZ)) {
                        }
                        i5 |= i29;
                    } else {
                        fVarZ = fVar2;
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i15 = i4 & 256;
                if (i15 != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (i0Var.h(z)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i5 |= i16;
                    }
                    i17 = i5 | 805306368;
                    i18 = i4 & 1024;
                    if (i18 != 0) {
                        i21 = 24582;
                        i19 = 24576;
                    } else {
                        i19 = 24576;
                        if (i0Var.i(function1)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i21 = 24576 | i20;
                    }
                    i22 = i21 | 1424;
                    z2 = true;
                    if ((i17 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (i0Var.Z(i17 & 1, z3)) {
                        i0Var.e0();
                        if ((i3 & 1) != 0) {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var111112 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA11118 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA11118;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var111112;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        } else {
                            if (i28 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            } else {
                                a2VarA = a2Var2;
                            }
                            if (i6 != 0) {
                                lVar4 = j.f4395a;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i8 != 0) {
                                i9 = 0;
                            }
                            if (i11 != 0) {
                                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (i13 != 0) {
                                fVar7 = androidx.compose.ui.b.f6888k;
                            } else {
                                fVar7 = fVar4;
                            }
                            if ((i4 & 128) != 0) {
                                fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                                f0Var2 = f0Var;
                                i24 = i17 & (-29360129);
                            } else {
                                f0Var2 = f0Var;
                                i24 = i17;
                            }
                            if (i15 != 0) {
                                z5 = true;
                            } else {
                                z5 = z;
                            }
                            if (i18 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            orientation = Orientation.Horizontal;
                            i25 = (i24 & 14) | 432;
                            a2 a2Var111113 = a2VarA;
                            if (((i25 & 14) ^ 6) > 4) {
                            }
                            objU = i0Var.U();
                            if (z2) {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            } else {
                                objU = new a(f0Var2, orientation);
                                i0Var.t0(objU);
                            }
                            androidx.compose.foundation.e eVarA11119 = w1.a(i0Var);
                            i26 = i22 & (-7281);
                            jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                            eVar3 = eVarA11119;
                            lVar5 = lVar4;
                            i27 = i9;
                            a2Var4 = a2Var111113;
                            fVar8 = fVar7;
                            f5 = f3;
                            fVar9 = fVarZ;
                            z6 = z5;
                            aVar3 = (a) objU;
                        }
                        i0Var.t();
                        int i311118 = i24 >> 6;
                        int i311119 = i24 << 12;
                        b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i311118 & 458752) | (i311118 & 3670016) | (i311119 & 234881024) | (i311119 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i311118) | 1769472);
                        float f1110 = f5;
                        fVar6 = fVar9;
                        lVar3 = lVar5;
                        z4 = z6;
                        i23 = i27;
                        fVar5 = fVar8;
                        jVar2 = jVar3;
                        eVar2 = eVar3;
                        f4 = f1110;
                        Function1 function118 = function3;
                        aVar2 = aVar3;
                        function2 = function118;
                        a2Var3 = a2Var4;
                    } else {
                        i0Var.c0();
                        z4 = z;
                        aVar2 = aVar;
                        eVar2 = eVar;
                        f4 = f3;
                        a2Var3 = a2Var2;
                        lVar3 = lVar2;
                        fVar5 = fVar4;
                        function2 = function1;
                        fVar6 = fVarZ;
                        i23 = i9;
                        jVar2 = jVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i3 | 1);
                                g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var111114 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111110 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111110;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var111114;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var111115 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111111 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111111;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var111115;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3111110 = i24 >> 6;
                    int i3111111 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3111110 & 458752) | (i3111110 & 3670016) | (i3111111 & 234881024) | (i3111111 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3111110) | 1769472);
                    float f1111 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f1111;
                    Function1 function119 = function3;
                    aVar2 = aVar3;
                    function2 = function119;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            fVar4 = fVar;
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    fVarZ = fVar2;
                    if (i0Var.g(fVarZ)) {
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i5 |= i29;
            } else {
                fVarZ = fVar2;
            }
            i15 = i4 & 256;
            if (i15 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (i0Var.h(z)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i5 |= i16;
                }
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var111116 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111112 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111112;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var111116;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var111117 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111113 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111113;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var111117;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3111112 = i24 >> 6;
                    int i3111113 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3111112 & 458752) | (i3111112 & 3670016) | (i3111113 & 234881024) | (i3111113 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3111112) | 1769472);
                    float f1112 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f1112;
                    Function1 function1110 = function3;
                    aVar2 = aVar3;
                    function2 = function1110;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            i17 = i5 | 805306368;
            i18 = i4 & 1024;
            if (i18 != 0) {
                i21 = 24582;
                i19 = 24576;
            } else {
                i19 = 24576;
                if (i0Var.i(function1)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = 24576 | i20;
            }
            i22 = i21 | 1424;
            z2 = true;
            if ((i17 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var.Z(i17 & 1, z3)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var111118 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA111114 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA111114;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var111118;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                } else {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var111119 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA111115 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA111115;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var111119;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                }
                i0Var.t();
                int i3111114 = i24 >> 6;
                int i3111115 = i24 << 12;
                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3111114 & 458752) | (i3111114 & 3670016) | (i3111115 & 234881024) | (i3111115 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3111114) | 1769472);
                float f1113 = f5;
                fVar6 = fVar9;
                lVar3 = lVar5;
                z4 = z6;
                i23 = i27;
                fVar5 = fVar8;
                jVar2 = jVar3;
                eVar2 = eVar3;
                f4 = f1113;
                Function1 function1111 = function3;
                aVar2 = aVar3;
                function2 = function1111;
                a2Var3 = a2Var4;
            } else {
                i0Var.c0();
                z4 = z;
                aVar2 = aVar;
                eVar2 = eVar;
                f4 = f3;
                a2Var3 = a2Var2;
                lVar3 = lVar2;
                fVar5 = fVar4;
                function2 = function1;
                fVar6 = fVarZ;
                i23 = i9;
                jVar2 = jVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 24576;
        i9 = i2;
        i11 = i4 & 32;
        if (i11 != 0) {
            i5 |= 196608;
            f3 = f2;
        } else {
            f3 = f2;
            if ((i3 & 196608) == 0) {
                if (i0Var.d(f3)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i12;
            }
        }
        i13 = i4 & 64;
        if (i13 != 0) {
            if ((i3 & 1572864) == 0) {
                fVar4 = fVar;
                if (i0Var.g(fVar4)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i3 & 12582912) == 0) {
                if ((i4 & 128) == 0) {
                    fVarZ = fVar2;
                    if (i0Var.g(fVarZ)) {
                    }
                    i5 |= i29;
                } else {
                    fVarZ = fVar2;
                }
                i5 |= i29;
            } else {
                fVarZ = fVar2;
            }
            i15 = i4 & 256;
            if (i15 != 0) {
                if ((i3 & 100663296) == 0) {
                    if (i0Var.h(z)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i5 |= i16;
                }
                i17 = i5 | 805306368;
                i18 = i4 & 1024;
                if (i18 != 0) {
                    i21 = 24582;
                    i19 = 24576;
                } else {
                    i19 = 24576;
                    if (i0Var.i(function1)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i21 = 24576 | i20;
                }
                i22 = i21 | 1424;
                z2 = true;
                if ((i17 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (i0Var.Z(i17 & 1, z3)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0) {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1111110 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111116 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111116;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1111110;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    } else {
                        if (i28 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        } else {
                            a2VarA = a2Var2;
                        }
                        if (i6 != 0) {
                            lVar4 = j.f4395a;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i8 != 0) {
                            i9 = 0;
                        }
                        if (i11 != 0) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (i13 != 0) {
                            fVar7 = androidx.compose.ui.b.f6888k;
                        } else {
                            fVar7 = fVar4;
                        }
                        if ((i4 & 128) != 0) {
                            fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                            f0Var2 = f0Var;
                            i24 = i17 & (-29360129);
                        } else {
                            f0Var2 = f0Var;
                            i24 = i17;
                        }
                        if (i15 != 0) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                        if (i18 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        orientation = Orientation.Horizontal;
                        i25 = (i24 & 14) | 432;
                        a2 a2Var1111111 = a2VarA;
                        if (((i25 & 14) ^ 6) > 4) {
                        }
                        objU = i0Var.U();
                        if (z2) {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        } else {
                            objU = new a(f0Var2, orientation);
                            i0Var.t0(objU);
                        }
                        androidx.compose.foundation.e eVarA111117 = w1.a(i0Var);
                        i26 = i22 & (-7281);
                        jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                        eVar3 = eVarA111117;
                        lVar5 = lVar4;
                        i27 = i9;
                        a2Var4 = a2Var1111111;
                        fVar8 = fVar7;
                        f5 = f3;
                        fVar9 = fVarZ;
                        z6 = z5;
                        aVar3 = (a) objU;
                    }
                    i0Var.t();
                    int i3111116 = i24 >> 6;
                    int i3111117 = i24 << 12;
                    b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3111116 & 458752) | (i3111116 & 3670016) | (i3111117 & 234881024) | (i3111117 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3111116) | 1769472);
                    float f1114 = f5;
                    fVar6 = fVar9;
                    lVar3 = lVar5;
                    z4 = z6;
                    i23 = i27;
                    fVar5 = fVar8;
                    jVar2 = jVar3;
                    eVar2 = eVar3;
                    f4 = f1114;
                    Function1 function1112 = function3;
                    aVar2 = aVar3;
                    function2 = function1112;
                    a2Var3 = a2Var4;
                } else {
                    i0Var.c0();
                    z4 = z;
                    aVar2 = aVar;
                    eVar2 = eVar;
                    f4 = f3;
                    a2Var3 = a2Var2;
                    lVar3 = lVar2;
                    fVar5 = fVar4;
                    function2 = function1;
                    fVar6 = fVarZ;
                    i23 = i9;
                    jVar2 = jVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i3 | 1);
                            g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            i17 = i5 | 805306368;
            i18 = i4 & 1024;
            if (i18 != 0) {
                i21 = 24582;
                i19 = 24576;
            } else {
                i19 = 24576;
                if (i0Var.i(function1)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = 24576 | i20;
            }
            i22 = i21 | 1424;
            z2 = true;
            if ((i17 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var.Z(i17 & 1, z3)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1111112 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA111118 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA111118;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1111112;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                } else {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1111113 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA111119 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA111119;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1111113;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                }
                i0Var.t();
                int i3111118 = i24 >> 6;
                int i3111119 = i24 << 12;
                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i3111118 & 458752) | (i3111118 & 3670016) | (i3111119 & 234881024) | (i3111119 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i3111118) | 1769472);
                float f1115 = f5;
                fVar6 = fVar9;
                lVar3 = lVar5;
                z4 = z6;
                i23 = i27;
                fVar5 = fVar8;
                jVar2 = jVar3;
                eVar2 = eVar3;
                f4 = f1115;
                Function1 function1113 = function3;
                aVar2 = aVar3;
                function2 = function1113;
                a2Var3 = a2Var4;
            } else {
                i0Var.c0();
                z4 = z;
                aVar2 = aVar;
                eVar2 = eVar;
                f4 = f3;
                a2Var3 = a2Var2;
                lVar3 = lVar2;
                fVar5 = fVar4;
                function2 = function1;
                fVar6 = fVarZ;
                i23 = i9;
                jVar2 = jVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 1572864;
        fVar4 = fVar;
        if ((i3 & 12582912) == 0) {
            if ((i4 & 128) == 0) {
                fVarZ = fVar2;
                if (i0Var.g(fVarZ)) {
                }
                i5 |= i29;
            } else {
                fVarZ = fVar2;
            }
            i5 |= i29;
        } else {
            fVarZ = fVar2;
        }
        i15 = i4 & 256;
        if (i15 != 0) {
            if ((i3 & 100663296) == 0) {
                if (i0Var.h(z)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i5 |= i16;
            }
            i17 = i5 | 805306368;
            i18 = i4 & 1024;
            if (i18 != 0) {
                i21 = 24582;
                i19 = 24576;
            } else {
                i19 = 24576;
                if (i0Var.i(function1)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i21 = 24576 | i20;
            }
            i22 = i21 | 1424;
            z2 = true;
            if ((i17 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (i0Var.Z(i17 & 1, z3)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1111114 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA1111110 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA1111110;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1111114;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                } else {
                    if (i28 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    } else {
                        a2VarA = a2Var2;
                    }
                    if (i6 != 0) {
                        lVar4 = j.f4395a;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i8 != 0) {
                        i9 = 0;
                    }
                    if (i11 != 0) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (i13 != 0) {
                        fVar7 = androidx.compose.ui.b.f6888k;
                    } else {
                        fVar7 = fVar4;
                    }
                    if ((i4 & 128) != 0) {
                        fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                        f0Var2 = f0Var;
                        i24 = i17 & (-29360129);
                    } else {
                        f0Var2 = f0Var;
                        i24 = i17;
                    }
                    if (i15 != 0) {
                        z5 = true;
                    } else {
                        z5 = z;
                    }
                    if (i18 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    orientation = Orientation.Horizontal;
                    i25 = (i24 & 14) | 432;
                    a2 a2Var1111115 = a2VarA;
                    if (((i25 & 14) ^ 6) > 4) {
                    }
                    objU = i0Var.U();
                    if (z2) {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    } else {
                        objU = new a(f0Var2, orientation);
                        i0Var.t0(objU);
                    }
                    androidx.compose.foundation.e eVarA1111111 = w1.a(i0Var);
                    i26 = i22 & (-7281);
                    jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                    eVar3 = eVarA1111111;
                    lVar5 = lVar4;
                    i27 = i9;
                    a2Var4 = a2Var1111115;
                    fVar8 = fVar7;
                    f5 = f3;
                    fVar9 = fVarZ;
                    z6 = z5;
                    aVar3 = (a) objU;
                }
                i0Var.t();
                int i31111110 = i24 >> 6;
                int i31111111 = i24 << 12;
                b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31111110 & 458752) | (i31111110 & 3670016) | (i31111111 & 234881024) | (i31111111 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31111110) | 1769472);
                float f1116 = f5;
                fVar6 = fVar9;
                lVar3 = lVar5;
                z4 = z6;
                i23 = i27;
                fVar5 = fVar8;
                jVar2 = jVar3;
                eVar2 = eVar3;
                f4 = f1116;
                Function1 function1114 = function3;
                aVar2 = aVar3;
                function2 = function1114;
                a2Var3 = a2Var4;
            } else {
                i0Var.c0();
                z4 = z;
                aVar2 = aVar;
                eVar2 = eVar;
                f4 = f3;
                a2Var3 = a2Var2;
                lVar3 = lVar2;
                fVar5 = fVar4;
                function2 = function1;
                fVar6 = fVarZ;
                i23 = i9;
                jVar2 = jVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 100663296;
        i17 = i5 | 805306368;
        i18 = i4 & 1024;
        if (i18 != 0) {
            i21 = 24582;
            i19 = 24576;
        } else {
            i19 = 24576;
            if (i0Var.i(function1)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i21 = 24576 | i20;
        }
        i22 = i21 | 1424;
        z2 = true;
        if ((i17 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var.Z(i17 & 1, z3)) {
            i0Var.e0();
            if ((i3 & 1) != 0) {
                if (i28 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                } else {
                    a2VarA = a2Var2;
                }
                if (i6 != 0) {
                    lVar4 = j.f4395a;
                } else {
                    lVar4 = lVar2;
                }
                if (i8 != 0) {
                    i9 = 0;
                }
                if (i11 != 0) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if (i13 != 0) {
                    fVar7 = androidx.compose.ui.b.f6888k;
                } else {
                    fVar7 = fVar4;
                }
                if ((i4 & 128) != 0) {
                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                    f0Var2 = f0Var;
                    i24 = i17 & (-29360129);
                } else {
                    f0Var2 = f0Var;
                    i24 = i17;
                }
                if (i15 != 0) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                orientation = Orientation.Horizontal;
                i25 = (i24 & 14) | 432;
                a2 a2Var1111116 = a2VarA;
                if (((i25 & 14) ^ 6) > 4) {
                }
                objU = i0Var.U();
                if (z2) {
                    objU = new a(f0Var2, orientation);
                    i0Var.t0(objU);
                } else {
                    objU = new a(f0Var2, orientation);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.e eVarA1111112 = w1.a(i0Var);
                i26 = i22 & (-7281);
                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                eVar3 = eVarA1111112;
                lVar5 = lVar4;
                i27 = i9;
                a2Var4 = a2Var1111116;
                fVar8 = fVar7;
                f5 = f3;
                fVar9 = fVarZ;
                z6 = z5;
                aVar3 = (a) objU;
            } else {
                if (i28 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                } else {
                    a2VarA = a2Var2;
                }
                if (i6 != 0) {
                    lVar4 = j.f4395a;
                } else {
                    lVar4 = lVar2;
                }
                if (i8 != 0) {
                    i9 = 0;
                }
                if (i11 != 0) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if (i13 != 0) {
                    fVar7 = androidx.compose.ui.b.f6888k;
                } else {
                    fVar7 = fVar4;
                }
                if ((i4 & 128) != 0) {
                    fVarZ = in.swiggy.android.widget.rxcards.viewmodels.rig.o.z(f0Var, null, null, i0Var, (i17 & 14) | 196608, 30);
                    f0Var2 = f0Var;
                    i24 = i17 & (-29360129);
                } else {
                    f0Var2 = f0Var;
                    i24 = i17;
                }
                if (i15 != 0) {
                    z5 = true;
                } else {
                    z5 = z;
                }
                if (i18 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                orientation = Orientation.Horizontal;
                i25 = (i24 & 14) | 432;
                a2 a2Var1111117 = a2VarA;
                if (((i25 & 14) ^ 6) > 4) {
                }
                objU = i0Var.U();
                if (z2) {
                    objU = new a(f0Var2, orientation);
                    i0Var.t0(objU);
                } else {
                    objU = new a(f0Var2, orientation);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.e eVarA1111113 = w1.a(i0Var);
                i26 = i22 & (-7281);
                jVar3 = androidx.compose.foundation.gestures.snapping.j.f3465a;
                eVar3 = eVarA1111113;
                lVar5 = lVar4;
                i27 = i9;
                a2Var4 = a2Var1111117;
                fVar8 = fVar7;
                f5 = f3;
                fVar9 = fVarZ;
                z6 = z5;
                aVar3 = (a) objU;
            }
            i0Var.t();
            int i31111112 = i24 >> 6;
            int i31111113 = i24 << 12;
            b(qVar, f0Var, a2Var4, Orientation.Horizontal, fVar9, z6, eVar3, i27, f5, lVar5, aVar3, function3, fVar8, jVar3, fVar3, i0Var, i19 | ((i24 >> 3) & 14) | ((i24 << 3) & 112) | (i24 & 896) | ((i24 >> 18) & 7168) | (i31111112 & 458752) | (i31111112 & 3670016) | (i31111113 & 234881024) | (i31111113 & 1879048192), ((i24 >> 9) & 14) | 3072 | ((i26 << 6) & 896) | (57344 & i31111112) | 1769472);
            float f1117 = f5;
            fVar6 = fVar9;
            lVar3 = lVar5;
            z4 = z6;
            i23 = i27;
            fVar5 = fVar8;
            jVar2 = jVar3;
            eVar2 = eVar3;
            f4 = f1117;
            Function1 function1115 = function3;
            aVar2 = aVar3;
            function2 = function1115;
            a2Var3 = a2Var4;
        } else {
            i0Var.c0();
            z4 = z;
            aVar2 = aVar;
            eVar2 = eVar;
            f4 = f3;
            a2Var3 = a2Var2;
            lVar3 = lVar2;
            fVar5 = fVar4;
            function2 = function1;
            fVar6 = fVarZ;
            i23 = i9;
            jVar2 = jVar;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.pager.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    g.a(f0Var, qVar, a2Var3, lVar3, i23, f4, fVar5, fVar6, z4, function2, aVar2, jVar2, eVar2, fVar3, (androidx.compose.runtime.m) obj, iT, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r11v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v24 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v26 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v28 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r16v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v0 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r16v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v12 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v13 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v20 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r58v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r58v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v22 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r57v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r57v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r58v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r58v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void b(androidx.compose.ui.q r41, androidx.compose.foundation.pager.f0 r42, androidx.compose.foundation.layout.a2 r43, androidx.compose.foundation.gestures.Orientation r44, androidx.compose.foundation.gestures.snapping.f r45, boolean r46, androidx.compose.foundation.e r47, int r48, float r49, androidx.compose.foundation.pager.l r50, androidx.compose.ui.input.nestedscroll.a r51, kotlin.jvm.functions.Function1 r52, androidx.compose.ui.f r53, androidx.compose.foundation.gestures.snapping.j r54, androidx.compose.runtime.internal.f r55, androidx.compose.runtime.m r56, int r57, int r58) {
        /*
            Method dump skipped, instruction units count: 1327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.g.b(androidx.compose.ui.q, androidx.compose.foundation.pager.f0, androidx.compose.foundation.layout.a2, androidx.compose.foundation.gestures.Orientation, androidx.compose.foundation.gestures.snapping.f, boolean, androidx.compose.foundation.e, int, float, androidx.compose.foundation.pager.l, androidx.compose.ui.input.nestedscroll.a, kotlin.jvm.functions.Function1, androidx.compose.ui.f, androidx.compose.foundation.gestures.snapping.j, androidx.compose.runtime.internal.f, androidx.compose.runtime.m, int, int):void");
    }

    public static final i c(t0 t0Var, int i2, long j2, w wVar, long j3, Orientation orientation, androidx.compose.ui.f fVar, LayoutDirection layoutDirection, int i3, androidx.collection.b0 b0Var) {
        List list;
        Object objD = wVar.d(i2);
        List list2 = (List) b0Var.b(i2);
        if (list2 != null) {
            list = list2;
        } else {
            List listA = t0Var.a(i2);
            int size = listA.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(((y0) listA.get(i4)).R(j2));
            }
            b0Var.i(i2, arrayList);
            list = arrayList;
        }
        return new i(i2, i3, list, j3, objD, orientation, fVar, layoutDirection);
    }
}
