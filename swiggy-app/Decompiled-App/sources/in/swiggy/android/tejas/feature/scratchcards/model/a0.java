package in.swiggy.android.tejas.feature.scratchcards.model;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final a0 INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a0 a0Var = new a0();
        INSTANCE = a0Var;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.RewardOfferSerializable", a0Var, 13);
        l1Var.k("id", false);
        l1Var.k("type", false);
        l1Var.k("state", false);
        l1Var.k("validity", false);
        l1Var.k("benefit", false);
        l1Var.k("discovery_medium", false);
        l1Var.k("reward_comm", false);
        l1Var.k("brand_id", false);
        l1Var.k("reward_campaign_id", false);
        l1Var.k("consumer_id", false);
        l1Var.k("order_id", false);
        l1Var.k("created_at", false);
        l1Var.k("updated_at", false);
        descriptor = l1Var;
    }

    private a0() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        i0 i0Var = i0.INSTANCE;
        return new KSerializer[]{z1Var, o0Var, o0Var, l0.INSTANCE, a.INSTANCE, j.INSTANCE, v.INSTANCE, z1Var, z1Var, z1Var, z1Var, i0Var, i0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        k0 k0Var = null;
        boolean z = true;
        k0 k0Var2 = null;
        int i2 = 0;
        String strM = null;
        int iK = 0;
        int iK2 = 0;
        n0 n0Var = null;
        c cVar = null;
        l lVar = null;
        x xVar = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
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
                    iK = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    n0Var = (n0) aVarB.x(serialDescriptor, 3, l0.INSTANCE, n0Var);
                    i2 |= 8;
                    break;
                case 4:
                    cVar = (c) aVarB.x(serialDescriptor, 4, a.INSTANCE, cVar);
                    i2 |= 16;
                    break;
                case 5:
                    lVar = (l) aVarB.x(serialDescriptor, 5, j.INSTANCE, lVar);
                    i2 |= 32;
                    break;
                case 6:
                    xVar = (x) aVarB.x(serialDescriptor, 6, v.INSTANCE, xVar);
                    i2 |= 64;
                    break;
                case 7:
                    strM2 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    strM3 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    strM4 = aVarB.m(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    strM5 = aVarB.m(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    k0Var2 = (k0) aVarB.x(serialDescriptor, 11, i0.INSTANCE, k0Var2);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                case 12:
                    k0Var = (k0) aVarB.x(serialDescriptor, 12, i0.INSTANCE, k0Var);
                    i2 |= 4096;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new c0(i2, strM, iK, iK2, n0Var, cVar, lVar, xVar, strM2, strM3, strM4, strM5, k0Var2, k0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        c0.a(c0Var, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
