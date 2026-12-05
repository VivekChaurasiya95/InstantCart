package in.swiggy.grouporder.data.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f84424a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f84424a = gVar;
        l1 l1Var = new l1("in.swiggy.grouporder.data.config.CreateGroupHalfCard", gVar, 4);
        l1Var.k("ftue_capping", false);
        l1Var.k("ftue_screen", false);
        l1Var.k("loading_title", false);
        l1Var.k("qr_screen", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a, p.f84447a, z1.f88597a, n0.f84442a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        r rVar = null;
        String strM = null;
        p0 p0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                rVar = (r) aVarB.x(serialDescriptor, 1, p.f84447a, rVar);
                i2 |= 2;
            } else if (iO == 2) {
                strM = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                p0Var = (p0) aVarB.x(serialDescriptor, 3, n0.f84442a, p0Var);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(i2, iK, rVar, strM, p0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.u(0, iVar.f84427a, serialDescriptor);
        bVarB.C(serialDescriptor, 1, p.f84447a, iVar.b);
        bVarB.z(serialDescriptor, 2, iVar.f84428c);
        bVarB.C(serialDescriptor, 3, n0.f84442a, iVar.f84429d);
        bVarB.c(serialDescriptor);
    }
}
