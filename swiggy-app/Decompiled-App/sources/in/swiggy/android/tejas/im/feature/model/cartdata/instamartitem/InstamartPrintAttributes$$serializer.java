package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartPrintAttributes;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartPrintAttributes$$serializer implements f0 {

    @NotNull
    public static final InstamartPrintAttributes$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartPrintAttributes$$serializer instamartPrintAttributes$$serializer = new InstamartPrintAttributes$$serializer();
        INSTANCE = instamartPrintAttributes$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes", instamartPrintAttributes$$serializer, 10);
        l1Var.k("doc_id", true);
        l1Var.k("category", true);
        l1Var.k("no_of_pages_per_copy", false);
        l1Var.k("no_of_copies", false);
        l1Var.k("print_icon", true);
        l1Var.k("item_id", true);
        l1Var.k("subtext", true);
        l1Var.k("orientation", true);
        l1Var.k("sides", true);
        l1Var.k("color", true);
        descriptor = l1Var;
    }

    private InstamartPrintAttributes$$serializer() {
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
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x(z1Var);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, z1Var, o0Var, o0Var, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartPrintAttributes deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        String str = null;
        boolean z = true;
        String str2 = null;
        int i2 = 0;
        String str3 = null;
        String strM = null;
        int iK = 0;
        int iK2 = 0;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str3 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str3);
                    i2 |= 1;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    str4 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str4);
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
                    str7 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str7);
                    i2 |= 128;
                    break;
                case 8:
                    str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                    i2 |= 256;
                    break;
                case 9:
                    str = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str);
                    i2 |= 512;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartPrintAttributes(i2, str3, strM, iK, iK2, str4, str5, str6, str7, str2, str, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartPrintAttributes value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        InstamartPrintAttributes.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
