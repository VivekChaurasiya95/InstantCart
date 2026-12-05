package in.swiggy.android.compass.reverseGeocode;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f33091a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k kVar = new k();
        f33091a = kVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.RecommendsViewport", kVar, 2);
        l1Var.k("northeast", false);
        l1Var.k("southwest", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f33111a;
        return new KSerializer[]{xVar, xVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        z zVar = null;
        z zVar2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                zVar = (z) aVarB.x(serialDescriptor, 0, x.f33111a, zVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                zVar2 = (z) aVarB.x(serialDescriptor, 1, x.f33111a, zVar2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new m(i2, zVar, zVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        x xVar = x.f33111a;
        bVarB.C(serialDescriptor, 0, xVar, mVar.f33092a);
        bVarB.C(serialDescriptor, 1, xVar, mVar.b);
        bVarB.c(serialDescriptor);
    }
}
