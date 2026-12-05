package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.google.gson.internal.c;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/StealDealCartData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class StealDealCartData$$serializer implements f0 {

    @NotNull
    public static final StealDealCartData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        StealDealCartData$$serializer stealDealCartData$$serializer = new StealDealCartData$$serializer();
        INSTANCE = stealDealCartData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData", stealDealCartData$$serializer, 11);
        l1Var.k("couponCode", true);
        l1Var.k("requestTimeStamp", true);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, true);
        l1Var.k("metaType", true);
        l1Var.k("dealCategory", true);
        l1Var.k("requestType", true);
        l1Var.k(FirebaseAnalytics.Param.ITEMS, true);
        l1Var.k("latestCartResponse", true);
        l1Var.k("cartResponseThresholdInMs", true);
        l1Var.k("latestCartCallTimestamp", true);
        l1Var.k("localCart", true);
        descriptor = l1Var;
    }

    private StealDealCartData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = StealDealCartData.$childSerializers;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{kSerializerX, j.x(v0Var), j.x(z1Var), z1Var, z1Var, z1Var, j.x((KSerializer) lazyArr[6].getF87262a()), j.x(GsonJsonObjectSerializer.INSTANCE), j.x(v0Var), j.x(v0Var), j.x(StealDealLocalCartV2$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final StealDealCartData deserialize(@NotNull Decoder decoder) {
        Lazy[] lazyArr;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr2 = StealDealCartData.$childSerializers;
        StealDealLocalCartV2 stealDealLocalCartV2 = null;
        Long l2 = null;
        Long l3 = null;
        boolean z = true;
        JsonObject jsonObject = null;
        int i2 = 0;
        String str = null;
        Long l4 = null;
        String str2 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    lazyArr = lazyArr2;
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 1:
                    lazyArr = lazyArr2;
                    l4 = (Long) aVarB.n(serialDescriptor, 1, v0.f88578a, l4);
                    i2 |= 2;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 2:
                    lazyArr = lazyArr2;
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 3:
                    strM = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    lazyArr2 = lazyArr2;
                    break;
                case 4:
                    strM2 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    lazyArr2 = lazyArr2;
                    break;
                case 5:
                    strM3 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    lazyArr2 = lazyArr2;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    list = (List) aVarB.n(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    lazyArr = lazyArr2;
                    jsonObject = (JsonObject) aVarB.n(serialDescriptor, 7, GsonJsonObjectSerializer.INSTANCE, jsonObject);
                    i2 |= 128;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 8:
                    lazyArr = lazyArr2;
                    l3 = (Long) aVarB.n(serialDescriptor, 8, v0.f88578a, l3);
                    i2 |= 256;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 9:
                    lazyArr = lazyArr2;
                    l2 = (Long) aVarB.n(serialDescriptor, 9, v0.f88578a, l2);
                    i2 |= 512;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 10:
                    lazyArr = lazyArr2;
                    stealDealLocalCartV2 = (StealDealLocalCartV2) aVarB.n(serialDescriptor, 10, StealDealLocalCartV2$$serializer.INSTANCE, stealDealLocalCartV2);
                    i2 |= 1024;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new StealDealCartData(i2, str, l4, str2, strM, strM2, strM3, list, jsonObject, l3, l2, stealDealLocalCartV2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull StealDealCartData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        StealDealCartData.write$Self$swiggylynx(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
