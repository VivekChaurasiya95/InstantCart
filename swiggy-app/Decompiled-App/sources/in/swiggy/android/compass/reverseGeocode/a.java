package in.swiggy.android.compass.reverseGeocode;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33079a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f33079a = aVar;
        l1 l1Var = new l1("in.swiggy.android.compass.reverseGeocode.Geometry", aVar, 3);
        l1Var.k(FirebaseAnalytics.Param.LOCATION, false);
        l1Var.k("location_type", true);
        l1Var.k("viewport", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{x.f33111a, com.facebook.appevents.j.x(z1.f88597a), k.f33091a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        z zVar = null;
        String str = null;
        m mVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                zVar = (z) aVarB.x(serialDescriptor, 0, x.f33111a, zVar);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                mVar = (m) aVarB.x(serialDescriptor, 2, k.f33091a, mVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, zVar, str, mVar);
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
        x xVar = x.f33111a;
        z zVar = cVar.f33081a;
        String str = cVar.b;
        bVarB.C(serialDescriptor, 0, xVar, zVar);
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str);
        }
        bVarB.C(serialDescriptor, 2, k.f33091a, cVar.f33082c);
        bVarB.c(serialDescriptor);
    }
}
