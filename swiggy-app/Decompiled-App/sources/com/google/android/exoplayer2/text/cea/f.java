package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19038g = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f19039h = new x();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19040i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e[] f19042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f19043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f19044m;
    public List n;
    public x o;
    public int p;

    public f(int i2, List list) {
        this.f19041j = i2 == -1 ? 1 : i2;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b = ((byte[]) list.get(0))[0];
        }
        this.f19042k = new e[8];
        int i3 = 0;
        while (true) {
            e[] eVarArr = this.f19042k;
            if (i3 >= 8) {
                this.f19043l = eVarArr[0];
                return;
            } else {
                eVarArr[i3] = new e();
                i3++;
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.h
    public final i e() {
        List list = this.f19044m;
        this.n = list;
        list.getClass();
        return new i(list, 0);
    }

    @Override // com.google.android.exoplayer2.text.cea.h
    public final void f(g gVar) {
        ByteBuffer byteBuffer = gVar.f17156d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        com.bumptech.glide.util.a aVar = this.f19038g;
        aVar.y(iLimit, bArrArray);
        while (aVar.a() >= 3) {
            int iQ = aVar.q();
            int i2 = iQ & 3;
            boolean z = (iQ & 4) == 4;
            byte bQ = (byte) aVar.q();
            byte bQ2 = (byte) aVar.q();
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        i();
                        int i3 = (bQ & 192) >> 6;
                        int i4 = this.f19040i;
                        if (i4 != -1 && i3 != (i4 + 1) % 4) {
                            k();
                            int i5 = this.f19040i;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i5);
                            sb.append(" current=");
                            sb.append(i3);
                            LogInstrumentation.w("Cea708Decoder", sb.toString());
                        }
                        this.f19040i = i3;
                        int i6 = bQ & 63;
                        if (i6 == 0) {
                            i6 = 64;
                        }
                        x xVar = new x(i3, i6);
                        this.o = xVar;
                        byte[] bArr = xVar.f17811d;
                        xVar.f17812e = 1;
                        bArr[0] = bQ2;
                    } else {
                        com.google.android.exoplayer2.util.c.e(i2 == 2);
                        x xVar2 = this.o;
                        if (xVar2 == null) {
                            LogInstrumentation.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = xVar2.f17811d;
                            int i7 = xVar2.f17812e;
                            int i8 = i7 + 1;
                            xVar2.f17812e = i8;
                            bArr2[i7] = bQ;
                            xVar2.f17812e = i7 + 2;
                            bArr2[i8] = bQ2;
                        }
                    }
                    x xVar3 = this.o;
                    if (xVar3.f17812e == (xVar3.f17810c * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.h, com.google.android.exoplayer2.decoder.c
    public final void flush() {
        super.flush();
        this.f19044m = null;
        this.n = null;
        this.p = 0;
        this.f19043l = this.f19042k[0];
        k();
        this.o = null;
    }

    @Override // com.google.android.exoplayer2.text.cea.h
    public final boolean h() {
        return this.f19044m != this.n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void i() {
        int i2;
        boolean z;
        char c2;
        char c3;
        x xVar = this.o;
        if (xVar == null) {
            return;
        }
        int i3 = xVar.f17812e;
        int i4 = 2;
        int i5 = (xVar.f17810c * 2) - 1;
        if (i3 != i5) {
            int i6 = xVar.b;
            StringBuilder sb = new StringBuilder(115);
            sb.append("DtvCcPacket ended prematurely; size is ");
            sb.append(i5);
            sb.append(", but current index is ");
            sb.append(i3);
            sb.append(" (sequence number ");
            sb.append(i6);
            sb.append(");");
            LogInstrumentation.d("Cea708Decoder", sb.toString());
        }
        x xVar2 = this.o;
        byte[] bArr = xVar2.f17811d;
        int i7 = xVar2.f17812e;
        x xVar3 = this.f19039h;
        xVar3.n(i7, bArr);
        int i8 = 3;
        int i9 = xVar3.i(3);
        int i10 = xVar3.i(5);
        if (i9 == 7) {
            xVar3.r(2);
            i9 = xVar3.i(6);
            if (i9 < 7) {
                a1.s(44, i9, "Invalid extended service number: ", "Cea708Decoder");
            }
        }
        if (i10 == 0) {
            if (i9 != 0) {
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("serviceNumber is non-zero (");
                sb2.append(i9);
                sb2.append(") when blockSize is 0");
                LogInstrumentation.w("Cea708Decoder", sb2.toString());
            }
        } else if (i9 == this.f19041j) {
            int i11 = 8;
            int iG = (i10 * 8) + xVar3.g();
            boolean z2 = false;
            while (xVar3.b() > 0 && xVar3.g() < iG) {
                int i12 = xVar3.i(i11);
                if (i12 != 16) {
                    if (i12 <= 31) {
                        if (i12 != 0) {
                            if (i12 == i8) {
                                this.f19044m = j();
                            } else if (i12 != i11) {
                                switch (i12) {
                                    case 12:
                                        k();
                                        break;
                                    case 13:
                                        this.f19043l.a('\n');
                                        break;
                                    case 14:
                                        break;
                                    default:
                                        if (i12 >= 17 && i12 <= 23) {
                                            a1.s(55, i12, "Currently unsupported COMMAND_EXT1 Command: ", "Cea708Decoder");
                                            xVar3.r(i11);
                                        } else if (i12 < 24 || i12 > 31) {
                                            a1.s(31, i12, "Invalid C0 command: ", "Cea708Decoder");
                                        } else {
                                            a1.s(54, i12, "Currently unsupported COMMAND_P16 Command: ", "Cea708Decoder");
                                            xVar3.r(16);
                                        }
                                        break;
                                }
                            } else {
                                SpannableStringBuilder spannableStringBuilder = this.f19043l.b;
                                int length = spannableStringBuilder.length();
                                if (length > 0) {
                                    spannableStringBuilder.delete(length - 1, length);
                                }
                            }
                        }
                        c3 = ',';
                        z = true;
                    } else if (i12 <= 127) {
                        e eVar = this.f19043l;
                        if (i12 == 127) {
                            eVar.a((char) 9835);
                        } else {
                            eVar.a((char) (i12 & 255));
                        }
                        c3 = ',';
                        z = true;
                        z2 = true;
                    } else {
                        if (i12 <= 159) {
                            e[] eVarArr = this.f19042k;
                            switch (i12) {
                                case 128:
                                case 129:
                                case 130:
                                case 131:
                                case 132:
                                case 133:
                                case 134:
                                case 135:
                                    i2 = i8;
                                    iG = iG;
                                    z = true;
                                    int i13 = i12 - 128;
                                    if (this.p != i13) {
                                        this.p = i13;
                                        this.f19043l = eVarArr[i13];
                                    }
                                    break;
                                case 136:
                                    i2 = i8;
                                    iG = iG;
                                    z = true;
                                    int i14 = 1;
                                    for (int i15 = i11; i14 <= i15; i15 = 8) {
                                        if (xVar3.h()) {
                                            e eVar2 = eVarArr[8 - i14];
                                            eVar2.f19026a.clear();
                                            eVar2.b.clear();
                                            eVar2.p = -1;
                                            eVar2.q = -1;
                                            eVar2.r = -1;
                                            eVar2.t = -1;
                                            eVar2.v = 0;
                                        }
                                        i14++;
                                    }
                                    break;
                                case 137:
                                    i2 = i8;
                                    iG = iG;
                                    int i16 = 1;
                                    for (int i17 = i11; i16 <= i17; i17 = 8) {
                                        if (xVar3.h()) {
                                            eVarArr[8 - i16].f19028d = true;
                                        }
                                        i16++;
                                    }
                                    z = true;
                                    break;
                                case 138:
                                    i2 = i8;
                                    iG = iG;
                                    int i18 = 1;
                                    for (int i19 = i11; i18 <= i19; i19 = 8) {
                                        if (xVar3.h()) {
                                            eVarArr[8 - i18].f19028d = false;
                                        }
                                        i18++;
                                    }
                                    z = true;
                                    break;
                                case 139:
                                    i2 = i8;
                                    iG = iG;
                                    int i20 = 1;
                                    for (int i21 = i11; i20 <= i21; i21 = 8) {
                                        if (xVar3.h()) {
                                            e eVar3 = eVarArr[8 - i20];
                                            eVar3.f19028d = !eVar3.f19028d;
                                        }
                                        i20++;
                                    }
                                    z = true;
                                    break;
                                case 140:
                                    i2 = i8;
                                    iG = iG;
                                    int i22 = 1;
                                    for (int i23 = i11; i22 <= i23; i23 = 8) {
                                        if (xVar3.h()) {
                                            eVarArr[8 - i22].d();
                                        }
                                        i22++;
                                    }
                                    z = true;
                                    break;
                                case 141:
                                    i2 = i8;
                                    iG = iG;
                                    xVar3.r(i11);
                                    z = true;
                                    break;
                                case 142:
                                    i2 = i8;
                                    iG = iG;
                                    z = true;
                                    break;
                                case 143:
                                    i2 = i8;
                                    iG = iG;
                                    k();
                                    z = true;
                                    break;
                                case 144:
                                    int i24 = i4;
                                    iG = iG;
                                    if (this.f19043l.f19027c) {
                                        xVar3.i(4);
                                        xVar3.i(i24);
                                        xVar3.i(i24);
                                        boolean zH = xVar3.h();
                                        boolean zH2 = xVar3.h();
                                        i2 = 3;
                                        xVar3.i(3);
                                        xVar3.i(3);
                                        this.f19043l.e(zH, zH2);
                                    } else {
                                        xVar3.r(16);
                                        i2 = 3;
                                    }
                                    z = true;
                                    break;
                                case 145:
                                    iG = iG;
                                    if (this.f19043l.f19027c) {
                                        int iC = e.c(xVar3.i(2), xVar3.i(2), xVar3.i(2), xVar3.i(2));
                                        int iC2 = e.c(xVar3.i(2), xVar3.i(2), xVar3.i(2), xVar3.i(2));
                                        xVar3.r(2);
                                        e.c(xVar3.i(2), xVar3.i(2), xVar3.i(2), 0);
                                        this.f19043l.f(iC, iC2);
                                    } else {
                                        xVar3.r(24);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 146:
                                    iG = iG;
                                    if (this.f19043l.f19027c) {
                                        xVar3.r(4);
                                        int i25 = xVar3.i(4);
                                        xVar3.r(2);
                                        xVar3.i(6);
                                        e eVar4 = this.f19043l;
                                        if (eVar4.v != i25) {
                                            eVar4.a('\n');
                                        }
                                        eVar4.v = i25;
                                    } else {
                                        xVar3.r(16);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 147:
                                case 148:
                                case 149:
                                case 150:
                                default:
                                    a1.s(31, i12, "Invalid C1 command: ", "Cea708Decoder");
                                    i2 = i8;
                                    iG = iG;
                                    z = true;
                                    break;
                                case 151:
                                    iG = iG;
                                    if (this.f19043l.f19027c) {
                                        int iC3 = e.c(xVar3.i(2), xVar3.i(2), xVar3.i(2), xVar3.i(2));
                                        xVar3.i(2);
                                        e.c(xVar3.i(2), xVar3.i(2), xVar3.i(2), 0);
                                        xVar3.h();
                                        xVar3.h();
                                        xVar3.i(2);
                                        xVar3.i(2);
                                        int i26 = xVar3.i(2);
                                        xVar3.r(8);
                                        e eVar5 = this.f19043l;
                                        eVar5.o = iC3;
                                        eVar5.f19036l = i26;
                                    } else {
                                        xVar3.r(32);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 152:
                                case 153:
                                case 154:
                                case 155:
                                case 156:
                                case 157:
                                case 158:
                                case 159:
                                    int i27 = i12 - 152;
                                    e eVar6 = eVarArr[i27];
                                    xVar3.r(i4);
                                    boolean zH3 = xVar3.h();
                                    boolean zH4 = xVar3.h();
                                    xVar3.h();
                                    int i28 = xVar3.i(i8);
                                    boolean zH5 = xVar3.h();
                                    int i29 = xVar3.i(7);
                                    int i30 = xVar3.i(i11);
                                    int i31 = xVar3.i(4);
                                    int i32 = xVar3.i(4);
                                    xVar3.r(i4);
                                    xVar3.i(6);
                                    xVar3.r(i4);
                                    int i33 = xVar3.i(3);
                                    iG = iG;
                                    int i34 = xVar3.i(3);
                                    ArrayList arrayList = eVar6.f19026a;
                                    eVar6.f19027c = true;
                                    eVar6.f19028d = zH3;
                                    eVar6.f19035k = zH4;
                                    eVar6.f19029e = i28;
                                    eVar6.f19030f = zH5;
                                    eVar6.f19031g = i29;
                                    eVar6.f19032h = i30;
                                    eVar6.f19033i = i31;
                                    int i35 = i32 + 1;
                                    if (eVar6.f19034j != i35) {
                                        eVar6.f19034j = i35;
                                        while (true) {
                                            if ((zH4 && arrayList.size() >= eVar6.f19034j) || arrayList.size() >= 15) {
                                                arrayList.remove(0);
                                            }
                                        }
                                    }
                                    if (i33 != 0 && eVar6.f19037m != i33) {
                                        eVar6.f19037m = i33;
                                        int i36 = i33 - 1;
                                        int i37 = e.C[i36];
                                        boolean z3 = e.B[i36];
                                        int i38 = e.z[i36];
                                        int i39 = e.A[i36];
                                        int i40 = e.y[i36];
                                        eVar6.o = i37;
                                        eVar6.f19036l = i40;
                                    }
                                    if (i34 != 0 && eVar6.n != i34) {
                                        eVar6.n = i34;
                                        int i41 = i34 - 1;
                                        int i42 = e.E[i41];
                                        int i43 = e.D[i41];
                                        eVar6.e(false, false);
                                        eVar6.f(e.w, e.F[i41]);
                                    }
                                    if (this.p != i27) {
                                        this.p = i27;
                                        this.f19043l = eVarArr[i27];
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                            }
                        } else {
                            i2 = i8;
                            iG = iG;
                            z = true;
                            if (i12 <= 255) {
                                this.f19043l.a((char) (i12 & 255));
                            } else {
                                a1.s(33, i12, "Invalid base command: ", "Cea708Decoder");
                            }
                            c3 = ',';
                            i4 = 2;
                            c2 = 7;
                            i11 = 8;
                        }
                        z2 = z;
                        c3 = ',';
                        i4 = 2;
                        c2 = 7;
                        i11 = 8;
                    }
                    c2 = 7;
                    i2 = i8;
                } else {
                    i2 = i8;
                    iG = iG;
                    int i44 = i11;
                    z = true;
                    int i45 = xVar3.i(i44);
                    if (i45 <= 31) {
                        c2 = 7;
                        if (i45 > 7) {
                            if (i45 <= 15) {
                                xVar3.r(i44);
                            } else if (i45 <= 23) {
                                xVar3.r(16);
                            } else if (i45 <= 31) {
                                xVar3.r(24);
                            }
                        }
                        c3 = ',';
                    } else {
                        c2 = 7;
                        if (i45 <= 127) {
                            if (i45 == 32) {
                                c3 = ',';
                                this.f19043l.a(SafeJsonPrimitive.NULL_CHAR);
                            } else if (i45 == 33) {
                                c3 = ',';
                                this.f19043l.a((char) 160);
                            } else if (i45 == 37) {
                                c3 = ',';
                                this.f19043l.a((char) 8230);
                            } else if (i45 != 42) {
                                c3 = ',';
                                if (i45 == 44) {
                                    this.f19043l.a((char) 338);
                                } else if (i45 == 63) {
                                    this.f19043l.a((char) 376);
                                } else if (i45 == 57) {
                                    this.f19043l.a((char) 8482);
                                } else if (i45 == 58) {
                                    this.f19043l.a((char) 353);
                                } else if (i45 == 60) {
                                    this.f19043l.a((char) 339);
                                } else if (i45 != 61) {
                                    switch (i45) {
                                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                                            this.f19043l.a((char) 9608);
                                            break;
                                        case 49:
                                            this.f19043l.a((char) 8216);
                                            break;
                                        case 50:
                                            this.f19043l.a((char) 8217);
                                            break;
                                        case 51:
                                            this.f19043l.a((char) 8220);
                                            break;
                                        case 52:
                                            this.f19043l.a((char) 8221);
                                            break;
                                        case 53:
                                            this.f19043l.a((char) 8226);
                                            break;
                                        default:
                                            switch (i45) {
                                                case 118:
                                                    this.f19043l.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.f19043l.a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f19043l.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f19043l.a((char) 8542);
                                                    break;
                                                case ModuleDescriptor.MODULE_VERSION /* 122 */:
                                                    this.f19043l.a((char) 9474);
                                                    break;
                                                case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                                                    this.f19043l.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f19043l.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f19043l.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f19043l.a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f19043l.a((char) 9484);
                                                    break;
                                                default:
                                                    a1.s(33, i45, "Invalid G2 character: ", "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.f19043l.a((char) 8480);
                                }
                            } else {
                                c3 = ',';
                                this.f19043l.a((char) 352);
                            }
                            z2 = true;
                        } else {
                            c3 = ',';
                            if (i45 > 159) {
                                i4 = 2;
                                i11 = 8;
                                if (i45 <= 255) {
                                    if (i45 == 160) {
                                        this.f19043l.a((char) 13252);
                                    } else {
                                        a1.s(33, i45, "Invalid G3 character: ", "Cea708Decoder");
                                        this.f19043l.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    a1.s(37, i45, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (i45 <= 135) {
                                xVar3.r(32);
                            } else if (i45 <= 143) {
                                xVar3.r(40);
                            } else if (i45 <= 159) {
                                i4 = 2;
                                xVar3.r(2);
                                i11 = 8;
                                xVar3.r(xVar3.i(6) * 8);
                            }
                        }
                    }
                    i4 = 2;
                    i11 = 8;
                }
                i8 = i2;
                i4 = i4;
                i11 = i11;
                iG = iG;
            }
            if (z2) {
                this.f19044m = j();
            }
        }
        this.o = null;
    }

    public final List j() {
        Layout.Alignment alignment;
        float f2;
        float f3;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            e[] eVarArr = this.f19042k;
            e eVar = eVarArr[i2];
            if (eVar.f19027c && (!eVar.f19026a.isEmpty() || eVar.b.length() != 0)) {
                e eVar2 = eVarArr[i2];
                if (eVar2.f19028d) {
                    ArrayList arrayList2 = eVar2.f19026a;
                    d dVar = null;
                    if (eVar2.f19027c && (!arrayList2.isEmpty() || eVar2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i3));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) eVar2.b());
                        int i4 = eVar2.f19036l;
                        if (i4 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i4 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i4 != 2) {
                            if (i4 != 3) {
                                com.google.gson.internal.c.t(a1.i(43, i4, "Unexpected justification value: "));
                                return null;
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        boolean z = eVar2.f19030f;
                        int i5 = eVar2.f19032h;
                        int i6 = eVar2.f19031g;
                        if (z) {
                            f2 = i5 / 99.0f;
                            f3 = i6 / 99.0f;
                        } else {
                            f2 = i5 / 209.0f;
                            f3 = i6 / 74.0f;
                        }
                        float f4 = (f2 * 0.9f) + 0.05f;
                        float f5 = (f3 * 0.9f) + 0.05f;
                        int i7 = eVar2.f19033i;
                        int i8 = i7 / 3;
                        int i9 = i8 == 0 ? 0 : i8 == 1 ? 1 : 2;
                        int i10 = i7 % 3;
                        int i11 = i10 == 0 ? 0 : i10 == 1 ? 1 : 2;
                        int i12 = eVar2.o;
                        dVar = new d(spannableStringBuilder, alignment2, f5, i9, f4, i11, i12 != e.x, i12, eVar2.f19029e);
                    }
                    if (dVar != null) {
                        arrayList.add(dVar);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, d.f19024c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            arrayList3.add(((d) arrayList.get(i13)).f19025a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void k() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.f19042k[i2].d();
        }
    }
}
