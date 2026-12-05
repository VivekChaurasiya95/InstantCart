package in.swiggy.koordinates.compass.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f84820a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f84820a = aVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.analytics.AddressAttribute", aVar, 6);
        l1Var.k("id", true);
        l1Var.k("lat", true);
        l1Var.k("lng", true);
        l1Var.k(FirebaseAnalytics.Param.SCORE, true);
        l1Var.k("rank", true);
        l1Var.k("nudge-flag", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1.f88597a);
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(xVar), com.facebook.appevents.j.x(o0.f88561a), com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        Double d2 = null;
        Double d3 = null;
        Double d4 = null;
        Integer num = null;
        Boolean bool = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    d2 = (Double) aVarB.n(serialDescriptor, 1, x.f88583a, d2);
                    i2 |= 2;
                    break;
                case 2:
                    d3 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d3);
                    i2 |= 4;
                    break;
                case 3:
                    d4 = (Double) aVarB.n(serialDescriptor, 3, x.f88583a, d4);
                    i2 |= 8;
                    break;
                case 4:
                    num = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num);
                    i2 |= 16;
                    break;
                case 5:
                    bool = (Boolean) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        c cVar = new c();
        if ((i2 & 1) == 0) {
            cVar.f84821a = null;
        } else {
            cVar.f84821a = str;
        }
        if ((i2 & 2) == 0) {
            cVar.b = dValueOf;
        } else {
            cVar.b = d2;
        }
        if ((i2 & 4) == 0) {
            cVar.f84822c = dValueOf;
        } else {
            cVar.f84822c = d3;
        }
        if ((i2 & 8) == 0) {
            cVar.f84823d = dValueOf;
        } else {
            cVar.f84823d = d4;
        }
        if ((i2 & 16) == 0) {
            cVar.f84824e = -1;
        } else {
            cVar.f84824e = num;
        }
        if ((i2 & 32) == 0) {
            cVar.f84825f = null;
            return cVar;
        }
        cVar.f84825f = bool;
        return cVar;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Integer num;
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (bVarB.o(serialDescriptor) || cVar.f84821a != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, cVar.f84821a);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar.b, dValueOf)) {
            bVarB.i(serialDescriptor, 1, x.f88583a, cVar.b);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar.f84822c, dValueOf)) {
            bVarB.i(serialDescriptor, 2, x.f88583a, cVar.f84822c);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar.f84823d, dValueOf)) {
            bVarB.i(serialDescriptor, 3, x.f88583a, cVar.f84823d);
        }
        if (bVarB.o(serialDescriptor) || (num = cVar.f84824e) == null || num.intValue() != -1) {
            bVarB.i(serialDescriptor, 4, o0.f88561a, cVar.f84824e);
        }
        if (bVarB.o(serialDescriptor) || cVar.f84825f != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.h.f88527a, cVar.f84825f);
        }
        bVarB.c(serialDescriptor);
    }
}
