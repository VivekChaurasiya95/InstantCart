package in.swiggy.android.swiggylynx.plugin.dinersCart.data;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.payu.threeDS2.constants.LoggingConstants;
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
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/RestaurantMenuConfig;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class RestaurantMenuConfig$$serializer implements f0 {

    @NotNull
    public static final RestaurantMenuConfig$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        RestaurantMenuConfig$$serializer restaurantMenuConfig$$serializer = new RestaurantMenuConfig$$serializer();
        INSTANCE = restaurantMenuConfig$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig", restaurantMenuConfig$$serializer, 7);
        l1Var.k(LoggingConstants.VERSION_KEY, false);
        l1Var.k("menu_layout", false);
        l1Var.k("audio_enabled", false);
        l1Var.k("theme_info", false);
        l1Var.k("is_new_pin_flow", true);
        l1Var.k("isNewPaymentFlow", true);
        l1Var.k("legal_drinking_age_config", true);
        descriptor = l1Var;
    }

    private RestaurantMenuConfig$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = RestaurantMenuConfig.f65270h;
        h hVar = h.f88527a;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a(), hVar, lazyArr[3].getF87262a(), hVar, hVar, j.x(LegalDrinkingAgeConfig$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final RestaurantMenuConfig deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = RestaurantMenuConfig.f65270h;
        RestaurantMenuConfig restaurantMenuConfig = null;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        DigitalMenuVersion digitalMenuVersion = null;
        DigitalMenuLayout digitalMenuLayout = null;
        DigitalMenuTheme digitalMenuTheme = null;
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    digitalMenuVersion = (DigitalMenuVersion) aVarB.x(serialDescriptor, 0, (b) lazyArr[0].getF87262a(), digitalMenuVersion);
                    i2 |= 1;
                    break;
                case 1:
                    digitalMenuLayout = (DigitalMenuLayout) aVarB.x(serialDescriptor, 1, (b) lazyArr[1].getF87262a(), digitalMenuLayout);
                    i2 |= 2;
                    break;
                case 2:
                    z2 = aVarB.z(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    digitalMenuTheme = (DigitalMenuTheme) aVarB.x(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), digitalMenuTheme);
                    i2 |= 8;
                    break;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z4 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) aVarB.n(serialDescriptor, 6, LegalDrinkingAgeConfig$$serializer.INSTANCE, legalDrinkingAgeConfig);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return restaurantMenuConfig;
            }
            restaurantMenuConfig = null;
        }
        aVarB.c(serialDescriptor);
        return new RestaurantMenuConfig(i2, digitalMenuVersion, digitalMenuLayout, z2, digitalMenuTheme, z3, z4, legalDrinkingAgeConfig);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull RestaurantMenuConfig value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = RestaurantMenuConfig.f65270h;
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) lazyArr[0].getF87262a();
        DigitalMenuVersion digitalMenuVersion = value.f65271a;
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = value.f65276g;
        boolean z = value.f65275f;
        boolean z2 = value.f65274e;
        bVarB.C(serialDescriptor, 0, hVar, digitalMenuVersion);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), value.b);
        bVarB.y(serialDescriptor, 2, value.f65272c);
        bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), value.f65273d);
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 4, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 5, z);
        }
        if (bVarB.o(serialDescriptor) || legalDrinkingAgeConfig != null) {
            bVarB.i(serialDescriptor, 6, LegalDrinkingAgeConfig$$serializer.INSTANCE, legalDrinkingAgeConfig);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
