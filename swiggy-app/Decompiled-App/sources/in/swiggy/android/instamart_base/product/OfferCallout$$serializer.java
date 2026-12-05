package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/OfferCallout.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/OfferCallout;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/OfferCallout;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/OfferCallout;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class OfferCallout$$serializer implements f0 {

    @NotNull
    public static final OfferCallout$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        OfferCallout$$serializer offerCallout$$serializer = new OfferCallout$$serializer();
        INSTANCE = offerCallout$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.OfferCallout", offerCallout$$serializer, 8);
        l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, false);
        l1Var.k("subText", false);
        l1Var.k("textColor", false);
        l1Var.k("subTextColor", false);
        l1Var.k("cta", false);
        l1Var.k("backgroundImageId", false);
        l1Var.k("type", false);
        l1Var.k("offerId", false);
        descriptor = l1Var;
    }

    private OfferCallout$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = OfferCallout.$childSerializers;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, j.x(z1Var), z1Var, j.x(z1Var), j.x(Cta$$serializer.INSTANCE), j.x(z1Var), lazyArr[6].getF87262a(), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final OfferCallout deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = OfferCallout.$childSerializers;
        OfferCallout offerCallout = null;
        boolean z = true;
        String str = null;
        String strM = null;
        String str2 = null;
        String strM2 = null;
        String str3 = null;
        Cta cta = null;
        String str4 = null;
        OfferCalloutType offerCalloutType = null;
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
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                    i2 |= 8;
                    break;
                case 4:
                    cta = (Cta) aVarB.n(serialDescriptor, 4, Cta$$serializer.INSTANCE, cta);
                    i2 |= 16;
                    break;
                case 5:
                    str4 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str4);
                    i2 |= 32;
                    break;
                case 6:
                    offerCalloutType = (OfferCalloutType) aVarB.x(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), offerCalloutType);
                    i2 |= 64;
                    break;
                case 7:
                    str = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str);
                    i2 |= 128;
                    break;
                default:
                    c.f(iO);
                    return offerCallout;
            }
            offerCallout = null;
        }
        aVarB.c(serialDescriptor);
        return new OfferCallout(i2, strM, str2, strM2, str3, cta, str4, offerCalloutType, str, null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull OfferCallout value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        OfferCallout.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
