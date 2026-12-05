package com.google.android.exoplayer2.text.cea;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f19020j;
    public List n;
    public List o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public byte t;
    public byte u;
    public boolean w;
    public long x;
    public static final int[] y = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] z = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, AnalyticsEvent.EVENT_TYPE_LIMIT, 97, 98, 99, 100, 101, 102, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 109, 110, 111, 112, 113, Ed448PrivateKeyParameters.SIGNATURE_SIZE, 115, 116, 117, 118, 119, 120, 121, ModuleDescriptor.MODULE_VERSION, 231, 247, 209, 241, 9632};
    public static final int[] C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] D = {193, MlKitException.CODE_SCANNER_CANCELLED, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 235, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] E = {195, 227, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 236, 210, 242, 213, 245, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f19017g = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f19022l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f19023m = new b(0, 4);
    public int v = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f19021k = 16000000;

    public c(String str, int i2) {
        this.f19018h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i2 == 1) {
            this.f19020j = 0;
            this.f19019i = 0;
        } else if (i2 == 2) {
            this.f19020j = 1;
            this.f19019i = 0;
        } else if (i2 == 3) {
            this.f19020j = 0;
            this.f19019i = 1;
        } else if (i2 != 4) {
            LogInstrumentation.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f19020j = 0;
            this.f19019i = 0;
        } else {
            this.f19020j = 1;
            this.f19019i = 1;
        }
        k(0);
        j();
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.text.cea.h
    public final i e() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new i(list, 0);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:134:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01db  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0208 A[LOOP:1: B:146:0x0202->B:148:0x0208, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x020c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0214  */
    /* JADX WARN: Code duplicated, block: B:153:0x0219  */
    /* JADX WARN: Code duplicated, block: B:154:0x0220  */
    /* JADX WARN: Code duplicated, block: B:155:0x022b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0236  */
    /* JADX WARN: Code duplicated, block: B:157:0x0241  */
    /* JADX WARN: Code duplicated, block: B:158:0x0246  */
    /* JADX WARN: Code duplicated, block: B:159:0x024b  */
    /* JADX WARN: Code duplicated, block: B:161:0x025c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    @Override // com.google.android.exoplayer2.text.cea.h
    public final void f(g gVar) {
        boolean z2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = gVar.f17156d;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        com.bumptech.glide.util.a aVar = this.f19017g;
        aVar.y(iLimit, bArrArray);
        boolean z3 = false;
        while (true) {
            int iA = aVar.a();
            int i6 = this.f19018h;
            if (iA < i6) {
                if (z3) {
                    int i7 = this.p;
                    if (i7 == 1 || i7 == 3) {
                        this.n = i();
                        this.x = this.f19049e;
                        return;
                    }
                    return;
                }
                return;
            }
            byte bQ = i6 == 2 ? (byte) -4 : (byte) aVar.q();
            int iQ = aVar.q();
            int iQ2 = aVar.q();
            if ((bQ & 2) == 0 && (bQ & 1) == this.f19019i) {
                byte b = (byte) (iQ & 127);
                byte b2 = (byte) (iQ2 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.r;
                    if ((bQ & 4) == 4) {
                        boolean[] zArr = F;
                        if (zArr[iQ] && zArr[iQ2]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.r = z2;
                    if (!z2 || (b & 240) != 16) {
                        this.s = false;
                        if (!z2) {
                            if (1 > b && b <= 15) {
                                this.w = false;
                            } else if ((b & 247) == 20) {
                                if (b2 == 32 && b2 != 47) {
                                    switch (b2) {
                                        default:
                                            switch (b2) {
                                                case 42:
                                                case 43:
                                                    this.w = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.w = true;
                                            break;
                                    }
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.v = (b >> 3) & 1;
                                }
                                if (this.v != this.f19020j) {
                                    if (i2 == 0) {
                                        i3 = b & 247;
                                        if (i3 == 17 || (b2 & 240) != 48) {
                                            i4 = b & 246;
                                            if (i4 != 18 && (b2 & 224) == 32) {
                                                this.f19023m.b();
                                                this.f19023m.a((char) ((b & 1) == 0 ? D[b2 & 31] : E[b2 & 31]));
                                            } else if (i3 != 17 && (b2 & 240) == 32) {
                                                this.f19023m.a(SafeJsonPrimitive.NULL_CHAR);
                                                boolean z5 = (b2 & 1) == 1;
                                                b bVar = this.f19023m;
                                                bVar.f19010a.add(new a((b2 >> 1) & 7, z5, bVar.f19011c.length()));
                                            } else if ((b & 240) != 16 && (b2 & 192) == 64) {
                                                int i8 = y[b & 7];
                                                if ((b2 & 32) != 0) {
                                                    i8++;
                                                }
                                                b bVar2 = this.f19023m;
                                                if (i8 != bVar2.f19012d) {
                                                    if (this.p != 1 && !bVar2.e()) {
                                                        b bVar3 = new b(this.p, this.q);
                                                        this.f19023m = bVar3;
                                                        this.f19022l.add(bVar3);
                                                    }
                                                    this.f19023m.f19012d = i8;
                                                }
                                                boolean z6 = (b2 & 16) == 16;
                                                boolean z7 = (b2 & 1) == 1;
                                                int i9 = (b2 >> 1) & 7;
                                                b bVar4 = this.f19023m;
                                                bVar4.f19010a.add(new a(z6 ? 8 : i9, z7, bVar4.f19011c.length()));
                                                if (z6) {
                                                    this.f19023m.f19013e = z[i9];
                                                }
                                            } else if (i3 != 23 && b2 >= 33 && b2 <= 35) {
                                                this.f19023m.f19014f = b2 - 32;
                                            } else if (i4 == 20 && (b2 & 240) == 32) {
                                                if (b2 == 32) {
                                                    k(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            k(1);
                                                            this.q = 2;
                                                            this.f19023m.f19016h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.q = 3;
                                                            this.f19023m.f19016h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.q = 4;
                                                            this.f19023m.f19016h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1 || i5 == 3) {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1 && !this.f19023m.e()) {
                                                                                b bVar5 = this.f19023m;
                                                                                arrayList = bVar5.b;
                                                                                arrayList.add(bVar5.d());
                                                                                bVar5.f19011c.setLength(0);
                                                                                bVar5.f19010a.clear();
                                                                                iMin = Math.min(bVar5.f19016h, bVar5.f19012d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f19023m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        } else {
                                            this.f19023m.a((char) C[b2 & 15]);
                                        }
                                    } else {
                                        b bVar6 = this.f19023m;
                                        iArr = B;
                                        bVar6.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.f19023m.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            j();
                            z3 = true;
                        }
                    } else if (this.s && this.t == b && this.u == b2) {
                        this.s = false;
                    } else {
                        this.s = true;
                        this.t = b;
                        this.u = b2;
                        if (!z2) {
                            if (1 > b) {
                                if ((b & 247) == 20) {
                                    if (b2 == 32) {
                                        this.w = true;
                                    } else {
                                        this.w = true;
                                    }
                                }
                            } else if ((b & 247) == 20) {
                                if (b2 == 32) {
                                    this.w = true;
                                } else {
                                    this.w = true;
                                }
                            }
                            if (this.w) {
                                i2 = b & 224;
                                if (i2 == 0) {
                                    this.v = (b >> 3) & 1;
                                }
                                if (this.v != this.f19020j) {
                                    if (i2 == 0) {
                                        i3 = b & 247;
                                        if (i3 == 17) {
                                            i4 = b & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b2 == 32) {
                                                                    k(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            k(1);
                                                                            this.q = 2;
                                                                            this.f19023m.f19016h = 2;
                                                                            break;
                                                                        case 38:
                                                                            k(1);
                                                                            this.q = 3;
                                                                            this.f19023m.f19016h = 3;
                                                                            break;
                                                                        case 39:
                                                                            k(1);
                                                                            this.q = 4;
                                                                            this.f19023m.f19016h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.p;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                j();
                                                                                            } else {
                                                                                                j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                b bVar7 = this.f19023m;
                                                                                                arrayList = bVar7.b;
                                                                                                arrayList.add(bVar7.d());
                                                                                                bVar7.f19011c.setLength(0);
                                                                                                bVar7.f19010a.clear();
                                                                                                iMin = Math.min(bVar7.f19016h, bVar7.f19012d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.n = i();
                                                                                            j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f19023m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    k(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar8 = this.f19023m;
                                                                                            arrayList = bVar8.b;
                                                                                            arrayList.add(bVar8.d());
                                                                                            bVar8.f19011c.setLength(0);
                                                                                            bVar8.f19010a.clear();
                                                                                            iMin = Math.min(bVar8.f19016h, bVar8.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar9 = this.f19023m;
                                                                                            arrayList = bVar9.b;
                                                                                            arrayList.add(bVar9.d());
                                                                                            bVar9.f19011c.setLength(0);
                                                                                            bVar9.f19010a.clear();
                                                                                            iMin = Math.min(bVar9.f19016h, bVar9.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar10 = this.f19023m;
                                                                                        arrayList = bVar10.b;
                                                                                        arrayList.add(bVar10.d());
                                                                                        bVar10.f19011c.setLength(0);
                                                                                        bVar10.f19010a.clear();
                                                                                        iMin = Math.min(bVar10.f19016h, bVar10.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar11 = this.f19023m;
                                                                                            arrayList = bVar11.b;
                                                                                            arrayList.add(bVar11.d());
                                                                                            bVar11.f19011c.setLength(0);
                                                                                            bVar11.f19010a.clear();
                                                                                            iMin = Math.min(bVar11.f19016h, bVar11.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar12 = this.f19023m;
                                                                                        arrayList = bVar12.b;
                                                                                        arrayList.add(bVar12.d());
                                                                                        bVar12.f19011c.setLength(0);
                                                                                        bVar12.f19010a.clear();
                                                                                        iMin = Math.min(bVar12.f19016h, bVar12.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar13 = this.f19023m;
                                                                                        arrayList = bVar13.b;
                                                                                        arrayList.add(bVar13.d());
                                                                                        bVar13.f19011c.setLength(0);
                                                                                        bVar13.f19010a.clear();
                                                                                        iMin = Math.min(bVar13.f19016h, bVar13.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar14 = this.f19023m;
                                                                                    arrayList = bVar14.b;
                                                                                    arrayList.add(bVar14.d());
                                                                                    bVar14.f19011c.setLength(0);
                                                                                    bVar14.f19010a.clear();
                                                                                    iMin = Math.min(bVar14.f19016h, bVar14.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar15 = this.f19023m;
                                                                                            arrayList = bVar15.b;
                                                                                            arrayList.add(bVar15.d());
                                                                                            bVar15.f19011c.setLength(0);
                                                                                            bVar15.f19010a.clear();
                                                                                            iMin = Math.min(bVar15.f19016h, bVar15.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar16 = this.f19023m;
                                                                                        arrayList = bVar16.b;
                                                                                        arrayList.add(bVar16.d());
                                                                                        bVar16.f19011c.setLength(0);
                                                                                        bVar16.f19010a.clear();
                                                                                        iMin = Math.min(bVar16.f19016h, bVar16.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar17 = this.f19023m;
                                                                                        arrayList = bVar17.b;
                                                                                        arrayList.add(bVar17.d());
                                                                                        bVar17.f19011c.setLength(0);
                                                                                        bVar17.f19010a.clear();
                                                                                        iMin = Math.min(bVar17.f19016h, bVar17.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar18 = this.f19023m;
                                                                                    arrayList = bVar18.b;
                                                                                    arrayList.add(bVar18.d());
                                                                                    bVar18.f19011c.setLength(0);
                                                                                    bVar18.f19010a.clear();
                                                                                    iMin = Math.min(bVar18.f19016h, bVar18.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar19 = this.f19023m;
                                                                                        arrayList = bVar19.b;
                                                                                        arrayList.add(bVar19.d());
                                                                                        bVar19.f19011c.setLength(0);
                                                                                        bVar19.f19010a.clear();
                                                                                        iMin = Math.min(bVar19.f19016h, bVar19.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar110 = this.f19023m;
                                                                                    arrayList = bVar110.b;
                                                                                    arrayList.add(bVar110.d());
                                                                                    bVar110.f19011c.setLength(0);
                                                                                    bVar110.f19010a.clear();
                                                                                    iMin = Math.min(bVar110.f19016h, bVar110.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar111 = this.f19023m;
                                                                                    arrayList = bVar111.b;
                                                                                    arrayList.add(bVar111.d());
                                                                                    bVar111.f19011c.setLength(0);
                                                                                    bVar111.f19010a.clear();
                                                                                    iMin = Math.min(bVar111.f19016h, bVar111.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    k(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            k(1);
                                                            this.q = 2;
                                                            this.f19023m.f19016h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.q = 3;
                                                            this.f19023m.f19016h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.q = 4;
                                                            this.f19023m.f19016h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                j();
                                                                            } else {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                b bVar112 = this.f19023m;
                                                                                arrayList = bVar112.b;
                                                                                arrayList.add(bVar112.d());
                                                                                bVar112.f19011c.setLength(0);
                                                                                bVar112.f19010a.clear();
                                                                                iMin = Math.min(bVar112.f19016h, bVar112.f19012d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f19023m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        } else {
                                            i4 = b & 246;
                                            if (i4 != 18) {
                                                if (i3 != 17) {
                                                    if ((b & 240) != 16) {
                                                        if (i3 != 23) {
                                                            if (i4 == 20) {
                                                                if (b2 == 32) {
                                                                    k(2);
                                                                } else if (b2 != 41) {
                                                                    switch (b2) {
                                                                        case 37:
                                                                            k(1);
                                                                            this.q = 2;
                                                                            this.f19023m.f19016h = 2;
                                                                            break;
                                                                        case 38:
                                                                            k(1);
                                                                            this.q = 3;
                                                                            this.f19023m.f19016h = 3;
                                                                            break;
                                                                        case 39:
                                                                            k(1);
                                                                            this.q = 4;
                                                                            this.f19023m.f19016h = 4;
                                                                            break;
                                                                        default:
                                                                            i5 = this.p;
                                                                            if (i5 != 0) {
                                                                                if (b2 != 33) {
                                                                                    switch (b2) {
                                                                                        case 44:
                                                                                            this.n = Collections.EMPTY_LIST;
                                                                                            if (i5 != 1) {
                                                                                                j();
                                                                                            } else {
                                                                                                j();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i5 == 1) {
                                                                                                b bVar113 = this.f19023m;
                                                                                                arrayList = bVar113.b;
                                                                                                arrayList.add(bVar113.d());
                                                                                                bVar113.f19011c.setLength(0);
                                                                                                bVar113.f19010a.clear();
                                                                                                iMin = Math.min(bVar113.f19016h, bVar113.f19012d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            j();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.n = i();
                                                                                            j();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f19023m.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    k(3);
                                                                }
                                                            }
                                                        } else if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar114 = this.f19023m;
                                                                                            arrayList = bVar114.b;
                                                                                            arrayList.add(bVar114.d());
                                                                                            bVar114.f19011c.setLength(0);
                                                                                            bVar114.f19010a.clear();
                                                                                            iMin = Math.min(bVar114.f19016h, bVar114.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar115 = this.f19023m;
                                                                                            arrayList = bVar115.b;
                                                                                            arrayList.add(bVar115.d());
                                                                                            bVar115.f19011c.setLength(0);
                                                                                            bVar115.f19010a.clear();
                                                                                            iMin = Math.min(bVar115.f19016h, bVar115.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar116 = this.f19023m;
                                                                                        arrayList = bVar116.b;
                                                                                        arrayList.add(bVar116.d());
                                                                                        bVar116.f19011c.setLength(0);
                                                                                        bVar116.f19010a.clear();
                                                                                        iMin = Math.min(bVar116.f19016h, bVar116.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar117 = this.f19023m;
                                                                                            arrayList = bVar117.b;
                                                                                            arrayList.add(bVar117.d());
                                                                                            bVar117.f19011c.setLength(0);
                                                                                            bVar117.f19010a.clear();
                                                                                            iMin = Math.min(bVar117.f19016h, bVar117.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar118 = this.f19023m;
                                                                                        arrayList = bVar118.b;
                                                                                        arrayList.add(bVar118.d());
                                                                                        bVar118.f19011c.setLength(0);
                                                                                        bVar118.f19010a.clear();
                                                                                        iMin = Math.min(bVar118.f19016h, bVar118.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar119 = this.f19023m;
                                                                                        arrayList = bVar119.b;
                                                                                        arrayList.add(bVar119.d());
                                                                                        bVar119.f19011c.setLength(0);
                                                                                        bVar119.f19010a.clear();
                                                                                        iMin = Math.min(bVar119.f19016h, bVar119.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1110 = this.f19023m;
                                                                                    arrayList = bVar1110.b;
                                                                                    arrayList.add(bVar1110.d());
                                                                                    bVar1110.f19011c.setLength(0);
                                                                                    bVar1110.f19010a.clear();
                                                                                    iMin = Math.min(bVar1110.f19016h, bVar1110.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i3 != 17) {
                                                if ((b & 240) != 16) {
                                                    if (i3 != 23) {
                                                        if (i4 == 20) {
                                                            if (b2 == 32) {
                                                                k(2);
                                                            } else if (b2 != 41) {
                                                                switch (b2) {
                                                                    case 37:
                                                                        k(1);
                                                                        this.q = 2;
                                                                        this.f19023m.f19016h = 2;
                                                                        break;
                                                                    case 38:
                                                                        k(1);
                                                                        this.q = 3;
                                                                        this.f19023m.f19016h = 3;
                                                                        break;
                                                                    case 39:
                                                                        k(1);
                                                                        this.q = 4;
                                                                        this.f19023m.f19016h = 4;
                                                                        break;
                                                                    default:
                                                                        i5 = this.p;
                                                                        if (i5 != 0) {
                                                                            if (b2 != 33) {
                                                                                switch (b2) {
                                                                                    case 44:
                                                                                        this.n = Collections.EMPTY_LIST;
                                                                                        if (i5 != 1) {
                                                                                            j();
                                                                                        } else {
                                                                                            j();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i5 == 1) {
                                                                                            b bVar1111 = this.f19023m;
                                                                                            arrayList = bVar1111.b;
                                                                                            arrayList.add(bVar1111.d());
                                                                                            bVar1111.f19011c.setLength(0);
                                                                                            bVar1111.f19010a.clear();
                                                                                            iMin = Math.min(bVar1111.f19016h, bVar1111.f19012d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        j();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.n = i();
                                                                                        j();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f19023m.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                k(3);
                                                            }
                                                        }
                                                    } else if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1112 = this.f19023m;
                                                                                        arrayList = bVar1112.b;
                                                                                        arrayList.add(bVar1112.d());
                                                                                        bVar1112.f19011c.setLength(0);
                                                                                        bVar1112.f19010a.clear();
                                                                                        iMin = Math.min(bVar1112.f19016h, bVar1112.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1113 = this.f19023m;
                                                                                        arrayList = bVar1113.b;
                                                                                        arrayList.add(bVar1113.d());
                                                                                        bVar1113.f19011c.setLength(0);
                                                                                        bVar1113.f19010a.clear();
                                                                                        iMin = Math.min(bVar1113.f19016h, bVar1113.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1114 = this.f19023m;
                                                                                    arrayList = bVar1114.b;
                                                                                    arrayList.add(bVar1114.d());
                                                                                    bVar1114.f19011c.setLength(0);
                                                                                    bVar1114.f19010a.clear();
                                                                                    iMin = Math.min(bVar1114.f19016h, bVar1114.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if ((b & 240) != 16) {
                                                if (i3 != 23) {
                                                    if (i4 == 20) {
                                                        if (b2 == 32) {
                                                            k(2);
                                                        } else if (b2 != 41) {
                                                            switch (b2) {
                                                                case 37:
                                                                    k(1);
                                                                    this.q = 2;
                                                                    this.f19023m.f19016h = 2;
                                                                    break;
                                                                case 38:
                                                                    k(1);
                                                                    this.q = 3;
                                                                    this.f19023m.f19016h = 3;
                                                                    break;
                                                                case 39:
                                                                    k(1);
                                                                    this.q = 4;
                                                                    this.f19023m.f19016h = 4;
                                                                    break;
                                                                default:
                                                                    i5 = this.p;
                                                                    if (i5 != 0) {
                                                                        if (b2 != 33) {
                                                                            switch (b2) {
                                                                                case 44:
                                                                                    this.n = Collections.EMPTY_LIST;
                                                                                    if (i5 != 1) {
                                                                                        j();
                                                                                    } else {
                                                                                        j();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i5 == 1) {
                                                                                        b bVar1115 = this.f19023m;
                                                                                        arrayList = bVar1115.b;
                                                                                        arrayList.add(bVar1115.d());
                                                                                        bVar1115.f19011c.setLength(0);
                                                                                        bVar1115.f19010a.clear();
                                                                                        iMin = Math.min(bVar1115.f19016h, bVar1115.f19012d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    j();
                                                                                    break;
                                                                                case 47:
                                                                                    this.n = i();
                                                                                    j();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f19023m.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            k(3);
                                                        }
                                                    }
                                                } else if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1116 = this.f19023m;
                                                                                    arrayList = bVar1116.b;
                                                                                    arrayList.add(bVar1116.d());
                                                                                    bVar1116.f19011c.setLength(0);
                                                                                    bVar1116.f19010a.clear();
                                                                                    iMin = Math.min(bVar1116.f19016h, bVar1116.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i3 != 23) {
                                                if (i4 == 20) {
                                                    if (b2 == 32) {
                                                        k(2);
                                                    } else if (b2 != 41) {
                                                        switch (b2) {
                                                            case 37:
                                                                k(1);
                                                                this.q = 2;
                                                                this.f19023m.f19016h = 2;
                                                                break;
                                                            case 38:
                                                                k(1);
                                                                this.q = 3;
                                                                this.f19023m.f19016h = 3;
                                                                break;
                                                            case 39:
                                                                k(1);
                                                                this.q = 4;
                                                                this.f19023m.f19016h = 4;
                                                                break;
                                                            default:
                                                                i5 = this.p;
                                                                if (i5 != 0) {
                                                                    if (b2 != 33) {
                                                                        switch (b2) {
                                                                            case 44:
                                                                                this.n = Collections.EMPTY_LIST;
                                                                                if (i5 != 1) {
                                                                                    j();
                                                                                } else {
                                                                                    j();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i5 == 1) {
                                                                                    b bVar1117 = this.f19023m;
                                                                                    arrayList = bVar1117.b;
                                                                                    arrayList.add(bVar1117.d());
                                                                                    bVar1117.f19011c.setLength(0);
                                                                                    bVar1117.f19010a.clear();
                                                                                    iMin = Math.min(bVar1117.f19016h, bVar1117.f19012d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                j();
                                                                                break;
                                                                            case 47:
                                                                                this.n = i();
                                                                                j();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f19023m.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        k(3);
                                                    }
                                                }
                                            } else if (i4 == 20) {
                                                if (b2 == 32) {
                                                    k(2);
                                                } else if (b2 != 41) {
                                                    switch (b2) {
                                                        case 37:
                                                            k(1);
                                                            this.q = 2;
                                                            this.f19023m.f19016h = 2;
                                                            break;
                                                        case 38:
                                                            k(1);
                                                            this.q = 3;
                                                            this.f19023m.f19016h = 3;
                                                            break;
                                                        case 39:
                                                            k(1);
                                                            this.q = 4;
                                                            this.f19023m.f19016h = 4;
                                                            break;
                                                        default:
                                                            i5 = this.p;
                                                            if (i5 != 0) {
                                                                if (b2 != 33) {
                                                                    switch (b2) {
                                                                        case 44:
                                                                            this.n = Collections.EMPTY_LIST;
                                                                            if (i5 != 1) {
                                                                                j();
                                                                            } else {
                                                                                j();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i5 == 1) {
                                                                                b bVar1118 = this.f19023m;
                                                                                arrayList = bVar1118.b;
                                                                                arrayList.add(bVar1118.d());
                                                                                bVar1118.f19011c.setLength(0);
                                                                                bVar1118.f19010a.clear();
                                                                                iMin = Math.min(bVar1118.f19016h, bVar1118.f19012d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            j();
                                                                            break;
                                                                        case 47:
                                                                            this.n = i();
                                                                            j();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f19023m.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    k(3);
                                                }
                                            }
                                        }
                                    } else {
                                        b bVar20 = this.f19023m;
                                        iArr = B;
                                        bVar20.a((char) iArr[(b & 127) - 32]);
                                        if ((b2 & 224) != 0) {
                                            this.f19023m.a((char) iArr[(b2 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            j();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.h, com.google.android.exoplayer2.decoder.c
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        k(0);
        this.q = 4;
        this.f19023m.f19016h = 4;
        j();
        this.r = false;
        this.s = false;
        this.t = (byte) 0;
        this.u = (byte) 0;
        this.v = 0;
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.text.cea.h, com.google.android.exoplayer2.decoder.c
    /* JADX INFO: renamed from: g */
    public final com.google.android.exoplayer2.text.c b() {
        com.google.android.exoplayer2.text.c cVar;
        com.google.android.exoplayer2.text.c cVarB = super.b();
        if (cVarB != null) {
            return cVarB;
        }
        long j2 = this.f19021k;
        if (j2 == -9223372036854775807L) {
            return null;
        }
        long j3 = this.x;
        if (j3 == -9223372036854775807L || this.f19049e - j3 < j2 || (cVar = (com.google.android.exoplayer2.text.c) this.b.pollFirst()) == null) {
            return null;
        }
        this.n = Collections.EMPTY_LIST;
        this.x = -9223372036854775807L;
        cVar.f(this.f19049e, e(), Long.MAX_VALUE);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.text.cea.h
    public final boolean h() {
        return this.n != this.o;
    }

    public final ArrayList i() {
        ArrayList arrayList = this.f19022l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i2 = 0; i2 < size; i2++) {
            com.google.android.exoplayer2.text.b bVarC = ((b) arrayList.get(i2)).c(Integer.MIN_VALUE);
            arrayList2.add(bVarC);
            if (bVarC != null) {
                iMin = Math.min(iMin, bVarC.f18999i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            com.google.android.exoplayer2.text.b bVarC2 = (com.google.android.exoplayer2.text.b) arrayList2.get(i3);
            if (bVarC2 != null) {
                if (bVarC2.f18999i != iMin) {
                    bVarC2 = ((b) arrayList.get(i3)).c(iMin);
                    bVarC2.getClass();
                }
                arrayList3.add(bVarC2);
            }
        }
        return arrayList3;
    }

    public final void j() {
        b bVar = this.f19023m;
        bVar.f19015g = this.p;
        bVar.f19010a.clear();
        bVar.b.clear();
        bVar.f19011c.setLength(0);
        bVar.f19012d = 15;
        bVar.f19013e = 0;
        bVar.f19014f = 0;
        ArrayList arrayList = this.f19022l;
        arrayList.clear();
        arrayList.add(this.f19023m);
    }

    public final void k(int i2) {
        int i3 = this.p;
        if (i3 == i2) {
            return;
        }
        this.p = i2;
        if (i2 != 3) {
            j();
            if (i3 == 3 || i2 == 1 || i2 == 0) {
                this.n = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f19022l;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i4)).f19015g = i2;
            i4++;
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.h, com.google.android.exoplayer2.decoder.c
    public final void release() {
    }
}
