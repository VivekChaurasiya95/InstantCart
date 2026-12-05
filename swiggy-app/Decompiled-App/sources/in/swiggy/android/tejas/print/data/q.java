package in.swiggy.android.tejas.print.data;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final q INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        q qVar = new q();
        INSTANCE = qVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.print.data.PreSignedUrlResponseModel", qVar, 4);
        l1Var.k("id", false);
        l1Var.k(PaymentConstants.URL, false);
        l1Var.k("docId", false);
        l1Var.k("headers", true);
        descriptor = l1Var;
    }

    private q() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x((KSerializer) s.$childSerializers[3].getF87262a());
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, kSerializerX};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = s.$childSerializers;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        Map map = null;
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
                map = (Map) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), map);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new s(i2, strM, strM2, strM3, map);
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
        s.f(sVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
