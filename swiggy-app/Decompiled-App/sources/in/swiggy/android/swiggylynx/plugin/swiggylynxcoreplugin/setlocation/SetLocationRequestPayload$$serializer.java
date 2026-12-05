package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.setlocation;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/setlocation/SetLocationRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class SetLocationRequestPayload$$serializer implements f0 {

    @NotNull
    public static final SetLocationRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        SetLocationRequestPayload$$serializer setLocationRequestPayload$$serializer = new SetLocationRequestPayload$$serializer();
        INSTANCE = setLocationRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.setlocation.SetLocationRequestPayload", setLocationRequestPayload$$serializer, 18);
        l1Var.k("lat", false);
        l1Var.k("lng", false);
        l1Var.k(b.CITY, false);
        l1Var.k(EntityTileTextContainer.AREA, false);
        l1Var.k("address", false);
        l1Var.k("addressType", true);
        l1Var.k("id", true);
        l1Var.k("deliveryLocation", true);
        l1Var.k("mainText", true);
        l1Var.k("landmark", true);
        l1Var.k("isDeleted", true);
        l1Var.k("annotation", true);
        l1Var.k("flatNo", true);
        l1Var.k("reverseGeoCodeFailed", true);
        l1Var.k("default", true);
        l1Var.k("sortScore", true);
        l1Var.k("name", true);
        l1Var.k(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, true);
        descriptor = l1Var;
    }

    private SetLocationRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        KSerializer kSerializerX4 = j.x(z1Var);
        KSerializer kSerializerX5 = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x(z1Var);
        KSerializer kSerializerX8 = j.x(o0Var);
        KSerializer kSerializerX9 = j.x(z1Var);
        KSerializer kSerializerX10 = j.x(z1Var);
        x xVar = x.f88583a;
        return new KSerializer[]{xVar, xVar, z1Var, z1Var, z1Var, kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, o0Var, kSerializerX6, kSerializerX7, o0Var, o0Var, kSerializerX8, kSerializerX9, kSerializerX10};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final SetLocationRequestPayload deserialize(@NotNull Decoder decoder) {
        int i2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        double dC = 0.0d;
        double dC2 = 0.0d;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i3 = 0;
        String str7 = null;
        Integer num = null;
        String str8 = null;
        String str9 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        boolean z = true;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM2 = strM2;
                    z = false;
                    strM2 = strM2;
                    break;
                case 0:
                    strM = strM;
                    strM2 = strM2;
                    dC = aVarB.C(serialDescriptor, 0);
                    i3 |= 1;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 1:
                    dC2 = aVarB.C(serialDescriptor, 1);
                    i3 |= 2;
                    strM = strM;
                    break;
                case 2:
                    strM = aVarB.m(serialDescriptor, 2);
                    i3 |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(serialDescriptor, 3);
                    i3 |= 8;
                    strM = strM;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i3 |= 16;
                    strM = strM;
                    break;
                case 5:
                    strM = strM;
                    strM2 = strM2;
                    str4 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str4);
                    i3 |= 32;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 6:
                    strM = strM;
                    strM2 = strM2;
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i3 |= 64;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 7:
                    strM = strM;
                    strM2 = strM2;
                    str5 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str5);
                    i3 |= 128;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 8:
                    strM = strM;
                    strM2 = strM2;
                    str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                    i3 |= 256;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 9:
                    strM = strM;
                    strM2 = strM2;
                    str = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str);
                    i3 |= 512;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 10:
                    iK = aVarB.k(serialDescriptor, 10);
                    i3 |= 1024;
                    strM = strM;
                    break;
                case 11:
                    strM = strM;
                    strM2 = strM2;
                    str3 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str3);
                    i3 |= Barcode.FORMAT_PDF417;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 12:
                    strM = strM;
                    strM2 = strM2;
                    str7 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str7);
                    i3 |= 4096;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 13:
                    iK2 = aVarB.k(serialDescriptor, 13);
                    i3 |= 8192;
                    strM = strM;
                    break;
                case 14:
                    iK3 = aVarB.k(serialDescriptor, 14);
                    i3 |= 16384;
                    strM = strM;
                    break;
                case 15:
                    num = (Integer) aVarB.n(serialDescriptor, 15, o0.f88561a, num);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 16:
                    str8 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str8);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 17:
                    str9 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str9);
                    i2 = 131072;
                    i3 |= i2;
                    strM = strM;
                    strM2 = strM2;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new SetLocationRequestPayload(i3, dC, dC2, strM, strM2, strM3, str4, str6, str5, str2, str, iK, str3, str7, iK2, iK3, num, str8, str9);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull SetLocationRequestPayload value) {
        String str;
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        double d2 = value.f65817a;
        String str2 = value.r;
        String str3 = value.q;
        Integer num = value.p;
        int i2 = value.o;
        int i3 = value.n;
        String str4 = value.f65828m;
        String str5 = value.f65827l;
        int i4 = value.f65826k;
        String str6 = value.f65825j;
        String str7 = value.f65824i;
        String str8 = value.f65823h;
        String str9 = value.f65822g;
        String str10 = value.f65821f;
        bVarB.E(serialDescriptor, 0, d2);
        bVarB.E(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65818c);
        bVarB.z(serialDescriptor, 3, value.f65819d);
        bVarB.z(serialDescriptor, 4, value.f65820e);
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || str9 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str9);
        }
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 8, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || i4 != 0) {
            bVarB.u(10, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || i3 != 0) {
            bVarB.u(13, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(14, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 15, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 16, z1.f88597a, str3);
        }
        if (!bVarB.o(serialDescriptor)) {
            str = str2;
            if (!Intrinsics.e(str, "")) {
            }
            bVarB.c(serialDescriptor);
        }
        str = str2;
        bVarB.i(serialDescriptor, 17, z1.f88597a, str);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
