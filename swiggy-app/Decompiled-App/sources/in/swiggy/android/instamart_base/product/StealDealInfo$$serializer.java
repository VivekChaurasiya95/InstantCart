package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/StealDealInfo.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/StealDealInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/StealDealInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/StealDealInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class StealDealInfo$$serializer implements f0 {

    @NotNull
    public static final StealDealInfo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        StealDealInfo$$serializer stealDealInfo$$serializer = new StealDealInfo$$serializer();
        INSTANCE = stealDealInfo$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.StealDealInfo", stealDealInfo$$serializer, 11);
        l1Var.k("offerId", false);
        l1Var.k("status", false);
        l1Var.k("statusComm", false);
        l1Var.k("disabledToastMsg", false);
        l1Var.k("limitBreachToastMsg", true);
        l1Var.k("progressBarStyle", true);
        l1Var.k("readyToOrderToastMsg", false);
        l1Var.k("preselectStatus", false);
        l1Var.k("maxAllowedCampaignQuantity", false);
        l1Var.k("campaignMov", false);
        l1Var.k("rnrThresholdCrossed", false);
        descriptor = l1Var;
    }

    private StealDealInfo$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = StealDealInfo.$childSerializers;
        StealDealComm$$serializer stealDealComm$$serializer = StealDealComm$$serializer.INSTANCE;
        return new KSerializer[]{z1.f88597a, lazyArr[1].getF87262a(), stealDealComm$$serializer, stealDealComm$$serializer, j.x(stealDealComm$$serializer), j.x(ProgressBarStyle$$serializer.INSTANCE), j.x(stealDealComm$$serializer), lazyArr[7].getF87262a(), o0.f88561a, v0.f88578a, h.f88527a};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final StealDealInfo deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = StealDealInfo.$childSerializers;
        StealDealInfo stealDealInfo = null;
        PreselectStatus preselectStatus = null;
        String strM = null;
        StealDealStatus stealDealStatus = null;
        StealDealComm stealDealComm = null;
        StealDealComm stealDealComm2 = null;
        StealDealComm stealDealComm3 = null;
        ProgressBarStyle progressBarStyle = null;
        long jG = 0;
        int i2 = 0;
        int iK = 0;
        boolean z = false;
        boolean z2 = true;
        StealDealComm stealDealComm4 = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    stealDealStatus = (StealDealStatus) aVarB.x(serialDescriptor, 1, (b) lazyArr[1].getF87262a(), stealDealStatus);
                    i2 |= 2;
                    break;
                case 2:
                    stealDealComm = (StealDealComm) aVarB.x(serialDescriptor, 2, StealDealComm$$serializer.INSTANCE, stealDealComm);
                    i2 |= 4;
                    break;
                case 3:
                    stealDealComm2 = (StealDealComm) aVarB.x(serialDescriptor, 3, StealDealComm$$serializer.INSTANCE, stealDealComm2);
                    i2 |= 8;
                    break;
                case 4:
                    stealDealComm3 = (StealDealComm) aVarB.n(serialDescriptor, 4, StealDealComm$$serializer.INSTANCE, stealDealComm3);
                    i2 |= 16;
                    break;
                case 5:
                    progressBarStyle = (ProgressBarStyle) aVarB.n(serialDescriptor, 5, ProgressBarStyle$$serializer.INSTANCE, progressBarStyle);
                    i2 |= 32;
                    break;
                case 6:
                    stealDealComm4 = (StealDealComm) aVarB.n(serialDescriptor, 6, StealDealComm$$serializer.INSTANCE, stealDealComm4);
                    i2 |= 64;
                    break;
                case 7:
                    preselectStatus = (PreselectStatus) aVarB.x(serialDescriptor, 7, (b) lazyArr[7].getF87262a(), preselectStatus);
                    i2 |= 128;
                    break;
                case 8:
                    iK = aVarB.k(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    jG = aVarB.g(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    z = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                default:
                    c.f(iO);
                    return stealDealInfo;
            }
            stealDealInfo = null;
        }
        aVarB.c(serialDescriptor);
        return new StealDealInfo(i2, strM, stealDealStatus, stealDealComm, stealDealComm2, stealDealComm3, progressBarStyle, stealDealComm4, preselectStatus, iK, jG, z, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull StealDealInfo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        StealDealInfo.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
