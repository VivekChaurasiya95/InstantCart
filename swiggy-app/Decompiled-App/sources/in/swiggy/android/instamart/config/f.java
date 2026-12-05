package in.swiggy.android.instamart.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f53414a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f53414a = fVar;
        l1 l1Var = new l1("in.swiggy.android.instamart.config.IMDifferentialAssortmentBrandingConfig.IMReelConfig", fVar, 6);
        l1Var.k("shimmerTitle", true);
        l1Var.k("shimmerIconId", true);
        l1Var.k("shimmerIconWidth", true);
        l1Var.k("shimmerIconHeight", true);
        l1Var.k("shimmerIconToTitleSpacing", true);
        l1Var.k("errorIconToTitleSpacing", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, kSerializerX2, com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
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
                    num = (Integer) aVarB.n(serialDescriptor, 2, o0.f88561a, num);
                    i2 |= 4;
                    break;
                case 3:
                    num2 = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num2);
                    i2 |= 8;
                    break;
                case 4:
                    num3 = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num3);
                    i2 |= 16;
                    break;
                case 5:
                    num4 = (Integer) aVarB.n(serialDescriptor, 5, o0.f88561a, num4);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new h(i2, str, str2, num, num2, num3, num4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        Integer num = hVar.f53419f;
        Integer num2 = hVar.f53418e;
        Integer num3 = hVar.f53417d;
        Integer num4 = hVar.f53416c;
        String str = hVar.b;
        String str2 = hVar.f53415a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || num4 != null) {
            bVarB.i(serialDescriptor, 2, o0.f88561a, num4);
        }
        if (bVarB.o(serialDescriptor) || num3 != null) {
            bVarB.i(serialDescriptor, 3, o0.f88561a, num3);
        }
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 4, o0.f88561a, num2);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 5, o0.f88561a, num);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
