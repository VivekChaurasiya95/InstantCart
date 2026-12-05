package in.swiggy.address.v5.analytics;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28943a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f28943a = aVar;
        l1 l1Var = new l1("in.swiggy.address.v5.analytics.AddressEventRequest", aVar, 3);
        l1Var.k("id", false);
        l1Var.k("lat", false);
        l1Var.k("lng", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1.f88597a);
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        Double d2 = null;
        Double d3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                d2 = (Double) aVarB.n(serialDescriptor, 1, x.f88583a, d2);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                d3 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d3);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, str, d2, d3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.i(serialDescriptor, 0, z1.f88597a, cVar.f28944a);
        x xVar = x.f88583a;
        bVarB.i(serialDescriptor, 1, xVar, cVar.b);
        bVarB.i(serialDescriptor, 2, xVar, cVar.f28945c);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
