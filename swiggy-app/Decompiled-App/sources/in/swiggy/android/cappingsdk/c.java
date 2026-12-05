package in.swiggy.android.cappingsdk;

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
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30840a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f30840a = cVar;
        l1 l1Var = new l1("in.swiggy.android.cappingsdk.PeriodicFrequencyDataManager.LastShownInfo", cVar, 2);
        l1Var.k("lastShownTime", true);
        l1Var.k("totalCount", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{v0.f88578a, o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        long jG = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                jG = aVarB.g(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        e eVar = new e();
        if ((i2 & 1) == 0) {
            eVar.f30924a = 0L;
        } else {
            eVar.f30924a = jG;
        }
        if ((i2 & 2) == 0) {
            eVar.b = 0;
            return eVar;
        }
        eVar.b = iK;
        return eVar;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || eVar.f30924a != 0) {
            bVarB.F(serialDescriptor, 0, eVar.f30924a);
        }
        if (bVarB.o(serialDescriptor) || eVar.b != 0) {
            bVarB.u(1, eVar.b, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
