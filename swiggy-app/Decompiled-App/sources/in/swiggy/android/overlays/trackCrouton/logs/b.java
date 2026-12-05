package in.swiggy.android.overlays.trackCrouton.logs;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f61504a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f61504a = bVar;
        l1 l1Var = new l1("in.swiggy.android.overlays.trackCrouton.logs.MultiTrackCroutonLog", bVar, 15);
        l1Var.k("login_status", false);
        l1Var.k("track_polling_bl", false);
        l1Var.k("track_polling_order_ids", false);
        l1Var.k("track_polling_return_ids", false);
        l1Var.k("track_crouton_visibility", false);
        l1Var.k("selected_bb_tab", false);
        l1Var.k("crouton_order_statuses", false);
        l1Var.k("crouton_sources", false);
        l1Var.k("splash_ended", false);
        l1Var.k("other_crouton_visibility", false);
        l1Var.k("current_crouton_index", false);
        l1Var.k("track_crouton_visibility_reason", true);
        l1Var.k("visibility_set_from", true);
        l1Var.k("is_anomaly", true);
        l1Var.k("last_hide_reason", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{hVar, z1Var, z1Var, z1Var, hVar, z1Var, z1Var, z1Var, hVar, z1Var, o0.f88561a, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    z2 = aVarB.z(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM5 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    strM6 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    z4 = aVarB.z(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    strM7 = aVarB.m(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    iK = aVarB.k(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    strM8 = aVarB.m(serialDescriptor, 11);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                case 12:
                    strM9 = aVarB.m(serialDescriptor, 12);
                    i2 |= 4096;
                    break;
                case 13:
                    strM10 = aVarB.m(serialDescriptor, 13);
                    i2 |= 8192;
                    break;
                case 14:
                    strM11 = aVarB.m(serialDescriptor, 14);
                    i2 |= 16384;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, z2, strM, strM2, strM3, z3, strM4, strM5, strM6, z4, strM7, iK, strM8, strM9, strM10, strM11);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        boolean z = dVar.f61505a;
        String str = dVar.o;
        String str2 = dVar.n;
        String str3 = dVar.f61516m;
        String str4 = dVar.f61515l;
        bVarB.y(serialDescriptor, 0, z);
        bVarB.z(serialDescriptor, 1, dVar.b);
        bVarB.z(serialDescriptor, 2, dVar.f61506c);
        bVarB.z(serialDescriptor, 3, dVar.f61507d);
        bVarB.y(serialDescriptor, 4, dVar.f61508e);
        bVarB.z(serialDescriptor, 5, dVar.f61509f);
        bVarB.z(serialDescriptor, 6, dVar.f61510g);
        bVarB.z(serialDescriptor, 7, dVar.f61511h);
        bVarB.y(serialDescriptor, 8, dVar.f61512i);
        bVarB.z(serialDescriptor, 9, dVar.f61513j);
        bVarB.u(10, dVar.f61514k, serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "")) {
            bVarB.z(serialDescriptor, 11, str4);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.z(serialDescriptor, 12, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "FALSE")) {
            bVarB.z(serialDescriptor, 13, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "")) {
            bVarB.z(serialDescriptor, 14, str);
        }
        bVarB.c(serialDescriptor);
    }
}
