package in.swiggy.android.instamart_base.store;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f54254a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n nVar = new n();
        f54254a = nVar;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.store.TertiaryCartConstraints", nVar, 4);
        l1Var.k("maxItemsCount", false);
        l1Var.k("maxCartWeight", false);
        l1Var.k("maxCartVolume", false);
        l1Var.k("bulkCartConstraints", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f88583a;
        return new KSerializer[]{o0.f88561a, xVar, xVar, a.f54206a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        double dC = 0.0d;
        double dC2 = 0.0d;
        c cVar = null;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                dC = aVarB.C(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                dC2 = aVarB.C(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                cVar = (c) aVarB.x(serialDescriptor, 3, a.f54206a, cVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new p(i2, iK, dC, dC2, cVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.u(0, pVar.f54255a, serialDescriptor);
        bVarB.E(serialDescriptor, 1, pVar.b);
        bVarB.E(serialDescriptor, 2, pVar.f54256c);
        bVarB.C(serialDescriptor, 3, a.f54206a, pVar.f54257d);
        bVarB.c(serialDescriptor);
    }
}
