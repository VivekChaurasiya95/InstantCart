package in.swiggy.android.screenshotcapture.internal.config;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsui.constants.UIConstant;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f63066a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f63066a = eVar;
        l1 l1Var = new l1("in.swiggy.android.screenshotcapture.internal.config.TuningConfigDto", eVar, 22);
        l1Var.k("max_long_edge_px", true);
        l1Var.k("quality", true);
        l1Var.k("format", true);
        l1Var.k("max_file_size_bytes", true);
        l1Var.k("max_captures_per_session", true);
        l1Var.k("max_queue_size", true);
        l1Var.k("max_disk_bytes", true);
        l1Var.k("retention_days", true);
        l1Var.k("max_upload_attempts", true);
        l1Var.k("max_freq_capping_per_day", true);
        l1Var.k("max_freq_capping_per_screen_per_day", true);
        l1Var.k("daily_device_sampling_percent", true);
        l1Var.k("wifi_only_upload", true);
        l1Var.k("wifi_only_background_sync", true);
        l1Var.k("upload_batch_size", true);
        l1Var.k("max_upload_batch_bytes", true);
        l1Var.k("upload_flush_interval_ms", true);
        l1Var.k("denied_screens", true);
        l1Var.k("periodic_capture_interval_ms", true);
        l1Var.k("min_capture_interval_ms", true);
        l1Var.k("max_shimmer_delay_ms", true);
        l1Var.k("enable_software_bitmap_copy", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = g.w;
        o0 o0Var = o0.f88561a;
        v0 v0Var = v0.f88578a;
        h hVar = h.f88527a;
        return new KSerializer[]{o0Var, o0Var, z1.f88597a, v0Var, o0Var, o0Var, v0Var, o0Var, o0Var, o0Var, o0Var, o0Var, hVar, hVar, o0Var, v0Var, v0Var, lazyArr[17].getF87262a(), v0Var, v0Var, v0Var, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        int i3;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = g.w;
        Object obj = null;
        int i4 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        int iK7 = 0;
        int iK8 = 0;
        int iK9 = 0;
        boolean z = false;
        boolean z2 = false;
        int iK10 = 0;
        boolean z3 = false;
        String strM = null;
        long jG = 0;
        long jG2 = 0;
        long jG3 = 0;
        long jG4 = 0;
        long jG5 = 0;
        long jG6 = 0;
        long jG7 = 0;
        boolean z4 = true;
        List list = null;
        while (z4) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z4 = false;
                    break;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i4 |= 1;
                    obj = null;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i4 |= 2;
                    obj = null;
                    break;
                case 2:
                    strM = aVarB.m(serialDescriptor, 2);
                    i4 |= 4;
                    obj = null;
                    break;
                case 3:
                    jG = aVarB.g(serialDescriptor, 3);
                    i4 |= 8;
                    obj = null;
                    break;
                case 4:
                    iK3 = aVarB.k(serialDescriptor, 4);
                    i4 |= 16;
                    obj = null;
                    break;
                case 5:
                    iK4 = aVarB.k(serialDescriptor, 5);
                    i4 |= 32;
                    obj = null;
                    break;
                case 6:
                    jG2 = aVarB.g(serialDescriptor, 6);
                    i4 |= 64;
                    obj = null;
                    break;
                case 7:
                    iK5 = aVarB.k(serialDescriptor, 7);
                    i4 |= 128;
                    obj = null;
                    break;
                case 8:
                    iK6 = aVarB.k(serialDescriptor, 8);
                    i4 |= 256;
                    obj = null;
                    break;
                case 9:
                    iK7 = aVarB.k(serialDescriptor, 9);
                    i4 |= 512;
                    obj = null;
                    break;
                case 10:
                    iK8 = aVarB.k(serialDescriptor, 10);
                    i4 |= 1024;
                    obj = null;
                    break;
                case 11:
                    iK9 = aVarB.k(serialDescriptor, 11);
                    i4 |= Barcode.FORMAT_PDF417;
                    obj = null;
                    break;
                case 12:
                    z = aVarB.z(serialDescriptor, 12);
                    i4 |= 4096;
                    obj = null;
                    break;
                case 13:
                    z2 = aVarB.z(serialDescriptor, 13);
                    i4 |= 8192;
                    obj = null;
                    break;
                case 14:
                    iK10 = aVarB.k(serialDescriptor, 14);
                    i4 |= 16384;
                    obj = null;
                    break;
                case 15:
                    jG3 = aVarB.g(serialDescriptor, 15);
                    i3 = MessageValidator.MAX_MESSAGE_LEN;
                    i4 |= i3;
                    obj = null;
                    break;
                case 16:
                    jG4 = aVarB.g(serialDescriptor, 16);
                    i3 = Streams.DEFAULT_BUFFER_SIZE;
                    i4 |= i3;
                    obj = null;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i3 = 131072;
                    i4 |= i3;
                    obj = null;
                    break;
                case 18:
                    jG5 = aVarB.g(serialDescriptor, 18);
                    i2 = 262144;
                    i4 |= i2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    jG6 = aVarB.g(serialDescriptor, 19);
                    i2 = 524288;
                    i4 |= i2;
                    break;
                case 20:
                    jG7 = aVarB.g(serialDescriptor, 20);
                    i2 = 1048576;
                    i4 |= i2;
                    break;
                case 21:
                    z3 = aVarB.z(serialDescriptor, 21);
                    i2 = 2097152;
                    i4 |= i2;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
        }
        aVarB.c(serialDescriptor);
        return new g(i4, iK, iK2, strM, jG, iK3, iK4, jG2, iK5, iK6, iK7, iK8, iK9, z, z2, iK10, jG3, jG4, list, jG5, jG6, jG7, z3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0176  */
    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:108:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x019d  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0104  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x013c  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:96:0x0163  */
    /* JADX WARN: Code duplicated, block: B:98:0x0169  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        List list;
        g gVar = (g) obj;
        gVar.getClass();
        boolean z3 = gVar.v;
        long j2 = gVar.u;
        long j3 = gVar.t;
        long j4 = gVar.s;
        List list2 = gVar.r;
        long j5 = gVar.q;
        long j6 = gVar.p;
        int i5 = gVar.o;
        boolean z4 = gVar.n;
        boolean z5 = gVar.f63078m;
        int i6 = gVar.f63077l;
        int i7 = gVar.f63076k;
        int i8 = gVar.f63075j;
        int i9 = gVar.f63074i;
        int i10 = gVar.f63073h;
        long j7 = gVar.f63072g;
        int i11 = gVar.f63071f;
        int i12 = gVar.f63070e;
        long j8 = gVar.f63069d;
        String str = gVar.f63068c;
        int i13 = gVar.b;
        int i14 = gVar.f63067a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = g.w;
        if (!bVarB.o(serialDescriptor)) {
            i2 = i6;
            if (i14 != 1080) {
            }
            if (bVarB.o(serialDescriptor) || i13 != 60) {
                bVarB.u(1, i13, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "WEBP")) {
                bVarB.z(serialDescriptor, 2, str);
            }
            if (bVarB.o(serialDescriptor) || j8 != 30720) {
                bVarB.F(serialDescriptor, 3, j8);
            }
            if (bVarB.o(serialDescriptor) || i12 != 15) {
                bVarB.u(4, i12, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i11 != 30) {
                bVarB.u(5, i11, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || j7 != 2097152) {
                bVarB.F(serialDescriptor, 6, j7);
            }
            if (bVarB.o(serialDescriptor) || i10 != 1) {
                bVarB.u(7, i10, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i9 != 2) {
                bVarB.u(8, i9, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i8 != 30) {
                bVarB.u(9, i8, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i7 != 2) {
                bVarB.u(10, i7, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor)) {
                i3 = i2;
                if (i3 != 100) {
                }
                if (bVarB.o(serialDescriptor)) {
                    z = z5;
                    if (!z) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        z2 = z4;
                        if (!z2) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i4 = i5;
                            if (i4 != 10) {
                            }
                            if (bVarB.o(serialDescriptor) || j6 != 512000) {
                                bVarB.F(serialDescriptor, 15, j6);
                            }
                            if (bVarB.o(serialDescriptor) || j5 != 30000) {
                                bVarB.F(serialDescriptor, 16, j5);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list = list2;
                                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor) || j4 != UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                                    bVarB.F(serialDescriptor, 18, j4);
                                }
                                if (bVarB.o(serialDescriptor) || j3 != UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                                    bVarB.F(serialDescriptor, 19, j3);
                                }
                                if (bVarB.o(serialDescriptor) || j2 != 600) {
                                    bVarB.F(serialDescriptor, 20, j2);
                                }
                                if (bVarB.o(serialDescriptor) || z3) {
                                    bVarB.y(serialDescriptor, 21, z3);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list = list2;
                            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i4 = i5;
                        bVarB.u(14, i4, serialDescriptor);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 15, j6);
                        } else {
                            bVarB.F(serialDescriptor, 15, j6);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 16, j5);
                        } else {
                            bVarB.F(serialDescriptor, 16, j5);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list2;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list = list2;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    z2 = z4;
                    bVarB.y(serialDescriptor, 13, z2);
                    if (bVarB.o(serialDescriptor)) {
                        i4 = i5;
                        if (i4 != 10) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 15, j6);
                        } else {
                            bVarB.F(serialDescriptor, 15, j6);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 16, j5);
                        } else {
                            bVarB.F(serialDescriptor, 16, j5);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list2;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list = list2;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i4 = i5;
                    bVarB.u(14, i4, serialDescriptor);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                z = z5;
                bVarB.y(serialDescriptor, 12, z);
                if (bVarB.o(serialDescriptor)) {
                    z2 = z4;
                    if (!z2) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i4 = i5;
                        if (i4 != 10) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 15, j6);
                        } else {
                            bVarB.F(serialDescriptor, 15, j6);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 16, j5);
                        } else {
                            bVarB.F(serialDescriptor, 16, j5);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list2;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list = list2;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i4 = i5;
                    bVarB.u(14, i4, serialDescriptor);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                z2 = z4;
                bVarB.y(serialDescriptor, 13, z2);
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            i3 = i2;
            bVarB.u(11, i3, serialDescriptor);
            if (bVarB.o(serialDescriptor)) {
                z = z5;
                if (!z) {
                }
                if (bVarB.o(serialDescriptor)) {
                    z2 = z4;
                    if (!z2) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i4 = i5;
                        if (i4 != 10) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 15, j6);
                        } else {
                            bVarB.F(serialDescriptor, 15, j6);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 16, j5);
                        } else {
                            bVarB.F(serialDescriptor, 16, j5);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list2;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list = list2;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i4 = i5;
                    bVarB.u(14, i4, serialDescriptor);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                z2 = z4;
                bVarB.y(serialDescriptor, 13, z2);
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            z = z5;
            bVarB.y(serialDescriptor, 12, z);
            if (bVarB.o(serialDescriptor)) {
                z2 = z4;
                if (!z2) {
                }
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            z2 = z4;
            bVarB.y(serialDescriptor, 13, z2);
            if (bVarB.o(serialDescriptor)) {
                i4 = i5;
                if (i4 != 10) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            i4 = i5;
            bVarB.u(14, i4, serialDescriptor);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 15, j6);
            } else {
                bVarB.F(serialDescriptor, 15, j6);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 16, j5);
            } else {
                bVarB.F(serialDescriptor, 16, j5);
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        i2 = i6;
        bVarB.u(0, i14, serialDescriptor);
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(1, i13, serialDescriptor);
        } else {
            bVarB.u(1, i13, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 2, str);
        } else {
            bVarB.z(serialDescriptor, 2, str);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 3, j8);
        } else {
            bVarB.F(serialDescriptor, 3, j8);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(4, i12, serialDescriptor);
        } else {
            bVarB.u(4, i12, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(5, i11, serialDescriptor);
        } else {
            bVarB.u(5, i11, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 6, j7);
        } else {
            bVarB.F(serialDescriptor, 6, j7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(7, i10, serialDescriptor);
        } else {
            bVarB.u(7, i10, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(8, i9, serialDescriptor);
        } else {
            bVarB.u(8, i9, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(9, i8, serialDescriptor);
        } else {
            bVarB.u(9, i8, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(10, i7, serialDescriptor);
        } else {
            bVarB.u(10, i7, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            i3 = i2;
            if (i3 != 100) {
            }
            if (bVarB.o(serialDescriptor)) {
                z = z5;
                if (!z) {
                }
                if (bVarB.o(serialDescriptor)) {
                    z2 = z4;
                    if (!z2) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i4 = i5;
                        if (i4 != 10) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 15, j6);
                        } else {
                            bVarB.F(serialDescriptor, 15, j6);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 16, j5);
                        } else {
                            bVarB.F(serialDescriptor, 16, j5);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list2;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 18, j4);
                            } else {
                                bVarB.F(serialDescriptor, 18, j4);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 19, j3);
                            } else {
                                bVarB.F(serialDescriptor, 19, j3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.F(serialDescriptor, 20, j2);
                            } else {
                                bVarB.F(serialDescriptor, 20, j2);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.y(serialDescriptor, 21, z3);
                            } else {
                                bVarB.y(serialDescriptor, 21, z3);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list = list2;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i4 = i5;
                    bVarB.u(14, i4, serialDescriptor);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                z2 = z4;
                bVarB.y(serialDescriptor, 13, z2);
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            z = z5;
            bVarB.y(serialDescriptor, 12, z);
            if (bVarB.o(serialDescriptor)) {
                z2 = z4;
                if (!z2) {
                }
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            z2 = z4;
            bVarB.y(serialDescriptor, 13, z2);
            if (bVarB.o(serialDescriptor)) {
                i4 = i5;
                if (i4 != 10) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            i4 = i5;
            bVarB.u(14, i4, serialDescriptor);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 15, j6);
            } else {
                bVarB.F(serialDescriptor, 15, j6);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 16, j5);
            } else {
                bVarB.F(serialDescriptor, 16, j5);
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        i3 = i2;
        bVarB.u(11, i3, serialDescriptor);
        if (bVarB.o(serialDescriptor)) {
            z = z5;
            if (!z) {
            }
            if (bVarB.o(serialDescriptor)) {
                z2 = z4;
                if (!z2) {
                }
                if (bVarB.o(serialDescriptor)) {
                    i4 = i5;
                    if (i4 != 10) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 15, j6);
                    } else {
                        bVarB.F(serialDescriptor, 15, j6);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 16, j5);
                    } else {
                        bVarB.F(serialDescriptor, 16, j5);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list2;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 18, j4);
                        } else {
                            bVarB.F(serialDescriptor, 18, j4);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 19, j3);
                        } else {
                            bVarB.F(serialDescriptor, 19, j3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.F(serialDescriptor, 20, j2);
                        } else {
                            bVarB.F(serialDescriptor, 20, j2);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.y(serialDescriptor, 21, z3);
                        } else {
                            bVarB.y(serialDescriptor, 21, z3);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list = list2;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                i4 = i5;
                bVarB.u(14, i4, serialDescriptor);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            z2 = z4;
            bVarB.y(serialDescriptor, 13, z2);
            if (bVarB.o(serialDescriptor)) {
                i4 = i5;
                if (i4 != 10) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            i4 = i5;
            bVarB.u(14, i4, serialDescriptor);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 15, j6);
            } else {
                bVarB.F(serialDescriptor, 15, j6);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 16, j5);
            } else {
                bVarB.F(serialDescriptor, 16, j5);
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        z = z5;
        bVarB.y(serialDescriptor, 12, z);
        if (bVarB.o(serialDescriptor)) {
            z2 = z4;
            if (!z2) {
            }
            if (bVarB.o(serialDescriptor)) {
                i4 = i5;
                if (i4 != 10) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 15, j6);
                } else {
                    bVarB.F(serialDescriptor, 15, j6);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 16, j5);
                } else {
                    bVarB.F(serialDescriptor, 16, j5);
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 18, j4);
                    } else {
                        bVarB.F(serialDescriptor, 18, j4);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 19, j3);
                    } else {
                        bVarB.F(serialDescriptor, 19, j3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.F(serialDescriptor, 20, j2);
                    } else {
                        bVarB.F(serialDescriptor, 20, j2);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 21, z3);
                    } else {
                        bVarB.y(serialDescriptor, 21, z3);
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            i4 = i5;
            bVarB.u(14, i4, serialDescriptor);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 15, j6);
            } else {
                bVarB.F(serialDescriptor, 15, j6);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 16, j5);
            } else {
                bVarB.F(serialDescriptor, 16, j5);
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        z2 = z4;
        bVarB.y(serialDescriptor, 13, z2);
        if (bVarB.o(serialDescriptor)) {
            i4 = i5;
            if (i4 != 10) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 15, j6);
            } else {
                bVarB.F(serialDescriptor, 15, j6);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 16, j5);
            } else {
                bVarB.F(serialDescriptor, 16, j5);
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 18, j4);
                } else {
                    bVarB.F(serialDescriptor, 18, j4);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 19, j3);
                } else {
                    bVarB.F(serialDescriptor, 19, j3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.F(serialDescriptor, 20, j2);
                } else {
                    bVarB.F(serialDescriptor, 20, j2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 21, z3);
                } else {
                    bVarB.y(serialDescriptor, 21, z3);
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        i4 = i5;
        bVarB.u(14, i4, serialDescriptor);
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 15, j6);
        } else {
            bVarB.F(serialDescriptor, 15, j6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 16, j5);
        } else {
            bVarB.F(serialDescriptor, 16, j5);
        }
        if (bVarB.o(serialDescriptor)) {
            list = list2;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 18, j4);
            } else {
                bVarB.F(serialDescriptor, 18, j4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 19, j3);
            } else {
                bVarB.F(serialDescriptor, 19, j3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.F(serialDescriptor, 20, j2);
            } else {
                bVarB.F(serialDescriptor, 20, j2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 21, z3);
            } else {
                bVarB.y(serialDescriptor, 21, z3);
            }
            bVarB.c(serialDescriptor);
        }
        list = list2;
        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 18, j4);
        } else {
            bVarB.F(serialDescriptor, 18, j4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 19, j3);
        } else {
            bVarB.F(serialDescriptor, 19, j3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.F(serialDescriptor, 20, j2);
        } else {
            bVarB.F(serialDescriptor, 20, j2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 21, z3);
        } else {
            bVarB.y(serialDescriptor, 21, z3);
        }
        bVarB.c(serialDescriptor);
    }
}
