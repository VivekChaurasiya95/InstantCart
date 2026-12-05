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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartItemMetadata$$serializer implements f0 {

    @NotNull
    public static final InstamartItemMetadata$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartItemMetadata$$serializer instamartItemMetadata$$serializer = new InstamartItemMetadata$$serializer();
        INSTANCE = instamartItemMetadata$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMetadata", instamartItemMetadata$$serializer, 16);
        l1Var.k("product_id", true);
        l1Var.k("display_name", true);
        l1Var.k("is_avail", true);
        l1Var.k("in_stock", true);
        l1Var.k("max_allowed_quantity", true);
        l1Var.k("weight_in_grams", true);
        l1Var.k("sub_category_type_max_allowed_quantity", true);
        l1Var.k("sub_category_type", true);
        l1Var.k("variations", true);
        l1Var.k("gift_bag_item", true);
        l1Var.k("parent_product_id", true);
        l1Var.k("flash_sale_item_sub_text", true);
        l1Var.k("badge_background_color", true);
        l1Var.k("badge_text", true);
        l1Var.k("badge_text_color", true);
        l1Var.k("quantity_threshold_half_card", true);
        descriptor = l1Var;
    }

    private InstamartItemMetadata$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartItemMetadata.$childSerializers;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        h hVar = h.f88527a;
        KSerializer kSerializerX3 = j.x(hVar);
        KSerializer kSerializerX4 = j.x(hVar);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, j.x(o0Var), j.x(o0Var), j.x(o0Var), j.x(z1Var), j.x((KSerializer) lazyArr[8].getF87262a()), j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(QuantityThresholdHalfCard$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartItemMetadata deserialize(@NotNull Decoder decoder) {
        String str;
        Boolean bool;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartItemMetadata.$childSerializers;
        String str2 = null;
        String str3 = null;
        Boolean bool2 = null;
        List list = null;
        String str4 = null;
        String str5 = null;
        int i2 = 0;
        String str6 = null;
        String str7 = null;
        QuantityThresholdHalfCard quantityThresholdHalfCard = null;
        Boolean bool3 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        boolean z = true;
        String str8 = null;
        String str9 = null;
        Boolean bool4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str8;
                    z = false;
                    str3 = str3;
                    num = num;
                    str8 = str;
                    str2 = str2;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str8);
                    i2 |= 1;
                    str3 = str3;
                    bool3 = bool3;
                    num = num;
                    str8 = str;
                    str2 = str2;
                    break;
                case 1:
                    bool = bool3;
                    str9 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str9);
                    i2 |= 2;
                    bool4 = bool4;
                    bool3 = bool;
                    num = num;
                    str2 = str2;
                    break;
                case 2:
                    bool = bool3;
                    bool4 = (Boolean) aVarB.n(serialDescriptor, 2, h.f88527a, bool4);
                    i2 |= 4;
                    bool3 = bool;
                    num = num;
                    str2 = str2;
                    break;
                case 3:
                    str2 = str2;
                    num = num;
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 3, h.f88527a, bool3);
                    i2 |= 8;
                    num = num;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    num = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num);
                    i2 |= 16;
                    bool3 = bool3;
                    str2 = str2;
                    break;
                case 5:
                    num2 = (Integer) aVarB.n(serialDescriptor, 5, o0.f88561a, num2);
                    i2 |= 32;
                    bool3 = bool3;
                    num = num;
                    break;
                case 6:
                    num3 = (Integer) aVarB.n(serialDescriptor, 6, o0.f88561a, num3);
                    i2 |= 64;
                    bool3 = bool3;
                    num = num;
                    break;
                case 7:
                    str5 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str5);
                    i2 |= 128;
                    bool3 = bool3;
                    num = num;
                    break;
                case 8:
                    list = (List) aVarB.n(serialDescriptor, 8, (b) lazyArr[8].getF87262a(), list);
                    i2 |= 256;
                    bool3 = bool3;
                    num = num;
                    break;
                case 9:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 9, h.f88527a, bool2);
                    i2 |= 512;
                    bool3 = bool3;
                    num = num;
                    break;
                case 10:
                    str3 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str3);
                    i2 |= 1024;
                    bool3 = bool3;
                    num = num;
                    break;
                case 11:
                    str2 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str2);
                    i2 |= Barcode.FORMAT_PDF417;
                    bool3 = bool3;
                    num = num;
                    break;
                case 12:
                    str4 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str4);
                    i2 |= 4096;
                    bool3 = bool3;
                    num = num;
                    break;
                case 13:
                    str6 = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str6);
                    i2 |= 8192;
                    bool3 = bool3;
                    num = num;
                    break;
                case 14:
                    str7 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str7);
                    i2 |= 16384;
                    bool3 = bool3;
                    num = num;
                    break;
                case 15:
                    quantityThresholdHalfCard = (QuantityThresholdHalfCard) aVarB.n(serialDescriptor, 15, QuantityThresholdHalfCard$$serializer.INSTANCE, quantityThresholdHalfCard);
                    i2 |= MessageValidator.MAX_MESSAGE_LEN;
                    bool3 = bool3;
                    num = num;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        String str10 = str2;
        Integer num4 = num;
        String str11 = str8;
        String str12 = str9;
        Boolean bool5 = bool4;
        aVarB.c(serialDescriptor);
        return new InstamartItemMetadata(i2, str11, str12, bool5, bool3, num4, num2, num3, str5, list, bool2, str3, str10, str4, str6, str7, quantityThresholdHalfCard, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartItemMetadata value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartItemMetadata.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
