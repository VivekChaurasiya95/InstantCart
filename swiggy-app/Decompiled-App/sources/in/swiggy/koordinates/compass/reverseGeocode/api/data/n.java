package in.swiggy.koordinates.compass.reverseGeocode.api.data;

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

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f85028a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n nVar = new n();
        f85028a = nVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.reverseGeocode.api.data.RgData", nVar, 5);
        l1Var.k("address_components", true);
        l1Var.k("formatted_address", true);
        l1Var.k("geometry", true);
        l1Var.k("place_id", true);
        l1Var.k("place_type", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = p.f85029f;
        KSerializer kSerializerX = com.facebook.appevents.j.x((KSerializer) lazyArr[0].getF87262a());
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(a.f85014a), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = p.f85029f;
        boolean z = true;
        int i2 = 0;
        List list = null;
        String str = null;
        c cVar = null;
        String str2 = null;
        PlaceType placeType = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else if (iO == 2) {
                cVar = (c) aVarB.n(serialDescriptor, 2, a.f85014a, cVar);
                i2 |= 4;
            } else if (iO == 3) {
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                placeType = (PlaceType) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), placeType);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new p(i2, list, str, cVar, str2, placeType);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        PlaceType placeType = pVar.f85033e;
        String str = pVar.f85032d;
        c cVar = pVar.f85031c;
        String str2 = pVar.b;
        List list = pVar.f85030a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = p.f85029f;
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || cVar != null) {
            bVarB.i(serialDescriptor, 2, a.f85014a, cVar);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || placeType != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), placeType);
        }
        bVarB.c(serialDescriptor);
    }
}
