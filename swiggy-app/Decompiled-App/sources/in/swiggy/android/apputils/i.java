package in.swiggy.android.apputils;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f30338a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i iVar = new i();
        f30338a = iVar;
        l1 l1Var = new l1("in.swiggy.android.apputils.IMRatingConfig", iVar, 4);
        l1Var.k("track_delay", true);
        l1Var.k("eligible_orders_interval", true);
        l1Var.k(EntityTileTextContainer.TITLE, true);
        l1Var.k("subtitle", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{v0.f88578a, o0.f88561a, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        long jG = 0;
        String strM = null;
        String strM2 = null;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                jG = aVarB.g(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                iK = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM2 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new k(i2, jG, iK, strM, strM2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        String str = kVar.f30341d;
        String str2 = kVar.f30340c;
        int i2 = kVar.b;
        long j2 = kVar.f30339a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || j2 != 5) {
            bVarB.F(serialDescriptor, 0, j2);
        }
        if (bVarB.o(serialDescriptor) || i2 != 5) {
            bVarB.u(1, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "Like Instamart?")) {
            bVarB.z(serialDescriptor, 2, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "Mind giving us some feedback!")) {
            bVarB.z(serialDescriptor, 3, str);
        }
        bVarB.c(serialDescriptor);
    }
}
