package in.swiggy.android.compass.analytics;

import com.facebook.appevents.j;
import in.swiggy.koordinates.compass.analytics.a;
import in.swiggy.koordinates.compass.analytics.c;
import in.swiggy.koordinates.compass.analytics.l;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"in/swiggy/android/compass/analytics/LocationRefreshAttributes.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/compass/analytics/LocationRefreshAttributes;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class LocationRefreshAttributes$$serializer implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LocationRefreshAttributes$$serializer f33051a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        LocationRefreshAttributes$$serializer locationRefreshAttributes$$serializer = new LocationRefreshAttributes$$serializer();
        f33051a = locationRefreshAttributes$$serializer;
        l1 l1Var = new l1("in.swiggy.android.compass.analytics.LocationRefreshAttributes", locationRefreshAttributes$$serializer, 5);
        l1Var.k("defaulting-instance-id", true);
        l1Var.k("default-address-info", true);
        l1Var.k("gps-info-while-fetching", true);
        l1Var.k("updated-instance-id", true);
        l1Var.k("updated-address-info", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        a aVar = a.f84820a;
        return new KSerializer[]{kSerializerX, j.x(aVar), j.x(in.swiggy.koordinates.compass.analytics.j.f84834a), j.x(z1Var), j.x(aVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        c cVar = null;
        l lVar = null;
        String str2 = null;
        c cVar2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                cVar = (c) aVarB.n(serialDescriptor, 1, a.f84820a, cVar);
                i2 |= 2;
            } else if (iO == 2) {
                lVar = (l) aVarB.n(serialDescriptor, 2, in.swiggy.koordinates.compass.analytics.j.f84834a, lVar);
                i2 |= 4;
            } else if (iO == 3) {
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                cVar2 = (c) aVarB.n(serialDescriptor, 4, a.f84820a, cVar2);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        LocationRefreshAttributes locationRefreshAttributes = new LocationRefreshAttributes();
        if ((i2 & 1) == 0) {
            locationRefreshAttributes.f33047a = null;
        } else {
            locationRefreshAttributes.f33047a = str;
        }
        if ((i2 & 2) == 0) {
            locationRefreshAttributes.b = null;
        } else {
            locationRefreshAttributes.b = cVar;
        }
        if ((i2 & 4) == 0) {
            locationRefreshAttributes.f33048c = null;
        } else {
            locationRefreshAttributes.f33048c = lVar;
        }
        if ((i2 & 8) == 0) {
            locationRefreshAttributes.f33049d = null;
        } else {
            locationRefreshAttributes.f33049d = str2;
        }
        if ((i2 & 16) == 0) {
            locationRefreshAttributes.f33050e = null;
            return locationRefreshAttributes;
        }
        locationRefreshAttributes.f33050e = cVar2;
        return locationRefreshAttributes;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        LocationRefreshAttributes locationRefreshAttributes = (LocationRefreshAttributes) obj;
        locationRefreshAttributes.getClass();
        c cVar = locationRefreshAttributes.f33050e;
        String str = locationRefreshAttributes.f33049d;
        l lVar = locationRefreshAttributes.f33048c;
        c cVar2 = locationRefreshAttributes.b;
        String str2 = locationRefreshAttributes.f33047a;
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || cVar2 != null) {
            bVarB.i(serialDescriptor, 1, a.f84820a, cVar2);
        }
        if (bVarB.o(serialDescriptor) || lVar != null) {
            bVarB.i(serialDescriptor, 2, in.swiggy.koordinates.compass.analytics.j.f84834a, lVar);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || cVar != null) {
            bVarB.i(serialDescriptor, 4, a.f84820a, cVar);
        }
        bVarB.c(serialDescriptor);
    }
}
