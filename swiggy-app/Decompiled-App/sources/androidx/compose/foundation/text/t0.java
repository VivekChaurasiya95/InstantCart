package androidx.compose.foundation.text;

import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.selection.SelectedTextType;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.v2;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hyper.constants.Labels;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.input.pointer.a f5240a = new androidx.compose.ui.input.pointer.a(1022);

    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:111:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x013d  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0142  */
    /* JADX WARN: Code duplicated, block: B:116:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:119:0x014f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0178 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:138:0x0217 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x021c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0273  */
    /* JADX WARN: Code duplicated, block: B:147:0x0282  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void a(final androidx.compose.ui.text.h hVar, final androidx.compose.ui.q qVar, final androidx.compose.ui.text.b1 b1Var, final Function1 function1, final int i2, final boolean z, final int i3, int i4, Map map, androidx.compose.ui.graphics.d0 d0Var, androidx.compose.runtime.m mVar, final int i5, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.q qVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean zI;
        int i17;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        final Map map2;
        final androidx.compose.ui.graphics.d0 d0Var2;
        final int i18;
        androidx.compose.runtime.y1 y1VarW;
        int i19;
        Map mapC;
        androidx.compose.ui.graphics.d0 d0Var3;
        boolean zB;
        androidx.compose.ui.text.font.h hVar2;
        boolean z3;
        Object objU;
        androidx.compose.runtime.h1 h1Var;
        boolean zG;
        Object objU2;
        Map map3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1343466571);
        if ((i5 & 6) == 0) {
            i8 = (i0Var2.g(hVar) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            qVar2 = qVar;
            i8 |= i0Var2.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i5 & 384) == 0) {
            i8 |= i0Var2.g(b1Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i9 = i2;
            i8 |= i0Var2.e(i9) ? 16384 : 8192;
        } else {
            i9 = i2;
        }
        if ((196608 & i5) == 0) {
            i8 |= i0Var2.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i5) == 0) {
            i8 |= i0Var2.e(i3) ? 1048576 : 524288;
        }
        int i20 = i7 & 128;
        if (i20 == 0) {
            if ((12582912 & i5) == 0) {
                i10 = i4;
                i8 |= i0Var2.e(i10) ? 8388608 : 4194304;
            }
            i11 = i7 & 256;
            if (i11 != 0) {
                i8 |= 100663296;
            } else if ((i5 & 100663296) == 0) {
                if (i0Var2.i(map)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i8 |= i12;
            }
            i13 = i7 & 512;
            if (i13 != 0) {
                if ((i5 & 805306368) == 0) {
                    int i21 = i8;
                    if (i0Var2.i(d0Var)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i15 = i21 | i14;
                }
                if ((i7 & 1024) != 0) {
                    i16 = i6 | 6;
                } else if ((i6 & 6) == 0) {
                    if ((i6 & 8) == 0) {
                        zI = i0Var2.g(null);
                    } else {
                        zI = i0Var2.i(null);
                    }
                    if (zI) {
                        i17 = 4;
                    } else {
                        i17 = 2;
                    }
                    i16 = i6 | i17;
                } else {
                    i16 = i6;
                }
                if ((i15 & 306783379) == 306783378 || (i16 & 3) != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var2.Z(i15 & 1, z2)) {
                    if (i20 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i10;
                    }
                    if (i11 != 0) {
                        mapC = kotlin.collections.p0.c();
                    } else {
                        mapC = map;
                    }
                    if (i13 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i19, i3);
                    androidx.activity.a.z(i0Var2.k(androidx.compose.foundation.text.selection.g0.f5158a));
                    i0Var2.j0(1588759409);
                    i0Var2.s(false);
                    zB = f.b(hVar);
                    boolean zF = kotlin.jvm.internal.m.F(hVar);
                    hVar2 = (androidx.compose.ui.text.font.h) i0Var2.k(androidx.compose.ui.platform.i1.f8069k);
                    if (!zB || zF) {
                        i0Var2.j0(1590022070);
                        if ((i15 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objU = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (z3 || objU == w0Var) {
                            objU = androidx.compose.runtime.t.p(hVar);
                            i0Var2.t0(objU);
                        }
                        h1Var = (androidx.compose.runtime.h1) objU;
                        androidx.compose.ui.text.h hVar3 = (androidx.compose.ui.text.h) h1Var.getValue();
                        zG = i0Var2.g(h1Var);
                        objU2 = i0Var2.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new n(0, h1Var);
                            i0Var2.t0(objU2);
                        }
                        int i22 = i15 << 6;
                        int i23 = i19;
                        i0Var = i0Var2;
                        map3 = mapC;
                        g(qVar, hVar3, function1, zB, map3, b1Var, i2, z, i3, i23, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i22) | (29360128 & i22) | (234881024 & i22) | (i22 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                        i19 = i23;
                        i0Var.s(false);
                    } else {
                        i0Var2.j0(1589006262);
                        s.a(hVar, b1Var, hVar2, null, i0Var2);
                        androidx.compose.ui.q qVarQ = q(qVar2, hVar, b1Var, function1, i9, z, i3, i19, hVar2, null, null, d0Var3, null);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarQ);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        i0Var2.s(true);
                        i0Var2.s(false);
                        i0Var = i0Var2;
                        map3 = mapC;
                    }
                    map2 = map3;
                    i18 = i19;
                    d0Var2 = d0Var3;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    map2 = map;
                    d0Var2 = d0Var;
                    i18 = i10;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.o
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            t0.a(hVar, qVar, b1Var, function1, i2, z, i3, i18, map2, d0Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 805306368;
            i15 = i8;
            if ((i7 & 1024) != 0) {
                i16 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if ((i6 & 8) == 0) {
                    zI = i0Var2.g(null);
                } else {
                    zI = i0Var2.i(null);
                }
                if (zI) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i6 | i17;
            } else {
                i16 = i6;
            }
            if ((i15 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (i0Var2.Z(i15 & 1, z2)) {
                if (i20 != 0) {
                    i19 = 1;
                } else {
                    i19 = i10;
                }
                if (i11 != 0) {
                    mapC = kotlin.collections.p0.c();
                } else {
                    mapC = map;
                }
                if (i13 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i19, i3);
                androidx.activity.a.z(i0Var2.k(androidx.compose.foundation.text.selection.g0.f5158a));
                i0Var2.j0(1588759409);
                i0Var2.s(false);
                zB = f.b(hVar);
                boolean zF2 = kotlin.jvm.internal.m.F(hVar);
                hVar2 = (androidx.compose.ui.text.font.h) i0Var2.k(androidx.compose.ui.platform.i1.f8069k);
                if (zB) {
                    i0Var2.j0(1590022070);
                    if ((i15 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    if (z3) {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    } else {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    }
                    h1Var = (androidx.compose.runtime.h1) objU;
                    androidx.compose.ui.text.h hVar4 = (androidx.compose.ui.text.h) h1Var.getValue();
                    zG = i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    }
                    int i24 = i15 << 6;
                    int i25 = i19;
                    i0Var = i0Var2;
                    map3 = mapC;
                    g(qVar, hVar4, function1, zB, map3, b1Var, i2, z, i3, i25, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i24) | (29360128 & i24) | (234881024 & i24) | (i24 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                    i19 = i25;
                    i0Var.s(false);
                } else {
                    i0Var2.j0(1590022070);
                    if ((i15 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                    if (z3) {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    } else {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    }
                    h1Var = (androidx.compose.runtime.h1) objU;
                    androidx.compose.ui.text.h hVar5 = (androidx.compose.ui.text.h) h1Var.getValue();
                    zG = i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    }
                    int i26 = i15 << 6;
                    int i27 = i19;
                    i0Var = i0Var2;
                    map3 = mapC;
                    g(qVar, hVar5, function1, zB, map3, b1Var, i2, z, i3, i27, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i26) | (29360128 & i26) | (234881024 & i26) | (i26 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                    i19 = i27;
                    i0Var.s(false);
                }
                map2 = map3;
                i18 = i19;
                d0Var2 = d0Var3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                map2 = map;
                d0Var2 = d0Var;
                i18 = i10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        t0.a(hVar, qVar, b1Var, function1, i2, z, i3, i18, map2, d0Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 12582912;
        i10 = i4;
        i11 = i7 & 256;
        if (i11 != 0) {
            i8 |= 100663296;
        } else if ((i5 & 100663296) == 0) {
            if (i0Var2.i(map)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i8 |= i12;
        }
        i13 = i7 & 512;
        if (i13 != 0) {
            if ((i5 & 805306368) == 0) {
                int i28 = i8;
                if (i0Var2.i(d0Var)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i15 = i28 | i14;
            }
            if ((i7 & 1024) != 0) {
                i16 = i6 | 6;
            } else if ((i6 & 6) == 0) {
                if ((i6 & 8) == 0) {
                    zI = i0Var2.g(null);
                } else {
                    zI = i0Var2.i(null);
                }
                if (zI) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i6 | i17;
            } else {
                i16 = i6;
            }
            if ((i15 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (i0Var2.Z(i15 & 1, z2)) {
                if (i20 != 0) {
                    i19 = 1;
                } else {
                    i19 = i10;
                }
                if (i11 != 0) {
                    mapC = kotlin.collections.p0.c();
                } else {
                    mapC = map;
                }
                if (i13 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i19, i3);
                androidx.activity.a.z(i0Var2.k(androidx.compose.foundation.text.selection.g0.f5158a));
                i0Var2.j0(1588759409);
                i0Var2.s(false);
                zB = f.b(hVar);
                boolean zF3 = kotlin.jvm.internal.m.F(hVar);
                hVar2 = (androidx.compose.ui.text.font.h) i0Var2.k(androidx.compose.ui.platform.i1.f8069k);
                if (zB) {
                    i0Var2.j0(1590022070);
                    if ((i15 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var4 = androidx.compose.runtime.l.f6605a;
                    if (z3) {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    } else {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    }
                    h1Var = (androidx.compose.runtime.h1) objU;
                    androidx.compose.ui.text.h hVar6 = (androidx.compose.ui.text.h) h1Var.getValue();
                    zG = i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    }
                    int i29 = i15 << 6;
                    int i210 = i19;
                    i0Var = i0Var2;
                    map3 = mapC;
                    g(qVar, hVar6, function1, zB, map3, b1Var, i2, z, i3, i210, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i29) | (29360128 & i29) | (234881024 & i29) | (i29 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                    i19 = i210;
                    i0Var.s(false);
                } else {
                    i0Var2.j0(1590022070);
                    if ((i15 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var5 = androidx.compose.runtime.l.f6605a;
                    if (z3) {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    } else {
                        objU = androidx.compose.runtime.t.p(hVar);
                        i0Var2.t0(objU);
                    }
                    h1Var = (androidx.compose.runtime.h1) objU;
                    androidx.compose.ui.text.h hVar7 = (androidx.compose.ui.text.h) h1Var.getValue();
                    zG = i0Var2.g(h1Var);
                    objU2 = i0Var2.U();
                    if (zG) {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new n(0, h1Var);
                        i0Var2.t0(objU2);
                    }
                    int i211 = i15 << 6;
                    int i212 = i19;
                    i0Var = i0Var2;
                    map3 = mapC;
                    g(qVar, hVar7, function1, zB, map3, b1Var, i2, z, i3, i212, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i211) | (29360128 & i211) | (234881024 & i211) | (i211 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                    i19 = i212;
                    i0Var.s(false);
                }
                map2 = map3;
                i18 = i19;
                d0Var2 = d0Var3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                map2 = map;
                d0Var2 = d0Var;
                i18 = i10;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        t0.a(hVar, qVar, b1Var, function1, i2, z, i3, i18, map2, d0Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 805306368;
        i15 = i8;
        if ((i7 & 1024) != 0) {
            i16 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            if ((i6 & 8) == 0) {
                zI = i0Var2.g(null);
            } else {
                zI = i0Var2.i(null);
            }
            if (zI) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i6 | i17;
        } else {
            i16 = i6;
        }
        if ((i15 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (i0Var2.Z(i15 & 1, z2)) {
            if (i20 != 0) {
                i19 = 1;
            } else {
                i19 = i10;
            }
            if (i11 != 0) {
                mapC = kotlin.collections.p0.c();
            } else {
                mapC = map;
            }
            if (i13 != 0) {
                d0Var3 = null;
            } else {
                d0Var3 = d0Var;
            }
            x.c(i19, i3);
            androidx.activity.a.z(i0Var2.k(androidx.compose.foundation.text.selection.g0.f5158a));
            i0Var2.j0(1588759409);
            i0Var2.s(false);
            zB = f.b(hVar);
            boolean zF4 = kotlin.jvm.internal.m.F(hVar);
            hVar2 = (androidx.compose.ui.text.font.h) i0Var2.k(androidx.compose.ui.platform.i1.f8069k);
            if (zB) {
                i0Var2.j0(1590022070);
                if ((i15 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var6 = androidx.compose.runtime.l.f6605a;
                if (z3) {
                    objU = androidx.compose.runtime.t.p(hVar);
                    i0Var2.t0(objU);
                } else {
                    objU = androidx.compose.runtime.t.p(hVar);
                    i0Var2.t0(objU);
                }
                h1Var = (androidx.compose.runtime.h1) objU;
                androidx.compose.ui.text.h hVar8 = (androidx.compose.ui.text.h) h1Var.getValue();
                zG = i0Var2.g(h1Var);
                objU2 = i0Var2.U();
                if (zG) {
                    objU2 = new n(0, h1Var);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new n(0, h1Var);
                    i0Var2.t0(objU2);
                }
                int i213 = i15 << 6;
                int i214 = i19;
                i0Var = i0Var2;
                map3 = mapC;
                g(qVar, hVar8, function1, zB, map3, b1Var, i2, z, i3, i214, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i213) | (29360128 & i213) | (234881024 & i213) | (i213 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                i19 = i214;
                i0Var.s(false);
            } else {
                i0Var2.j0(1590022070);
                if ((i15 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var7 = androidx.compose.runtime.l.f6605a;
                if (z3) {
                    objU = androidx.compose.runtime.t.p(hVar);
                    i0Var2.t0(objU);
                } else {
                    objU = androidx.compose.runtime.t.p(hVar);
                    i0Var2.t0(objU);
                }
                h1Var = (androidx.compose.runtime.h1) objU;
                androidx.compose.ui.text.h hVar9 = (androidx.compose.ui.text.h) h1Var.getValue();
                zG = i0Var2.g(h1Var);
                objU2 = i0Var2.U();
                if (zG) {
                    objU2 = new n(0, h1Var);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new n(0, h1Var);
                    i0Var2.t0(objU2);
                }
                int i215 = i15 << 6;
                int i216 = i19;
                i0Var = i0Var2;
                map3 = mapC;
                g(qVar, hVar9, function1, zB, map3, b1Var, i2, z, i3, i216, hVar2, d0Var3, (Function1) objU2, i0Var, ((i15 >> 3) & 910) | ((i15 >> 12) & 57344) | ((i15 << 9) & 458752) | (3670016 & i215) | (29360128 & i215) | (234881024 & i215) | (i215 & 1879048192), ((i15 >> 21) & 896) | (57344 & (i16 << 12)));
                i19 = i216;
                i0Var.s(false);
            }
            map2 = map3;
            i18 = i19;
            d0Var2 = d0Var3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            map2 = map;
            d0Var2 = d0Var;
            i18 = i10;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i6);
                    t0.a(hVar, qVar, b1Var, function1, i2, z, i3, i18, map2, d0Var2, (androidx.compose.runtime.m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x014b  */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0152  */
    /* JADX WARN: Code duplicated, block: B:118:0x0154  */
    /* JADX WARN: Code duplicated, block: B:120:0x0157  */
    /* JADX WARN: Code duplicated, block: B:121:0x0159  */
    /* JADX WARN: Code duplicated, block: B:123:0x015c  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0162  */
    /* JADX WARN: Code duplicated, block: B:127:0x0167  */
    /* JADX WARN: Code duplicated, block: B:129:0x016b  */
    /* JADX WARN: Code duplicated, block: B:130:0x016d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0171  */
    /* JADX WARN: Code duplicated, block: B:133:0x0174  */
    /* JADX WARN: Code duplicated, block: B:136:0x0181  */
    /* JADX WARN: Code duplicated, block: B:138:0x019e  */
    /* JADX WARN: Code duplicated, block: B:149:0x01df  */
    /* JADX WARN: Code duplicated, block: B:151:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:152:0x0207  */
    /* JADX WARN: Code duplicated, block: B:155:0x0254  */
    /* JADX WARN: Code duplicated, block: B:156:0x0258  */
    /* JADX WARN: Code duplicated, block: B:158:0x0287  */
    /* JADX WARN: Code duplicated, block: B:160:0x028b  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public static final void b(String str, androidx.compose.ui.q qVar, final androidx.compose.ui.text.b1 b1Var, Function1 function1, int i2, boolean z, int i3, int i4, androidx.compose.ui.graphics.d0 d0Var, androidx.compose.runtime.m mVar, final int i5, final int i6) {
        int i7;
        androidx.compose.ui.q qVar2;
        int i8;
        Function1 function2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean zI;
        int i23;
        boolean z2;
        final String str2;
        final boolean z3;
        final int i24;
        final androidx.compose.ui.q qVar3;
        final Function1 function3;
        final int i25;
        final int i26;
        final androidx.compose.ui.graphics.d0 d0Var2;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.q qVar4;
        Function1 function4;
        int i27;
        boolean z4;
        int i28;
        int i29;
        androidx.compose.ui.graphics.d0 d0Var3;
        androidx.compose.ui.text.font.h hVar;
        Executor executor;
        boolean z5;
        boolean z6;
        androidx.compose.ui.q qVarQ;
        Function0 function0;
        int i30;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1040751001);
        if ((i5 & 6) == 0) {
            i7 = (i0Var.g(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i31 = i6 & 2;
        if (i31 == 0) {
            if ((i5 & 48) == 0) {
                qVar2 = qVar;
                i7 |= i0Var.g(qVar2) ? 32 : 16;
            }
            if ((i5 & 384) == 0) {
                if (i0Var.g(b1Var)) {
                    i30 = 256;
                } else {
                    i30 = 128;
                }
                i7 |= i30;
            }
            i8 = i6 & 8;
            if (i8 != 0) {
                if ((i5 & 3072) == 0) {
                    function2 = function1;
                    if (i0Var.i(function2)) {
                        i9 = Barcode.FORMAT_PDF417;
                    } else {
                        i9 = 1024;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 16;
                if (i10 != 0) {
                    if ((i5 & 24576) == 0) {
                        i11 = i2;
                        if (i0Var.e(i11)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i7 |= i12;
                    }
                    i13 = i6 & 32;
                    if (i13 != 0) {
                        if ((196608 & i5) == 0) {
                            if (i0Var.h(z)) {
                                i14 = 131072;
                            } else {
                                i14 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i7 |= i14;
                        }
                        i15 = i6 & 64;
                        if (i15 != 0) {
                            if ((1572864 & i5) == 0) {
                                if (i0Var.e(i3)) {
                                    i16 = 1048576;
                                } else {
                                    i16 = 524288;
                                }
                                i7 |= i16;
                            }
                            i17 = i7;
                            i18 = i6 & 128;
                            if (i18 != 0) {
                                i19 = i17 | 12582912;
                            } else if ((i5 & 12582912) == 0) {
                                if (i0Var.e(i4)) {
                                    i20 = 8388608;
                                } else {
                                    i20 = 4194304;
                                }
                                i19 = i17 | i20;
                            } else {
                                i19 = i17;
                            }
                            i21 = i6 & 256;
                            if (i21 != 0) {
                                if ((i5 & 100663296) == 0) {
                                    if (i0Var.i(d0Var)) {
                                        i22 = 67108864;
                                    } else {
                                        i22 = 33554432;
                                    }
                                    i19 |= i22;
                                }
                                if ((i6 & 512) != 0) {
                                    i19 |= 805306368;
                                } else if ((i5 & 805306368) == 0) {
                                    if ((i5 & 1073741824) == 0) {
                                        zI = i0Var.g(null);
                                    } else {
                                        zI = i0Var.i(null);
                                    }
                                    if (zI) {
                                        i23 = 536870912;
                                    } else {
                                        i23 = 268435456;
                                    }
                                    i19 |= i23;
                                }
                                if ((i19 & 306783379) != 306783378) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (i0Var.Z(i19 & 1, z2)) {
                                    if (i31 != 0) {
                                        qVar4 = androidx.compose.ui.n.b;
                                    } else {
                                        qVar4 = qVar2;
                                    }
                                    if (i8 != 0) {
                                        function4 = null;
                                    } else {
                                        function4 = function2;
                                    }
                                    if (i10 != 0) {
                                        i27 = 1;
                                    } else {
                                        i27 = i11;
                                    }
                                    if (i13 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z;
                                    }
                                    if (i15 != 0) {
                                        i28 = Integer.MAX_VALUE;
                                    } else {
                                        i28 = i3;
                                    }
                                    if (i18 != 0) {
                                        i29 = 1;
                                    } else {
                                        i29 = i4;
                                    }
                                    if (i21 != 0) {
                                        d0Var3 = null;
                                    } else {
                                        d0Var3 = d0Var;
                                    }
                                    x.c(i29, i28);
                                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                        defpackage.e.c();
                                        return;
                                    }
                                    i0Var.j0(356914239);
                                    i0Var.s(false);
                                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                    executor = (Executor) i0Var.k(s.f5033a);
                                    if (executor == null && s.b(str.length())) {
                                        i0Var.j0(1254298614);
                                        try {
                                            try {
                                                r rVar = new r(b1Var, (LayoutDirection) i0Var.k(androidx.compose.ui.platform.i1.n), str, (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h), hVar);
                                                hVar = hVar;
                                                executor.execute(rVar);
                                            } catch (RejectedExecutionException unused) {
                                                hVar = hVar;
                                            }
                                        } catch (RejectedExecutionException unused2) {
                                        }
                                        z5 = false;
                                        i0Var.s(false);
                                    } else {
                                        z5 = false;
                                        i0Var.j0(1255914055);
                                        i0Var.s(false);
                                    }
                                    if (function4 == null) {
                                        i0Var.j0(357875859);
                                        i0Var.s(z5);
                                        str2 = str;
                                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                        z6 = true;
                                    } else {
                                        str2 = str;
                                        i0Var.j0(357232113);
                                        z6 = true;
                                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                        i0Var.s(false);
                                    }
                                    int iHashCode = Long.hashCode(i0Var.T);
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarQ);
                                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                                    androidx.compose.ui.node.g.N0.getClass();
                                    function0 = androidx.compose.ui.node.f.b;
                                    i0Var.n0();
                                    if (i0Var.S) {
                                        i0Var.l(function0);
                                    } else {
                                        i0Var.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                    i0Var.s(z6);
                                    i24 = i29;
                                    qVar3 = qVar4;
                                    d0Var2 = d0Var3;
                                    i26 = i28;
                                    z3 = z4;
                                    i25 = i27;
                                    function3 = function4;
                                } else {
                                    str2 = str;
                                    i0Var.c0();
                                    z3 = z;
                                    i24 = i4;
                                    qVar3 = qVar2;
                                    function3 = function2;
                                    i25 = i11;
                                    i26 = i3;
                                    d0Var2 = d0Var;
                                }
                                y1VarW = i0Var.w();
                                if (y1VarW != null) {
                                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                            return Unit.f87273a;
                                        }
                                    };
                                }
                            }
                            i19 |= 100663296;
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode2 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i7 |= 1572864;
                        i17 = i7;
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i19 = i17 | 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (i0Var.e(i4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i19 = i17 | i20;
                        } else {
                            i19 = i17;
                        }
                        i21 = i6 & 256;
                        if (i21 != 0) {
                            if ((i5 & 100663296) == 0) {
                                if (i0Var.i(d0Var)) {
                                    i22 = 67108864;
                                } else {
                                    i22 = 33554432;
                                }
                                i19 |= i22;
                            }
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode3 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i19 |= 100663296;
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode4 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i7 |= 196608;
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i5) == 0) {
                            if (i0Var.e(i3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                        i17 = i7;
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i19 = i17 | 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (i0Var.e(i4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i19 = i17 | i20;
                        } else {
                            i19 = i17;
                        }
                        i21 = i6 & 256;
                        if (i21 != 0) {
                            if ((i5 & 100663296) == 0) {
                                if (i0Var.i(d0Var)) {
                                    i22 = 67108864;
                                } else {
                                    i22 = 33554432;
                                }
                                i19 |= i22;
                            }
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode5 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM5, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i19 |= 100663296;
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode6 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM6, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD6, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i7 |= 1572864;
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode7 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM7, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD7, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode8 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM8, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD8, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 24576;
                i11 = i2;
                i13 = i6 & 32;
                if (i13 != 0) {
                    if ((196608 & i5) == 0) {
                        if (i0Var.h(z)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i5) == 0) {
                            if (i0Var.e(i3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                        i17 = i7;
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i19 = i17 | 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (i0Var.e(i4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i19 = i17 | i20;
                        } else {
                            i19 = i17;
                        }
                        i21 = i6 & 256;
                        if (i21 != 0) {
                            if ((i5 & 100663296) == 0) {
                                if (i0Var.i(d0Var)) {
                                    i22 = 67108864;
                                } else {
                                    i22 = 33554432;
                                }
                                i19 |= i22;
                            }
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode9 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM9 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM9, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD9, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode9), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i19 |= 100663296;
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode10 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM10 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM10, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD10, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode10), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i7 |= 1572864;
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode11 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM11 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM11, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD11, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode12 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM12 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM12, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD12, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode12), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 196608;
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode13 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM13 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM13, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD13, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode13), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode14 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM14 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM14, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD14, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode14), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode15 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM15 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM15, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD15, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode15), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode16 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM16 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM16, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD16, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode16), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 3072;
            function2 = function1;
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i5 & 24576) == 0) {
                    i11 = i2;
                    if (i0Var.e(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 32;
                if (i13 != 0) {
                    if ((196608 & i5) == 0) {
                        if (i0Var.h(z)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i5) == 0) {
                            if (i0Var.e(i3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                        i17 = i7;
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i19 = i17 | 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (i0Var.e(i4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i19 = i17 | i20;
                        } else {
                            i19 = i17;
                        }
                        i21 = i6 & 256;
                        if (i21 != 0) {
                            if ((i5 & 100663296) == 0) {
                                if (i0Var.i(d0Var)) {
                                    i22 = 67108864;
                                } else {
                                    i22 = 33554432;
                                }
                                i19 |= i22;
                            }
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode17 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM17 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM17, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD17, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode17), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i19 |= 100663296;
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode18 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM18 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM18, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD18, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode18), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i7 |= 1572864;
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode19 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM19 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM19, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD19, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode19), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode110 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM110 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM110, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD110, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode110), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 196608;
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode111 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM111 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM111, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD111, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode112 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD112 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM112 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM112, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD112, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode112), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode113 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD113 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM113 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM113, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD113, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode113), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode114 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD114 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM114 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM114, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD114, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode114), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 24576;
            i11 = i2;
            i13 = i6 & 32;
            if (i13 != 0) {
                if ((196608 & i5) == 0) {
                    if (i0Var.h(z)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode115 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD115 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM115 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM115, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD115, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode115), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode116 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD116 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM116 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM116, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD116, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode116), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode117 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD117 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM117 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM117, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD117, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode117), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode118 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD118 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM118 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM118, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD118, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode118), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 196608;
            i15 = i6 & 64;
            if (i15 != 0) {
                if ((1572864 & i5) == 0) {
                    if (i0Var.e(i3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode119 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD119 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM119 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM119, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD119, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode119), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode1110 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD1110 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM1110 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM1110, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD1110, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1110), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i17 = i7;
            i18 = i6 & 128;
            if (i18 != 0) {
                i19 = i17 | 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var.e(i4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i19 = i17 | i20;
            } else {
                i19 = i17;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var.i(d0Var)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i19 |= i22;
                }
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode1111 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD1111 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM1111 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD1111, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 100663296;
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode1112 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1112 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM1112 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1112, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1112, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1112), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 48;
        qVar2 = qVar;
        if ((i5 & 384) == 0) {
            if (i0Var.g(b1Var)) {
                i30 = 256;
            } else {
                i30 = 128;
            }
            i7 |= i30;
        }
        i8 = i6 & 8;
        if (i8 != 0) {
            if ((i5 & 3072) == 0) {
                function2 = function1;
                if (i0Var.i(function2)) {
                    i9 = Barcode.FORMAT_PDF417;
                } else {
                    i9 = 1024;
                }
                i7 |= i9;
            }
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i5 & 24576) == 0) {
                    i11 = i2;
                    if (i0Var.e(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 32;
                if (i13 != 0) {
                    if ((196608 & i5) == 0) {
                        if (i0Var.h(z)) {
                            i14 = 131072;
                        } else {
                            i14 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i7 |= i14;
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i5) == 0) {
                            if (i0Var.e(i3)) {
                                i16 = 1048576;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                        i17 = i7;
                        i18 = i6 & 128;
                        if (i18 != 0) {
                            i19 = i17 | 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (i0Var.e(i4)) {
                                i20 = 8388608;
                            } else {
                                i20 = 4194304;
                            }
                            i19 = i17 | i20;
                        } else {
                            i19 = i17;
                        }
                        i21 = i6 & 256;
                        if (i21 != 0) {
                            if ((i5 & 100663296) == 0) {
                                if (i0Var.i(d0Var)) {
                                    i22 = 67108864;
                                } else {
                                    i22 = 33554432;
                                }
                                i19 |= i22;
                            }
                            if ((i6 & 512) != 0) {
                                i19 |= 805306368;
                            } else if ((i5 & 805306368) == 0) {
                                if ((i5 & 1073741824) == 0) {
                                    zI = i0Var.g(null);
                                } else {
                                    zI = i0Var.i(null);
                                }
                                if (zI) {
                                    i23 = 536870912;
                                } else {
                                    i23 = 268435456;
                                }
                                i19 |= i23;
                            }
                            if ((i19 & 306783379) != 306783378) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i0Var.Z(i19 & 1, z2)) {
                                if (i31 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                if (i8 != 0) {
                                    function4 = null;
                                } else {
                                    function4 = function2;
                                }
                                if (i10 != 0) {
                                    i27 = 1;
                                } else {
                                    i27 = i11;
                                }
                                if (i13 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z;
                                }
                                if (i15 != 0) {
                                    i28 = Integer.MAX_VALUE;
                                } else {
                                    i28 = i3;
                                }
                                if (i18 != 0) {
                                    i29 = 1;
                                } else {
                                    i29 = i4;
                                }
                                if (i21 != 0) {
                                    d0Var3 = null;
                                } else {
                                    d0Var3 = d0Var;
                                }
                                x.c(i29, i28);
                                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                    defpackage.e.c();
                                    return;
                                }
                                i0Var.j0(356914239);
                                i0Var.s(false);
                                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                                executor = (Executor) i0Var.k(s.f5033a);
                                if (executor == null) {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                } else {
                                    z5 = false;
                                    i0Var.j0(1255914055);
                                    i0Var.s(false);
                                }
                                if (function4 == null) {
                                    i0Var.j0(357875859);
                                    i0Var.s(z5);
                                    str2 = str;
                                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                    z6 = true;
                                } else {
                                    str2 = str;
                                    i0Var.j0(357232113);
                                    z6 = true;
                                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                    i0Var.s(false);
                                }
                                int iHashCode1113 = Long.hashCode(i0Var.T);
                                androidx.compose.ui.q qVarD1113 = androidx.compose.ui.j.d(i0Var, qVarQ);
                                androidx.compose.runtime.internal.k kVarM1113 = i0Var.m();
                                androidx.compose.ui.node.g.N0.getClass();
                                function0 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function0);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM1113, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD1113, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1113), androidx.compose.ui.node.f.f7800j);
                                i0Var.s(z6);
                                i24 = i29;
                                qVar3 = qVar4;
                                d0Var2 = d0Var3;
                                i26 = i28;
                                z3 = z4;
                                i25 = i27;
                                function3 = function4;
                            } else {
                                str2 = str;
                                i0Var.c0();
                                z3 = z;
                                i24 = i4;
                                qVar3 = qVar2;
                                function3 = function2;
                                i25 = i11;
                                i26 = i3;
                                d0Var2 = d0Var;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                        return Unit.f87273a;
                                    }
                                };
                            }
                        }
                        i19 |= 100663296;
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode1114 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD1114 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM1114 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM1114, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD1114, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1114), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i7 |= 1572864;
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode1115 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD1115 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM1115 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM1115, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD1115, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1115), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode1116 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD1116 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM1116 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM1116, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD1116, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1116), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 196608;
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode1117 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD1117 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM1117 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM1117, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD1117, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1117), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode1118 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD1118 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM1118 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM1118, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD1118, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1118), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode1119 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD1119 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM1119 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM1119, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD1119, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1119), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode11110 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD11110 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM11110 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM11110, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD11110, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11110), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 24576;
            i11 = i2;
            i13 = i6 & 32;
            if (i13 != 0) {
                if ((196608 & i5) == 0) {
                    if (i0Var.h(z)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode11111 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD11111 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM11111 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM11111, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD11111, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11111), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode11112 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD11112 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM11112 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM11112, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD11112, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11112), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode11113 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD11113 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM11113 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM11113, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD11113, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11113), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode11114 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD11114 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM11114 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM11114, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD11114, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11114), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 196608;
            i15 = i6 & 64;
            if (i15 != 0) {
                if ((1572864 & i5) == 0) {
                    if (i0Var.e(i3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode11115 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD11115 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM11115 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM11115, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD11115, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11115), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode11116 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD11116 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM11116 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM11116, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD11116, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11116), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i17 = i7;
            i18 = i6 & 128;
            if (i18 != 0) {
                i19 = i17 | 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var.e(i4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i19 = i17 | i20;
            } else {
                i19 = i17;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var.i(d0Var)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i19 |= i22;
                }
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode11117 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD11117 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM11117 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM11117, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD11117, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11117), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 100663296;
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode11118 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD11118 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM11118 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM11118, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD11118, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11118), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 3072;
        function2 = function1;
        i10 = i6 & 16;
        if (i10 != 0) {
            if ((i5 & 24576) == 0) {
                i11 = i2;
                if (i0Var.e(i11)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i7 |= i12;
            }
            i13 = i6 & 32;
            if (i13 != 0) {
                if ((196608 & i5) == 0) {
                    if (i0Var.h(z)) {
                        i14 = 131072;
                    } else {
                        i14 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i7 |= i14;
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    if ((1572864 & i5) == 0) {
                        if (i0Var.e(i3)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                    i17 = i7;
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i19 = i17 | 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (i0Var.e(i4)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i19 = i17 | i20;
                    } else {
                        i19 = i17;
                    }
                    i21 = i6 & 256;
                    if (i21 != 0) {
                        if ((i5 & 100663296) == 0) {
                            if (i0Var.i(d0Var)) {
                                i22 = 67108864;
                            } else {
                                i22 = 33554432;
                            }
                            i19 |= i22;
                        }
                        if ((i6 & 512) != 0) {
                            i19 |= 805306368;
                        } else if ((i5 & 805306368) == 0) {
                            if ((i5 & 1073741824) == 0) {
                                zI = i0Var.g(null);
                            } else {
                                zI = i0Var.i(null);
                            }
                            if (zI) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i19 |= i23;
                        }
                        if ((i19 & 306783379) != 306783378) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i0Var.Z(i19 & 1, z2)) {
                            if (i31 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            } else {
                                function4 = function2;
                            }
                            if (i10 != 0) {
                                i27 = 1;
                            } else {
                                i27 = i11;
                            }
                            if (i13 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i15 != 0) {
                                i28 = Integer.MAX_VALUE;
                            } else {
                                i28 = i3;
                            }
                            if (i18 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i4;
                            }
                            if (i21 != 0) {
                                d0Var3 = null;
                            } else {
                                d0Var3 = d0Var;
                            }
                            x.c(i29, i28);
                            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                                defpackage.e.c();
                                return;
                            }
                            i0Var.j0(356914239);
                            i0Var.s(false);
                            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                            executor = (Executor) i0Var.k(s.f5033a);
                            if (executor == null) {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            } else {
                                z5 = false;
                                i0Var.j0(1255914055);
                                i0Var.s(false);
                            }
                            if (function4 == null) {
                                i0Var.j0(357875859);
                                i0Var.s(z5);
                                str2 = str;
                                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                                z6 = true;
                            } else {
                                str2 = str;
                                i0Var.j0(357232113);
                                z6 = true;
                                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                                i0Var.s(false);
                            }
                            int iHashCode11119 = Long.hashCode(i0Var.T);
                            androidx.compose.ui.q qVarD11119 = androidx.compose.ui.j.d(i0Var, qVarQ);
                            androidx.compose.runtime.internal.k kVarM11119 = i0Var.m();
                            androidx.compose.ui.node.g.N0.getClass();
                            function0 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var, kVarM11119, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var, qVarD11119, androidx.compose.ui.node.f.f7794d);
                            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode11119), androidx.compose.ui.node.f.f7800j);
                            i0Var.s(z6);
                            i24 = i29;
                            qVar3 = qVar4;
                            d0Var2 = d0Var3;
                            i26 = i28;
                            z3 = z4;
                            i25 = i27;
                            function3 = function4;
                        } else {
                            str2 = str;
                            i0Var.c0();
                            z3 = z;
                            i24 = i4;
                            qVar3 = qVar2;
                            function3 = function2;
                            i25 = i11;
                            i26 = i3;
                            d0Var2 = d0Var;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i19 |= 100663296;
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode111110 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD111110 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM111110 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM111110, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD111110, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111110), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode111111 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD111111 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM111111 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM111111, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD111111, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111111), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode111112 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD111112 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM111112 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM111112, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD111112, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111112), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 196608;
            i15 = i6 & 64;
            if (i15 != 0) {
                if ((1572864 & i5) == 0) {
                    if (i0Var.e(i3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode111113 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD111113 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM111113 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM111113, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD111113, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111113), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode111114 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD111114 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM111114 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM111114, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD111114, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111114), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i17 = i7;
            i18 = i6 & 128;
            if (i18 != 0) {
                i19 = i17 | 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var.e(i4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i19 = i17 | i20;
            } else {
                i19 = i17;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var.i(d0Var)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i19 |= i22;
                }
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode111115 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD111115 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM111115 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM111115, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD111115, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111115), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 100663296;
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode111116 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD111116 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM111116 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM111116, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD111116, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111116), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 24576;
        i11 = i2;
        i13 = i6 & 32;
        if (i13 != 0) {
            if ((196608 & i5) == 0) {
                if (i0Var.h(z)) {
                    i14 = 131072;
                } else {
                    i14 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i7 |= i14;
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                if ((1572864 & i5) == 0) {
                    if (i0Var.e(i3)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
                i17 = i7;
                i18 = i6 & 128;
                if (i18 != 0) {
                    i19 = i17 | 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (i0Var.e(i4)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i19 = i17 | i20;
                } else {
                    i19 = i17;
                }
                i21 = i6 & 256;
                if (i21 != 0) {
                    if ((i5 & 100663296) == 0) {
                        if (i0Var.i(d0Var)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i19 |= i22;
                    }
                    if ((i6 & 512) != 0) {
                        i19 |= 805306368;
                    } else if ((i5 & 805306368) == 0) {
                        if ((i5 & 1073741824) == 0) {
                            zI = i0Var.g(null);
                        } else {
                            zI = i0Var.i(null);
                        }
                        if (zI) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i19 |= i23;
                    }
                    if ((i19 & 306783379) != 306783378) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i0Var.Z(i19 & 1, z2)) {
                        if (i31 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i10 != 0) {
                            i27 = 1;
                        } else {
                            i27 = i11;
                        }
                        if (i13 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i28 = Integer.MAX_VALUE;
                        } else {
                            i28 = i3;
                        }
                        if (i18 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i4;
                        }
                        if (i21 != 0) {
                            d0Var3 = null;
                        } else {
                            d0Var3 = d0Var;
                        }
                        x.c(i29, i28);
                        if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                            defpackage.e.c();
                            return;
                        }
                        i0Var.j0(356914239);
                        i0Var.s(false);
                        hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                        executor = (Executor) i0Var.k(s.f5033a);
                        if (executor == null) {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        } else {
                            z5 = false;
                            i0Var.j0(1255914055);
                            i0Var.s(false);
                        }
                        if (function4 == null) {
                            i0Var.j0(357875859);
                            i0Var.s(z5);
                            str2 = str;
                            qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                            z6 = true;
                        } else {
                            str2 = str;
                            i0Var.j0(357232113);
                            z6 = true;
                            qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                            i0Var.s(false);
                        }
                        int iHashCode111117 = Long.hashCode(i0Var.T);
                        androidx.compose.ui.q qVarD111117 = androidx.compose.ui.j.d(i0Var, qVarQ);
                        androidx.compose.runtime.internal.k kVarM111117 = i0Var.m();
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM111117, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var, qVarD111117, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111117), androidx.compose.ui.node.f.f7800j);
                        i0Var.s(z6);
                        i24 = i29;
                        qVar3 = qVar4;
                        d0Var2 = d0Var3;
                        i26 = i28;
                        z3 = z4;
                        i25 = i27;
                        function3 = function4;
                    } else {
                        str2 = str;
                        i0Var.c0();
                        z3 = z;
                        i24 = i4;
                        qVar3 = qVar2;
                        function3 = function2;
                        i25 = i11;
                        i26 = i3;
                        d0Var2 = d0Var;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i19 |= 100663296;
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode111118 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD111118 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM111118 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM111118, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD111118, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111118), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i17 = i7;
            i18 = i6 & 128;
            if (i18 != 0) {
                i19 = i17 | 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var.e(i4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i19 = i17 | i20;
            } else {
                i19 = i17;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var.i(d0Var)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i19 |= i22;
                }
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode111119 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD111119 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM111119 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM111119, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD111119, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode111119), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 100663296;
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode1111110 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1111110 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM1111110 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1111110, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1111110, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111110), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 196608;
        i15 = i6 & 64;
        if (i15 != 0) {
            if ((1572864 & i5) == 0) {
                if (i0Var.e(i3)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i7 |= i16;
            }
            i17 = i7;
            i18 = i6 & 128;
            if (i18 != 0) {
                i19 = i17 | 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (i0Var.e(i4)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i19 = i17 | i20;
            } else {
                i19 = i17;
            }
            i21 = i6 & 256;
            if (i21 != 0) {
                if ((i5 & 100663296) == 0) {
                    if (i0Var.i(d0Var)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i19 |= i22;
                }
                if ((i6 & 512) != 0) {
                    i19 |= 805306368;
                } else if ((i5 & 805306368) == 0) {
                    if ((i5 & 1073741824) == 0) {
                        zI = i0Var.g(null);
                    } else {
                        zI = i0Var.i(null);
                    }
                    if (zI) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i19 |= i23;
                }
                if ((i19 & 306783379) != 306783378) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i19 & 1, z2)) {
                    if (i31 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i10 != 0) {
                        i27 = 1;
                    } else {
                        i27 = i11;
                    }
                    if (i13 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i28 = Integer.MAX_VALUE;
                    } else {
                        i28 = i3;
                    }
                    if (i18 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i4;
                    }
                    if (i21 != 0) {
                        d0Var3 = null;
                    } else {
                        d0Var3 = d0Var;
                    }
                    x.c(i29, i28);
                    if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                        defpackage.e.c();
                        return;
                    }
                    i0Var.j0(356914239);
                    i0Var.s(false);
                    hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                    executor = (Executor) i0Var.k(s.f5033a);
                    if (executor == null) {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    } else {
                        z5 = false;
                        i0Var.j0(1255914055);
                        i0Var.s(false);
                    }
                    if (function4 == null) {
                        i0Var.j0(357875859);
                        i0Var.s(z5);
                        str2 = str;
                        qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                        z6 = true;
                    } else {
                        str2 = str;
                        i0Var.j0(357232113);
                        z6 = true;
                        qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                        i0Var.s(false);
                    }
                    int iHashCode1111111 = Long.hashCode(i0Var.T);
                    androidx.compose.ui.q qVarD1111111 = androidx.compose.ui.j.d(i0Var, qVarQ);
                    androidx.compose.runtime.internal.k kVarM1111111 = i0Var.m();
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM1111111, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD1111111, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111111), androidx.compose.ui.node.f.f7800j);
                    i0Var.s(z6);
                    i24 = i29;
                    qVar3 = qVar4;
                    d0Var2 = d0Var3;
                    i26 = i28;
                    z3 = z4;
                    i25 = i27;
                    function3 = function4;
                } else {
                    str2 = str;
                    i0Var.c0();
                    z3 = z;
                    i24 = i4;
                    qVar3 = qVar2;
                    function3 = function2;
                    i25 = i11;
                    i26 = i3;
                    d0Var2 = d0Var;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i19 |= 100663296;
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode1111112 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1111112 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM1111112 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1111112, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1111112, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111112), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 1572864;
        i17 = i7;
        i18 = i6 & 128;
        if (i18 != 0) {
            i19 = i17 | 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (i0Var.e(i4)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i19 = i17 | i20;
        } else {
            i19 = i17;
        }
        i21 = i6 & 256;
        if (i21 != 0) {
            if ((i5 & 100663296) == 0) {
                if (i0Var.i(d0Var)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i19 |= i22;
            }
            if ((i6 & 512) != 0) {
                i19 |= 805306368;
            } else if ((i5 & 805306368) == 0) {
                if ((i5 & 1073741824) == 0) {
                    zI = i0Var.g(null);
                } else {
                    zI = i0Var.i(null);
                }
                if (zI) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i19 |= i23;
            }
            if ((i19 & 306783379) != 306783378) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i19 & 1, z2)) {
                if (i31 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i10 != 0) {
                    i27 = 1;
                } else {
                    i27 = i11;
                }
                if (i13 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    i28 = i3;
                }
                if (i18 != 0) {
                    i29 = 1;
                } else {
                    i29 = i4;
                }
                if (i21 != 0) {
                    d0Var3 = null;
                } else {
                    d0Var3 = d0Var;
                }
                x.c(i29, i28);
                if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                    defpackage.e.c();
                    return;
                }
                i0Var.j0(356914239);
                i0Var.s(false);
                hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
                executor = (Executor) i0Var.k(s.f5033a);
                if (executor == null) {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                } else {
                    z5 = false;
                    i0Var.j0(1255914055);
                    i0Var.s(false);
                }
                if (function4 == null) {
                    i0Var.j0(357875859);
                    i0Var.s(z5);
                    str2 = str;
                    qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                    z6 = true;
                } else {
                    str2 = str;
                    i0Var.j0(357232113);
                    z6 = true;
                    qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                    i0Var.s(false);
                }
                int iHashCode1111113 = Long.hashCode(i0Var.T);
                androidx.compose.ui.q qVarD1111113 = androidx.compose.ui.j.d(i0Var, qVarQ);
                androidx.compose.runtime.internal.k kVarM1111113 = i0Var.m();
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM1111113, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD1111113, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111113), androidx.compose.ui.node.f.f7800j);
                i0Var.s(z6);
                i24 = i29;
                qVar3 = qVar4;
                d0Var2 = d0Var3;
                i26 = i28;
                z3 = z4;
                i25 = i27;
                function3 = function4;
            } else {
                str2 = str;
                i0Var.c0();
                z3 = z;
                i24 = i4;
                qVar3 = qVar2;
                function3 = function2;
                i25 = i11;
                i26 = i3;
                d0Var2 = d0Var;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i19 |= 100663296;
        if ((i6 & 512) != 0) {
            i19 |= 805306368;
        } else if ((i5 & 805306368) == 0) {
            if ((i5 & 1073741824) == 0) {
                zI = i0Var.g(null);
            } else {
                zI = i0Var.i(null);
            }
            if (zI) {
                i23 = 536870912;
            } else {
                i23 = 268435456;
            }
            i19 |= i23;
        }
        if ((i19 & 306783379) != 306783378) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i19 & 1, z2)) {
            if (i31 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i8 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i10 != 0) {
                i27 = 1;
            } else {
                i27 = i11;
            }
            if (i13 != 0) {
                z4 = true;
            } else {
                z4 = z;
            }
            if (i15 != 0) {
                i28 = Integer.MAX_VALUE;
            } else {
                i28 = i3;
            }
            if (i18 != 0) {
                i29 = 1;
            } else {
                i29 = i4;
            }
            if (i21 != 0) {
                d0Var3 = null;
            } else {
                d0Var3 = d0Var;
            }
            x.c(i29, i28);
            if (i0Var.k(androidx.compose.foundation.text.selection.g0.f5158a) == null) {
                defpackage.e.c();
                return;
            }
            i0Var.j0(356914239);
            i0Var.s(false);
            hVar = (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k);
            executor = (Executor) i0Var.k(s.f5033a);
            if (executor == null) {
                z5 = false;
                i0Var.j0(1255914055);
                i0Var.s(false);
            } else {
                z5 = false;
                i0Var.j0(1255914055);
                i0Var.s(false);
            }
            if (function4 == null) {
                i0Var.j0(357875859);
                i0Var.s(z5);
                str2 = str;
                qVarQ = qVar4.then(new androidx.compose.foundation.text.modifiers.j(str2, b1Var, hVar, i27, z4, i28, i29, d0Var3));
                z6 = true;
            } else {
                str2 = str;
                i0Var.j0(357232113);
                z6 = true;
                qVarQ = q(qVar4, new androidx.compose.ui.text.h(str2), b1Var, function4, i27, z4, i28, i29, (androidx.compose.ui.text.font.h) i0Var.k(androidx.compose.ui.platform.i1.f8069k), null, null, d0Var3, null);
                i0Var.s(false);
            }
            int iHashCode1111114 = Long.hashCode(i0Var.T);
            androidx.compose.ui.q qVarD1111114 = androidx.compose.ui.j.d(i0Var, qVarQ);
            androidx.compose.runtime.internal.k kVarM1111114 = i0Var.m();
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, w0.f5262a, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM1111114, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD1111114, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode1111114), androidx.compose.ui.node.f.f7800j);
            i0Var.s(z6);
            i24 = i29;
            qVar3 = qVar4;
            d0Var2 = d0Var3;
            i26 = i28;
            z3 = z4;
            i25 = i27;
            function3 = function4;
        } else {
            str2 = str;
            i0Var.c0();
            z3 = z;
            i24 = i4;
            qVar3 = qVar2;
            function3 = function2;
            i25 = i11;
            i26 = i3;
            d0Var2 = d0Var;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t0.b(str2, qVar3, b1Var, function3, i25, z3, i26, i24, d0Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), i6);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1533506138);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(p0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(-885604480);
            com.facebook.appevents.internal.e.d(p0Var.i(), fVar, i0Var, i3 & 112);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(p0Var, fVar, i2, i4);
        }
    }

    public static final void d(androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2080741862);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(p0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            c(p0Var, fVar, i0Var, i3 & 126);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(p0Var, fVar, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:207:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:210:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:212:0x0403  */
    /* JADX WARN: Code duplicated, block: B:214:0x040f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0421  */
    /* JADX WARN: Code duplicated, block: B:218:0x0426  */
    /* JADX WARN: Code duplicated, block: B:219:0x0431  */
    /* JADX WARN: Code duplicated, block: B:221:0x043b  */
    /* JADX WARN: Code duplicated, block: B:224:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x0456  */
    /* JADX WARN: Code duplicated, block: B:231:0x046c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0475  */
    /* JADX WARN: Code duplicated, block: B:235:0x0480  */
    /* JADX WARN: Code duplicated, block: B:238:0x048d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0491  */
    /* JADX WARN: Code duplicated, block: B:243:0x049d  */
    /* JADX WARN: Code duplicated, block: B:246:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:249:0x04be  */
    /* JADX WARN: Code duplicated, block: B:252:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:255:0x0548  */
    /* JADX WARN: Code duplicated, block: B:256:0x054e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0574 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x0576  */
    /* JADX WARN: Code duplicated, block: B:263:0x059e  */
    /* JADX WARN: Code duplicated, block: B:264:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:267:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:268:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:271:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:272:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:275:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:279:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:282:0x05e1 A[PHI: r19
  0x05e1: PHI (r19v18 boolean) = (r19v11 boolean), (r19v20 boolean) binds: [B:281:0x05df, B:278:0x05d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:283:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:286:0x0604 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x062b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0673 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x0677  */
    /* JADX WARN: Code duplicated, block: B:297:0x069a  */
    /* JADX WARN: Code duplicated, block: B:301:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:303:0x06aa A[PHI: r25
  0x06aa: PHI (r25v9 androidx.compose.ui.q) = (r25v4 androidx.compose.ui.q), (r25v11 androidx.compose.ui.q) binds: [B:302:0x06a8, B:300:0x06a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:307:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:309:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:310:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:311:0x06c6 A[PHI: r53
  0x06c6: PHI (r53v2 androidx.compose.runtime.w0) = (r2v4 androidx.compose.runtime.w0), (r53v3 androidx.compose.runtime.w0) binds: [B:306:0x06b3, B:309:0x06b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:314:0x070f  */
    /* JADX WARN: Code duplicated, block: B:315:0x071a  */
    /* JADX WARN: Code duplicated, block: B:318:0x0746  */
    /* JADX WARN: Code duplicated, block: B:319:0x0748  */
    /* JADX WARN: Code duplicated, block: B:322:0x075b  */
    /* JADX WARN: Code duplicated, block: B:323:0x075d  */
    /* JADX WARN: Code duplicated, block: B:326:0x076a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:329:0x0772  */
    /* JADX WARN: Code duplicated, block: B:332:0x07ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:341:0x07de  */
    /* JADX WARN: Code duplicated, block: B:343:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:344:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:347:0x07fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:348:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:351:0x0819  */
    /* JADX WARN: Code duplicated, block: B:352:0x081b  */
    /* JADX WARN: Code duplicated, block: B:355:0x0821  */
    /* JADX WARN: Code duplicated, block: B:357:0x0827  */
    /* JADX WARN: Code duplicated, block: B:363:0x0835 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:364:0x0837  */
    /* JADX WARN: Code duplicated, block: B:367:0x084b  */
    /* JADX WARN: Code duplicated, block: B:368:0x084d  */
    /* JADX WARN: Code duplicated, block: B:372:0x086a  */
    /* JADX WARN: Code duplicated, block: B:374:0x086e  */
    /* JADX WARN: Code duplicated, block: B:378:0x088c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:379:0x088e  */
    /* JADX WARN: Code duplicated, block: B:382:0x08be  */
    /* JADX WARN: Code duplicated, block: B:385:0x08d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:386:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:389:0x0945  */
    /* JADX WARN: Code duplicated, block: B:397:0x0968  */
    /* JADX WARN: Code duplicated, block: B:402:0x097c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(final androidx.compose.ui.text.input.y yVar, final Function1 function1, final androidx.compose.ui.q qVar, final androidx.compose.ui.text.b1 b1Var, final androidx.compose.ui.graphics.a aVar, final Function1 function2, final androidx.compose.foundation.interaction.l lVar, final androidx.compose.ui.graphics.w wVar, final boolean z, final int i2, final int i3, final androidx.compose.ui.text.input.j jVar, final g1 g1Var, final boolean z2, final boolean z3, final kotlin.jvm.functions.c cVar, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        int i6;
        int i7;
        androidx.compose.runtime.i0 i0Var;
        Object i1Var;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.text.b1 b1Var2;
        androidx.compose.ui.text.h hVar;
        boolean z4;
        androidx.compose.ui.unit.d dVar;
        androidx.compose.ui.focus.j jVar2;
        androidx.compose.ui.unit.d dVar2;
        androidx.work.impl.model.c cVar2;
        androidx.compose.ui.text.input.f0 f0Var;
        androidx.compose.ui.text.a1 a1Var;
        String str;
        androidx.compose.ui.text.h hVar2;
        boolean z5;
        boolean z6;
        i1 i1Var2;
        long j2;
        androidx.compose.ui.text.input.y yVarA;
        androidx.compose.ui.text.input.y yVar2;
        Object objU;
        androidx.compose.runtime.i0 i0Var3;
        final s2 s2Var;
        long jCurrentTimeMillis;
        Object objU2;
        final kotlinx.coroutines.d0 d0Var;
        Object objU3;
        final androidx.compose.foundation.relocation.c cVar3;
        Object objU4;
        final androidx.compose.foundation.text.selection.p0 p0Var;
        i1 i1Var3;
        SelectedTextType selectedTextType;
        androidx.compose.ui.text.intl.b bVar;
        Context context;
        CoroutineContext coroutineContext;
        boolean zG;
        Object objU5;
        androidx.compose.foundation.text.selection.m mVar2;
        boolean z7;
        int i8;
        boolean z8;
        boolean z9;
        final androidx.compose.ui.text.input.z zVar;
        boolean z10;
        boolean z11;
        int i9;
        boolean z12;
        boolean z13;
        boolean zI;
        Object objU6;
        int i10;
        androidx.compose.runtime.i0 i0Var4;
        final i1 i1Var4;
        final androidx.compose.ui.text.input.j jVar3;
        boolean z14;
        androidx.compose.foundation.text.selection.p0 p0Var2;
        androidx.compose.ui.text.input.r rVar;
        androidx.compose.foundation.relocation.c cVar4;
        androidx.compose.ui.text.input.y yVar3;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVarM;
        boolean z15;
        androidx.compose.runtime.h1 h1VarW;
        androidx.compose.ui.q qVar2;
        boolean z16;
        boolean z17;
        Object objU7;
        Object coreTextFieldKt$CoreTextField$5$1;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.ui.q qVarA;
        Function1 function3;
        final androidx.compose.ui.text.input.r rVar2;
        final androidx.compose.ui.text.input.z zVar2;
        final androidx.compose.foundation.text.selection.p0 p0Var3;
        int i11;
        boolean z18;
        boolean z19;
        boolean zI2;
        Object objU8;
        final i1 i1Var5;
        final androidx.compose.foundation.text.selection.p0 p0Var4;
        boolean z20;
        androidx.compose.ui.q qVarA2;
        boolean zI3;
        Object objU9;
        boolean z21;
        boolean z22;
        Object objU10;
        final boolean z23;
        int i12;
        boolean z24;
        boolean zH;
        Object objU11;
        Object b1Var3;
        long j3;
        boolean zI4;
        Object objU12;
        int i13;
        androidx.compose.ui.q qVarA3;
        Long l2;
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        i0Var5.l0(31062401);
        if ((i4 & 6) == 0) {
            i6 = i4 | (i0Var5.g(yVar) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var5.i(function1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var5.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var5.g(b1Var) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var5.g(aVar) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= i0Var5.i(function2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= i0Var5.g(lVar) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= i0Var5.g(wVar) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= i0Var5.h(z) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= i0Var5.e(i2) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (i0Var5.e(i3) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= i0Var5.g(jVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= i0Var5.g(g1Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= i0Var5.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= i0Var5.h(z3) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= i0Var5.i(cVar) ? 131072 : 65536;
        }
        int i14 = i7 | 1572864;
        if (i0Var5.Z(i6 & 1, ((i6 & 306783379) == 306783378 && (599187 & i14) == 599186) ? false : true)) {
            i0Var5.e0();
            if ((i4 & 1) != 0 && !i0Var5.F()) {
                i0Var5.c0();
            }
            i0Var5.t();
            Object objU13 = i0Var5.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU13 == w0Var2) {
                objU13 = defpackage.w.d(i0Var5);
            }
            androidx.compose.ui.focus.r rVar3 = (androidx.compose.ui.focus.r) objU13;
            Object objU14 = i0Var5.U();
            if (objU14 == w0Var2) {
                Function1 function4 = androidx.compose.foundation.text.input.internal.s.f4825a;
                objU14 = new androidx.compose.foundation.text.input.internal.b();
                i0Var5.t0(objU14);
            }
            androidx.compose.foundation.text.input.internal.b bVar2 = (androidx.compose.foundation.text.input.internal.b) objU14;
            Object objU15 = i0Var5.U();
            if (objU15 == w0Var2) {
                objU15 = new androidx.compose.ui.text.input.z(bVar2);
                i0Var5.t0(objU15);
            }
            androidx.compose.ui.text.input.z zVar3 = (androidx.compose.ui.text.input.z) objU15;
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var5.k(androidx.compose.ui.platform.i1.f8066h);
            androidx.compose.ui.text.font.h hVar3 = (androidx.compose.ui.text.font.h) i0Var5.k(androidx.compose.ui.platform.i1.f8069k);
            long j4 = ((androidx.compose.foundation.text.selection.c1) i0Var5.k(androidx.compose.foundation.text.selection.d1.f5144a)).b;
            androidx.compose.ui.focus.j jVar4 = (androidx.compose.ui.focus.j) i0Var5.k(androidx.compose.ui.platform.i1.f8067i);
            final v2 v2Var = (v2) i0Var5.k(androidx.compose.ui.platform.i1.u);
            androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var5.k(androidx.compose.ui.platform.i1.q);
            Orientation orientation = (i2 == 1 && !z && jVar.f8515a) ? Orientation.Horizontal : Orientation.Vertical;
            i0Var5.j0(-213744626);
            Object[] objArr = {orientation};
            androidx.work.impl.model.e eVar = i2.f4768g;
            boolean zE = i0Var5.e(orientation.ordinal());
            Object objU16 = i0Var5.U();
            if (zE || objU16 == w0Var2) {
                objU16 = new androidx.compose.foundation.relocation.b(orientation, 1);
                i0Var5.t0(objU16);
            }
            i2 i2Var = (i2) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU16, i0Var5, 0);
            i0Var5.s(false);
            if (((Orientation) ((w2) i2Var.f4773f).getValue()) != orientation) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(orientation == Orientation.Vertical ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i15 = i6 & 14;
            boolean z25 = (i15 == 4) | ((i6 & 57344) == 16384);
            Object objU17 = i0Var5.U();
            if (z25 || objU17 == w0Var2) {
                androidx.compose.ui.text.input.g0 g0VarA = x.a(aVar, yVar.f8540a);
                androidx.compose.ui.text.input.r rVar4 = g0VarA.b;
                androidx.compose.ui.text.a1 a1Var2 = yVar.f8541c;
                if (a1Var2 != null) {
                    long j5 = a1Var2.f8309a;
                    int i16 = androidx.compose.ui.text.a1.f8308c;
                    int iB = rVar4.b((int) (j5 >> 32));
                    int iB2 = rVar4.b((int) (j5 & 4294967295L));
                    int iMin = Math.min(iB, iB2);
                    int iMax = Math.max(iB, iB2);
                    androidx.compose.ui.text.d dVar4 = new androidx.compose.ui.text.d(g0VarA.f8511a);
                    dVar4.a(new androidx.compose.ui.text.s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439), iMin, iMax);
                    objU17 = new androidx.compose.ui.text.input.g0(dVar4.j(), rVar4);
                } else {
                    objU17 = g0VarA;
                }
                i0Var5.t0(objU17);
            } else {
                rVar3 = rVar3;
                i2Var = i2Var;
            }
            androidx.compose.ui.text.input.g0 g0Var = (androidx.compose.ui.text.input.g0) objU17;
            androidx.compose.ui.text.h hVar4 = g0Var.f8511a;
            final androidx.compose.ui.text.input.r rVar5 = g0Var.b;
            androidx.compose.runtime.y1 y1VarE = i0Var5.E();
            if (y1VarE == null) {
                defpackage.e.f("no recompose scope found");
                return;
            }
            y1VarE.b |= 1;
            boolean zG2 = i0Var5.g(f2Var);
            Object objU18 = i0Var5.U();
            if (zG2 || objU18 == w0Var2) {
                i0Var2 = i0Var5;
                b1Var2 = b1Var;
                hVar = hVar4;
                z4 = z;
                dVar = dVar3;
                i1Var = new i1(new p1(hVar4, b1Var2, z, dVar3, hVar3, EmptyList.f87280a), y1VarE, f2Var);
                i0Var2.t0(i1Var);
            } else {
                z4 = z;
                i1Var = objU18;
                b1Var2 = b1Var;
                hVar = hVar4;
                i0Var2 = i0Var5;
                dVar = dVar3;
            }
            i1 i1Var6 = (i1) i1Var;
            androidx.compose.ui.text.h hVar5 = yVar.f8540a;
            androidx.compose.runtime.i0 i0Var6 = i0Var2;
            long j6 = yVar.b;
            i1Var6.u = function1;
            i1Var6.z = j4;
            f1 f1Var = i1Var6.r;
            f1Var.b = g1Var;
            f1Var.f4710c = jVar4;
            i1Var6.f4764j = hVar5;
            p1 p1Var = i1Var6.f4756a;
            EmptyList emptyList = EmptyList.f87280a;
            if (Intrinsics.e(p1Var.f5006a, hVar) && Intrinsics.e(p1Var.b, b1Var2) && p1Var.f5009e == z4) {
                jVar2 = jVar4;
                if (p1Var.f5010f == 1 && p1Var.f5007c == Integer.MAX_VALUE && p1Var.f5008d == 1 && Intrinsics.e(p1Var.f5011g, dVar) && Intrinsics.e(p1Var.f5013i, emptyList) && p1Var.f5012h == hVar3) {
                    dVar2 = dVar;
                }
                if (i1Var6.f4756a != p1Var) {
                    i1Var6.p = true;
                }
                i1Var6.f4756a = p1Var;
                cVar2 = i1Var6.f4758d;
                f0Var = i1Var6.f4759e;
                cVar2.getClass();
                a1Var = yVar.f8541c;
                boolean zE2 = Intrinsics.e(a1Var, ((androidx.compose.ui.text.input.g) cVar2.b).c());
                str = ((androidx.compose.ui.text.input.y) cVar2.f12620a).f8540a.b;
                hVar2 = yVar.f8540a;
                if (Intrinsics.e(str, hVar2.b)) {
                    if (androidx.compose.ui.text.a1.b(((androidx.compose.ui.text.input.y) cVar2.f12620a).b, j6)) {
                        z5 = false;
                    } else {
                        ((androidx.compose.ui.text.input.g) cVar2.b).f(androidx.compose.ui.text.a1.f(j6), androidx.compose.ui.text.a1.e(j6));
                        z6 = true;
                        z5 = false;
                    }
                    if (a1Var == null) {
                        androidx.compose.ui.text.input.g gVar = (androidx.compose.ui.text.input.g) cVar2.b;
                        gVar.f8509d = -1;
                        gVar.f8510e = -1;
                        i1Var2 = i1Var6;
                    } else {
                        i1Var2 = i1Var6;
                        j2 = a1Var.f8309a;
                        if (!androidx.compose.ui.text.a1.c(j2)) {
                            ((androidx.compose.ui.text.input.g) cVar2.b).e(androidx.compose.ui.text.a1.f(j2), androidx.compose.ui.text.a1.e(j2));
                        }
                    }
                    if (z5 && (z6 || zE2)) {
                        yVarA = yVar;
                    } else {
                        androidx.compose.ui.text.input.g gVar2 = (androidx.compose.ui.text.input.g) cVar2.b;
                        gVar2.f8509d = -1;
                        gVar2.f8510e = -1;
                        yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
                    }
                    yVar2 = (androidx.compose.ui.text.input.y) cVar2.f12620a;
                    cVar2.f12620a = yVarA;
                    if (f0Var != null) {
                        f0Var.a(yVar2, yVarA);
                    }
                    objU = i0Var6.U();
                    if (objU == w0Var2) {
                        objU = new s2();
                        i0Var3 = i0Var6;
                        i0Var3.t0(objU);
                    } else {
                        i0Var3 = i0Var6;
                    }
                    s2Var = (s2) objU;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (s2Var.f5042e) {
                        s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                        s2Var.a(yVar);
                    } else {
                        l2 = s2Var.f5041d;
                        if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                            s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                            s2Var.a(yVar);
                        }
                    }
                    objU2 = i0Var3.U();
                    if (objU2 == w0Var2) {
                        objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                        i0Var3.t0(objU2);
                    }
                    d0Var = (kotlinx.coroutines.d0) objU2;
                    objU3 = i0Var3.U();
                    if (objU3 == w0Var2) {
                        objU3 = new androidx.compose.foundation.relocation.c();
                        i0Var3.t0(objU3);
                    }
                    cVar3 = (androidx.compose.foundation.relocation.c) objU3;
                    objU4 = i0Var3.U();
                    if (objU4 == w0Var2) {
                        objU4 = new androidx.compose.foundation.text.selection.p0(s2Var);
                        i0Var3.t0(objU4);
                    }
                    p0Var = (androidx.compose.foundation.text.selection.p0) objU4;
                    p0Var.b = rVar5;
                    i1Var3 = i1Var2;
                    p0Var.f5194c = i1Var3.v;
                    p0Var.f5195d = i1Var3;
                    ((w2) p0Var.f5196e).setValue(yVar);
                    p0Var.v = new androidx.compose.ui.text.a1(j6);
                    p0Var.f5198g = (androidx.compose.ui.platform.b1) i0Var3.k(androidx.compose.ui.platform.i1.f8064f);
                    p0Var.f5199h = d0Var;
                    p0Var.f5201j = (androidx.compose.ui.hapticfeedback.a) i0Var3.k(androidx.compose.ui.platform.i1.f8070l);
                    p0Var.f5202k = rVar3;
                    final boolean z26 = !z3;
                    ((w2) p0Var.f5203l).setValue(Boolean.valueOf(z26));
                    ((w2) p0Var.f5204m).setValue(Boolean.valueOf(z2));
                    i0Var3.j0(1966756105);
                    selectedTextType = SelectedTextType.EditableText;
                    bVar = b1Var2.f8379a.f8642k;
                    z2 z2Var = androidx.compose.foundation.text.selection.r.f5209a;
                    i0Var3.j0(430530635);
                    if (Build.VERSION.SDK_INT < 28) {
                        z7 = false;
                        i0Var3.s(false);
                        mVar2 = null;
                    } else {
                        context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                        coroutineContext = (CoroutineContext) i0Var3.k(androidx.compose.foundation.text.selection.r.f5209a);
                        zG = i0Var3.g(coroutineContext) | i0Var3.g(context) | i0Var3.g(bVar);
                        objU5 = i0Var3.U();
                        if (zG || objU5 == w0Var2) {
                            androidx.compose.foundation.text.selection.r.b.getClass();
                            objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                            i0Var3.t0(objU5);
                        }
                        mVar2 = (androidx.compose.foundation.text.selection.m) objU5;
                        z7 = false;
                        i0Var3.s(false);
                    }
                    p0Var.f5200i = mVar2;
                    i0Var3.s(z7);
                    i1Var3.b();
                    boolean zI5 = i0Var3.i(i1Var3);
                    i8 = i14 & 7168;
                    if (i8 == 2048) {
                        z8 = true;
                    } else {
                        z8 = z7;
                    }
                    boolean z27 = zI5 | z8;
                    if ((i14 & 57344) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z28 = z9 | z27;
                    zVar = zVar3;
                    boolean zI6 = z28 | i0Var3.i(zVar);
                    if (i15 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zI6 | z10;
                    i9 = (i14 & 112) ^ 48;
                    if (i9 > 32 || !i0Var3.g(jVar)) {
                        z12 = z11;
                        if ((i14 & 48) != 32) {
                            z13 = false;
                        }
                        zI = z12 | z13 | i0Var3.i(rVar5) | i0Var3.i(d0Var) | i0Var3.i(cVar3) | i0Var3.i(p0Var);
                        objU6 = i0Var3.U();
                        if (!zI || objU6 == w0Var2) {
                            i10 = 32;
                            i0Var4 = i0Var3;
                            i1Var4 = i1Var3;
                            jVar3 = jVar;
                            Function1 function5 = new Function1() { // from class: androidx.compose.foundation.text.y
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    m2 m2VarD;
                                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                                    i1 i1Var7 = i1Var4;
                                    if (i1Var7.b() == focusStateImpl.isFocused()) {
                                        return Unit.f87273a;
                                    }
                                    ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                    boolean zB = i1Var7.b();
                                    androidx.compose.ui.text.input.y yVar4 = yVar;
                                    androidx.compose.ui.text.input.r rVar6 = rVar5;
                                    if (zB && z2 && !z3) {
                                        t0.p(zVar, i1Var7, yVar4, jVar3, rVar6);
                                    } else {
                                        t0.n(i1Var7);
                                    }
                                    if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                        kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar4, i1Var7, m2VarD, rVar6, null), 3);
                                    }
                                    if (!focusStateImpl.isFocused()) {
                                        p0Var.g(null);
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            z14 = z2;
                            p0Var2 = p0Var;
                            rVar = rVar5;
                            cVar4 = cVar3;
                            yVar3 = yVar;
                            i0Var4.t0(function5);
                            objU6 = function5;
                        } else {
                            rVar = rVar5;
                            cVar4 = cVar3;
                            p0Var2 = p0Var;
                            i10 = 32;
                            jVar3 = jVar;
                            z14 = z2;
                            i0Var4 = i0Var3;
                            i1Var4 = i1Var3;
                            yVar3 = yVar;
                        }
                        nVar = androidx.compose.ui.n.b;
                        qVarM = androidx.compose.foundation.p.m(androidx.compose.ui.focus.c.b(androidx.compose.ui.focus.t.c(nVar, rVar3), (Function1) objU6), z14, lVar);
                        if (z14 || z3) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        h1VarW = androidx.compose.runtime.t.w(Boolean.valueOf(z15), i0Var4);
                        Unit unit = Unit.f87273a;
                        boolean zG3 = i0Var4.g(h1VarW) | i0Var4.i(i1Var4) | i0Var4.i(zVar) | i0Var4.i(p0Var2);
                        if (i9 > i10 || !i0Var4.g(jVar3)) {
                            qVar2 = qVarM;
                            if ((r5 & 48) != i10) {
                                z16 = false;
                            }
                            z17 = zG3 | z16;
                            objU7 = i0Var4.U();
                            if (z17) {
                                androidx.compose.foundation.text.selection.p0 p0Var5 = p0Var2;
                                w0Var = w0Var2;
                                coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var5, jVar, null);
                                h1Var = h1VarW;
                                p0Var2 = p0Var5;
                                zVar = zVar;
                                i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                            } else if (objU7 == w0Var2) {
                                w0Var2 = w0Var2;
                                androidx.compose.foundation.text.selection.p0 p0Var6 = p0Var2;
                                w0Var = w0Var2;
                                coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var6, jVar, null);
                                h1Var = h1VarW;
                                p0Var2 = p0Var6;
                                zVar = zVar;
                                i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                            } else {
                                w0Var = w0Var2;
                                coreTextFieldKt$CoreTextField$5$1 = objU7;
                                h1Var = h1VarW;
                            }
                            androidx.compose.runtime.j.g(i0Var4, unit, (Function2) coreTextFieldKt$CoreTextField$5$1);
                            qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
                            final androidx.compose.foundation.text.selection.p0 p0Var7 = p0Var2;
                            final androidx.compose.ui.focus.r rVar6 = rVar3;
                            rVar2 = rVar;
                            zVar2 = zVar;
                            function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    androidx.compose.ui.platform.f2 f2Var2;
                                    androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                                    i1 i1Var7 = i1Var4;
                                    if (!i1Var7.b()) {
                                        androidx.compose.ui.focus.r.a(rVar6);
                                    } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                                        ((androidx.compose.ui.platform.j1) f2Var2).b();
                                    }
                                    if (i1Var7.b() && z2) {
                                        if (i1Var7.a() != HandleState.Selection) {
                                            m2 m2VarD = i1Var7.d();
                                            if (m2VarD != null) {
                                                long j7 = bVar3.f6991a;
                                                androidx.work.impl.model.c cVar5 = i1Var7.f4758d;
                                                i0 i0Var7 = i1Var7.v;
                                                int iA = rVar2.a(m2VarD.b(j7, true));
                                                i0Var7.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar5.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                                if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                                    ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                                }
                                            }
                                        } else {
                                            p0Var7.g(bVar3);
                                        }
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            p0Var3 = p0Var7;
                            if (z2) {
                                i11 = 0;
                                qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
                            } else {
                                i11 = 0;
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
                            androidx.compose.ui.input.pointer.n.f7551a.getClass();
                            androidx.compose.ui.q qVarD0 = com.google.android.play.core.appupdate.b.D0(qVarB, androidx.compose.ui.input.pointer.p.b);
                            final androidx.compose.ui.q qVarA4 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
                            boolean zI7 = i0Var4.i(i1Var4);
                            if (i8 == 2048) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            boolean zG4 = zI7 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
                            if (i15 == 4) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            zI2 = zG4 | z19 | i0Var4.i(rVar2);
                            objU8 = i0Var4.U();
                            if (zI2 || objU8 == w0Var) {
                                final androidx.compose.ui.text.input.y yVar4 = yVar3;
                                Function1 function6 = new Function1() { // from class: androidx.compose.foundation.text.z
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        androidx.compose.ui.text.input.f0 f0Var2;
                                        androidx.compose.ui.layout.c0 c0Var;
                                        androidx.compose.ui.layout.c0 c0Var2;
                                        i1 i1Var7 = i1Var4;
                                        androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                                        androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                                        i1Var7.f4762h = c0Var3;
                                        m2 m2VarD = i1Var7.d();
                                        if (m2VarD != null) {
                                            m2VarD.b = c0Var3;
                                        }
                                        if (z2) {
                                            HandleState handleStateA = i1Var7.a();
                                            HandleState handleState = HandleState.Selection;
                                            androidx.compose.foundation.text.selection.p0 p0Var8 = p0Var3;
                                            androidx.compose.ui.text.input.y yVar5 = yVar4;
                                            if (handleStateA == handleState) {
                                                if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                                    p0Var8.s();
                                                } else {
                                                    p0Var8.p();
                                                }
                                                ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var8, true)));
                                                ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var8, false)));
                                                ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar5.b)));
                                            } else if (i1Var7.a() == HandleState.Cursor) {
                                                ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var8, true)));
                                            }
                                            androidx.compose.ui.text.input.r rVar7 = rVar2;
                                            t0.o(i1Var7, yVar5, rVar7);
                                            m2 m2VarD2 = i1Var7.d();
                                            if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                                androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                                t1 t1Var = new t1(c0Var, 0);
                                                androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                                androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                                if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                                    f0Var2.b.g(yVar5, rVar7, x0Var, t1Var, cVarN0, cVarG);
                                                }
                                            }
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                p0Var3 = p0Var3;
                                i0Var4.t0(function6);
                                objU8 = function6;
                            }
                            final androidx.compose.ui.q qVarB2 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
                            i1Var5 = i1Var4;
                            p0Var4 = p0Var3;
                            androidx.compose.ui.q qVar3 = qVar2;
                            androidx.compose.foundation.text.input.internal.c cVar5 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
                            if (!z2 && !z3 && ((androidx.compose.ui.platform.v1) v2Var).a() && androidx.compose.ui.text.a1.c(((androidx.compose.ui.text.a1) ((w2) i1Var5.A).getValue()).f8309a) && androidx.compose.ui.text.a1.c(((androidx.compose.ui.text.a1) ((w2) i1Var5.B).getValue()).f8309a)) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            if (z20) {
                                qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                                    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        Object objC;
                                        androidx.compose.ui.q qVar4 = (androidx.compose.ui.q) obj;
                                        ((Integer) obj3).getClass();
                                        androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                        i0Var7.j0(-84507373);
                                        boolean zBooleanValue = ((Boolean) i0Var7.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                                        boolean zH2 = i0Var7.h(zBooleanValue);
                                        Object objU19 = i0Var7.U();
                                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                        if (zH2 || objU19 == w0Var3) {
                                            objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue);
                                            i0Var7.t0(objU19);
                                        }
                                        androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                                        androidx.compose.ui.graphics.w wVar2 = wVar;
                                        boolean z29 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                                        if (((androidx.compose.ui.platform.v1) ((v2) i0Var7.k(androidx.compose.ui.platform.i1.u))).a()) {
                                            i1 i1Var7 = i1Var5;
                                            if (i1Var7.b()) {
                                                androidx.compose.ui.text.input.y yVar5 = yVar;
                                                if (androidx.compose.ui.text.a1.c(yVar5.b) && z29) {
                                                    i0Var7.j0(-707487962);
                                                    androidx.compose.ui.text.h hVar6 = yVar5.f8540a;
                                                    androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar5.b);
                                                    boolean zI8 = i0Var7.i(jVar5);
                                                    Object objU20 = i0Var7.U();
                                                    if (zI8 || objU20 == w0Var3) {
                                                        objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                                        i0Var7.t0(objU20);
                                                    }
                                                    androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var7);
                                                    boolean zI9 = i0Var7.i(jVar5);
                                                    androidx.compose.ui.text.input.r rVar7 = rVar2;
                                                    boolean zI10 = i0Var7.i(rVar7) | zI9 | i0Var7.g(yVar5) | i0Var7.i(i1Var7) | i0Var7.g(wVar2);
                                                    Object objU21 = i0Var7.U();
                                                    if (zI10 || objU21 == w0Var3) {
                                                        r1 r1Var = new r1(jVar5, rVar7, yVar5, i1Var7, wVar2);
                                                        i0Var7.t0(r1Var);
                                                        objU21 = r1Var;
                                                    }
                                                    objC = androidx.compose.ui.draw.h.c(qVar4, (Function1) objU21);
                                                    i0Var7.s(false);
                                                } else {
                                                    i0Var7.j0(-705473241);
                                                    i0Var7.s(false);
                                                    objC = androidx.compose.ui.n.b;
                                                }
                                            } else {
                                                i0Var7.j0(-705473241);
                                                i0Var7.s(false);
                                                objC = androidx.compose.ui.n.b;
                                            }
                                        } else {
                                            i0Var7.j0(-705473241);
                                            i0Var7.s(false);
                                            objC = androidx.compose.ui.n.b;
                                        }
                                        i0Var7.s(false);
                                        return objC;
                                    }
                                });
                            } else {
                                qVarA2 = nVar;
                            }
                            zI3 = i0Var4.i(p0Var4);
                            objU9 = i0Var4.U();
                            if (zI3 || objU9 == w0Var) {
                                objU9 = new a0(p0Var4, 0);
                                i0Var4.t0(objU9);
                            }
                            androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
                            boolean zI8 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
                            if (i15 == 4) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            z22 = zI8 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
                            objU10 = i0Var4.U();
                            if (z22 || objU10 == w0Var) {
                                objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        i1 i1Var7 = i1Var5;
                                        if (i1Var7.b()) {
                                            androidx.work.impl.model.c cVar6 = i1Var7.f4758d;
                                            i0 i0Var7 = i1Var7.v;
                                            i0 i0Var8 = i1Var7.w;
                                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                            e0 e0Var = new e0(1, cVar6, i0Var7, ref$ObjectRef);
                                            androidx.compose.ui.text.input.z zVar4 = zVar2;
                                            androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                            tVar.f(yVar, jVar, e0Var, i0Var8);
                                            androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                            zVar4.b.set(f0Var2);
                                            ref$ObjectRef.f87429a = f0Var2;
                                            i1Var7.f4759e = f0Var2;
                                        }
                                        return new p0();
                                    }
                                };
                                i0Var4.t0(objU10);
                            }
                            androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
                            final i0 i0Var7 = i1Var5.v;
                            if (i2 == 1) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            final int i17 = jVar.f8518e;
                            androidx.compose.ui.q qVarA5 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    ((Integer) obj3).getClass();
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                    i0Var8.j0(851809892);
                                    Object objU19 = i0Var8.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (objU19 == w0Var3) {
                                        objU19 = new androidx.compose.foundation.text.selection.b1();
                                        i0Var8.t0(objU19);
                                    }
                                    androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                                    Object objU20 = i0Var8.U();
                                    if (objU20 == w0Var3) {
                                        objU20 = new u0();
                                        i0Var8.t0(objU20);
                                    }
                                    w1 w1Var = new w1(i1Var5, p0Var4, yVar, z26, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var7, i17);
                                    boolean zI9 = i0Var8.i(w1Var);
                                    Object objU21 = i0Var8.U();
                                    if (zI9 || objU21 == w0Var3) {
                                        TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                                        i0Var8.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                                        objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                                    }
                                    androidx.compose.ui.q qVarA6 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                                    i0Var8.s(false);
                                    return qVarA6;
                                }
                            });
                            i12 = jVar.f8517d;
                            if (i12 == 7 && i12 != 8) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                            zH = i0Var4.h(z24) | i0Var4.i(bVar2);
                            objU11 = i0Var4.U();
                            if (zH || objU11 == w0Var) {
                                objU11 = new c0(z24, bVar2, 0);
                                i0Var4.t0(objU11);
                            }
                            androidx.compose.ui.q qVarA6 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue, z24, (Function0) objU11);
                            b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
                            j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
                            if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                                b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                            }
                            zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
                            objU12 = i0Var4.U();
                            if (zI4 || objU12 == w0Var) {
                                objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                                i0Var4.t0(objU12);
                            }
                            i13 = 0;
                            final i2 i2Var2 = i2Var;
                            androidx.compose.ui.q qVarA7 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA6).then(qVar3), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA5), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    i2 i2Var3 = i2Var2;
                                    androidx.compose.runtime.h1 h1Var2 = i2Var3.f4773f;
                                    ((Integer) obj3).getClass();
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                    i0Var8.j0(-2137546592);
                                    boolean z29 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var8.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                                    boolean zG5 = i0Var8.g(i2Var3);
                                    Object objU19 = i0Var8.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (zG5 || objU19 == w0Var3) {
                                        objU19 = new androidx.compose.foundation.w(i2Var3, 2);
                                        i0Var8.t0(objU19);
                                    }
                                    androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var8);
                                    Object objU20 = i0Var8.U();
                                    if (objU20 == w0Var3) {
                                        androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                                        i0Var8.t0(lVar2);
                                        objU20 = lVar2;
                                    }
                                    androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                                    boolean zG6 = i0Var8.g(f1Var2) | i0Var8.g(i2Var3);
                                    Object objU21 = i0Var8.U();
                                    if (zG6 || objU21 == w0Var3) {
                                        objU21 = new g2(f1Var2, i2Var3);
                                        i0Var8.t0(objU21);
                                    }
                                    androidx.compose.ui.q qVarB3 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var3.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z29, lVar);
                                    i0Var8.s(false);
                                    return qVarB3;
                                }
                            }).then(qVarD0).then(cVar5), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
                            if (z2 && i1Var5.b() && ((Boolean) ((w2) i1Var5.q).getValue()).booleanValue() && r3.a()) {
                                i13 = 1;
                            }
                            if (i13 == 0 && androidx.compose.foundation.l1.a()) {
                                qVarA3 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new androidx.compose.foundation.text.input.internal.f(p0Var4, 1));
                            } else {
                                qVarA3 = nVar;
                            }
                            final boolean z29 = i13;
                            final androidx.compose.ui.q qVar4 = qVarA3;
                            androidx.compose.runtime.i0 i0Var8 = i0Var4;
                            final androidx.compose.ui.unit.d dVar5 = dVar2;
                            final androidx.compose.foundation.relocation.c cVar6 = cVar4;
                            final androidx.compose.ui.q qVar5 = qVarA2;
                            Function2 function7 = new Function2() { // from class: androidx.compose.foundation.text.j0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var9.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        final i1 i1Var7 = i1Var5;
                                        final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                                        final int i18 = i3;
                                        final int i19 = i2;
                                        final i2 i2Var3 = i2Var2;
                                        final androidx.compose.ui.text.input.y yVar5 = yVar;
                                        final androidx.compose.ui.graphics.a aVar2 = aVar;
                                        final androidx.compose.ui.q qVar6 = qVar5;
                                        final androidx.compose.ui.q qVar7 = qVarA4;
                                        final androidx.compose.ui.q qVar8 = qVarB2;
                                        final androidx.compose.ui.q qVar9 = qVar4;
                                        final androidx.compose.foundation.relocation.c cVar7 = cVar6;
                                        final androidx.compose.foundation.text.selection.p0 p0Var8 = p0Var4;
                                        final boolean z30 = z29;
                                        final boolean z31 = z3;
                                        final Function1 function8 = function2;
                                        final androidx.compose.ui.text.input.r rVar7 = rVar2;
                                        final androidx.compose.ui.unit.d dVar6 = dVar5;
                                        cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj3, Object obj4) {
                                                androidx.compose.ui.q u2Var;
                                                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                                int iIntValue2 = ((Integer) obj4).intValue();
                                                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar4;
                                                if (i0Var10.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    final i1 i1Var8 = i1Var7;
                                                    androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                                    int i20 = i18;
                                                    final int i21 = i19;
                                                    x.c(i20, i21);
                                                    androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                                    if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                                        qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                                    }
                                                    boolean zI9 = i0Var10.i(i1Var8);
                                                    Object objU19 = i0Var10.U();
                                                    if (zI9 || objU19 == androidx.compose.runtime.l.f6605a) {
                                                        objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                                        i0Var10.t0(objU19);
                                                    }
                                                    Function0 function0 = (Function0) objU19;
                                                    i2 i2Var4 = i2Var3;
                                                    Orientation orientation2 = (Orientation) ((w2) i2Var4.f4773f).getValue();
                                                    final androidx.compose.ui.text.input.y yVar6 = yVar5;
                                                    long j7 = yVar6.b;
                                                    int i22 = androidx.compose.ui.text.a1.f8308c;
                                                    int iF = (int) (j7 >> 32);
                                                    long j8 = i2Var4.f4772e;
                                                    if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                                        iF = androidx.compose.ui.text.a1.f(j7);
                                                    }
                                                    i2Var4.f4772e = yVar6.b;
                                                    androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar6.f8540a);
                                                    int i23 = e2.f4695a[orientation2.ordinal()];
                                                    if (i23 == 1) {
                                                        u2Var = new u2(i2Var4, iF, g0VarA2, function0);
                                                    } else {
                                                        if (i23 != 2) {
                                                            androidx.work.impl.model.p.j();
                                                            return null;
                                                        }
                                                        u2Var = new a1(i2Var4, iF, g0VarA2, function0);
                                                    }
                                                    androidx.compose.ui.q qVarA8 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar6).then(qVar7).then(new k2(b1Var5)).then(qVar8).then(qVar9), cVar7);
                                                    final androidx.compose.foundation.text.selection.p0 p0Var9 = p0Var8;
                                                    final boolean z32 = z30;
                                                    final boolean z33 = z31;
                                                    final Function1 function9 = function8;
                                                    final androidx.compose.ui.text.input.r rVar8 = rVar7;
                                                    final androidx.compose.ui.unit.d dVar7 = dVar6;
                                                    androidx.compose.foundation.text.selection.y.a(qVarA8, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                                        /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(Object obj5, Object obj6) {
                                                            boolean z34;
                                                            androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                                            int iIntValue3 = ((Integer) obj6).intValue();
                                                            androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar5;
                                                            if (i0Var11.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                i1 i1Var9 = i1Var8;
                                                                n0 n0Var = new n0(i1Var9, function9, yVar6, rVar8, dVar7, i21);
                                                                int iHashCode = Long.hashCode(i0Var11.T);
                                                                androidx.compose.runtime.internal.k kVarM = i0Var11.m();
                                                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var11, androidx.compose.ui.n.b);
                                                                androidx.compose.ui.node.g.N0.getClass();
                                                                Function0 function10 = androidx.compose.ui.node.f.b;
                                                                i0Var11.n0();
                                                                if (i0Var11.S) {
                                                                    i0Var11.l(function10);
                                                                } else {
                                                                    i0Var11.w0();
                                                                }
                                                                androidx.compose.runtime.j.r(i0Var11, n0Var, androidx.compose.ui.node.f.f7797g);
                                                                androidx.compose.runtime.j.r(i0Var11, kVarM, androidx.compose.ui.node.f.f7796f);
                                                                androidx.compose.runtime.j.r(i0Var11, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                                androidx.compose.runtime.j.q(i0Var11, androidx.compose.ui.node.f.f7801k);
                                                                androidx.compose.runtime.j.r(i0Var11, qVarD, androidx.compose.ui.node.f.f7794d);
                                                                i0Var11.s(true);
                                                                HandleState handleStateA = i1Var9.a();
                                                                HandleState handleState = HandleState.None;
                                                                boolean z35 = z32;
                                                                if (handleStateA != handleState && i1Var9.c() != null) {
                                                                    androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                                    c0VarC.getClass();
                                                                    z34 = c0VarC.f() && z35;
                                                                }
                                                                androidx.compose.foundation.text.selection.p0 p0Var10 = p0Var9;
                                                                t0.h(p0Var10, z34, i0Var11, 0);
                                                                if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                                    i0Var11.j0(-714666198);
                                                                    t0.i(p0Var10, i0Var11, 0);
                                                                    i0Var11.s(false);
                                                                } else {
                                                                    i0Var11.j0(-714589318);
                                                                    i0Var11.s(false);
                                                                }
                                                            } else {
                                                                i0Var11.c0();
                                                            }
                                                            return Unit.f87273a;
                                                        }
                                                    }, i0Var10), i0Var10, 48);
                                                } else {
                                                    i0Var10.c0();
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, i0Var9), i0Var9, 6);
                                    } else {
                                        i0Var9.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var = i0Var8;
                            f(qVarA7, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function7, i0Var), i0Var, 384);
                        } else {
                            qVar2 = qVarM;
                        }
                        z16 = true;
                        z17 = zG3 | z16;
                        objU7 = i0Var4.U();
                        if (z17) {
                            androidx.compose.foundation.text.selection.p0 p0Var8 = p0Var2;
                            w0Var = w0Var2;
                            coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var8, jVar, null);
                            h1Var = h1VarW;
                            p0Var2 = p0Var8;
                            zVar = zVar;
                            i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                        } else if (objU7 == w0Var2) {
                            w0Var2 = w0Var2;
                            androidx.compose.foundation.text.selection.p0 p0Var9 = p0Var2;
                            w0Var = w0Var2;
                            coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var9, jVar, null);
                            h1Var = h1VarW;
                            p0Var2 = p0Var9;
                            zVar = zVar;
                            i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                        } else {
                            w0Var = w0Var2;
                            coreTextFieldKt$CoreTextField$5$1 = objU7;
                            h1Var = h1VarW;
                        }
                        androidx.compose.runtime.j.g(i0Var4, unit, (Function2) coreTextFieldKt$CoreTextField$5$1);
                        qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
                        final androidx.compose.foundation.text.selection.p0 p0Var10 = p0Var2;
                        final androidx.compose.ui.focus.r rVar7 = rVar3;
                        rVar2 = rVar;
                        zVar2 = zVar;
                        function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.platform.f2 f2Var2;
                                androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                                i1 i1Var7 = i1Var4;
                                if (!i1Var7.b()) {
                                    androidx.compose.ui.focus.r.a(rVar7);
                                } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                                    ((androidx.compose.ui.platform.j1) f2Var2).b();
                                }
                                if (i1Var7.b() && z2) {
                                    if (i1Var7.a() != HandleState.Selection) {
                                        m2 m2VarD = i1Var7.d();
                                        if (m2VarD != null) {
                                            long j7 = bVar3.f6991a;
                                            androidx.work.impl.model.c cVar7 = i1Var7.f4758d;
                                            i0 i0Var9 = i1Var7.v;
                                            int iA = rVar2.a(m2VarD.b(j7, true));
                                            i0Var9.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar7.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                            if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                                ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                            }
                                        }
                                    } else {
                                        p0Var10.g(bVar3);
                                    }
                                }
                                return Unit.f87273a;
                            }
                        };
                        p0Var3 = p0Var10;
                        if (z2) {
                            i11 = 0;
                            qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
                        } else {
                            i11 = 0;
                        }
                        androidx.compose.ui.q qVarB3 = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
                        androidx.compose.ui.input.pointer.n.f7551a.getClass();
                        androidx.compose.ui.q qVarD1 = com.google.android.play.core.appupdate.b.D0(qVarB3, androidx.compose.ui.input.pointer.p.b);
                        final androidx.compose.ui.q qVarA8 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
                        boolean zI9 = i0Var4.i(i1Var4);
                        if (i8 == 2048) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        boolean zG5 = zI9 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
                        if (i15 == 4) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        zI2 = zG5 | z19 | i0Var4.i(rVar2);
                        objU8 = i0Var4.U();
                        if (zI2) {
                            final androidx.compose.ui.text.input.y yVar5 = yVar3;
                            Function1 function8 = new Function1() { // from class: androidx.compose.foundation.text.z
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    androidx.compose.ui.text.input.f0 f0Var2;
                                    androidx.compose.ui.layout.c0 c0Var;
                                    androidx.compose.ui.layout.c0 c0Var2;
                                    i1 i1Var7 = i1Var4;
                                    androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                                    androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                                    i1Var7.f4762h = c0Var3;
                                    m2 m2VarD = i1Var7.d();
                                    if (m2VarD != null) {
                                        m2VarD.b = c0Var3;
                                    }
                                    if (z2) {
                                        HandleState handleStateA = i1Var7.a();
                                        HandleState handleState = HandleState.Selection;
                                        androidx.compose.foundation.text.selection.p0 p0Var11 = p0Var3;
                                        androidx.compose.ui.text.input.y yVar6 = yVar5;
                                        if (handleStateA == handleState) {
                                            if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                                p0Var11.s();
                                            } else {
                                                p0Var11.p();
                                            }
                                            ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, true)));
                                            ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, false)));
                                            ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar6.b)));
                                        } else if (i1Var7.a() == HandleState.Cursor) {
                                            ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, true)));
                                        }
                                        androidx.compose.ui.text.input.r rVar8 = rVar2;
                                        t0.o(i1Var7, yVar6, rVar8);
                                        m2 m2VarD2 = i1Var7.d();
                                        if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                            androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                            t1 t1Var = new t1(c0Var, 0);
                                            androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                            androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                            if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                                f0Var2.b.g(yVar6, rVar8, x0Var, t1Var, cVarN0, cVarG);
                                            }
                                        }
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            p0Var3 = p0Var3;
                            i0Var4.t0(function8);
                            objU8 = function8;
                        } else {
                            final androidx.compose.ui.text.input.y yVar6 = yVar3;
                            Function1 function9 = new Function1() { // from class: androidx.compose.foundation.text.z
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    androidx.compose.ui.text.input.f0 f0Var2;
                                    androidx.compose.ui.layout.c0 c0Var;
                                    androidx.compose.ui.layout.c0 c0Var2;
                                    i1 i1Var7 = i1Var4;
                                    androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                                    androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                                    i1Var7.f4762h = c0Var3;
                                    m2 m2VarD = i1Var7.d();
                                    if (m2VarD != null) {
                                        m2VarD.b = c0Var3;
                                    }
                                    if (z2) {
                                        HandleState handleStateA = i1Var7.a();
                                        HandleState handleState = HandleState.Selection;
                                        androidx.compose.foundation.text.selection.p0 p0Var11 = p0Var3;
                                        androidx.compose.ui.text.input.y yVar7 = yVar6;
                                        if (handleStateA == handleState) {
                                            if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                                p0Var11.s();
                                            } else {
                                                p0Var11.p();
                                            }
                                            ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, true)));
                                            ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, false)));
                                            ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar7.b)));
                                        } else if (i1Var7.a() == HandleState.Cursor) {
                                            ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var11, true)));
                                        }
                                        androidx.compose.ui.text.input.r rVar8 = rVar2;
                                        t0.o(i1Var7, yVar7, rVar8);
                                        m2 m2VarD2 = i1Var7.d();
                                        if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                            androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                            t1 t1Var = new t1(c0Var, 0);
                                            androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                            androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                            if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                                f0Var2.b.g(yVar7, rVar8, x0Var, t1Var, cVarN0, cVarG);
                                            }
                                        }
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            p0Var3 = p0Var3;
                            i0Var4.t0(function9);
                            objU8 = function9;
                        }
                        final androidx.compose.ui.q qVarB4 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
                        i1Var5 = i1Var4;
                        p0Var4 = p0Var3;
                        androidx.compose.ui.q qVar6 = qVar2;
                        androidx.compose.foundation.text.input.internal.c cVar7 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
                        if (!z2) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        if (z20) {
                            qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                                /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Object objC;
                                    androidx.compose.ui.q qVar7 = (androidx.compose.ui.q) obj;
                                    ((Integer) obj3).getClass();
                                    androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                    i0Var9.j0(-84507373);
                                    boolean zBooleanValue2 = ((Boolean) i0Var9.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                                    boolean zH2 = i0Var9.h(zBooleanValue2);
                                    Object objU19 = i0Var9.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (zH2 || objU19 == w0Var3) {
                                        objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue2);
                                        i0Var9.t0(objU19);
                                    }
                                    androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                                    androidx.compose.ui.graphics.w wVar2 = wVar;
                                    boolean z210 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                                    if (((androidx.compose.ui.platform.v1) ((v2) i0Var9.k(androidx.compose.ui.platform.i1.u))).a()) {
                                        i1 i1Var7 = i1Var5;
                                        if (i1Var7.b()) {
                                            androidx.compose.ui.text.input.y yVar7 = yVar;
                                            if (androidx.compose.ui.text.a1.c(yVar7.b) && z210) {
                                                i0Var9.j0(-707487962);
                                                androidx.compose.ui.text.h hVar6 = yVar7.f8540a;
                                                androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar7.b);
                                                boolean zI10 = i0Var9.i(jVar5);
                                                Object objU20 = i0Var9.U();
                                                if (zI10 || objU20 == w0Var3) {
                                                    objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                                    i0Var9.t0(objU20);
                                                }
                                                androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var9);
                                                boolean zI11 = i0Var9.i(jVar5);
                                                androidx.compose.ui.text.input.r rVar8 = rVar2;
                                                boolean zI12 = i0Var9.i(rVar8) | zI11 | i0Var9.g(yVar7) | i0Var9.i(i1Var7) | i0Var9.g(wVar2);
                                                Object objU21 = i0Var9.U();
                                                if (zI12 || objU21 == w0Var3) {
                                                    r1 r1Var = new r1(jVar5, rVar8, yVar7, i1Var7, wVar2);
                                                    i0Var9.t0(r1Var);
                                                    objU21 = r1Var;
                                                }
                                                objC = androidx.compose.ui.draw.h.c(qVar7, (Function1) objU21);
                                                i0Var9.s(false);
                                            } else {
                                                i0Var9.j0(-705473241);
                                                i0Var9.s(false);
                                                objC = androidx.compose.ui.n.b;
                                            }
                                        } else {
                                            i0Var9.j0(-705473241);
                                            i0Var9.s(false);
                                            objC = androidx.compose.ui.n.b;
                                        }
                                    } else {
                                        i0Var9.j0(-705473241);
                                        i0Var9.s(false);
                                        objC = androidx.compose.ui.n.b;
                                    }
                                    i0Var9.s(false);
                                    return objC;
                                }
                            });
                        } else {
                            qVarA2 = nVar;
                        }
                        zI3 = i0Var4.i(p0Var4);
                        objU9 = i0Var4.U();
                        if (zI3) {
                            objU9 = new a0(p0Var4, 0);
                            i0Var4.t0(objU9);
                        } else {
                            objU9 = new a0(p0Var4, 0);
                            i0Var4.t0(objU9);
                        }
                        androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
                        boolean zI10 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
                        if (i15 == 4) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        z22 = zI10 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
                        objU10 = i0Var4.U();
                        if (z22) {
                            objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    i1 i1Var7 = i1Var5;
                                    if (i1Var7.b()) {
                                        androidx.work.impl.model.c cVar8 = i1Var7.f4758d;
                                        i0 i0Var9 = i1Var7.v;
                                        i0 i0Var10 = i1Var7.w;
                                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                        e0 e0Var = new e0(1, cVar8, i0Var9, ref$ObjectRef);
                                        androidx.compose.ui.text.input.z zVar4 = zVar2;
                                        androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                        tVar.f(yVar, jVar, e0Var, i0Var10);
                                        androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                        zVar4.b.set(f0Var2);
                                        ref$ObjectRef.f87429a = f0Var2;
                                        i1Var7.f4759e = f0Var2;
                                    }
                                    return new p0();
                                }
                            };
                            i0Var4.t0(objU10);
                        } else {
                            objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    i1 i1Var7 = i1Var5;
                                    if (i1Var7.b()) {
                                        androidx.work.impl.model.c cVar8 = i1Var7.f4758d;
                                        i0 i0Var9 = i1Var7.v;
                                        i0 i0Var10 = i1Var7.w;
                                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                        e0 e0Var = new e0(1, cVar8, i0Var9, ref$ObjectRef);
                                        androidx.compose.ui.text.input.z zVar4 = zVar2;
                                        androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                        tVar.f(yVar, jVar, e0Var, i0Var10);
                                        androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                        zVar4.b.set(f0Var2);
                                        ref$ObjectRef.f87429a = f0Var2;
                                        i1Var7.f4759e = f0Var2;
                                    }
                                    return new p0();
                                }
                            };
                            i0Var4.t0(objU10);
                        }
                        androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
                        final Function1 i0Var9 = i1Var5.v;
                        if (i2 == 1) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        final int i18 = jVar.f8518e;
                        androidx.compose.ui.q qVarA9 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                i0Var10.j0(851809892);
                                Object objU19 = i0Var10.U();
                                androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                if (objU19 == w0Var3) {
                                    objU19 = new androidx.compose.foundation.text.selection.b1();
                                    i0Var10.t0(objU19);
                                }
                                androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                                Object objU20 = i0Var10.U();
                                if (objU20 == w0Var3) {
                                    objU20 = new u0();
                                    i0Var10.t0(objU20);
                                }
                                w1 w1Var = new w1(i1Var5, p0Var4, yVar, z26, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var9, i18);
                                boolean zI11 = i0Var10.i(w1Var);
                                Object objU21 = i0Var10.U();
                                if (zI11 || objU21 == w0Var3) {
                                    TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                                    i0Var10.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                                    objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                                }
                                androidx.compose.ui.q qVarA10 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                                i0Var10.s(false);
                                return qVarA10;
                            }
                        });
                        i12 = jVar.f8517d;
                        if (i12 == 7) {
                            z24 = false;
                        } else {
                            z24 = true;
                        }
                        boolean zBooleanValue2 = ((Boolean) h1Var.getValue()).booleanValue();
                        zH = i0Var4.h(z24) | i0Var4.i(bVar2);
                        objU11 = i0Var4.U();
                        if (zH) {
                            objU11 = new c0(z24, bVar2, 0);
                            i0Var4.t0(objU11);
                        } else {
                            objU11 = new c0(z24, bVar2, 0);
                            i0Var4.t0(objU11);
                        }
                        androidx.compose.ui.q qVarA10 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue2, z24, (Function0) objU11);
                        b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
                        j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
                        if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                            b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                        }
                        zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
                        objU12 = i0Var4.U();
                        if (zI4) {
                            objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                            i0Var4.t0(objU12);
                        } else {
                            objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                            i0Var4.t0(objU12);
                        }
                        i13 = 0;
                        final i2 i2Var3 = i2Var;
                        androidx.compose.ui.q qVarA11 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA10).then(qVar6), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA9), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                i2 i2Var4 = i2Var3;
                                androidx.compose.runtime.h1 h1Var2 = i2Var4.f4773f;
                                ((Integer) obj3).getClass();
                                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                i0Var10.j0(-2137546592);
                                boolean z210 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var10.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                                boolean zG6 = i0Var10.g(i2Var4);
                                Object objU19 = i0Var10.U();
                                androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                if (zG6 || objU19 == w0Var3) {
                                    objU19 = new androidx.compose.foundation.w(i2Var4, 2);
                                    i0Var10.t0(objU19);
                                }
                                androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var10);
                                Object objU20 = i0Var10.U();
                                if (objU20 == w0Var3) {
                                    androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                                    i0Var10.t0(lVar2);
                                    objU20 = lVar2;
                                }
                                androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                                boolean zG7 = i0Var10.g(f1Var2) | i0Var10.g(i2Var4);
                                Object objU21 = i0Var10.U();
                                if (zG7 || objU21 == w0Var3) {
                                    objU21 = new g2(f1Var2, i2Var4);
                                    i0Var10.t0(objU21);
                                }
                                androidx.compose.ui.q qVarB5 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var4.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z210, lVar);
                                i0Var10.s(false);
                                return qVarB5;
                            }
                        }).then(qVarD1).then(cVar7), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
                        if (z2) {
                            i13 = 1;
                        }
                        if (i13 == 0) {
                            qVarA3 = nVar;
                        } else {
                            qVarA3 = nVar;
                        }
                        final boolean z210 = i13;
                        final androidx.compose.ui.q qVar7 = qVarA3;
                        androidx.compose.runtime.i0 i0Var10 = i0Var4;
                        final androidx.compose.ui.unit.d dVar6 = dVar2;
                        final androidx.compose.foundation.relocation.c cVar8 = cVar4;
                        final androidx.compose.ui.q qVar8 = qVarA2;
                        Function2 function10 = new Function2() { // from class: androidx.compose.foundation.text.j0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar3;
                                if (i0Var11.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    final i1 i1Var7 = i1Var5;
                                    final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                                    final int i19 = i3;
                                    final int i110 = i2;
                                    final i2 i2Var4 = i2Var3;
                                    final androidx.compose.ui.text.input.y yVar7 = yVar;
                                    final androidx.compose.ui.graphics.a aVar2 = aVar;
                                    final androidx.compose.ui.q qVar9 = qVar8;
                                    final androidx.compose.ui.q qVar10 = qVarA8;
                                    final androidx.compose.ui.q qVar11 = qVarB4;
                                    final androidx.compose.ui.q qVar12 = qVar7;
                                    final androidx.compose.foundation.relocation.c cVar9 = cVar8;
                                    final androidx.compose.foundation.text.selection.p0 p0Var11 = p0Var4;
                                    final boolean z30 = z210;
                                    final boolean z31 = z3;
                                    final Function1 function11 = function2;
                                    final androidx.compose.ui.text.input.r rVar8 = rVar2;
                                    final androidx.compose.ui.unit.d dVar7 = dVar6;
                                    cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj3, Object obj4) {
                                            androidx.compose.ui.q u2Var;
                                            androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                            int iIntValue2 = ((Integer) obj4).intValue();
                                            androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar4;
                                            if (i0Var12.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                final i1 i1Var8 = i1Var7;
                                                androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                                int i20 = i19;
                                                final int i21 = i110;
                                                x.c(i20, i21);
                                                androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                                if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                                    qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                                }
                                                boolean zI11 = i0Var12.i(i1Var8);
                                                Object objU19 = i0Var12.U();
                                                if (zI11 || objU19 == androidx.compose.runtime.l.f6605a) {
                                                    objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                                    i0Var12.t0(objU19);
                                                }
                                                Function0 function0 = (Function0) objU19;
                                                i2 i2Var5 = i2Var4;
                                                Orientation orientation2 = (Orientation) ((w2) i2Var5.f4773f).getValue();
                                                final androidx.compose.ui.text.input.y yVar8 = yVar7;
                                                long j7 = yVar8.b;
                                                int i22 = androidx.compose.ui.text.a1.f8308c;
                                                int iF = (int) (j7 >> 32);
                                                long j8 = i2Var5.f4772e;
                                                if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                                    iF = androidx.compose.ui.text.a1.f(j7);
                                                }
                                                i2Var5.f4772e = yVar8.b;
                                                androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar8.f8540a);
                                                int i23 = e2.f4695a[orientation2.ordinal()];
                                                if (i23 == 1) {
                                                    u2Var = new u2(i2Var5, iF, g0VarA2, function0);
                                                } else {
                                                    if (i23 != 2) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    u2Var = new a1(i2Var5, iF, g0VarA2, function0);
                                                }
                                                androidx.compose.ui.q qVarA12 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar9).then(qVar10).then(new k2(b1Var5)).then(qVar11).then(qVar12), cVar9);
                                                final androidx.compose.foundation.text.selection.p0 p0Var12 = p0Var11;
                                                final boolean z32 = z30;
                                                final boolean z33 = z31;
                                                final Function1 function12 = function11;
                                                final androidx.compose.ui.text.input.r rVar9 = rVar8;
                                                final androidx.compose.ui.unit.d dVar8 = dVar7;
                                                androidx.compose.foundation.text.selection.y.a(qVarA12, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                                    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj5, Object obj6) {
                                                        boolean z34;
                                                        androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                                        int iIntValue3 = ((Integer) obj6).intValue();
                                                        androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) mVar5;
                                                        if (i0Var13.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                            i1 i1Var9 = i1Var8;
                                                            n0 n0Var = new n0(i1Var9, function12, yVar8, rVar9, dVar8, i21);
                                                            int iHashCode = Long.hashCode(i0Var13.T);
                                                            androidx.compose.runtime.internal.k kVarM = i0Var13.m();
                                                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var13, androidx.compose.ui.n.b);
                                                            androidx.compose.ui.node.g.N0.getClass();
                                                            Function0 function13 = androidx.compose.ui.node.f.b;
                                                            i0Var13.n0();
                                                            if (i0Var13.S) {
                                                                i0Var13.l(function13);
                                                            } else {
                                                                i0Var13.w0();
                                                            }
                                                            androidx.compose.runtime.j.r(i0Var13, n0Var, androidx.compose.ui.node.f.f7797g);
                                                            androidx.compose.runtime.j.r(i0Var13, kVarM, androidx.compose.ui.node.f.f7796f);
                                                            androidx.compose.runtime.j.r(i0Var13, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                            androidx.compose.runtime.j.q(i0Var13, androidx.compose.ui.node.f.f7801k);
                                                            androidx.compose.runtime.j.r(i0Var13, qVarD, androidx.compose.ui.node.f.f7794d);
                                                            i0Var13.s(true);
                                                            HandleState handleStateA = i1Var9.a();
                                                            HandleState handleState = HandleState.None;
                                                            boolean z35 = z32;
                                                            if (handleStateA != handleState && i1Var9.c() != null) {
                                                                androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                                c0VarC.getClass();
                                                                z34 = c0VarC.f() && z35;
                                                            }
                                                            androidx.compose.foundation.text.selection.p0 p0Var13 = p0Var12;
                                                            t0.h(p0Var13, z34, i0Var13, 0);
                                                            if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                                i0Var13.j0(-714666198);
                                                                t0.i(p0Var13, i0Var13, 0);
                                                                i0Var13.s(false);
                                                            } else {
                                                                i0Var13.j0(-714589318);
                                                                i0Var13.s(false);
                                                            }
                                                        } else {
                                                            i0Var13.c0();
                                                        }
                                                        return Unit.f87273a;
                                                    }
                                                }, i0Var12), i0Var12, 48);
                                            } else {
                                                i0Var12.c0();
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var11), i0Var11, 6);
                                } else {
                                    i0Var11.c0();
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var = i0Var10;
                        f(qVarA11, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function10, i0Var), i0Var, 384);
                    } else {
                        z12 = z11;
                    }
                    z13 = true;
                    zI = z12 | z13 | i0Var3.i(rVar5) | i0Var3.i(d0Var) | i0Var3.i(cVar3) | i0Var3.i(p0Var);
                    objU6 = i0Var3.U();
                    if (zI) {
                        i10 = 32;
                        i0Var4 = i0Var3;
                        i1Var4 = i1Var3;
                        jVar3 = jVar;
                        Function1 function11 = new Function1() { // from class: androidx.compose.foundation.text.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                m2 m2VarD;
                                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                                i1 i1Var7 = i1Var4;
                                if (i1Var7.b() == focusStateImpl.isFocused()) {
                                    return Unit.f87273a;
                                }
                                ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                boolean zB = i1Var7.b();
                                androidx.compose.ui.text.input.y yVar7 = yVar;
                                androidx.compose.ui.text.input.r rVar8 = rVar5;
                                if (zB && z2 && !z3) {
                                    t0.p(zVar, i1Var7, yVar7, jVar3, rVar8);
                                } else {
                                    t0.n(i1Var7);
                                }
                                if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                    kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar7, i1Var7, m2VarD, rVar8, null), 3);
                                }
                                if (!focusStateImpl.isFocused()) {
                                    p0Var.g(null);
                                }
                                return Unit.f87273a;
                            }
                        };
                        z14 = z2;
                        p0Var2 = p0Var;
                        rVar = rVar5;
                        cVar4 = cVar3;
                        yVar3 = yVar;
                        i0Var4.t0(function11);
                        objU6 = function11;
                    } else {
                        i10 = 32;
                        i0Var4 = i0Var3;
                        i1Var4 = i1Var3;
                        jVar3 = jVar;
                        Function1 function12 = new Function1() { // from class: androidx.compose.foundation.text.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                m2 m2VarD;
                                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                                i1 i1Var7 = i1Var4;
                                if (i1Var7.b() == focusStateImpl.isFocused()) {
                                    return Unit.f87273a;
                                }
                                ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                boolean zB = i1Var7.b();
                                androidx.compose.ui.text.input.y yVar7 = yVar;
                                androidx.compose.ui.text.input.r rVar8 = rVar5;
                                if (zB && z2 && !z3) {
                                    t0.p(zVar, i1Var7, yVar7, jVar3, rVar8);
                                } else {
                                    t0.n(i1Var7);
                                }
                                if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                    kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar7, i1Var7, m2VarD, rVar8, null), 3);
                                }
                                if (!focusStateImpl.isFocused()) {
                                    p0Var.g(null);
                                }
                                return Unit.f87273a;
                            }
                        };
                        z14 = z2;
                        p0Var2 = p0Var;
                        rVar = rVar5;
                        cVar4 = cVar3;
                        yVar3 = yVar;
                        i0Var4.t0(function12);
                        objU6 = function12;
                    }
                    nVar = androidx.compose.ui.n.b;
                    qVarM = androidx.compose.foundation.p.m(androidx.compose.ui.focus.c.b(androidx.compose.ui.focus.t.c(nVar, rVar3), (Function1) objU6), z14, lVar);
                    if (z14) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    h1VarW = androidx.compose.runtime.t.w(Boolean.valueOf(z15), i0Var4);
                    Unit unit2 = Unit.f87273a;
                    boolean zG6 = i0Var4.g(h1VarW) | i0Var4.i(i1Var4) | i0Var4.i(zVar) | i0Var4.i(p0Var2);
                    if (i9 > i10) {
                        qVar2 = qVarM;
                        if ((r5 & 48) != i10) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                    } else {
                        qVar2 = qVarM;
                        if ((r5 & 48) != i10) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                    }
                    z17 = zG6 | z16;
                    objU7 = i0Var4.U();
                    if (z17) {
                        androidx.compose.foundation.text.selection.p0 p0Var11 = p0Var2;
                        w0Var = w0Var2;
                        coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var11, jVar, null);
                        h1Var = h1VarW;
                        p0Var2 = p0Var11;
                        zVar = zVar;
                        i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                    } else if (objU7 == w0Var2) {
                        w0Var2 = w0Var2;
                        androidx.compose.foundation.text.selection.p0 p0Var12 = p0Var2;
                        w0Var = w0Var2;
                        coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var12, jVar, null);
                        h1Var = h1VarW;
                        p0Var2 = p0Var12;
                        zVar = zVar;
                        i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                    } else {
                        w0Var = w0Var2;
                        coreTextFieldKt$CoreTextField$5$1 = objU7;
                        h1Var = h1VarW;
                    }
                    androidx.compose.runtime.j.g(i0Var4, unit2, (Function2) coreTextFieldKt$CoreTextField$5$1);
                    qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
                    final androidx.compose.foundation.text.selection.p0 p0Var13 = p0Var2;
                    final androidx.compose.ui.focus.r rVar8 = rVar3;
                    rVar2 = rVar;
                    zVar2 = zVar;
                    function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.platform.f2 f2Var2;
                            androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                            i1 i1Var7 = i1Var4;
                            if (!i1Var7.b()) {
                                androidx.compose.ui.focus.r.a(rVar8);
                            } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                                ((androidx.compose.ui.platform.j1) f2Var2).b();
                            }
                            if (i1Var7.b() && z2) {
                                if (i1Var7.a() != HandleState.Selection) {
                                    m2 m2VarD = i1Var7.d();
                                    if (m2VarD != null) {
                                        long j7 = bVar3.f6991a;
                                        androidx.work.impl.model.c cVar9 = i1Var7.f4758d;
                                        i0 i0Var11 = i1Var7.v;
                                        int iA = rVar2.a(m2VarD.b(j7, true));
                                        i0Var11.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar9.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                        if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                            ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                        }
                                    }
                                } else {
                                    p0Var13.g(bVar3);
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    p0Var3 = p0Var13;
                    if (z2) {
                        i11 = 0;
                        qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
                    } else {
                        i11 = 0;
                    }
                    androidx.compose.ui.q qVarB5 = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
                    androidx.compose.ui.input.pointer.n.f7551a.getClass();
                    androidx.compose.ui.q qVarD2 = com.google.android.play.core.appupdate.b.D0(qVarB5, androidx.compose.ui.input.pointer.p.b);
                    final androidx.compose.ui.q qVarA12 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
                    boolean zI11 = i0Var4.i(i1Var4);
                    if (i8 == 2048) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean zG7 = zI11 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
                    if (i15 == 4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    zI2 = zG7 | z19 | i0Var4.i(rVar2);
                    objU8 = i0Var4.U();
                    if (zI2) {
                        final androidx.compose.ui.text.input.y yVar7 = yVar3;
                        Function1 function13 = new Function1() { // from class: androidx.compose.foundation.text.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.text.input.f0 f0Var2;
                                androidx.compose.ui.layout.c0 c0Var;
                                androidx.compose.ui.layout.c0 c0Var2;
                                i1 i1Var7 = i1Var4;
                                androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                                i1Var7.f4762h = c0Var3;
                                m2 m2VarD = i1Var7.d();
                                if (m2VarD != null) {
                                    m2VarD.b = c0Var3;
                                }
                                if (z2) {
                                    HandleState handleStateA = i1Var7.a();
                                    HandleState handleState = HandleState.Selection;
                                    androidx.compose.foundation.text.selection.p0 p0Var14 = p0Var3;
                                    androidx.compose.ui.text.input.y yVar8 = yVar7;
                                    if (handleStateA == handleState) {
                                        if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                            p0Var14.s();
                                        } else {
                                            p0Var14.p();
                                        }
                                        ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, true)));
                                        ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, false)));
                                        ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar8.b)));
                                    } else if (i1Var7.a() == HandleState.Cursor) {
                                        ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, true)));
                                    }
                                    androidx.compose.ui.text.input.r rVar9 = rVar2;
                                    t0.o(i1Var7, yVar8, rVar9);
                                    m2 m2VarD2 = i1Var7.d();
                                    if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                        androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                        t1 t1Var = new t1(c0Var, 0);
                                        androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                        androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                        if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                            f0Var2.b.g(yVar8, rVar9, x0Var, t1Var, cVarN0, cVarG);
                                        }
                                    }
                                }
                                return Unit.f87273a;
                            }
                        };
                        p0Var3 = p0Var3;
                        i0Var4.t0(function13);
                        objU8 = function13;
                    } else {
                        final androidx.compose.ui.text.input.y yVar8 = yVar3;
                        Function1 function14 = new Function1() { // from class: androidx.compose.foundation.text.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                androidx.compose.ui.text.input.f0 f0Var2;
                                androidx.compose.ui.layout.c0 c0Var;
                                androidx.compose.ui.layout.c0 c0Var2;
                                i1 i1Var7 = i1Var4;
                                androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                                androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                                i1Var7.f4762h = c0Var3;
                                m2 m2VarD = i1Var7.d();
                                if (m2VarD != null) {
                                    m2VarD.b = c0Var3;
                                }
                                if (z2) {
                                    HandleState handleStateA = i1Var7.a();
                                    HandleState handleState = HandleState.Selection;
                                    androidx.compose.foundation.text.selection.p0 p0Var14 = p0Var3;
                                    androidx.compose.ui.text.input.y yVar9 = yVar8;
                                    if (handleStateA == handleState) {
                                        if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                            p0Var14.s();
                                        } else {
                                            p0Var14.p();
                                        }
                                        ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, true)));
                                        ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, false)));
                                        ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar9.b)));
                                    } else if (i1Var7.a() == HandleState.Cursor) {
                                        ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var14, true)));
                                    }
                                    androidx.compose.ui.text.input.r rVar9 = rVar2;
                                    t0.o(i1Var7, yVar9, rVar9);
                                    m2 m2VarD2 = i1Var7.d();
                                    if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                        androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                        t1 t1Var = new t1(c0Var, 0);
                                        androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                        androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                        if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                            f0Var2.b.g(yVar9, rVar9, x0Var, t1Var, cVarN0, cVarG);
                                        }
                                    }
                                }
                                return Unit.f87273a;
                            }
                        };
                        p0Var3 = p0Var3;
                        i0Var4.t0(function14);
                        objU8 = function14;
                    }
                    final androidx.compose.ui.q qVarB6 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
                    i1Var5 = i1Var4;
                    p0Var4 = p0Var3;
                    androidx.compose.ui.q qVar9 = qVar2;
                    androidx.compose.foundation.text.input.internal.c cVar9 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
                    if (!z2) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    if (z20) {
                        qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                            /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Object objC;
                                androidx.compose.ui.q qVar10 = (androidx.compose.ui.q) obj;
                                ((Integer) obj3).getClass();
                                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                                i0Var11.j0(-84507373);
                                boolean zBooleanValue3 = ((Boolean) i0Var11.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                                boolean zH2 = i0Var11.h(zBooleanValue3);
                                Object objU19 = i0Var11.U();
                                androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                if (zH2 || objU19 == w0Var3) {
                                    objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue3);
                                    i0Var11.t0(objU19);
                                }
                                androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                                androidx.compose.ui.graphics.w wVar2 = wVar;
                                boolean z211 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                                if (((androidx.compose.ui.platform.v1) ((v2) i0Var11.k(androidx.compose.ui.platform.i1.u))).a()) {
                                    i1 i1Var7 = i1Var5;
                                    if (i1Var7.b()) {
                                        androidx.compose.ui.text.input.y yVar9 = yVar;
                                        if (androidx.compose.ui.text.a1.c(yVar9.b) && z211) {
                                            i0Var11.j0(-707487962);
                                            androidx.compose.ui.text.h hVar6 = yVar9.f8540a;
                                            androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar9.b);
                                            boolean zI12 = i0Var11.i(jVar5);
                                            Object objU20 = i0Var11.U();
                                            if (zI12 || objU20 == w0Var3) {
                                                objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                                i0Var11.t0(objU20);
                                            }
                                            androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var11);
                                            boolean zI13 = i0Var11.i(jVar5);
                                            androidx.compose.ui.text.input.r rVar9 = rVar2;
                                            boolean zI14 = i0Var11.i(rVar9) | zI13 | i0Var11.g(yVar9) | i0Var11.i(i1Var7) | i0Var11.g(wVar2);
                                            Object objU21 = i0Var11.U();
                                            if (zI14 || objU21 == w0Var3) {
                                                r1 r1Var = new r1(jVar5, rVar9, yVar9, i1Var7, wVar2);
                                                i0Var11.t0(r1Var);
                                                objU21 = r1Var;
                                            }
                                            objC = androidx.compose.ui.draw.h.c(qVar10, (Function1) objU21);
                                            i0Var11.s(false);
                                        } else {
                                            i0Var11.j0(-705473241);
                                            i0Var11.s(false);
                                            objC = androidx.compose.ui.n.b;
                                        }
                                    } else {
                                        i0Var11.j0(-705473241);
                                        i0Var11.s(false);
                                        objC = androidx.compose.ui.n.b;
                                    }
                                } else {
                                    i0Var11.j0(-705473241);
                                    i0Var11.s(false);
                                    objC = androidx.compose.ui.n.b;
                                }
                                i0Var11.s(false);
                                return objC;
                            }
                        });
                    } else {
                        qVarA2 = nVar;
                    }
                    zI3 = i0Var4.i(p0Var4);
                    objU9 = i0Var4.U();
                    if (zI3) {
                        objU9 = new a0(p0Var4, 0);
                        i0Var4.t0(objU9);
                    } else {
                        objU9 = new a0(p0Var4, 0);
                        i0Var4.t0(objU9);
                    }
                    androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
                    boolean zI12 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
                    if (i15 == 4) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    z22 = zI12 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
                    objU10 = i0Var4.U();
                    if (z22) {
                        objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                i1 i1Var7 = i1Var5;
                                if (i1Var7.b()) {
                                    androidx.work.impl.model.c cVar10 = i1Var7.f4758d;
                                    i0 i0Var11 = i1Var7.v;
                                    i0 i0Var12 = i1Var7.w;
                                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                    e0 e0Var = new e0(1, cVar10, i0Var11, ref$ObjectRef);
                                    androidx.compose.ui.text.input.z zVar4 = zVar2;
                                    androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                    tVar.f(yVar, jVar, e0Var, i0Var12);
                                    androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                    zVar4.b.set(f0Var2);
                                    ref$ObjectRef.f87429a = f0Var2;
                                    i1Var7.f4759e = f0Var2;
                                }
                                return new p0();
                            }
                        };
                        i0Var4.t0(objU10);
                    } else {
                        objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                i1 i1Var7 = i1Var5;
                                if (i1Var7.b()) {
                                    androidx.work.impl.model.c cVar10 = i1Var7.f4758d;
                                    i0 i0Var11 = i1Var7.v;
                                    i0 i0Var12 = i1Var7.w;
                                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                    e0 e0Var = new e0(1, cVar10, i0Var11, ref$ObjectRef);
                                    androidx.compose.ui.text.input.z zVar4 = zVar2;
                                    androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                    tVar.f(yVar, jVar, e0Var, i0Var12);
                                    androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                    zVar4.b.set(f0Var2);
                                    ref$ObjectRef.f87429a = f0Var2;
                                    i1Var7.f4759e = f0Var2;
                                }
                                return new p0();
                            }
                        };
                        i0Var4.t0(objU10);
                    }
                    androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
                    final Function1 i0Var11 = i1Var5.v;
                    if (i2 == 1) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    final int i19 = jVar.f8518e;
                    androidx.compose.ui.q qVarA13 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                            i0Var12.j0(851809892);
                            Object objU19 = i0Var12.U();
                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                            if (objU19 == w0Var3) {
                                objU19 = new androidx.compose.foundation.text.selection.b1();
                                i0Var12.t0(objU19);
                            }
                            androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                            Object objU20 = i0Var12.U();
                            if (objU20 == w0Var3) {
                                objU20 = new u0();
                                i0Var12.t0(objU20);
                            }
                            w1 w1Var = new w1(i1Var5, p0Var4, yVar, z26, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var11, i19);
                            boolean zI13 = i0Var12.i(w1Var);
                            Object objU21 = i0Var12.U();
                            if (zI13 || objU21 == w0Var3) {
                                TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                                i0Var12.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                                objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                            }
                            androidx.compose.ui.q qVarA14 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                            i0Var12.s(false);
                            return qVarA14;
                        }
                    });
                    i12 = jVar.f8517d;
                    if (i12 == 7) {
                        z24 = false;
                    } else {
                        z24 = true;
                    }
                    boolean zBooleanValue3 = ((Boolean) h1Var.getValue()).booleanValue();
                    zH = i0Var4.h(z24) | i0Var4.i(bVar2);
                    objU11 = i0Var4.U();
                    if (zH) {
                        objU11 = new c0(z24, bVar2, 0);
                        i0Var4.t0(objU11);
                    } else {
                        objU11 = new c0(z24, bVar2, 0);
                        i0Var4.t0(objU11);
                    }
                    androidx.compose.ui.q qVarA14 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue3, z24, (Function0) objU11);
                    b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
                    j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
                    if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                        b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                    }
                    zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
                    objU12 = i0Var4.U();
                    if (zI4) {
                        objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                        i0Var4.t0(objU12);
                    } else {
                        objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                        i0Var4.t0(objU12);
                    }
                    i13 = 0;
                    final i2 i2Var4 = i2Var;
                    androidx.compose.ui.q qVarA15 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA14).then(qVar9), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA13), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            i2 i2Var5 = i2Var4;
                            androidx.compose.runtime.h1 h1Var2 = i2Var5.f4773f;
                            ((Integer) obj3).getClass();
                            androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                            i0Var12.j0(-2137546592);
                            boolean z211 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var12.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                            boolean zG8 = i0Var12.g(i2Var5);
                            Object objU19 = i0Var12.U();
                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                            if (zG8 || objU19 == w0Var3) {
                                objU19 = new androidx.compose.foundation.w(i2Var5, 2);
                                i0Var12.t0(objU19);
                            }
                            androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var12);
                            Object objU20 = i0Var12.U();
                            if (objU20 == w0Var3) {
                                androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                                i0Var12.t0(lVar2);
                                objU20 = lVar2;
                            }
                            androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                            boolean zG9 = i0Var12.g(f1Var2) | i0Var12.g(i2Var5);
                            Object objU21 = i0Var12.U();
                            if (zG9 || objU21 == w0Var3) {
                                objU21 = new g2(f1Var2, i2Var5);
                                i0Var12.t0(objU21);
                            }
                            androidx.compose.ui.q qVarB7 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var5.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z211, lVar);
                            i0Var12.s(false);
                            return qVarB7;
                        }
                    }).then(qVarD2).then(cVar9), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
                    if (z2) {
                        i13 = 1;
                    }
                    if (i13 == 0) {
                        qVarA3 = nVar;
                    } else {
                        qVarA3 = nVar;
                    }
                    final boolean z211 = i13;
                    final androidx.compose.ui.q qVar10 = qVarA3;
                    androidx.compose.runtime.i0 i0Var12 = i0Var4;
                    final androidx.compose.ui.unit.d dVar7 = dVar2;
                    final androidx.compose.foundation.relocation.c cVar10 = cVar4;
                    final androidx.compose.ui.q qVar11 = qVarA2;
                    Function2 function15 = new Function2() { // from class: androidx.compose.foundation.text.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) mVar3;
                            if (i0Var13.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final i1 i1Var7 = i1Var5;
                                final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                                final int i110 = i3;
                                final int i111 = i2;
                                final i2 i2Var5 = i2Var4;
                                final androidx.compose.ui.text.input.y yVar9 = yVar;
                                final androidx.compose.ui.graphics.a aVar2 = aVar;
                                final androidx.compose.ui.q qVar12 = qVar11;
                                final androidx.compose.ui.q qVar13 = qVarA12;
                                final androidx.compose.ui.q qVar14 = qVarB6;
                                final androidx.compose.ui.q qVar15 = qVar10;
                                final androidx.compose.foundation.relocation.c cVar11 = cVar10;
                                final androidx.compose.foundation.text.selection.p0 p0Var14 = p0Var4;
                                final boolean z30 = z211;
                                final boolean z31 = z3;
                                final Function1 function16 = function2;
                                final androidx.compose.ui.text.input.r rVar9 = rVar2;
                                final androidx.compose.ui.unit.d dVar8 = dVar7;
                                cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        androidx.compose.ui.q u2Var;
                                        androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) mVar4;
                                        if (i0Var14.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            final i1 i1Var8 = i1Var7;
                                            androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                            int i20 = i110;
                                            final int i21 = i111;
                                            x.c(i20, i21);
                                            androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                            if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                                qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                            }
                                            boolean zI13 = i0Var14.i(i1Var8);
                                            Object objU19 = i0Var14.U();
                                            if (zI13 || objU19 == androidx.compose.runtime.l.f6605a) {
                                                objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                                i0Var14.t0(objU19);
                                            }
                                            Function0 function0 = (Function0) objU19;
                                            i2 i2Var6 = i2Var5;
                                            Orientation orientation2 = (Orientation) ((w2) i2Var6.f4773f).getValue();
                                            final androidx.compose.ui.text.input.y yVar10 = yVar9;
                                            long j7 = yVar10.b;
                                            int i22 = androidx.compose.ui.text.a1.f8308c;
                                            int iF = (int) (j7 >> 32);
                                            long j8 = i2Var6.f4772e;
                                            if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                                iF = androidx.compose.ui.text.a1.f(j7);
                                            }
                                            i2Var6.f4772e = yVar10.b;
                                            androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar10.f8540a);
                                            int i23 = e2.f4695a[orientation2.ordinal()];
                                            if (i23 == 1) {
                                                u2Var = new u2(i2Var6, iF, g0VarA2, function0);
                                            } else {
                                                if (i23 != 2) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                u2Var = new a1(i2Var6, iF, g0VarA2, function0);
                                            }
                                            androidx.compose.ui.q qVarA16 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar12).then(qVar13).then(new k2(b1Var5)).then(qVar14).then(qVar15), cVar11);
                                            final androidx.compose.foundation.text.selection.p0 p0Var15 = p0Var14;
                                            final boolean z32 = z30;
                                            final boolean z33 = z31;
                                            final Function1 function17 = function16;
                                            final androidx.compose.ui.text.input.r rVar10 = rVar9;
                                            final androidx.compose.ui.unit.d dVar9 = dVar8;
                                            androidx.compose.foundation.text.selection.y.a(qVarA16, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                                /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj5, Object obj6) {
                                                    boolean z34;
                                                    androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) mVar5;
                                                    if (i0Var15.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        i1 i1Var9 = i1Var8;
                                                        n0 n0Var = new n0(i1Var9, function17, yVar10, rVar10, dVar9, i21);
                                                        int iHashCode = Long.hashCode(i0Var15.T);
                                                        androidx.compose.runtime.internal.k kVarM = i0Var15.m();
                                                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var15, androidx.compose.ui.n.b);
                                                        androidx.compose.ui.node.g.N0.getClass();
                                                        Function0 function18 = androidx.compose.ui.node.f.b;
                                                        i0Var15.n0();
                                                        if (i0Var15.S) {
                                                            i0Var15.l(function18);
                                                        } else {
                                                            i0Var15.w0();
                                                        }
                                                        androidx.compose.runtime.j.r(i0Var15, n0Var, androidx.compose.ui.node.f.f7797g);
                                                        androidx.compose.runtime.j.r(i0Var15, kVarM, androidx.compose.ui.node.f.f7796f);
                                                        androidx.compose.runtime.j.r(i0Var15, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                        androidx.compose.runtime.j.q(i0Var15, androidx.compose.ui.node.f.f7801k);
                                                        androidx.compose.runtime.j.r(i0Var15, qVarD, androidx.compose.ui.node.f.f7794d);
                                                        i0Var15.s(true);
                                                        HandleState handleStateA = i1Var9.a();
                                                        HandleState handleState = HandleState.None;
                                                        boolean z35 = z32;
                                                        if (handleStateA != handleState && i1Var9.c() != null) {
                                                            androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                            c0VarC.getClass();
                                                            z34 = c0VarC.f() && z35;
                                                        }
                                                        androidx.compose.foundation.text.selection.p0 p0Var16 = p0Var15;
                                                        t0.h(p0Var16, z34, i0Var15, 0);
                                                        if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                            i0Var15.j0(-714666198);
                                                            t0.i(p0Var16, i0Var15, 0);
                                                            i0Var15.s(false);
                                                        } else {
                                                            i0Var15.j0(-714589318);
                                                            i0Var15.s(false);
                                                        }
                                                    } else {
                                                        i0Var15.c0();
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            }, i0Var14), i0Var14, 48);
                                        } else {
                                            i0Var14.c0();
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var13), i0Var13, 6);
                            } else {
                                i0Var13.c0();
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var = i0Var12;
                    f(qVarA15, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function15, i0Var), i0Var, 384);
                } else {
                    cVar2.b = new androidx.compose.ui.text.input.g(hVar2, j6);
                    z5 = true;
                }
                z6 = false;
                if (a1Var == null) {
                    androidx.compose.ui.text.input.g gVar3 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar3.f8509d = -1;
                    gVar3.f8510e = -1;
                    i1Var2 = i1Var6;
                } else {
                    i1Var2 = i1Var6;
                    j2 = a1Var.f8309a;
                    if (!androidx.compose.ui.text.a1.c(j2)) {
                        ((androidx.compose.ui.text.input.g) cVar2.b).e(androidx.compose.ui.text.a1.f(j2), androidx.compose.ui.text.a1.e(j2));
                    }
                }
                if (z5) {
                    androidx.compose.ui.text.input.g gVar4 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar4.f8509d = -1;
                    gVar4.f8510e = -1;
                    yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
                } else {
                    androidx.compose.ui.text.input.g gVar5 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar5.f8509d = -1;
                    gVar5.f8510e = -1;
                    yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
                }
                yVar2 = (androidx.compose.ui.text.input.y) cVar2.f12620a;
                cVar2.f12620a = yVarA;
                if (f0Var != null) {
                    f0Var.a(yVar2, yVarA);
                }
                objU = i0Var6.U();
                if (objU == w0Var2) {
                    objU = new s2();
                    i0Var3 = i0Var6;
                    i0Var3.t0(objU);
                } else {
                    i0Var3 = i0Var6;
                }
                s2Var = (s2) objU;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (s2Var.f5042e) {
                    s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                    s2Var.a(yVar);
                } else {
                    l2 = s2Var.f5041d;
                    if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                        s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                        s2Var.a(yVar);
                    }
                }
                objU2 = i0Var3.U();
                if (objU2 == w0Var2) {
                    objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                    i0Var3.t0(objU2);
                }
                d0Var = (kotlinx.coroutines.d0) objU2;
                objU3 = i0Var3.U();
                if (objU3 == w0Var2) {
                    objU3 = new androidx.compose.foundation.relocation.c();
                    i0Var3.t0(objU3);
                }
                cVar3 = (androidx.compose.foundation.relocation.c) objU3;
                objU4 = i0Var3.U();
                if (objU4 == w0Var2) {
                    objU4 = new androidx.compose.foundation.text.selection.p0(s2Var);
                    i0Var3.t0(objU4);
                }
                p0Var = (androidx.compose.foundation.text.selection.p0) objU4;
                p0Var.b = rVar5;
                i1Var3 = i1Var2;
                p0Var.f5194c = i1Var3.v;
                p0Var.f5195d = i1Var3;
                ((w2) p0Var.f5196e).setValue(yVar);
                p0Var.v = new androidx.compose.ui.text.a1(j6);
                p0Var.f5198g = (androidx.compose.ui.platform.b1) i0Var3.k(androidx.compose.ui.platform.i1.f8064f);
                p0Var.f5199h = d0Var;
                p0Var.f5201j = (androidx.compose.ui.hapticfeedback.a) i0Var3.k(androidx.compose.ui.platform.i1.f8070l);
                p0Var.f5202k = rVar3;
                final boolean z212 = !z3;
                ((w2) p0Var.f5203l).setValue(Boolean.valueOf(z212));
                ((w2) p0Var.f5204m).setValue(Boolean.valueOf(z2));
                i0Var3.j0(1966756105);
                selectedTextType = SelectedTextType.EditableText;
                bVar = b1Var2.f8379a.f8642k;
                z2 z2Var2 = androidx.compose.foundation.text.selection.r.f5209a;
                i0Var3.j0(430530635);
                if (Build.VERSION.SDK_INT < 28) {
                    z7 = false;
                    i0Var3.s(false);
                    mVar2 = null;
                } else {
                    context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                    coroutineContext = (CoroutineContext) i0Var3.k(androidx.compose.foundation.text.selection.r.f5209a);
                    zG = i0Var3.g(coroutineContext) | i0Var3.g(context) | i0Var3.g(bVar);
                    objU5 = i0Var3.U();
                    if (zG) {
                        androidx.compose.foundation.text.selection.r.b.getClass();
                        objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                        i0Var3.t0(objU5);
                    } else {
                        androidx.compose.foundation.text.selection.r.b.getClass();
                        objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                        i0Var3.t0(objU5);
                    }
                    mVar2 = (androidx.compose.foundation.text.selection.m) objU5;
                    z7 = false;
                    i0Var3.s(false);
                }
                p0Var.f5200i = mVar2;
                i0Var3.s(z7);
                i1Var3.b();
                boolean zI13 = i0Var3.i(i1Var3);
                i8 = i14 & 7168;
                if (i8 == 2048) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                boolean z213 = zI13 | z8;
                if ((i14 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z214 = z9 | z213;
                zVar = zVar3;
                boolean zI14 = z214 | i0Var3.i(zVar);
                if (i15 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zI14 | z10;
                i9 = (i14 & 112) ^ 48;
                if (i9 > 32) {
                }
                z12 = z11;
                if ((i14 & 48) != 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zI = z12 | z13 | i0Var3.i(rVar5) | i0Var3.i(d0Var) | i0Var3.i(cVar3) | i0Var3.i(p0Var);
                objU6 = i0Var3.U();
                if (zI) {
                    i10 = 32;
                    i0Var4 = i0Var3;
                    i1Var4 = i1Var3;
                    jVar3 = jVar;
                    Function1 function16 = new Function1() { // from class: androidx.compose.foundation.text.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m2 m2VarD;
                            FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                            i1 i1Var7 = i1Var4;
                            if (i1Var7.b() == focusStateImpl.isFocused()) {
                                return Unit.f87273a;
                            }
                            ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                            boolean zB = i1Var7.b();
                            androidx.compose.ui.text.input.y yVar9 = yVar;
                            androidx.compose.ui.text.input.r rVar9 = rVar5;
                            if (zB && z2 && !z3) {
                                t0.p(zVar, i1Var7, yVar9, jVar3, rVar9);
                            } else {
                                t0.n(i1Var7);
                            }
                            if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar9, i1Var7, m2VarD, rVar9, null), 3);
                            }
                            if (!focusStateImpl.isFocused()) {
                                p0Var.g(null);
                            }
                            return Unit.f87273a;
                        }
                    };
                    z14 = z2;
                    p0Var2 = p0Var;
                    rVar = rVar5;
                    cVar4 = cVar3;
                    yVar3 = yVar;
                    i0Var4.t0(function16);
                    objU6 = function16;
                } else {
                    i10 = 32;
                    i0Var4 = i0Var3;
                    i1Var4 = i1Var3;
                    jVar3 = jVar;
                    Function1 function17 = new Function1() { // from class: androidx.compose.foundation.text.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m2 m2VarD;
                            FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                            i1 i1Var7 = i1Var4;
                            if (i1Var7.b() == focusStateImpl.isFocused()) {
                                return Unit.f87273a;
                            }
                            ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                            boolean zB = i1Var7.b();
                            androidx.compose.ui.text.input.y yVar9 = yVar;
                            androidx.compose.ui.text.input.r rVar9 = rVar5;
                            if (zB && z2 && !z3) {
                                t0.p(zVar, i1Var7, yVar9, jVar3, rVar9);
                            } else {
                                t0.n(i1Var7);
                            }
                            if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar9, i1Var7, m2VarD, rVar9, null), 3);
                            }
                            if (!focusStateImpl.isFocused()) {
                                p0Var.g(null);
                            }
                            return Unit.f87273a;
                        }
                    };
                    z14 = z2;
                    p0Var2 = p0Var;
                    rVar = rVar5;
                    cVar4 = cVar3;
                    yVar3 = yVar;
                    i0Var4.t0(function17);
                    objU6 = function17;
                }
                nVar = androidx.compose.ui.n.b;
                qVarM = androidx.compose.foundation.p.m(androidx.compose.ui.focus.c.b(androidx.compose.ui.focus.t.c(nVar, rVar3), (Function1) objU6), z14, lVar);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                h1VarW = androidx.compose.runtime.t.w(Boolean.valueOf(z15), i0Var4);
                Unit unit3 = Unit.f87273a;
                boolean zG8 = i0Var4.g(h1VarW) | i0Var4.i(i1Var4) | i0Var4.i(zVar) | i0Var4.i(p0Var2);
                if (i9 > i10) {
                    qVar2 = qVarM;
                    if ((r5 & 48) != i10) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                } else {
                    qVar2 = qVarM;
                    if ((r5 & 48) != i10) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                }
                z17 = zG8 | z16;
                objU7 = i0Var4.U();
                if (z17) {
                    androidx.compose.foundation.text.selection.p0 p0Var14 = p0Var2;
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var14, jVar, null);
                    h1Var = h1VarW;
                    p0Var2 = p0Var14;
                    zVar = zVar;
                    i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                } else if (objU7 == w0Var2) {
                    w0Var2 = w0Var2;
                    androidx.compose.foundation.text.selection.p0 p0Var15 = p0Var2;
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var15, jVar, null);
                    h1Var = h1VarW;
                    p0Var2 = p0Var15;
                    zVar = zVar;
                    i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                } else {
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = objU7;
                    h1Var = h1VarW;
                }
                androidx.compose.runtime.j.g(i0Var4, unit3, (Function2) coreTextFieldKt$CoreTextField$5$1);
                qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
                final androidx.compose.foundation.text.selection.p0 p0Var16 = p0Var2;
                final androidx.compose.ui.focus.r rVar9 = rVar3;
                rVar2 = rVar;
                zVar2 = zVar;
                function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.platform.f2 f2Var2;
                        androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                        i1 i1Var7 = i1Var4;
                        if (!i1Var7.b()) {
                            androidx.compose.ui.focus.r.a(rVar9);
                        } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                            ((androidx.compose.ui.platform.j1) f2Var2).b();
                        }
                        if (i1Var7.b() && z2) {
                            if (i1Var7.a() != HandleState.Selection) {
                                m2 m2VarD = i1Var7.d();
                                if (m2VarD != null) {
                                    long j7 = bVar3.f6991a;
                                    androidx.work.impl.model.c cVar11 = i1Var7.f4758d;
                                    i0 i0Var13 = i1Var7.v;
                                    int iA = rVar2.a(m2VarD.b(j7, true));
                                    i0Var13.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar11.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                    if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                        ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                    }
                                }
                            } else {
                                p0Var16.g(bVar3);
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                p0Var3 = p0Var16;
                if (z2) {
                    i11 = 0;
                    qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
                } else {
                    i11 = 0;
                }
                androidx.compose.ui.q qVarB7 = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
                androidx.compose.ui.input.pointer.n.f7551a.getClass();
                androidx.compose.ui.q qVarD3 = com.google.android.play.core.appupdate.b.D0(qVarB7, androidx.compose.ui.input.pointer.p.b);
                final androidx.compose.ui.q qVarA16 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
                boolean zI15 = i0Var4.i(i1Var4);
                if (i8 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zG9 = zI15 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
                if (i15 == 4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                zI2 = zG9 | z19 | i0Var4.i(rVar2);
                objU8 = i0Var4.U();
                if (zI2) {
                    final androidx.compose.ui.text.input.y yVar9 = yVar3;
                    Function1 function18 = new Function1() { // from class: androidx.compose.foundation.text.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.text.input.f0 f0Var2;
                            androidx.compose.ui.layout.c0 c0Var;
                            androidx.compose.ui.layout.c0 c0Var2;
                            i1 i1Var7 = i1Var4;
                            androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                            androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                            i1Var7.f4762h = c0Var3;
                            m2 m2VarD = i1Var7.d();
                            if (m2VarD != null) {
                                m2VarD.b = c0Var3;
                            }
                            if (z2) {
                                HandleState handleStateA = i1Var7.a();
                                HandleState handleState = HandleState.Selection;
                                androidx.compose.foundation.text.selection.p0 p0Var17 = p0Var3;
                                androidx.compose.ui.text.input.y yVar10 = yVar9;
                                if (handleStateA == handleState) {
                                    if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                        p0Var17.s();
                                    } else {
                                        p0Var17.p();
                                    }
                                    ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, true)));
                                    ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, false)));
                                    ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar10.b)));
                                } else if (i1Var7.a() == HandleState.Cursor) {
                                    ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, true)));
                                }
                                androidx.compose.ui.text.input.r rVar10 = rVar2;
                                t0.o(i1Var7, yVar10, rVar10);
                                m2 m2VarD2 = i1Var7.d();
                                if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                    androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                    t1 t1Var = new t1(c0Var, 0);
                                    androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                    androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                    if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                        f0Var2.b.g(yVar10, rVar10, x0Var, t1Var, cVarN0, cVarG);
                                    }
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    p0Var3 = p0Var3;
                    i0Var4.t0(function18);
                    objU8 = function18;
                } else {
                    final androidx.compose.ui.text.input.y yVar10 = yVar3;
                    Function1 function19 = new Function1() { // from class: androidx.compose.foundation.text.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.text.input.f0 f0Var2;
                            androidx.compose.ui.layout.c0 c0Var;
                            androidx.compose.ui.layout.c0 c0Var2;
                            i1 i1Var7 = i1Var4;
                            androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                            androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                            i1Var7.f4762h = c0Var3;
                            m2 m2VarD = i1Var7.d();
                            if (m2VarD != null) {
                                m2VarD.b = c0Var3;
                            }
                            if (z2) {
                                HandleState handleStateA = i1Var7.a();
                                HandleState handleState = HandleState.Selection;
                                androidx.compose.foundation.text.selection.p0 p0Var17 = p0Var3;
                                androidx.compose.ui.text.input.y yVar11 = yVar10;
                                if (handleStateA == handleState) {
                                    if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                        p0Var17.s();
                                    } else {
                                        p0Var17.p();
                                    }
                                    ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, true)));
                                    ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, false)));
                                    ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar11.b)));
                                } else if (i1Var7.a() == HandleState.Cursor) {
                                    ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var17, true)));
                                }
                                androidx.compose.ui.text.input.r rVar10 = rVar2;
                                t0.o(i1Var7, yVar11, rVar10);
                                m2 m2VarD2 = i1Var7.d();
                                if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                    androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                    t1 t1Var = new t1(c0Var, 0);
                                    androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                    androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                    if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                        f0Var2.b.g(yVar11, rVar10, x0Var, t1Var, cVarN0, cVarG);
                                    }
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    p0Var3 = p0Var3;
                    i0Var4.t0(function19);
                    objU8 = function19;
                }
                final androidx.compose.ui.q qVarB8 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
                i1Var5 = i1Var4;
                p0Var4 = p0Var3;
                androidx.compose.ui.q qVar12 = qVar2;
                androidx.compose.foundation.text.input.internal.c cVar11 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
                if (!z2) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                if (z20) {
                    qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                        /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Object objC;
                            androidx.compose.ui.q qVar13 = (androidx.compose.ui.q) obj;
                            ((Integer) obj3).getClass();
                            androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                            i0Var13.j0(-84507373);
                            boolean zBooleanValue4 = ((Boolean) i0Var13.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                            boolean zH2 = i0Var13.h(zBooleanValue4);
                            Object objU19 = i0Var13.U();
                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                            if (zH2 || objU19 == w0Var3) {
                                objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue4);
                                i0Var13.t0(objU19);
                            }
                            androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                            androidx.compose.ui.graphics.w wVar2 = wVar;
                            boolean z215 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                            if (((androidx.compose.ui.platform.v1) ((v2) i0Var13.k(androidx.compose.ui.platform.i1.u))).a()) {
                                i1 i1Var7 = i1Var5;
                                if (i1Var7.b()) {
                                    androidx.compose.ui.text.input.y yVar11 = yVar;
                                    if (androidx.compose.ui.text.a1.c(yVar11.b) && z215) {
                                        i0Var13.j0(-707487962);
                                        androidx.compose.ui.text.h hVar6 = yVar11.f8540a;
                                        androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar11.b);
                                        boolean zI16 = i0Var13.i(jVar5);
                                        Object objU20 = i0Var13.U();
                                        if (zI16 || objU20 == w0Var3) {
                                            objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                            i0Var13.t0(objU20);
                                        }
                                        androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var13);
                                        boolean zI17 = i0Var13.i(jVar5);
                                        androidx.compose.ui.text.input.r rVar10 = rVar2;
                                        boolean zI18 = i0Var13.i(rVar10) | zI17 | i0Var13.g(yVar11) | i0Var13.i(i1Var7) | i0Var13.g(wVar2);
                                        Object objU21 = i0Var13.U();
                                        if (zI18 || objU21 == w0Var3) {
                                            r1 r1Var = new r1(jVar5, rVar10, yVar11, i1Var7, wVar2);
                                            i0Var13.t0(r1Var);
                                            objU21 = r1Var;
                                        }
                                        objC = androidx.compose.ui.draw.h.c(qVar13, (Function1) objU21);
                                        i0Var13.s(false);
                                    } else {
                                        i0Var13.j0(-705473241);
                                        i0Var13.s(false);
                                        objC = androidx.compose.ui.n.b;
                                    }
                                } else {
                                    i0Var13.j0(-705473241);
                                    i0Var13.s(false);
                                    objC = androidx.compose.ui.n.b;
                                }
                            } else {
                                i0Var13.j0(-705473241);
                                i0Var13.s(false);
                                objC = androidx.compose.ui.n.b;
                            }
                            i0Var13.s(false);
                            return objC;
                        }
                    });
                } else {
                    qVarA2 = nVar;
                }
                zI3 = i0Var4.i(p0Var4);
                objU9 = i0Var4.U();
                if (zI3) {
                    objU9 = new a0(p0Var4, 0);
                    i0Var4.t0(objU9);
                } else {
                    objU9 = new a0(p0Var4, 0);
                    i0Var4.t0(objU9);
                }
                androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
                boolean zI16 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
                if (i15 == 4) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = zI16 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
                objU10 = i0Var4.U();
                if (z22) {
                    objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            i1 i1Var7 = i1Var5;
                            if (i1Var7.b()) {
                                androidx.work.impl.model.c cVar12 = i1Var7.f4758d;
                                i0 i0Var13 = i1Var7.v;
                                i0 i0Var14 = i1Var7.w;
                                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                e0 e0Var = new e0(1, cVar12, i0Var13, ref$ObjectRef);
                                androidx.compose.ui.text.input.z zVar4 = zVar2;
                                androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                tVar.f(yVar, jVar, e0Var, i0Var14);
                                androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                zVar4.b.set(f0Var2);
                                ref$ObjectRef.f87429a = f0Var2;
                                i1Var7.f4759e = f0Var2;
                            }
                            return new p0();
                        }
                    };
                    i0Var4.t0(objU10);
                } else {
                    objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            i1 i1Var7 = i1Var5;
                            if (i1Var7.b()) {
                                androidx.work.impl.model.c cVar12 = i1Var7.f4758d;
                                i0 i0Var13 = i1Var7.v;
                                i0 i0Var14 = i1Var7.w;
                                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                e0 e0Var = new e0(1, cVar12, i0Var13, ref$ObjectRef);
                                androidx.compose.ui.text.input.z zVar4 = zVar2;
                                androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                tVar.f(yVar, jVar, e0Var, i0Var14);
                                androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                zVar4.b.set(f0Var2);
                                ref$ObjectRef.f87429a = f0Var2;
                                i1Var7.f4759e = f0Var2;
                            }
                            return new p0();
                        }
                    };
                    i0Var4.t0(objU10);
                }
                androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
                final Function1 i0Var13 = i1Var5.v;
                if (i2 == 1) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                final int i110 = jVar.f8518e;
                androidx.compose.ui.q qVarA17 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                        i0Var14.j0(851809892);
                        Object objU19 = i0Var14.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (objU19 == w0Var3) {
                            objU19 = new androidx.compose.foundation.text.selection.b1();
                            i0Var14.t0(objU19);
                        }
                        androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                        Object objU20 = i0Var14.U();
                        if (objU20 == w0Var3) {
                            objU20 = new u0();
                            i0Var14.t0(objU20);
                        }
                        w1 w1Var = new w1(i1Var5, p0Var4, yVar, z212, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var13, i110);
                        boolean zI17 = i0Var14.i(w1Var);
                        Object objU21 = i0Var14.U();
                        if (zI17 || objU21 == w0Var3) {
                            TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                            i0Var14.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                            objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                        }
                        androidx.compose.ui.q qVarA18 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                        i0Var14.s(false);
                        return qVarA18;
                    }
                });
                i12 = jVar.f8517d;
                if (i12 == 7) {
                    z24 = false;
                } else {
                    z24 = true;
                }
                boolean zBooleanValue4 = ((Boolean) h1Var.getValue()).booleanValue();
                zH = i0Var4.h(z24) | i0Var4.i(bVar2);
                objU11 = i0Var4.U();
                if (zH) {
                    objU11 = new c0(z24, bVar2, 0);
                    i0Var4.t0(objU11);
                } else {
                    objU11 = new c0(z24, bVar2, 0);
                    i0Var4.t0(objU11);
                }
                androidx.compose.ui.q qVarA18 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue4, z24, (Function0) objU11);
                b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
                j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
                if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                    b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                }
                zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
                objU12 = i0Var4.U();
                if (zI4) {
                    objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                    i0Var4.t0(objU12);
                } else {
                    objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                    i0Var4.t0(objU12);
                }
                i13 = 0;
                final i2 i2Var5 = i2Var;
                androidx.compose.ui.q qVarA19 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA18).then(qVar12), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA17), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        i2 i2Var6 = i2Var5;
                        androidx.compose.runtime.h1 h1Var2 = i2Var6.f4773f;
                        ((Integer) obj3).getClass();
                        androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                        i0Var14.j0(-2137546592);
                        boolean z215 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var14.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                        boolean zG10 = i0Var14.g(i2Var6);
                        Object objU19 = i0Var14.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (zG10 || objU19 == w0Var3) {
                            objU19 = new androidx.compose.foundation.w(i2Var6, 2);
                            i0Var14.t0(objU19);
                        }
                        androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var14);
                        Object objU20 = i0Var14.U();
                        if (objU20 == w0Var3) {
                            androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                            i0Var14.t0(lVar2);
                            objU20 = lVar2;
                        }
                        androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                        boolean zG11 = i0Var14.g(f1Var2) | i0Var14.g(i2Var6);
                        Object objU21 = i0Var14.U();
                        if (zG11 || objU21 == w0Var3) {
                            objU21 = new g2(f1Var2, i2Var6);
                            i0Var14.t0(objU21);
                        }
                        androidx.compose.ui.q qVarB9 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var6.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z215, lVar);
                        i0Var14.s(false);
                        return qVarB9;
                    }
                }).then(qVarD3).then(cVar11), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
                if (z2) {
                    i13 = 1;
                }
                if (i13 == 0) {
                    qVarA3 = nVar;
                } else {
                    qVarA3 = nVar;
                }
                final boolean z215 = i13;
                final androidx.compose.ui.q qVar13 = qVarA3;
                androidx.compose.runtime.i0 i0Var14 = i0Var4;
                final androidx.compose.ui.unit.d dVar8 = dVar2;
                final androidx.compose.foundation.relocation.c cVar12 = cVar4;
                final androidx.compose.ui.q qVar14 = qVarA2;
                Function2 function110 = new Function2() { // from class: androidx.compose.foundation.text.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) mVar3;
                        if (i0Var15.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final i1 i1Var7 = i1Var5;
                            final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                            final int i111 = i3;
                            final int i112 = i2;
                            final i2 i2Var6 = i2Var5;
                            final androidx.compose.ui.text.input.y yVar11 = yVar;
                            final androidx.compose.ui.graphics.a aVar2 = aVar;
                            final androidx.compose.ui.q qVar15 = qVar14;
                            final androidx.compose.ui.q qVar16 = qVarA16;
                            final androidx.compose.ui.q qVar17 = qVarB8;
                            final androidx.compose.ui.q qVar18 = qVar13;
                            final androidx.compose.foundation.relocation.c cVar13 = cVar12;
                            final androidx.compose.foundation.text.selection.p0 p0Var17 = p0Var4;
                            final boolean z30 = z215;
                            final boolean z31 = z3;
                            final Function1 function111 = function2;
                            final androidx.compose.ui.text.input.r rVar10 = rVar2;
                            final androidx.compose.ui.unit.d dVar9 = dVar8;
                            cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    androidx.compose.ui.q u2Var;
                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                    int iIntValue2 = ((Integer) obj4).intValue();
                                    androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) mVar4;
                                    if (i0Var16.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        final i1 i1Var8 = i1Var7;
                                        androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                        int i20 = i111;
                                        final int i21 = i112;
                                        x.c(i20, i21);
                                        androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                        if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                            qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                        }
                                        boolean zI17 = i0Var16.i(i1Var8);
                                        Object objU19 = i0Var16.U();
                                        if (zI17 || objU19 == androidx.compose.runtime.l.f6605a) {
                                            objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                            i0Var16.t0(objU19);
                                        }
                                        Function0 function0 = (Function0) objU19;
                                        i2 i2Var7 = i2Var6;
                                        Orientation orientation2 = (Orientation) ((w2) i2Var7.f4773f).getValue();
                                        final androidx.compose.ui.text.input.y yVar12 = yVar11;
                                        long j7 = yVar12.b;
                                        int i22 = androidx.compose.ui.text.a1.f8308c;
                                        int iF = (int) (j7 >> 32);
                                        long j8 = i2Var7.f4772e;
                                        if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                            iF = androidx.compose.ui.text.a1.f(j7);
                                        }
                                        i2Var7.f4772e = yVar12.b;
                                        androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar12.f8540a);
                                        int i23 = e2.f4695a[orientation2.ordinal()];
                                        if (i23 == 1) {
                                            u2Var = new u2(i2Var7, iF, g0VarA2, function0);
                                        } else {
                                            if (i23 != 2) {
                                                androidx.work.impl.model.p.j();
                                                return null;
                                            }
                                            u2Var = new a1(i2Var7, iF, g0VarA2, function0);
                                        }
                                        androidx.compose.ui.q qVarA110 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar15).then(qVar16).then(new k2(b1Var5)).then(qVar17).then(qVar18), cVar13);
                                        final androidx.compose.foundation.text.selection.p0 p0Var18 = p0Var17;
                                        final boolean z32 = z30;
                                        final boolean z33 = z31;
                                        final Function1 function112 = function111;
                                        final androidx.compose.ui.text.input.r rVar11 = rVar10;
                                        final androidx.compose.ui.unit.d dVar10 = dVar9;
                                        androidx.compose.foundation.text.selection.y.a(qVarA110, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                            /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj5, Object obj6) {
                                                boolean z34;
                                                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                androidx.compose.runtime.i0 i0Var17 = (androidx.compose.runtime.i0) mVar5;
                                                if (i0Var17.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    i1 i1Var9 = i1Var8;
                                                    n0 n0Var = new n0(i1Var9, function112, yVar12, rVar11, dVar10, i21);
                                                    int iHashCode = Long.hashCode(i0Var17.T);
                                                    androidx.compose.runtime.internal.k kVarM = i0Var17.m();
                                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var17, androidx.compose.ui.n.b);
                                                    androidx.compose.ui.node.g.N0.getClass();
                                                    Function0 function113 = androidx.compose.ui.node.f.b;
                                                    i0Var17.n0();
                                                    if (i0Var17.S) {
                                                        i0Var17.l(function113);
                                                    } else {
                                                        i0Var17.w0();
                                                    }
                                                    androidx.compose.runtime.j.r(i0Var17, n0Var, androidx.compose.ui.node.f.f7797g);
                                                    androidx.compose.runtime.j.r(i0Var17, kVarM, androidx.compose.ui.node.f.f7796f);
                                                    androidx.compose.runtime.j.r(i0Var17, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                    androidx.compose.runtime.j.q(i0Var17, androidx.compose.ui.node.f.f7801k);
                                                    androidx.compose.runtime.j.r(i0Var17, qVarD, androidx.compose.ui.node.f.f7794d);
                                                    i0Var17.s(true);
                                                    HandleState handleStateA = i1Var9.a();
                                                    HandleState handleState = HandleState.None;
                                                    boolean z35 = z32;
                                                    if (handleStateA != handleState && i1Var9.c() != null) {
                                                        androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                        c0VarC.getClass();
                                                        z34 = c0VarC.f() && z35;
                                                    }
                                                    androidx.compose.foundation.text.selection.p0 p0Var19 = p0Var18;
                                                    t0.h(p0Var19, z34, i0Var17, 0);
                                                    if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                        i0Var17.j0(-714666198);
                                                        t0.i(p0Var19, i0Var17, 0);
                                                        i0Var17.s(false);
                                                    } else {
                                                        i0Var17.j0(-714589318);
                                                        i0Var17.s(false);
                                                    }
                                                } else {
                                                    i0Var17.c0();
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, i0Var16), i0Var16, 48);
                                    } else {
                                        i0Var16.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var15), i0Var15, 6);
                        } else {
                            i0Var15.c0();
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var = i0Var14;
                f(qVarA19, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function110, i0Var), i0Var, 384);
            } else {
                jVar2 = jVar4;
            }
            dVar2 = dVar;
            p1Var = new p1(hVar, b1Var2, z, dVar2, hVar3, emptyList);
            if (i1Var6.f4756a != p1Var) {
                i1Var6.p = true;
            }
            i1Var6.f4756a = p1Var;
            cVar2 = i1Var6.f4758d;
            f0Var = i1Var6.f4759e;
            cVar2.getClass();
            a1Var = yVar.f8541c;
            boolean zE3 = Intrinsics.e(a1Var, ((androidx.compose.ui.text.input.g) cVar2.b).c());
            str = ((androidx.compose.ui.text.input.y) cVar2.f12620a).f8540a.b;
            hVar2 = yVar.f8540a;
            if (Intrinsics.e(str, hVar2.b)) {
                cVar2.b = new androidx.compose.ui.text.input.g(hVar2, j6);
                z5 = true;
            } else {
                if (androidx.compose.ui.text.a1.b(((androidx.compose.ui.text.input.y) cVar2.f12620a).b, j6)) {
                    ((androidx.compose.ui.text.input.g) cVar2.b).f(androidx.compose.ui.text.a1.f(j6), androidx.compose.ui.text.a1.e(j6));
                    z6 = true;
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (a1Var == null) {
                    androidx.compose.ui.text.input.g gVar6 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar6.f8509d = -1;
                    gVar6.f8510e = -1;
                    i1Var2 = i1Var6;
                } else {
                    i1Var2 = i1Var6;
                    j2 = a1Var.f8309a;
                    if (!androidx.compose.ui.text.a1.c(j2)) {
                        ((androidx.compose.ui.text.input.g) cVar2.b).e(androidx.compose.ui.text.a1.f(j2), androidx.compose.ui.text.a1.e(j2));
                    }
                }
                if (z5) {
                    androidx.compose.ui.text.input.g gVar7 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar7.f8509d = -1;
                    gVar7.f8510e = -1;
                    yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
                } else {
                    androidx.compose.ui.text.input.g gVar8 = (androidx.compose.ui.text.input.g) cVar2.b;
                    gVar8.f8509d = -1;
                    gVar8.f8510e = -1;
                    yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
                }
                yVar2 = (androidx.compose.ui.text.input.y) cVar2.f12620a;
                cVar2.f12620a = yVarA;
                if (f0Var != null) {
                    f0Var.a(yVar2, yVarA);
                }
                objU = i0Var6.U();
                if (objU == w0Var2) {
                    objU = new s2();
                    i0Var3 = i0Var6;
                    i0Var3.t0(objU);
                } else {
                    i0Var3 = i0Var6;
                }
                s2Var = (s2) objU;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (s2Var.f5042e) {
                    s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                    s2Var.a(yVar);
                } else {
                    l2 = s2Var.f5041d;
                    if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                        s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                        s2Var.a(yVar);
                    }
                }
                objU2 = i0Var3.U();
                if (objU2 == w0Var2) {
                    objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                    i0Var3.t0(objU2);
                }
                d0Var = (kotlinx.coroutines.d0) objU2;
                objU3 = i0Var3.U();
                if (objU3 == w0Var2) {
                    objU3 = new androidx.compose.foundation.relocation.c();
                    i0Var3.t0(objU3);
                }
                cVar3 = (androidx.compose.foundation.relocation.c) objU3;
                objU4 = i0Var3.U();
                if (objU4 == w0Var2) {
                    objU4 = new androidx.compose.foundation.text.selection.p0(s2Var);
                    i0Var3.t0(objU4);
                }
                p0Var = (androidx.compose.foundation.text.selection.p0) objU4;
                p0Var.b = rVar5;
                i1Var3 = i1Var2;
                p0Var.f5194c = i1Var3.v;
                p0Var.f5195d = i1Var3;
                ((w2) p0Var.f5196e).setValue(yVar);
                p0Var.v = new androidx.compose.ui.text.a1(j6);
                p0Var.f5198g = (androidx.compose.ui.platform.b1) i0Var3.k(androidx.compose.ui.platform.i1.f8064f);
                p0Var.f5199h = d0Var;
                p0Var.f5201j = (androidx.compose.ui.hapticfeedback.a) i0Var3.k(androidx.compose.ui.platform.i1.f8070l);
                p0Var.f5202k = rVar3;
                final boolean z216 = !z3;
                ((w2) p0Var.f5203l).setValue(Boolean.valueOf(z216));
                ((w2) p0Var.f5204m).setValue(Boolean.valueOf(z2));
                i0Var3.j0(1966756105);
                selectedTextType = SelectedTextType.EditableText;
                bVar = b1Var2.f8379a.f8642k;
                z2 z2Var3 = androidx.compose.foundation.text.selection.r.f5209a;
                i0Var3.j0(430530635);
                if (Build.VERSION.SDK_INT < 28) {
                    z7 = false;
                    i0Var3.s(false);
                    mVar2 = null;
                } else {
                    context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                    coroutineContext = (CoroutineContext) i0Var3.k(androidx.compose.foundation.text.selection.r.f5209a);
                    zG = i0Var3.g(coroutineContext) | i0Var3.g(context) | i0Var3.g(bVar);
                    objU5 = i0Var3.U();
                    if (zG) {
                        androidx.compose.foundation.text.selection.r.b.getClass();
                        objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                        i0Var3.t0(objU5);
                    } else {
                        androidx.compose.foundation.text.selection.r.b.getClass();
                        objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                        i0Var3.t0(objU5);
                    }
                    mVar2 = (androidx.compose.foundation.text.selection.m) objU5;
                    z7 = false;
                    i0Var3.s(false);
                }
                p0Var.f5200i = mVar2;
                i0Var3.s(z7);
                i1Var3.b();
                boolean zI17 = i0Var3.i(i1Var3);
                i8 = i14 & 7168;
                if (i8 == 2048) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                boolean z217 = zI17 | z8;
                if ((i14 & 57344) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z218 = z9 | z217;
                zVar = zVar3;
                boolean zI18 = z218 | i0Var3.i(zVar);
                if (i15 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zI18 | z10;
                i9 = (i14 & 112) ^ 48;
                if (i9 > 32) {
                }
                z12 = z11;
                if ((i14 & 48) != 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zI = z12 | z13 | i0Var3.i(rVar5) | i0Var3.i(d0Var) | i0Var3.i(cVar3) | i0Var3.i(p0Var);
                objU6 = i0Var3.U();
                if (zI) {
                    i10 = 32;
                    i0Var4 = i0Var3;
                    i1Var4 = i1Var3;
                    jVar3 = jVar;
                    Function1 function111 = new Function1() { // from class: androidx.compose.foundation.text.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m2 m2VarD;
                            FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                            i1 i1Var7 = i1Var4;
                            if (i1Var7.b() == focusStateImpl.isFocused()) {
                                return Unit.f87273a;
                            }
                            ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                            boolean zB = i1Var7.b();
                            androidx.compose.ui.text.input.y yVar11 = yVar;
                            androidx.compose.ui.text.input.r rVar10 = rVar5;
                            if (zB && z2 && !z3) {
                                t0.p(zVar, i1Var7, yVar11, jVar3, rVar10);
                            } else {
                                t0.n(i1Var7);
                            }
                            if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar11, i1Var7, m2VarD, rVar10, null), 3);
                            }
                            if (!focusStateImpl.isFocused()) {
                                p0Var.g(null);
                            }
                            return Unit.f87273a;
                        }
                    };
                    z14 = z2;
                    p0Var2 = p0Var;
                    rVar = rVar5;
                    cVar4 = cVar3;
                    yVar3 = yVar;
                    i0Var4.t0(function111);
                    objU6 = function111;
                } else {
                    i10 = 32;
                    i0Var4 = i0Var3;
                    i1Var4 = i1Var3;
                    jVar3 = jVar;
                    Function1 function112 = new Function1() { // from class: androidx.compose.foundation.text.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            m2 m2VarD;
                            FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                            i1 i1Var7 = i1Var4;
                            if (i1Var7.b() == focusStateImpl.isFocused()) {
                                return Unit.f87273a;
                            }
                            ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                            boolean zB = i1Var7.b();
                            androidx.compose.ui.text.input.y yVar11 = yVar;
                            androidx.compose.ui.text.input.r rVar10 = rVar5;
                            if (zB && z2 && !z3) {
                                t0.p(zVar, i1Var7, yVar11, jVar3, rVar10);
                            } else {
                                t0.n(i1Var7);
                            }
                            if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                                kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar11, i1Var7, m2VarD, rVar10, null), 3);
                            }
                            if (!focusStateImpl.isFocused()) {
                                p0Var.g(null);
                            }
                            return Unit.f87273a;
                        }
                    };
                    z14 = z2;
                    p0Var2 = p0Var;
                    rVar = rVar5;
                    cVar4 = cVar3;
                    yVar3 = yVar;
                    i0Var4.t0(function112);
                    objU6 = function112;
                }
                nVar = androidx.compose.ui.n.b;
                qVarM = androidx.compose.foundation.p.m(androidx.compose.ui.focus.c.b(androidx.compose.ui.focus.t.c(nVar, rVar3), (Function1) objU6), z14, lVar);
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                h1VarW = androidx.compose.runtime.t.w(Boolean.valueOf(z15), i0Var4);
                Unit unit4 = Unit.f87273a;
                boolean zG10 = i0Var4.g(h1VarW) | i0Var4.i(i1Var4) | i0Var4.i(zVar) | i0Var4.i(p0Var2);
                if (i9 > i10) {
                    qVar2 = qVarM;
                    if ((r5 & 48) != i10) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                } else {
                    qVar2 = qVarM;
                    if ((r5 & 48) != i10) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                }
                z17 = zG10 | z16;
                objU7 = i0Var4.U();
                if (z17) {
                    androidx.compose.foundation.text.selection.p0 p0Var17 = p0Var2;
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var17, jVar, null);
                    h1Var = h1VarW;
                    p0Var2 = p0Var17;
                    zVar = zVar;
                    i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                } else if (objU7 == w0Var2) {
                    w0Var2 = w0Var2;
                    androidx.compose.foundation.text.selection.p0 p0Var18 = p0Var2;
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var18, jVar, null);
                    h1Var = h1VarW;
                    p0Var2 = p0Var18;
                    zVar = zVar;
                    i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
                } else {
                    w0Var = w0Var2;
                    coreTextFieldKt$CoreTextField$5$1 = objU7;
                    h1Var = h1VarW;
                }
                androidx.compose.runtime.j.g(i0Var4, unit4, (Function2) coreTextFieldKt$CoreTextField$5$1);
                qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
                final androidx.compose.foundation.text.selection.p0 p0Var19 = p0Var2;
                final androidx.compose.ui.focus.r rVar10 = rVar3;
                rVar2 = rVar;
                zVar2 = zVar;
                function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.platform.f2 f2Var2;
                        androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                        i1 i1Var7 = i1Var4;
                        if (!i1Var7.b()) {
                            androidx.compose.ui.focus.r.a(rVar10);
                        } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                            ((androidx.compose.ui.platform.j1) f2Var2).b();
                        }
                        if (i1Var7.b() && z2) {
                            if (i1Var7.a() != HandleState.Selection) {
                                m2 m2VarD = i1Var7.d();
                                if (m2VarD != null) {
                                    long j7 = bVar3.f6991a;
                                    androidx.work.impl.model.c cVar13 = i1Var7.f4758d;
                                    i0 i0Var15 = i1Var7.v;
                                    int iA = rVar2.a(m2VarD.b(j7, true));
                                    i0Var15.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar13.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                    if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                        ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                    }
                                }
                            } else {
                                p0Var19.g(bVar3);
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                p0Var3 = p0Var19;
                if (z2) {
                    i11 = 0;
                    qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
                } else {
                    i11 = 0;
                }
                androidx.compose.ui.q qVarB9 = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
                androidx.compose.ui.input.pointer.n.f7551a.getClass();
                androidx.compose.ui.q qVarD4 = com.google.android.play.core.appupdate.b.D0(qVarB9, androidx.compose.ui.input.pointer.p.b);
                final androidx.compose.ui.q qVarA110 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
                boolean zI19 = i0Var4.i(i1Var4);
                if (i8 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zG11 = zI19 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
                if (i15 == 4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                zI2 = zG11 | z19 | i0Var4.i(rVar2);
                objU8 = i0Var4.U();
                if (zI2) {
                    final androidx.compose.ui.text.input.y yVar11 = yVar3;
                    Function1 function113 = new Function1() { // from class: androidx.compose.foundation.text.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.text.input.f0 f0Var2;
                            androidx.compose.ui.layout.c0 c0Var;
                            androidx.compose.ui.layout.c0 c0Var2;
                            i1 i1Var7 = i1Var4;
                            androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                            androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                            i1Var7.f4762h = c0Var3;
                            m2 m2VarD = i1Var7.d();
                            if (m2VarD != null) {
                                m2VarD.b = c0Var3;
                            }
                            if (z2) {
                                HandleState handleStateA = i1Var7.a();
                                HandleState handleState = HandleState.Selection;
                                androidx.compose.foundation.text.selection.p0 p0Var110 = p0Var3;
                                androidx.compose.ui.text.input.y yVar12 = yVar11;
                                if (handleStateA == handleState) {
                                    if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                        p0Var110.s();
                                    } else {
                                        p0Var110.p();
                                    }
                                    ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, true)));
                                    ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, false)));
                                    ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar12.b)));
                                } else if (i1Var7.a() == HandleState.Cursor) {
                                    ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, true)));
                                }
                                androidx.compose.ui.text.input.r rVar11 = rVar2;
                                t0.o(i1Var7, yVar12, rVar11);
                                m2 m2VarD2 = i1Var7.d();
                                if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                    androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                    t1 t1Var = new t1(c0Var, 0);
                                    androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                    androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                    if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                        f0Var2.b.g(yVar12, rVar11, x0Var, t1Var, cVarN0, cVarG);
                                    }
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    p0Var3 = p0Var3;
                    i0Var4.t0(function113);
                    objU8 = function113;
                } else {
                    final androidx.compose.ui.text.input.y yVar12 = yVar3;
                    Function1 function114 = new Function1() { // from class: androidx.compose.foundation.text.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            androidx.compose.ui.text.input.f0 f0Var2;
                            androidx.compose.ui.layout.c0 c0Var;
                            androidx.compose.ui.layout.c0 c0Var2;
                            i1 i1Var7 = i1Var4;
                            androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                            androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                            i1Var7.f4762h = c0Var3;
                            m2 m2VarD = i1Var7.d();
                            if (m2VarD != null) {
                                m2VarD.b = c0Var3;
                            }
                            if (z2) {
                                HandleState handleStateA = i1Var7.a();
                                HandleState handleState = HandleState.Selection;
                                androidx.compose.foundation.text.selection.p0 p0Var110 = p0Var3;
                                androidx.compose.ui.text.input.y yVar13 = yVar12;
                                if (handleStateA == handleState) {
                                    if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                        p0Var110.s();
                                    } else {
                                        p0Var110.p();
                                    }
                                    ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, true)));
                                    ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, false)));
                                    ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar13.b)));
                                } else if (i1Var7.a() == HandleState.Cursor) {
                                    ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var110, true)));
                                }
                                androidx.compose.ui.text.input.r rVar11 = rVar2;
                                t0.o(i1Var7, yVar13, rVar11);
                                m2 m2VarD2 = i1Var7.d();
                                if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                    androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                    t1 t1Var = new t1(c0Var, 0);
                                    androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                    androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                    if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                        f0Var2.b.g(yVar13, rVar11, x0Var, t1Var, cVarN0, cVarG);
                                    }
                                }
                            }
                            return Unit.f87273a;
                        }
                    };
                    p0Var3 = p0Var3;
                    i0Var4.t0(function114);
                    objU8 = function114;
                }
                final androidx.compose.ui.q qVarB10 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
                i1Var5 = i1Var4;
                p0Var4 = p0Var3;
                androidx.compose.ui.q qVar15 = qVar2;
                androidx.compose.foundation.text.input.internal.c cVar13 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
                if (!z2) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                if (z20) {
                    qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                        /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Object objC;
                            androidx.compose.ui.q qVar16 = (androidx.compose.ui.q) obj;
                            ((Integer) obj3).getClass();
                            androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                            i0Var15.j0(-84507373);
                            boolean zBooleanValue5 = ((Boolean) i0Var15.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                            boolean zH2 = i0Var15.h(zBooleanValue5);
                            Object objU19 = i0Var15.U();
                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                            if (zH2 || objU19 == w0Var3) {
                                objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue5);
                                i0Var15.t0(objU19);
                            }
                            androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                            androidx.compose.ui.graphics.w wVar2 = wVar;
                            boolean z219 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                            if (((androidx.compose.ui.platform.v1) ((v2) i0Var15.k(androidx.compose.ui.platform.i1.u))).a()) {
                                i1 i1Var7 = i1Var5;
                                if (i1Var7.b()) {
                                    androidx.compose.ui.text.input.y yVar13 = yVar;
                                    if (androidx.compose.ui.text.a1.c(yVar13.b) && z219) {
                                        i0Var15.j0(-707487962);
                                        androidx.compose.ui.text.h hVar6 = yVar13.f8540a;
                                        androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar13.b);
                                        boolean zI110 = i0Var15.i(jVar5);
                                        Object objU20 = i0Var15.U();
                                        if (zI110 || objU20 == w0Var3) {
                                            objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                            i0Var15.t0(objU20);
                                        }
                                        androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var15);
                                        boolean zI111 = i0Var15.i(jVar5);
                                        androidx.compose.ui.text.input.r rVar11 = rVar2;
                                        boolean zI112 = i0Var15.i(rVar11) | zI111 | i0Var15.g(yVar13) | i0Var15.i(i1Var7) | i0Var15.g(wVar2);
                                        Object objU21 = i0Var15.U();
                                        if (zI112 || objU21 == w0Var3) {
                                            r1 r1Var = new r1(jVar5, rVar11, yVar13, i1Var7, wVar2);
                                            i0Var15.t0(r1Var);
                                            objU21 = r1Var;
                                        }
                                        objC = androidx.compose.ui.draw.h.c(qVar16, (Function1) objU21);
                                        i0Var15.s(false);
                                    } else {
                                        i0Var15.j0(-705473241);
                                        i0Var15.s(false);
                                        objC = androidx.compose.ui.n.b;
                                    }
                                } else {
                                    i0Var15.j0(-705473241);
                                    i0Var15.s(false);
                                    objC = androidx.compose.ui.n.b;
                                }
                            } else {
                                i0Var15.j0(-705473241);
                                i0Var15.s(false);
                                objC = androidx.compose.ui.n.b;
                            }
                            i0Var15.s(false);
                            return objC;
                        }
                    });
                } else {
                    qVarA2 = nVar;
                }
                zI3 = i0Var4.i(p0Var4);
                objU9 = i0Var4.U();
                if (zI3) {
                    objU9 = new a0(p0Var4, 0);
                    i0Var4.t0(objU9);
                } else {
                    objU9 = new a0(p0Var4, 0);
                    i0Var4.t0(objU9);
                }
                androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
                boolean zI110 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
                if (i15 == 4) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = zI110 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
                objU10 = i0Var4.U();
                if (z22) {
                    objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            i1 i1Var7 = i1Var5;
                            if (i1Var7.b()) {
                                androidx.work.impl.model.c cVar14 = i1Var7.f4758d;
                                i0 i0Var15 = i1Var7.v;
                                i0 i0Var16 = i1Var7.w;
                                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                e0 e0Var = new e0(1, cVar14, i0Var15, ref$ObjectRef);
                                androidx.compose.ui.text.input.z zVar4 = zVar2;
                                androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                tVar.f(yVar, jVar, e0Var, i0Var16);
                                androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                zVar4.b.set(f0Var2);
                                ref$ObjectRef.f87429a = f0Var2;
                                i1Var7.f4759e = f0Var2;
                            }
                            return new p0();
                        }
                    };
                    i0Var4.t0(objU10);
                } else {
                    objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            i1 i1Var7 = i1Var5;
                            if (i1Var7.b()) {
                                androidx.work.impl.model.c cVar14 = i1Var7.f4758d;
                                i0 i0Var15 = i1Var7.v;
                                i0 i0Var16 = i1Var7.w;
                                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                                e0 e0Var = new e0(1, cVar14, i0Var15, ref$ObjectRef);
                                androidx.compose.ui.text.input.z zVar4 = zVar2;
                                androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                                tVar.f(yVar, jVar, e0Var, i0Var16);
                                androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                                zVar4.b.set(f0Var2);
                                ref$ObjectRef.f87429a = f0Var2;
                                i1Var7.f4759e = f0Var2;
                            }
                            return new p0();
                        }
                    };
                    i0Var4.t0(objU10);
                }
                androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
                final Function1 i0Var15 = i1Var5.v;
                if (i2 == 1) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                final int i111 = jVar.f8518e;
                androidx.compose.ui.q qVarA111 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                        i0Var16.j0(851809892);
                        Object objU19 = i0Var16.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (objU19 == w0Var3) {
                            objU19 = new androidx.compose.foundation.text.selection.b1();
                            i0Var16.t0(objU19);
                        }
                        androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                        Object objU20 = i0Var16.U();
                        if (objU20 == w0Var3) {
                            objU20 = new u0();
                            i0Var16.t0(objU20);
                        }
                        w1 w1Var = new w1(i1Var5, p0Var4, yVar, z216, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var15, i111);
                        boolean zI111 = i0Var16.i(w1Var);
                        Object objU21 = i0Var16.U();
                        if (zI111 || objU21 == w0Var3) {
                            TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                            i0Var16.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                            objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                        }
                        androidx.compose.ui.q qVarA112 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                        i0Var16.s(false);
                        return qVarA112;
                    }
                });
                i12 = jVar.f8517d;
                if (i12 == 7) {
                    z24 = false;
                } else {
                    z24 = true;
                }
                boolean zBooleanValue5 = ((Boolean) h1Var.getValue()).booleanValue();
                zH = i0Var4.h(z24) | i0Var4.i(bVar2);
                objU11 = i0Var4.U();
                if (zH) {
                    objU11 = new c0(z24, bVar2, 0);
                    i0Var4.t0(objU11);
                } else {
                    objU11 = new c0(z24, bVar2, 0);
                    i0Var4.t0(objU11);
                }
                androidx.compose.ui.q qVarA112 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue5, z24, (Function0) objU11);
                b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
                j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
                if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                    b1Var3 = new androidx.compose.ui.graphics.b1(j3);
                }
                zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
                objU12 = i0Var4.U();
                if (zI4) {
                    objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                    i0Var4.t0(objU12);
                } else {
                    objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                    i0Var4.t0(objU12);
                }
                i13 = 0;
                final i2 i2Var6 = i2Var;
                androidx.compose.ui.q qVarA113 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA112).then(qVar15), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA111), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        i2 i2Var7 = i2Var6;
                        androidx.compose.runtime.h1 h1Var2 = i2Var7.f4773f;
                        ((Integer) obj3).getClass();
                        androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                        i0Var16.j0(-2137546592);
                        boolean z219 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var16.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                        boolean zG12 = i0Var16.g(i2Var7);
                        Object objU19 = i0Var16.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (zG12 || objU19 == w0Var3) {
                            objU19 = new androidx.compose.foundation.w(i2Var7, 2);
                            i0Var16.t0(objU19);
                        }
                        androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var16);
                        Object objU20 = i0Var16.U();
                        if (objU20 == w0Var3) {
                            androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                            i0Var16.t0(lVar2);
                            objU20 = lVar2;
                        }
                        androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                        boolean zG13 = i0Var16.g(f1Var2) | i0Var16.g(i2Var7);
                        Object objU21 = i0Var16.U();
                        if (zG13 || objU21 == w0Var3) {
                            objU21 = new g2(f1Var2, i2Var7);
                            i0Var16.t0(objU21);
                        }
                        androidx.compose.ui.q qVarB11 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var7.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z219, lVar);
                        i0Var16.s(false);
                        return qVarB11;
                    }
                }).then(qVarD4).then(cVar13), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
                if (z2) {
                    i13 = 1;
                }
                if (i13 == 0) {
                    qVarA3 = nVar;
                } else {
                    qVarA3 = nVar;
                }
                final boolean z219 = i13;
                final androidx.compose.ui.q qVar16 = qVarA3;
                androidx.compose.runtime.i0 i0Var16 = i0Var4;
                final androidx.compose.ui.unit.d dVar9 = dVar2;
                final androidx.compose.foundation.relocation.c cVar14 = cVar4;
                final androidx.compose.ui.q qVar17 = qVarA2;
                Function2 function115 = new Function2() { // from class: androidx.compose.foundation.text.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var17 = (androidx.compose.runtime.i0) mVar3;
                        if (i0Var17.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final i1 i1Var7 = i1Var5;
                            final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                            final int i112 = i3;
                            final int i113 = i2;
                            final i2 i2Var7 = i2Var6;
                            final androidx.compose.ui.text.input.y yVar13 = yVar;
                            final androidx.compose.ui.graphics.a aVar2 = aVar;
                            final androidx.compose.ui.q qVar18 = qVar17;
                            final androidx.compose.ui.q qVar19 = qVarA110;
                            final androidx.compose.ui.q qVar110 = qVarB10;
                            final androidx.compose.ui.q qVar111 = qVar16;
                            final androidx.compose.foundation.relocation.c cVar15 = cVar14;
                            final androidx.compose.foundation.text.selection.p0 p0Var110 = p0Var4;
                            final boolean z30 = z219;
                            final boolean z31 = z3;
                            final Function1 function116 = function2;
                            final androidx.compose.ui.text.input.r rVar11 = rVar2;
                            final androidx.compose.ui.unit.d dVar10 = dVar9;
                            cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    androidx.compose.ui.q u2Var;
                                    androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                    int iIntValue2 = ((Integer) obj4).intValue();
                                    androidx.compose.runtime.i0 i0Var18 = (androidx.compose.runtime.i0) mVar4;
                                    if (i0Var18.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        final i1 i1Var8 = i1Var7;
                                        androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                        int i20 = i112;
                                        final int i21 = i113;
                                        x.c(i20, i21);
                                        androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                        if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                            qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                        }
                                        boolean zI111 = i0Var18.i(i1Var8);
                                        Object objU19 = i0Var18.U();
                                        if (zI111 || objU19 == androidx.compose.runtime.l.f6605a) {
                                            objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                            i0Var18.t0(objU19);
                                        }
                                        Function0 function0 = (Function0) objU19;
                                        i2 i2Var8 = i2Var7;
                                        Orientation orientation2 = (Orientation) ((w2) i2Var8.f4773f).getValue();
                                        final androidx.compose.ui.text.input.y yVar14 = yVar13;
                                        long j7 = yVar14.b;
                                        int i22 = androidx.compose.ui.text.a1.f8308c;
                                        int iF = (int) (j7 >> 32);
                                        long j8 = i2Var8.f4772e;
                                        if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                            iF = androidx.compose.ui.text.a1.f(j7);
                                        }
                                        i2Var8.f4772e = yVar14.b;
                                        androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar14.f8540a);
                                        int i23 = e2.f4695a[orientation2.ordinal()];
                                        if (i23 == 1) {
                                            u2Var = new u2(i2Var8, iF, g0VarA2, function0);
                                        } else {
                                            if (i23 != 2) {
                                                androidx.work.impl.model.p.j();
                                                return null;
                                            }
                                            u2Var = new a1(i2Var8, iF, g0VarA2, function0);
                                        }
                                        androidx.compose.ui.q qVarA114 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar18).then(qVar19).then(new k2(b1Var5)).then(qVar110).then(qVar111), cVar15);
                                        final androidx.compose.foundation.text.selection.p0 p0Var111 = p0Var110;
                                        final boolean z32 = z30;
                                        final boolean z33 = z31;
                                        final Function1 function117 = function116;
                                        final androidx.compose.ui.text.input.r rVar12 = rVar11;
                                        final androidx.compose.ui.unit.d dVar11 = dVar10;
                                        androidx.compose.foundation.text.selection.y.a(qVarA114, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                            /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj5, Object obj6) {
                                                boolean z34;
                                                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                                int iIntValue3 = ((Integer) obj6).intValue();
                                                androidx.compose.runtime.i0 i0Var19 = (androidx.compose.runtime.i0) mVar5;
                                                if (i0Var19.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    i1 i1Var9 = i1Var8;
                                                    n0 n0Var = new n0(i1Var9, function117, yVar14, rVar12, dVar11, i21);
                                                    int iHashCode = Long.hashCode(i0Var19.T);
                                                    androidx.compose.runtime.internal.k kVarM = i0Var19.m();
                                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var19, androidx.compose.ui.n.b);
                                                    androidx.compose.ui.node.g.N0.getClass();
                                                    Function0 function118 = androidx.compose.ui.node.f.b;
                                                    i0Var19.n0();
                                                    if (i0Var19.S) {
                                                        i0Var19.l(function118);
                                                    } else {
                                                        i0Var19.w0();
                                                    }
                                                    androidx.compose.runtime.j.r(i0Var19, n0Var, androidx.compose.ui.node.f.f7797g);
                                                    androidx.compose.runtime.j.r(i0Var19, kVarM, androidx.compose.ui.node.f.f7796f);
                                                    androidx.compose.runtime.j.r(i0Var19, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                    androidx.compose.runtime.j.q(i0Var19, androidx.compose.ui.node.f.f7801k);
                                                    androidx.compose.runtime.j.r(i0Var19, qVarD, androidx.compose.ui.node.f.f7794d);
                                                    i0Var19.s(true);
                                                    HandleState handleStateA = i1Var9.a();
                                                    HandleState handleState = HandleState.None;
                                                    boolean z35 = z32;
                                                    if (handleStateA != handleState && i1Var9.c() != null) {
                                                        androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                        c0VarC.getClass();
                                                        z34 = c0VarC.f() && z35;
                                                    }
                                                    androidx.compose.foundation.text.selection.p0 p0Var112 = p0Var111;
                                                    t0.h(p0Var112, z34, i0Var19, 0);
                                                    if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                        i0Var19.j0(-714666198);
                                                        t0.i(p0Var112, i0Var19, 0);
                                                        i0Var19.s(false);
                                                    } else {
                                                        i0Var19.j0(-714589318);
                                                        i0Var19.s(false);
                                                    }
                                                } else {
                                                    i0Var19.c0();
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, i0Var18), i0Var18, 48);
                                    } else {
                                        i0Var18.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var17), i0Var17, 6);
                        } else {
                            i0Var17.c0();
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var = i0Var16;
                f(qVarA113, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function115, i0Var), i0Var, 384);
            }
            z6 = false;
            if (a1Var == null) {
                androidx.compose.ui.text.input.g gVar9 = (androidx.compose.ui.text.input.g) cVar2.b;
                gVar9.f8509d = -1;
                gVar9.f8510e = -1;
                i1Var2 = i1Var6;
            } else {
                i1Var2 = i1Var6;
                j2 = a1Var.f8309a;
                if (!androidx.compose.ui.text.a1.c(j2)) {
                    ((androidx.compose.ui.text.input.g) cVar2.b).e(androidx.compose.ui.text.a1.f(j2), androidx.compose.ui.text.a1.e(j2));
                }
            }
            if (z5) {
                androidx.compose.ui.text.input.g gVar10 = (androidx.compose.ui.text.input.g) cVar2.b;
                gVar10.f8509d = -1;
                gVar10.f8510e = -1;
                yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
            } else {
                androidx.compose.ui.text.input.g gVar11 = (androidx.compose.ui.text.input.g) cVar2.b;
                gVar11.f8509d = -1;
                gVar11.f8510e = -1;
                yVarA = androidx.compose.ui.text.input.y.a(yVar, null, 0L, 3);
            }
            yVar2 = (androidx.compose.ui.text.input.y) cVar2.f12620a;
            cVar2.f12620a = yVarA;
            if (f0Var != null) {
                f0Var.a(yVar2, yVarA);
            }
            objU = i0Var6.U();
            if (objU == w0Var2) {
                objU = new s2();
                i0Var3 = i0Var6;
                i0Var3.t0(objU);
            } else {
                i0Var3 = i0Var6;
            }
            s2Var = (s2) objU;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (s2Var.f5042e) {
                s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                s2Var.a(yVar);
            } else {
                l2 = s2Var.f5041d;
                if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                    s2Var.f5041d = Long.valueOf(jCurrentTimeMillis);
                    s2Var.a(yVar);
                }
            }
            objU2 = i0Var3.U();
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                i0Var3.t0(objU2);
            }
            d0Var = (kotlinx.coroutines.d0) objU2;
            objU3 = i0Var3.U();
            if (objU3 == w0Var2) {
                objU3 = new androidx.compose.foundation.relocation.c();
                i0Var3.t0(objU3);
            }
            cVar3 = (androidx.compose.foundation.relocation.c) objU3;
            objU4 = i0Var3.U();
            if (objU4 == w0Var2) {
                objU4 = new androidx.compose.foundation.text.selection.p0(s2Var);
                i0Var3.t0(objU4);
            }
            p0Var = (androidx.compose.foundation.text.selection.p0) objU4;
            p0Var.b = rVar5;
            i1Var3 = i1Var2;
            p0Var.f5194c = i1Var3.v;
            p0Var.f5195d = i1Var3;
            ((w2) p0Var.f5196e).setValue(yVar);
            p0Var.v = new androidx.compose.ui.text.a1(j6);
            p0Var.f5198g = (androidx.compose.ui.platform.b1) i0Var3.k(androidx.compose.ui.platform.i1.f8064f);
            p0Var.f5199h = d0Var;
            p0Var.f5201j = (androidx.compose.ui.hapticfeedback.a) i0Var3.k(androidx.compose.ui.platform.i1.f8070l);
            p0Var.f5202k = rVar3;
            final boolean z2110 = !z3;
            ((w2) p0Var.f5203l).setValue(Boolean.valueOf(z2110));
            ((w2) p0Var.f5204m).setValue(Boolean.valueOf(z2));
            i0Var3.j0(1966756105);
            selectedTextType = SelectedTextType.EditableText;
            bVar = b1Var2.f8379a.f8642k;
            z2 z2Var4 = androidx.compose.foundation.text.selection.r.f5209a;
            i0Var3.j0(430530635);
            if (Build.VERSION.SDK_INT < 28) {
                z7 = false;
                i0Var3.s(false);
                mVar2 = null;
            } else {
                context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                coroutineContext = (CoroutineContext) i0Var3.k(androidx.compose.foundation.text.selection.r.f5209a);
                zG = i0Var3.g(coroutineContext) | i0Var3.g(context) | i0Var3.g(bVar);
                objU5 = i0Var3.U();
                if (zG) {
                    androidx.compose.foundation.text.selection.r.b.getClass();
                    objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                    i0Var3.t0(objU5);
                } else {
                    androidx.compose.foundation.text.selection.r.b.getClass();
                    objU5 = new androidx.compose.foundation.text.selection.p(coroutineContext, context, selectedTextType, bVar);
                    i0Var3.t0(objU5);
                }
                mVar2 = (androidx.compose.foundation.text.selection.m) objU5;
                z7 = false;
                i0Var3.s(false);
            }
            p0Var.f5200i = mVar2;
            i0Var3.s(z7);
            i1Var3.b();
            boolean zI111 = i0Var3.i(i1Var3);
            i8 = i14 & 7168;
            if (i8 == 2048) {
                z8 = true;
            } else {
                z8 = z7;
            }
            boolean z2111 = zI111 | z8;
            if ((i14 & 57344) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z2112 = z9 | z2111;
            zVar = zVar3;
            boolean zI112 = z2112 | i0Var3.i(zVar);
            if (i15 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zI112 | z10;
            i9 = (i14 & 112) ^ 48;
            if (i9 > 32) {
            }
            z12 = z11;
            if ((i14 & 48) != 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            zI = z12 | z13 | i0Var3.i(rVar5) | i0Var3.i(d0Var) | i0Var3.i(cVar3) | i0Var3.i(p0Var);
            objU6 = i0Var3.U();
            if (zI) {
                i10 = 32;
                i0Var4 = i0Var3;
                i1Var4 = i1Var3;
                jVar3 = jVar;
                Function1 function116 = new Function1() { // from class: androidx.compose.foundation.text.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m2 m2VarD;
                        FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                        i1 i1Var7 = i1Var4;
                        if (i1Var7.b() == focusStateImpl.isFocused()) {
                            return Unit.f87273a;
                        }
                        ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                        boolean zB = i1Var7.b();
                        androidx.compose.ui.text.input.y yVar13 = yVar;
                        androidx.compose.ui.text.input.r rVar11 = rVar5;
                        if (zB && z2 && !z3) {
                            t0.p(zVar, i1Var7, yVar13, jVar3, rVar11);
                        } else {
                            t0.n(i1Var7);
                        }
                        if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar13, i1Var7, m2VarD, rVar11, null), 3);
                        }
                        if (!focusStateImpl.isFocused()) {
                            p0Var.g(null);
                        }
                        return Unit.f87273a;
                    }
                };
                z14 = z2;
                p0Var2 = p0Var;
                rVar = rVar5;
                cVar4 = cVar3;
                yVar3 = yVar;
                i0Var4.t0(function116);
                objU6 = function116;
            } else {
                i10 = 32;
                i0Var4 = i0Var3;
                i1Var4 = i1Var3;
                jVar3 = jVar;
                Function1 function117 = new Function1() { // from class: androidx.compose.foundation.text.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        m2 m2VarD;
                        FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                        i1 i1Var7 = i1Var4;
                        if (i1Var7.b() == focusStateImpl.isFocused()) {
                            return Unit.f87273a;
                        }
                        ((w2) i1Var7.f4760f).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                        boolean zB = i1Var7.b();
                        androidx.compose.ui.text.input.y yVar13 = yVar;
                        androidx.compose.ui.text.input.r rVar11 = rVar5;
                        if (zB && z2 && !z3) {
                            t0.p(zVar, i1Var7, yVar13, jVar3, rVar11);
                        } else {
                            t0.n(i1Var7);
                        }
                        if (focusStateImpl.isFocused() && (m2VarD = i1Var7.d()) != null) {
                            kotlinx.coroutines.n.w(d0Var, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(cVar3, yVar13, i1Var7, m2VarD, rVar11, null), 3);
                        }
                        if (!focusStateImpl.isFocused()) {
                            p0Var.g(null);
                        }
                        return Unit.f87273a;
                    }
                };
                z14 = z2;
                p0Var2 = p0Var;
                rVar = rVar5;
                cVar4 = cVar3;
                yVar3 = yVar;
                i0Var4.t0(function117);
                objU6 = function117;
            }
            nVar = androidx.compose.ui.n.b;
            qVarM = androidx.compose.foundation.p.m(androidx.compose.ui.focus.c.b(androidx.compose.ui.focus.t.c(nVar, rVar3), (Function1) objU6), z14, lVar);
            if (z14) {
                z15 = false;
            } else {
                z15 = false;
            }
            h1VarW = androidx.compose.runtime.t.w(Boolean.valueOf(z15), i0Var4);
            Unit unit5 = Unit.f87273a;
            boolean zG12 = i0Var4.g(h1VarW) | i0Var4.i(i1Var4) | i0Var4.i(zVar) | i0Var4.i(p0Var2);
            if (i9 > i10) {
                qVar2 = qVarM;
                if ((r5 & 48) != i10) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            } else {
                qVar2 = qVarM;
                if ((r5 & 48) != i10) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            z17 = zG12 | z16;
            objU7 = i0Var4.U();
            if (z17) {
                androidx.compose.foundation.text.selection.p0 p0Var110 = p0Var2;
                w0Var = w0Var2;
                coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var110, jVar, null);
                h1Var = h1VarW;
                p0Var2 = p0Var110;
                zVar = zVar;
                i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
            } else if (objU7 == w0Var2) {
                w0Var2 = w0Var2;
                androidx.compose.foundation.text.selection.p0 p0Var111 = p0Var2;
                w0Var = w0Var2;
                coreTextFieldKt$CoreTextField$5$1 = new CoreTextFieldKt$CoreTextField$5$1(i1Var4, h1VarW, zVar, p0Var111, jVar, null);
                h1Var = h1VarW;
                p0Var2 = p0Var111;
                zVar = zVar;
                i0Var4.t0(coreTextFieldKt$CoreTextField$5$1);
            } else {
                w0Var = w0Var2;
                coreTextFieldKt$CoreTextField$5$1 = objU7;
                h1Var = h1VarW;
            }
            androidx.compose.runtime.j.g(i0Var4, unit5, (Function2) coreTextFieldKt$CoreTextField$5$1);
            qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, 8675309, new androidx.compose.foundation.text.selection.x(new i0(i1Var4, 4)));
            final androidx.compose.foundation.text.selection.p0 p0Var112 = p0Var2;
            final androidx.compose.ui.focus.r rVar11 = rVar3;
            rVar2 = rVar;
            zVar2 = zVar;
            function3 = new Function1() { // from class: androidx.compose.foundation.text.y1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    androidx.compose.ui.platform.f2 f2Var2;
                    androidx.compose.ui.geometry.b bVar3 = (androidx.compose.ui.geometry.b) obj;
                    i1 i1Var7 = i1Var4;
                    if (!i1Var7.b()) {
                        androidx.compose.ui.focus.r.a(rVar11);
                    } else if (!z3 && (f2Var2 = i1Var7.f4757c) != null) {
                        ((androidx.compose.ui.platform.j1) f2Var2).b();
                    }
                    if (i1Var7.b() && z2) {
                        if (i1Var7.a() != HandleState.Selection) {
                            m2 m2VarD = i1Var7.d();
                            if (m2VarD != null) {
                                long j7 = bVar3.f6991a;
                                androidx.work.impl.model.c cVar15 = i1Var7.f4758d;
                                i0 i0Var17 = i1Var7.v;
                                int iA = rVar2.a(m2VarD.b(j7, true));
                                i0Var17.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) cVar15.f12620a, null, com.facebook.appevents.j.e(iA, iA), 5));
                                if (i1Var7.f4756a.f5006a.b.length() > 0) {
                                    ((w2) i1Var7.f4765k).setValue(HandleState.Cursor);
                                }
                            }
                        } else {
                            p0Var112.g(bVar3);
                        }
                    }
                    return Unit.f87273a;
                }
            };
            p0Var3 = p0Var112;
            if (z2) {
                i11 = 0;
                qVarA = androidx.compose.ui.j.a(qVarA, androidx.compose.ui.platform.t1.a(), new a2(i11, function3, lVar));
            } else {
                i11 = 0;
            }
            androidx.compose.ui.q qVarB11 = androidx.compose.ui.input.pointer.f0.b(qVarA, p0Var3.z, p0Var3.y, new z1(p0Var3, i11));
            androidx.compose.ui.input.pointer.n.f7551a.getClass();
            androidx.compose.ui.q qVarD5 = com.google.android.play.core.appupdate.b.D0(qVarB11, androidx.compose.ui.input.pointer.p.b);
            final androidx.compose.ui.q qVarA114 = androidx.compose.ui.draw.h.a(nVar, new e0(i11, i1Var4, yVar3, rVar2));
            boolean zI113 = i0Var4.i(i1Var4);
            if (i8 == 2048) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zG13 = zI113 | z18 | i0Var4.g(v2Var) | i0Var4.i(p0Var3);
            if (i15 == 4) {
                z19 = true;
            } else {
                z19 = false;
            }
            zI2 = zG13 | z19 | i0Var4.i(rVar2);
            objU8 = i0Var4.U();
            if (zI2) {
                final androidx.compose.ui.text.input.y yVar13 = yVar3;
                Function1 function118 = new Function1() { // from class: androidx.compose.foundation.text.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.text.input.f0 f0Var2;
                        androidx.compose.ui.layout.c0 c0Var;
                        androidx.compose.ui.layout.c0 c0Var2;
                        i1 i1Var7 = i1Var4;
                        androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                        androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                        i1Var7.f4762h = c0Var3;
                        m2 m2VarD = i1Var7.d();
                        if (m2VarD != null) {
                            m2VarD.b = c0Var3;
                        }
                        if (z2) {
                            HandleState handleStateA = i1Var7.a();
                            HandleState handleState = HandleState.Selection;
                            androidx.compose.foundation.text.selection.p0 p0Var113 = p0Var3;
                            androidx.compose.ui.text.input.y yVar14 = yVar13;
                            if (handleStateA == handleState) {
                                if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                    p0Var113.s();
                                } else {
                                    p0Var113.p();
                                }
                                ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, true)));
                                ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, false)));
                                ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar14.b)));
                            } else if (i1Var7.a() == HandleState.Cursor) {
                                ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, true)));
                            }
                            androidx.compose.ui.text.input.r rVar12 = rVar2;
                            t0.o(i1Var7, yVar14, rVar12);
                            m2 m2VarD2 = i1Var7.d();
                            if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                t1 t1Var = new t1(c0Var, 0);
                                androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                    f0Var2.b.g(yVar14, rVar12, x0Var, t1Var, cVarN0, cVarG);
                                }
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                p0Var3 = p0Var3;
                i0Var4.t0(function118);
                objU8 = function118;
            } else {
                final androidx.compose.ui.text.input.y yVar14 = yVar3;
                Function1 function119 = new Function1() { // from class: androidx.compose.foundation.text.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.text.input.f0 f0Var2;
                        androidx.compose.ui.layout.c0 c0Var;
                        androidx.compose.ui.layout.c0 c0Var2;
                        i1 i1Var7 = i1Var4;
                        androidx.compose.runtime.h1 h1Var2 = i1Var7.o;
                        androidx.compose.ui.layout.c0 c0Var3 = (androidx.compose.ui.layout.c0) obj;
                        i1Var7.f4762h = c0Var3;
                        m2 m2VarD = i1Var7.d();
                        if (m2VarD != null) {
                            m2VarD.b = c0Var3;
                        }
                        if (z2) {
                            HandleState handleStateA = i1Var7.a();
                            HandleState handleState = HandleState.Selection;
                            androidx.compose.foundation.text.selection.p0 p0Var113 = p0Var3;
                            androidx.compose.ui.text.input.y yVar15 = yVar14;
                            if (handleStateA == handleState) {
                                if (((Boolean) ((w2) i1Var7.f4766l).getValue()).booleanValue() && ((androidx.compose.ui.platform.v1) v2Var).a()) {
                                    p0Var113.s();
                                } else {
                                    p0Var113.p();
                                }
                                ((w2) i1Var7.f4767m).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, true)));
                                ((w2) i1Var7.n).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, false)));
                                ((w2) h1Var2).setValue(Boolean.valueOf(androidx.compose.ui.text.a1.c(yVar15.b)));
                            } else if (i1Var7.a() == HandleState.Cursor) {
                                ((w2) h1Var2).setValue(Boolean.valueOf(in.swiggy.android.feature.logout.a.L(p0Var113, true)));
                            }
                            androidx.compose.ui.text.input.r rVar12 = rVar2;
                            t0.o(i1Var7, yVar15, rVar12);
                            m2 m2VarD2 = i1Var7.d();
                            if (m2VarD2 != null && (f0Var2 = i1Var7.f4759e) != null && i1Var7.b() && (c0Var = m2VarD2.b) != null && c0Var.f() && (c0Var2 = m2VarD2.f4921c) != null) {
                                androidx.compose.ui.text.x0 x0Var = m2VarD2.f4920a;
                                t1 t1Var = new t1(c0Var, 0);
                                androidx.compose.ui.geometry.c cVarN0 = com.google.android.play.core.appupdate.b.N0(c0Var);
                                androidx.compose.ui.geometry.c cVarG = c0Var.G(c0Var2, false);
                                if (Intrinsics.e((androidx.compose.ui.text.input.f0) f0Var2.f8506a.b.get(), f0Var2)) {
                                    f0Var2.b.g(yVar15, rVar12, x0Var, t1Var, cVarN0, cVarG);
                                }
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                p0Var3 = p0Var3;
                i0Var4.t0(function119);
                objU8 = function119;
            }
            final androidx.compose.ui.q qVarB12 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU8);
            i1Var5 = i1Var4;
            p0Var4 = p0Var3;
            androidx.compose.ui.q qVar18 = qVar2;
            androidx.compose.foundation.text.input.internal.c cVar15 = new androidx.compose.foundation.text.input.internal.c(g0Var, yVar, i1Var5, z3, z2, rVar2, p0Var4, jVar, rVar3);
            if (!z2) {
                z20 = false;
            } else {
                z20 = false;
            }
            if (z20) {
                qVarA2 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.s1
                    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Object objC;
                        androidx.compose.ui.q qVar19 = (androidx.compose.ui.q) obj;
                        ((Integer) obj3).getClass();
                        androidx.compose.runtime.i0 i0Var17 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                        i0Var17.j0(-84507373);
                        boolean zBooleanValue6 = ((Boolean) i0Var17.k(androidx.compose.ui.platform.i1.x)).booleanValue();
                        boolean zH2 = i0Var17.h(zBooleanValue6);
                        Object objU19 = i0Var17.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (zH2 || objU19 == w0Var3) {
                            objU19 = new androidx.compose.foundation.text.input.internal.j(zBooleanValue6);
                            i0Var17.t0(objU19);
                        }
                        androidx.compose.foundation.text.input.internal.j jVar5 = (androidx.compose.foundation.text.input.internal.j) objU19;
                        androidx.compose.ui.graphics.w wVar2 = wVar;
                        boolean z2113 = ((wVar2 instanceof androidx.compose.ui.graphics.b1) && ((androidx.compose.ui.graphics.b1) wVar2).f7023a == 16) ? false : true;
                        if (((androidx.compose.ui.platform.v1) ((v2) i0Var17.k(androidx.compose.ui.platform.i1.u))).a()) {
                            i1 i1Var7 = i1Var5;
                            if (i1Var7.b()) {
                                androidx.compose.ui.text.input.y yVar15 = yVar;
                                if (androidx.compose.ui.text.a1.c(yVar15.b) && z2113) {
                                    i0Var17.j0(-707487962);
                                    androidx.compose.ui.text.h hVar6 = yVar15.f8540a;
                                    androidx.compose.ui.text.a1 a1Var3 = new androidx.compose.ui.text.a1(yVar15.b);
                                    boolean zI114 = i0Var17.i(jVar5);
                                    Object objU20 = i0Var17.U();
                                    if (zI114 || objU20 == w0Var3) {
                                        objU20 = new TextFieldCursorKt$cursor$1$1$1(jVar5, null);
                                        i0Var17.t0(objU20);
                                    }
                                    androidx.compose.runtime.j.i(hVar6, a1Var3, (Function2) objU20, i0Var17);
                                    boolean zI115 = i0Var17.i(jVar5);
                                    androidx.compose.ui.text.input.r rVar12 = rVar2;
                                    boolean zI116 = i0Var17.i(rVar12) | zI115 | i0Var17.g(yVar15) | i0Var17.i(i1Var7) | i0Var17.g(wVar2);
                                    Object objU21 = i0Var17.U();
                                    if (zI116 || objU21 == w0Var3) {
                                        r1 r1Var = new r1(jVar5, rVar12, yVar15, i1Var7, wVar2);
                                        i0Var17.t0(r1Var);
                                        objU21 = r1Var;
                                    }
                                    objC = androidx.compose.ui.draw.h.c(qVar19, (Function1) objU21);
                                    i0Var17.s(false);
                                } else {
                                    i0Var17.j0(-705473241);
                                    i0Var17.s(false);
                                    objC = androidx.compose.ui.n.b;
                                }
                            } else {
                                i0Var17.j0(-705473241);
                                i0Var17.s(false);
                                objC = androidx.compose.ui.n.b;
                            }
                        } else {
                            i0Var17.j0(-705473241);
                            i0Var17.s(false);
                            objC = androidx.compose.ui.n.b;
                        }
                        i0Var17.s(false);
                        return objC;
                    }
                });
            } else {
                qVarA2 = nVar;
            }
            zI3 = i0Var4.i(p0Var4);
            objU9 = i0Var4.U();
            if (zI3) {
                objU9 = new a0(p0Var4, 0);
                i0Var4.t0(objU9);
            } else {
                objU9 = new a0(p0Var4, 0);
                i0Var4.t0(objU9);
            }
            androidx.compose.runtime.j.e(p0Var4, (Function1) objU9, i0Var4);
            boolean zI114 = i0Var4.i(i1Var5) | i0Var4.i(zVar2);
            if (i15 == 4) {
                z21 = true;
            } else {
                z21 = false;
            }
            z22 = zI114 | z21 | ((i9 <= 32 && i0Var4.g(jVar)) || (i14 & 48) == 32);
            objU10 = i0Var4.U();
            if (z22) {
                objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        i1 i1Var7 = i1Var5;
                        if (i1Var7.b()) {
                            androidx.work.impl.model.c cVar16 = i1Var7.f4758d;
                            i0 i0Var17 = i1Var7.v;
                            i0 i0Var18 = i1Var7.w;
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            e0 e0Var = new e0(1, cVar16, i0Var17, ref$ObjectRef);
                            androidx.compose.ui.text.input.z zVar4 = zVar2;
                            androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                            tVar.f(yVar, jVar, e0Var, i0Var18);
                            androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                            zVar4.b.set(f0Var2);
                            ref$ObjectRef.f87429a = f0Var2;
                            i1Var7.f4759e = f0Var2;
                        }
                        return new p0();
                    }
                };
                i0Var4.t0(objU10);
            } else {
                objU10 = new Function1() { // from class: androidx.compose.foundation.text.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        i1 i1Var7 = i1Var5;
                        if (i1Var7.b()) {
                            androidx.work.impl.model.c cVar16 = i1Var7.f4758d;
                            i0 i0Var17 = i1Var7.v;
                            i0 i0Var18 = i1Var7.w;
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            e0 e0Var = new e0(1, cVar16, i0Var17, ref$ObjectRef);
                            androidx.compose.ui.text.input.z zVar4 = zVar2;
                            androidx.compose.ui.text.input.t tVar = zVar4.f8542a;
                            tVar.f(yVar, jVar, e0Var, i0Var18);
                            androidx.compose.ui.text.input.f0 f0Var2 = new androidx.compose.ui.text.input.f0(zVar4, tVar);
                            zVar4.b.set(f0Var2);
                            ref$ObjectRef.f87429a = f0Var2;
                            i1Var7.f4759e = f0Var2;
                        }
                        return new p0();
                    }
                };
                i0Var4.t0(objU10);
            }
            androidx.compose.runtime.j.e(jVar, (Function1) objU10, i0Var4);
            final Function1 i0Var17 = i1Var5.v;
            if (i2 == 1) {
                z23 = true;
            } else {
                z23 = false;
            }
            final int i112 = jVar.f8518e;
            androidx.compose.ui.q qVarA115 = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.x1
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    androidx.compose.runtime.i0 i0Var18 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                    i0Var18.j0(851809892);
                    Object objU19 = i0Var18.U();
                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                    if (objU19 == w0Var3) {
                        objU19 = new androidx.compose.foundation.text.selection.b1();
                        i0Var18.t0(objU19);
                    }
                    androidx.compose.foundation.text.selection.b1 b1Var4 = (androidx.compose.foundation.text.selection.b1) objU19;
                    Object objU20 = i0Var18.U();
                    if (objU20 == w0Var3) {
                        objU20 = new u0();
                        i0Var18.t0(objU20);
                    }
                    w1 w1Var = new w1(i1Var5, p0Var4, yVar, z2110, z23, b1Var4, rVar2, s2Var, (u0) objU20, i0Var17, i112);
                    boolean zI115 = i0Var18.i(w1Var);
                    Object objU21 = i0Var18.U();
                    if (zI115 || objU21 == w0Var3) {
                        TextFieldKeyInputKt$textFieldKeyInput$2$1$1 textFieldKeyInputKt$textFieldKeyInput$2$1$1 = new TextFieldKeyInputKt$textFieldKeyInput$2$1$1(1, w1Var, w1.class, Labels.HyperSdk.PROCESS, "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
                        i0Var18.t0(textFieldKeyInputKt$textFieldKeyInput$2$1$1);
                        objU21 = textFieldKeyInputKt$textFieldKeyInput$2$1$1;
                    }
                    androidx.compose.ui.q qVarA116 = androidx.compose.ui.input.key.d.a(androidx.compose.ui.n.b, (Function1) ((kotlin.reflect.f) objU21));
                    i0Var18.s(false);
                    return qVarA116;
                }
            });
            i12 = jVar.f8517d;
            if (i12 == 7) {
                z24 = false;
            } else {
                z24 = true;
            }
            boolean zBooleanValue6 = ((Boolean) h1Var.getValue()).booleanValue();
            zH = i0Var4.h(z24) | i0Var4.i(bVar2);
            objU11 = i0Var4.U();
            if (zH) {
                objU11 = new c0(z24, bVar2, 0);
                i0Var4.t0(objU11);
            } else {
                objU11 = new c0(z24, bVar2, 0);
                i0Var4.t0(objU11);
            }
            androidx.compose.ui.q qVarA116 = androidx.compose.foundation.text.handwriting.b.a(zBooleanValue6, z24, (Function0) objU11);
            b1Var3 = (androidx.compose.ui.graphics.w) i0Var4.k(h.f4729a);
            j3 = ((androidx.compose.ui.graphics.a0) i0Var4.k(h.b)).f7017a;
            if (!androidx.compose.ui.graphics.a0.d(j3, androidx.compose.ui.graphics.i0.b(1308617531))) {
                b1Var3 = new androidx.compose.ui.graphics.b1(j3);
            }
            zI4 = i0Var4.i(i1Var5) | i0Var4.g(b1Var3);
            objU12 = i0Var4.U();
            if (zI4) {
                objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                i0Var4.t0(objU12);
            } else {
                objU12 = new androidx.compose.foundation.y(4, i1Var5, b1Var3);
                i0Var4.t0(objU12);
            }
            i13 = 0;
            final i2 i2Var7 = i2Var;
            androidx.compose.ui.q qVarA117 = androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.layout.j1.b(androidx.compose.ui.j.a(androidx.compose.ui.input.key.d.b(androidx.compose.ui.input.key.d.b(androidx.compose.foundation.text.input.internal.q.a(qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU12)), bVar2, i1Var5, p0Var4).then(qVarA116).then(qVar18), new s0(jVar2, i1Var5)), new s0(i13, i1Var5, p0Var4)).then(qVarA115), androidx.compose.ui.platform.t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.d2
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    i2 i2Var8 = i2Var7;
                    androidx.compose.runtime.h1 h1Var2 = i2Var8.f4773f;
                    ((Integer) obj3).getClass();
                    androidx.compose.runtime.i0 i0Var18 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                    i0Var18.j0(-2137546592);
                    boolean z2113 = ((Orientation) ((w2) h1Var2).getValue()) == Orientation.Vertical || !(i0Var18.k(androidx.compose.ui.platform.i1.n) == LayoutDirection.Rtl);
                    boolean zG14 = i0Var18.g(i2Var8);
                    Object objU19 = i0Var18.U();
                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                    if (zG14 || objU19 == w0Var3) {
                        objU19 = new androidx.compose.foundation.w(i2Var8, 2);
                        i0Var18.t0(objU19);
                    }
                    androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((Function1) objU19, i0Var18);
                    Object objU20 = i0Var18.U();
                    if (objU20 == w0Var3) {
                        androidx.compose.foundation.gestures.l lVar2 = new androidx.compose.foundation.gestures.l(new androidx.compose.foundation.gestures.g1(h1VarW2, 0));
                        i0Var18.t0(lVar2);
                        objU20 = lVar2;
                    }
                    androidx.compose.foundation.gestures.f1 f1Var2 = (androidx.compose.foundation.gestures.f1) objU20;
                    boolean zG15 = i0Var18.g(f1Var2) | i0Var18.g(i2Var8);
                    Object objU21 = i0Var18.U();
                    if (zG15 || objU21 == w0Var3) {
                        objU21 = new g2(f1Var2, i2Var8);
                        i0Var18.t0(objU21);
                    }
                    androidx.compose.ui.q qVarB13 = androidx.compose.foundation.gestures.a1.b((g2) objU21, (Orientation) ((w2) h1Var2).getValue(), z2 && i2Var8.b.i() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2113, lVar);
                    i0Var18.s(false);
                    return qVarB13;
                }
            }).then(qVarD5).then(cVar15), new i0(i1Var5, i13)), new androidx.compose.foundation.text.selection.h0(p0Var4, d0Var));
            if (z2) {
                i13 = 1;
            }
            if (i13 == 0) {
                qVarA3 = nVar;
            } else {
                qVarA3 = nVar;
            }
            final boolean z2113 = i13;
            final androidx.compose.ui.q qVar19 = qVarA3;
            androidx.compose.runtime.i0 i0Var18 = i0Var4;
            final androidx.compose.ui.unit.d dVar10 = dVar2;
            final androidx.compose.foundation.relocation.c cVar16 = cVar4;
            final androidx.compose.ui.q qVar110 = qVarA2;
            Function2 function1110 = new Function2() { // from class: androidx.compose.foundation.text.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var19 = (androidx.compose.runtime.i0) mVar3;
                    if (i0Var19.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final i1 i1Var7 = i1Var5;
                        final androidx.compose.ui.text.b1 b1Var4 = b1Var;
                        final int i113 = i3;
                        final int i114 = i2;
                        final i2 i2Var8 = i2Var7;
                        final androidx.compose.ui.text.input.y yVar15 = yVar;
                        final androidx.compose.ui.graphics.a aVar2 = aVar;
                        final androidx.compose.ui.q qVar111 = qVar110;
                        final androidx.compose.ui.q qVar112 = qVarA114;
                        final androidx.compose.ui.q qVar113 = qVarB12;
                        final androidx.compose.ui.q qVar114 = qVar19;
                        final androidx.compose.foundation.relocation.c cVar17 = cVar16;
                        final androidx.compose.foundation.text.selection.p0 p0Var113 = p0Var4;
                        final boolean z30 = z2113;
                        final boolean z31 = z3;
                        final Function1 function1111 = function2;
                        final androidx.compose.ui.text.input.r rVar12 = rVar2;
                        final androidx.compose.ui.unit.d dVar11 = dVar10;
                        cVar.invoke(androidx.compose.runtime.internal.g.d(-44346382, new Function2() { // from class: androidx.compose.foundation.text.f0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                androidx.compose.ui.q u2Var;
                                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                androidx.compose.runtime.i0 i0Var110 = (androidx.compose.runtime.i0) mVar4;
                                if (i0Var110.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    final i1 i1Var8 = i1Var7;
                                    androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n2.i(((androidx.compose.ui.unit.g) ((w2) i1Var8.f4761g).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b);
                                    int i20 = i113;
                                    final int i21 = i114;
                                    x.c(i20, i21);
                                    androidx.compose.ui.text.b1 b1Var5 = b1Var4;
                                    if (i20 != 1 || i21 != Integer.MAX_VALUE) {
                                        qVarI = qVarI.then(new x0(b1Var5, i20, i21));
                                    }
                                    boolean zI115 = i0Var110.i(i1Var8);
                                    Object objU19 = i0Var110.U();
                                    if (zI115 || objU19 == androidx.compose.runtime.l.f6605a) {
                                        objU19 = new androidx.compose.foundation.relocation.b(i1Var8, 2);
                                        i0Var110.t0(objU19);
                                    }
                                    Function0 function0 = (Function0) objU19;
                                    i2 i2Var9 = i2Var8;
                                    Orientation orientation2 = (Orientation) ((w2) i2Var9.f4773f).getValue();
                                    final androidx.compose.ui.text.input.y yVar16 = yVar15;
                                    long j7 = yVar16.b;
                                    int i22 = androidx.compose.ui.text.a1.f8308c;
                                    int iF = (int) (j7 >> 32);
                                    long j8 = i2Var9.f4772e;
                                    if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                        iF = androidx.compose.ui.text.a1.f(j7);
                                    }
                                    i2Var9.f4772e = yVar16.b;
                                    androidx.compose.ui.text.input.g0 g0VarA2 = x.a(aVar2, yVar16.f8540a);
                                    int i23 = e2.f4695a[orientation2.ordinal()];
                                    if (i23 == 1) {
                                        u2Var = new u2(i2Var9, iF, g0VarA2, function0);
                                    } else {
                                        if (i23 != 2) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        u2Var = new a1(i2Var9, iF, g0VarA2, function0);
                                    }
                                    androidx.compose.ui.q qVarA118 = androidx.compose.foundation.relocation.d.a(androidx.compose.ui.draw.n.b(qVarI).then(u2Var).then(qVar111).then(qVar112).then(new k2(b1Var5)).then(qVar113).then(qVar114), cVar17);
                                    final androidx.compose.foundation.text.selection.p0 p0Var114 = p0Var113;
                                    final boolean z32 = z30;
                                    final boolean z33 = z31;
                                    final Function1 function1112 = function1111;
                                    final androidx.compose.ui.text.input.r rVar13 = rVar12;
                                    final androidx.compose.ui.unit.d dVar12 = dVar11;
                                    androidx.compose.foundation.text.selection.y.a(qVarA118, androidx.compose.runtime.internal.g.d(1412697320, new Function2() { // from class: androidx.compose.foundation.text.g0
                                        /* JADX WARN: Code duplicated, block: B:20:0x0091  */
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj5, Object obj6) {
                                            boolean z34;
                                            androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj5;
                                            int iIntValue3 = ((Integer) obj6).intValue();
                                            androidx.compose.runtime.i0 i0Var111 = (androidx.compose.runtime.i0) mVar5;
                                            if (i0Var111.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                i1 i1Var9 = i1Var8;
                                                n0 n0Var = new n0(i1Var9, function1112, yVar16, rVar13, dVar12, i21);
                                                int iHashCode = Long.hashCode(i0Var111.T);
                                                androidx.compose.runtime.internal.k kVarM = i0Var111.m();
                                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var111, androidx.compose.ui.n.b);
                                                androidx.compose.ui.node.g.N0.getClass();
                                                Function0 function1113 = androidx.compose.ui.node.f.b;
                                                i0Var111.n0();
                                                if (i0Var111.S) {
                                                    i0Var111.l(function1113);
                                                } else {
                                                    i0Var111.w0();
                                                }
                                                androidx.compose.runtime.j.r(i0Var111, n0Var, androidx.compose.ui.node.f.f7797g);
                                                androidx.compose.runtime.j.r(i0Var111, kVarM, androidx.compose.ui.node.f.f7796f);
                                                androidx.compose.runtime.j.r(i0Var111, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                androidx.compose.runtime.j.q(i0Var111, androidx.compose.ui.node.f.f7801k);
                                                androidx.compose.runtime.j.r(i0Var111, qVarD, androidx.compose.ui.node.f.f7794d);
                                                i0Var111.s(true);
                                                HandleState handleStateA = i1Var9.a();
                                                HandleState handleState = HandleState.None;
                                                boolean z35 = z32;
                                                if (handleStateA != handleState && i1Var9.c() != null) {
                                                    androidx.compose.ui.layout.c0 c0VarC = i1Var9.c();
                                                    c0VarC.getClass();
                                                    z34 = c0VarC.f() && z35;
                                                }
                                                androidx.compose.foundation.text.selection.p0 p0Var115 = p0Var114;
                                                t0.h(p0Var115, z34, i0Var111, 0);
                                                if (i1Var9.a() == HandleState.Cursor && !z33 && z35) {
                                                    i0Var111.j0(-714666198);
                                                    t0.i(p0Var115, i0Var111, 0);
                                                    i0Var111.s(false);
                                                } else {
                                                    i0Var111.j0(-714589318);
                                                    i0Var111.s(false);
                                                }
                                            } else {
                                                i0Var111.c0();
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var110), i0Var110, 48);
                                } else {
                                    i0Var110.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var19), i0Var19, 6);
                    } else {
                        i0Var19.c0();
                    }
                    return Unit.f87273a;
                }
            };
            i0Var = i0Var18;
            f(qVarA117, p0Var4, androidx.compose.runtime.internal.g.d(-814563849, function1110, i0Var), i0Var, 384);
        } else {
            i0Var = i0Var5;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    t0.e(yVar, function1, qVar, b1Var, aVar, function2, lVar, wVar, z, i2, i3, jVar, g1Var, z2, z3, cVar, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(androidx.compose.ui.q qVar, androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2036174316);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.i(p0Var) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            d(p0Var, fVar, i0Var, (i3 >> 3) & 126);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(qVar, p0Var, fVar, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.compose.foundation.text.p2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.runtime.h1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r5v13, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [androidx.compose.runtime.h1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v28 */
    public static final void g(final androidx.compose.ui.q qVar, final androidx.compose.ui.text.h hVar, final Function1 function1, final boolean z, final Map map, final androidx.compose.ui.text.b1 b1Var, final int i2, final boolean z2, final int i3, final int i4, final androidx.compose.ui.text.font.h hVar2, final androidx.compose.ui.graphics.d0 d0Var, final Function1 function2, androidx.compose.runtime.m mVar, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        androidx.compose.ui.graphics.d0 d0Var2;
        ?? r5;
        final ?? r0;
        Function0 function0;
        Pair pair;
        Function1 function3;
        ?? r8;
        int i10;
        Object obj;
        Object q2Var;
        Object obj2;
        ?? r7 = (androidx.compose.runtime.i0) mVar;
        r7.l0(-2118572703);
        if ((i5 & 6) == 0) {
            i7 = (r7.g(qVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= r7.g(hVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= r7.i(function1) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= r7.h(z) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= r7.i(map) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= r7.g(b1Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i5) == 0) {
            i8 = i2;
            i7 |= r7.e(i8) ? 1048576 : 524288;
        } else {
            i8 = i2;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= r7.h(z2) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= r7.e(i3) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= r7.e(i4) ? 536870912 : 268435456;
        }
        if ((i6 & 6) == 0) {
            i9 = i6 | (r7.i(hVar2) ? 4 : 2);
        } else {
            i9 = i6;
        }
        if ((i6 & 48) == 0) {
            i9 |= r7.i(null) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            d0Var2 = d0Var;
            i9 |= r7.i(d0Var2) ? 256 : 128;
        } else {
            d0Var2 = d0Var;
        }
        if ((i6 & 3072) == 0) {
            i9 |= r7.i(function2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i9 |= (32768 & i6) == 0 ? r7.g(null) : r7.i(null) ? 16384 : 8192;
        }
        if (r7.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i9 & 9363) == 9362) ? false : true)) {
            boolean zF = kotlin.jvm.internal.m.F(hVar);
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zF) {
                r7.j0(145641571);
                boolean z3 = (i7 & 112) == 32;
                Object objU = r7.U();
                Object obj3 = objU;
                if (z3 || objU == w0Var) {
                    p2 p2Var = new p2(hVar);
                    r7.t0(p2Var);
                    obj3 = p2Var;
                }
                r7.s(false);
                r0 = (p2) obj3;
            } else {
                r7.j0(145707228);
                r7.s(false);
                r0 = 0;
            }
            if (kotlin.jvm.internal.m.F(hVar)) {
                r7.j0(145905443);
                boolean zG = ((i7 & 112) == 32) | r7.g(r0);
                Object objU2 = r7.U();
                Object obj4 = objU2;
                if (zG || objU2 == w0Var) {
                    androidx.activity.compose.g gVar = new androidx.activity.compose.g(7, (Object) r0, hVar);
                    r7.t0(gVar);
                    obj4 = gVar;
                }
                function0 = (Function0) obj4;
                r7.s(false);
            } else {
                r7.j0(146002721);
                boolean z4 = (i7 & 112) == 32;
                Object objU3 = r7.U();
                Object obj5 = objU3;
                if (z4 || objU3 == w0Var) {
                    androidx.activity.e eVar = new androidx.activity.e(hVar, 8);
                    r7.t0(eVar);
                    obj5 = eVar;
                }
                function0 = (Function0) obj5;
                r7.s(false);
            }
            if (z) {
                pair = f.c(hVar, map);
                function3 = null;
            } else {
                pair = new Pair(null, null);
                function3 = null;
            }
            List list = (List) pair.f87263a;
            List list2 = (List) pair.b;
            if (z) {
                r7.j0(146318828);
                Object objU4 = r7.U();
                Object obj6 = objU4;
                if (objU4 == w0Var) {
                    androidx.compose.runtime.h1 h1VarP = androidx.compose.runtime.t.p(function3);
                    r7.t0(h1VarP);
                    obj6 = h1VarP;
                }
                r7.s(false);
                r8 = (androidx.compose.runtime.h1) obj6;
            } else {
                r7.j0(146406588);
                r7.s(false);
                r8 = function3;
            }
            if (z) {
                r7.j0(146499837);
                boolean zG2 = r7.g(r8);
                Object objU5 = r7.U();
                if (zG2 || objU5 == w0Var) {
                    n nVar = new n(1, r8);
                    r7.t0(nVar);
                    obj2 = nVar;
                } else {
                    obj2 = objU5;
                }
                r7.s(false);
                function3 = (Function1) obj2;
            } else {
                r7.j0(146571260);
                r7.s(false);
            }
            int i11 = (i7 >> 3) & 14;
            s.a(hVar, b1Var, hVar2, list, r7);
            androidx.compose.ui.text.h hVar3 = (androidx.compose.ui.text.h) function0.invoke();
            boolean zI = r7.i(r0) | ((i7 & 896) == 256);
            Object objU6 = r7.U();
            if (zI || objU6 == w0Var) {
                i10 = 0;
                p pVar = new p(r0, function1, i10);
                r7.t0(pVar);
                obj = pVar;
            } else {
                i10 = 0;
                obj = objU6;
            }
            ?? r2 = i10;
            ?? r6 = r7;
            ?? r3 = r8;
            androidx.compose.ui.q qVarQ = q(qVar, hVar3, b1Var, (Function1) obj, i8, z2, i3, i4, hVar2, list, function3, d0Var2, function2);
            if (z) {
                r6.j0(147927697);
                boolean zI2 = r6.i(r0);
                Object objU7 = r6.U();
                Object obj7 = objU7;
                if (zI2 || objU7 == w0Var) {
                    final int i12 = 1;
                    Function0 function4 = new Function0() { // from class: androidx.compose.foundation.text.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            androidx.compose.ui.text.w0 w0Var2;
                            androidx.compose.ui.text.w0 w0Var3;
                            int i13 = i12;
                            boolean zE = false;
                            androidx.compose.ui.text.h hVar4 = null;
                            p2 p2Var2 = r0;
                            switch (i13) {
                                case 0:
                                    if (p2Var2 != null) {
                                        androidx.compose.ui.text.h hVar5 = p2Var2.b;
                                        androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) ((w2) p2Var2.f5016a).getValue();
                                        if (x0Var != null && (w0Var2 = x0Var.f8700a) != null) {
                                            hVar4 = w0Var2.f8684a;
                                        }
                                        zE = Intrinsics.e(hVar5, hVar4);
                                    }
                                    return Boolean.valueOf(zE);
                                default:
                                    if (p2Var2 != null) {
                                        androidx.compose.ui.text.h hVar6 = p2Var2.b;
                                        androidx.compose.ui.text.x0 x0Var2 = (androidx.compose.ui.text.x0) ((w2) p2Var2.f5016a).getValue();
                                        if (x0Var2 != null && (w0Var3 = x0Var2.f8700a) != null) {
                                            hVar4 = w0Var3.f8684a;
                                        }
                                        zE = Intrinsics.e(hVar6, hVar4);
                                    }
                                    return Boolean.valueOf(zE);
                            }
                        }
                    };
                    r6.t0(function4);
                    obj7 = function4;
                }
                Function0 function5 = (Function0) obj7;
                boolean zG3 = r6.g(r3);
                Object objU8 = r6.U();
                Object obj8 = objU8;
                if (zG3 || objU8 == w0Var) {
                    androidx.compose.foundation.lazy.o oVar = new androidx.compose.foundation.lazy.o(3, r3);
                    r6.t0(oVar);
                    obj8 = oVar;
                }
                q2Var = new q2(function5, (Function0) obj8);
                r6.s(r2);
            } else {
                r6.j0(147750935);
                boolean zI3 = r6.i(r0);
                Object objU9 = r6.U();
                Object obj9 = objU9;
                if (zI3 || objU9 == w0Var) {
                    final int i13 = r2 == true ? 1 : 0;
                    Function0 function6 = new Function0() { // from class: androidx.compose.foundation.text.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            androidx.compose.ui.text.w0 w0Var2;
                            androidx.compose.ui.text.w0 w0Var3;
                            int i14 = i13;
                            boolean zE = false;
                            androidx.compose.ui.text.h hVar4 = null;
                            p2 p2Var2 = r0;
                            switch (i14) {
                                case 0:
                                    if (p2Var2 != null) {
                                        androidx.compose.ui.text.h hVar5 = p2Var2.b;
                                        androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) ((w2) p2Var2.f5016a).getValue();
                                        if (x0Var != null && (w0Var2 = x0Var.f8700a) != null) {
                                            hVar4 = w0Var2.f8684a;
                                        }
                                        zE = Intrinsics.e(hVar5, hVar4);
                                    }
                                    return Boolean.valueOf(zE);
                                default:
                                    if (p2Var2 != null) {
                                        androidx.compose.ui.text.h hVar6 = p2Var2.b;
                                        androidx.compose.ui.text.x0 x0Var2 = (androidx.compose.ui.text.x0) ((w2) p2Var2.f5016a).getValue();
                                        if (x0Var2 != null && (w0Var3 = x0Var2.f8700a) != null) {
                                            hVar4 = w0Var3.f8684a;
                                        }
                                        zE = Intrinsics.e(hVar6, hVar4);
                                    }
                                    return Boolean.valueOf(zE);
                            }
                        }
                    };
                    r6.t0(function6);
                    obj9 = function6;
                }
                q2Var = new l1((Function0) obj9, r2 == true ? 1 : 0);
                r6.s(r2);
            }
            int iHashCode = Long.hashCode(r6.T);
            androidx.compose.runtime.internal.k kVarM = r6.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r6, qVarQ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            r6.n0();
            if (r6.S) {
                r6.l(function7);
            } else {
                r6.w0();
            }
            androidx.compose.runtime.j.r(r6, q2Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r6, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r6, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r6, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r6, qVarD, androidx.compose.ui.node.f.f7794d);
            if (r0 == 0) {
                r6.j0(-433557001);
            } else {
                r6.j0(-291080374);
                r0.a(r6, r2 == true ? 1 : 0);
            }
            r6.s(r2);
            if (list2 == null) {
                r6.j0(-433506223);
                r6.s(r2);
            } else {
                r6.j0(-433506222);
                f.a(hVar, list2, r6, i11);
                r6.s(r2);
            }
            r6.s(true);
            r5 = r6;
        } else {
            ?? r9 = r7;
            r9.c0();
            r5 = r9;
        }
        androidx.compose.runtime.y1 y1VarW = r5.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i6);
                    t0.g(qVar, hVar, function1, z, map, b1Var, i2, z2, i3, i4, hVar2, d0Var, function2, (androidx.compose.runtime.m) obj10, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(final androidx.compose.foundation.text.selection.p0 p0Var, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        m2 m2VarD;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(626339208);
        int i3 = (i0Var.i(p0Var) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.c0();
        } else if (z) {
            i0Var.j0(1530097388);
            i1 i1Var = p0Var.f5195d;
            androidx.compose.ui.text.x0 x0Var = null;
            if (i1Var != null && (m2VarD = i1Var.d()) != null) {
                androidx.compose.ui.text.x0 x0Var2 = m2VarD.f4920a;
                i1 i1Var2 = p0Var.f5195d;
                if (!(i1Var2 != null ? i1Var2.p : true)) {
                    x0Var = x0Var2;
                }
            }
            if (x0Var == null) {
                i0Var.j0(1530097387);
                i0Var.s(false);
            } else {
                i0Var.j0(1530097388);
                if (androidx.compose.ui.text.a1.c(p0Var.o().b)) {
                    i0Var.j0(2110860558);
                    i0Var.s(false);
                } else {
                    i0Var.j0(2109807302);
                    int iB = p0Var.b.b((int) (p0Var.o().b >> 32));
                    int iB2 = p0Var.b.b((int) (p0Var.o().b & 4294967295L));
                    ResolvedTextDirection resolvedTextDirectionA = x0Var.a(iB);
                    ResolvedTextDirection resolvedTextDirectionA2 = x0Var.a(Math.max(iB2 - 1, 0));
                    i1 i1Var3 = p0Var.f5195d;
                    if (i1Var3 == null || !((Boolean) ((w2) i1Var3.f4767m).getValue()).booleanValue()) {
                        i0Var.j0(2110490542);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(2110225306);
                        androidx.compose.foundation.text.selection.y.b(true, resolvedTextDirectionA, p0Var, i0Var, ((i3 << 6) & 896) | 6);
                        i0Var.s(false);
                    }
                    i1 i1Var4 = p0Var.f5195d;
                    if (i1Var4 == null || !((Boolean) ((w2) i1Var4.n).getValue()).booleanValue()) {
                        i0Var.j0(2110838734);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(2110574459);
                        androidx.compose.foundation.text.selection.y.b(false, resolvedTextDirectionA2, p0Var, i0Var, ((i3 << 6) & 896) | 6);
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                }
                i1 i1Var5 = p0Var.f5195d;
                if (i1Var5 != null) {
                    androidx.compose.runtime.h1 h1Var = i1Var5.f4766l;
                    if (!Intrinsics.e(p0Var.t.f8540a.b, p0Var.o().f8540a.b)) {
                        ((w2) h1Var).setValue(Boolean.FALSE);
                    }
                    if (i1Var5.b()) {
                        if (((Boolean) ((w2) h1Var).getValue()).booleanValue()) {
                            p0Var.s();
                        } else {
                            p0Var.p();
                        }
                    }
                }
                i0Var.s(false);
            }
            i0Var.s(false);
        } else {
            i0Var.j0(1989076778);
            i0Var.s(false);
            p0Var.p();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, i2) { // from class: androidx.compose.foundation.text.h0
                public final /* synthetic */ boolean b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    t0.h(this.f4730a, this.b, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.text.h hVarN;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1436003720);
        int i3 = 2;
        int i4 = (i0Var.i(p0Var) ? 4 : 2) | i2;
        int i5 = 1;
        int i6 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            i1 i1Var = p0Var.f5195d;
            if (i1Var == null || !((Boolean) ((w2) i1Var.o).getValue()).booleanValue() || (hVarN = p0Var.n()) == null || hVarN.b.length() <= 0) {
                i0Var.j0(-2111042550);
                i0Var.s(false);
            } else {
                i0Var.j0(-2112351432);
                boolean zG = i0Var.g(p0Var);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new androidx.compose.foundation.text.selection.m0(p0Var);
                    i0Var.t0(objU);
                }
                q1 q1Var = (q1) objU;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
                androidx.compose.ui.text.input.r rVar = p0Var.b;
                long j2 = p0Var.o().b;
                int i7 = androidx.compose.ui.text.a1.f8308c;
                int iB = rVar.b((int) (j2 >> 32));
                i1 i1Var2 = p0Var.f5195d;
                m2 m2VarD = i1Var2 != null ? i1Var2.d() : null;
                m2VarD.getClass();
                androidx.compose.ui.text.x0 x0Var = m2VarD.f4920a;
                androidx.compose.ui.geometry.c cVarC = x0Var.c(kotlin.ranges.r.d(iB, 0, x0Var.f8700a.f8684a.b.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((dVar.v0(2.0f) / 2.0f) + cVarC.f6993a)) << 32) | (((long) Float.floatToRawIntBits(cVarC.f6995d)) & 4294967295L);
                boolean zF = i0Var.f(jFloatToRawIntBits);
                Object objU2 = i0Var.U();
                if (zF || objU2 == w0Var) {
                    objU2 = new q0(jFloatToRawIntBits);
                    i0Var.t0(objU2);
                }
                androidx.compose.foundation.text.selection.l lVar = (androidx.compose.foundation.text.selection.l) objU2;
                boolean zI = i0Var.i(q1Var) | i0Var.i(p0Var);
                Object objU3 = i0Var.U();
                if (zI || objU3 == w0Var) {
                    objU3 = new r0(i6, q1Var, p0Var);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(androidx.compose.ui.n.b, q1Var, (PointerInputEventHandler) objU3);
                boolean zF2 = i0Var.f(jFloatToRawIntBits);
                Object objU4 = i0Var.U();
                if (zF2 || objU4 == w0Var) {
                    objU4 = new c(jFloatToRawIntBits, i5);
                    i0Var.t0(objU4);
                }
                d.a(lVar, androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU4), 0L, i0Var, 0);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.g0(p0Var, i2, i3);
        }
    }

    public static final androidx.compose.ui.geometry.c j(androidx.compose.ui.layout.s1 s1Var, int i2, androidx.compose.ui.text.input.g0 g0Var, androidx.compose.ui.text.x0 x0Var, boolean z, int i3) {
        androidx.compose.ui.geometry.c cVarC = x0Var != null ? x0Var.c(g0Var.b.b(i2)) : androidx.compose.ui.geometry.c.f6992e;
        float f2 = cVarC.f6993a;
        int iS = s1Var.S(2.0f);
        return new androidx.compose.ui.geometry.c(z ? (i3 - f2) - iS : f2, cVarC.b, z ? i3 - f2 : iS + f2, cVarC.f6995d);
    }

    public static final boolean k(int i2, KeyEvent keyEvent) {
        return in.swiggy.android.feature.home.bookinghud.f.w(in.swiggy.android.feature.fingerprint.e.M(keyEvent)) == i2;
    }

    public static final ArrayList l(List list, Function0 function0) {
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return null;
        }
        c1 c1Var = new c1();
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i2);
            Object objM = y0Var.m();
            objM.getClass();
            in.swiggy.android.mxn.grid.helpers.i iVarH = ((r2) objM).a().h(c1Var);
            arrayList.add(new Pair(y0Var.R(com.facebook.appevents.f.r(iVarH.q(), iVarH.q(), iVarH.n(), iVarH.n())), iVarH.o()));
        }
        return arrayList;
    }

    public static final int m(float f2) {
        return Math.round((float) Math.ceil(f2));
    }

    public static final void n(i1 i1Var) {
        androidx.compose.ui.text.input.f0 f0Var = i1Var.f4759e;
        if (f0Var != null) {
            i1Var.v.invoke(androidx.compose.ui.text.input.y.a((androidx.compose.ui.text.input.y) i1Var.f4758d.f12620a, null, 0L, 3));
            androidx.compose.ui.text.input.z zVar = f0Var.f8506a;
            if (androidx.activity.a.D(zVar.b, f0Var)) {
                zVar.f8542a.b();
            }
        }
        i1Var.f4759e = null;
    }

    public static final void o(i1 i1Var, androidx.compose.ui.text.input.y yVar, androidx.compose.ui.text.input.r rVar) {
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            m2 m2VarD = i1Var.d();
            if (m2VarD == null) {
                return;
            }
            androidx.compose.ui.text.input.f0 f0Var = i1Var.f4759e;
            if (f0Var == null) {
                return;
            }
            androidx.compose.ui.layout.c0 c0VarC = i1Var.c();
            if (c0VarC == null) {
                return;
            }
            x.b(yVar, i1Var.f4756a, m2VarD.f4920a, c0VarC, f0Var, i1Var.b(), rVar);
        } finally {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
        }
    }

    public static final void p(androidx.compose.ui.text.input.z zVar, i1 i1Var, androidx.compose.ui.text.input.y yVar, androidx.compose.ui.text.input.j jVar, androidx.compose.ui.text.input.r rVar) {
        androidx.work.impl.model.c cVar = i1Var.f4758d;
        i0 i0Var = i1Var.v;
        i0 i0Var2 = i1Var.w;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        e0 e0Var = new e0(1, cVar, i0Var, ref$ObjectRef);
        androidx.compose.ui.text.input.t tVar = zVar.f8542a;
        tVar.f(yVar, jVar, e0Var, i0Var2);
        androidx.compose.ui.text.input.f0 f0Var = new androidx.compose.ui.text.input.f0(zVar, tVar);
        zVar.b.set(f0Var);
        ref$ObjectRef.f87429a = f0Var;
        i1Var.f4759e = f0Var;
        o(i1Var, yVar, rVar);
    }

    public static final androidx.compose.ui.q q(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, androidx.compose.ui.text.b1 b1Var, Function1 function1, int i2, boolean z, int i3, int i4, androidx.compose.ui.text.font.h hVar2, List list, Function1 function2, androidx.compose.ui.graphics.d0 d0Var, Function1 function3) {
        return qVar.then(androidx.compose.ui.n.b).then(new androidx.compose.foundation.text.modifiers.f(hVar, b1Var, hVar2, function1, i2, z, i3, i4, list, function2, d0Var, function3));
    }
}
