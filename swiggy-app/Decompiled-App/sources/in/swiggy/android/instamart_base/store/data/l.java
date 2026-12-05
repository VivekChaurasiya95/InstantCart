package in.swiggy.android.instamart_base.store.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f54230a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        l lVar = new l();
        f54230a = lVar;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.store.data.Nudge", lVar, 6);
        l1Var.k("message", false);
        l1Var.k("logoId", false);
        l1Var.k("threshold", false);
        l1Var.k("frequency", false);
        l1Var.k("timeout", false);
        l1Var.k("cta", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(x.f88583a);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(a.f54210a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        Double d2 = null;
        Integer num = null;
        Integer num2 = null;
        CTA cta = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    d2 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d2);
                    i2 |= 4;
                    break;
                case 3:
                    num = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num);
                    i2 |= 8;
                    break;
                case 4:
                    num2 = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num2);
                    i2 |= 16;
                    break;
                case 5:
                    cta = (CTA) aVarB.n(serialDescriptor, 5, a.f54210a, cta);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new n(i2, str, str2, d2, num, num2, cta);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        n.c(nVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
