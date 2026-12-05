package in.swiggy.android.pnrscan_kit;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f62233a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f62233a = fVar;
        l1 l1Var = new l1("in.swiggy.android.pnrscan_kit.OcrConfig", fVar, 2);
        l1Var.k("enabled", true);
        l1Var.k("threshold", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, e0.f88518a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        float fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fS = aVarB.s(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new h(i2, fS, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        float f2 = hVar.b;
        boolean z = hVar.f62234a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, 0.6f) != 0) {
            bVarB.t(serialDescriptor, 1, f2);
        }
        bVarB.c(serialDescriptor);
    }
}
