package in.swiggy.klytics.model.output;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84636a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84636a = dVar;
        l1 l1Var = new l1("in.swiggy.klytics.model.output.HeadersMap", dVar, 6);
        l1Var.k("schemaVersion", false);
        l1Var.k("name", false);
        l1Var.k(AnalyticsAttribute.APP_NAME_ATTRIBUTE, false);
        l1Var.k("timestamp", false);
        l1Var.k("uuid", false);
        l1Var.k("eventId", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{z1Var, z1Var, z1Var, v0Var, z1Var, v0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        long jG = 0;
        long jG2 = 0;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    jG = aVarB.g(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    jG2 = aVarB.g(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, strM, strM2, strM3, jG, strM4, jG2);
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
        bVarB.z(serialDescriptor, 0, fVar.f84637a);
        bVarB.z(serialDescriptor, 1, fVar.b);
        bVarB.z(serialDescriptor, 2, fVar.f84638c);
        bVarB.F(serialDescriptor, 3, fVar.f84639d);
        bVarB.z(serialDescriptor, 4, fVar.f84640e);
        bVarB.F(serialDescriptor, 5, fVar.f84641f);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
