package in.swiggy.koordinates.compass.directions.api.models.swiggy;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f84912a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f84912a = mVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.directions.api.models.swiggy.SwiggyDirectionsResponse", mVar, 1);
        l1Var.k("routes", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o.b[0].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = o.b;
        boolean z = true;
        int i2 = 0;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) o.b[0].getF87262a(), oVar.f84913a);
        bVarB.c(serialDescriptor);
    }
}
