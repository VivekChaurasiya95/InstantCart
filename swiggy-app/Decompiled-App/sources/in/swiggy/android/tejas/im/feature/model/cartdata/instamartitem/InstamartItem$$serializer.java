package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartItem$$serializer implements f0 {

    @NotNull
    public static final InstamartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartItem$$serializer instamartItem$$serializer = new InstamartItem$$serializer();
        INSTANCE = instamartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem", instamartItem$$serializer, 16);
        l1Var.k("itemId", true);
        l1Var.k("itemVariantId", true);
        l1Var.k("quantity", true);
        l1Var.k("storeId", true);
        l1Var.k("shipmentId", true);
        l1Var.k("shipmentIdV2", true);
        l1Var.k("imageIds", true);
        l1Var.k("type", true);
        l1Var.k("name", true);
        l1Var.k("metadata", true);
        l1Var.k("outOfStock", true);
        l1Var.k("stockLimited", true);
        l1Var.k("freebie", true);
        l1Var.k("itemType", true);
        l1Var.k("freebieType", true);
        l1Var.k("adTrackingId", true);
        descriptor = l1Var;
    }

    private InstamartItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartItem.$childSerializers;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        KSerializer kSerializerX3 = j.x(o0Var);
        KSerializer kSerializerX4 = j.x(o0Var);
        KSerializer kSerializerX5 = j.x(z1Var);
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x((KSerializer) lazyArr[6].getF87262a());
        KSerializer kSerializerX8 = j.x(z1Var);
        KSerializer kSerializerX9 = j.x(z1Var);
        KSerializer kSerializerX10 = j.x(InstamartItemMetadata$$serializer.INSTANCE);
        h hVar = h.f88527a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, kSerializerX10, j.x(hVar), j.x(hVar), j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartItem deserialize(@NotNull Decoder decoder) {
        String str;
        Integer num;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartItem.$childSerializers;
        Boolean bool = null;
        Boolean bool2 = null;
        InstamartItemMetadata instamartItemMetadata = null;
        String str2 = null;
        Boolean bool3 = null;
        String str3 = null;
        int i2 = 0;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Integer num2 = null;
        String str7 = null;
        String str8 = null;
        List list = null;
        boolean z = true;
        String str9 = null;
        String str10 = null;
        Integer num3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str9;
                    z = false;
                    bool2 = bool2;
                    str7 = str7;
                    str9 = str;
                    bool = bool;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str9);
                    i2 |= 1;
                    bool2 = bool2;
                    num2 = num2;
                    str7 = str7;
                    str9 = str;
                    bool = bool;
                    break;
                case 1:
                    num = num2;
                    str10 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str10);
                    i2 |= 2;
                    num3 = num3;
                    num2 = num;
                    str7 = str7;
                    bool = bool;
                    break;
                case 2:
                    num = num2;
                    num3 = (Integer) aVarB.n(serialDescriptor, 2, o0.f88561a, num3);
                    i2 |= 4;
                    num2 = num;
                    str7 = str7;
                    bool = bool;
                    break;
                case 3:
                    bool = bool;
                    str7 = str7;
                    num2 = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num2);
                    i2 |= 8;
                    str7 = str7;
                    bool = bool;
                    break;
                case 4:
                    bool = bool;
                    str7 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str7);
                    i2 |= 16;
                    num2 = num2;
                    bool = bool;
                    break;
                case 5:
                    str8 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str8);
                    i2 |= 32;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 6:
                    list = (List) aVarB.n(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 7:
                    str3 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str3);
                    i2 |= 128;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 8:
                    str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                    i2 |= 256;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 9:
                    instamartItemMetadata = (InstamartItemMetadata) aVarB.n(serialDescriptor, 9, InstamartItemMetadata$$serializer.INSTANCE, instamartItemMetadata);
                    i2 |= 512;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 10:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 10, h.f88527a, bool2);
                    i2 |= 1024;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 11:
                    bool = (Boolean) aVarB.n(serialDescriptor, 11, h.f88527a, bool);
                    i2 |= Barcode.FORMAT_PDF417;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 12:
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 12, h.f88527a, bool3);
                    i2 |= 4096;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 13:
                    str4 = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str4);
                    i2 |= 8192;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 14:
                    str5 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str5);
                    i2 |= 16384;
                    num2 = num2;
                    str7 = str7;
                    break;
                case 15:
                    str6 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str6);
                    i2 |= MessageValidator.MAX_MESSAGE_LEN;
                    num2 = num2;
                    str7 = str7;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        Boolean bool4 = bool;
        String str11 = str7;
        String str12 = str9;
        String str13 = str10;
        Integer num4 = num3;
        aVarB.c(serialDescriptor);
        return new InstamartItem(i2, str12, str13, num4, num2, str11, str8, list, str3, str2, instamartItemMetadata, bool2, bool4, bool3, str4, str5, str6, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartItem value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartItem.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
