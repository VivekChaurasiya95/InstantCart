package in.swiggy.android.tejas.print.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final b0 INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b0 b0Var = new b0();
        INSTANCE = b0Var;
        l1 l1Var = new l1("in.swiggy.android.tejas.print.data.UploadMediaResponse", b0Var, 3);
        l1Var.k("success", false);
        l1Var.k("message", false);
        l1Var.k("fileUrl", false);
        descriptor = l1Var;
    }

    private b0() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, z1Var, com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String str = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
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
        return new d0(i2, strM, str, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        d0.a(d0Var, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
