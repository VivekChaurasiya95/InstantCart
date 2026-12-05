package in.swiggy.android.dls.compose.imagecard;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.compose.filterchip.dropdown.k;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:107:0x012e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148  */
    /* JADX WARN: Code duplicated, block: B:116:0x014f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x016a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0173  */
    /* JADX WARN: Code duplicated, block: B:131:0x0179  */
    /* JADX WARN: Code duplicated, block: B:134:0x017d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0181  */
    /* JADX WARN: Code duplicated, block: B:137:0x0188  */
    /* JADX WARN: Code duplicated, block: B:140:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:143:0x0199  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0108  */
    /* JADX WARN: Code duplicated, block: B:99:0x010c  */
    public static final void a(final androidx.compose.ui.graphics.painter.c cVar, final q qVar, androidx.compose.ui.graphics.painter.c cVar2, final String str, final float f2, final float f3, boolean z, float f4, float f5, kotlin.jvm.functions.c cVar3, m mVar, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.graphics.painter.c cVarC;
        String str2;
        float f6;
        float f7;
        boolean z2;
        int i6;
        int i7;
        float f8;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f9;
        kotlin.jvm.functions.c cVar4;
        float f10;
        androidx.compose.ui.graphics.painter.c cVar5;
        c0 c0Var;
        i0 i0Var;
        final float f11;
        final boolean z3;
        final float f12;
        final kotlin.jvm.functions.c cVar6;
        final androidx.compose.ui.graphics.painter.c cVar7;
        y1 y1VarW;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1062701344);
        if ((i2 & 6) == 0) {
            i5 = (i0Var2.i(cVar) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i4 & 4) == 0) {
                cVarC = cVar2;
                int i14 = i0Var2.i(cVarC) ? 256 : 128;
                i5 |= i14;
            } else {
                cVarC = cVar2;
            }
            i5 |= i14;
        } else {
            cVarC = cVar2;
        }
        if ((i2 & 3072) == 0) {
            str2 = str;
            i5 |= i0Var2.g(str2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            str2 = str;
        }
        if ((i2 & 24576) == 0) {
            f6 = f2;
            i5 |= i0Var2.d(f6) ? 16384 : 8192;
        } else {
            f6 = f2;
        }
        if ((196608 & i2) == 0) {
            f7 = f3;
            i5 |= i0Var2.d(f7) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            f7 = f3;
        }
        int i15 = i4 & 64;
        if (i15 == 0) {
            if ((1572864 & i2) == 0) {
                z2 = z;
                i5 |= i0Var2.h(z2) ? 1048576 : 524288;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (i0Var2.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    i6 = 8388608;
                } else {
                    i6 = 4194304;
                }
                i5 |= i6;
            }
            i7 = i4 & 256;
            if (i7 != 0) {
                if ((100663296 & i2) == 0) {
                    f8 = f4;
                    if (i0Var2.d(f8)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 512;
                if (i9 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var2.d(f5)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 1024;
                if (i11 != 0) {
                    i12 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (i0Var2.i(cVar3)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i12 = i3 | i13;
                } else {
                    i12 = i3;
                }
                if ((i5 & 306783379) != 306783378 && (i12 & 3) == 2 && i0Var2.I()) {
                    i0Var2.c0();
                    f12 = f5;
                    i0Var = i0Var2;
                    z3 = z2;
                    f11 = f8;
                    cVar6 = cVar3;
                } else {
                    i0Var2.e0();
                    if ((i2 & 1) != 0 || i0Var2.F()) {
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            cVarC = c(i0Var2);
                        }
                        if (i15 != 0) {
                            z2 = false;
                        }
                        if (i7 != 0) {
                            f8 = 1.0f;
                        }
                        f9 = i9 == 0 ? f5 : 1.0f;
                        if (i11 != 0) {
                            f10 = f9;
                            cVar4 = b.f44285a;
                        } else {
                            cVar4 = cVar3;
                            f10 = f9;
                        }
                    } else {
                        i0Var2.c0();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        f10 = f5;
                        cVar4 = cVar3;
                    }
                    float f13 = f8;
                    i0Var2.t();
                    if (cVar == null) {
                        cVar5 = cVarC;
                    } else {
                        cVar5 = cVar;
                    }
                    if (z2) {
                        float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                        in.swiggy.android.accounts.utils.b.C(fArrG);
                        c0Var = new c0(fArrG);
                    } else {
                        c0Var = null;
                    }
                    i0Var = i0Var2;
                    u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f13, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
                    f11 = f13;
                    z3 = z2;
                    f12 = f10;
                    cVar6 = cVar4;
                }
                cVar7 = cVarC;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = j.t(i2 | 1);
                            int iT2 = j.t(i3);
                            g.a(cVar, qVar, cVar7, str, f2, f3, z3, f11, f12, cVar6, (m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            f8 = f4;
            i9 = i4 & 512;
            if (i9 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var2.d(f5)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i5 |= i10;
            }
            i11 = i4 & 1024;
            if (i11 != 0) {
                i12 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (i0Var2.i(cVar3)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i3 | i13;
            } else {
                i12 = i3;
            }
            if ((i5 & 306783379) != 306783378) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                }
                float f14 = f8;
                i0Var2.t();
                if (cVar == null) {
                    cVar5 = cVarC;
                } else {
                    cVar5 = cVar;
                }
                if (z2) {
                    float[] fArrG2 = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG2);
                    c0Var = new c0(fArrG2);
                } else {
                    c0Var = null;
                }
                i0Var = i0Var2;
                u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f14, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
                f11 = f14;
                z3 = z2;
                f12 = f10;
                cVar6 = cVar4;
            } else {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                }
                float f15 = f8;
                i0Var2.t();
                if (cVar == null) {
                    cVar5 = cVarC;
                } else {
                    cVar5 = cVar;
                }
                if (z2) {
                    float[] fArrG3 = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG3);
                    c0Var = new c0(fArrG3);
                } else {
                    c0Var = null;
                }
                i0Var = i0Var2;
                u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f15, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
                f11 = f15;
                z3 = z2;
                f12 = f10;
                cVar6 = cVar4;
            }
            cVar7 = cVarC;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i2 | 1);
                        int iT2 = j.t(i3);
                        g.a(cVar, qVar, cVar7, str, f2, f3, z3, f11, f12, cVar6, (m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 1572864;
        z2 = z;
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (i0Var2.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                i6 = 8388608;
            } else {
                i6 = 4194304;
            }
            i5 |= i6;
        }
        i7 = i4 & 256;
        if (i7 != 0) {
            if ((100663296 & i2) == 0) {
                f8 = f4;
                if (i0Var2.d(f8)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i5 |= i8;
            }
            i9 = i4 & 512;
            if (i9 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var2.d(f5)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i5 |= i10;
            }
            i11 = i4 & 1024;
            if (i11 != 0) {
                i12 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (i0Var2.i(cVar3)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i3 | i13;
            } else {
                i12 = i3;
            }
            if ((i5 & 306783379) != 306783378) {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                }
                float f16 = f8;
                i0Var2.t();
                if (cVar == null) {
                    cVar5 = cVarC;
                } else {
                    cVar5 = cVar;
                }
                if (z2) {
                    float[] fArrG4 = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG4);
                    c0Var = new c0(fArrG4);
                } else {
                    c0Var = null;
                }
                i0Var = i0Var2;
                u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f16, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
                f11 = f16;
                z3 = z2;
                f12 = f10;
                cVar6 = cVar4;
            } else {
                i0Var2.e0();
                if ((i2 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        cVarC = c(i0Var2);
                    }
                    if (i15 != 0) {
                        z2 = false;
                    }
                    if (i7 != 0) {
                        f8 = 1.0f;
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                        f10 = f9;
                        cVar4 = b.f44285a;
                    } else {
                        cVar4 = cVar3;
                        f10 = f9;
                    }
                }
                float f17 = f8;
                i0Var2.t();
                if (cVar == null) {
                    cVar5 = cVarC;
                } else {
                    cVar5 = cVar;
                }
                if (z2) {
                    float[] fArrG5 = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG5);
                    c0Var = new c0(fArrG5);
                } else {
                    c0Var = null;
                }
                i0Var = i0Var2;
                u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f17, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
                f11 = f17;
                z3 = z2;
                f12 = f10;
                cVar6 = cVar4;
            }
            cVar7 = cVarC;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i2 | 1);
                        int iT2 = j.t(i3);
                        g.a(cVar, qVar, cVar7, str, f2, f3, z3, f11, f12, cVar6, (m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 100663296;
        f8 = f4;
        i9 = i4 & 512;
        if (i9 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (i0Var2.d(f5)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i5 |= i10;
        }
        i11 = i4 & 1024;
        if (i11 != 0) {
            i12 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (i0Var2.i(cVar3)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i3 | i13;
        } else {
            i12 = i3;
        }
        if ((i5 & 306783379) != 306783378) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    cVarC = c(i0Var2);
                }
                if (i15 != 0) {
                    z2 = false;
                }
                if (i7 != 0) {
                    f8 = 1.0f;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    f10 = f9;
                    cVar4 = b.f44285a;
                } else {
                    cVar4 = cVar3;
                    f10 = f9;
                }
            } else {
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    cVarC = c(i0Var2);
                }
                if (i15 != 0) {
                    z2 = false;
                }
                if (i7 != 0) {
                    f8 = 1.0f;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    f10 = f9;
                    cVar4 = b.f44285a;
                } else {
                    cVar4 = cVar3;
                    f10 = f9;
                }
            }
            float f18 = f8;
            i0Var2.t();
            if (cVar == null) {
                cVar5 = cVarC;
            } else {
                cVar5 = cVar;
            }
            if (z2) {
                float[] fArrG6 = in.swiggy.android.accounts.utils.b.g();
                in.swiggy.android.accounts.utils.b.C(fArrG6);
                c0Var = new c0(fArrG6);
            } else {
                c0Var = null;
            }
            i0Var = i0Var2;
            u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f18, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
            f11 = f18;
            z3 = z2;
            f12 = f10;
            cVar6 = cVar4;
        } else {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    cVarC = c(i0Var2);
                }
                if (i15 != 0) {
                    z2 = false;
                }
                if (i7 != 0) {
                    f8 = 1.0f;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    f10 = f9;
                    cVar4 = b.f44285a;
                } else {
                    cVar4 = cVar3;
                    f10 = f9;
                }
            } else {
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    cVarC = c(i0Var2);
                }
                if (i15 != 0) {
                    z2 = false;
                }
                if (i7 != 0) {
                    f8 = 1.0f;
                }
                if (i9 == 0) {
                }
                if (i11 != 0) {
                    f10 = f9;
                    cVar4 = b.f44285a;
                } else {
                    cVar4 = cVar3;
                    f10 = f9;
                }
            }
            float f19 = f8;
            i0Var2.t();
            if (cVar == null) {
                cVar5 = cVarC;
            } else {
                cVar5 = cVar;
            }
            if (z2) {
                float[] fArrG7 = in.swiggy.android.accounts.utils.b.g();
                in.swiggy.android.accounts.utils.b.C(fArrG7);
                c0Var = new c0(fArrG7);
            } else {
                c0Var = null;
            }
            i0Var = i0Var2;
            u.b(qVar, androidx.compose.foundation.shape.g.b(f6), a0.f7014j, 0L, null, f7, androidx.compose.runtime.internal.g.d(2090125604, new f(cVar5, cVar4, f19, f10, str2, c0Var), i0Var2), i0Var, ((i5 >> 3) & 14) | 1573248 | (i5 & 458752), 24);
            f11 = f19;
            z3 = z2;
            f12 = f10;
            cVar6 = cVar4;
        }
        cVar7 = cVarC;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i2 | 1);
                    int iT2 = j.t(i3);
                    g.a(cVar, qVar, cVar7, str, f2, f3, z3, f11, f12, cVar6, (m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0134  */
    /* JADX WARN: Code duplicated, block: B:103:0x0138  */
    /* JADX WARN: Code duplicated, block: B:106:0x0142  */
    /* JADX WARN: Code duplicated, block: B:107:0x014b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0159  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:117:0x017f  */
    /* JADX WARN: Code duplicated, block: B:120:0x019c  */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:150:0x0203 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0209  */
    /* JADX WARN: Code duplicated, block: B:156:0x023b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0276  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    public static final void b(final String str, final in.swiggy.android.dls.imageloading.a aVar, final q qVar, androidx.compose.ui.graphics.painter.c cVar, final String str2, float f2, float f3, boolean z, float f4, float f5, kotlin.jvm.functions.c cVar2, m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.graphics.painter.c cVarC;
        String str3;
        float f6;
        float f7;
        boolean z2;
        int i5;
        float fJ;
        float fJ2;
        androidx.compose.ui.graphics.painter.c cVar3;
        float f8;
        float f9;
        kotlin.jvm.functions.c cVar4;
        float f10;
        float f11;
        Object objU;
        w0 w0Var;
        h1 h1Var;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        boolean z5;
        Object objU2;
        h1 h1Var2;
        boolean z6;
        boolean z7;
        boolean zG;
        Object objU3;
        Object objU4;
        i0 i0Var;
        final androidx.compose.ui.graphics.painter.c cVar5;
        final float f12;
        final float f13;
        final boolean z8;
        final float f14;
        final float f15;
        final kotlin.jvm.functions.c cVar6;
        y1 y1VarW;
        int i8;
        str.getClass();
        aVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-958861766);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                cVarC = cVar;
                int i9 = i0Var2.i(cVarC) ? Barcode.FORMAT_PDF417 : 1024;
                i4 |= i9;
            } else {
                cVarC = cVar;
            }
            i4 |= i9;
        } else {
            cVarC = cVar;
        }
        if ((i2 & 24576) == 0) {
            str3 = str2;
            i4 |= i0Var2.g(str3) ? 16384 : 8192;
        } else {
            str3 = str2;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                f6 = f2;
                if (i0Var2.d(f6)) {
                    i8 = 131072;
                }
                i4 |= i8;
            } else {
                f6 = f2;
            }
            i8 = Streams.DEFAULT_BUFFER_SIZE;
            i4 |= i8;
        } else {
            f6 = f2;
        }
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                f7 = f3;
                int i10 = i0Var2.d(f7) ? 1048576 : 524288;
                i4 |= i10;
            } else {
                f7 = f3;
            }
            i4 |= i10;
        } else {
            f7 = f3;
        }
        int i11 = i3 & 128;
        if (i11 == 0) {
            if ((12582912 & i2) == 0) {
                z2 = z;
                i4 |= i0Var2.h(z2) ? 8388608 : 4194304;
            }
            i5 = i4 | 905969664;
            if ((306783379 & i5) == 306783378 || !i0Var2.I()) {
                i0Var2.e0();
                if ((i2 & 1) != 0 || i0Var2.F()) {
                    if ((i3 & 8) != 0) {
                        cVarC = c(i0Var2);
                        i5 &= -7169;
                    }
                    if ((i3 & 32) != 0) {
                        fJ = kotlin.jvm.internal.m.j(i0Var2, h.card_radius);
                        i5 &= -458753;
                    } else {
                        fJ = f6;
                    }
                    if ((i3 & 64) != 0) {
                        fJ2 = kotlin.jvm.internal.m.j(i0Var2, h.card_elevation);
                        i5 &= -3670017;
                    } else {
                        fJ2 = f7;
                    }
                    if (i11 != 0) {
                        z2 = false;
                    }
                    cVar3 = cVarC;
                    f8 = fJ;
                    f9 = fJ2;
                    cVar4 = b.b;
                    f10 = 1.0f;
                    f11 = 1.0f;
                } else {
                    i0Var2.c0();
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                    }
                    if ((i3 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    f10 = f4;
                    f11 = f5;
                    cVar4 = cVar2;
                    cVar3 = cVarC;
                    f8 = f6;
                    f9 = f7;
                }
                boolean z9 = z2;
                i0Var2.t();
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = t.p(new androidx.compose.ui.unit.m(0L));
                    i0Var2.t0(objU);
                }
                h1Var = (h1) objU;
                i0Var2.s(false);
                i0Var2.j0(-1633490746);
                i6 = i5 & 14;
                if (i6 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i7 = i5 & 112;
                if (i7 != 32 || ((i5 & 64) != 0 && i0Var2.g(aVar))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objU2 = i0Var2.U();
                if (z5 || objU2 == w0Var) {
                    objU2 = t.p(null);
                    i0Var2.t0(objU2);
                }
                h1Var2 = (h1) objU2;
                i0Var2.s(false);
                androidx.compose.ui.unit.m mVar2 = new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a);
                i0Var2.j0(-1224400529);
                if (i7 != 32 || ((i5 & 64) != 0 && i0Var2.i(aVar))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i6 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zG = z6 | z7 | i0Var2.g(h1Var2);
                objU3 = i0Var2.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new ImageCardKt$ImageCard$3$1(aVar, str, h1Var, h1Var2, null);
                    i0Var2.t0(objU3);
                }
                i0Var2.s(false);
                j.h(str, aVar, mVar2, (Function2) objU3, i0Var2);
                androidx.compose.ui.graphics.painter.c cVar7 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
                i0Var2.j0(5004770);
                objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    objU4 = new k(1, h1Var);
                    i0Var2.t0(objU4);
                }
                i0Var2.s(false);
                i0Var = i0Var2;
                a(cVar7, f0.h(qVar, (Function1) objU4), cVar3, str3, f8, f9, z9, f10, f11, cVar4, i0Var, ((i5 >> 3) & 268435328) | 805306368, 6, 0);
                cVar5 = cVar3;
                f12 = f8;
                f13 = f9;
                z8 = z9;
                f14 = f10;
                f15 = f11;
                cVar6 = cVar4;
            } else {
                i0Var2.c0();
                cVar6 = cVar2;
                i0Var = i0Var2;
                cVar5 = cVarC;
                f12 = f6;
                f13 = f7;
                z8 = z2;
                f14 = f4;
                f15 = f5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = j.t(i2 | 1);
                        g.b(str, aVar, qVar, cVar5, str2, f12, f13, z8, f14, f15, cVar6, (m) obj, iT, i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 12582912;
        z2 = z;
        i5 = i4 | 905969664;
        if ((306783379 & i5) == 306783378) {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    cVarC = c(i0Var2);
                    i5 &= -7169;
                }
                if ((i3 & 32) != 0) {
                    fJ = kotlin.jvm.internal.m.j(i0Var2, h.card_radius);
                    i5 &= -458753;
                } else {
                    fJ = f6;
                }
                if ((i3 & 64) != 0) {
                    fJ2 = kotlin.jvm.internal.m.j(i0Var2, h.card_elevation);
                    i5 &= -3670017;
                } else {
                    fJ2 = f7;
                }
                if (i11 != 0) {
                    z2 = false;
                }
                cVar3 = cVarC;
                f8 = fJ;
                f9 = fJ2;
                cVar4 = b.b;
                f10 = 1.0f;
                f11 = 1.0f;
            } else {
                if ((i3 & 8) != 0) {
                    cVarC = c(i0Var2);
                    i5 &= -7169;
                }
                if ((i3 & 32) != 0) {
                    fJ = kotlin.jvm.internal.m.j(i0Var2, h.card_radius);
                    i5 &= -458753;
                } else {
                    fJ = f6;
                }
                if ((i3 & 64) != 0) {
                    fJ2 = kotlin.jvm.internal.m.j(i0Var2, h.card_elevation);
                    i5 &= -3670017;
                } else {
                    fJ2 = f7;
                }
                if (i11 != 0) {
                    z2 = false;
                }
                cVar3 = cVarC;
                f8 = fJ;
                f9 = fJ2;
                cVar4 = b.b;
                f10 = 1.0f;
                f11 = 1.0f;
            }
            boolean z10 = z2;
            i0Var2.t();
            i0Var2.j0(1849434622);
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(new androidx.compose.ui.unit.m(0L));
                i0Var2.t0(objU);
            }
            h1Var = (h1) objU;
            i0Var2.s(false);
            i0Var2.j0(-1633490746);
            i6 = i5 & 14;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            i7 = i5 & 112;
            if (i7 != 32) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z4 | z3;
            objU2 = i0Var2.U();
            if (z5) {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            } else {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            }
            h1Var2 = (h1) objU2;
            i0Var2.s(false);
            androidx.compose.ui.unit.m mVar3 = new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a);
            i0Var2.j0(-1224400529);
            if (i7 != 32) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i6 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zG = z6 | z7 | i0Var2.g(h1Var2);
            objU3 = i0Var2.U();
            if (zG) {
                objU3 = new ImageCardKt$ImageCard$3$1(aVar, str, h1Var, h1Var2, null);
                i0Var2.t0(objU3);
            } else {
                objU3 = new ImageCardKt$ImageCard$3$1(aVar, str, h1Var, h1Var2, null);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            j.h(str, aVar, mVar3, (Function2) objU3, i0Var2);
            androidx.compose.ui.graphics.painter.c cVar8 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
            i0Var2.j0(5004770);
            objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new k(1, h1Var);
                i0Var2.t0(objU4);
            }
            i0Var2.s(false);
            i0Var = i0Var2;
            a(cVar8, f0.h(qVar, (Function1) objU4), cVar3, str3, f8, f9, z10, f10, f11, cVar4, i0Var, ((i5 >> 3) & 268435328) | 805306368, 6, 0);
            cVar5 = cVar3;
            f12 = f8;
            f13 = f9;
            z8 = z10;
            f14 = f10;
            f15 = f11;
            cVar6 = cVar4;
        } else {
            i0Var2.e0();
            if ((i2 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    cVarC = c(i0Var2);
                    i5 &= -7169;
                }
                if ((i3 & 32) != 0) {
                    fJ = kotlin.jvm.internal.m.j(i0Var2, h.card_radius);
                    i5 &= -458753;
                } else {
                    fJ = f6;
                }
                if ((i3 & 64) != 0) {
                    fJ2 = kotlin.jvm.internal.m.j(i0Var2, h.card_elevation);
                    i5 &= -3670017;
                } else {
                    fJ2 = f7;
                }
                if (i11 != 0) {
                    z2 = false;
                }
                cVar3 = cVarC;
                f8 = fJ;
                f9 = fJ2;
                cVar4 = b.b;
                f10 = 1.0f;
                f11 = 1.0f;
            } else {
                if ((i3 & 8) != 0) {
                    cVarC = c(i0Var2);
                    i5 &= -7169;
                }
                if ((i3 & 32) != 0) {
                    fJ = kotlin.jvm.internal.m.j(i0Var2, h.card_radius);
                    i5 &= -458753;
                } else {
                    fJ = f6;
                }
                if ((i3 & 64) != 0) {
                    fJ2 = kotlin.jvm.internal.m.j(i0Var2, h.card_elevation);
                    i5 &= -3670017;
                } else {
                    fJ2 = f7;
                }
                if (i11 != 0) {
                    z2 = false;
                }
                cVar3 = cVarC;
                f8 = fJ;
                f9 = fJ2;
                cVar4 = b.b;
                f10 = 1.0f;
                f11 = 1.0f;
            }
            boolean z11 = z2;
            i0Var2.t();
            i0Var2.j0(1849434622);
            objU = i0Var2.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(new androidx.compose.ui.unit.m(0L));
                i0Var2.t0(objU);
            }
            h1Var = (h1) objU;
            i0Var2.s(false);
            i0Var2.j0(-1633490746);
            i6 = i5 & 14;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            i7 = i5 & 112;
            if (i7 != 32) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z4 | z3;
            objU2 = i0Var2.U();
            if (z5) {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            } else {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            }
            h1Var2 = (h1) objU2;
            i0Var2.s(false);
            androidx.compose.ui.unit.m mVar4 = new androidx.compose.ui.unit.m(((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a);
            i0Var2.j0(-1224400529);
            if (i7 != 32) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i6 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zG = z6 | z7 | i0Var2.g(h1Var2);
            objU3 = i0Var2.U();
            if (zG) {
                objU3 = new ImageCardKt$ImageCard$3$1(aVar, str, h1Var, h1Var2, null);
                i0Var2.t0(objU3);
            } else {
                objU3 = new ImageCardKt$ImageCard$3$1(aVar, str, h1Var, h1Var2, null);
                i0Var2.t0(objU3);
            }
            i0Var2.s(false);
            j.h(str, aVar, mVar4, (Function2) objU3, i0Var2);
            androidx.compose.ui.graphics.painter.c cVar9 = (androidx.compose.ui.graphics.painter.c) h1Var2.getValue();
            i0Var2.j0(5004770);
            objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new k(1, h1Var);
                i0Var2.t0(objU4);
            }
            i0Var2.s(false);
            i0Var = i0Var2;
            a(cVar9, f0.h(qVar, (Function1) objU4), cVar3, str3, f8, f9, z11, f10, f11, cVar4, i0Var, ((i5 >> 3) & 268435328) | 805306368, 6, 0);
            cVar5 = cVar3;
            f12 = f8;
            f13 = f9;
            z8 = z11;
            f14 = f10;
            f15 = f11;
            cVar6 = cVar4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.imagecard.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i2 | 1);
                    g.b(str, aVar, qVar, cVar5, str2, f12, f13, z8, f14, f15, cVar6, (m) obj, iT, i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final androidx.compose.ui.graphics.painter.c c(m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1760182164);
        i0Var.j0(1866375751);
        b0 b0Var = (b0) i0Var.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
        i0Var.s(false);
        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
        i0Var.s(false);
        return cVarA0;
    }
}
