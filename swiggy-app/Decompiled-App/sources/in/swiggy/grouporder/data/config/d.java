package in.swiggy.grouporder.data.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84411a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84411a = dVar;
        l1 l1Var = new l1("in.swiggy.grouporder.data.config.Config", dVar, 7);
        l1Var.k("debounce_interval", false);
        l1Var.k("intermediate_cart_home_deeplink", false);
        l1Var.k("intermediate_cart_menu_deeplink", false);
        l1Var.k("poll_interval", false);
        l1Var.k("success_auto_dismiss", false);
        l1Var.k("toast_duration", false);
        l1Var.k("sharable_link_pretext", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{o0Var, z1Var, z1Var, o0Var, o0Var, o0Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK3 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iK4 = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(strM, strM2, i2, iK, iK2, iK3, iK4, strM3);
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
        bVarB.u(0, fVar.f84418a, serialDescriptor);
        bVarB.z(serialDescriptor, 1, fVar.b);
        bVarB.z(serialDescriptor, 2, fVar.f84419c);
        bVarB.u(3, fVar.f84420d, serialDescriptor);
        bVarB.u(4, fVar.f84421e, serialDescriptor);
        bVarB.u(5, fVar.f84422f, serialDescriptor);
        bVarB.z(serialDescriptor, 6, fVar.f84423g);
        bVarB.c(serialDescriptor);
    }
}
