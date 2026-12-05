package in.swiggy.android.swiggylynx.plugin.tns;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class TnsIngestionPayload$$serializer implements f0 {

    @NotNull
    public static final TnsIngestionPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        TnsIngestionPayload$$serializer tnsIngestionPayload$$serializer = new TnsIngestionPayload$$serializer();
        INSTANCE = tnsIngestionPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.tns.TnsIngestionPayload", tnsIngestionPayload$$serializer, 12);
        l1Var.k("googlePlayIntegrity", false);
        l1Var.k("isDxAppInstalled", false);
        l1Var.k("currentAppVersion", false);
        l1Var.k(FirebaseAnalytics.Param.LOCATION, false);
        l1Var.k("pinLocation", false);
        l1Var.k("ipAddress", false);
        l1Var.k("isRooted", false);
        l1Var.k("userAgent", false);
        l1Var.k("isOTPAutoRead", false);
        l1Var.k("deviceMake", false);
        l1Var.k(AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, false);
        l1Var.k("installerPackageName", false);
        descriptor = l1Var;
    }

    private TnsIngestionPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, in.swiggy.android.tejas.feature.tns.model.a.C0125a.INSTANCE, z1Var, hVar, j.x(z1Var), j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final TnsIngestionPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        Boolean bool = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        in.swiggy.android.tejas.feature.tns.model.a aVar = null;
        String strM5 = null;
        boolean z2 = false;
        String str4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM = strM;
                    z = false;
                    strM = strM;
                    break;
                case 0:
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    z = z;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    z = z;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    z = z;
                    break;
                case 4:
                    aVar = (in.swiggy.android.tejas.feature.tns.model.a) aVarB.x(serialDescriptor, 4, in.swiggy.android.tejas.feature.tns.model.a.C0125a.INSTANCE, aVar);
                    i2 |= 16;
                    z = z;
                    strM = strM;
                    break;
                case 5:
                    strM5 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    z = z;
                    break;
                case 6:
                    z2 = aVarB.z(serialDescriptor, 6);
                    i2 |= 64;
                    z = z;
                    break;
                case 7:
                    str4 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str4);
                    i2 |= 128;
                    z = z;
                    strM = strM;
                    break;
                case 8:
                    bool = (Boolean) aVarB.n(serialDescriptor, 8, h.f88527a, bool);
                    i2 |= 256;
                    z = z;
                    strM = strM;
                    break;
                case 9:
                    str3 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str3);
                    i2 |= 512;
                    z = z;
                    strM = strM;
                    break;
                case 10:
                    str2 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str2);
                    i2 |= 1024;
                    z = z;
                    strM = strM;
                    break;
                case 11:
                    str = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    strM = strM;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new TnsIngestionPayload(i2, strM, strM2, strM3, strM4, aVar, strM5, z2, str4, bool, str3, str2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull TnsIngestionPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        TnsIngestionPayload.a(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
