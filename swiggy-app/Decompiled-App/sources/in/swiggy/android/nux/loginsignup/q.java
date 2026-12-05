package in.swiggy.android.nux.loginsignup;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f60799a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        q qVar = new q();
        f60799a = qVar;
        l1 l1Var = new l1("in.swiggy.android.nux.loginsignup.PhoneNumberScreen", qVar, 6);
        l1Var.k("progressText", false);
        l1Var.k(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("button", false);
        l1Var.k("error", false);
        l1Var.k("phoneNumberField", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, t.f60821a, z1Var};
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
        String strM4 = null;
        v vVar = null;
        String strM5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    vVar = (v) aVarB.x(serialDescriptor, 4, t.f60821a, vVar);
                    i2 |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new s(i2, strM, strM2, strM3, strM4, vVar, strM5);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, sVar.f60800a);
        bVarB.z(serialDescriptor, 1, sVar.b);
        bVarB.z(serialDescriptor, 2, sVar.f60801c);
        bVarB.z(serialDescriptor, 3, sVar.f60802d);
        bVarB.C(serialDescriptor, 4, t.f60821a, sVar.f60803e);
        bVarB.z(serialDescriptor, 5, sVar.f60804f);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
