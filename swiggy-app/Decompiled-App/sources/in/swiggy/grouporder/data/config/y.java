package in.swiggy.grouporder.data.config;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class y implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f84478a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y yVar = new y();
        f84478a = yVar;
        l1 l1Var = new l1("in.swiggy.grouporder.data.config.JoinGroupHalfCard", yVar, 9);
        l1Var.k("loading_title", false);
        l1Var.k("primary_cta", false);
        l1Var.k("secondary_cta", false);
        l1Var.k("subtitle", false);
        l1Var.k("success_title", false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, false);
        l1Var.k("asset_type", false);
        l1Var.k("video_id", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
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
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    strM8 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    strM9 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new a0(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, strM9);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, a0Var.f84396a);
        bVarB.z(serialDescriptor, 1, a0Var.b);
        bVarB.z(serialDescriptor, 2, a0Var.f84397c);
        bVarB.z(serialDescriptor, 3, a0Var.f84398d);
        bVarB.z(serialDescriptor, 4, a0Var.f84399e);
        bVarB.z(serialDescriptor, 5, a0Var.f84400f);
        bVarB.z(serialDescriptor, 6, a0Var.f84401g);
        bVarB.z(serialDescriptor, 7, a0Var.f84402h);
        bVarB.z(serialDescriptor, 8, a0Var.f84403i);
        bVarB.c(serialDescriptor);
    }
}
