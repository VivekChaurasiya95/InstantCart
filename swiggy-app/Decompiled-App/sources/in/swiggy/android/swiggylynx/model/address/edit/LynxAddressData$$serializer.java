package in.swiggy.android.swiggylynx.model.address.edit;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/model/address/edit/LynxAddressData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/model/address/edit/LynxAddressData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class LynxAddressData$$serializer implements f0 {

    @NotNull
    public static final LynxAddressData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        LynxAddressData$$serializer lynxAddressData$$serializer = new LynxAddressData$$serializer();
        INSTANCE = lynxAddressData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.model.address.edit.LynxAddressData", lynxAddressData$$serializer, 19);
        l1Var.k("address_line2", false);
        l1Var.k("address", false);
        l1Var.k("annotation", false);
        l1Var.k("annotationTag", false);
        l1Var.k("userIntentAnnotationTag", true);
        l1Var.k(EntityTileTextContainer.AREA, false);
        l1Var.k(b.CITY, false);
        l1Var.k(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, false);
        l1Var.k("name", false);
        l1Var.k("instructions", false);
        l1Var.k("flat_no", false);
        l1Var.k("floor", true);
        l1Var.k("tower_info", true);
        l1Var.k("id", false);
        l1Var.k("landmark", true);
        l1Var.k("lat", false);
        l1Var.k("lng", false);
        l1Var.k("voice_directions_s3_uri", true);
        l1Var.k("images_uris", true);
        descriptor = l1Var;
    }

    private LynxAddressData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = LynxAddressData.t;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        KSerializer kSerializerX4 = j.x(o0Var);
        KSerializer kSerializerX5 = j.x(z1Var);
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x(z1Var);
        KSerializer kSerializerX8 = j.x(z1Var);
        KSerializer kSerializerX9 = j.x(z1Var);
        KSerializer kSerializerX10 = j.x(z1Var);
        KSerializer kSerializerX11 = j.x(z1Var);
        KSerializer kSerializerX12 = j.x(TowerInfo.a.INSTANCE);
        KSerializer kSerializerX13 = j.x(z1Var);
        KSerializer kSerializerX14 = j.x(z1Var);
        KSerializer kSerializerX15 = j.x((KSerializer) lazyArr[18].getF87262a());
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, o0Var, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, kSerializerX10, kSerializerX11, kSerializerX12, z1Var, kSerializerX13, xVar, xVar, kSerializerX14, kSerializerX15};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final LynxAddressData deserialize(@NotNull Decoder decoder) {
        int i2;
        String str;
        int i3;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = LynxAddressData.t;
        double dC = 0.0d;
        double dC2 = 0.0d;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        TowerInfo towerInfo = null;
        String str6 = null;
        String str7 = null;
        int i4 = 0;
        String str8 = null;
        List list = null;
        String str9 = null;
        String str10 = null;
        Integer num = null;
        String str11 = null;
        boolean z = true;
        int iK = 0;
        String str12 = null;
        String str13 = null;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str12;
                    z = false;
                    str3 = str3;
                    num = num;
                    str12 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str12);
                    i4 |= 1;
                    str3 = str3;
                    str9 = str9;
                    num = num;
                    str12 = str;
                    str2 = str2;
                    break;
                case 1:
                    num = num;
                    str13 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str13);
                    i4 |= 2;
                    str9 = str9;
                    str2 = str2;
                    num = num;
                    break;
                case 2:
                    num = num;
                    str9 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str9);
                    i4 |= 4;
                    str2 = str2;
                    num = num;
                    break;
                case 3:
                    iK = aVarB.k(serialDescriptor, 3);
                    i4 |= 8;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 4:
                    num = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num);
                    i4 |= 16;
                    str9 = str9;
                    str2 = str2;
                    break;
                case 5:
                    str9 = str9;
                    num = num;
                    str11 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str11);
                    i4 |= 32;
                    str9 = str9;
                    num = num;
                    break;
                case 6:
                    str9 = str9;
                    num = num;
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i4 |= 64;
                    str9 = str9;
                    num = num;
                    break;
                case 7:
                    str9 = str9;
                    num = num;
                    str7 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str7);
                    i4 |= 128;
                    str9 = str9;
                    num = num;
                    break;
                case 8:
                    str9 = str9;
                    num = num;
                    str5 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str5);
                    i4 |= 256;
                    str9 = str9;
                    num = num;
                    break;
                case 9:
                    str9 = str9;
                    num = num;
                    str4 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str4);
                    i4 |= 512;
                    str9 = str9;
                    num = num;
                    break;
                case 10:
                    str9 = str9;
                    num = num;
                    str3 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str3);
                    i4 |= 1024;
                    str9 = str9;
                    num = num;
                    break;
                case 11:
                    str9 = str9;
                    num = num;
                    str2 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str2);
                    i4 |= Barcode.FORMAT_PDF417;
                    str9 = str9;
                    num = num;
                    break;
                case 12:
                    str9 = str9;
                    num = num;
                    towerInfo = (TowerInfo) aVarB.n(serialDescriptor, 12, TowerInfo.a.INSTANCE, towerInfo);
                    i4 |= 4096;
                    str9 = str9;
                    num = num;
                    break;
                case 13:
                    str9 = str9;
                    strM = aVarB.m(serialDescriptor, 13);
                    i4 |= 8192;
                    str9 = str9;
                    break;
                case 14:
                    str9 = str9;
                    num = num;
                    str10 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str10);
                    i4 |= 16384;
                    str9 = str9;
                    num = num;
                    break;
                case 15:
                    dC = aVarB.C(serialDescriptor, 15);
                    i3 = MessageValidator.MAX_MESSAGE_LEN;
                    i4 |= i3;
                    str9 = str9;
                    break;
                case 16:
                    dC2 = aVarB.C(serialDescriptor, 16);
                    i3 = Streams.DEFAULT_BUFFER_SIZE;
                    i4 |= i3;
                    str9 = str9;
                    break;
                case 17:
                    str8 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str8);
                    i2 = 131072;
                    i4 |= i2;
                    str9 = str9;
                    num = num;
                    break;
                case 18:
                    list = (List) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), list);
                    i2 = 262144;
                    i4 |= i2;
                    str9 = str9;
                    num = num;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        String str14 = str2;
        Integer num2 = num;
        aVarB.c(serialDescriptor);
        return new LynxAddressData(i4, str12, str13, str9, iK, num2, str11, str6, str7, str5, str4, str3, str14, towerInfo, strM, str10, dC, dC2, str8, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull LynxAddressData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = LynxAddressData.t;
        z1 z1Var = z1.f88597a;
        String str = value.f64896a;
        List list = value.s;
        String str2 = value.r;
        String str3 = value.o;
        TowerInfo towerInfo = value.f64907m;
        String str4 = value.f64906l;
        Integer num = value.f64899e;
        bVarB.i(serialDescriptor, 0, z1Var, str);
        bVarB.i(serialDescriptor, 1, z1Var, value.b);
        bVarB.i(serialDescriptor, 2, z1Var, value.f64897c);
        bVarB.u(3, value.f64898d, serialDescriptor);
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 4, o0.f88561a, num);
        }
        bVarB.i(serialDescriptor, 5, z1Var, value.f64900f);
        bVarB.i(serialDescriptor, 6, z1Var, value.f64901g);
        bVarB.i(serialDescriptor, 7, z1Var, value.f64902h);
        bVarB.i(serialDescriptor, 8, z1Var, value.f64903i);
        bVarB.i(serialDescriptor, 9, z1Var, value.f64904j);
        bVarB.i(serialDescriptor, 10, z1Var, value.f64905k);
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 11, z1Var, str4);
        }
        if (bVarB.o(serialDescriptor) || towerInfo != null) {
            bVarB.i(serialDescriptor, 12, TowerInfo.a.INSTANCE, towerInfo);
        }
        bVarB.z(serialDescriptor, 13, value.n);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 14, z1Var, str3);
        }
        bVarB.E(serialDescriptor, 15, value.p);
        bVarB.E(serialDescriptor, 16, value.q);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 17, z1Var, str2);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 18, (h) lazyArr[18].getF87262a(), list);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
