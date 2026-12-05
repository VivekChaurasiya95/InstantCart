package in.swiggy.dls.common_component_kit.view;

import androidx.compose.foundation.text.g1;
import androidx.compose.foundation.text.h1;
import androidx.compose.foundation.text.k;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.input.h0;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.widget.searchsuggestion.nudge.compose.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f79807a = new f(new in.swiggy.android.mediabucketizer.video.a(7), false, 1716151372);

    /* JADX WARN: Code duplicated, block: B:101:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
    public static final void a(final String str, final Function1 function1, final q qVar, boolean z, final b1 b1Var, h1 h1Var, g1 g1Var, final boolean z2, int i2, int i3, androidx.compose.ui.graphics.a aVar, Function1 function2, final androidx.compose.ui.graphics.b1 b1Var2, kotlin.jvm.functions.c cVar, boolean z3, m mVar, final int i4, final int i5) {
        int i6;
        Function1 function3;
        h1 h1Var2;
        int i7;
        g1 g1Var2;
        int i8;
        int i9;
        int i10;
        boolean z4;
        i0 i0Var;
        final boolean z5;
        final int i11;
        final androidx.compose.ui.graphics.a aVar2;
        final kotlin.jvm.functions.c cVar2;
        final boolean z6;
        final h1 h1Var3;
        final g1 g1Var3;
        final int i12;
        final Function1 function4;
        y1 y1VarW;
        h1 h1Var4;
        g1 g1Var4;
        int i13;
        Object objU;
        int i14;
        int i15;
        Function1 function5;
        androidx.compose.ui.graphics.a aVar3;
        kotlin.jvm.functions.c cVar3;
        boolean z7;
        boolean z8;
        int i16;
        int i17;
        str.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1187585478);
        if ((i4 & 6) == 0) {
            i6 = (i0Var2.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            function3 = function1;
            i6 |= i0Var2.i(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i18 = i6 | 27648;
        if ((196608 & i4) == 0) {
            i18 |= i0Var2.g(b1Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i19 = i5 & 64;
        if (i19 == 0) {
            if ((1572864 & i4) == 0) {
                h1Var2 = h1Var;
                i18 |= i0Var2.g(h1Var2) ? 1048576 : 524288;
            }
            i7 = i5 & 128;
            if (i7 != 0) {
                if ((12582912 & i4) == 0) {
                    g1Var2 = g1Var;
                    if (i0Var2.g(g1Var2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i18 |= i8;
                }
                if ((100663296 & i4) == 0) {
                    if (i0Var2.h(z2)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i18 |= i17;
                }
                if ((805306368 & i4) == 0) {
                    i18 |= 268435456;
                }
                if (i0Var2.g(b1Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i10 = i9 | 1772982;
                if ((306783379 & i18) == 306783378 || (i10 & 599187) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (i0Var2.Z(i18 & 1, z4)) {
                    i0Var2.e0();
                    if ((i4 & 1) != 0 || i0Var2.F()) {
                        if (i19 != 0) {
                            h1Var4 = h1.f4731e;
                        } else {
                            h1Var4 = h1Var2;
                        }
                        if (i7 != 0) {
                            g1Var4 = g1.f4721g;
                        } else {
                            g1Var4 = g1Var2;
                        }
                        if (z2) {
                            i13 = 1;
                        } else {
                            i13 = Integer.MAX_VALUE;
                        }
                        int i20 = i18 & (-1879048193);
                        objU = i0Var2.U();
                        if (objU == l.f6605a) {
                            objU = new e(19);
                            i0Var2.t0(objU);
                        }
                        i14 = i20;
                        h1Var3 = h1Var4;
                        g1Var3 = g1Var4;
                        i15 = i13;
                        function5 = (Function1) objU;
                        aVar3 = h0.f8512a;
                        cVar3 = f79807a;
                        z7 = true;
                        z8 = true;
                        i16 = 1;
                    } else {
                        i0Var2.c0();
                        i15 = i2;
                        i16 = i3;
                        aVar3 = aVar;
                        function5 = function2;
                        cVar3 = cVar;
                        i14 = i18 & (-1879048193);
                        h1Var3 = h1Var2;
                        g1Var3 = g1Var2;
                        z7 = z;
                        z8 = z3;
                    }
                    i0Var2.t();
                    boolean z9 = z8;
                    boolean z10 = z7;
                    i0Var = i0Var2;
                    i11 = i15;
                    i12 = i16;
                    aVar2 = aVar3;
                    function4 = function5;
                    kotlin.jvm.functions.c cVar4 = cVar3;
                    k.b(str, function3, qVar, z10, false, b1.b(b1Var, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z8), null, 16252927), h1Var3, g1Var3, z2, i11, i12, aVar2, function4, null, b1Var2, cVar4, i0Var, i14 & 2147024894, i10 & 524286, 0);
                    z5 = z10;
                    cVar2 = cVar4;
                    z6 = z9;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z5 = z;
                    i11 = i2;
                    aVar2 = aVar;
                    cVar2 = cVar;
                    z6 = z3;
                    h1Var3 = h1Var2;
                    g1Var3 = g1Var2;
                    i12 = i3;
                    function4 = function2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i4 | 1);
                            a.a(str, function1, qVar, z5, b1Var, h1Var3, g1Var3, z2, i11, i12, aVar2, function4, b1Var2, cVar2, z6, (m) obj, iT, i5);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i18 |= 12582912;
            g1Var2 = g1Var;
            if ((100663296 & i4) == 0) {
                if (i0Var2.h(z2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i18 |= i17;
            }
            if ((805306368 & i4) == 0) {
                i18 |= 268435456;
            }
            if (i0Var2.g(b1Var2)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i10 = i9 | 1772982;
            if ((306783379 & i18) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i4 & 1) != 0) {
                    if (i19 != 0) {
                        h1Var4 = h1.f4731e;
                    } else {
                        h1Var4 = h1Var2;
                    }
                    if (i7 != 0) {
                        g1Var4 = g1.f4721g;
                    } else {
                        g1Var4 = g1Var2;
                    }
                    if (z2) {
                        i13 = 1;
                    } else {
                        i13 = Integer.MAX_VALUE;
                    }
                    int i21 = i18 & (-1879048193);
                    objU = i0Var2.U();
                    if (objU == l.f6605a) {
                        objU = new e(19);
                        i0Var2.t0(objU);
                    }
                    i14 = i21;
                    h1Var3 = h1Var4;
                    g1Var3 = g1Var4;
                    i15 = i13;
                    function5 = (Function1) objU;
                    aVar3 = h0.f8512a;
                    cVar3 = f79807a;
                    z7 = true;
                    z8 = true;
                    i16 = 1;
                } else {
                    if (i19 != 0) {
                        h1Var4 = h1.f4731e;
                    } else {
                        h1Var4 = h1Var2;
                    }
                    if (i7 != 0) {
                        g1Var4 = g1.f4721g;
                    } else {
                        g1Var4 = g1Var2;
                    }
                    if (z2) {
                        i13 = 1;
                    } else {
                        i13 = Integer.MAX_VALUE;
                    }
                    int i22 = i18 & (-1879048193);
                    objU = i0Var2.U();
                    if (objU == l.f6605a) {
                        objU = new e(19);
                        i0Var2.t0(objU);
                    }
                    i14 = i22;
                    h1Var3 = h1Var4;
                    g1Var3 = g1Var4;
                    i15 = i13;
                    function5 = (Function1) objU;
                    aVar3 = h0.f8512a;
                    cVar3 = f79807a;
                    z7 = true;
                    z8 = true;
                    i16 = 1;
                }
                i0Var2.t();
                boolean z11 = z8;
                boolean z12 = z7;
                i0Var = i0Var2;
                i11 = i15;
                i12 = i16;
                aVar2 = aVar3;
                function4 = function5;
                kotlin.jvm.functions.c cVar5 = cVar3;
                k.b(str, function3, qVar, z12, false, b1.b(b1Var, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z8), null, 16252927), h1Var3, g1Var3, z2, i11, i12, aVar2, function4, null, b1Var2, cVar5, i0Var, i14 & 2147024894, i10 & 524286, 0);
                z5 = z12;
                cVar2 = cVar5;
                z6 = z11;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z5 = z;
                i11 = i2;
                aVar2 = aVar;
                cVar2 = cVar;
                z6 = z3;
                h1Var3 = h1Var2;
                g1Var3 = g1Var2;
                i12 = i3;
                function4 = function2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i4 | 1);
                        a.a(str, function1, qVar, z5, b1Var, h1Var3, g1Var3, z2, i11, i12, aVar2, function4, b1Var2, cVar2, z6, (m) obj, iT, i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i18 |= 1572864;
        h1Var2 = h1Var;
        i7 = i5 & 128;
        if (i7 != 0) {
            if ((12582912 & i4) == 0) {
                g1Var2 = g1Var;
                if (i0Var2.g(g1Var2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i18 |= i8;
            }
            if ((100663296 & i4) == 0) {
                if (i0Var2.h(z2)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i18 |= i17;
            }
            if ((805306368 & i4) == 0) {
                i18 |= 268435456;
            }
            if (i0Var2.g(b1Var2)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i10 = i9 | 1772982;
            if ((306783379 & i18) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (i0Var2.Z(i18 & 1, z4)) {
                i0Var2.e0();
                if ((i4 & 1) != 0) {
                    if (i19 != 0) {
                        h1Var4 = h1.f4731e;
                    } else {
                        h1Var4 = h1Var2;
                    }
                    if (i7 != 0) {
                        g1Var4 = g1.f4721g;
                    } else {
                        g1Var4 = g1Var2;
                    }
                    if (z2) {
                        i13 = 1;
                    } else {
                        i13 = Integer.MAX_VALUE;
                    }
                    int i23 = i18 & (-1879048193);
                    objU = i0Var2.U();
                    if (objU == l.f6605a) {
                        objU = new e(19);
                        i0Var2.t0(objU);
                    }
                    i14 = i23;
                    h1Var3 = h1Var4;
                    g1Var3 = g1Var4;
                    i15 = i13;
                    function5 = (Function1) objU;
                    aVar3 = h0.f8512a;
                    cVar3 = f79807a;
                    z7 = true;
                    z8 = true;
                    i16 = 1;
                } else {
                    if (i19 != 0) {
                        h1Var4 = h1.f4731e;
                    } else {
                        h1Var4 = h1Var2;
                    }
                    if (i7 != 0) {
                        g1Var4 = g1.f4721g;
                    } else {
                        g1Var4 = g1Var2;
                    }
                    if (z2) {
                        i13 = 1;
                    } else {
                        i13 = Integer.MAX_VALUE;
                    }
                    int i24 = i18 & (-1879048193);
                    objU = i0Var2.U();
                    if (objU == l.f6605a) {
                        objU = new e(19);
                        i0Var2.t0(objU);
                    }
                    i14 = i24;
                    h1Var3 = h1Var4;
                    g1Var3 = g1Var4;
                    i15 = i13;
                    function5 = (Function1) objU;
                    aVar3 = h0.f8512a;
                    cVar3 = f79807a;
                    z7 = true;
                    z8 = true;
                    i16 = 1;
                }
                i0Var2.t();
                boolean z13 = z8;
                boolean z14 = z7;
                i0Var = i0Var2;
                i11 = i15;
                i12 = i16;
                aVar2 = aVar3;
                function4 = function5;
                kotlin.jvm.functions.c cVar6 = cVar3;
                k.b(str, function3, qVar, z14, false, b1.b(b1Var, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z8), null, 16252927), h1Var3, g1Var3, z2, i11, i12, aVar2, function4, null, b1Var2, cVar6, i0Var, i14 & 2147024894, i10 & 524286, 0);
                z5 = z14;
                cVar2 = cVar6;
                z6 = z13;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z5 = z;
                i11 = i2;
                aVar2 = aVar;
                cVar2 = cVar;
                z6 = z3;
                h1Var3 = h1Var2;
                g1Var3 = g1Var2;
                i12 = i3;
                function4 = function2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i4 | 1);
                        a.a(str, function1, qVar, z5, b1Var, h1Var3, g1Var3, z2, i11, i12, aVar2, function4, b1Var2, cVar2, z6, (m) obj, iT, i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i18 |= 12582912;
        g1Var2 = g1Var;
        if ((100663296 & i4) == 0) {
            if (i0Var2.h(z2)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i18 |= i17;
        }
        if ((805306368 & i4) == 0) {
            i18 |= 268435456;
        }
        if (i0Var2.g(b1Var2)) {
            i9 = 16384;
        } else {
            i9 = 8192;
        }
        i10 = i9 | 1772982;
        if ((306783379 & i18) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (i0Var2.Z(i18 & 1, z4)) {
            i0Var2.e0();
            if ((i4 & 1) != 0) {
                if (i19 != 0) {
                    h1Var4 = h1.f4731e;
                } else {
                    h1Var4 = h1Var2;
                }
                if (i7 != 0) {
                    g1Var4 = g1.f4721g;
                } else {
                    g1Var4 = g1Var2;
                }
                if (z2) {
                    i13 = 1;
                } else {
                    i13 = Integer.MAX_VALUE;
                }
                int i25 = i18 & (-1879048193);
                objU = i0Var2.U();
                if (objU == l.f6605a) {
                    objU = new e(19);
                    i0Var2.t0(objU);
                }
                i14 = i25;
                h1Var3 = h1Var4;
                g1Var3 = g1Var4;
                i15 = i13;
                function5 = (Function1) objU;
                aVar3 = h0.f8512a;
                cVar3 = f79807a;
                z7 = true;
                z8 = true;
                i16 = 1;
            } else {
                if (i19 != 0) {
                    h1Var4 = h1.f4731e;
                } else {
                    h1Var4 = h1Var2;
                }
                if (i7 != 0) {
                    g1Var4 = g1.f4721g;
                } else {
                    g1Var4 = g1Var2;
                }
                if (z2) {
                    i13 = 1;
                } else {
                    i13 = Integer.MAX_VALUE;
                }
                int i26 = i18 & (-1879048193);
                objU = i0Var2.U();
                if (objU == l.f6605a) {
                    objU = new e(19);
                    i0Var2.t0(objU);
                }
                i14 = i26;
                h1Var3 = h1Var4;
                g1Var3 = g1Var4;
                i15 = i13;
                function5 = (Function1) objU;
                aVar3 = h0.f8512a;
                cVar3 = f79807a;
                z7 = true;
                z8 = true;
                i16 = 1;
            }
            i0Var2.t();
            boolean z15 = z8;
            boolean z16 = z7;
            i0Var = i0Var2;
            i11 = i15;
            i12 = i16;
            aVar2 = aVar3;
            function4 = function5;
            kotlin.jvm.functions.c cVar7 = cVar3;
            k.b(str, function3, qVar, z16, false, b1.b(b1Var, 0L, 0L, null, null, 0L, 0, 0L, new androidx.compose.ui.text.h0(z8), null, 16252927), h1Var3, g1Var3, z2, i11, i12, aVar2, function4, null, b1Var2, cVar7, i0Var, i14 & 2147024894, i10 & 524286, 0);
            z5 = z16;
            cVar2 = cVar7;
            z6 = z15;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z5 = z;
            i11 = i2;
            aVar2 = aVar;
            cVar2 = cVar;
            z6 = z3;
            h1Var3 = h1Var2;
            g1Var3 = g1Var2;
            i12 = i3;
            function4 = function2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.common_component_kit.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i4 | 1);
                    a.a(str, function1, qVar, z5, b1Var, h1Var3, g1Var3, z2, i11, i12, aVar2, function4, b1Var2, cVar2, z6, (m) obj, iT, i5);
                    return Unit.f87273a;
                }
            };
        }
    }
}
