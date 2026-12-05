package in.swiggy.android.utils.locationdefaulting.model;

import com.facebook.appevents.j;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68076a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f68076a = aVar;
        l1 l1Var = new l1("in.swiggy.android.utils.locationdefaulting.model.RedefaultingConfig", aVar, 2);
        l1Var.k("time_threshold", false);
        l1Var.k("distance_threshold", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{j.x(v0Var), j.x(v0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Long l2 = null;
        Long l3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                l2 = (Long) aVarB.n(serialDescriptor, 0, v0.f88578a, l2);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                l3 = (Long) aVarB.n(serialDescriptor, 1, v0.f88578a, l3);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, l2, l3);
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
        v0 v0Var = v0.f88578a;
        bVarB.i(serialDescriptor, 0, v0Var, cVar.f68077a);
        bVarB.i(serialDescriptor, 1, v0Var, cVar.b);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
