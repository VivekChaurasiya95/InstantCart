package in.swiggy.android.compose.instamart.giftcard.customization.data;

import com.google.firebase.messaging.Constants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f33226a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        o0 o0Var = new o0();
        f33226a = o0Var;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.ThemeMessageDto", o0Var, 2);
        l1Var.k(Constants.MessagePayloadKeys.MSGID_SERVER, true);
        l1Var.l(new d(new String[]{"messageId"}));
        l1Var.k("body_text", true);
        l1Var.l(new d(new String[]{"bodyText"}));
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new q0(i2, str, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        q0 q0Var = (q0) obj;
        q0Var.getClass();
        String str = q0Var.b;
        String str2 = q0Var.f33229a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
