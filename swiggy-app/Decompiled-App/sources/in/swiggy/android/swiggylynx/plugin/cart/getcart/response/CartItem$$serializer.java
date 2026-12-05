package in.swiggy.android.swiggylynx.plugin.cart.getcart.response;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/cart/getcart/response/CartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CartItem$$serializer implements f0 {

    @NotNull
    public static final CartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CartItem$$serializer cartItem$$serializer = new CartItem$$serializer();
        INSTANCE = cartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem", cartItem$$serializer, 24);
        l1Var.k("quantity", true);
        l1Var.k("menu_item_id", true);
        l1Var.k("variants", true);
        l1Var.k("addons", true);
        l1Var.k("rewardType", true);
        l1Var.k("freebieType", true);
        l1Var.k("in_stock", true);
        l1Var.k("base_price", true);
        l1Var.k("final_price", true);
        l1Var.k("subtotal", true);
        l1Var.k("subtotal_trade_discount", true);
        l1Var.k("valid_addons", true);
        l1Var.k("valid_variants", true);
        l1Var.k("valid_variants_v2", true);
        l1Var.k("is_strike_through", true);
        l1Var.k("default_variant_combination_final_price", true);
        l1Var.k("name", true);
        l1Var.k("cart_context", true);
        l1Var.k("offer_ids", true);
        l1Var.k("item_offer_cart_meta", true);
        l1Var.k("cloudinaryImageId", true);
        l1Var.k("cartCategoryType", true);
        l1Var.k("itemNudgeType", true);
        l1Var.k("mMaxFreeAddons", true);
        descriptor = l1Var;
    }

    private CartItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = CartItem.y;
        o0 o0Var = o0.f88561a;
        z1 z1Var = z1.f88597a;
        x xVar = x.f88583a;
        n nVar = n.f88699a;
        return new KSerializer[]{j.x(o0Var), j.x(v0.f88578a), j.x((KSerializer) lazyArr[2].getF87262a()), j.x((KSerializer) lazyArr[3].getF87262a()), j.x(z1Var), j.x(z1Var), j.x(o0Var), xVar, xVar, xVar, xVar, j.x((KSerializer) lazyArr[11].getF87262a()), j.x(nVar), j.x(nVar), h.f88527a, xVar, j.x(z1Var), j.x(z1Var), lazyArr[18].getF87262a(), j.x(z1Var), j.x(z1Var), j.x((KSerializer) lazyArr[21].getF87262a()), j.x(z1Var), o0Var};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CartItem deserialize(@NotNull Decoder decoder) {
        int i2;
        Integer num;
        String str;
        int i3;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = CartItem.y;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        double dC4 = 0.0d;
        double dC5 = 0.0d;
        String str2 = null;
        String str3 = null;
        l lVar = null;
        l lVar2 = null;
        List list = null;
        Integer num2 = null;
        List list2 = null;
        int i4 = 0;
        String str4 = null;
        String str5 = null;
        ItemCartCategoryType itemCartCategoryType = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        boolean z = true;
        Integer num3 = null;
        boolean z2 = false;
        Long l2 = null;
        List list3 = null;
        List list4 = null;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    num = num3;
                    z = false;
                    str3 = str3;
                    str8 = str8;
                    num3 = num;
                    str2 = str2;
                    break;
                case 0:
                    num = (Integer) aVarB.n(serialDescriptor, 0, o0.f88561a, num3);
                    i4 |= 1;
                    str3 = str3;
                    str7 = str7;
                    str8 = str8;
                    num3 = num;
                    str2 = str2;
                    break;
                case 1:
                    str = str7;
                    l2 = (Long) aVarB.n(serialDescriptor, 1, v0.f88578a, l2);
                    i4 |= 2;
                    list3 = list3;
                    str7 = str;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 2:
                    str = str7;
                    list3 = (List) aVarB.n(serialDescriptor, 2, (b) lazyArr[2].getF87262a(), list3);
                    i4 |= 4;
                    str7 = str;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 3:
                    str = str7;
                    list4 = (List) aVarB.n(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), list4);
                    i4 |= 8;
                    str7 = str;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 4:
                    str2 = str2;
                    str8 = str8;
                    str7 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str7);
                    i4 |= 16;
                    str8 = str8;
                    str2 = str2;
                    break;
                case 5:
                    str2 = str2;
                    str8 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str8);
                    i4 |= 32;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 6:
                    str7 = str7;
                    str8 = str8;
                    num2 = (Integer) aVarB.n(serialDescriptor, 6, o0.f88561a, num2);
                    i4 |= 64;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 7:
                    str7 = str7;
                    dC = aVarB.C(serialDescriptor, 7);
                    i4 |= 128;
                    str7 = str7;
                    break;
                case 8:
                    str7 = str7;
                    dC2 = aVarB.C(serialDescriptor, 8);
                    i4 |= 256;
                    str7 = str7;
                    break;
                case 9:
                    str7 = str7;
                    dC3 = aVarB.C(serialDescriptor, 9);
                    i4 |= 512;
                    str7 = str7;
                    break;
                case 10:
                    str7 = str7;
                    dC4 = aVarB.C(serialDescriptor, 10);
                    i4 |= 1024;
                    str7 = str7;
                    break;
                case 11:
                    str7 = str7;
                    str8 = str8;
                    list2 = (List) aVarB.n(serialDescriptor, 11, (b) lazyArr[11].getF87262a(), list2);
                    i4 |= Barcode.FORMAT_PDF417;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 12:
                    str7 = str7;
                    str8 = str8;
                    lVar2 = (l) aVarB.n(serialDescriptor, 12, n.f88699a, lVar2);
                    i4 |= 4096;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 13:
                    str7 = str7;
                    str8 = str8;
                    lVar = (l) aVarB.n(serialDescriptor, 13, n.f88699a, lVar);
                    i4 |= 8192;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 14:
                    str7 = str7;
                    z2 = aVarB.z(serialDescriptor, 14);
                    i4 |= 16384;
                    str7 = str7;
                    break;
                case 15:
                    dC5 = aVarB.C(serialDescriptor, 15);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i4 |= i2;
                    str7 = str7;
                    break;
                case 16:
                    str3 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str3);
                    i3 = Streams.DEFAULT_BUFFER_SIZE;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 17:
                    str2 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str2);
                    i3 = 131072;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 18:
                    list = (List) aVarB.x(serialDescriptor, 18, (b) lazyArr[18].getF87262a(), list);
                    i3 = 262144;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    str4 = (String) aVarB.n(serialDescriptor, 19, z1.f88597a, str4);
                    i3 = 524288;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 20:
                    str5 = (String) aVarB.n(serialDescriptor, 20, z1.f88597a, str5);
                    i3 = 1048576;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 21:
                    itemCartCategoryType = (ItemCartCategoryType) aVarB.n(serialDescriptor, 21, (b) lazyArr[21].getF87262a(), itemCartCategoryType);
                    i3 = 2097152;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 22:
                    str6 = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str6);
                    i3 = 4194304;
                    i4 |= i3;
                    str7 = str7;
                    str8 = str8;
                    break;
                case 23:
                    iK = aVarB.k(serialDescriptor, 23);
                    i2 = 8388608;
                    i4 |= i2;
                    str7 = str7;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        String str9 = str2;
        String str10 = str8;
        Integer num4 = num3;
        Long l3 = l2;
        List list5 = list3;
        aVarB.c(serialDescriptor);
        return new CartItem(i4, num4, l3, list5, list4, str7, str10, num2, dC, dC2, dC3, dC4, list2, lVar2, lVar, z2, dC5, str3, str9, list, str4, str5, itemCartCategoryType, str6, iK);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull CartItem value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        CartItem.g(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
