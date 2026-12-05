package in.swiggy.android.pnrscan;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f62187a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f62187a = fVar;
        l1 l1Var = new l1("in.swiggy.android.pnrscan.IrctcPnrScanResponsePayload", fVar, 1);
        l1Var.k("pnr", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(z1.f88597a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new h(i2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        String str = hVar.f62188a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
