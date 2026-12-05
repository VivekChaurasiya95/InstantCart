package in.swiggy.android.compose.instamart.giftcard.customization.data;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f33211a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i0 i0Var = new i0();
        f33211a = i0Var;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.TextInputDto", i0Var, 4);
        l1Var.k(Constants.ScionAnalytics.PARAM_LABEL, true);
        l1Var.k(ComposeSessionReplayConstants.CSS.PLACEHOLDER, true);
        l1Var.k("input_type", true);
        l1Var.l(new d(new String[]{"inputType"}));
        l1Var.k("is_optional", true);
        l1Var.l(new d(new String[]{"isOptional"}));
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                i2 |= 2;
            } else if (iO == 2) {
                str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z2 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new k0(str, str2, i2, str3, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        boolean z = k0Var.f33217d;
        String str = k0Var.f33216c;
        String str2 = k0Var.b;
        String str3 = k0Var.f33215a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }
}
