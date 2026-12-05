package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84903a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84903a = dVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.directions.api.models.swiggy.LocationInfo", dVar, 2);
        l1Var.k("lat", false);
        l1Var.k("lng", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f88583a;
        return new KSerializer[]{xVar, xVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                dC = aVarB.C(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                dC2 = aVarB.C(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, dC, dC2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.E(serialDescriptor, 0, fVar.f84904a);
        bVarB.E(serialDescriptor, 1, fVar.b);
        bVarB.c(serialDescriptor);
    }
}
