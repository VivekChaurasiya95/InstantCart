package in.swiggy.android.compose.screen.host;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y4 f35929a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y4 y4Var = new y4();
        f35929a = y4Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("instamart_discovery_landing", y4Var, 3);
        l1Var.k("entity", false);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{w4.f35823a, com.facebook.appevents.j.x(z1Var), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = null;
        String str = null;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                instamartDiscoveryLandingEntity = (InstamartDiscoveryLandingEntity) aVarB.x(serialDescriptor, 0, w4.f35823a, instamartDiscoveryLandingEntity);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartDiscoveryLandingRoute(i2, instamartDiscoveryLandingEntity, str, strM);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) obj;
        instamartDiscoveryLandingRoute.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        w4 w4Var = w4.f35823a;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = instamartDiscoveryLandingRoute.f33951a;
        String str = instamartDiscoveryLandingRoute.f33952c;
        String str2 = instamartDiscoveryLandingRoute.b;
        bVarB.C(serialDescriptor, 0, w4Var, instamartDiscoveryLandingEntity);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 2, str);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                bVarB.z(serialDescriptor, 2, str);
            }
        }
        bVarB.c(serialDescriptor);
    }
}
