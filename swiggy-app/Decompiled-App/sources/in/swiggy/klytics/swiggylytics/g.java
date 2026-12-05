package in.swiggy.klytics.swiggylytics;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f84662a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f84662a = gVar;
        l1 l1Var = new l1("in.swiggy.klytics.swiggylytics.GlobalConfig", gVar, 19);
        l1Var.k("non_real_batch_size", false);
        l1Var.k("real_time_batch_size", false);
        l1Var.k("background_batch_size", false);
        l1Var.k("retry_times", false);
        l1Var.k("timeout_in_ms", false);
        l1Var.k("log_failure", true);
        l1Var.k("max_persist_events_limit", false);
        l1Var.k("network_type_restriction", true);
        l1Var.k("beacon_duration_in_ms", true);
        l1Var.k("early_background_service_in_ms", true);
        l1Var.k("early_background_service_flex_in_ms", true);
        l1Var.k("late_background_service_in_ms", true);
        l1Var.k("late_background_service_flex_in_ms", true);
        l1Var.k("real_time_window_size_in_ms", false);
        l1Var.k("non_real_time_window_size_in_ms", false);
        l1Var.k("real_time_max_in_memory", false);
        l1Var.k("non_real_max_in_memory", false);
        l1Var.k("minimum_battery_level_to_dispatch_events", false);
        l1Var.k("block_non_real_time_events", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, o0Var, o0Var, o0Var, kotlinx.serialization.internal.h.f88527a, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i3 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        boolean z2 = false;
        int iK6 = 0;
        int iK7 = 0;
        int iK8 = 0;
        int iK9 = 0;
        int iK10 = 0;
        int iK11 = 0;
        int iK12 = 0;
        int iK13 = 0;
        int iK14 = 0;
        int iK15 = 0;
        int iK16 = 0;
        int iK17 = 0;
        int iK18 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i3 |= 1;
                    continue;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i3 |= 2;
                    continue;
                case 2:
                    iK3 = aVarB.k(serialDescriptor, 2);
                    i3 |= 4;
                    continue;
                case 3:
                    iK4 = aVarB.k(serialDescriptor, 3);
                    i3 |= 8;
                    continue;
                case 4:
                    iK5 = aVarB.k(serialDescriptor, 4);
                    i3 |= 16;
                    continue;
                case 5:
                    z2 = aVarB.z(serialDescriptor, 5);
                    i3 |= 32;
                    continue;
                case 6:
                    iK6 = aVarB.k(serialDescriptor, 6);
                    i3 |= 64;
                    continue;
                case 7:
                    iK7 = aVarB.k(serialDescriptor, 7);
                    i3 |= 128;
                    continue;
                case 8:
                    iK8 = aVarB.k(serialDescriptor, 8);
                    i3 |= 256;
                    continue;
                case 9:
                    iK9 = aVarB.k(serialDescriptor, 9);
                    i3 |= 512;
                    continue;
                case 10:
                    iK10 = aVarB.k(serialDescriptor, 10);
                    i3 |= 1024;
                    continue;
                case 11:
                    iK11 = aVarB.k(serialDescriptor, 11);
                    i3 |= Barcode.FORMAT_PDF417;
                    continue;
                case 12:
                    iK12 = aVarB.k(serialDescriptor, 12);
                    i3 |= 4096;
                    continue;
                case 13:
                    iK13 = aVarB.k(serialDescriptor, 13);
                    i3 |= 8192;
                    continue;
                case 14:
                    iK14 = aVarB.k(serialDescriptor, 14);
                    i3 |= 16384;
                    continue;
                case 15:
                    iK15 = aVarB.k(serialDescriptor, 15);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    break;
                case 16:
                    iK16 = aVarB.k(serialDescriptor, 16);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    break;
                case 17:
                    iK17 = aVarB.k(serialDescriptor, 17);
                    i2 = 131072;
                    break;
                case 18:
                    iK18 = aVarB.k(serialDescriptor, 18);
                    i2 = 262144;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            i3 |= i2;
        }
        aVarB.c(serialDescriptor);
        return new i(i3, iK, iK2, iK3, iK4, iK5, z2, iK6, iK7, iK8, iK9, iK10, iK11, iK12, iK13, iK14, iK15, iK16, iK17, iK18);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        int i2 = iVar.f84663a;
        int i3 = iVar.f84674m;
        int i4 = iVar.f84673l;
        int i5 = iVar.f84672k;
        int i6 = iVar.f84671j;
        int i7 = iVar.f84670i;
        int i8 = iVar.f84669h;
        boolean z = iVar.f84667f;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.u(1, iVar.b, serialDescriptor);
        bVarB.u(2, iVar.f84664c, serialDescriptor);
        bVarB.u(3, iVar.f84665d, serialDescriptor);
        bVarB.u(4, iVar.f84666e, serialDescriptor);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 5, z);
        }
        bVarB.u(6, iVar.f84668g, serialDescriptor);
        if (bVarB.o(serialDescriptor) || i8 != 0) {
            bVarB.u(7, i8, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i7 != 0) {
            bVarB.u(8, i7, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i6 != 0) {
            bVarB.u(9, i6, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i5 != 0) {
            bVarB.u(10, i5, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i4 != 0) {
            bVarB.u(11, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i3 != 0) {
            bVarB.u(12, i3, serialDescriptor);
        }
        bVarB.u(13, iVar.n, serialDescriptor);
        bVarB.u(14, iVar.o, serialDescriptor);
        bVarB.u(15, iVar.p, serialDescriptor);
        bVarB.u(16, iVar.q, serialDescriptor);
        bVarB.u(17, iVar.r, serialDescriptor);
        bVarB.u(18, iVar.s, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
