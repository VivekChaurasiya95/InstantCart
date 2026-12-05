package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.model.LabelFont;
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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class TextInfo$$serializer implements f0 {

    @NotNull
    public static final TextInfo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        TextInfo$$serializer textInfo$$serializer = new TextInfo$$serializer();
        INSTANCE = textInfo$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo", textInfo$$serializer, 6);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("subtitle", false);
        l1Var.k("titleColor", false);
        l1Var.k("subtitleColor", false);
        l1Var.k("titleFont", true);
        l1Var.k("subtitleFont", true);
        descriptor = l1Var;
    }

    private TextInfo$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = TextInfo.$childSerializers;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x((KSerializer) lazyArr[4].getF87262a()), j.x((KSerializer) lazyArr[5].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final TextInfo deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = TextInfo.$childSerializers;
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        LabelFont labelFont = null;
        LabelFont labelFont2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    labelFont = (LabelFont) aVarB.n(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), labelFont);
                    i2 |= 16;
                    break;
                case 5:
                    labelFont2 = (LabelFont) aVarB.n(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), labelFont2);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new TextInfo(i2, str, str2, str3, str4, labelFont, labelFont2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull TextInfo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        TextInfo.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
