package in.swiggy.android.mndutils.crouton;

import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f57090a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f57090a = dVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.crouton.FtueConfigurationData", dVar, 3);
        l1Var.k("isEnabled", true);
        l1Var.k("frequencyCapping", true);
        l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{h.f88527a, j.x(o0.f88561a), j.x(z1.f88597a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        Integer num = null;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                num = (Integer) aVarB.n(serialDescriptor, 1, o0.f88561a, num);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, z2, num, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        String str = fVar.f57092c;
        Integer num = fVar.b;
        boolean z = fVar.f57091a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 1, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
