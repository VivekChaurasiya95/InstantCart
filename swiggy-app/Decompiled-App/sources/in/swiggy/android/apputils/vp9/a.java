package in.swiggy.android.apputils.vp9;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30420a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f30420a = aVar;
        l1 l1Var = new l1("in.swiggy.android.apputils.vp9.Vp9Config", aVar, 5);
        l1Var.k(ComposeSessionReplayConstants.CSS.WIDTH, true);
        l1Var.k(ComposeSessionReplayConstants.CSS.HEIGHT, true);
        l1Var.k("enable_vp9_for_all_users_in_xp", true);
        l1Var.k("enable_decoder_checking", true);
        l1Var.k("enable_fallback_to_mp4", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        h hVar = h.f88527a;
        return new KSerializer[]{o0Var, o0Var, hVar, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK2 = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                z3 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z4 = aVarB.z(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, iK, iK2, z2, z3, z4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        boolean z = cVar.f30424e;
        boolean z2 = cVar.f30423d;
        boolean z3 = cVar.f30422c;
        int i2 = cVar.b;
        int i3 = cVar.f30421a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i3 != 1800) {
            bVarB.u(0, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 3200) {
            bVarB.u(1, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !z3) {
            bVarB.y(serialDescriptor, 2, z3);
        }
        if (bVarB.o(serialDescriptor) || !z2) {
            bVarB.y(serialDescriptor, 3, z2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        bVarB.c(serialDescriptor);
    }
}
