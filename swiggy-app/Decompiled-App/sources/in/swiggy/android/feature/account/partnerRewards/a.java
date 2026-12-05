package in.swiggy.android.feature.account.partnerRewards;

import com.facebook.appevents.j;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f47616a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f47616a = aVar;
        l1 l1Var = new l1("in.swiggy.android.feature.account.partnerRewards.PartnerRewardsConfig", aVar, 4);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("subtitle", false);
        l1Var.k("newTagValid", false);
        l1Var.k("deeplink", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, h.f88527a, j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        String str = null;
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
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(strM, strM2, i2, str, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = cVar.f47617a;
        String str2 = cVar.f47619d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, cVar.b);
        bVarB.y(serialDescriptor, 2, cVar.f47618c);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
