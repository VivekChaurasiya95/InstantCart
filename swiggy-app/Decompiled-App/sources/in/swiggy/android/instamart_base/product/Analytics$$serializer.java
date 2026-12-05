package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.juspay.hyper.constants.LogCategory;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/Analytics.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/Analytics;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/Analytics;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/Analytics;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Analytics$$serializer implements f0 {

    @NotNull
    public static final Analytics$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Analytics$$serializer analytics$$serializer = new Analytics$$serializer();
        INSTANCE = analytics$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.Analytics", analytics$$serializer, 8);
        l1Var.k("screenName", false);
        l1Var.k("value", true);
        l1Var.k(LogCategory.CONTEXT, true);
        l1Var.k("impressionObjectName", true);
        l1Var.k("clickObjectName", true);
        l1Var.k("position", true);
        l1Var.k("attributionContext", true);
        l1Var.k("extraData", true);
        descriptor = l1Var;
    }

    private Analytics$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = Analytics.$childSerializers;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(o0.f88561a), j.x(z1Var), j.x((KSerializer) lazyArr[7].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Analytics deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = Analytics.$childSerializers;
        Analytics analytics = null;
        boolean z = true;
        Map map = null;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        String str5 = null;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                    break;
                case 2:
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    break;
                case 3:
                    str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                    i2 |= 8;
                    break;
                case 4:
                    str4 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str4);
                    i2 |= 16;
                    break;
                case 5:
                    num = (Integer) aVarB.n(serialDescriptor, 5, o0.f88561a, num);
                    i2 |= 32;
                    break;
                case 6:
                    str5 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str5);
                    i2 |= 64;
                    break;
                case 7:
                    map = (Map) aVarB.n(serialDescriptor, 7, (b) lazyArr[7].getF87262a(), map);
                    i2 |= 128;
                    break;
                default:
                    c.f(iO);
                    return analytics;
            }
            analytics = null;
        }
        aVarB.c(serialDescriptor);
        return new Analytics(i2, strM, str, str2, str3, str4, num, str5, map, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Analytics value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Analytics.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
