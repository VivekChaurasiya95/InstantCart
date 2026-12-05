package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f33225a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        o oVar = new o();
        f33225a = oVar;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.GiftCardMessageDto", oVar, 3);
        l1Var.k("max_length", true);
        l1Var.l(new d(new String[]{"maxLength"}));
        l1Var.k("show_shuffle", true);
        l1Var.l(new d(new String[]{"showShuffle"}));
        l1Var.k("is_optional", true);
        l1Var.l(new d(new String[]{"isOptional"}));
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                z2 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z3 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new q(i2, iK, z2, z3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        q qVar = (q) obj;
        qVar.getClass();
        boolean z = qVar.f33228c;
        boolean z2 = qVar.b;
        int i2 = qVar.f33227a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(0, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 1, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 2, z);
        }
        bVarB.c(serialDescriptor);
    }
}
