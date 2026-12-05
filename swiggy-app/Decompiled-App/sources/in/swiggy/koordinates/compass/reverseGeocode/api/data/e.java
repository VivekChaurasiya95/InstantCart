package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f85017a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f85017a = eVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.reverseGeocode.api.data.RecommendsViewport", eVar, 2);
        l1Var.k("northeast", true);
        l1Var.k("southwest", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        q qVar = q.f85034a;
        return new KSerializer[]{com.facebook.appevents.j.x(qVar), com.facebook.appevents.j.x(qVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        s sVar = null;
        s sVar2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                sVar = (s) aVarB.n(serialDescriptor, 0, q.f85034a, sVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                sVar2 = (s) aVarB.n(serialDescriptor, 1, q.f85034a, sVar2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new g(i2, sVar, sVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        s sVar = gVar.b;
        s sVar2 = gVar.f85018a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || sVar2 != null) {
            bVarB.i(serialDescriptor, 0, q.f85034a, sVar2);
        }
        if (bVarB.o(serialDescriptor) || sVar != null) {
            bVarB.i(serialDescriptor, 1, q.f85034a, sVar);
        }
        bVarB.c(serialDescriptor);
    }
}
