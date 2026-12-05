package in.swiggy.android.compass.reverseGeocode;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f33093a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n nVar = new n();
        f33093a = nVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.ReverseGeocodeData", nVar, 5);
        l1Var.k("address_components", false);
        l1Var.k("formatted_address", false);
        l1Var.k("geometry", false);
        l1Var.k("place_id", false);
        l1Var.k("place_type", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{p.f33094f[0].getF87262a(), z1Var, a.f33079a, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = p.f33094f;
        boolean z = true;
        int i2 = 0;
        List list = null;
        String strM = null;
        c cVar = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                cVar = (c) aVarB.x(serialDescriptor, 2, a.f33079a, cVar);
                i2 |= 4;
            } else if (iO == 3) {
                strM2 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM3 = aVarB.m(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new p(i2, list, strM, cVar, strM2, strM3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) p.f33094f[0].getF87262a(), pVar.f33095a);
        bVarB.z(serialDescriptor, 1, pVar.b);
        bVarB.C(serialDescriptor, 2, a.f33079a, pVar.f33096c);
        bVarB.z(serialDescriptor, 3, pVar.f33097d);
        bVarB.z(serialDescriptor, 4, pVar.f33098e);
        bVarB.c(serialDescriptor);
    }
}
