package in.swiggy.android.compose.instamart.giftcard.customization.data;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f33240a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        w wVar = new w();
        f33240a = wVar;
        l1 l1Var = new l1("in.swiggy.android.compose.instamart.giftcard.customization.data.ItemStyleDto", wVar, 2);
        l1Var.k(ComposeSessionReplayConstants.CSS.WIDTH, true);
        l1Var.k(ComposeSessionReplayConstants.CSS.HEIGHT, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        h hVar = h.f33206a;
        return new KSerializer[]{com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        j jVar = null;
        j jVar2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                jVar = (j) aVarB.n(serialDescriptor, 0, h.f33206a, jVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                jVar2 = (j) aVarB.n(serialDescriptor, 1, h.f33206a, jVar2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new y(i2, jVar, jVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        y yVar = (y) obj;
        yVar.getClass();
        j jVar = yVar.b;
        j jVar2 = yVar.f33241a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || jVar2 != null) {
            bVarB.i(serialDescriptor, 0, h.f33206a, jVar2);
        }
        if (bVarB.o(serialDescriptor) || jVar != null) {
            bVarB.i(serialDescriptor, 1, h.f33206a, jVar);
        }
        bVarB.c(serialDescriptor);
    }
}
