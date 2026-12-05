package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions$$serializer;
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
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CartItem$$serializer implements f0 {

    @NotNull
    public static final CartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CartItem$$serializer cartItem$$serializer = new CartItem$$serializer();
        INSTANCE = cartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem", cartItem$$serializer, 17);
        l1Var.k("voucherId", true);
        l1Var.k("itemId", true);
        l1Var.k("meta", true);
        l1Var.k("quantity", true);
        l1Var.k("min", true);
        l1Var.k("max", true);
        l1Var.k("outOfStock", true);
        l1Var.k("serviceLine", true);
        l1Var.k("menu_item_id", true);
        l1Var.k("menu_item_uuid", true);
        l1Var.k("addons", true);
        l1Var.k("variants", true);
        l1Var.k("instructions", true);
        l1Var.k("name", true);
        l1Var.k("isVeg", true);
        l1Var.k("saving", true);
        l1Var.k("type", true);
        descriptor = l1Var;
    }

    private CartItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = CartItem.$childSerializers;
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(CartItemMeta$$serializer.INSTANCE), j.x(o0Var), j.x(o0Var), j.x(o0Var), j.x(h.f88527a), j.x(z1Var), j.x(z1Var), j.x(z1Var), lazyArr[10].getF87262a(), lazyArr[11].getF87262a(), j.x(Instructions$$serializer.INSTANCE), j.x(z1Var), j.x(o0Var), j.x(x.f88583a), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CartItem deserialize(@NotNull Decoder decoder) {
        int i2;
        String str;
        Integer num;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = CartItem.$childSerializers;
        List list = null;
        List list2 = null;
        String str2 = null;
        String str3 = null;
        Instructions instructions = null;
        String str4 = null;
        int i3 = 0;
        String str5 = null;
        Integer num2 = null;
        Double d2 = null;
        String str6 = null;
        Integer num3 = null;
        Integer num4 = null;
        Boolean bool = null;
        boolean z = true;
        String str7 = null;
        String str8 = null;
        CartItemMeta cartItemMeta = null;
        Integer num5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str7;
                    z = false;
                    list2 = list2;
                    num4 = num4;
                    str7 = str;
                    list = list;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str7);
                    i3 |= 1;
                    list2 = list2;
                    num3 = num3;
                    num4 = num4;
                    str7 = str;
                    list = list;
                    break;
                case 1:
                    num = num3;
                    str8 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str8);
                    i3 |= 2;
                    cartItemMeta = cartItemMeta;
                    num3 = num;
                    num4 = num4;
                    list = list;
                    break;
                case 2:
                    num = num3;
                    cartItemMeta = (CartItemMeta) aVarB.n(serialDescriptor, 2, CartItemMeta$$serializer.INSTANCE, cartItemMeta);
                    i3 |= 4;
                    num3 = num;
                    num4 = num4;
                    list = list;
                    break;
                case 3:
                    num = num3;
                    num5 = (Integer) aVarB.n(serialDescriptor, 3, o0.f88561a, num5);
                    i3 |= 8;
                    num3 = num;
                    num4 = num4;
                    list = list;
                    break;
                case 4:
                    list = list;
                    num4 = num4;
                    num3 = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num3);
                    i3 |= 16;
                    num4 = num4;
                    list = list;
                    break;
                case 5:
                    list = list;
                    num4 = (Integer) aVarB.n(serialDescriptor, 5, o0.f88561a, num4);
                    i3 |= 32;
                    num3 = num3;
                    list = list;
                    break;
                case 6:
                    num3 = num3;
                    num4 = num4;
                    bool = (Boolean) aVarB.n(serialDescriptor, 6, h.f88527a, bool);
                    i3 |= 64;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 7:
                    num3 = num3;
                    num4 = num4;
                    str4 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str4);
                    i3 |= 128;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 8:
                    num3 = num3;
                    num4 = num4;
                    str3 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str3);
                    i3 |= 256;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 9:
                    num3 = num3;
                    num4 = num4;
                    str2 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str2);
                    i3 |= 512;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 10:
                    num3 = num3;
                    num4 = num4;
                    list2 = (List) aVarB.x(serialDescriptor, 10, (b) lazyArr[10].getF87262a(), list2);
                    i3 |= 1024;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 11:
                    num3 = num3;
                    num4 = num4;
                    list = (List) aVarB.x(serialDescriptor, 11, (b) lazyArr[11].getF87262a(), list);
                    i3 |= Barcode.FORMAT_PDF417;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 12:
                    num3 = num3;
                    num4 = num4;
                    instructions = (Instructions) aVarB.n(serialDescriptor, 12, Instructions$$serializer.INSTANCE, instructions);
                    i3 |= 4096;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 13:
                    num3 = num3;
                    num4 = num4;
                    str5 = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str5);
                    i3 |= 8192;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 14:
                    num3 = num3;
                    num4 = num4;
                    num2 = (Integer) aVarB.n(serialDescriptor, 14, o0.f88561a, num2);
                    i3 |= 16384;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 15:
                    d2 = (Double) aVarB.n(serialDescriptor, 15, x.f88583a, d2);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    num3 = num3;
                    num4 = num4;
                    break;
                case 16:
                    str6 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str6);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    num3 = num3;
                    num4 = num4;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        List list3 = list;
        Integer num6 = num4;
        aVarB.c(serialDescriptor);
        return new CartItem(i3, str7, str8, cartItemMeta, num5, num3, num6, bool, str4, str3, str2, list2, list3, instructions, str5, num2, d2, str6, (u1) null);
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
        CartItem.write$Self$swiggylynx(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
