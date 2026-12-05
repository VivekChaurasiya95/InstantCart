package in.swiggy.android.overlays.groupOrderCrouton.ui;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f61380a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f61380a = cVar;
        l1 l1Var = new l1("in.swiggy.android.overlays.groupOrderCrouton.ui.GroupCartVisibilityConditions", cVar, 4);
        l1Var.k("shouldBeVisible", false);
        l1Var.k("bottomBarTab", false);
        l1Var.k("loggedIn", false);
        l1Var.k("splashEnded", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        h hVar = h.f88527a;
        return new KSerializer[]{hVar, z1.f88597a, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        String strM = null;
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
            } else if (iO == 2) {
                z3 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z4 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new e(i2, z2, strM, z3, z4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.y(serialDescriptor, 0, eVar.f61381a);
        bVarB.z(serialDescriptor, 1, eVar.b);
        bVarB.y(serialDescriptor, 2, eVar.f61382c);
        bVarB.y(serialDescriptor, 3, eVar.f61383d);
        bVarB.c(serialDescriptor);
    }
}
