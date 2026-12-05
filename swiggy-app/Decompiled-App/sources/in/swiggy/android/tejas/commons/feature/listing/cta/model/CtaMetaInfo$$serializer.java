package in.swiggy.android.tejas.commons.feature.listing.cta.model;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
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
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CtaMetaInfo$$serializer implements f0 {

    @NotNull
    public static final CtaMetaInfo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CtaMetaInfo$$serializer ctaMetaInfo$$serializer = new CtaMetaInfo$$serializer();
        INSTANCE = ctaMetaInfo$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo", ctaMetaInfo$$serializer, 19);
        l1Var.k("floating", true);
        l1Var.k("underlined", true);
        l1Var.k("ctaBgColor", true);
        l1Var.k("ctaBorderColor", true);
        l1Var.k("ctaTextColor", true);
        l1Var.k("ctaSubTextColor", true);
        l1Var.k("ctaBgImage", true);
        l1Var.k("ctaImage", true);
        l1Var.k("loaderTimer", true);
        l1Var.k("lottieUrl", true);
        l1Var.k("paddingInfo", true);
        l1Var.k("aspectRatio", true);
        l1Var.k("leadingAssetIds", true);
        l1Var.k("backgroundGradientColors", true);
        l1Var.k("ctaTextFont", true);
        l1Var.k("cornerRadius", true);
        l1Var.k(ComposeSessionReplayConstants.CSS.HEIGHT, true);
        l1Var.k("requestContext", true);
        l1Var.k("ctaPresentation", true);
        descriptor = l1Var;
    }

    private CtaMetaInfo$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = CtaMetaInfo.$childSerializers;
        h hVar = h.f88527a;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(hVar), hVar, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(v0.f88578a), j.x(z1Var), j.x(PaddingInfo.a.INSTANCE), j.x(e0.f88518a), j.x((KSerializer) lazyArr[12].getF87262a()), j.x((KSerializer) lazyArr[13].getF87262a()), j.x((KSerializer) lazyArr[14].getF87262a()), j.x((KSerializer) lazyArr[15].getF87262a()), j.x((KSerializer) lazyArr[16].getF87262a()), j.x((KSerializer) lazyArr[17].getF87262a()), lazyArr[18].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CtaMetaInfo deserialize(@NotNull Decoder decoder) {
        Boolean bool;
        String str;
        int i2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = CtaMetaInfo.$childSerializers;
        Float f2 = null;
        PaddingInfo paddingInfo = null;
        String str2 = null;
        Long l2 = null;
        List list = null;
        String str3 = null;
        int i3 = 0;
        LabelFont labelFont = null;
        List list2 = null;
        CornerRadius cornerRadius = null;
        Dimension dimension = null;
        List list3 = null;
        CtaPresentation ctaPresentation = null;
        String str4 = null;
        boolean z = true;
        boolean z2 = false;
        Boolean bool2 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    bool = bool2;
                    z = false;
                    f2 = f2;
                    bool2 = bool;
                    str3 = str3;
                    break;
                case 0:
                    bool = (Boolean) aVarB.n(serialDescriptor, 0, h.f88527a, bool2);
                    i3 |= 1;
                    str5 = str5;
                    str4 = str4;
                    f2 = f2;
                    bool2 = bool;
                    str3 = str3;
                    break;
                case 1:
                    f2 = f2;
                    str3 = str3;
                    z2 = aVarB.z(serialDescriptor, 1);
                    i3 |= 2;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 2:
                    str = str4;
                    str5 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str5);
                    i3 |= 4;
                    str4 = str;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 3:
                    str = str4;
                    str6 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str6);
                    i3 |= 8;
                    str4 = str;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 4:
                    str = str4;
                    str7 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str7);
                    i3 |= 16;
                    str4 = str;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 5:
                    str = str4;
                    str8 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str8);
                    i3 |= 32;
                    str4 = str;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 6:
                    f2 = f2;
                    str3 = str3;
                    str4 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str4);
                    i3 |= 64;
                    f2 = f2;
                    str3 = str3;
                    break;
                case 7:
                    str3 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str3);
                    i3 |= 128;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 8:
                    str3 = str3;
                    str4 = str4;
                    l2 = (Long) aVarB.n(serialDescriptor, 8, v0.f88578a, l2);
                    i3 |= 256;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 9:
                    str3 = str3;
                    str4 = str4;
                    str2 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str2);
                    i3 |= 512;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 10:
                    str3 = str3;
                    str4 = str4;
                    paddingInfo = (PaddingInfo) aVarB.n(serialDescriptor, 10, PaddingInfo.a.INSTANCE, paddingInfo);
                    i3 |= 1024;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 11:
                    str3 = str3;
                    str4 = str4;
                    f2 = (Float) aVarB.n(serialDescriptor, 11, e0.f88518a, f2);
                    i3 |= Barcode.FORMAT_PDF417;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 12:
                    str3 = str3;
                    str4 = str4;
                    list = (List) aVarB.n(serialDescriptor, 12, (b) lazyArr[12].getF87262a(), list);
                    i3 |= 4096;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 13:
                    str3 = str3;
                    str4 = str4;
                    list2 = (List) aVarB.n(serialDescriptor, 13, (b) lazyArr[13].getF87262a(), list2);
                    i3 |= 8192;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 14:
                    str3 = str3;
                    str4 = str4;
                    labelFont = (LabelFont) aVarB.n(serialDescriptor, 14, (b) lazyArr[14].getF87262a(), labelFont);
                    i3 |= 16384;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 15:
                    cornerRadius = (CornerRadius) aVarB.n(serialDescriptor, 15, (b) lazyArr[15].getF87262a(), cornerRadius);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 16:
                    dimension = (Dimension) aVarB.n(serialDescriptor, 16, (b) lazyArr[16].getF87262a(), dimension);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 17:
                    list3 = (List) aVarB.n(serialDescriptor, 17, (b) lazyArr[17].getF87262a(), list3);
                    i2 = 131072;
                    i3 |= i2;
                    str4 = str4;
                    str3 = str3;
                    break;
                case 18:
                    ctaPresentation = (CtaPresentation) aVarB.x(serialDescriptor, 18, (b) lazyArr[18].getF87262a(), ctaPresentation);
                    i2 = 262144;
                    i3 |= i2;
                    str4 = str4;
                    str3 = str3;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        Float f3 = f2;
        String str9 = str3;
        aVarB.c(serialDescriptor);
        Dimension dimension2 = dimension;
        return new CtaMetaInfo(i3, bool2, z2, str5, str6, str7, str8, str4, str9, l2, str2, paddingInfo, f3, list, list2, labelFont, cornerRadius, dimension2, list3, ctaPresentation, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull CtaMetaInfo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        CtaMetaInfo.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
