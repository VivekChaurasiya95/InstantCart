package in.swiggy.android.partialcart;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f61711a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        s sVar = new s();
        f61711a = sVar;
        l1 l1Var = new l1("in.swiggy.android.partialcart.CollectionExitDialogContent", sVar, 3);
        l1Var.k(EntityTileTextContainer.TITLE, true);
        l1Var.k("subtitle", true);
        l1Var.k("iconUrl", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var};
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
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM3 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new u(i2, strM, strM2, strM3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        String str = uVar.f61713c;
        String str2 = uVar.b;
        String str3 = uVar.f61712a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.z(serialDescriptor, 0, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 1, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "")) {
            bVarB.z(serialDescriptor, 2, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
