package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation$$serializer;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dash/instamart/WebCartItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class WebCartItem$$serializer implements f0 {

    @NotNull
    public static final WebCartItem$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        WebCartItem$$serializer webCartItem$$serializer = new WebCartItem$$serializer();
        INSTANCE = webCartItem$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dash.instamart.WebCartItem", webCartItem$$serializer, 11);
        l1Var.k("itemId", true);
        l1Var.k("storeId", true);
        l1Var.k("price", true);
        l1Var.k("productId", true);
        l1Var.k("quantity", true);
        l1Var.k("spin", true);
        l1Var.k("type", true);
        l1Var.k("variation", true);
        l1Var.k("freebie", true);
        l1Var.k("shipmentIdV2", true);
        l1Var.k("itemType", true);
        descriptor = l1Var;
    }

    private WebCartItem$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, j.x(o0Var), j.x(x.f88583a), j.x(z1Var), j.x(o0Var), j.x(z1Var), j.x(z1Var), j.x(InstamartItemVariation$$serializer.INSTANCE), j.x(h.f88527a), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final WebCartItem deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        boolean z = true;
        Boolean bool = null;
        int i2 = 0;
        String str3 = null;
        Integer num = null;
        Double d2 = null;
        String str4 = null;
        Integer num2 = null;
        String str5 = null;
        String str6 = null;
        InstamartItemVariation instamartItemVariation = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str3 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str3);
                    i2 |= 1;
                    break;
                case 1:
                    num = (Integer) aVarB.n(serialDescriptor, 1, o0.f88561a, num);
                    i2 |= 2;
                    break;
                case 2:
                    d2 = (Double) aVarB.n(serialDescriptor, 2, x.f88583a, d2);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    num2 = (Integer) aVarB.n(serialDescriptor, 4, o0.f88561a, num2);
                    i2 |= 16;
                    break;
                case 5:
                    str5 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str5);
                    i2 |= 32;
                    break;
                case 6:
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i2 |= 64;
                    break;
                case 7:
                    instamartItemVariation = (InstamartItemVariation) aVarB.n(serialDescriptor, 7, InstamartItemVariation$$serializer.INSTANCE, instamartItemVariation);
                    i2 |= 128;
                    break;
                case 8:
                    bool = (Boolean) aVarB.n(serialDescriptor, 8, h.f88527a, bool);
                    i2 |= 256;
                    break;
                case 9:
                    str2 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str2);
                    i2 |= 512;
                    break;
                case 10:
                    str = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str);
                    i2 |= 1024;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
            z = z;
        }
        aVarB.c(serialDescriptor);
        return new WebCartItem(i2, str3, num, d2, str4, num2, str5, str6, instamartItemVariation, bool, str2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull WebCartItem value) {
        encoder.getClass();
        value.getClass();
        String str = value.f65224k;
        String str2 = value.f65223j;
        Boolean bool = value.f65222i;
        InstamartItemVariation instamartItemVariation = value.f65221h;
        String str3 = value.f65220g;
        String str4 = value.f65219f;
        Integer num = value.f65218e;
        String str5 = value.f65217d;
        Double d2 = value.f65216c;
        Integer num2 = value.b;
        String str6 = value.f65215a;
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 1, o0.f88561a, num2);
        }
        if (bVarB.o(serialDescriptor) || d2 != null) {
            bVarB.i(serialDescriptor, 2, x.f88583a, d2);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 4, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || instamartItemVariation != null) {
            bVarB.i(serialDescriptor, 7, InstamartItemVariation$$serializer.INSTANCE, instamartItemVariation);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 8, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 10, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
