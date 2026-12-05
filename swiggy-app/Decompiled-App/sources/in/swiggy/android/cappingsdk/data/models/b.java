package in.swiggy.android.cappingsdk.data.models;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30890a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f30890a = bVar;
        l1 l1Var = new l1("in.swiggy.android.cappingsdk.data.models.CappingConfiguration", bVar, 5);
        l1Var.k("batchLimit", true);
        l1Var.k("cleanupIntervalInMinutes", true);
        l1Var.k("repeatIntervalInMinutes", true);
        l1Var.k("maxRetryCount", true);
        l1Var.k("retryIncrementFactor", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{o0Var, v0Var, v0Var, o0Var, o0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        long jG = 0;
        long jG2 = 0;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                jG = aVarB.g(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                jG2 = aVarB.g(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                iK2 = aVarB.k(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK3 = aVarB.k(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(jG, jG2, i2, iK, iK2, iK3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        int i2 = dVar.f30894e;
        int i3 = dVar.f30893d;
        long j2 = dVar.f30892c;
        long j3 = dVar.b;
        int i4 = dVar.f30891a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i4 != 30) {
            bVarB.u(0, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || j3 != 10080) {
            bVarB.F(serialDescriptor, 1, j3);
        }
        if (bVarB.o(serialDescriptor) || j2 != 30) {
            bVarB.F(serialDescriptor, 2, j2);
        }
        if (bVarB.o(serialDescriptor) || i3 != 3) {
            bVarB.u(3, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 2) {
            bVarB.u(4, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
