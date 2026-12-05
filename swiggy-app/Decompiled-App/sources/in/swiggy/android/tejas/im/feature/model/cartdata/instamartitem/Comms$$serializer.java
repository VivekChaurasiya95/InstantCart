package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessNudgeComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessNudgeComms$$serializer;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Comms;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Comms$$serializer implements f0 {

    @NotNull
    public static final Comms$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Comms$$serializer comms$$serializer = new Comms$$serializer();
        INSTANCE = comms$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms", comms$$serializer, 8);
        l1Var.k("nudgeComms", true);
        l1Var.k("couponlessOffersComms", true);
        l1Var.k("couponlessNudgeComm", true);
        l1Var.k("stealDealOffersComms", true);
        l1Var.k("rupeeXOfferComms", true);
        l1Var.k("bxGyComms", true);
        l1Var.k("toastComms", true);
        l1Var.k("croutonComms", true);
        descriptor = l1Var;
    }

    private Comms$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = Comms.$childSerializers;
        return new KSerializer[]{j.x(NudgeComms$$serializer.INSTANCE), j.x((KSerializer) lazyArr[1].getF87262a()), j.x(CouponLessNudgeComms$$serializer.INSTANCE), j.x((KSerializer) lazyArr[3].getF87262a()), j.x((KSerializer) lazyArr[4].getF87262a()), j.x((KSerializer) lazyArr[5].getF87262a()), j.x((KSerializer) lazyArr[6].getF87262a()), j.x(CroutonComms$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Comms deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = Comms.$childSerializers;
        Comms comms = null;
        boolean z = true;
        CroutonComms croutonComms = null;
        NudgeComms nudgeComms = null;
        Map map = null;
        CouponLessNudgeComms couponLessNudgeComms = null;
        Map map2 = null;
        Map map3 = null;
        Map map4 = null;
        List list = null;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    nudgeComms = (NudgeComms) aVarB.n(serialDescriptor, 0, NudgeComms$$serializer.INSTANCE, nudgeComms);
                    i2 |= 1;
                    break;
                case 1:
                    map = (Map) aVarB.n(serialDescriptor, 1, (b) lazyArr[1].getF87262a(), map);
                    i2 |= 2;
                    break;
                case 2:
                    couponLessNudgeComms = (CouponLessNudgeComms) aVarB.n(serialDescriptor, 2, CouponLessNudgeComms$$serializer.INSTANCE, couponLessNudgeComms);
                    i2 |= 4;
                    break;
                case 3:
                    map2 = (Map) aVarB.n(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), map2);
                    i2 |= 8;
                    break;
                case 4:
                    map3 = (Map) aVarB.n(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), map3);
                    i2 |= 16;
                    break;
                case 5:
                    map4 = (Map) aVarB.n(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), map4);
                    i2 |= 32;
                    break;
                case 6:
                    list = (List) aVarB.n(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list);
                    i2 |= 64;
                    break;
                case 7:
                    croutonComms = (CroutonComms) aVarB.n(serialDescriptor, 7, CroutonComms$$serializer.INSTANCE, croutonComms);
                    i2 |= 128;
                    break;
                default:
                    c.f(iO);
                    return comms;
            }
            comms = null;
        }
        aVarB.c(serialDescriptor);
        return new Comms(i2, nudgeComms, map, couponLessNudgeComms, map2, map3, map4, list, croutonComms, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Comms value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Comms.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
