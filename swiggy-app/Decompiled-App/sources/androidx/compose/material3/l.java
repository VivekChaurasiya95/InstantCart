package androidx.compose.material3;

import androidx.compose.foundation.text.t0;
import androidx.compose.material.n5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.y0;
import androidx.compose.ui.unit.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f6185a = new x(new androidx.activity.compose.b(16));

    /* JADX WARN: Code duplicated, block: B:130:0x0187  */
    /* JADX WARN: Code duplicated, block: B:131:0x018a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0190  */
    /* JADX WARN: Code duplicated, block: B:135:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01be  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01da  */
    /* JADX WARN: Code duplicated, block: B:156:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:169:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0202  */
    /* JADX WARN: Code duplicated, block: B:175:0x020d  */
    /* JADX WARN: Code duplicated, block: B:178:0x021c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0229  */
    /* JADX WARN: Code duplicated, block: B:185:0x0233  */
    /* JADX WARN: Code duplicated, block: B:187:0x023d  */
    /* JADX WARN: Code duplicated, block: B:194:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0261  */
    /* JADX WARN: Code duplicated, block: B:197:0x0265  */
    /* JADX WARN: Code duplicated, block: B:198:0x0268  */
    /* JADX WARN: Code duplicated, block: B:200:0x026b  */
    /* JADX WARN: Code duplicated, block: B:201:0x026e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0272  */
    /* JADX WARN: Code duplicated, block: B:204:0x0275  */
    /* JADX WARN: Code duplicated, block: B:206:0x0279  */
    /* JADX WARN: Code duplicated, block: B:208:0x027d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0280  */
    /* JADX WARN: Code duplicated, block: B:211:0x0284  */
    /* JADX WARN: Code duplicated, block: B:212:0x0288  */
    /* JADX WARN: Code duplicated, block: B:215:0x028d  */
    /* JADX WARN: Code duplicated, block: B:218:0x0293  */
    /* JADX WARN: Code duplicated, block: B:220:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:223:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:231:0x0344  */
    /* JADX WARN: Code duplicated, block: B:234:0x035d  */
    /* JADX WARN: Code duplicated, block: B:236:? A[RETURN, SYNTHETIC] */
    public static final void a(final String str, final q qVar, final long j2, long j3, long j4, androidx.compose.ui.text.style.k kVar, long j5, int i2, boolean z, int i3, int i4, b1 b1Var, m mVar, final int i5, final int i6, final int i7) {
        String str2;
        int i8;
        q qVar2;
        long j6;
        long j7;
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
        boolean z2;
        i0 i0Var;
        final androidx.compose.ui.text.style.k kVar2;
        final boolean z3;
        final b1 b1Var2;
        final long j8;
        final long j9;
        final long j10;
        final int i19;
        final int i20;
        final int i21;
        y1 y1VarW;
        long j11;
        androidx.compose.ui.text.style.k kVar3;
        long j12;
        boolean z4;
        int i22;
        int i23;
        b1 b1Var3;
        androidx.compose.ui.text.style.k kVar4;
        long jC;
        long j13;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1809465675);
        if ((i5 & 6) == 0) {
            str2 = str;
            i8 = (i0Var2.g(str2) ? 4 : 2) | i5;
        } else {
            str2 = str;
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            qVar2 = qVar;
            i8 |= i0Var2.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i5 & 384) == 0) {
            i8 |= i0Var2.f(j2) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i5 & 3072) == 0) {
            i8 |= i0Var2.i(null) ? 2048 : 1024;
        }
        int i24 = i7 & 16;
        if (i24 != 0) {
            i8 |= 24576;
            j6 = j3;
        } else {
            j6 = j3;
            if ((i5 & 24576) == 0) {
                i8 |= i0Var2.f(j6) ? 16384 : 8192;
            }
        }
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i5 & 196608) == 0) {
            i8 |= i0Var2.g(null) ? 131072 : 65536;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            i8 |= i0Var2.g(null) ? 1048576 : 524288;
        }
        int i25 = 4194304;
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            i8 |= i0Var2.g(null) ? 8388608 : 4194304;
        }
        int i26 = i7 & 256;
        if (i26 != 0) {
            i8 |= 100663296;
            j7 = j4;
        } else {
            j7 = j4;
            if ((i5 & 100663296) == 0) {
                i8 |= i0Var2.f(j7) ? 67108864 : 33554432;
            }
        }
        int i27 = i7 & 512;
        if (i27 != 0) {
            i8 |= 805306368;
        } else if ((i5 & 805306368) == 0) {
            i8 |= i0Var2.g(kVar) ? 536870912 : 268435456;
        }
        if ((i7 & 1024) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = i6 | (i0Var2.g(null) ? 4 : 2);
        } else {
            i9 = i6;
        }
        int i28 = i9;
        int i29 = i7 & Barcode.FORMAT_PDF417;
        if (i29 != 0) {
            i10 = i28 | 48;
        } else if ((i6 & 48) == 0) {
            i10 = i28 | (i0Var2.f(j5) ? 32 : 16);
        } else {
            i10 = i28;
        }
        int i30 = i7 & 4096;
        if (i30 == 0) {
            if ((i6 & 384) == 0) {
                i11 = i2;
                i10 |= i0Var2.e(i11) ? 256 : 128;
            }
            i12 = i7 & 8192;
            if (i12 != 0) {
                i14 = i10 | 3072;
            } else {
                i13 = i10;
                if ((i6 & 3072) == 0) {
                    i14 = i13 | (i0Var2.h(z) ? 2048 : 1024);
                } else {
                    i14 = i13;
                }
            }
            i15 = i7 & 16384;
            if (i15 != 0) {
                i16 = i14;
                if ((i6 & 24576) == 0) {
                    i16 |= i0Var2.e(i3) ? 16384 : 8192;
                }
                i17 = i7 & MessageValidator.MAX_MESSAGE_LEN;
                if (i17 != 0) {
                    i16 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (i0Var2.e(i4)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i16 |= i18;
                }
                if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    i16 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    i16 |= i0Var2.i(null) ? 1048576 : 524288;
                }
                if ((i6 & 12582912) != 0) {
                    if ((i7 & 131072) == 0 && i0Var2.g(b1Var)) {
                        i25 = 8388608;
                    }
                    i16 |= i25;
                }
                if ((i8 & 306783379) == 306783378 || (i16 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var2.Z(i8 & 1, z2)) {
                    i0Var2.e0();
                    if ((i5 & 1) != 0 || i0Var2.F()) {
                        if (i24 != 0) {
                            j6 = o.f8739c;
                        }
                        if (i26 != 0) {
                            j11 = o.f8739c;
                        } else {
                            j11 = j7;
                        }
                        if (i27 != 0) {
                            kVar3 = null;
                        } else {
                            kVar3 = kVar;
                        }
                        if (i29 != 0) {
                            j12 = o.f8739c;
                        } else {
                            j12 = j5;
                        }
                        if (i30 != 0) {
                            i11 = 1;
                        }
                        if (i12 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i15 != 0) {
                            i22 = Integer.MAX_VALUE;
                        } else {
                            i22 = i3;
                        }
                        i23 = i17 == 0 ? i4 : 1;
                        if ((i7 & 131072) != 0) {
                            i16 &= -29360129;
                            b1Var3 = (b1) i0Var2.k(f6185a);
                        } else {
                            b1Var3 = b1Var;
                        }
                        kVar4 = kVar3;
                    } else {
                        i0Var2.c0();
                        if ((i7 & 131072) != 0) {
                            i16 &= -29360129;
                        }
                        kVar4 = kVar;
                        j12 = j5;
                        z4 = z;
                        i22 = i3;
                        i23 = i4;
                        b1Var3 = b1Var;
                        j6 = j6;
                        j11 = j7;
                    }
                    i0Var2.t();
                    i0Var2.j0(-565217106);
                    if (j2 != 16) {
                        j13 = j2;
                    } else {
                        i0Var2.j0(-565216333);
                        jC = b1Var3.c();
                        if (jC == 16) {
                            jC = ((a0) i0Var2.k(d.f6137a)).f7017a;
                        }
                        i0Var2.s(false);
                        j13 = jC;
                    }
                    i0Var2.s(false);
                    int i31 = i16 << 6;
                    boolean z5 = z4;
                    t0.b(str2, qVar2, b1.f(b1Var3, j13, j6, null, null, j11, kVar4, 0, j12, 16609104), null, i11, z5, i22, i23, null, i0Var2, (i8 & 126) | ((i16 >> 9) & 7168) | (57344 & i31) | (458752 & i31) | (3670016 & i31) | (i31 & 29360128) | ((i8 << 18) & 1879048192), 256);
                    i0Var = i0Var2;
                    z3 = z5;
                    i19 = i22;
                    i20 = i23;
                    b1Var2 = b1Var3;
                    j8 = j6;
                    j9 = j11;
                    kVar2 = kVar4;
                    j10 = j12;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    kVar2 = kVar;
                    z3 = z;
                    b1Var2 = b1Var;
                    j8 = j6;
                    j9 = j7;
                    j10 = j5;
                    i19 = i3;
                    i20 = i4;
                }
                i21 = i11;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.compose.material3.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i5 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i6);
                            l.a(str, qVar, j2, j8, j9, kVar2, j10, i21, z3, i19, i20, b1Var2, (m) obj, iT, iT2, i7);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i16 = i14 | 24576;
            i17 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i17 != 0) {
                i16 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.e(i4)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i16 |= i18;
            }
            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                i16 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                i16 |= i0Var2.i(null) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i25 = 8388608;
                }
                i16 |= i25;
            }
            if ((i8 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (i0Var2.Z(i8 & 1, z2)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i24 != 0) {
                        j6 = o.f8739c;
                    }
                    if (i26 != 0) {
                        j11 = o.f8739c;
                    } else {
                        j11 = j7;
                    }
                    if (i27 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i29 != 0) {
                        j12 = o.f8739c;
                    } else {
                        j12 = j5;
                    }
                    if (i30 != 0) {
                        i11 = 1;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i22 = Integer.MAX_VALUE;
                    } else {
                        i22 = i3;
                    }
                    if (i17 == 0) {
                    }
                    if ((i7 & 131072) != 0) {
                        i16 &= -29360129;
                        b1Var3 = (b1) i0Var2.k(f6185a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    kVar4 = kVar3;
                } else {
                    if (i24 != 0) {
                        j6 = o.f8739c;
                    }
                    if (i26 != 0) {
                        j11 = o.f8739c;
                    } else {
                        j11 = j7;
                    }
                    if (i27 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i29 != 0) {
                        j12 = o.f8739c;
                    } else {
                        j12 = j5;
                    }
                    if (i30 != 0) {
                        i11 = 1;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i22 = Integer.MAX_VALUE;
                    } else {
                        i22 = i3;
                    }
                    if (i17 == 0) {
                    }
                    if ((i7 & 131072) != 0) {
                        i16 &= -29360129;
                        b1Var3 = (b1) i0Var2.k(f6185a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    kVar4 = kVar3;
                }
                i0Var2.t();
                i0Var2.j0(-565217106);
                if (j2 != 16) {
                    j13 = j2;
                } else {
                    i0Var2.j0(-565216333);
                    jC = b1Var3.c();
                    if (jC == 16) {
                        jC = ((a0) i0Var2.k(d.f6137a)).f7017a;
                    }
                    i0Var2.s(false);
                    j13 = jC;
                }
                i0Var2.s(false);
                int i32 = i16 << 6;
                boolean z6 = z4;
                t0.b(str2, qVar2, b1.f(b1Var3, j13, j6, null, null, j11, kVar4, 0, j12, 16609104), null, i11, z6, i22, i23, null, i0Var2, (i8 & 126) | ((i16 >> 9) & 7168) | (57344 & i32) | (458752 & i32) | (3670016 & i32) | (i32 & 29360128) | ((i8 << 18) & 1879048192), 256);
                i0Var = i0Var2;
                z3 = z6;
                i19 = i22;
                i20 = i23;
                b1Var2 = b1Var3;
                j8 = j6;
                j9 = j11;
                kVar2 = kVar4;
                j10 = j12;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                kVar2 = kVar;
                z3 = z;
                b1Var2 = b1Var;
                j8 = j6;
                j9 = j7;
                j10 = j5;
                i19 = i3;
                i20 = i4;
            }
            i21 = i11;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material3.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        l.a(str, qVar, j2, j8, j9, kVar2, j10, i21, z3, i19, i20, b1Var2, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i10 |= 384;
        i11 = i2;
        i12 = i7 & 8192;
        if (i12 != 0) {
            i14 = i10 | 3072;
        } else {
            i13 = i10;
            if ((i6 & 3072) == 0) {
                i14 = i13 | (i0Var2.h(z) ? 2048 : 1024);
            } else {
                i14 = i13;
            }
        }
        i15 = i7 & 16384;
        if (i15 != 0) {
            i16 = i14;
            if ((i6 & 24576) == 0) {
                i16 |= i0Var2.e(i3) ? 16384 : 8192;
            }
            i17 = i7 & MessageValidator.MAX_MESSAGE_LEN;
            if (i17 != 0) {
                i16 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (i0Var2.e(i4)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i16 |= i18;
            }
            if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                i16 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                i16 |= i0Var2.i(null) ? 1048576 : 524288;
            }
            if ((i6 & 12582912) != 0) {
                if ((i7 & 131072) == 0) {
                    i25 = 8388608;
                }
                i16 |= i25;
            }
            if ((i8 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (i0Var2.Z(i8 & 1, z2)) {
                i0Var2.e0();
                if ((i5 & 1) != 0) {
                    if (i24 != 0) {
                        j6 = o.f8739c;
                    }
                    if (i26 != 0) {
                        j11 = o.f8739c;
                    } else {
                        j11 = j7;
                    }
                    if (i27 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i29 != 0) {
                        j12 = o.f8739c;
                    } else {
                        j12 = j5;
                    }
                    if (i30 != 0) {
                        i11 = 1;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i22 = Integer.MAX_VALUE;
                    } else {
                        i22 = i3;
                    }
                    if (i17 == 0) {
                    }
                    if ((i7 & 131072) != 0) {
                        i16 &= -29360129;
                        b1Var3 = (b1) i0Var2.k(f6185a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    kVar4 = kVar3;
                } else {
                    if (i24 != 0) {
                        j6 = o.f8739c;
                    }
                    if (i26 != 0) {
                        j11 = o.f8739c;
                    } else {
                        j11 = j7;
                    }
                    if (i27 != 0) {
                        kVar3 = null;
                    } else {
                        kVar3 = kVar;
                    }
                    if (i29 != 0) {
                        j12 = o.f8739c;
                    } else {
                        j12 = j5;
                    }
                    if (i30 != 0) {
                        i11 = 1;
                    }
                    if (i12 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i15 != 0) {
                        i22 = Integer.MAX_VALUE;
                    } else {
                        i22 = i3;
                    }
                    if (i17 == 0) {
                    }
                    if ((i7 & 131072) != 0) {
                        i16 &= -29360129;
                        b1Var3 = (b1) i0Var2.k(f6185a);
                    } else {
                        b1Var3 = b1Var;
                    }
                    kVar4 = kVar3;
                }
                i0Var2.t();
                i0Var2.j0(-565217106);
                if (j2 != 16) {
                    j13 = j2;
                } else {
                    i0Var2.j0(-565216333);
                    jC = b1Var3.c();
                    if (jC == 16) {
                        jC = ((a0) i0Var2.k(d.f6137a)).f7017a;
                    }
                    i0Var2.s(false);
                    j13 = jC;
                }
                i0Var2.s(false);
                int i33 = i16 << 6;
                boolean z7 = z4;
                t0.b(str2, qVar2, b1.f(b1Var3, j13, j6, null, null, j11, kVar4, 0, j12, 16609104), null, i11, z7, i22, i23, null, i0Var2, (i8 & 126) | ((i16 >> 9) & 7168) | (57344 & i33) | (458752 & i33) | (3670016 & i33) | (i33 & 29360128) | ((i8 << 18) & 1879048192), 256);
                i0Var = i0Var2;
                z3 = z7;
                i19 = i22;
                i20 = i23;
                b1Var2 = b1Var3;
                j8 = j6;
                j9 = j11;
                kVar2 = kVar4;
                j10 = j12;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                kVar2 = kVar;
                z3 = z;
                b1Var2 = b1Var;
                j8 = j6;
                j9 = j7;
                j10 = j5;
                i19 = i3;
                i20 = i4;
            }
            i21 = i11;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.compose.material3.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i5 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i6);
                        l.a(str, qVar, j2, j8, j9, kVar2, j10, i21, z3, i19, i20, b1Var2, (m) obj, iT, iT2, i7);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i16 = i14 | 24576;
        i17 = i7 & MessageValidator.MAX_MESSAGE_LEN;
        if (i17 != 0) {
            i16 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (i0Var2.e(i4)) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i16 |= i18;
        }
        if ((i7 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            i16 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            i16 |= i0Var2.i(null) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) != 0) {
            if ((i7 & 131072) == 0) {
                i25 = 8388608;
            }
            i16 |= i25;
        }
        if ((i8 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (i0Var2.Z(i8 & 1, z2)) {
            i0Var2.e0();
            if ((i5 & 1) != 0) {
                if (i24 != 0) {
                    j6 = o.f8739c;
                }
                if (i26 != 0) {
                    j11 = o.f8739c;
                } else {
                    j11 = j7;
                }
                if (i27 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i29 != 0) {
                    j12 = o.f8739c;
                } else {
                    j12 = j5;
                }
                if (i30 != 0) {
                    i11 = 1;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i22 = Integer.MAX_VALUE;
                } else {
                    i22 = i3;
                }
                if (i17 == 0) {
                }
                if ((i7 & 131072) != 0) {
                    i16 &= -29360129;
                    b1Var3 = (b1) i0Var2.k(f6185a);
                } else {
                    b1Var3 = b1Var;
                }
                kVar4 = kVar3;
            } else {
                if (i24 != 0) {
                    j6 = o.f8739c;
                }
                if (i26 != 0) {
                    j11 = o.f8739c;
                } else {
                    j11 = j7;
                }
                if (i27 != 0) {
                    kVar3 = null;
                } else {
                    kVar3 = kVar;
                }
                if (i29 != 0) {
                    j12 = o.f8739c;
                } else {
                    j12 = j5;
                }
                if (i30 != 0) {
                    i11 = 1;
                }
                if (i12 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i15 != 0) {
                    i22 = Integer.MAX_VALUE;
                } else {
                    i22 = i3;
                }
                if (i17 == 0) {
                }
                if ((i7 & 131072) != 0) {
                    i16 &= -29360129;
                    b1Var3 = (b1) i0Var2.k(f6185a);
                } else {
                    b1Var3 = b1Var;
                }
                kVar4 = kVar3;
            }
            i0Var2.t();
            i0Var2.j0(-565217106);
            if (j2 != 16) {
                j13 = j2;
            } else {
                i0Var2.j0(-565216333);
                jC = b1Var3.c();
                if (jC == 16) {
                    jC = ((a0) i0Var2.k(d.f6137a)).f7017a;
                }
                i0Var2.s(false);
                j13 = jC;
            }
            i0Var2.s(false);
            int i34 = i16 << 6;
            boolean z8 = z4;
            t0.b(str2, qVar2, b1.f(b1Var3, j13, j6, null, null, j11, kVar4, 0, j12, 16609104), null, i11, z8, i22, i23, null, i0Var2, (i8 & 126) | ((i16 >> 9) & 7168) | (57344 & i34) | (458752 & i34) | (3670016 & i34) | (i34 & 29360128) | ((i8 << 18) & 1879048192), 256);
            i0Var = i0Var2;
            z3 = z8;
            i19 = i22;
            i20 = i23;
            b1Var2 = b1Var3;
            j8 = j6;
            j9 = j11;
            kVar2 = kVar4;
            j10 = j12;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            kVar2 = kVar;
            z3 = z;
            b1Var2 = b1Var;
            j8 = j6;
            j9 = j7;
            j10 = j5;
            i19 = i3;
            i20 = i4;
        }
        i21 = i11;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material3.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i6);
                    l.a(str, qVar, j2, j8, j9, kVar2, j10, i21, z3, i19, i20, b1Var2, (m) obj, iT, iT2, i7);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.ui.text.h hVar, final q qVar, final long j2, long j3, long j4, final androidx.compose.ui.text.style.k kVar, long j5, final int i2, boolean z, final int i3, final int i4, final Map map, Function1 function1, final b1 b1Var, m mVar, final int i5) {
        int i6;
        q qVar2;
        androidx.compose.ui.text.style.k kVar2;
        final long j6;
        final long j7;
        final long j8;
        final boolean z2;
        final Function1 function2;
        Function1 function3;
        int i7;
        long j9;
        long j10;
        long j11;
        boolean z3;
        long jC;
        boolean z4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(292247417);
        if ((i5 & 6) == 0) {
            i6 = (i0Var.g(hVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            qVar2 = qVar;
            i6 |= i0Var.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i5 & 384) == 0) {
            i6 |= i0Var.f(j2) ? 256 : 128;
        }
        int i8 = i6 | 115043328;
        if ((805306368 & i5) == 0) {
            kVar2 = kVar;
            i8 |= i0Var.g(kVar2) ? 536870912 : 268435456;
        } else {
            kVar2 = kVar;
        }
        int i9 = (i0Var.e(i2) ? 256 : 128) | 3126 | (i0Var.e(i3) ? 16384 : 8192) | (i0Var.e(i4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(map) ? 1048576 : 524288) | 12582912 | (i0Var.g(b1Var) ? 67108864 : 33554432);
        if (i0Var.Z(i8 & 1, ((306783379 & i8) == 306783378 && (38347923 & i9) == 38347922) ? false : true)) {
            i0Var.e0();
            int i10 = i5 & 1;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i10 == 0 || i0Var.F()) {
                long j12 = o.f8739c;
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new androidx.compose.foundation.lazy.grid.o(24);
                    i0Var.t0(objU);
                }
                function3 = (Function1) objU;
                i7 = i9;
                j9 = j12;
                j10 = j9;
                j11 = j10;
                z3 = true;
            } else {
                i0Var.c0();
                j9 = j3;
                j10 = j4;
                j11 = j5;
                z3 = z;
                i7 = i9;
                function3 = function1;
            }
            i0Var.t();
            i0Var.j0(1676919644);
            if (j2 != 16) {
                jC = j2;
                i8 = i8;
                z4 = false;
            } else {
                i0Var.j0(1676920417);
                jC = b1Var.c();
                if (jC == 16) {
                    jC = ((a0) i0Var.k(d.f6137a)).f7017a;
                }
                z4 = false;
                i0Var.s(false);
            }
            i0Var.s(z4);
            long j13 = ((a) i0Var.k(b.f6135a)).f6123a;
            boolean zF = i0Var.f(j13);
            int i11 = i7;
            Object objU2 = i0Var.U();
            if (zF || objU2 == w0Var) {
                objU2 = new y0(new s0(j13, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61438), null, null, null);
                i0Var.t0(objU2);
            }
            y0 y0Var = (y0) objU2;
            boolean zG = ((i8 & 14) == 4) | i0Var.g(y0Var);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                n5 n5Var = new n5(y0Var, 1);
                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d(hVar);
                dVar.d(n5Var);
                objU3 = dVar.j();
                i0Var.t0(objU3);
            }
            int i12 = i11 << 6;
            t0.a((androidx.compose.ui.text.h) objU3, qVar2, b1.f(b1Var, jC, j9, null, null, j10, kVar2, 0, j11, 16609104), function3, i2, z3, i3, i4, map, null, i0Var, (i8 & 112) | 3072 | (57344 & i12) | 196608 | (3670016 & i12) | (29360128 & i12) | (i12 & 234881024), (i8 >> 9) & 14, 512);
            function2 = function3;
            z2 = z3;
            j6 = j9;
            j7 = j10;
            j8 = j11;
        } else {
            i0Var.c0();
            j6 = j3;
            j7 = j4;
            j8 = j5;
            z2 = z;
            function2 = function1;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material3.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i5 | 1);
                    l.b(hVar, qVar, j2, j6, j7, kVar, j8, i2, z2, i3, i4, map, function2, b1Var, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
