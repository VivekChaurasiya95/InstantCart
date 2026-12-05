package in.swiggy.koordinates.compass.analytics;

import android.os.Build;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f84834a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f84834a = jVar;
        l1 l1Var = new l1("in.swiggy.koordinates.compass.analytics.LocationCommonAttributes", jVar, 19);
        l1Var.k("gps-enabled", true);
        l1Var.k("gps-lat", true);
        l1Var.k("gps-long", true);
        l1Var.k("gps-inaccuracy-in-metres", true);
        l1Var.k("gps-stale-in-millis", true);
        l1Var.k("address-location-experiment", true);
        l1Var.k("default-address-logic", true);
        l1Var.k("app-session-id", true);
        l1Var.k("instance-id", true);
        l1Var.k("os-version", true);
        l1Var.k("splash-source", true);
        l1Var.k("prev-instance-id", true);
        l1Var.k("time-elapsed-in-mins", true);
        l1Var.k("location-different", true);
        l1Var.k("xp_flag_ds_model_gps_on", true);
        l1Var.k("xp_variant", true);
        l1Var.k("Trace_id", true);
        l1Var.k("defaulting_time_in_millis", true);
        l1Var.k("home_screen_load_time_in_millis", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(hVar);
        x xVar = x.f88583a;
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(xVar);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(xVar);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(xVar);
        KSerializer kSerializerX5 = com.facebook.appevents.j.x(v0.f88578a);
        KSerializer kSerializerX6 = com.facebook.appevents.j.x(hVar);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), o0.f88561a, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        Boolean bool;
        Boolean bool2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        Boolean bool3 = null;
        String str4 = null;
        int i3 = 0;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Boolean bool4 = null;
        String str10 = null;
        String str11 = null;
        int iK = 0;
        boolean z = true;
        Boolean bool5 = null;
        Double d2 = null;
        Double d3 = null;
        Double d4 = null;
        Long l2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    bool = bool5;
                    z = false;
                    str2 = str2;
                    str10 = str10;
                    bool5 = bool;
                    str = str;
                    break;
                case 0:
                    bool = (Boolean) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, bool5);
                    i3 |= 1;
                    str2 = str2;
                    bool4 = bool4;
                    str10 = str10;
                    bool5 = bool;
                    str = str;
                    break;
                case 1:
                    bool2 = bool4;
                    d2 = (Double) aVarB.n(serialDescriptor, 1, x.f88583a, d2);
                    i3 |= 2;
                    d3 = d3;
                    bool4 = bool2;
                    str10 = str10;
                    str = str;
                    break;
                case 2:
                    bool2 = bool4;
                    d3 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d3);
                    i3 |= 4;
                    bool4 = bool2;
                    str10 = str10;
                    str = str;
                    break;
                case 3:
                    bool2 = bool4;
                    d4 = (Double) aVarB.n(serialDescriptor, 3, x.f88583a, d4);
                    i3 |= 8;
                    bool4 = bool2;
                    str10 = str10;
                    str = str;
                    break;
                case 4:
                    bool2 = bool4;
                    l2 = (Long) aVarB.n(serialDescriptor, 4, v0.f88578a, l2);
                    i3 |= 16;
                    bool4 = bool2;
                    str10 = str10;
                    str = str;
                    break;
                case 5:
                    str = str;
                    str10 = str10;
                    bool4 = (Boolean) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.h.f88527a, bool4);
                    i3 |= 32;
                    str10 = str10;
                    str = str;
                    break;
                case 6:
                    str = str;
                    str10 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str10);
                    i3 |= 64;
                    bool4 = bool4;
                    str = str;
                    break;
                case 7:
                    bool4 = bool4;
                    str10 = str10;
                    str11 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str11);
                    i3 |= 128;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 8:
                    bool4 = bool4;
                    str10 = str10;
                    str4 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str4);
                    i3 |= 256;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 9:
                    iK = aVarB.k(serialDescriptor, 9);
                    i3 |= 512;
                    bool4 = bool4;
                    break;
                case 10:
                    bool4 = bool4;
                    str10 = str10;
                    str3 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str3);
                    i3 |= 1024;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 11:
                    bool4 = bool4;
                    str10 = str10;
                    str2 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str2);
                    i3 |= Barcode.FORMAT_PDF417;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 12:
                    bool4 = bool4;
                    str10 = str10;
                    str = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str);
                    i3 |= 4096;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 13:
                    bool4 = bool4;
                    str10 = str10;
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 13, kotlinx.serialization.internal.h.f88527a, bool3);
                    i3 |= 8192;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 14:
                    bool4 = bool4;
                    str10 = str10;
                    str5 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str5);
                    i3 |= 16384;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 15:
                    str6 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str6);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 16:
                    str7 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str7);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 17:
                    str8 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str8);
                    i2 = 131072;
                    i3 |= i2;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                case 18:
                    str9 = (String) aVarB.n(serialDescriptor, 18, z1.f88597a, str9);
                    i2 = 262144;
                    i3 |= i2;
                    bool4 = bool4;
                    str10 = str10;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str12 = str;
        String str13 = str10;
        aVarB.c(serialDescriptor);
        return new l(i3, bool5, d2, d3, d4, l2, bool4, str13, str11, str4, iK, str3, str2, str12, bool3, str5, str6, str7, str8, str9);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Long l2;
        l lVar = (l) obj;
        lVar.getClass();
        String str = lVar.q;
        String str2 = lVar.p;
        String str3 = lVar.o;
        Boolean bool = lVar.n;
        String str4 = lVar.f84846m;
        String str5 = lVar.f84845l;
        int i2 = lVar.f84843j;
        Boolean bool2 = lVar.f84839f;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (bVarB.o(serialDescriptor) || lVar.f84835a != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, lVar.f84835a);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar.b, dValueOf)) {
            bVarB.i(serialDescriptor, 1, x.f88583a, lVar.b);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar.f84836c, dValueOf)) {
            bVarB.i(serialDescriptor, 2, x.f88583a, lVar.f84836c);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar.f84837d, dValueOf)) {
            bVarB.i(serialDescriptor, 3, x.f88583a, lVar.f84837d);
        }
        if (bVarB.o(serialDescriptor) || (l2 = lVar.f84838e) == null || l2.longValue() != 0) {
            bVarB.i(serialDescriptor, 4, v0.f88578a, lVar.f84838e);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || lVar.f84840g != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, lVar.f84840g);
        }
        if (bVarB.o(serialDescriptor) || lVar.f84841h != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, lVar.f84841h);
        }
        if (bVarB.o(serialDescriptor) || lVar.f84842i != null) {
            bVarB.i(serialDescriptor, 8, z1.f88597a, lVar.f84842i);
        }
        if (bVarB.o(serialDescriptor) || i2 != Build.VERSION.SDK_INT) {
            bVarB.u(9, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || lVar.f84844k != null) {
            bVarB.i(serialDescriptor, 10, z1.f88597a, lVar.f84844k);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 13, kotlinx.serialization.internal.h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 14, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 15, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 16, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || lVar.r != null) {
            bVarB.i(serialDescriptor, 17, z1.f88597a, lVar.r);
        }
        if (bVarB.o(serialDescriptor) || lVar.s != null) {
            bVarB.i(serialDescriptor, 18, z1.f88597a, lVar.s);
        }
        bVarB.c(serialDescriptor);
    }
}
