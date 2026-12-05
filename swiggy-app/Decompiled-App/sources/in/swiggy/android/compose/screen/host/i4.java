package in.swiggy.android.compose.screen.host;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i4 f35044a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i4 i4Var = new i4();
        f35044a = i4Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("gift_card_orders", i4Var, 3);
        l1Var.k("orderId", true);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, com.facebook.appevents.j.x(z1Var), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String str = null;
        String strM2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM2 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new GiftCardOrdersRoute(i2, strM, str, strM2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj;
        giftCardOrdersRoute.getClass();
        String str = giftCardOrdersRoute.f33929c;
        String str2 = giftCardOrdersRoute.b;
        String str3 = giftCardOrdersRoute.f33928a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.z(serialDescriptor, 0, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 2, str);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                bVarB.z(serialDescriptor, 2, str);
            }
        }
        bVarB.c(serialDescriptor);
    }
}
