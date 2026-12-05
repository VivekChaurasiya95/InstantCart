package in.swiggy.android.compass.reverseGeocode;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33085a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f33085a = eVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.PoiComponent", eVar, 4);
        l1Var.k("id", false);
        l1Var.k("name", false);
        l1Var.k("component_type", false);
        l1Var.k("geometry", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x(h.f33089a);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, kSerializerX};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        j jVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM3 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                jVar = (j) aVarB.n(serialDescriptor, 3, h.f33089a, jVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new g(i2, strM, strM2, strM3, jVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = gVar.f33086a;
        j jVar = gVar.f33088d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, gVar.b);
        bVarB.z(serialDescriptor, 2, gVar.f33087c);
        if (bVarB.o(serialDescriptor) || jVar != null) {
            bVarB.i(serialDescriptor, 3, h.f33089a, jVar);
        }
        bVarB.c(serialDescriptor);
    }
}
