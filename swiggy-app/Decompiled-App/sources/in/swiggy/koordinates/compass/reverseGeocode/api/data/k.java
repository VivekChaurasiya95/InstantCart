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
public final /* synthetic */ class k implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f85023a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k kVar = new k();
        f85023a = kVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.reverseGeocode.api.data.RgComponents", kVar, 4);
        l1Var.k("bounds", true);
        l1Var.k("long_name", true);
        l1Var.k("short_name", true);
        l1Var.k("types", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = m.f85024e;
        KSerializer kSerializerX = com.facebook.appevents.j.x((KSerializer) lazyArr[0].getF87262a());
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x((KSerializer) lazyArr[3].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = m.f85024e;
        boolean z = true;
        int i2 = 0;
        List list = null;
        String str = null;
        String str2 = null;
        List list2 = null;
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
                str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list2 = (List) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list2);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new m(i2, list, str, str2, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        List list = mVar.f85027d;
        String str = mVar.f85026c;
        String str2 = mVar.b;
        List list2 = mVar.f85025a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = m.f85024e;
        if (bVarB.o(serialDescriptor) || list2 != null) {
            bVarB.i(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }
}
