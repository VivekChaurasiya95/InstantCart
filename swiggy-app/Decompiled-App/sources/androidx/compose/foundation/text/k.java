package androidx.compose.foundation.text;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    static {
        com.facebook.appevents.j.b(40.0f, 40.0f);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0143  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:117:0x0167  */
    /* JADX WARN: Code duplicated, block: B:119:0x016b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0176  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0187  */
    /* JADX WARN: Code duplicated, block: B:129:0x018e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0194  */
    /* JADX WARN: Code duplicated, block: B:133:0x019c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01df  */
    /* JADX WARN: Code duplicated, block: B:155:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0226  */
    /* JADX WARN: Code duplicated, block: B:165:0x022a  */
    /* JADX WARN: Code duplicated, block: B:167:0x022f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0236  */
    /* JADX WARN: Code duplicated, block: B:172:0x0239  */
    /* JADX WARN: Code duplicated, block: B:174:0x023f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0245  */
    /* JADX WARN: Code duplicated, block: B:177:0x0248  */
    /* JADX WARN: Code duplicated, block: B:179:0x024c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0251  */
    /* JADX WARN: Code duplicated, block: B:184:0x025a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0268  */
    /* JADX WARN: Code duplicated, block: B:188:0x026a  */
    /* JADX WARN: Code duplicated, block: B:190:0x026e  */
    /* JADX WARN: Code duplicated, block: B:191:0x027a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0282  */
    /* JADX WARN: Code duplicated, block: B:195:0x0293  */
    /* JADX WARN: Code duplicated, block: B:198:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:199:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:202:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:205:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:210:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:213:0x02d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:214:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:216:0x0336  */
    /* JADX WARN: Code duplicated, block: B:219:0x0352  */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129  */
    public static final void a(final androidx.compose.ui.text.input.y yVar, final Function1 function1, final androidx.compose.ui.q qVar, boolean z, final androidx.compose.ui.text.b1 b1Var, final h1 h1Var, g1 g1Var, boolean z2, int i2, int i3, androidx.compose.ui.graphics.a aVar, Function1 function2, androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.graphics.w wVar, kotlin.jvm.functions.c cVar, androidx.compose.runtime.m mVar, final int i4, final int i5, final int i6) {
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        g1 g1Var2;
        int i12;
        int i13;
        boolean z4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z5;
        androidx.compose.runtime.i0 i0Var;
        final int i29;
        final androidx.compose.ui.graphics.a aVar2;
        final Function1 function3;
        final androidx.compose.foundation.interaction.l lVar2;
        final androidx.compose.ui.graphics.w wVar2;
        final boolean z6;
        final boolean z7;
        final g1 g1Var3;
        final int i30;
        final kotlin.jvm.functions.c cVar2;
        androidx.compose.runtime.y1 y1VarW;
        int i31;
        androidx.compose.runtime.w0 w0Var;
        int i32;
        int i33;
        int i34;
        androidx.compose.ui.graphics.a aVar3;
        int i35;
        Object objU;
        androidx.compose.foundation.interaction.l lVar3;
        androidx.compose.ui.graphics.w b1Var2;
        androidx.compose.foundation.interaction.l lVar4;
        Function1 function4;
        boolean z8;
        int i36;
        int i37;
        boolean z9;
        boolean z10;
        Object objU2;
        int i38;
        int i39;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-971111025);
        if ((i4 & 6) == 0) {
            i7 = (i0Var2.g(yVar) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i40 = i6 & 8;
        if (i40 == 0) {
            if ((i4 & 3072) == 0) {
                z3 = z;
                i7 |= i0Var2.h(z3) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i6 & 16) != 0) {
                i7 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (i0Var2.h(false)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i7 |= i8;
            }
            i9 = i4 & 196608;
            i10 = Streams.DEFAULT_BUFFER_SIZE;
            if (i9 == 0) {
                if (i0Var2.g(b1Var)) {
                    i39 = 131072;
                } else {
                    i39 = 65536;
                }
                i7 |= i39;
            }
            if ((i4 & 1572864) == 0) {
                if (i0Var2.g(h1Var)) {
                    i38 = 1048576;
                } else {
                    i38 = 524288;
                }
                i7 |= i38;
            }
            i11 = i6 & 128;
            if (i11 != 0) {
                i7 |= 12582912;
                g1Var2 = g1Var;
            } else {
                g1Var2 = g1Var;
                if ((i4 & 12582912) == 0) {
                    if (i0Var2.g(g1Var2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i7 |= i12;
                }
            }
            i13 = i6 & 256;
            if (i13 != 0) {
                i7 |= 100663296;
                z4 = z2;
            } else {
                z4 = z2;
                if ((i4 & 100663296) == 0) {
                    if (i0Var2.h(z4)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i7 |= i14;
                }
            }
            if ((i4 & 805306368) != 0) {
                i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
            }
            i15 = i6 & 1024;
            if (i15 != 0) {
                i16 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var2.e(i3)) {
                    i17 = 4;
                } else {
                    i17 = 2;
                }
                i16 = i5 | i17;
            } else {
                i16 = i5;
            }
            i18 = i6 & Barcode.FORMAT_PDF417;
            if (i18 != 0) {
                i16 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var2.g(aVar)) {
                    i19 = 32;
                } else {
                    i19 = 16;
                }
                i16 |= i19;
            }
            i20 = i16;
            i21 = i7;
            i22 = i20 | 384;
            i23 = i6 & 8192;
            if (i23 != 0) {
                i24 = i20 | 3456;
            } else if ((i5 & 3072) == 0) {
                if (i0Var2.g(lVar)) {
                    i25 = Barcode.FORMAT_PDF417;
                } else {
                    i25 = 1024;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i6 & 16384;
            if (i26 != 0) {
                i27 = i24;
                if ((i5 & 24576) == 0) {
                    i27 |= i0Var2.g(wVar) ? 16384 : 8192;
                }
                i28 = i6 & MessageValidator.MAX_MESSAGE_LEN;
                if (i28 != 0) {
                    i27 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (i0Var2.i(cVar)) {
                        i10 = 131072;
                    }
                    i27 |= i10;
                }
                if ((i21 & 306783379) == 306783378 || (i27 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i0Var2.Z(i21 & 1, z5)) {
                    i0Var2.e0();
                    i31 = i4 & 1;
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i31 != 0 || i0Var2.F()) {
                        if (i40 != 0) {
                            z3 = true;
                        }
                        if (i11 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i13 != 0) {
                            z4 = false;
                        }
                        if ((i6 & 512) != 0) {
                            if (z4) {
                                i32 = 1;
                            } else {
                                i32 = Integer.MAX_VALUE;
                            }
                            i33 = i21 & (-1879048193);
                        } else {
                            i32 = i2;
                            i33 = i21;
                        }
                        if (i15 != 0) {
                            i34 = 1;
                        } else {
                            i34 = i3;
                        }
                        if (i18 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        i35 = i32;
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.activity.n0(28);
                            i0Var2.t0(objU);
                        }
                        Function1 function5 = (Function1) objU;
                        if (i23 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if (i26 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        if (i28 != 0) {
                            cVar2 = x.f5274a;
                        } else {
                            cVar2 = cVar;
                        }
                        lVar4 = lVar3;
                        function4 = function5;
                        z8 = z4;
                    } else {
                        i0Var2.c0();
                        if ((i6 & 512) != 0) {
                            i35 = i2;
                            i34 = i3;
                            aVar3 = aVar;
                            function4 = function2;
                            z3 = z3;
                            z8 = z4;
                            g1Var2 = g1Var2;
                            b1Var2 = wVar;
                            cVar2 = cVar;
                            i33 = i21 & (-1879048193);
                            lVar4 = lVar;
                        } else {
                            i35 = i2;
                            i34 = i3;
                            aVar3 = aVar;
                            function4 = function2;
                            lVar4 = lVar;
                            z3 = z3;
                            z8 = z4;
                            g1Var2 = g1Var2;
                            b1Var2 = wVar;
                            cVar2 = cVar;
                            i33 = i21;
                        }
                    }
                    i0Var2.t();
                    androidx.compose.ui.text.input.j jVarB = h1Var.b(z8);
                    androidx.compose.foundation.interaction.l lVar5 = lVar4;
                    androidx.compose.ui.graphics.w wVar3 = b1Var2;
                    boolean z11 = !z8;
                    if (z8) {
                        i36 = 1;
                    } else {
                        i36 = i34;
                    }
                    if (z8) {
                        i37 = 1;
                    } else {
                        i37 = i35;
                    }
                    boolean z12 = z8;
                    if ((i33 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((i33 & 112) == 32);
                    objU2 = i0Var2.U();
                    if (z10 || objU2 == w0Var) {
                        objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                        i0Var2.t0(objU2);
                    }
                    int i41 = i27 << 9;
                    androidx.compose.ui.graphics.a aVar4 = aVar3;
                    i0Var = i0Var2;
                    t0.e(yVar, (Function1) objU2, qVar, b1Var, aVar4, function4, lVar5, wVar3, z11, i37, i36, jVarB, g1Var2, z3, false, cVar2, i0Var, (i33 & 910) | ((i33 >> 6) & 7168) | (i41 & 57344) | (i41 & 458752) | (i41 & 3670016) | (i41 & 29360128), (i33 & 7168) | ((i33 >> 15) & 896) | (i33 & 57344) | (i27 & 458752));
                    aVar2 = aVar4;
                    wVar2 = wVar3;
                    g1Var3 = g1Var2;
                    z6 = z3;
                    i30 = i35;
                    i29 = i34;
                    z7 = z12;
                    function3 = function4;
                    lVar2 = lVar5;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    i29 = i3;
                    aVar2 = aVar;
                    function3 = function2;
                    lVar2 = lVar;
                    wVar2 = wVar;
                    z6 = z3;
                    z7 = z4;
                    g1Var3 = g1Var2;
                    i30 = i2;
                    cVar2 = cVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            k.a(yVar, function1, qVar, z6, b1Var, h1Var, g1Var3, z7, i30, i29, aVar2, function3, lVar2, wVar2, cVar2, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i27 = i24 | 24576;
            i28 = i6 & MessageValidator.MAX_MESSAGE_LEN;
            if (i28 != 0) {
                i27 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (i0Var2.i(cVar)) {
                    i10 = 131072;
                }
                i27 |= i10;
            }
            if ((i21 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (i0Var2.Z(i21 & 1, z5)) {
                i0Var2.e0();
                i31 = i4 & 1;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i31 != 0) {
                    if (i40 != 0) {
                        z3 = true;
                    }
                    if (i11 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i13 != 0) {
                        z4 = false;
                    }
                    if ((i6 & 512) != 0) {
                        if (z4) {
                            i32 = 1;
                        } else {
                            i32 = Integer.MAX_VALUE;
                        }
                        i33 = i21 & (-1879048193);
                    } else {
                        i32 = i2;
                        i33 = i21;
                    }
                    if (i15 != 0) {
                        i34 = 1;
                    } else {
                        i34 = i3;
                    }
                    if (i18 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    i35 = i32;
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.activity.n0(28);
                        i0Var2.t0(objU);
                    }
                    Function1 function6 = (Function1) objU;
                    if (i23 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i26 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    if (i28 != 0) {
                        cVar2 = x.f5274a;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar4 = lVar3;
                    function4 = function6;
                    z8 = z4;
                } else {
                    if (i40 != 0) {
                        z3 = true;
                    }
                    if (i11 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i13 != 0) {
                        z4 = false;
                    }
                    if ((i6 & 512) != 0) {
                        if (z4) {
                            i32 = 1;
                        } else {
                            i32 = Integer.MAX_VALUE;
                        }
                        i33 = i21 & (-1879048193);
                    } else {
                        i32 = i2;
                        i33 = i21;
                    }
                    if (i15 != 0) {
                        i34 = 1;
                    } else {
                        i34 = i3;
                    }
                    if (i18 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    i35 = i32;
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.activity.n0(28);
                        i0Var2.t0(objU);
                    }
                    Function1 function7 = (Function1) objU;
                    if (i23 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i26 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    if (i28 != 0) {
                        cVar2 = x.f5274a;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar4 = lVar3;
                    function4 = function7;
                    z8 = z4;
                }
                i0Var2.t();
                androidx.compose.ui.text.input.j jVarB2 = h1Var.b(z8);
                androidx.compose.foundation.interaction.l lVar6 = lVar4;
                androidx.compose.ui.graphics.w wVar4 = b1Var2;
                boolean z13 = !z8;
                if (z8) {
                    i36 = 1;
                } else {
                    i36 = i34;
                }
                if (z8) {
                    i37 = 1;
                } else {
                    i37 = i35;
                }
                boolean z14 = z8;
                if ((i33 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((i33 & 112) == 32);
                objU2 = i0Var2.U();
                if (z10) {
                    objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                    i0Var2.t0(objU2);
                }
                int i42 = i27 << 9;
                androidx.compose.ui.graphics.a aVar5 = aVar3;
                i0Var = i0Var2;
                t0.e(yVar, (Function1) objU2, qVar, b1Var, aVar5, function4, lVar6, wVar4, z13, i37, i36, jVarB2, g1Var2, z3, false, cVar2, i0Var, (i33 & 910) | ((i33 >> 6) & 7168) | (i42 & 57344) | (i42 & 458752) | (i42 & 3670016) | (i42 & 29360128), (i33 & 7168) | ((i33 >> 15) & 896) | (i33 & 57344) | (i27 & 458752));
                aVar2 = aVar5;
                wVar2 = wVar4;
                g1Var3 = g1Var2;
                z6 = z3;
                i30 = i35;
                i29 = i34;
                z7 = z14;
                function3 = function4;
                lVar2 = lVar6;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                i29 = i3;
                aVar2 = aVar;
                function3 = function2;
                lVar2 = lVar;
                wVar2 = wVar;
                z6 = z3;
                z7 = z4;
                g1Var3 = g1Var2;
                i30 = i2;
                cVar2 = cVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        k.a(yVar, function1, qVar, z6, b1Var, h1Var, g1Var3, z7, i30, i29, aVar2, function3, lVar2, wVar2, cVar2, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 3072;
        z3 = z;
        if ((i6 & 16) != 0) {
            i7 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (i0Var2.h(false)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i7 |= i8;
        }
        i9 = i4 & 196608;
        i10 = Streams.DEFAULT_BUFFER_SIZE;
        if (i9 == 0) {
            if (i0Var2.g(b1Var)) {
                i39 = 131072;
            } else {
                i39 = 65536;
            }
            i7 |= i39;
        }
        if ((i4 & 1572864) == 0) {
            if (i0Var2.g(h1Var)) {
                i38 = 1048576;
            } else {
                i38 = 524288;
            }
            i7 |= i38;
        }
        i11 = i6 & 128;
        if (i11 != 0) {
            i7 |= 12582912;
            g1Var2 = g1Var;
        } else {
            g1Var2 = g1Var;
            if ((i4 & 12582912) == 0) {
                if (i0Var2.g(g1Var2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i7 |= i12;
            }
        }
        i13 = i6 & 256;
        if (i13 != 0) {
            i7 |= 100663296;
            z4 = z2;
        } else {
            z4 = z2;
            if ((i4 & 100663296) == 0) {
                if (i0Var2.h(z4)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i7 |= i14;
            }
        }
        if ((i4 & 805306368) != 0) {
            i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
        }
        i15 = i6 & 1024;
        if (i15 != 0) {
            i16 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (i0Var2.e(i3)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i16 = i5 | i17;
        } else {
            i16 = i5;
        }
        i18 = i6 & Barcode.FORMAT_PDF417;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i5 & 48) != 0) {
            if (i0Var2.g(aVar)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i16 |= i19;
        }
        i20 = i16;
        i21 = i7;
        i22 = i20 | 384;
        i23 = i6 & 8192;
        if (i23 != 0) {
            i24 = i20 | 3456;
        } else if ((i5 & 3072) == 0) {
            if (i0Var2.g(lVar)) {
                i25 = Barcode.FORMAT_PDF417;
            } else {
                i25 = 1024;
            }
            i24 = i22 | i25;
        } else {
            i24 = i22;
        }
        i26 = i6 & 16384;
        if (i26 != 0) {
            i27 = i24;
            if ((i5 & 24576) == 0) {
                i27 |= i0Var2.g(wVar) ? 16384 : 8192;
            }
            i28 = i6 & MessageValidator.MAX_MESSAGE_LEN;
            if (i28 != 0) {
                i27 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (i0Var2.i(cVar)) {
                    i10 = 131072;
                }
                i27 |= i10;
            }
            if ((i21 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (i0Var2.Z(i21 & 1, z5)) {
                i0Var2.e0();
                i31 = i4 & 1;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i31 != 0) {
                    if (i40 != 0) {
                        z3 = true;
                    }
                    if (i11 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i13 != 0) {
                        z4 = false;
                    }
                    if ((i6 & 512) != 0) {
                        if (z4) {
                            i32 = 1;
                        } else {
                            i32 = Integer.MAX_VALUE;
                        }
                        i33 = i21 & (-1879048193);
                    } else {
                        i32 = i2;
                        i33 = i21;
                    }
                    if (i15 != 0) {
                        i34 = 1;
                    } else {
                        i34 = i3;
                    }
                    if (i18 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    i35 = i32;
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.activity.n0(28);
                        i0Var2.t0(objU);
                    }
                    Function1 function8 = (Function1) objU;
                    if (i23 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i26 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    if (i28 != 0) {
                        cVar2 = x.f5274a;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar4 = lVar3;
                    function4 = function8;
                    z8 = z4;
                } else {
                    if (i40 != 0) {
                        z3 = true;
                    }
                    if (i11 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i13 != 0) {
                        z4 = false;
                    }
                    if ((i6 & 512) != 0) {
                        if (z4) {
                            i32 = 1;
                        } else {
                            i32 = Integer.MAX_VALUE;
                        }
                        i33 = i21 & (-1879048193);
                    } else {
                        i32 = i2;
                        i33 = i21;
                    }
                    if (i15 != 0) {
                        i34 = 1;
                    } else {
                        i34 = i3;
                    }
                    if (i18 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    i35 = i32;
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.activity.n0(28);
                        i0Var2.t0(objU);
                    }
                    Function1 function9 = (Function1) objU;
                    if (i23 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if (i26 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    if (i28 != 0) {
                        cVar2 = x.f5274a;
                    } else {
                        cVar2 = cVar;
                    }
                    lVar4 = lVar3;
                    function4 = function9;
                    z8 = z4;
                }
                i0Var2.t();
                androidx.compose.ui.text.input.j jVarB3 = h1Var.b(z8);
                androidx.compose.foundation.interaction.l lVar7 = lVar4;
                androidx.compose.ui.graphics.w wVar5 = b1Var2;
                boolean z15 = !z8;
                if (z8) {
                    i36 = 1;
                } else {
                    i36 = i34;
                }
                if (z8) {
                    i37 = 1;
                } else {
                    i37 = i35;
                }
                boolean z16 = z8;
                if ((i33 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((i33 & 112) == 32);
                objU2 = i0Var2.U();
                if (z10) {
                    objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                    i0Var2.t0(objU2);
                }
                int i43 = i27 << 9;
                androidx.compose.ui.graphics.a aVar6 = aVar3;
                i0Var = i0Var2;
                t0.e(yVar, (Function1) objU2, qVar, b1Var, aVar6, function4, lVar7, wVar5, z15, i37, i36, jVarB3, g1Var2, z3, false, cVar2, i0Var, (i33 & 910) | ((i33 >> 6) & 7168) | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016) | (i43 & 29360128), (i33 & 7168) | ((i33 >> 15) & 896) | (i33 & 57344) | (i27 & 458752));
                aVar2 = aVar6;
                wVar2 = wVar5;
                g1Var3 = g1Var2;
                z6 = z3;
                i30 = i35;
                i29 = i34;
                z7 = z16;
                function3 = function4;
                lVar2 = lVar7;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                i29 = i3;
                aVar2 = aVar;
                function3 = function2;
                lVar2 = lVar;
                wVar2 = wVar;
                z6 = z3;
                z7 = z4;
                g1Var3 = g1Var2;
                i30 = i2;
                cVar2 = cVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        k.a(yVar, function1, qVar, z6, b1Var, h1Var, g1Var3, z7, i30, i29, aVar2, function3, lVar2, wVar2, cVar2, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i27 = i24 | 24576;
        i28 = i6 & MessageValidator.MAX_MESSAGE_LEN;
        if (i28 != 0) {
            i27 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (i0Var2.i(cVar)) {
                i10 = 131072;
            }
            i27 |= i10;
        }
        if ((i21 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (i0Var2.Z(i21 & 1, z5)) {
            i0Var2.e0();
            i31 = i4 & 1;
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i31 != 0) {
                if (i40 != 0) {
                    z3 = true;
                }
                if (i11 != 0) {
                    g1Var2 = g1.f4721g;
                }
                if (i13 != 0) {
                    z4 = false;
                }
                if ((i6 & 512) != 0) {
                    if (z4) {
                        i32 = 1;
                    } else {
                        i32 = Integer.MAX_VALUE;
                    }
                    i33 = i21 & (-1879048193);
                } else {
                    i32 = i2;
                    i33 = i21;
                }
                if (i15 != 0) {
                    i34 = 1;
                } else {
                    i34 = i3;
                }
                if (i18 != 0) {
                    aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                } else {
                    aVar3 = aVar;
                }
                i35 = i32;
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = new androidx.activity.n0(28);
                    i0Var2.t0(objU);
                }
                Function1 function10 = (Function1) objU;
                if (i23 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i26 != 0) {
                    b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                } else {
                    b1Var2 = wVar;
                }
                if (i28 != 0) {
                    cVar2 = x.f5274a;
                } else {
                    cVar2 = cVar;
                }
                lVar4 = lVar3;
                function4 = function10;
                z8 = z4;
            } else {
                if (i40 != 0) {
                    z3 = true;
                }
                if (i11 != 0) {
                    g1Var2 = g1.f4721g;
                }
                if (i13 != 0) {
                    z4 = false;
                }
                if ((i6 & 512) != 0) {
                    if (z4) {
                        i32 = 1;
                    } else {
                        i32 = Integer.MAX_VALUE;
                    }
                    i33 = i21 & (-1879048193);
                } else {
                    i32 = i2;
                    i33 = i21;
                }
                if (i15 != 0) {
                    i34 = 1;
                } else {
                    i34 = i3;
                }
                if (i18 != 0) {
                    aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                } else {
                    aVar3 = aVar;
                }
                i35 = i32;
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = new androidx.activity.n0(28);
                    i0Var2.t0(objU);
                }
                Function1 function11 = (Function1) objU;
                if (i23 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if (i26 != 0) {
                    b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                } else {
                    b1Var2 = wVar;
                }
                if (i28 != 0) {
                    cVar2 = x.f5274a;
                } else {
                    cVar2 = cVar;
                }
                lVar4 = lVar3;
                function4 = function11;
                z8 = z4;
            }
            i0Var2.t();
            androidx.compose.ui.text.input.j jVarB4 = h1Var.b(z8);
            androidx.compose.foundation.interaction.l lVar8 = lVar4;
            androidx.compose.ui.graphics.w wVar6 = b1Var2;
            boolean z17 = !z8;
            if (z8) {
                i36 = 1;
            } else {
                i36 = i34;
            }
            if (z8) {
                i37 = 1;
            } else {
                i37 = i35;
            }
            boolean z18 = z8;
            if ((i33 & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | ((i33 & 112) == 32);
            objU2 = i0Var2.U();
            if (z10) {
                objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                i0Var2.t0(objU2);
            } else {
                objU2 = new androidx.compose.foundation.y(3, yVar, function1);
                i0Var2.t0(objU2);
            }
            int i44 = i27 << 9;
            androidx.compose.ui.graphics.a aVar7 = aVar3;
            i0Var = i0Var2;
            t0.e(yVar, (Function1) objU2, qVar, b1Var, aVar7, function4, lVar8, wVar6, z17, i37, i36, jVarB4, g1Var2, z3, false, cVar2, i0Var, (i33 & 910) | ((i33 >> 6) & 7168) | (i44 & 57344) | (i44 & 458752) | (i44 & 3670016) | (i44 & 29360128), (i33 & 7168) | ((i33 >> 15) & 896) | (i33 & 57344) | (i27 & 458752));
            aVar2 = aVar7;
            wVar2 = wVar6;
            g1Var3 = g1Var2;
            z6 = z3;
            i30 = i35;
            i29 = i34;
            z7 = z18;
            function3 = function4;
            lVar2 = lVar8;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            i29 = i3;
            aVar2 = aVar;
            function3 = function2;
            lVar2 = lVar;
            wVar2 = wVar;
            z6 = z3;
            z7 = z4;
            g1Var3 = g1Var2;
            i30 = i2;
            cVar2 = cVar;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    k.a(yVar, function1, qVar, z6, b1Var, h1Var, g1Var3, z7, i30, i29, aVar2, function3, lVar2, wVar2, cVar2, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x016f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:123:0x017a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:130:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0193  */
    /* JADX WARN: Code duplicated, block: B:134:0x019b  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:164:0x0207  */
    /* JADX WARN: Code duplicated, block: B:172:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0249  */
    /* JADX WARN: Code duplicated, block: B:175:0x024d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0251  */
    /* JADX WARN: Code duplicated, block: B:179:0x0256  */
    /* JADX WARN: Code duplicated, block: B:180:0x0259  */
    /* JADX WARN: Code duplicated, block: B:183:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0261  */
    /* JADX WARN: Code duplicated, block: B:185:0x0264  */
    /* JADX WARN: Code duplicated, block: B:187:0x026a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0270  */
    /* JADX WARN: Code duplicated, block: B:190:0x0273  */
    /* JADX WARN: Code duplicated, block: B:192:0x0277  */
    /* JADX WARN: Code duplicated, block: B:193:0x027a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0280  */
    /* JADX WARN: Code duplicated, block: B:198:0x0286  */
    /* JADX WARN: Code duplicated, block: B:200:0x0293  */
    /* JADX WARN: Code duplicated, block: B:202:0x0297  */
    /* JADX WARN: Code duplicated, block: B:203:0x0299  */
    /* JADX WARN: Code duplicated, block: B:205:0x029d  */
    /* JADX WARN: Code duplicated, block: B:206:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:210:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:211:0x02de  */
    /* JADX WARN: Code duplicated, block: B:214:0x02fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:218:0x0311  */
    /* JADX WARN: Code duplicated, block: B:219:0x0313  */
    /* JADX WARN: Code duplicated, block: B:222:0x031b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x031d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0330  */
    /* JADX WARN: Code duplicated, block: B:227:0x0333  */
    /* JADX WARN: Code duplicated, block: B:230:0x0339  */
    /* JADX WARN: Code duplicated, block: B:231:0x033c  */
    /* JADX WARN: Code duplicated, block: B:234:0x034a  */
    /* JADX WARN: Code duplicated, block: B:235:0x034c  */
    /* JADX WARN: Code duplicated, block: B:238:0x0355 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0357  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:244:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    public static final void b(final String str, final Function1 function1, final androidx.compose.ui.q qVar, boolean z, boolean z2, final androidx.compose.ui.text.b1 b1Var, final h1 h1Var, g1 g1Var, boolean z3, int i2, int i3, androidx.compose.ui.graphics.a aVar, final Function1 function2, final androidx.compose.foundation.interaction.l lVar, final androidx.compose.ui.graphics.w wVar, final kotlin.jvm.functions.c cVar, androidx.compose.runtime.m mVar, final int i4, final int i5, final int i6) {
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int i11;
        int i12;
        g1 g1Var2;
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
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        boolean z6;
        androidx.compose.runtime.i0 i0Var;
        final boolean z7;
        final int i32;
        final boolean z8;
        final boolean z9;
        final g1 g1Var3;
        final int i33;
        final androidx.compose.ui.graphics.a aVar2;
        androidx.compose.runtime.y1 y1VarW;
        int i34;
        androidx.compose.runtime.w0 w0Var;
        boolean z10;
        int i35;
        int i36;
        int i37;
        androidx.compose.ui.graphics.a aVar3;
        Function1 function3;
        androidx.compose.foundation.interaction.l lVar2;
        androidx.compose.ui.graphics.w b1Var2;
        int i38;
        androidx.compose.ui.graphics.a aVar4;
        Object objU;
        Object objU2;
        int i39;
        Object objP;
        long j2;
        androidx.compose.runtime.h1 h1Var2;
        int i40;
        androidx.compose.ui.text.input.y yVarB;
        boolean zG;
        Object objU3;
        boolean z11;
        Object objU4;
        androidx.compose.runtime.h1 h1Var3;
        int i41;
        int i42;
        boolean z12;
        boolean z13;
        Object objU5;
        int i43;
        int i44;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(2026950908);
        if ((i4 & 6) == 0) {
            i7 = (i0Var2.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i45 = i6 & 8;
        if (i45 == 0) {
            if ((i4 & 3072) == 0) {
                z4 = z;
                i7 |= i0Var2.h(z4) ? 2048 : 1024;
            }
            i8 = i6 & 16;
            if (i8 != 0) {
                if ((i4 & 24576) == 0) {
                    z5 = z2;
                    if (i0Var2.h(z5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i7 |= i9;
                }
                i10 = i4 & 196608;
                i11 = Streams.DEFAULT_BUFFER_SIZE;
                if (i10 == 0) {
                    if (i0Var2.g(b1Var)) {
                        i44 = 131072;
                    } else {
                        i44 = 65536;
                    }
                    i7 |= i44;
                }
                if ((i4 & 1572864) == 0) {
                    if (i0Var2.g(h1Var)) {
                        i43 = 1048576;
                    } else {
                        i43 = 524288;
                    }
                    i7 |= i43;
                }
                i12 = i6 & 128;
                if (i12 != 0) {
                    i7 |= 12582912;
                    g1Var2 = g1Var;
                } else {
                    g1Var2 = g1Var;
                    if ((i4 & 12582912) == 0) {
                        if (i0Var2.g(g1Var2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i6 & 256;
                if (i14 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (i0Var2.h(z3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i7 |= i15;
                }
                if ((i4 & 805306368) != 0) {
                    i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
                }
                i16 = i6 & 1024;
                if (i16 != 0) {
                    i17 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (i0Var2.e(i3)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i5 | i18;
                } else {
                    i17 = i5;
                }
                i19 = i6 & Barcode.FORMAT_PDF417;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i5 & 48) != 0) {
                    if (i0Var2.g(aVar)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                i22 = i7;
                i23 = i6 & 4096;
                if (i23 != 0) {
                    i25 = i21 | 384;
                } else {
                    i24 = i21;
                    if ((i5 & 384) != 0) {
                        if (i0Var2.i(function2)) {
                            i26 = 256;
                        } else {
                            i26 = 128;
                        }
                        i24 |= i26;
                    }
                    i25 = i24;
                }
                i27 = i6 & 8192;
                if (i27 != 0) {
                    i29 = i25 | 3072;
                } else {
                    i28 = i25;
                    if ((i5 & 3072) == 0) {
                        i29 = i28 | (i0Var2.g(lVar) ? 2048 : 1024);
                    } else {
                        i29 = i28;
                    }
                }
                i30 = i6 & 16384;
                if (i30 != 0) {
                    i31 = i29;
                    if ((i5 & 24576) == 0) {
                        i31 |= i0Var2.g(wVar) ? 16384 : 8192;
                    }
                    if ((i5 & 196608) == 0) {
                        if (i0Var2.i(cVar)) {
                            i11 = 131072;
                        }
                        i31 |= i11;
                    }
                    if ((i22 & 306783379) == 306783378 || (i31 & 74899) != 74898) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i0Var2.Z(i22 & 1, z6)) {
                        i0Var2.e0();
                        i34 = i4 & 1;
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (i34 != 0 || i0Var2.F()) {
                            if (i45 != 0) {
                                z4 = true;
                            }
                            if (i8 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                g1Var2 = g1.f4721g;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i6 & 512) != 0) {
                                if (z10) {
                                    i35 = 1;
                                } else {
                                    i35 = Integer.MAX_VALUE;
                                }
                                i36 = i22 & (-1879048193);
                            } else {
                                i35 = i2;
                                i36 = i22;
                            }
                            if (i16 != 0) {
                                i37 = 1;
                            } else {
                                i37 = i3;
                            }
                            if (i19 != 0) {
                                aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                            } else {
                                aVar3 = aVar;
                            }
                            boolean z14 = z10;
                            if (i23 != 0) {
                                objU = i0Var2.U();
                                if (objU == w0Var) {
                                    objU = new androidx.compose.foundation.lazy.grid.o(9);
                                    i0Var2.t0(objU);
                                }
                                function3 = (Function1) objU;
                            } else {
                                function3 = function2;
                            }
                            if (i27 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            if (i30 != 0) {
                                b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                            } else {
                                b1Var2 = wVar;
                            }
                            int i46 = i37;
                            wVar = b1Var2;
                            i3 = i46;
                            z4 = z4;
                            function2 = function3;
                            z5 = z5;
                            i38 = i36;
                            z3 = z14;
                            lVar = lVar2;
                            g1Var2 = g1Var2;
                            aVar4 = aVar3;
                            i2 = i35;
                        } else {
                            i0Var2.c0();
                            i38 = (i6 & 512) != 0 ? i22 & (-1879048193) : i22;
                            aVar4 = aVar;
                        }
                        i0Var2.t();
                        objU2 = i0Var2.U();
                        i39 = 6;
                        if (objU2 == w0Var) {
                            j2 = 0;
                            objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                            i0Var2.t0(objP);
                        } else {
                            objP = objU2;
                            j2 = 0;
                        }
                        h1Var2 = (androidx.compose.runtime.h1) objP;
                        i40 = i2;
                        yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                        zG = i0Var2.g(yVarB);
                        objU3 = i0Var2.U();
                        if (zG || objU3 == w0Var) {
                            objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                        if ((i38 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objU4 = i0Var2.U();
                        if (z11 || objU4 == w0Var) {
                            objU4 = androidx.compose.runtime.t.p(str);
                            i0Var2.t0(objU4);
                        }
                        h1Var3 = (androidx.compose.runtime.h1) objU4;
                        androidx.compose.ui.text.input.j jVarB = h1Var.b(z3);
                        boolean z15 = !z3;
                        if (z3) {
                            i41 = 1;
                        } else {
                            i41 = i3;
                        }
                        int i47 = i31;
                        if (z3) {
                            i42 = 1;
                        } else {
                            i42 = i40;
                        }
                        boolean zG2 = i0Var2.g(h1Var3);
                        boolean z16 = z3;
                        if ((i38 & 112) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zG2 | z12;
                        objU5 = i0Var2.U();
                        if (z13 || objU5 == w0Var) {
                            objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                            i0Var2.t0(objU5);
                        }
                        int i48 = i47 << 9;
                        int i49 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i47 & 458752);
                        aVar2 = aVar4;
                        i0Var = i0Var2;
                        t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z15, i42, i41, jVarB, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i48 & 57344) | (i48 & 458752) | (i48 & 3670016) | (i48 & 29360128), i49);
                        i32 = i40;
                        i33 = i3;
                        g1Var3 = g1Var2;
                        z8 = z4;
                        z9 = z5;
                        z7 = z16;
                    } else {
                        i0Var = i0Var2;
                        i0Var.c0();
                        z7 = z3;
                        i32 = i2;
                        function2 = function2;
                        lVar = lVar;
                        wVar = wVar;
                        z8 = z4;
                        z9 = z5;
                        g1Var3 = g1Var2;
                        i33 = i3;
                        aVar2 = aVar;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i4 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i5);
                                k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i31 = i29 | 24576;
                if ((i5 & 196608) == 0) {
                    if (i0Var2.i(cVar)) {
                        i11 = 131072;
                    }
                    i31 |= i11;
                }
                if ((i22 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var2.Z(i22 & 1, z6)) {
                    i0Var2.e0();
                    i34 = i4 & 1;
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i34 != 0) {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z17 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i410 = i37;
                        wVar = b1Var2;
                        i3 = i410;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z17;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    } else {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z18 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i411 = i37;
                        wVar = b1Var2;
                        i3 = i411;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z18;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    }
                    i0Var2.t();
                    objU2 = i0Var2.U();
                    i39 = 6;
                    if (objU2 == w0Var) {
                        j2 = 0;
                        objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                        i0Var2.t0(objP);
                    } else {
                        objP = objU2;
                        j2 = 0;
                    }
                    h1Var2 = (androidx.compose.runtime.h1) objP;
                    i40 = i2;
                    yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                    zG = i0Var2.g(yVarB);
                    objU3 = i0Var2.U();
                    if (zG) {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                    if ((i38 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU4 = i0Var2.U();
                    if (z11) {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    } else {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    }
                    h1Var3 = (androidx.compose.runtime.h1) objU4;
                    androidx.compose.ui.text.input.j jVarB2 = h1Var.b(z3);
                    boolean z19 = !z3;
                    if (z3) {
                        i41 = 1;
                    } else {
                        i41 = i3;
                    }
                    int i412 = i31;
                    if (z3) {
                        i42 = 1;
                    } else {
                        i42 = i40;
                    }
                    boolean zG3 = i0Var2.g(h1Var3);
                    boolean z110 = z3;
                    if ((i38 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zG3 | z12;
                    objU5 = i0Var2.U();
                    if (z13) {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    }
                    int i413 = i412 << 9;
                    int i414 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i412 & 458752);
                    aVar2 = aVar4;
                    i0Var = i0Var2;
                    t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z19, i42, i41, jVarB2, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128), i414);
                    i32 = i40;
                    i33 = i3;
                    g1Var3 = g1Var2;
                    z8 = z4;
                    z9 = z5;
                    z7 = z110;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z7 = z3;
                    i32 = i2;
                    function2 = function2;
                    lVar = lVar;
                    wVar = wVar;
                    z8 = z4;
                    z9 = z5;
                    g1Var3 = g1Var2;
                    i33 = i3;
                    aVar2 = aVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 24576;
            z5 = z2;
            i10 = i4 & 196608;
            i11 = Streams.DEFAULT_BUFFER_SIZE;
            if (i10 == 0) {
                if (i0Var2.g(b1Var)) {
                    i44 = 131072;
                } else {
                    i44 = 65536;
                }
                i7 |= i44;
            }
            if ((i4 & 1572864) == 0) {
                if (i0Var2.g(h1Var)) {
                    i43 = 1048576;
                } else {
                    i43 = 524288;
                }
                i7 |= i43;
            }
            i12 = i6 & 128;
            if (i12 != 0) {
                i7 |= 12582912;
                g1Var2 = g1Var;
            } else {
                g1Var2 = g1Var;
                if ((i4 & 12582912) == 0) {
                    if (i0Var2.g(g1Var2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 256;
            if (i14 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (i0Var2.h(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i7 |= i15;
            }
            if ((i4 & 805306368) != 0) {
                i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
            }
            i16 = i6 & 1024;
            if (i16 != 0) {
                i17 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var2.e(i3)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i5 | i18;
            } else {
                i17 = i5;
            }
            i19 = i6 & Barcode.FORMAT_PDF417;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var2.g(aVar)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i7;
            i23 = i6 & 4096;
            if (i23 != 0) {
                i25 = i21 | 384;
            } else {
                i24 = i21;
                if ((i5 & 384) != 0) {
                    if (i0Var2.i(function2)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            i27 = i6 & 8192;
            if (i27 != 0) {
                i29 = i25 | 3072;
            } else {
                i28 = i25;
                if ((i5 & 3072) == 0) {
                    i29 = i28 | (i0Var2.g(lVar) ? 2048 : 1024);
                } else {
                    i29 = i28;
                }
            }
            i30 = i6 & 16384;
            if (i30 != 0) {
                i31 = i29;
                if ((i5 & 24576) == 0) {
                    i31 |= i0Var2.g(wVar) ? 16384 : 8192;
                }
                if ((i5 & 196608) == 0) {
                    if (i0Var2.i(cVar)) {
                        i11 = 131072;
                    }
                    i31 |= i11;
                }
                if ((i22 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var2.Z(i22 & 1, z6)) {
                    i0Var2.e0();
                    i34 = i4 & 1;
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i34 != 0) {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z111 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i415 = i37;
                        wVar = b1Var2;
                        i3 = i415;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z111;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    } else {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z112 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i416 = i37;
                        wVar = b1Var2;
                        i3 = i416;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z112;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    }
                    i0Var2.t();
                    objU2 = i0Var2.U();
                    i39 = 6;
                    if (objU2 == w0Var) {
                        j2 = 0;
                        objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                        i0Var2.t0(objP);
                    } else {
                        objP = objU2;
                        j2 = 0;
                    }
                    h1Var2 = (androidx.compose.runtime.h1) objP;
                    i40 = i2;
                    yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                    zG = i0Var2.g(yVarB);
                    objU3 = i0Var2.U();
                    if (zG) {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                    if ((i38 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU4 = i0Var2.U();
                    if (z11) {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    } else {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    }
                    h1Var3 = (androidx.compose.runtime.h1) objU4;
                    androidx.compose.ui.text.input.j jVarB3 = h1Var.b(z3);
                    boolean z113 = !z3;
                    if (z3) {
                        i41 = 1;
                    } else {
                        i41 = i3;
                    }
                    int i417 = i31;
                    if (z3) {
                        i42 = 1;
                    } else {
                        i42 = i40;
                    }
                    boolean zG4 = i0Var2.g(h1Var3);
                    boolean z114 = z3;
                    if ((i38 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zG4 | z12;
                    objU5 = i0Var2.U();
                    if (z13) {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    }
                    int i418 = i417 << 9;
                    int i419 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i417 & 458752);
                    aVar2 = aVar4;
                    i0Var = i0Var2;
                    t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z113, i42, i41, jVarB3, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i418 & 57344) | (i418 & 458752) | (i418 & 3670016) | (i418 & 29360128), i419);
                    i32 = i40;
                    i33 = i3;
                    g1Var3 = g1Var2;
                    z8 = z4;
                    z9 = z5;
                    z7 = z114;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z7 = z3;
                    i32 = i2;
                    function2 = function2;
                    lVar = lVar;
                    wVar = wVar;
                    z8 = z4;
                    z9 = z5;
                    g1Var3 = g1Var2;
                    i33 = i3;
                    aVar2 = aVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i31 = i29 | 24576;
            if ((i5 & 196608) == 0) {
                if (i0Var2.i(cVar)) {
                    i11 = 131072;
                }
                i31 |= i11;
            }
            if ((i22 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var2.Z(i22 & 1, z6)) {
                i0Var2.e0();
                i34 = i4 & 1;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i34 != 0) {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z115 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i4110 = i37;
                    wVar = b1Var2;
                    i3 = i4110;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z115;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                } else {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z116 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i4111 = i37;
                    wVar = b1Var2;
                    i3 = i4111;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z116;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                }
                i0Var2.t();
                objU2 = i0Var2.U();
                i39 = 6;
                if (objU2 == w0Var) {
                    j2 = 0;
                    objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                    i0Var2.t0(objP);
                } else {
                    objP = objU2;
                    j2 = 0;
                }
                h1Var2 = (androidx.compose.runtime.h1) objP;
                i40 = i2;
                yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                zG = i0Var2.g(yVarB);
                objU3 = i0Var2.U();
                if (zG) {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                if ((i38 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objU4 = i0Var2.U();
                if (z11) {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                } else {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                }
                h1Var3 = (androidx.compose.runtime.h1) objU4;
                androidx.compose.ui.text.input.j jVarB4 = h1Var.b(z3);
                boolean z117 = !z3;
                if (z3) {
                    i41 = 1;
                } else {
                    i41 = i3;
                }
                int i4112 = i31;
                if (z3) {
                    i42 = 1;
                } else {
                    i42 = i40;
                }
                boolean zG5 = i0Var2.g(h1Var3);
                boolean z118 = z3;
                if ((i38 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zG5 | z12;
                objU5 = i0Var2.U();
                if (z13) {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                }
                int i4113 = i4112 << 9;
                int i4114 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i4112 & 458752);
                aVar2 = aVar4;
                i0Var = i0Var2;
                t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z117, i42, i41, jVarB4, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i4113 & 57344) | (i4113 & 458752) | (i4113 & 3670016) | (i4113 & 29360128), i4114);
                i32 = i40;
                i33 = i3;
                g1Var3 = g1Var2;
                z8 = z4;
                z9 = z5;
                z7 = z118;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z7 = z3;
                i32 = i2;
                function2 = function2;
                lVar = lVar;
                wVar = wVar;
                z8 = z4;
                z9 = z5;
                g1Var3 = g1Var2;
                i33 = i3;
                aVar2 = aVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 3072;
        z4 = z;
        i8 = i6 & 16;
        if (i8 != 0) {
            if ((i4 & 24576) == 0) {
                z5 = z2;
                if (i0Var2.h(z5)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i7 |= i9;
            }
            i10 = i4 & 196608;
            i11 = Streams.DEFAULT_BUFFER_SIZE;
            if (i10 == 0) {
                if (i0Var2.g(b1Var)) {
                    i44 = 131072;
                } else {
                    i44 = 65536;
                }
                i7 |= i44;
            }
            if ((i4 & 1572864) == 0) {
                if (i0Var2.g(h1Var)) {
                    i43 = 1048576;
                } else {
                    i43 = 524288;
                }
                i7 |= i43;
            }
            i12 = i6 & 128;
            if (i12 != 0) {
                i7 |= 12582912;
                g1Var2 = g1Var;
            } else {
                g1Var2 = g1Var;
                if ((i4 & 12582912) == 0) {
                    if (i0Var2.g(g1Var2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 256;
            if (i14 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (i0Var2.h(z3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i7 |= i15;
            }
            if ((i4 & 805306368) != 0) {
                i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
            }
            i16 = i6 & 1024;
            if (i16 != 0) {
                i17 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (i0Var2.e(i3)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i5 | i18;
            } else {
                i17 = i5;
            }
            i19 = i6 & Barcode.FORMAT_PDF417;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i5 & 48) != 0) {
                if (i0Var2.g(aVar)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i7;
            i23 = i6 & 4096;
            if (i23 != 0) {
                i25 = i21 | 384;
            } else {
                i24 = i21;
                if ((i5 & 384) != 0) {
                    if (i0Var2.i(function2)) {
                        i26 = 256;
                    } else {
                        i26 = 128;
                    }
                    i24 |= i26;
                }
                i25 = i24;
            }
            i27 = i6 & 8192;
            if (i27 != 0) {
                i29 = i25 | 3072;
            } else {
                i28 = i25;
                if ((i5 & 3072) == 0) {
                    i29 = i28 | (i0Var2.g(lVar) ? 2048 : 1024);
                } else {
                    i29 = i28;
                }
            }
            i30 = i6 & 16384;
            if (i30 != 0) {
                i31 = i29;
                if ((i5 & 24576) == 0) {
                    i31 |= i0Var2.g(wVar) ? 16384 : 8192;
                }
                if ((i5 & 196608) == 0) {
                    if (i0Var2.i(cVar)) {
                        i11 = 131072;
                    }
                    i31 |= i11;
                }
                if ((i22 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var2.Z(i22 & 1, z6)) {
                    i0Var2.e0();
                    i34 = i4 & 1;
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i34 != 0) {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z119 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i4115 = i37;
                        wVar = b1Var2;
                        i3 = i4115;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z119;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    } else {
                        if (i45 != 0) {
                            z4 = true;
                        }
                        if (i8 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            g1Var2 = g1.f4721g;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i6 & 512) != 0) {
                            if (z10) {
                                i35 = 1;
                            } else {
                                i35 = Integer.MAX_VALUE;
                            }
                            i36 = i22 & (-1879048193);
                        } else {
                            i35 = i2;
                            i36 = i22;
                        }
                        if (i16 != 0) {
                            i37 = 1;
                        } else {
                            i37 = i3;
                        }
                        if (i19 != 0) {
                            aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                        } else {
                            aVar3 = aVar;
                        }
                        boolean z1110 = z10;
                        if (i23 != 0) {
                            objU = i0Var2.U();
                            if (objU == w0Var) {
                                objU = new androidx.compose.foundation.lazy.grid.o(9);
                                i0Var2.t0(objU);
                            }
                            function3 = (Function1) objU;
                        } else {
                            function3 = function2;
                        }
                        if (i27 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        if (i30 != 0) {
                            b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                        } else {
                            b1Var2 = wVar;
                        }
                        int i4116 = i37;
                        wVar = b1Var2;
                        i3 = i4116;
                        z4 = z4;
                        function2 = function3;
                        z5 = z5;
                        i38 = i36;
                        z3 = z1110;
                        lVar = lVar2;
                        g1Var2 = g1Var2;
                        aVar4 = aVar3;
                        i2 = i35;
                    }
                    i0Var2.t();
                    objU2 = i0Var2.U();
                    i39 = 6;
                    if (objU2 == w0Var) {
                        j2 = 0;
                        objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                        i0Var2.t0(objP);
                    } else {
                        objP = objU2;
                        j2 = 0;
                    }
                    h1Var2 = (androidx.compose.runtime.h1) objP;
                    i40 = i2;
                    yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                    zG = i0Var2.g(yVarB);
                    objU3 = i0Var2.U();
                    if (zG) {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    } else {
                        objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                    if ((i38 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objU4 = i0Var2.U();
                    if (z11) {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    } else {
                        objU4 = androidx.compose.runtime.t.p(str);
                        i0Var2.t0(objU4);
                    }
                    h1Var3 = (androidx.compose.runtime.h1) objU4;
                    androidx.compose.ui.text.input.j jVarB5 = h1Var.b(z3);
                    boolean z1111 = !z3;
                    if (z3) {
                        i41 = 1;
                    } else {
                        i41 = i3;
                    }
                    int i4117 = i31;
                    if (z3) {
                        i42 = 1;
                    } else {
                        i42 = i40;
                    }
                    boolean zG6 = i0Var2.g(h1Var3);
                    boolean z1112 = z3;
                    if ((i38 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zG6 | z12;
                    objU5 = i0Var2.U();
                    if (z13) {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                        i0Var2.t0(objU5);
                    }
                    int i4118 = i4117 << 9;
                    int i4119 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i4117 & 458752);
                    aVar2 = aVar4;
                    i0Var = i0Var2;
                    t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z1111, i42, i41, jVarB5, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i4118 & 57344) | (i4118 & 458752) | (i4118 & 3670016) | (i4118 & 29360128), i4119);
                    i32 = i40;
                    i33 = i3;
                    g1Var3 = g1Var2;
                    z8 = z4;
                    z9 = z5;
                    z7 = z1112;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z7 = z3;
                    i32 = i2;
                    function2 = function2;
                    lVar = lVar;
                    wVar = wVar;
                    z8 = z4;
                    z9 = z5;
                    g1Var3 = g1Var2;
                    i33 = i3;
                    aVar2 = aVar;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i4 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i5);
                            k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i31 = i29 | 24576;
            if ((i5 & 196608) == 0) {
                if (i0Var2.i(cVar)) {
                    i11 = 131072;
                }
                i31 |= i11;
            }
            if ((i22 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var2.Z(i22 & 1, z6)) {
                i0Var2.e0();
                i34 = i4 & 1;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i34 != 0) {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z1113 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i41110 = i37;
                    wVar = b1Var2;
                    i3 = i41110;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z1113;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                } else {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z1114 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i41111 = i37;
                    wVar = b1Var2;
                    i3 = i41111;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z1114;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                }
                i0Var2.t();
                objU2 = i0Var2.U();
                i39 = 6;
                if (objU2 == w0Var) {
                    j2 = 0;
                    objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                    i0Var2.t0(objP);
                } else {
                    objP = objU2;
                    j2 = 0;
                }
                h1Var2 = (androidx.compose.runtime.h1) objP;
                i40 = i2;
                yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                zG = i0Var2.g(yVarB);
                objU3 = i0Var2.U();
                if (zG) {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                if ((i38 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objU4 = i0Var2.U();
                if (z11) {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                } else {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                }
                h1Var3 = (androidx.compose.runtime.h1) objU4;
                androidx.compose.ui.text.input.j jVarB6 = h1Var.b(z3);
                boolean z1115 = !z3;
                if (z3) {
                    i41 = 1;
                } else {
                    i41 = i3;
                }
                int i41112 = i31;
                if (z3) {
                    i42 = 1;
                } else {
                    i42 = i40;
                }
                boolean zG7 = i0Var2.g(h1Var3);
                boolean z1116 = z3;
                if ((i38 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zG7 | z12;
                objU5 = i0Var2.U();
                if (z13) {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                }
                int i41113 = i41112 << 9;
                int i41114 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i41112 & 458752);
                aVar2 = aVar4;
                i0Var = i0Var2;
                t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z1115, i42, i41, jVarB6, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i41113 & 57344) | (i41113 & 458752) | (i41113 & 3670016) | (i41113 & 29360128), i41114);
                i32 = i40;
                i33 = i3;
                g1Var3 = g1Var2;
                z8 = z4;
                z9 = z5;
                z7 = z1116;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z7 = z3;
                i32 = i2;
                function2 = function2;
                lVar = lVar;
                wVar = wVar;
                z8 = z4;
                z9 = z5;
                g1Var3 = g1Var2;
                i33 = i3;
                aVar2 = aVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 24576;
        z5 = z2;
        i10 = i4 & 196608;
        i11 = Streams.DEFAULT_BUFFER_SIZE;
        if (i10 == 0) {
            if (i0Var2.g(b1Var)) {
                i44 = 131072;
            } else {
                i44 = 65536;
            }
            i7 |= i44;
        }
        if ((i4 & 1572864) == 0) {
            if (i0Var2.g(h1Var)) {
                i43 = 1048576;
            } else {
                i43 = 524288;
            }
            i7 |= i43;
        }
        i12 = i6 & 128;
        if (i12 != 0) {
            i7 |= 12582912;
            g1Var2 = g1Var;
        } else {
            g1Var2 = g1Var;
            if ((i4 & 12582912) == 0) {
                if (i0Var2.g(g1Var2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i7 |= i13;
            }
        }
        i14 = i6 & 256;
        if (i14 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (i0Var2.h(z3)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i7 |= i15;
        }
        if ((i4 & 805306368) != 0) {
            i7 |= ((i6 & 512) == 0 || !i0Var2.e(i2)) ? 268435456 : 536870912;
        }
        i16 = i6 & 1024;
        if (i16 != 0) {
            i17 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (i0Var2.e(i3)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i5 | i18;
        } else {
            i17 = i5;
        }
        i19 = i6 & Barcode.FORMAT_PDF417;
        if (i19 != 0) {
            i17 |= 48;
        } else if ((i5 & 48) != 0) {
            if (i0Var2.g(aVar)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i17 |= i20;
        }
        i21 = i17;
        i22 = i7;
        i23 = i6 & 4096;
        if (i23 != 0) {
            i25 = i21 | 384;
        } else {
            i24 = i21;
            if ((i5 & 384) != 0) {
                if (i0Var2.i(function2)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i24 |= i26;
            }
            i25 = i24;
        }
        i27 = i6 & 8192;
        if (i27 != 0) {
            i29 = i25 | 3072;
        } else {
            i28 = i25;
            if ((i5 & 3072) == 0) {
                i29 = i28 | (i0Var2.g(lVar) ? 2048 : 1024);
            } else {
                i29 = i28;
            }
        }
        i30 = i6 & 16384;
        if (i30 != 0) {
            i31 = i29;
            if ((i5 & 24576) == 0) {
                i31 |= i0Var2.g(wVar) ? 16384 : 8192;
            }
            if ((i5 & 196608) == 0) {
                if (i0Var2.i(cVar)) {
                    i11 = 131072;
                }
                i31 |= i11;
            }
            if ((i22 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var2.Z(i22 & 1, z6)) {
                i0Var2.e0();
                i34 = i4 & 1;
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i34 != 0) {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z1117 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i41115 = i37;
                    wVar = b1Var2;
                    i3 = i41115;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z1117;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                } else {
                    if (i45 != 0) {
                        z4 = true;
                    }
                    if (i8 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        g1Var2 = g1.f4721g;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i6 & 512) != 0) {
                        if (z10) {
                            i35 = 1;
                        } else {
                            i35 = Integer.MAX_VALUE;
                        }
                        i36 = i22 & (-1879048193);
                    } else {
                        i35 = i2;
                        i36 = i22;
                    }
                    if (i16 != 0) {
                        i37 = 1;
                    } else {
                        i37 = i3;
                    }
                    if (i19 != 0) {
                        aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                    } else {
                        aVar3 = aVar;
                    }
                    boolean z1118 = z10;
                    if (i23 != 0) {
                        objU = i0Var2.U();
                        if (objU == w0Var) {
                            objU = new androidx.compose.foundation.lazy.grid.o(9);
                            i0Var2.t0(objU);
                        }
                        function3 = (Function1) objU;
                    } else {
                        function3 = function2;
                    }
                    if (i27 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    if (i30 != 0) {
                        b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                    } else {
                        b1Var2 = wVar;
                    }
                    int i41116 = i37;
                    wVar = b1Var2;
                    i3 = i41116;
                    z4 = z4;
                    function2 = function3;
                    z5 = z5;
                    i38 = i36;
                    z3 = z1118;
                    lVar = lVar2;
                    g1Var2 = g1Var2;
                    aVar4 = aVar3;
                    i2 = i35;
                }
                i0Var2.t();
                objU2 = i0Var2.U();
                i39 = 6;
                if (objU2 == w0Var) {
                    j2 = 0;
                    objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                    i0Var2.t0(objP);
                } else {
                    objP = objU2;
                    j2 = 0;
                }
                h1Var2 = (androidx.compose.runtime.h1) objP;
                i40 = i2;
                yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
                zG = i0Var2.g(yVarB);
                objU3 = i0Var2.U();
                if (zG) {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                } else {
                    objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
                if ((i38 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objU4 = i0Var2.U();
                if (z11) {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                } else {
                    objU4 = androidx.compose.runtime.t.p(str);
                    i0Var2.t0(objU4);
                }
                h1Var3 = (androidx.compose.runtime.h1) objU4;
                androidx.compose.ui.text.input.j jVarB7 = h1Var.b(z3);
                boolean z1119 = !z3;
                if (z3) {
                    i41 = 1;
                } else {
                    i41 = i3;
                }
                int i41117 = i31;
                if (z3) {
                    i42 = 1;
                } else {
                    i42 = i40;
                }
                boolean zG8 = i0Var2.g(h1Var3);
                boolean z11110 = z3;
                if ((i38 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zG8 | z12;
                objU5 = i0Var2.U();
                if (z13) {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                    i0Var2.t0(objU5);
                }
                int i41118 = i41117 << 9;
                int i41119 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i41117 & 458752);
                aVar2 = aVar4;
                i0Var = i0Var2;
                t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z1119, i42, i41, jVarB7, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i41118 & 57344) | (i41118 & 458752) | (i41118 & 3670016) | (i41118 & 29360128), i41119);
                i32 = i40;
                i33 = i3;
                g1Var3 = g1Var2;
                z8 = z4;
                z9 = z5;
                z7 = z11110;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z7 = z3;
                i32 = i2;
                function2 = function2;
                lVar = lVar;
                wVar = wVar;
                z8 = z4;
                z9 = z5;
                g1Var3 = g1Var2;
                i33 = i3;
                aVar2 = aVar;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i4 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i5);
                        k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i31 = i29 | 24576;
        if ((i5 & 196608) == 0) {
            if (i0Var2.i(cVar)) {
                i11 = 131072;
            }
            i31 |= i11;
        }
        if ((i22 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (i0Var2.Z(i22 & 1, z6)) {
            i0Var2.e0();
            i34 = i4 & 1;
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i34 != 0) {
                if (i45 != 0) {
                    z4 = true;
                }
                if (i8 != 0) {
                    z5 = false;
                }
                if (i12 != 0) {
                    g1Var2 = g1.f4721g;
                }
                if (i14 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if ((i6 & 512) != 0) {
                    if (z10) {
                        i35 = 1;
                    } else {
                        i35 = Integer.MAX_VALUE;
                    }
                    i36 = i22 & (-1879048193);
                } else {
                    i35 = i2;
                    i36 = i22;
                }
                if (i16 != 0) {
                    i37 = 1;
                } else {
                    i37 = i3;
                }
                if (i19 != 0) {
                    aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                } else {
                    aVar3 = aVar;
                }
                boolean z11111 = z10;
                if (i23 != 0) {
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.compose.foundation.lazy.grid.o(9);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i27 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i30 != 0) {
                    b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                } else {
                    b1Var2 = wVar;
                }
                int i411110 = i37;
                wVar = b1Var2;
                i3 = i411110;
                z4 = z4;
                function2 = function3;
                z5 = z5;
                i38 = i36;
                z3 = z11111;
                lVar = lVar2;
                g1Var2 = g1Var2;
                aVar4 = aVar3;
                i2 = i35;
            } else {
                if (i45 != 0) {
                    z4 = true;
                }
                if (i8 != 0) {
                    z5 = false;
                }
                if (i12 != 0) {
                    g1Var2 = g1.f4721g;
                }
                if (i14 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if ((i6 & 512) != 0) {
                    if (z10) {
                        i35 = 1;
                    } else {
                        i35 = Integer.MAX_VALUE;
                    }
                    i36 = i22 & (-1879048193);
                } else {
                    i35 = i2;
                    i36 = i22;
                }
                if (i16 != 0) {
                    i37 = 1;
                } else {
                    i37 = i3;
                }
                if (i19 != 0) {
                    aVar3 = androidx.compose.ui.text.input.h0.f8512a;
                } else {
                    aVar3 = aVar;
                }
                boolean z11112 = z10;
                if (i23 != 0) {
                    objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new androidx.compose.foundation.lazy.grid.o(9);
                        i0Var2.t0(objU);
                    }
                    function3 = (Function1) objU;
                } else {
                    function3 = function2;
                }
                if (i27 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                if (i30 != 0) {
                    b1Var2 = new androidx.compose.ui.graphics.b1(androidx.compose.ui.graphics.a0.b);
                } else {
                    b1Var2 = wVar;
                }
                int i411111 = i37;
                wVar = b1Var2;
                i3 = i411111;
                z4 = z4;
                function2 = function3;
                z5 = z5;
                i38 = i36;
                z3 = z11112;
                lVar = lVar2;
                g1Var2 = g1Var2;
                aVar4 = aVar3;
                i2 = i35;
            }
            i0Var2.t();
            objU2 = i0Var2.U();
            i39 = 6;
            if (objU2 == w0Var) {
                j2 = 0;
                objP = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(6, str, 0L));
                i0Var2.t0(objP);
            } else {
                objP = objU2;
                j2 = 0;
            }
            h1Var2 = (androidx.compose.runtime.h1) objP;
            i40 = i2;
            yVarB = androidx.compose.ui.text.input.y.b((androidx.compose.ui.text.input.y) h1Var2.getValue(), str, j2, 6);
            zG = i0Var2.g(yVarB);
            objU3 = i0Var2.U();
            if (zG) {
                objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                i0Var2.t0(objU3);
            } else {
                objU3 = new androidx.activity.compose.g(i39, yVarB, h1Var2);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.k((Function0) objU3, i0Var2);
            if ((i38 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objU4 = i0Var2.U();
            if (z11) {
                objU4 = androidx.compose.runtime.t.p(str);
                i0Var2.t0(objU4);
            } else {
                objU4 = androidx.compose.runtime.t.p(str);
                i0Var2.t0(objU4);
            }
            h1Var3 = (androidx.compose.runtime.h1) objU4;
            androidx.compose.ui.text.input.j jVarB8 = h1Var.b(z3);
            boolean z11113 = !z3;
            if (z3) {
                i41 = 1;
            } else {
                i41 = i3;
            }
            int i411112 = i31;
            if (z3) {
                i42 = 1;
            } else {
                i42 = i40;
            }
            boolean zG9 = i0Var2.g(h1Var3);
            boolean z11114 = z3;
            if ((i38 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zG9 | z12;
            objU5 = i0Var2.U();
            if (z13) {
                objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                i0Var2.t0(objU5);
            } else {
                objU5 = new androidx.compose.foundation.i(function1, h1Var2, h1Var3, 3);
                i0Var2.t0(objU5);
            }
            int i411113 = i411112 << 9;
            int i411114 = ((i38 >> 15) & 896) | (i38 & 7168) | (i38 & 57344) | (i411112 & 458752);
            aVar2 = aVar4;
            i0Var = i0Var2;
            t0.e(yVarB, (Function1) objU5, qVar, b1Var, aVar2, function2, lVar, wVar, z11113, i42, i41, jVarB8, g1Var2, z4, z5, cVar, i0Var, (i38 & 896) | ((i38 >> 6) & 7168) | (i411113 & 57344) | (i411113 & 458752) | (i411113 & 3670016) | (i411113 & 29360128), i411114);
            i32 = i40;
            i33 = i3;
            g1Var3 = g1Var2;
            z8 = z4;
            z9 = z5;
            z7 = z11114;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z7 = z3;
            i32 = i2;
            function2 = function2;
            lVar = lVar;
            wVar = wVar;
            z8 = z4;
            z9 = z5;
            g1Var3 = g1Var2;
            i33 = i3;
            aVar2 = aVar;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.foundation.text.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i5);
                    k.b(str, function1, qVar, z8, z9, b1Var, h1Var, g1Var3, z7, i32, i33, aVar2, function2, lVar, wVar, cVar, (androidx.compose.runtime.m) obj, iT, iT2, i6);
                    return Unit.f87273a;
                }
            };
        }
    }
}
