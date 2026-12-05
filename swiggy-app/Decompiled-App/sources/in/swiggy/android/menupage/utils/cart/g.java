package in.swiggy.android.menupage.utils.cart;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f56761a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f56761a = gVar;
        l1 l1Var = new l1("in.swiggy.android.menupage.utils.cart.CartPrefetchWpConfigRaw", gVar, 5);
        l1Var.k("enabled", true);
        l1Var.k("cache_ttl_ms", true);
        l1Var.k("debounce_ms", true);
        l1Var.k("network_gating_enabled", true);
        l1Var.k("network_gating_speed", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        n nVar = n.f88699a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, com.facebook.appevents.j.x(nVar), com.facebook.appevents.j.x(nVar)};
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
        kotlinx.serialization.json.l lVar = null;
        kotlinx.serialization.json.l lVar2 = null;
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
                lVar = (kotlinx.serialization.json.l) aVarB.n(serialDescriptor, 3, n.f88699a, lVar);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                lVar2 = (kotlinx.serialization.json.l) aVarB.n(serialDescriptor, 4, n.f88699a, lVar2);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(i2, str, str2, str3, lVar, lVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.json.l lVar = iVar.f56765e;
        kotlinx.serialization.json.l lVar2 = iVar.f56764d;
        String str = iVar.f56763c;
        String str2 = iVar.b;
        String str3 = iVar.f56762a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || lVar2 != null) {
            bVarB.i(serialDescriptor, 3, n.f88699a, lVar2);
        }
        if (bVarB.o(serialDescriptor) || lVar != null) {
            bVarB.i(serialDescriptor, 4, n.f88699a, lVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
