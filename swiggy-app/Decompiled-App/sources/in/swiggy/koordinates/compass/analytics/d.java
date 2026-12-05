package in.swiggy.koordinates.compass.analytics;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f84826a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f84826a = dVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.analytics.GpsOffLocationAttributes", dVar, 5);
        l1Var.k("last_order_id", true);
        l1Var.k("xp-flag", true);
        l1Var.k("last_order_instance_id", true);
        l1Var.k("last_delivered_address_id", true);
        l1Var.k("last_order_final_address_info", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(a.f84820a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        c cVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                i2 |= 2;
            } else if (iO == 2) {
                str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                i2 |= 4;
            } else if (iO == 3) {
                str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                cVar = (c) aVarB.n(serialDescriptor, 4, a.f84820a, cVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        f fVar = new f();
        if ((i2 & 1) == 0) {
            fVar.f84827a = null;
        } else {
            fVar.f84827a = str;
        }
        if ((i2 & 2) == 0) {
            fVar.b = null;
        } else {
            fVar.b = str2;
        }
        if ((i2 & 4) == 0) {
            fVar.f84828c = null;
        } else {
            fVar.f84828c = str3;
        }
        if ((i2 & 8) == 0) {
            fVar.f84829d = null;
        } else {
            fVar.f84829d = str4;
        }
        if ((i2 & 16) == 0) {
            fVar.f84830e = null;
            return fVar;
        }
        fVar.f84830e = cVar;
        return fVar;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        c cVar = fVar.f84830e;
        String str = fVar.f84829d;
        String str2 = fVar.f84828c;
        String str3 = fVar.b;
        String str4 = fVar.f84827a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || cVar != null) {
            bVarB.i(serialDescriptor, 4, a.f84820a, cVar);
        }
        bVarB.c(serialDescriptor);
    }
}
