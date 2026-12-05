package in.swiggy.android.feature.featureFlags.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f48712a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f48712a = aVar;
        l1 l1Var = new l1("in.swiggy.android.feature.featureFlags.model.LottieVideoNoFallbackFeatureFlag", aVar, 3);
        l1Var.k("enabled", true);
        l1Var.k("lottieSamplingRate", true);
        l1Var.k("videoSamplingRate", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{h.f88527a, o0Var, o0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        int iK = 0;
        int iK2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK2 = aVarB.k(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, iK, iK2, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        int i2 = cVar.f48714c;
        int i3 = cVar.b;
        boolean z = cVar.f48713a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || i3 != 0) {
            bVarB.u(1, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(2, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
