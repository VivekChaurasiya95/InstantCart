package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f85014a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f85014a = aVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.reverseGeocode.api.data.Geometry", aVar, 3);
        l1Var.k(FirebaseAnalytics.Param.LOCATION, true);
        l1Var.k("location_type", true);
        l1Var.k("viewport", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(q.f85034a), com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x(e.f85017a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        s sVar = null;
        String str = null;
        g gVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                sVar = (s) aVarB.n(serialDescriptor, 0, q.f85034a, sVar);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                gVar = (g) aVarB.n(serialDescriptor, 2, e.f85017a, gVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, sVar, str, gVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        g gVar = cVar.f85016c;
        String str = cVar.b;
        s sVar = cVar.f85015a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || sVar != null) {
            bVarB.i(serialDescriptor, 0, q.f85034a, sVar);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || gVar != null) {
            bVarB.i(serialDescriptor, 2, e.f85017a, gVar);
        }
        bVarB.c(serialDescriptor);
    }
}
