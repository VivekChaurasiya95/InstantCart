package in.swiggy.android.nux.loginsignup;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f60706a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h hVar = new h();
        f60706a = hVar;
        l1 l1Var = new l1("in.swiggy.android.nux.loginsignup.LoginSignupScreenConfiguration", hVar, 7);
        l1Var.k("phoneNumberScreen", false);
        l1Var.k("otpScreen", false);
        l1Var.k("userNameScreen", false);
        l1Var.k("locationRationaleBottomSheet", false);
        l1Var.k("genericErrorDialog", false);
        l1Var.k("sessionExpiredDialog", false);
        l1Var.k("noNetworkDialog", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        a aVar = a.f60642a;
        return new KSerializer[]{q.f60799a, k.f60719a, f0.f60662a, d.f60650a, aVar, aVar, aVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        s sVar = null;
        m mVar = null;
        h0 h0Var = null;
        f fVar = null;
        c cVar = null;
        c cVar2 = null;
        c cVar3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    sVar = (s) aVarB.x(serialDescriptor, 0, q.f60799a, sVar);
                    i2 |= 1;
                    break;
                case 1:
                    mVar = (m) aVarB.x(serialDescriptor, 1, k.f60719a, mVar);
                    i2 |= 2;
                    break;
                case 2:
                    h0Var = (h0) aVarB.x(serialDescriptor, 2, f0.f60662a, h0Var);
                    i2 |= 4;
                    break;
                case 3:
                    fVar = (f) aVarB.x(serialDescriptor, 3, d.f60650a, fVar);
                    i2 |= 8;
                    break;
                case 4:
                    cVar = (c) aVarB.x(serialDescriptor, 4, a.f60642a, cVar);
                    i2 |= 16;
                    break;
                case 5:
                    cVar2 = (c) aVarB.x(serialDescriptor, 5, a.f60642a, cVar2);
                    i2 |= 32;
                    break;
                case 6:
                    cVar3 = (c) aVarB.x(serialDescriptor, 6, a.f60642a, cVar3);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new j(i2, sVar, mVar, h0Var, fVar, cVar, cVar2, cVar3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, q.f60799a, jVar.f60713a);
        bVarB.C(serialDescriptor, 1, k.f60719a, jVar.b);
        bVarB.C(serialDescriptor, 2, f0.f60662a, jVar.f60714c);
        bVarB.C(serialDescriptor, 3, d.f60650a, jVar.f60715d);
        a aVar = a.f60642a;
        bVarB.C(serialDescriptor, 4, aVar, jVar.f60716e);
        bVarB.C(serialDescriptor, 5, aVar, jVar.f60717f);
        bVarB.C(serialDescriptor, 6, aVar, jVar.f60718g);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
