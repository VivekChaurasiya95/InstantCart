package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/Cta.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/Cta;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/Cta;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/Cta;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Cta$$serializer implements f0 {

    @NotNull
    public static final Cta$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Cta$$serializer cta$$serializer = new Cta$$serializer();
        INSTANCE = cta$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.Cta", cta$$serializer, 10);
        l1Var.k("link", true);
        l1Var.k("creativeId", true);
        l1Var.k("analytics", true);
        l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, true);
        l1Var.k("type", true);
        l1Var.k("metaInfo", true);
        l1Var.k("subtext", true);
        l1Var.k("disabledText", true);
        l1Var.k("strikethroughText", true);
        l1Var.k("dlsType", true);
        descriptor = l1Var;
    }

    private Cta$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(Analytics$$serializer.INSTANCE), j.x(z1Var), j.x(z1Var), j.x(CtaMetaInfo$$serializer.INSTANCE), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Cta deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str = null;
        boolean z = true;
        String str2 = null;
        int i2 = 0;
        String str3 = null;
        String str4 = null;
        Analytics analytics = null;
        String str5 = null;
        String str6 = null;
        CtaMetaInfo ctaMetaInfo = null;
        String str7 = null;
        String str8 = null;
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
                    str4 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str4);
                    i2 |= 2;
                    break;
                case 2:
                    analytics = (Analytics) aVarB.n(serialDescriptor, 2, Analytics$$serializer.INSTANCE, analytics);
                    i2 |= 4;
                    break;
                case 3:
                    str5 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str5);
                    i2 |= 8;
                    break;
                case 4:
                    str6 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str6);
                    i2 |= 16;
                    break;
                case 5:
                    ctaMetaInfo = (CtaMetaInfo) aVarB.n(serialDescriptor, 5, CtaMetaInfo$$serializer.INSTANCE, ctaMetaInfo);
                    i2 |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str7);
                    i2 |= 64;
                    break;
                case 7:
                    str8 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str8);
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
        return new Cta(i2, str3, str4, analytics, str5, str6, ctaMetaInfo, str7, str8, str2, str, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Cta value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        Cta.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
