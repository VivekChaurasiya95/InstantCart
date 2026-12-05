package in.swiggy.android.compass.reverseGeocode;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f33111a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        x xVar = new x();
        f33111a = xVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.RgLocation", xVar, 2);
        l1Var.k("lat", true);
        l1Var.k("lng", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.x xVar = kotlinx.serialization.internal.x.f88583a;
        return new KSerializer[]{com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Double d2 = null;
        Double d3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                d2 = (Double) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.x.f88583a, d2);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                d3 = (Double) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.x.f88583a, d3);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new z(i2, d2, d3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        Double d2 = zVar.b;
        Double d3 = zVar.f33112a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || d3 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.x.f88583a, d3);
        }
        if (bVarB.o(serialDescriptor) || d2 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.x.f88583a, d2);
        }
        bVarB.c(serialDescriptor);
    }
}
