package in.swiggy.android.mndutils.datamodel;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f57118a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f57118a = cVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.datamodel.LabelViewAttributes", cVar, 4);
        l1Var.k(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, true);
        l1Var.k("y", true);
        l1Var.k(ComposeSessionReplayConstants.CSS.WIDTH, true);
        l1Var.k(ComposeSessionReplayConstants.CSS.HEIGHT, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, o0Var, o0Var};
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
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK2 = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                iK3 = aVarB.k(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK4 = aVarB.k(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new LabelViewAttributes(i2, iK, iK2, iK3, iK4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        LabelViewAttributes labelViewAttributes = (LabelViewAttributes) obj;
        labelViewAttributes.getClass();
        int i2 = labelViewAttributes.f57104d;
        int i3 = labelViewAttributes.f57103c;
        int i4 = labelViewAttributes.b;
        int i5 = labelViewAttributes.f57102a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i5 != 0) {
            bVarB.u(0, i5, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i4 != 0) {
            bVarB.u(1, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i3 != 0) {
            bVarB.u(2, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(3, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
