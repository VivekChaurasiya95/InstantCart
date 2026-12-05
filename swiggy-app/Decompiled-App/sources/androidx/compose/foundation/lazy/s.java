package androidx.compose.foundation.lazy;

import androidx.compose.animation.w1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.lazy.layout.g1;
import androidx.compose.foundation.lazy.layout.l0;
import androidx.compose.foundation.lazy.layout.s0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {
    /* JADX WARN: Code duplicated, block: B:101:0x0106  */
    /* JADX WARN: Code duplicated, block: B:102:0x0109  */
    /* JADX WARN: Code duplicated, block: B:106:0x011b  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0127  */
    /* JADX WARN: Code duplicated, block: B:112:0x0137  */
    /* JADX WARN: Code duplicated, block: B:130:0x016a  */
    /* JADX WARN: Code duplicated, block: B:132:0x016e  */
    /* JADX WARN: Code duplicated, block: B:133:0x017b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0181  */
    /* JADX WARN: Code duplicated, block: B:138:0x018a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0191  */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:157:0x022b  */
    /* JADX WARN: Code duplicated, block: B:160:0x023e  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:96:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:99:0x0100  */
    public static final void a(androidx.compose.ui.q qVar, d0 d0Var, a2 a2Var, androidx.compose.foundation.layout.j jVar, androidx.compose.ui.e eVar, androidx.compose.foundation.gestures.c0 c0Var, boolean z, androidx.compose.foundation.e eVar2, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        a2 a2VarA;
        int i5;
        androidx.compose.foundation.layout.j jVar2;
        int i6;
        androidx.compose.ui.e eVar3;
        int i7;
        androidx.compose.foundation.gestures.c0 c0Var2;
        int i8;
        boolean z2;
        int i9;
        androidx.compose.foundation.e eVar4;
        int i10;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        d0 d0Var2;
        a2 a2Var2;
        androidx.compose.foundation.layout.j jVar3;
        androidx.compose.ui.e eVar5;
        androidx.compose.foundation.gestures.c0 c0Var3;
        boolean z4;
        androidx.compose.foundation.e eVar6;
        y1 y1VarW;
        d0 d0VarA;
        androidx.compose.foundation.e eVarA;
        int i11;
        boolean z5;
        androidx.compose.animation.core.u uVarA;
        boolean zG;
        Object objU;
        int i12;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(53695811);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && i0Var2.g(d0Var)) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                a2VarA = a2Var;
                i4 |= i0Var2.g(a2VarA) ? 256 : 128;
            }
            if ((i3 & 8) != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (i0Var2.h(false)) {
                    i5 = Barcode.FORMAT_PDF417;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jVar2 = jVar;
                    int i14 = i0Var2.g(jVar2) ? 16384 : 8192;
                    i4 |= i14;
                } else {
                    jVar2 = jVar;
                }
                i4 |= i14;
            } else {
                jVar2 = jVar;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    eVar3 = eVar;
                    if (i0Var2.g(eVar3)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i7;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        c0Var2 = c0Var;
                        int i15 = i0Var2.g(c0Var2) ? 1048576 : 524288;
                        i4 |= i15;
                    } else {
                        c0Var2 = c0Var;
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    if ((12582912 & i2) == 0) {
                        z2 = z;
                        if (i0Var2.h(z2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((100663296 & i2) == 0) {
                        if ((i3 & 256) == 0) {
                            eVar4 = eVar2;
                            int i16 = i0Var2.g(eVar4) ? 67108864 : 33554432;
                            i4 |= i16;
                        } else {
                            eVar4 = eVar2;
                        }
                        i4 |= i16;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (i0Var2.i(function1)) {
                            i12 = 536870912;
                        } else {
                            i12 = 268435456;
                        }
                        i4 |= i12;
                    }
                    i10 = i4;
                    if ((i10 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i10 & 1, z3)) {
                        i0Var2.e0();
                        if ((i2 & 1) != 0 || i0Var2.F()) {
                            if ((i3 & 2) != 0) {
                                d0VarA = g0.a(0, 0, i0Var2, 3);
                                i10 &= -113;
                            } else {
                                d0VarA = d0Var;
                            }
                            if (i13 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            }
                            if ((i3 & 16) != 0) {
                                i10 &= -57345;
                                jVar2 = androidx.compose.foundation.layout.k.f3587c;
                            }
                            if (i6 != 0) {
                                eVar3 = androidx.compose.ui.b.f6890m;
                            }
                            if ((i3 & 64) != 0) {
                                uVarA = w1.a(i0Var2);
                                zG = i0Var2.g(uVarA);
                                objU = i0Var2.U();
                                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                                    i0Var2.t0(objU);
                                }
                                c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 256) != 0) {
                                eVarA = androidx.compose.foundation.w1.a(i0Var2);
                                i11 = i10 & (-234881025);
                            } else {
                                eVarA = eVar4;
                                i11 = i10;
                            }
                            z5 = z2;
                        } else {
                            i0Var2.c0();
                            i11 = (i3 & 2) != 0 ? i10 & (-113) : i10;
                            if ((i3 & 16) != 0) {
                                i11 &= -57345;
                            }
                            if ((i3 & 64) != 0) {
                                i11 &= -3670017;
                            }
                            if ((i3 & 256) != 0) {
                                i11 &= -234881025;
                            }
                            d0VarA = d0Var;
                            jVar2 = jVar2;
                            eVar3 = eVar3;
                            c0Var2 = c0Var2;
                            z5 = z2;
                            eVarA = eVar4;
                        }
                        a2 a2Var3 = a2VarA;
                        i0Var2.t();
                        int i17 = i11 >> 3;
                        i0Var = i0Var2;
                        b(qVar, d0VarA, a2Var3, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                        d0Var2 = d0VarA;
                        a2Var2 = a2Var3;
                        c0Var3 = c0Var2;
                        z4 = z5;
                        eVar6 = eVarA;
                        eVar5 = eVar3;
                        jVar3 = jVar2;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        d0Var2 = d0Var;
                        a2Var2 = a2VarA;
                        jVar3 = jVar2;
                        eVar5 = eVar3;
                        c0Var3 = c0Var2;
                        z4 = z2;
                        eVar6 = eVar4;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
                    }
                }
                i4 |= 12582912;
                z2 = z;
                if ((100663296 & i2) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar4 = eVar2;
                        if (i0Var2.g(eVar4)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar4 = eVar2;
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var2.i(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i10 = i4;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    } else {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    }
                    a2 a2Var4 = a2VarA;
                    i0Var2.t();
                    int i18 = i11 >> 3;
                    i0Var = i0Var2;
                    b(qVar, d0VarA, a2Var4, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i18) | (3670016 & i18) | (i18 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    d0Var2 = d0VarA;
                    a2Var2 = a2Var4;
                    c0Var3 = c0Var2;
                    z4 = z5;
                    eVar6 = eVarA;
                    eVar5 = eVar3;
                    jVar3 = jVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    d0Var2 = d0Var;
                    a2Var2 = a2VarA;
                    jVar3 = jVar2;
                    eVar5 = eVar3;
                    c0Var3 = c0Var2;
                    z4 = z2;
                    eVar6 = eVar4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
                }
            }
            i4 |= 196608;
            eVar3 = eVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    c0Var2 = c0Var;
                    if (i0Var2.g(c0Var2)) {
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((100663296 & i2) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar4 = eVar2;
                        if (i0Var2.g(eVar4)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar4 = eVar2;
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var2.i(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i10 = i4;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    } else {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    }
                    a2 a2Var5 = a2VarA;
                    i0Var2.t();
                    int i19 = i11 >> 3;
                    i0Var = i0Var2;
                    b(qVar, d0VarA, a2Var5, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    d0Var2 = d0VarA;
                    a2Var2 = a2Var5;
                    c0Var3 = c0Var2;
                    z4 = z5;
                    eVar6 = eVarA;
                    eVar5 = eVar3;
                    jVar3 = jVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    d0Var2 = d0Var;
                    a2Var2 = a2VarA;
                    jVar3 = jVar2;
                    eVar5 = eVar3;
                    c0Var3 = c0Var2;
                    z4 = z2;
                    eVar6 = eVar4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((100663296 & i2) == 0) {
                if ((i3 & 256) == 0) {
                    eVar4 = eVar2;
                    if (i0Var2.g(eVar4)) {
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                i4 |= i16;
            } else {
                eVar4 = eVar2;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var2.i(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i10 = i4;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                } else {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                }
                a2 a2Var6 = a2VarA;
                i0Var2.t();
                int i110 = i11 >> 3;
                i0Var = i0Var2;
                b(qVar, d0VarA, a2Var6, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                d0Var2 = d0VarA;
                a2Var2 = a2Var6;
                c0Var3 = c0Var2;
                z4 = z5;
                eVar6 = eVarA;
                eVar5 = eVar3;
                jVar3 = jVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                d0Var2 = d0Var;
                a2Var2 = a2VarA;
                jVar3 = jVar2;
                eVar5 = eVar3;
                c0Var3 = c0Var2;
                z4 = z2;
                eVar6 = eVar4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
            }
        }
        i4 |= 384;
        a2VarA = a2Var;
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (i0Var2.h(false)) {
                i5 = Barcode.FORMAT_PDF417;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                jVar2 = jVar;
                if (i0Var2.g(jVar2)) {
                }
                i4 |= i14;
            } else {
                jVar2 = jVar;
            }
            i4 |= i14;
        } else {
            jVar2 = jVar;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                eVar3 = eVar;
                if (i0Var2.g(eVar3)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i7;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    c0Var2 = c0Var;
                    if (i0Var2.g(c0Var2)) {
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((100663296 & i2) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar4 = eVar2;
                        if (i0Var2.g(eVar4)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar4 = eVar2;
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var2.i(function1)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i4 |= i12;
                }
                i10 = i4;
                if ((i10 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i10 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    } else {
                        if ((i3 & 2) != 0) {
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                            i10 &= -113;
                        } else {
                            d0VarA = d0Var;
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i10 &= -57345;
                            jVar2 = androidx.compose.foundation.layout.k.f3587c;
                        }
                        if (i6 != 0) {
                            eVar3 = androidx.compose.ui.b.f6890m;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            i11 = i10 & (-234881025);
                        } else {
                            eVarA = eVar4;
                            i11 = i10;
                        }
                        z5 = z2;
                    }
                    a2 a2Var7 = a2VarA;
                    i0Var2.t();
                    int i111 = i11 >> 3;
                    i0Var = i0Var2;
                    b(qVar, d0VarA, a2Var7, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                    d0Var2 = d0VarA;
                    a2Var2 = a2Var7;
                    c0Var3 = c0Var2;
                    z4 = z5;
                    eVar6 = eVarA;
                    eVar5 = eVar3;
                    jVar3 = jVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    d0Var2 = d0Var;
                    a2Var2 = a2VarA;
                    jVar3 = jVar2;
                    eVar5 = eVar3;
                    c0Var3 = c0Var2;
                    z4 = z2;
                    eVar6 = eVar4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((100663296 & i2) == 0) {
                if ((i3 & 256) == 0) {
                    eVar4 = eVar2;
                    if (i0Var2.g(eVar4)) {
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                i4 |= i16;
            } else {
                eVar4 = eVar2;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var2.i(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i10 = i4;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                } else {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                }
                a2 a2Var8 = a2VarA;
                i0Var2.t();
                int i112 = i11 >> 3;
                i0Var = i0Var2;
                b(qVar, d0VarA, a2Var8, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                d0Var2 = d0VarA;
                a2Var2 = a2Var8;
                c0Var3 = c0Var2;
                z4 = z5;
                eVar6 = eVarA;
                eVar5 = eVar3;
                jVar3 = jVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                d0Var2 = d0Var;
                a2Var2 = a2VarA;
                jVar3 = jVar2;
                eVar5 = eVar3;
                c0Var3 = c0Var2;
                z4 = z2;
                eVar6 = eVar4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
            }
        }
        i4 |= 196608;
        eVar3 = eVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                c0Var2 = c0Var;
                if (i0Var2.g(c0Var2)) {
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i4 |= i15;
        } else {
            c0Var2 = c0Var;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            if ((12582912 & i2) == 0) {
                z2 = z;
                if (i0Var2.h(z2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((100663296 & i2) == 0) {
                if ((i3 & 256) == 0) {
                    eVar4 = eVar2;
                    if (i0Var2.g(eVar4)) {
                    }
                    i4 |= i16;
                } else {
                    eVar4 = eVar2;
                }
                i4 |= i16;
            } else {
                eVar4 = eVar2;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var2.i(function1)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i4 |= i12;
            }
            i10 = i4;
            if ((i10 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i10 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                } else {
                    if ((i3 & 2) != 0) {
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                        i10 &= -113;
                    } else {
                        d0VarA = d0Var;
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i10 &= -57345;
                        jVar2 = androidx.compose.foundation.layout.k.f3587c;
                    }
                    if (i6 != 0) {
                        eVar3 = androidx.compose.ui.b.f6890m;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        i11 = i10 & (-234881025);
                    } else {
                        eVarA = eVar4;
                        i11 = i10;
                    }
                    z5 = z2;
                }
                a2 a2Var9 = a2VarA;
                i0Var2.t();
                int i113 = i11 >> 3;
                i0Var = i0Var2;
                b(qVar, d0VarA, a2Var9, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
                d0Var2 = d0VarA;
                a2Var2 = a2Var9;
                c0Var3 = c0Var2;
                z4 = z5;
                eVar6 = eVarA;
                eVar5 = eVar3;
                jVar3 = jVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                d0Var2 = d0Var;
                a2Var2 = a2VarA;
                jVar3 = jVar2;
                eVar5 = eVar3;
                c0Var3 = c0Var2;
                z4 = z2;
                eVar6 = eVar4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
            }
        }
        i4 |= 12582912;
        z2 = z;
        if ((100663296 & i2) == 0) {
            if ((i3 & 256) == 0) {
                eVar4 = eVar2;
                if (i0Var2.g(eVar4)) {
                }
                i4 |= i16;
            } else {
                eVar4 = eVar2;
            }
            i4 |= i16;
        } else {
            eVar4 = eVar2;
        }
        if ((i2 & 805306368) == 0) {
            if (i0Var2.i(function1)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i4 |= i12;
        }
        i10 = i4;
        if ((i10 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i10 & 1, z3)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if ((i3 & 2) != 0) {
                    d0VarA = g0.a(0, 0, i0Var2, 3);
                    i10 &= -113;
                } else {
                    d0VarA = d0Var;
                }
                if (i13 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if ((i3 & 16) != 0) {
                    i10 &= -57345;
                    jVar2 = androidx.compose.foundation.layout.k.f3587c;
                }
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.b.f6890m;
                }
                if ((i3 & 64) != 0) {
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    i11 = i10 & (-234881025);
                } else {
                    eVarA = eVar4;
                    i11 = i10;
                }
                z5 = z2;
            } else {
                if ((i3 & 2) != 0) {
                    d0VarA = g0.a(0, 0, i0Var2, 3);
                    i10 &= -113;
                } else {
                    d0VarA = d0Var;
                }
                if (i13 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if ((i3 & 16) != 0) {
                    i10 &= -57345;
                    jVar2 = androidx.compose.foundation.layout.k.f3587c;
                }
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.b.f6890m;
                }
                if ((i3 & 64) != 0) {
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    i11 = i10 & (-234881025);
                } else {
                    eVarA = eVar4;
                    i11 = i10;
                }
                z5 = z2;
            }
            a2 a2Var10 = a2VarA;
            i0Var2.t();
            int i114 = i11 >> 3;
            i0Var = i0Var2;
            b(qVar, d0VarA, a2Var10, true, c0Var2, z5, eVarA, eVar3, jVar2, null, null, function1, i0Var, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i114) | (3670016 & i114) | (i114 & 29360128) | ((i11 << 12) & 1879048192), ((i11 >> 12) & 14) | ((i11 >> 18) & 7168), 6400);
            d0Var2 = d0VarA;
            a2Var2 = a2Var10;
            c0Var3 = c0Var2;
            z4 = z5;
            eVar6 = eVarA;
            eVar5 = eVar3;
            jVar3 = jVar2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            d0Var2 = d0Var;
            a2Var2 = a2VarA;
            jVar3 = jVar2;
            eVar5 = eVar3;
            c0Var3 = c0Var2;
            z4 = z2;
            eVar6 = eVar4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar, d0Var2, a2Var2, jVar3, eVar5, c0Var3, z4, eVar6, function1, i2, i3, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0161  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188 A[PHI: r2 r6 r10 r13
  0x0188: PHI (r2v86 int) = (r2v9 int), (r2v88 int) binds: [B:138:0x01a3, B:126:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r6v17 androidx.compose.ui.e) = (r6v10 androidx.compose.ui.e), (r6v18 androidx.compose.ui.e) binds: [B:138:0x01a3, B:126:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r10v11 androidx.compose.foundation.layout.j) = (r10v4 androidx.compose.foundation.layout.j), (r10v12 androidx.compose.foundation.layout.j) binds: [B:138:0x01a3, B:126:0x017d] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r13v6 androidx.compose.ui.f) = (r13v3 androidx.compose.ui.f), (r13v7 androidx.compose.ui.f) binds: [B:138:0x01a3, B:126:0x017d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x018c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x0197  */
    /* JADX WARN: Code duplicated, block: B:134:0x019a  */
    /* JADX WARN: Code duplicated, block: B:136:0x019e  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x01de  */
    /* JADX WARN: Code duplicated, block: B:156:0x022a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0230  */
    /* JADX WARN: Code duplicated, block: B:164:0x0241  */
    /* JADX WARN: Code duplicated, block: B:166:0x0247  */
    /* JADX WARN: Code duplicated, block: B:172:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x0257  */
    /* JADX WARN: Code duplicated, block: B:176:0x0268  */
    /* JADX WARN: Code duplicated, block: B:179:0x0289  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:184:0x02be  */
    /* JADX WARN: Code duplicated, block: B:190:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:192:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:206:0x0304  */
    /* JADX WARN: Code duplicated, block: B:208:0x030a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0324  */
    /* JADX WARN: Code duplicated, block: B:216:0x032a  */
    /* JADX WARN: Code duplicated, block: B:222:0x033d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0343  */
    /* JADX WARN: Code duplicated, block: B:230:0x0356  */
    /* JADX WARN: Code duplicated, block: B:232:0x035c  */
    /* JADX WARN: Code duplicated, block: B:238:0x036f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0375  */
    /* JADX WARN: Code duplicated, block: B:246:0x038e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:249:0x039b  */
    /* JADX WARN: Code duplicated, block: B:252:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:254:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:256:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:260:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:267:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:270:0x0400  */
    /* JADX WARN: Code duplicated, block: B:272:0x0448  */
    /* JADX WARN: Code duplicated, block: B:275:0x045b  */
    /* JADX WARN: Code duplicated, block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x016a, please report this as an issue */
    public static final void b(final androidx.compose.ui.q qVar, d0 d0Var, final a2 a2Var, final boolean z, final androidx.compose.foundation.gestures.c0 c0Var, final boolean z2, final androidx.compose.foundation.e eVar, androidx.compose.ui.e eVar2, androidx.compose.foundation.layout.j jVar, androidx.compose.ui.f fVar, androidx.compose.foundation.layout.g gVar, final Function1 function1, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        boolean z3;
        d0 d0Var2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.e eVar3;
        final androidx.compose.foundation.layout.j jVar2;
        final androidx.compose.ui.f fVar2;
        final androidx.compose.foundation.layout.g gVar2;
        y1 y1VarW;
        int i7;
        androidx.compose.ui.e eVar4;
        androidx.compose.foundation.layout.j jVar3;
        androidx.compose.ui.f fVar3;
        androidx.compose.foundation.layout.g gVar3;
        int i8;
        h1 h1VarW;
        boolean z4;
        Object objU;
        w0 w0Var;
        kotlin.reflect.h hVar;
        boolean z5;
        Object objU2;
        Object objU3;
        kotlinx.coroutines.d0 d0Var3;
        androidx.compose.ui.graphics.g0 g0Var;
        androidx.compose.foundation.lazy.layout.h hVar2;
        boolean zE;
        Object objU4;
        int i9;
        kotlin.reflect.h hVar3;
        Orientation orientation;
        Orientation orientation2;
        androidx.compose.ui.q qVarL;
        boolean zE2;
        Object objU5;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(924924659);
        if ((i2 & 6) == 0) {
            i5 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var2.g(d0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.g(a2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= i0Var2.g(c0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= i0Var2.h(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= i0Var2.g(eVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= 33554432;
        }
        int i10 = i4 & 512;
        if (i10 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            i5 |= i0Var2.g(eVar2) ? 536870912 : 268435456;
        }
        int i11 = i4 & 1024;
        if (i11 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (i0Var2.g(jVar) ? 4 : 2);
        } else {
            i6 = i3;
        }
        int i12 = i4 & Barcode.FORMAT_PDF417;
        if (i12 != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= i0Var2.g(fVar) ? 32 : 16;
        }
        int i13 = i6;
        int i14 = i4 & 4096;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                i13 |= i0Var2.g(gVar) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                i13 |= i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i5 & 306783379) == 306783378 || (i13 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i5 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0 || i0Var2.F()) {
                    i7 = i5 & (-234881025);
                    if (i10 != 0) {
                        eVar4 = null;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i11 != 0) {
                        jVar3 = null;
                    } else {
                        jVar3 = jVar;
                    }
                    if (i12 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i14 != 0) {
                        gVar3 = null;
                    }
                    i0Var2.t();
                    i8 = i7 >> 3;
                    int i15 = i8 & 14;
                    int i16 = i15 | ((i13 >> 6) & 112);
                    h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
                    int i17 = i7;
                    int i18 = i13;
                    z4 = (((i16 & 14) ^ 6) <= 4 && i0Var2.g(d0Var)) || (i16 & 6) == 4;
                    objU = i0Var2.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (z4 || objU == w0Var) {
                        d dVar = new d();
                        dVar.f3755a = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                        dVar.b = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                        w0 w0Var2 = w0.f6821d;
                        objU = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var2, new androidx.compose.foundation.gestures.h(1, androidx.compose.runtime.t.g(w0Var2, new o(0, h1VarW)), d0Var, dVar)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                        i0Var2.t0(objU);
                    }
                    hVar = (kotlin.reflect.h) objU;
                    int i19 = i17 >> 9;
                    int i20 = i15 | (i19 & 112);
                    z5 = ((((i20 & 112) ^ 48) <= 32 && i0Var2.h(z)) || (i20 & 48) == 32) | ((((i20 & 14) ^ 6) <= 4 && i0Var2.g(d0Var)) || (i20 & 6) == 4);
                    objU2 = i0Var2.U();
                    if (z5 || objU2 == w0Var) {
                        objU2 = new f(d0Var, z);
                        i0Var2.t0(objU2);
                    }
                    g1 g1Var = (g1) objU2;
                    objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                        i0Var2.t0(objU3);
                    }
                    d0Var3 = (kotlinx.coroutines.d0) objU3;
                    g0Var = (androidx.compose.ui.graphics.g0) i0Var2.k(i1.f8065g);
                    hVar2 = ((Boolean) i0Var2.k(i1.w)).booleanValue() ? null : androidx.compose.foundation.lazy.layout.w1.f4085a;
                    int i21 = i18 << 18;
                    int i22 = (i17 & 65520) | (i19 & 3670016) | (i21 & 29360128) | (i21 & 234881024) | ((i18 << 27) & 1879048192);
                    zE = ((((i22 & 112) ^ 48) <= 32 && i0Var2.g(d0Var)) || (i22 & 48) == 32) | ((((i22 & 896) ^ 384) <= 256 && i0Var2.g(a2Var)) || (i22 & 384) == 256) | ((((i22 & 7168) ^ 3072) <= 2048 && i0Var2.h(false)) || (i22 & 3072) == 2048) | ((((57344 & i22) ^ 24576) <= 16384 && i0Var2.h(z)) || (i22 & 24576) == 16384) | i0Var2.e(0) | ((((i22 & 3670016) ^ 1572864) <= 1048576 && i0Var2.g(eVar4)) || (i22 & 1572864) == 1048576) | ((((i22 & 29360128) ^ 12582912) <= 8388608 && i0Var2.g(fVar3)) || (i22 & 12582912) == 8388608) | ((((i22 & 234881024) ^ 100663296) <= 67108864 && i0Var2.g(gVar3)) || (i22 & 100663296) == 67108864) | ((((i22 & 1879048192) ^ 805306368) <= 536870912 && i0Var2.g(jVar3)) || (i22 & 805306368) == 536870912) | i0Var2.g(g0Var) | i0Var2.g(hVar2);
                    objU4 = i0Var2.U();
                    if (!zE || objU4 == w0Var) {
                        i0Var = i0Var2;
                        androidx.compose.foundation.layout.j jVar4 = jVar3;
                        i9 = 4;
                        eVar3 = eVar4;
                        objU4 = new r(d0Var, z, a2Var, hVar, jVar4, gVar3, d0Var3, g0Var, hVar2, eVar3, fVar3);
                        hVar3 = hVar;
                        jVar3 = jVar4;
                        i0Var.t0(objU4);
                    } else {
                        hVar3 = hVar;
                        eVar3 = eVar4;
                        i0Var = i0Var2;
                        i9 = 4;
                    }
                    s0 s0Var = (s0) objU4;
                    if (z) {
                        orientation = Orientation.Vertical;
                    } else {
                        orientation = Orientation.Horizontal;
                    }
                    orientation2 = orientation;
                    if (z2) {
                        i0Var.j0(-2077147368);
                        zE2 = ((((i8 & 14) ^ 6) <= i9 && i0Var.g(d0Var)) || (i8 & 6) == i9) | i0Var.e(0);
                        objU5 = i0Var.U();
                        if (zE2 || objU5 == w0Var) {
                            objU5 = new g(d0Var);
                            i0Var.t0(objU5);
                        }
                        qVarL = androidx.compose.foundation.lazy.layout.r.l((g) objU5, d0Var.p, orientation2);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2076718545);
                        i0Var.s(false);
                        qVarL = androidx.compose.ui.n.b;
                    }
                    d0Var2 = d0Var;
                    androidx.compose.foundation.lazy.layout.r.a(hVar3, androidx.compose.foundation.t.f(l0.f(qVar.then(d0Var.f3767m).then(d0Var.n), hVar3, g1Var, orientation2, z2).then(qVarL).then(d0Var.o.f4020k), d0Var, orientation2, eVar, z2, c0Var, d0Var.f3761g, null), d0Var2.q, s0Var, i0Var, 0);
                    jVar2 = jVar3;
                    fVar2 = fVar3;
                    gVar2 = gVar3;
                } else {
                    i0Var2.c0();
                    i7 = i5 & (-234881025);
                    eVar4 = eVar2;
                    jVar3 = jVar;
                    fVar3 = fVar;
                }
                gVar3 = gVar;
                i0Var2.t();
                i8 = i7 >> 3;
                int i110 = i8 & 14;
                int i111 = i110 | ((i13 >> 6) & 112);
                h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
                int i112 = i7;
                int i113 = i13;
                if (((i111 & 14) ^ 6) <= 4) {
                }
                objU = i0Var2.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (z4) {
                    d dVar2 = new d();
                    dVar2.f3755a = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                    dVar2.b = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                    w0 w0Var3 = w0.f6821d;
                    objU = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var3, new androidx.compose.foundation.gestures.h(1, androidx.compose.runtime.t.g(w0Var3, new o(0, h1VarW)), d0Var, dVar2)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                    i0Var2.t0(objU);
                } else {
                    d dVar3 = new d();
                    dVar3.f3755a = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                    dVar3.b = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                    w0 w0Var4 = w0.f6821d;
                    objU = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var4, new androidx.compose.foundation.gestures.h(1, androidx.compose.runtime.t.g(w0Var4, new o(0, h1VarW)), d0Var, dVar3)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                    i0Var2.t0(objU);
                }
                hVar = (kotlin.reflect.h) objU;
                int i114 = i112 >> 9;
                int i23 = i110 | (i114 & 112);
                z5 = ((((i23 & 112) ^ 48) <= 32 && i0Var2.h(z)) || (i23 & 48) == 32) | ((((i23 & 14) ^ 6) <= 4 && i0Var2.g(d0Var)) || (i23 & 6) == 4);
                objU2 = i0Var2.U();
                if (z5) {
                    objU2 = new f(d0Var, z);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new f(d0Var, z);
                    i0Var2.t0(objU2);
                }
                g1 g1Var2 = (g1) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                    i0Var2.t0(objU3);
                }
                d0Var3 = (kotlinx.coroutines.d0) objU3;
                g0Var = (androidx.compose.ui.graphics.g0) i0Var2.k(i1.f8065g);
                hVar2 = ((Boolean) i0Var2.k(i1.w)).booleanValue() ? null : androidx.compose.foundation.lazy.layout.w1.f4085a;
                int i24 = i113 << 18;
                int i25 = (i112 & 65520) | (i114 & 3670016) | (i24 & 29360128) | (i24 & 234881024) | ((i113 << 27) & 1879048192);
                zE = ((((i25 & 112) ^ 48) <= 32 && i0Var2.g(d0Var)) || (i25 & 48) == 32) | ((((i25 & 896) ^ 384) <= 256 && i0Var2.g(a2Var)) || (i25 & 384) == 256) | ((((i25 & 7168) ^ 3072) <= 2048 && i0Var2.h(false)) || (i25 & 3072) == 2048) | ((((57344 & i25) ^ 24576) <= 16384 && i0Var2.h(z)) || (i25 & 24576) == 16384) | i0Var2.e(0) | ((((i25 & 3670016) ^ 1572864) <= 1048576 && i0Var2.g(eVar4)) || (i25 & 1572864) == 1048576) | ((((i25 & 29360128) ^ 12582912) <= 8388608 && i0Var2.g(fVar3)) || (i25 & 12582912) == 8388608) | ((((i25 & 234881024) ^ 100663296) <= 67108864 && i0Var2.g(gVar3)) || (i25 & 100663296) == 67108864) | ((((i25 & 1879048192) ^ 805306368) <= 536870912 && i0Var2.g(jVar3)) || (i25 & 805306368) == 536870912) | i0Var2.g(g0Var) | i0Var2.g(hVar2);
                objU4 = i0Var2.U();
                if (zE) {
                    i0Var = i0Var2;
                    androidx.compose.foundation.layout.j jVar5 = jVar3;
                    i9 = 4;
                    eVar3 = eVar4;
                    objU4 = new r(d0Var, z, a2Var, hVar, jVar5, gVar3, d0Var3, g0Var, hVar2, eVar3, fVar3);
                    hVar3 = hVar;
                    jVar3 = jVar5;
                    i0Var.t0(objU4);
                } else {
                    i0Var = i0Var2;
                    androidx.compose.foundation.layout.j jVar6 = jVar3;
                    i9 = 4;
                    eVar3 = eVar4;
                    objU4 = new r(d0Var, z, a2Var, hVar, jVar6, gVar3, d0Var3, g0Var, hVar2, eVar3, fVar3);
                    hVar3 = hVar;
                    jVar3 = jVar6;
                    i0Var.t0(objU4);
                }
                s0 s0Var2 = (s0) objU4;
                if (z) {
                    orientation = Orientation.Vertical;
                } else {
                    orientation = Orientation.Horizontal;
                }
                orientation2 = orientation;
                if (z2) {
                    i0Var.j0(-2077147368);
                    zE2 = ((((i8 & 14) ^ 6) <= i9 && i0Var.g(d0Var)) || (i8 & 6) == i9) | i0Var.e(0);
                    objU5 = i0Var.U();
                    if (zE2) {
                        objU5 = new g(d0Var);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new g(d0Var);
                        i0Var.t0(objU5);
                    }
                    qVarL = androidx.compose.foundation.lazy.layout.r.l((g) objU5, d0Var.p, orientation2);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-2076718545);
                    i0Var.s(false);
                    qVarL = androidx.compose.ui.n.b;
                }
                d0Var2 = d0Var;
                androidx.compose.foundation.lazy.layout.r.a(hVar3, androidx.compose.foundation.t.f(l0.f(qVar.then(d0Var.f3767m).then(d0Var.n), hVar3, g1Var2, orientation2, z2).then(qVarL).then(d0Var.o.f4020k), d0Var, orientation2, eVar, z2, c0Var, d0Var.f3761g, null), d0Var2.q, s0Var2, i0Var, 0);
                jVar2 = jVar3;
                fVar2 = fVar3;
                gVar2 = gVar3;
            } else {
                d0Var2 = d0Var;
                i0Var = i0Var2;
                i0Var.c0();
                eVar3 = eVar2;
                jVar2 = jVar;
                fVar2 = fVar;
                gVar2 = gVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final d0 d0Var4 = d0Var2;
                final androidx.compose.ui.e eVar5 = eVar3;
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.lazy.p
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        s.b(qVar, d0Var4, a2Var, z, c0Var, z2, eVar, eVar5, jVar2, fVar2, gVar2, function1, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i13 |= 384;
        if ((i3 & 3072) == 0) {
            i13 |= i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i5 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i0Var2.Z(i5 & 1, z3)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                i7 = i5 & (-234881025);
                if (i10 != 0) {
                    eVar4 = null;
                } else {
                    eVar4 = eVar2;
                }
                if (i11 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i12 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i14 != 0) {
                    gVar3 = null;
                } else {
                    gVar3 = gVar;
                }
            } else {
                i7 = i5 & (-234881025);
                if (i10 != 0) {
                    eVar4 = null;
                } else {
                    eVar4 = eVar2;
                }
                if (i11 != 0) {
                    jVar3 = null;
                } else {
                    jVar3 = jVar;
                }
                if (i12 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i14 != 0) {
                    gVar3 = null;
                } else {
                    gVar3 = gVar;
                }
            }
            i0Var2.t();
            i8 = i7 >> 3;
            int i115 = i8 & 14;
            int i116 = i115 | ((i13 >> 6) & 112);
            h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            int i117 = i7;
            int i118 = i13;
            if (((i116 & 14) ^ 6) <= 4) {
            }
            objU = i0Var2.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (z4) {
                d dVar4 = new d();
                dVar4.f3755a = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                dVar4.b = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                w0 w0Var5 = w0.f6821d;
                objU = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var5, new androidx.compose.foundation.gestures.h(1, androidx.compose.runtime.t.g(w0Var5, new o(0, h1VarW)), d0Var, dVar4)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                i0Var2.t0(objU);
            } else {
                d dVar5 = new d();
                dVar5.f3755a = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                dVar5.b = androidx.compose.runtime.j.p(Integer.MAX_VALUE);
                w0 w0Var6 = w0.f6821d;
                objU = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(androidx.compose.runtime.t.g(w0Var6, new androidx.compose.foundation.gestures.h(1, androidx.compose.runtime.t.g(w0Var6, new o(0, h1VarW)), d0Var, dVar5)), y2.class, "value", "getValue()Ljava/lang/Object;", 0);
                i0Var2.t0(objU);
            }
            hVar = (kotlin.reflect.h) objU;
            int i119 = i117 >> 9;
            int i26 = i115 | (i119 & 112);
            z5 = ((((i26 & 112) ^ 48) <= 32 && i0Var2.h(z)) || (i26 & 48) == 32) | ((((i26 & 14) ^ 6) <= 4 && i0Var2.g(d0Var)) || (i26 & 6) == 4);
            objU2 = i0Var2.U();
            if (z5) {
                objU2 = new f(d0Var, z);
                i0Var2.t0(objU2);
            } else {
                objU2 = new f(d0Var, z);
                i0Var2.t0(objU2);
            }
            g1 g1Var3 = (g1) objU2;
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU3);
            }
            d0Var3 = (kotlinx.coroutines.d0) objU3;
            g0Var = (androidx.compose.ui.graphics.g0) i0Var2.k(i1.f8065g);
            hVar2 = ((Boolean) i0Var2.k(i1.w)).booleanValue() ? null : androidx.compose.foundation.lazy.layout.w1.f4085a;
            int i27 = i118 << 18;
            int i28 = (i117 & 65520) | (i119 & 3670016) | (i27 & 29360128) | (i27 & 234881024) | ((i118 << 27) & 1879048192);
            zE = ((((i28 & 112) ^ 48) <= 32 && i0Var2.g(d0Var)) || (i28 & 48) == 32) | ((((i28 & 896) ^ 384) <= 256 && i0Var2.g(a2Var)) || (i28 & 384) == 256) | ((((i28 & 7168) ^ 3072) <= 2048 && i0Var2.h(false)) || (i28 & 3072) == 2048) | ((((57344 & i28) ^ 24576) <= 16384 && i0Var2.h(z)) || (i28 & 24576) == 16384) | i0Var2.e(0) | ((((i28 & 3670016) ^ 1572864) <= 1048576 && i0Var2.g(eVar4)) || (i28 & 1572864) == 1048576) | ((((i28 & 29360128) ^ 12582912) <= 8388608 && i0Var2.g(fVar3)) || (i28 & 12582912) == 8388608) | ((((i28 & 234881024) ^ 100663296) <= 67108864 && i0Var2.g(gVar3)) || (i28 & 100663296) == 67108864) | ((((i28 & 1879048192) ^ 805306368) <= 536870912 && i0Var2.g(jVar3)) || (i28 & 805306368) == 536870912) | i0Var2.g(g0Var) | i0Var2.g(hVar2);
            objU4 = i0Var2.U();
            if (zE) {
                i0Var = i0Var2;
                androidx.compose.foundation.layout.j jVar7 = jVar3;
                i9 = 4;
                eVar3 = eVar4;
                objU4 = new r(d0Var, z, a2Var, hVar, jVar7, gVar3, d0Var3, g0Var, hVar2, eVar3, fVar3);
                hVar3 = hVar;
                jVar3 = jVar7;
                i0Var.t0(objU4);
            } else {
                i0Var = i0Var2;
                androidx.compose.foundation.layout.j jVar8 = jVar3;
                i9 = 4;
                eVar3 = eVar4;
                objU4 = new r(d0Var, z, a2Var, hVar, jVar8, gVar3, d0Var3, g0Var, hVar2, eVar3, fVar3);
                hVar3 = hVar;
                jVar3 = jVar8;
                i0Var.t0(objU4);
            }
            s0 s0Var3 = (s0) objU4;
            if (z) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            orientation2 = orientation;
            if (z2) {
                i0Var.j0(-2077147368);
                zE2 = ((((i8 & 14) ^ 6) <= i9 && i0Var.g(d0Var)) || (i8 & 6) == i9) | i0Var.e(0);
                objU5 = i0Var.U();
                if (zE2) {
                    objU5 = new g(d0Var);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new g(d0Var);
                    i0Var.t0(objU5);
                }
                qVarL = androidx.compose.foundation.lazy.layout.r.l((g) objU5, d0Var.p, orientation2);
                i0Var.s(false);
            } else {
                i0Var.j0(-2076718545);
                i0Var.s(false);
                qVarL = androidx.compose.ui.n.b;
            }
            d0Var2 = d0Var;
            androidx.compose.foundation.lazy.layout.r.a(hVar3, androidx.compose.foundation.t.f(l0.f(qVar.then(d0Var.f3767m).then(d0Var.n), hVar3, g1Var3, orientation2, z2).then(qVarL).then(d0Var.o.f4020k), d0Var, orientation2, eVar, z2, c0Var, d0Var.f3761g, null), d0Var2.q, s0Var3, i0Var, 0);
            jVar2 = jVar3;
            fVar2 = fVar3;
            gVar2 = gVar3;
        } else {
            d0Var2 = d0Var;
            i0Var = i0Var2;
            i0Var.c0();
            eVar3 = eVar2;
            jVar2 = jVar;
            fVar2 = fVar;
            gVar2 = gVar;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final d0 d0Var5 = d0Var2;
            final androidx.compose.ui.e eVar6 = eVar3;
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.lazy.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    s.b(qVar, d0Var5, a2Var, z, c0Var, z2, eVar, eVar6, jVar2, fVar2, gVar2, function1, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x010c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0116  */
    /* JADX WARN: Code duplicated, block: B:105:0x0119  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:110:0x012e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:114:0x013a  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:133:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x017d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0180  */
    /* JADX WARN: Code duplicated, block: B:138:0x0186  */
    /* JADX WARN: Code duplicated, block: B:139:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x0196  */
    /* JADX WARN: Code duplicated, block: B:144:0x019f  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:153:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:163:0x0238  */
    /* JADX WARN: Code duplicated, block: B:166:0x024b  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:99:0x0104  */
    public static final void c(androidx.compose.ui.q qVar, d0 d0Var, a2 a2Var, androidx.compose.foundation.layout.g gVar, androidx.compose.ui.f fVar, androidx.compose.foundation.gestures.c0 c0Var, boolean z, androidx.compose.foundation.e eVar, Function1 function1, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        d0 d0VarA;
        a2 a2VarA;
        int i5;
        androidx.compose.foundation.layout.g gVar2;
        int i6;
        androidx.compose.ui.f fVar2;
        int i7;
        androidx.compose.foundation.gestures.c0 c0Var2;
        int i8;
        boolean z2;
        int i9;
        androidx.compose.foundation.e eVar2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        d0 d0Var2;
        a2 a2Var2;
        androidx.compose.foundation.layout.g gVar3;
        androidx.compose.ui.f fVar3;
        androidx.compose.foundation.gestures.c0 c0Var3;
        boolean z4;
        y1 y1VarW;
        androidx.compose.ui.q qVar3;
        androidx.compose.foundation.e eVarA;
        androidx.compose.ui.f fVar4;
        androidx.compose.foundation.gestures.c0 c0Var4;
        boolean z5;
        androidx.compose.ui.q qVar4;
        androidx.compose.animation.core.u uVarA;
        boolean zG;
        Object objU;
        int i10;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1884325601);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                d0VarA = d0Var;
                int i12 = i0Var2.g(d0VarA) ? 32 : 16;
                i4 |= i12;
            } else {
                d0VarA = d0Var;
            }
            i4 |= i12;
        } else {
            d0VarA = d0Var;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                a2VarA = a2Var;
                i4 |= i0Var2.g(a2VarA) ? 256 : 128;
            }
            if ((i3 & 8) != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (i0Var2.h(false)) {
                    i5 = Barcode.FORMAT_PDF417;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    gVar2 = gVar;
                    int i14 = i0Var2.g(gVar2) ? 16384 : 8192;
                    i4 |= i14;
                } else {
                    gVar2 = gVar;
                }
                i4 |= i14;
            } else {
                gVar2 = gVar;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    fVar2 = fVar;
                    if (i0Var2.g(fVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i7;
                }
                if ((1572864 & i2) == 0) {
                    if ((i3 & 64) == 0) {
                        c0Var2 = c0Var;
                        int i15 = i0Var2.g(c0Var2) ? 1048576 : 524288;
                        i4 |= i15;
                    } else {
                        c0Var2 = c0Var;
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    if ((12582912 & i2) == 0) {
                        z2 = z;
                        if (i0Var2.h(z2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                    if ((i2 & 100663296) == 0) {
                        if ((i3 & 256) == 0) {
                            eVar2 = eVar;
                            int i16 = i0Var2.g(eVar2) ? 67108864 : 33554432;
                            i4 |= i16;
                        } else {
                            eVar2 = eVar;
                        }
                        i4 |= i16;
                    } else {
                        eVar2 = eVar;
                    }
                    if ((i2 & 805306368) != 0) {
                        if (i0Var2.i(function1)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i0Var2.Z(i4 & 1, z3)) {
                        i0Var2.e0();
                        if ((i2 & 1) != 0 || i0Var2.F()) {
                            if (i11 != 0) {
                                qVar3 = androidx.compose.ui.n.b;
                            } else {
                                qVar3 = qVar;
                            }
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                                d0VarA = g0.a(0, 0, i0Var2, 3);
                            }
                            if (i13 != 0) {
                                a2VarA = androidx.compose.foundation.layout.k.a();
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                gVar2 = androidx.compose.foundation.layout.k.f3586a;
                            }
                            if (i6 != 0) {
                                fVar2 = androidx.compose.ui.b.f6887j;
                            }
                            if ((i3 & 64) != 0) {
                                uVarA = w1.a(i0Var2);
                                zG = i0Var2.g(uVarA);
                                objU = i0Var2.U();
                                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new androidx.compose.foundation.gestures.j(uVarA);
                                    i0Var2.t0(objU);
                                }
                                i4 &= -3670017;
                                c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                            }
                            if (i8 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 256) != 0) {
                                i4 &= -234881025;
                                eVarA = androidx.compose.foundation.w1.a(i0Var2);
                            } else {
                                eVarA = eVar2;
                            }
                            fVar4 = fVar2;
                            c0Var4 = c0Var2;
                            z5 = z2;
                            qVar4 = qVar3;
                        } else {
                            i0Var2.c0();
                            if ((i3 & 2) != 0) {
                                i4 &= -113;
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                            }
                            if ((i3 & 256) != 0) {
                                i4 &= -234881025;
                            }
                            a2VarA = a2VarA;
                            gVar2 = gVar2;
                            eVarA = eVar2;
                            fVar4 = fVar2;
                            c0Var4 = c0Var2;
                            z5 = z2;
                            qVar4 = qVar;
                        }
                        d0 d0Var3 = d0VarA;
                        i0Var2.t();
                        int i17 = i4 >> 3;
                        i0Var = i0Var2;
                        b(qVar4, d0Var3, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                        qVar2 = qVar4;
                        d0Var2 = d0Var3;
                        a2Var2 = a2VarA;
                        c0Var3 = c0Var4;
                        z4 = z5;
                        eVar2 = eVarA;
                        fVar3 = fVar4;
                        gVar3 = gVar2;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        qVar2 = qVar;
                        d0Var2 = d0VarA;
                        a2Var2 = a2VarA;
                        gVar3 = gVar2;
                        fVar3 = fVar2;
                        c0Var3 = c0Var2;
                        z4 = z2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
                    }
                }
                i4 |= 12582912;
                z2 = z;
                if ((i2 & 100663296) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar2 = eVar;
                        if (i0Var2.g(eVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar2 = eVar;
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                if ((i2 & 805306368) != 0) {
                    if (i0Var2.i(function1)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i4 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    } else {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    }
                    d0 d0Var4 = d0VarA;
                    i0Var2.t();
                    int i18 = i4 >> 3;
                    i0Var = i0Var2;
                    b(qVar4, d0Var4, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i18) | (3670016 & i18) | (i18 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                    qVar2 = qVar4;
                    d0Var2 = d0Var4;
                    a2Var2 = a2VarA;
                    c0Var3 = c0Var4;
                    z4 = z5;
                    eVar2 = eVarA;
                    fVar3 = fVar4;
                    gVar3 = gVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    d0Var2 = d0VarA;
                    a2Var2 = a2VarA;
                    gVar3 = gVar2;
                    fVar3 = fVar2;
                    c0Var3 = c0Var2;
                    z4 = z2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
                }
            }
            i4 |= 196608;
            fVar2 = fVar;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    c0Var2 = c0Var;
                    if (i0Var2.g(c0Var2)) {
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i2 & 100663296) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar2 = eVar;
                        if (i0Var2.g(eVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar2 = eVar;
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                if ((i2 & 805306368) != 0) {
                    if (i0Var2.i(function1)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i4 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    } else {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    }
                    d0 d0Var5 = d0VarA;
                    i0Var2.t();
                    int i19 = i4 >> 3;
                    i0Var = i0Var2;
                    b(qVar4, d0Var5, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i19) | (3670016 & i19) | (i19 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                    qVar2 = qVar4;
                    d0Var2 = d0Var5;
                    a2Var2 = a2VarA;
                    c0Var3 = c0Var4;
                    z4 = z5;
                    eVar2 = eVarA;
                    fVar3 = fVar4;
                    gVar3 = gVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    d0Var2 = d0VarA;
                    a2Var2 = a2VarA;
                    gVar3 = gVar2;
                    fVar3 = fVar2;
                    c0Var3 = c0Var2;
                    z4 = z2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((i2 & 100663296) == 0) {
                if ((i3 & 256) == 0) {
                    eVar2 = eVar;
                    if (i0Var2.g(eVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                i4 |= i16;
            } else {
                eVar2 = eVar;
            }
            if ((i2 & 805306368) != 0) {
                if (i0Var2.i(function1)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                } else {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                }
                d0 d0Var6 = d0VarA;
                i0Var2.t();
                int i110 = i4 >> 3;
                i0Var = i0Var2;
                b(qVar4, d0Var6, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i110) | (3670016 & i110) | (i110 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                qVar2 = qVar4;
                d0Var2 = d0Var6;
                a2Var2 = a2VarA;
                c0Var3 = c0Var4;
                z4 = z5;
                eVar2 = eVarA;
                fVar3 = fVar4;
                gVar3 = gVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                d0Var2 = d0VarA;
                a2Var2 = a2VarA;
                gVar3 = gVar2;
                fVar3 = fVar2;
                c0Var3 = c0Var2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
            }
        }
        i4 |= 384;
        a2VarA = a2Var;
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (i0Var2.h(false)) {
                i5 = Barcode.FORMAT_PDF417;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                gVar2 = gVar;
                if (i0Var2.g(gVar2)) {
                }
                i4 |= i14;
            } else {
                gVar2 = gVar;
            }
            i4 |= i14;
        } else {
            gVar2 = gVar;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                fVar2 = fVar;
                if (i0Var2.g(fVar2)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i7;
            }
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    c0Var2 = c0Var;
                    if (i0Var2.g(c0Var2)) {
                    }
                    i4 |= i15;
                } else {
                    c0Var2 = c0Var;
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i2 & 100663296) == 0) {
                    if ((i3 & 256) == 0) {
                        eVar2 = eVar;
                        if (i0Var2.g(eVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eVar2 = eVar;
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                if ((i2 & 805306368) != 0) {
                    if (i0Var2.i(function1)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i4 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i4 & 1, z3)) {
                    i0Var2.e0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    } else {
                        if (i11 != 0) {
                            qVar3 = androidx.compose.ui.n.b;
                        } else {
                            qVar3 = qVar;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            d0VarA = g0.a(0, 0, i0Var2, 3);
                        }
                        if (i13 != 0) {
                            a2VarA = androidx.compose.foundation.layout.k.a();
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            gVar2 = androidx.compose.foundation.layout.k.f3586a;
                        }
                        if (i6 != 0) {
                            fVar2 = androidx.compose.ui.b.f6887j;
                        }
                        if ((i3 & 64) != 0) {
                            uVarA = w1.a(i0Var2);
                            zG = i0Var2.g(uVarA);
                            objU = i0Var2.U();
                            if (zG) {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            } else {
                                objU = new androidx.compose.foundation.gestures.j(uVarA);
                                i0Var2.t0(objU);
                            }
                            i4 &= -3670017;
                            c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            eVarA = androidx.compose.foundation.w1.a(i0Var2);
                        } else {
                            eVarA = eVar2;
                        }
                        fVar4 = fVar2;
                        c0Var4 = c0Var2;
                        z5 = z2;
                        qVar4 = qVar3;
                    }
                    d0 d0Var7 = d0VarA;
                    i0Var2.t();
                    int i111 = i4 >> 3;
                    i0Var = i0Var2;
                    b(qVar4, d0Var7, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i111) | (3670016 & i111) | (i111 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                    qVar2 = qVar4;
                    d0Var2 = d0Var7;
                    a2Var2 = a2VarA;
                    c0Var3 = c0Var4;
                    z4 = z5;
                    eVar2 = eVarA;
                    fVar3 = fVar4;
                    gVar3 = gVar2;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar2 = qVar;
                    d0Var2 = d0VarA;
                    a2Var2 = a2VarA;
                    gVar3 = gVar2;
                    fVar3 = fVar2;
                    c0Var3 = c0Var2;
                    z4 = z2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
                }
            }
            i4 |= 12582912;
            z2 = z;
            if ((i2 & 100663296) == 0) {
                if ((i3 & 256) == 0) {
                    eVar2 = eVar;
                    if (i0Var2.g(eVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                i4 |= i16;
            } else {
                eVar2 = eVar;
            }
            if ((i2 & 805306368) != 0) {
                if (i0Var2.i(function1)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                } else {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                }
                d0 d0Var8 = d0VarA;
                i0Var2.t();
                int i112 = i4 >> 3;
                i0Var = i0Var2;
                b(qVar4, d0Var8, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i112) | (3670016 & i112) | (i112 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                qVar2 = qVar4;
                d0Var2 = d0Var8;
                a2Var2 = a2VarA;
                c0Var3 = c0Var4;
                z4 = z5;
                eVar2 = eVarA;
                fVar3 = fVar4;
                gVar3 = gVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                d0Var2 = d0VarA;
                a2Var2 = a2VarA;
                gVar3 = gVar2;
                fVar3 = fVar2;
                c0Var3 = c0Var2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
            }
        }
        i4 |= 196608;
        fVar2 = fVar;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                c0Var2 = c0Var;
                if (i0Var2.g(c0Var2)) {
                }
                i4 |= i15;
            } else {
                c0Var2 = c0Var;
            }
            i4 |= i15;
        } else {
            c0Var2 = c0Var;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            if ((12582912 & i2) == 0) {
                z2 = z;
                if (i0Var2.h(z2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i2 & 100663296) == 0) {
                if ((i3 & 256) == 0) {
                    eVar2 = eVar;
                    if (i0Var2.g(eVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eVar2 = eVar;
                }
                i4 |= i16;
            } else {
                eVar2 = eVar;
            }
            if ((i2 & 805306368) != 0) {
                if (i0Var2.i(function1)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i4 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                } else {
                    if (i11 != 0) {
                        qVar3 = androidx.compose.ui.n.b;
                    } else {
                        qVar3 = qVar;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        d0VarA = g0.a(0, 0, i0Var2, 3);
                    }
                    if (i13 != 0) {
                        a2VarA = androidx.compose.foundation.layout.k.a();
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        gVar2 = androidx.compose.foundation.layout.k.f3586a;
                    }
                    if (i6 != 0) {
                        fVar2 = androidx.compose.ui.b.f6887j;
                    }
                    if ((i3 & 64) != 0) {
                        uVarA = w1.a(i0Var2);
                        zG = i0Var2.g(uVarA);
                        objU = i0Var2.U();
                        if (zG) {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        } else {
                            objU = new androidx.compose.foundation.gestures.j(uVarA);
                            i0Var2.t0(objU);
                        }
                        i4 &= -3670017;
                        c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        eVarA = androidx.compose.foundation.w1.a(i0Var2);
                    } else {
                        eVarA = eVar2;
                    }
                    fVar4 = fVar2;
                    c0Var4 = c0Var2;
                    z5 = z2;
                    qVar4 = qVar3;
                }
                d0 d0Var9 = d0VarA;
                i0Var2.t();
                int i113 = i4 >> 3;
                i0Var = i0Var2;
                b(qVar4, d0Var9, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i113) | (3670016 & i113) | (i113 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
                qVar2 = qVar4;
                d0Var2 = d0Var9;
                a2Var2 = a2VarA;
                c0Var3 = c0Var4;
                z4 = z5;
                eVar2 = eVarA;
                fVar3 = fVar4;
                gVar3 = gVar2;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar2 = qVar;
                d0Var2 = d0VarA;
                a2Var2 = a2VarA;
                gVar3 = gVar2;
                fVar3 = fVar2;
                c0Var3 = c0Var2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
            }
        }
        i4 |= 12582912;
        z2 = z;
        if ((i2 & 100663296) == 0) {
            if ((i3 & 256) == 0) {
                eVar2 = eVar;
                if (i0Var2.g(eVar2)) {
                }
                i4 |= i16;
            } else {
                eVar2 = eVar;
            }
            i4 |= i16;
        } else {
            eVar2 = eVar;
        }
        if ((i2 & 805306368) != 0) {
            if (i0Var2.i(function1)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i4 |= i10;
        }
        if ((i4 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i4 & 1, z3)) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    d0VarA = g0.a(0, 0, i0Var2, 3);
                }
                if (i13 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    gVar2 = androidx.compose.foundation.layout.k.f3586a;
                }
                if (i6 != 0) {
                    fVar2 = androidx.compose.ui.b.f6887j;
                }
                if ((i3 & 64) != 0) {
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    i4 &= -3670017;
                    c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    i4 &= -234881025;
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                } else {
                    eVarA = eVar2;
                }
                fVar4 = fVar2;
                c0Var4 = c0Var2;
                z5 = z2;
                qVar4 = qVar3;
            } else {
                if (i11 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar;
                }
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    d0VarA = g0.a(0, 0, i0Var2, 3);
                }
                if (i13 != 0) {
                    a2VarA = androidx.compose.foundation.layout.k.a();
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    gVar2 = androidx.compose.foundation.layout.k.f3586a;
                }
                if (i6 != 0) {
                    fVar2 = androidx.compose.ui.b.f6887j;
                }
                if ((i3 & 64) != 0) {
                    uVarA = w1.a(i0Var2);
                    zG = i0Var2.g(uVarA);
                    objU = i0Var2.U();
                    if (zG) {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    } else {
                        objU = new androidx.compose.foundation.gestures.j(uVarA);
                        i0Var2.t0(objU);
                    }
                    i4 &= -3670017;
                    c0Var2 = (androidx.compose.foundation.gestures.j) objU;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    i4 &= -234881025;
                    eVarA = androidx.compose.foundation.w1.a(i0Var2);
                } else {
                    eVarA = eVar2;
                }
                fVar4 = fVar2;
                c0Var4 = c0Var2;
                z5 = z2;
                qVar4 = qVar3;
            }
            d0 d0Var10 = d0VarA;
            i0Var2.t();
            int i114 = i4 >> 3;
            i0Var = i0Var2;
            b(qVar4, d0Var10, a2VarA, false, c0Var4, z5, eVarA, null, null, fVar4, gVar2, function1, i0Var, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896) | (i4 & 7168) | (458752 & i114) | (3670016 & i114) | (i114 & 29360128), ((i4 >> 12) & 112) | ((i4 >> 6) & 896) | ((i4 >> 18) & 7168), 1792);
            qVar2 = qVar4;
            d0Var2 = d0Var10;
            a2Var2 = a2VarA;
            c0Var3 = c0Var4;
            z4 = z5;
            eVar2 = eVarA;
            fVar3 = fVar4;
            gVar3 = gVar2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            d0Var2 = d0VarA;
            a2Var2 = a2VarA;
            gVar3 = gVar2;
            fVar3 = fVar2;
            c0Var3 = c0Var2;
            z4 = z2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar2, d0Var2, a2Var2, gVar3, fVar3, c0Var3, z4, eVar2, function1, i2, i3, 1);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, d0 d0Var, a2 a2Var, androidx.compose.foundation.layout.g gVar, androidx.compose.ui.f fVar, androidx.compose.foundation.gestures.c0 c0Var, boolean z, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1724297413);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(d0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(a2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(gVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.g(fVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.g(c0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var2.h(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var2.i(function1) ? 67108864 : 33554432;
        }
        if (i0Var2.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            i0Var = i0Var2;
            c(qVar, d0Var, a2Var, gVar, fVar, c0Var, z, androidx.compose.foundation.w1.a(i0Var2), function1, i0Var, (33554430 & i3) | ((i3 << 3) & 1879048192), 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar, d0Var, a2Var, gVar, fVar, c0Var, z, function1, i2);
        }
    }
}
