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
public final /* synthetic */ class z implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f33242a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        z zVar = new z();
        f33242a = zVar;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.MobileNumberInputDto", zVar, 2);
        l1Var.k(Constants.ScionAnalytics.PARAM_LABEL, true);
        l1Var.k(ComposeSessionReplayConstants.CSS.PLACEHOLDER, true);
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
        return new b0(i2, str, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        b0 b0Var = (b0) obj;
        b0Var.getClass();
        String str = b0Var.b;
        String str2 = b0Var.f33194a;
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
