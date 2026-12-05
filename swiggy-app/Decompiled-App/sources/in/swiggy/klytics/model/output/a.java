package in.swiggy.klytics.model.output;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f84634a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f84634a = aVar;
        l1 l1Var = new l1("in.swiggy.klytics.model.output.FinalGtmMapOutput", aVar, 2);
        l1Var.k("analyticsObject", false);
        l1Var.k("additionalFields", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{in.swiggy.klytics.model.common.d.f84610a, in.swiggy.klytics.model.common.a.f84597a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        in.swiggy.klytics.model.common.f fVar = null;
        in.swiggy.klytics.model.common.c cVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                fVar = (in.swiggy.klytics.model.common.f) aVarB.x(serialDescriptor, 0, in.swiggy.klytics.model.common.d.f84610a, fVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                cVar = (in.swiggy.klytics.model.common.c) aVarB.x(serialDescriptor, 1, in.swiggy.klytics.model.common.a.f84597a, cVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, fVar, cVar);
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
        bVarB.C(serialDescriptor, 0, in.swiggy.klytics.model.common.d.f84610a, cVar.f84635a);
        bVarB.C(serialDescriptor, 1, in.swiggy.klytics.model.common.a.f84597a, cVar.b);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
