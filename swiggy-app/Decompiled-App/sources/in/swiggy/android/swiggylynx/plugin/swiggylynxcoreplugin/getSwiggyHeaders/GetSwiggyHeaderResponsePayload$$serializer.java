package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders;

import com.appsflyer.attribution.RequestError;
import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class GetSwiggyHeaderResponsePayload$$serializer implements f0 {

    @NotNull
    public static final GetSwiggyHeaderResponsePayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GetSwiggyHeaderResponsePayload$$serializer getSwiggyHeaderResponsePayload$$serializer = new GetSwiggyHeaderResponsePayload$$serializer();
        INSTANCE = getSwiggyHeaderResponsePayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload", getSwiggyHeaderResponsePayload$$serializer, 63);
        l1Var.k("tid", true);
        l1Var.k("sid", true);
        l1Var.k(CLConstants.SALT_FIELD_DEVICE_ID, true);
        l1Var.k(AnalyticsAttribute.USER_ID_ATTRIBUTE, true);
        l1Var.k("currentLocation", true);
        l1Var.k(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, false);
        l1Var.k("version-code", false);
        l1Var.k("swuid", false);
        l1Var.k("address", false);
        l1Var.k("platform", false);
        l1Var.k("analyticsPlatform", false);
        l1Var.k("appVersion", true);
        l1Var.k(AnalyticsAttribute.OS_VERSION_ATTRIBUTE, true);
        l1Var.k(AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, true);
        l1Var.k("cartAddressId", false);
        l1Var.k("marketplaceId", false);
        l1Var.k("marketplaceCategory", false);
        l1Var.k(SubscriptionPurchaseResolver.QUERY_PARAM_BL, false);
        l1Var.k("service-line", true);
        l1Var.k("isFromBottomBar", false);
        l1Var.k("x-web-checkout-flow", false);
        l1Var.k("payment-secret-key", false);
        l1Var.k("mainText", true);
        l1Var.k("addressId", true);
        l1Var.k("lat", true);
        l1Var.k("lng", true);
        l1Var.k("name", true);
        l1Var.k(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, true);
        l1Var.k("annotationTag", true);
        l1Var.k("isux4", true);
        l1Var.k("user-agent", true);
        l1Var.k("accessibility-enabled", true);
        l1Var.k("referrer", true);
        l1Var.k("cityid", true);
        l1Var.k("x-oztok", true);
        l1Var.k("isImBottomBarXpEnabled", true);
        l1Var.k("isQuicks", true);
        l1Var.k("hideBackButton", true);
        l1Var.k("retainedCartOrderId", true);
        l1Var.k("cartSource", true);
        l1Var.k("cartEntry", true);
        l1Var.k("cartPagePrefetch", true);
        l1Var.k("storeId", true);
        l1Var.k("jid", true);
        l1Var.k("appsflyerId", true);
        l1Var.k("openInstamartHomePageOnExit", false);
        l1Var.k("isNativeInstamart", false);
        l1Var.k("segmentedImAggregator", true);
        l1Var.k("im_native_migration_search", false);
        l1Var.k("x-channel", true);
        l1Var.k("application_name", true);
        l1Var.k("category", true);
        l1Var.k("pl-version", false);
        l1Var.k("im_native_migration_l2", false);
        l1Var.k("isR1FA", true);
        l1Var.k("location_context", true);
        l1Var.k("x-deploymenttype", true);
        l1Var.k("fullscreenStatusbarHeight", true);
        l1Var.k("fullscreenBottomOffset", true);
        l1Var.k("x-theme", true);
        l1Var.k("heroinlinexpconfig", true);
        l1Var.k("assortment_3_enabled", true);
        l1Var.k("foodcartheaders", true);
        descriptor = l1Var;
    }

    private GetSwiggyHeaderResponsePayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, z1Var, z1Var, z1Var, j.x(z1Var), z1Var, z1Var, z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, z1Var, j.x(z1Var), z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final GetSwiggyHeaderResponsePayload deserialize(@NotNull Decoder decoder) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        boolean z = true;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        String strM13 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        String str22 = null;
        int i10 = 0;
        String str23 = null;
        String str24 = null;
        String str25 = null;
        String str26 = null;
        String str27 = null;
        String str28 = null;
        String str29 = null;
        String str30 = null;
        String str31 = null;
        String str32 = null;
        String str33 = null;
        String str34 = null;
        String str35 = null;
        String str36 = null;
        String strM14 = null;
        String strM15 = null;
        String str37 = null;
        String strM16 = null;
        String str38 = null;
        String str39 = null;
        String str40 = null;
        String str41 = null;
        String strM17 = null;
        String str42 = null;
        String str43 = null;
        String str44 = null;
        String str45 = null;
        String str46 = null;
        int i11 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str2 = str2;
                    str6 = str6;
                    i2 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    z = false;
                    str16 = str16;
                    str15 = str15;
                    str3 = str3;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 0:
                    i2 = i10 | 1;
                    str16 = str16;
                    str3 = str3;
                    str15 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str15);
                    i11 = i11;
                    str = str;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 1:
                    i2 = i10 | 2;
                    str17 = str17;
                    str3 = str3;
                    str16 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str16);
                    i11 = i11;
                    str = str;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 2:
                    int i12 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i12 | 4;
                    str17 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str17);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 3:
                    int i13 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i13 | 8;
                    str18 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str18);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 4:
                    int i14 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i14 | 16;
                    str19 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str19);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 5:
                    int i15 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i15 | 32;
                    strM5 = aVarB.m(serialDescriptor, 5);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 6:
                    int i16 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i16 | 64;
                    strM10 = aVarB.m(serialDescriptor, 6);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 7:
                    int i17 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    strM = aVarB.m(serialDescriptor, 7);
                    i2 = i17 | 128;
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 8:
                    int i18 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    strM2 = aVarB.m(serialDescriptor, 8);
                    i2 = i18 | 256;
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 9:
                    int i19 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    strM3 = aVarB.m(serialDescriptor, 9);
                    i2 = i19 | 512;
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 10:
                    int i20 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    strM4 = aVarB.m(serialDescriptor, 10);
                    i2 = i20 | 1024;
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 11:
                    int i21 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    String str47 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str20);
                    i2 = i21 | Barcode.FORMAT_PDF417;
                    str20 = str47;
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 12:
                    int i22 = i10;
                    str23 = str23;
                    str41 = str41;
                    i3 = i11;
                    i2 = i22 | 4096;
                    str21 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str21);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 13:
                    String str48 = str41;
                    i3 = i11;
                    int i23 = i10;
                    str23 = str23;
                    str41 = str48;
                    i2 = i23 | 8192;
                    str22 = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str22);
                    str16 = str16;
                    str3 = str3;
                    str = str;
                    i11 = i3;
                    str41 = str41;
                    str23 = str23;
                    i10 = i2;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 14:
                    i4 = i11;
                    strM6 = aVarB.m(serialDescriptor, 14);
                    i5 = i10 | 16384;
                    int i24 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i24;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 15:
                    i4 = i11;
                    strM7 = aVarB.m(serialDescriptor, 15);
                    i5 = i10 | MessageValidator.MAX_MESSAGE_LEN;
                    int i25 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i25;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 16:
                    i4 = i11;
                    strM8 = aVarB.m(serialDescriptor, 16);
                    i5 = i10 | Streams.DEFAULT_BUFFER_SIZE;
                    int i26 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i26;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 17:
                    i4 = i11;
                    strM9 = aVarB.m(serialDescriptor, 17);
                    i5 = i10 | 131072;
                    int i27 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i27;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 18:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 262144;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str23 = (String) aVarB.n(serialDescriptor, 18, z1.f88597a, str23);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    i4 = i11;
                    strM11 = aVarB.m(serialDescriptor, 19);
                    i5 = i10 | 524288;
                    int i28 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i28;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 20:
                    i4 = i11;
                    strM12 = aVarB.m(serialDescriptor, 20);
                    i5 = i10 | 1048576;
                    int i29 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i29;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 21:
                    i4 = i11;
                    strM13 = aVarB.m(serialDescriptor, 21);
                    i5 = i10 | 2097152;
                    int i210 = i4;
                    str41 = str41;
                    str3 = str3;
                    i11 = i210;
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 22:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 4194304;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str24 = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str24);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 23:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 8388608;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str25 = (String) aVarB.n(serialDescriptor, 23, z1.f88597a, str25);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 24:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 16777216;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str26 = (String) aVarB.n(serialDescriptor, 24, z1.f88597a, str26);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 25:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 33554432;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str27 = (String) aVarB.n(serialDescriptor, 25, z1.f88597a, str27);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 26:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 67108864;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str28 = (String) aVarB.n(serialDescriptor, 26, z1.f88597a, str28);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 134217728;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str29 = (String) aVarB.n(serialDescriptor, 27, z1.f88597a, str29);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 28:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 268435456;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str30 = (String) aVarB.n(serialDescriptor, 28, z1.f88597a, str30);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 29:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 536870912;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str31 = (String) aVarB.n(serialDescriptor, 29, z1.f88597a, str31);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 30:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | 1073741824;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str32 = (String) aVarB.n(serialDescriptor, 30, z1.f88597a, str32);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 31:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    i5 = i10 | Integer.MIN_VALUE;
                    str41 = str41;
                    str3 = str3;
                    i11 = i11;
                    str33 = (String) aVarB.n(serialDescriptor, 31, z1.f88597a, str33);
                    i10 = i5;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 32:
                    str2 = str2;
                    i6 = i11 | 1;
                    str34 = (String) aVarB.n(serialDescriptor, 32, z1.f88597a, str34);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    i11 = i6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 33:
                    str2 = str2;
                    i6 = i11 | 2;
                    str41 = str41;
                    str35 = (String) aVarB.n(serialDescriptor, 33, z1.f88597a, str35);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    i11 = i6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 34:
                    i7 = i11 | 4;
                    str36 = (String) aVarB.n(serialDescriptor, 34, z1.f88597a, str36);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    i7 = i11 | 8;
                    str37 = (String) aVarB.n(serialDescriptor, 35, z1.f88597a, str37);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 36:
                    i7 = i11 | 16;
                    str38 = (String) aVarB.n(serialDescriptor, 36, z1.f88597a, str38);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 37:
                    i7 = i11 | 32;
                    str39 = (String) aVarB.n(serialDescriptor, 37, z1.f88597a, str39);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 38:
                    i7 = i11 | 64;
                    str40 = (String) aVarB.n(serialDescriptor, 38, z1.f88597a, str40);
                    str41 = str41;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 39:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    int i30 = i11;
                    str3 = str3;
                    i7 = i30 | 128;
                    str41 = (String) aVarB.n(serialDescriptor, 39, z1.f88597a, str41);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 40:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    int i31 = i11;
                    str3 = str3;
                    i7 = i31 | 256;
                    str42 = (String) aVarB.n(serialDescriptor, 40, z1.f88597a, str42);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    int i32 = i11;
                    str3 = str3;
                    i7 = i32 | 512;
                    str43 = (String) aVarB.n(serialDescriptor, 41, z1.f88597a, str43);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 42:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    int i33 = i11;
                    str3 = str3;
                    i7 = i33 | 1024;
                    str44 = (String) aVarB.n(serialDescriptor, 42, z1.f88597a, str44);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 43:
                    str = str;
                    str2 = str2;
                    str6 = str6;
                    int i34 = i11;
                    str3 = str3;
                    String str49 = (String) aVarB.n(serialDescriptor, 43, z1.f88597a, str45);
                    i7 = i34 | Barcode.FORMAT_PDF417;
                    str45 = str49;
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    str = str;
                    i11 = i7;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 44:
                    str2 = str2;
                    i6 = i11 | 4096;
                    str46 = (String) aVarB.n(serialDescriptor, 44, z1.f88597a, str46);
                    str16 = str16;
                    str3 = str3;
                    str6 = str6;
                    i11 = i6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 45:
                    str = str;
                    str6 = str6;
                    strM14 = aVarB.m(serialDescriptor, 45);
                    str2 = str2;
                    i11 |= 8192;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 46:
                    String str50 = str2;
                    strM15 = aVarB.m(serialDescriptor, 46);
                    i8 = i11 | 16384;
                    str2 = str50;
                    i11 = i8;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 47:
                    str = str;
                    str6 = str6;
                    String str51 = (String) aVarB.n(serialDescriptor, 47, z1.f88597a, str2);
                    i11 |= MessageValidator.MAX_MESSAGE_LEN;
                    str2 = str51;
                    str6 = str6;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    str2 = str2;
                    strM16 = aVarB.m(serialDescriptor, 48);
                    i8 = i11 | Streams.DEFAULT_BUFFER_SIZE;
                    i11 = i8;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 49:
                    str2 = str2;
                    str = str;
                    str6 = (String) aVarB.n(serialDescriptor, 49, z1.f88597a, str6);
                    i11 |= 131072;
                    str = str;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 50:
                    str = (String) aVarB.n(serialDescriptor, 50, z1.f88597a, str);
                    i9 = i11 | 262144;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 51:
                    str4 = (String) aVarB.n(serialDescriptor, 51, z1.f88597a, str4);
                    i9 = i11 | 524288;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 52:
                    str13 = (String) aVarB.n(serialDescriptor, 52, z1.f88597a, str13);
                    i9 = i11 | 1048576;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 53:
                    str2 = str2;
                    strM17 = aVarB.m(serialDescriptor, 53);
                    i11 |= 2097152;
                    str16 = str16;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 54:
                    str14 = (String) aVarB.n(serialDescriptor, 54, z1.f88597a, str14);
                    i9 = i11 | 4194304;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 55:
                    str8 = (String) aVarB.n(serialDescriptor, 55, z1.f88597a, str8);
                    i9 = i11 | 8388608;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 56:
                    str9 = (String) aVarB.n(serialDescriptor, 56, z1.f88597a, str9);
                    i9 = i11 | 16777216;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 57:
                    str10 = (String) aVarB.n(serialDescriptor, 57, z1.f88597a, str10);
                    i9 = i11 | 33554432;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 58:
                    str11 = (String) aVarB.n(serialDescriptor, 58, z1.f88597a, str11);
                    i9 = i11 | 67108864;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 59:
                    str12 = (String) aVarB.n(serialDescriptor, 59, z1.f88597a, str12);
                    i9 = i11 | 134217728;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    str5 = (String) aVarB.n(serialDescriptor, 60, z1.f88597a, str5);
                    i9 = i11 | 268435456;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 61:
                    str3 = (String) aVarB.n(serialDescriptor, 61, z1.f88597a, str3);
                    i9 = i11 | 536870912;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                case 62:
                    str7 = (String) aVarB.n(serialDescriptor, 62, z1.f88597a, str7);
                    i9 = i11 | 1073741824;
                    i11 = i9;
                    str16 = str16;
                    str6 = str6;
                    str16 = str16;
                    str2 = str2;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        String str52 = str2;
        String str53 = str6;
        String str54 = str17;
        int i35 = i10;
        String str55 = str23;
        String str56 = str41;
        int i36 = i11;
        String str57 = str3;
        String str58 = str15;
        String str59 = str16;
        aVarB.c(serialDescriptor);
        return new GetSwiggyHeaderResponsePayload(i35, i36, str58, str59, str54, str18, str19, strM5, strM10, strM, strM2, strM3, strM4, str20, str21, str22, strM6, strM7, strM8, strM9, str55, strM11, strM12, strM13, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str56, str42, str43, str44, str45, str46, strM14, strM15, str52, strM16, str53, str, str4, str13, strM17, str14, str8, str9, str10, str11, str12, str5, str57, str7);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022d  */
    /* JADX WARN: Code duplicated, block: B:105:0x023f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0251  */
    /* JADX WARN: Code duplicated, block: B:115:0x0263  */
    /* JADX WARN: Code duplicated, block: B:120:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0287  */
    /* JADX WARN: Code duplicated, block: B:128:0x0296  */
    /* JADX WARN: Code duplicated, block: B:129:0x0299  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:14:0x0079  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:160:0x030b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x030d  */
    /* JADX WARN: Code duplicated, block: B:165:0x031d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x031f  */
    /* JADX WARN: Code duplicated, block: B:170:0x033d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x033f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0356 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x0358  */
    /* JADX WARN: Code duplicated, block: B:180:0x0368 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x036a  */
    /* JADX WARN: Code duplicated, block: B:185:0x037a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x037c  */
    /* JADX WARN: Code duplicated, block: B:190:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x039e  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:200:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x03be  */
    /* JADX WARN: Code duplicated, block: B:205:0x03cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code duplicated, block: B:210:0x03dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x03de  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:216:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:220:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:225:0x040c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x040e  */
    /* JADX WARN: Code duplicated, block: B:230:0x041c  */
    /* JADX WARN: Code duplicated, block: B:232:0x0420  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:40:0x0138  */
    /* JADX WARN: Code duplicated, block: B:45:0x0148  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:55:0x0199  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0209  */
    /* JADX WARN: Code duplicated, block: B:95:0x021b  */
    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull GetSwiggyHeaderResponsePayload value) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        z1 z1Var;
        encoder.getClass();
        value.getClass();
        String str22 = value.j0;
        String str23 = value.i0;
        String str24 = value.h0;
        String str25 = value.g0;
        String str26 = value.f0;
        String str27 = value.e0;
        String str28 = value.d0;
        String str29 = value.c0;
        String str30 = value.Z;
        String str31 = value.Y;
        String str32 = value.X;
        String str33 = value.V;
        String str34 = value.S;
        String str35 = value.R;
        String str36 = value.Q;
        String str37 = value.P;
        String str38 = value.O;
        String str39 = value.N;
        String str40 = value.M;
        String str41 = value.L;
        String str42 = value.f65741e;
        String str43 = value.f65740d;
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        if (!bVarB.o(serialDescriptor)) {
            str = str31;
            if (value.f65738a != null) {
            }
            if (bVarB.o(serialDescriptor) || value.b != null) {
                bVarB.i(serialDescriptor, 1, z1.f88597a, value.b);
            }
            if (bVarB.o(serialDescriptor) || value.f65739c != null) {
                bVarB.i(serialDescriptor, 2, z1.f88597a, value.f65739c);
            }
            if (bVarB.o(serialDescriptor) || str43 != null) {
                bVarB.i(serialDescriptor, 3, z1.f88597a, str43);
            }
            if (bVarB.o(serialDescriptor) || str42 != null) {
                bVarB.i(serialDescriptor, 4, z1.f88597a, str42);
            }
            String str44 = value.f65742f;
            str2 = value.K;
            str3 = value.J;
            str4 = value.I;
            str5 = value.H;
            str6 = value.G;
            str7 = value.F;
            str8 = value.E;
            str9 = value.D;
            str10 = value.C;
            str11 = value.B;
            str12 = value.A;
            str13 = value.z;
            str14 = value.y;
            str15 = value.x;
            str16 = value.w;
            str17 = value.s;
            str18 = value.n;
            str19 = value.f65749m;
            str20 = value.f65748l;
            bVarB.z(serialDescriptor, 5, str44);
            bVarB.z(serialDescriptor, 6, value.f65743g);
            bVarB.z(serialDescriptor, 7, value.f65744h);
            bVarB.z(serialDescriptor, 8, value.f65745i);
            bVarB.z(serialDescriptor, 9, value.f65746j);
            bVarB.z(serialDescriptor, 10, value.f65747k);
            if (bVarB.o(serialDescriptor) || str20 != null) {
                bVarB.i(serialDescriptor, 11, z1.f88597a, str20);
            }
            if (bVarB.o(serialDescriptor) || str19 != null) {
                bVarB.i(serialDescriptor, 12, z1.f88597a, str19);
            }
            if (bVarB.o(serialDescriptor) || str18 != null) {
                bVarB.i(serialDescriptor, 13, z1.f88597a, str18);
            }
            bVarB.z(serialDescriptor, 14, value.o);
            bVarB.z(serialDescriptor, 15, value.p);
            bVarB.z(serialDescriptor, 16, value.q);
            bVarB.z(serialDescriptor, 17, value.r);
            if (bVarB.o(serialDescriptor) || str17 != null) {
                bVarB.i(serialDescriptor, 18, z1.f88597a, str17);
            }
            bVarB.z(serialDescriptor, 19, value.t);
            bVarB.z(serialDescriptor, 20, value.u);
            bVarB.z(serialDescriptor, 21, value.v);
            if (bVarB.o(serialDescriptor) || str16 != null) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str16);
            }
            if (bVarB.o(serialDescriptor) || str15 != null) {
                bVarB.i(serialDescriptor, 23, z1.f88597a, str15);
            }
            if (bVarB.o(serialDescriptor) || str14 != null) {
                bVarB.i(serialDescriptor, 24, z1.f88597a, str14);
            }
            if (bVarB.o(serialDescriptor) || str13 != null) {
                bVarB.i(serialDescriptor, 25, z1.f88597a, str13);
            }
            if (bVarB.o(serialDescriptor) || str12 != null) {
                bVarB.i(serialDescriptor, 26, z1.f88597a, str12);
            }
            if (bVarB.o(serialDescriptor) || str11 != null) {
                bVarB.i(serialDescriptor, 27, z1.f88597a, str11);
            }
            if (bVarB.o(serialDescriptor) || str10 != null) {
                bVarB.i(serialDescriptor, 28, z1.f88597a, str10);
            }
            if (bVarB.o(serialDescriptor) || str9 != null) {
                bVarB.i(serialDescriptor, 29, z1.f88597a, str9);
            }
            if (bVarB.o(serialDescriptor) || str8 != null) {
                bVarB.i(serialDescriptor, 30, z1.f88597a, str8);
            }
            if (bVarB.o(serialDescriptor) || str7 != null) {
                bVarB.i(serialDescriptor, 31, z1.f88597a, str7);
            }
            if (bVarB.o(serialDescriptor) || str6 != null) {
                bVarB.i(serialDescriptor, 32, z1.f88597a, str6);
            }
            if (bVarB.o(serialDescriptor) || str5 != null) {
                bVarB.i(serialDescriptor, 33, z1.f88597a, str5);
            }
            if (bVarB.o(serialDescriptor) || str4 != null) {
                bVarB.i(serialDescriptor, 34, z1.f88597a, str4);
            }
            if (bVarB.o(serialDescriptor) || str3 != null) {
                bVarB.i(serialDescriptor, 35, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor) || str2 != null) {
                bVarB.i(serialDescriptor, 36, z1.f88597a, str2);
            }
            if (bVarB.o(serialDescriptor)) {
                str21 = str41;
                if (!Intrinsics.e(str21, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                }
                if (bVarB.o(serialDescriptor) || str40 != null) {
                    bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
                }
                if (bVarB.o(serialDescriptor) || str39 != null) {
                    bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
                }
                if (bVarB.o(serialDescriptor) || str38 != null) {
                    bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
                }
                if (bVarB.o(serialDescriptor) || str37 != null) {
                    bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
                }
                if (bVarB.o(serialDescriptor) || str36 != null) {
                    bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
                }
                if (bVarB.o(serialDescriptor) || str35 != null) {
                    bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
                }
                if (bVarB.o(serialDescriptor) || str34 != null) {
                    bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
                }
                bVarB.z(serialDescriptor, 45, value.T);
                bVarB.z(serialDescriptor, 46, value.U);
                if (bVarB.o(serialDescriptor) || str33 != 0) {
                    bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
                }
                bVarB.z(serialDescriptor, 48, value.W);
                if (bVarB.o(serialDescriptor) || str32 != 0) {
                    bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
                }
                if (bVarB.o(serialDescriptor) || str != null) {
                    bVarB.i(serialDescriptor, 50, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor) || str30 != null) {
                    bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
                }
                z1Var = z1.f88597a;
                bVarB.i(serialDescriptor, 52, z1Var, value.a0);
                bVarB.z(serialDescriptor, 53, value.b0);
                if (bVarB.o(serialDescriptor) || str29 != null) {
                    bVarB.i(serialDescriptor, 54, z1Var, str29);
                }
                if (bVarB.o(serialDescriptor) || str28 != null) {
                    bVarB.i(serialDescriptor, 55, z1Var, str28);
                }
                if (bVarB.o(serialDescriptor) || str27 != null) {
                    bVarB.i(serialDescriptor, 56, z1Var, str27);
                }
                if (bVarB.o(serialDescriptor) || str26 != null) {
                    bVarB.i(serialDescriptor, 57, z1Var, str26);
                }
                if (bVarB.o(serialDescriptor) || str25 != null) {
                    bVarB.i(serialDescriptor, 58, z1Var, str25);
                }
                if (bVarB.o(serialDescriptor) || str24 != null) {
                    bVarB.i(serialDescriptor, 59, z1Var, str24);
                }
                if (bVarB.o(serialDescriptor) || str23 != null) {
                    bVarB.i(serialDescriptor, 60, z1Var, str23);
                }
                if (bVarB.o(serialDescriptor) || str22 != null) {
                    bVarB.i(serialDescriptor, 61, z1Var, str22);
                }
                if (bVarB.o(serialDescriptor) || value.k0 != null) {
                    bVarB.i(serialDescriptor, 62, z1Var, value.k0);
                }
                bVarB.c(serialDescriptor);
            }
            str21 = str41;
            bVarB.i(serialDescriptor, 37, z1.f88597a, str21);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
            } else {
                bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
            } else {
                bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
            } else {
                bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
            } else {
                bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
            } else {
                bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
            } else {
                bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
            } else {
                bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
            }
            bVarB.z(serialDescriptor, 45, value.T);
            bVarB.z(serialDescriptor, 46, value.U);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
            } else {
                bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
            }
            bVarB.z(serialDescriptor, 48, value.W);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
            } else {
                bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 50, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
            } else {
                bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
            }
            z1Var = z1.f88597a;
            bVarB.i(serialDescriptor, 52, z1Var, value.a0);
            bVarB.z(serialDescriptor, 53, value.b0);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, z1Var, str29);
            } else {
                bVarB.i(serialDescriptor, 54, z1Var, str29);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 55, z1Var, str28);
            } else {
                bVarB.i(serialDescriptor, 55, z1Var, str28);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 56, z1Var, str27);
            } else {
                bVarB.i(serialDescriptor, 56, z1Var, str27);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, z1Var, str26);
            } else {
                bVarB.i(serialDescriptor, 57, z1Var, str26);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 58, z1Var, str25);
            } else {
                bVarB.i(serialDescriptor, 58, z1Var, str25);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 59, z1Var, str24);
            } else {
                bVarB.i(serialDescriptor, 59, z1Var, str24);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 60, z1Var, str23);
            } else {
                bVarB.i(serialDescriptor, 60, z1Var, str23);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 61, z1Var, str22);
            } else {
                bVarB.i(serialDescriptor, 61, z1Var, str22);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 62, z1Var, value.k0);
            } else {
                bVarB.i(serialDescriptor, 62, z1Var, value.k0);
            }
            bVarB.c(serialDescriptor);
        }
        str = str31;
        bVarB.i(serialDescriptor, 0, z1.f88597a, value.f65738a);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, value.b);
        } else {
            bVarB.i(serialDescriptor, 1, z1.f88597a, value.b);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, value.f65739c);
        } else {
            bVarB.i(serialDescriptor, 2, z1.f88597a, value.f65739c);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str43);
        } else {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str43);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str42);
        } else {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str42);
        }
        String str45 = value.f65742f;
        str2 = value.K;
        str3 = value.J;
        str4 = value.I;
        str5 = value.H;
        str6 = value.G;
        str7 = value.F;
        str8 = value.E;
        str9 = value.D;
        str10 = value.C;
        str11 = value.B;
        str12 = value.A;
        str13 = value.z;
        str14 = value.y;
        str15 = value.x;
        str16 = value.w;
        str17 = value.s;
        str18 = value.n;
        str19 = value.f65749m;
        str20 = value.f65748l;
        bVarB.z(serialDescriptor, 5, str45);
        bVarB.z(serialDescriptor, 6, value.f65743g);
        bVarB.z(serialDescriptor, 7, value.f65744h);
        bVarB.z(serialDescriptor, 8, value.f65745i);
        bVarB.z(serialDescriptor, 9, value.f65746j);
        bVarB.z(serialDescriptor, 10, value.f65747k);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str20);
        } else {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str20);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str19);
        } else {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str19);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 13, z1.f88597a, str18);
        } else {
            bVarB.i(serialDescriptor, 13, z1.f88597a, str18);
        }
        bVarB.z(serialDescriptor, 14, value.o);
        bVarB.z(serialDescriptor, 15, value.p);
        bVarB.z(serialDescriptor, 16, value.q);
        bVarB.z(serialDescriptor, 17, value.r);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 18, z1.f88597a, str17);
        } else {
            bVarB.i(serialDescriptor, 18, z1.f88597a, str17);
        }
        bVarB.z(serialDescriptor, 19, value.t);
        bVarB.z(serialDescriptor, 20, value.u);
        bVarB.z(serialDescriptor, 21, value.v);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str16);
        } else {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str16);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 23, z1.f88597a, str15);
        } else {
            bVarB.i(serialDescriptor, 23, z1.f88597a, str15);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 24, z1.f88597a, str14);
        } else {
            bVarB.i(serialDescriptor, 24, z1.f88597a, str14);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 25, z1.f88597a, str13);
        } else {
            bVarB.i(serialDescriptor, 25, z1.f88597a, str13);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 26, z1.f88597a, str12);
        } else {
            bVarB.i(serialDescriptor, 26, z1.f88597a, str12);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 27, z1.f88597a, str11);
        } else {
            bVarB.i(serialDescriptor, 27, z1.f88597a, str11);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 28, z1.f88597a, str10);
        } else {
            bVarB.i(serialDescriptor, 28, z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 29, z1.f88597a, str9);
        } else {
            bVarB.i(serialDescriptor, 29, z1.f88597a, str9);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 30, z1.f88597a, str8);
        } else {
            bVarB.i(serialDescriptor, 30, z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 31, z1.f88597a, str7);
        } else {
            bVarB.i(serialDescriptor, 31, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 32, z1.f88597a, str6);
        } else {
            bVarB.i(serialDescriptor, 32, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 33, z1.f88597a, str5);
        } else {
            bVarB.i(serialDescriptor, 33, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 34, z1.f88597a, str4);
        } else {
            bVarB.i(serialDescriptor, 34, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 35, z1.f88597a, str3);
        } else {
            bVarB.i(serialDescriptor, 35, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 36, z1.f88597a, str2);
        } else {
            bVarB.i(serialDescriptor, 36, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            str21 = str41;
            if (!Intrinsics.e(str21, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
            } else {
                bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
            } else {
                bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
            } else {
                bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
            } else {
                bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
            } else {
                bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
            } else {
                bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
            } else {
                bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
            }
            bVarB.z(serialDescriptor, 45, value.T);
            bVarB.z(serialDescriptor, 46, value.U);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
            } else {
                bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
            }
            bVarB.z(serialDescriptor, 48, value.W);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
            } else {
                bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 50, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
            } else {
                bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
            }
            z1Var = z1.f88597a;
            bVarB.i(serialDescriptor, 52, z1Var, value.a0);
            bVarB.z(serialDescriptor, 53, value.b0);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, z1Var, str29);
            } else {
                bVarB.i(serialDescriptor, 54, z1Var, str29);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 55, z1Var, str28);
            } else {
                bVarB.i(serialDescriptor, 55, z1Var, str28);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 56, z1Var, str27);
            } else {
                bVarB.i(serialDescriptor, 56, z1Var, str27);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, z1Var, str26);
            } else {
                bVarB.i(serialDescriptor, 57, z1Var, str26);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 58, z1Var, str25);
            } else {
                bVarB.i(serialDescriptor, 58, z1Var, str25);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 59, z1Var, str24);
            } else {
                bVarB.i(serialDescriptor, 59, z1Var, str24);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 60, z1Var, str23);
            } else {
                bVarB.i(serialDescriptor, 60, z1Var, str23);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 61, z1Var, str22);
            } else {
                bVarB.i(serialDescriptor, 61, z1Var, str22);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 62, z1Var, value.k0);
            } else {
                bVarB.i(serialDescriptor, 62, z1Var, value.k0);
            }
            bVarB.c(serialDescriptor);
        }
        str21 = str41;
        bVarB.i(serialDescriptor, 37, z1.f88597a, str21);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
        } else {
            bVarB.i(serialDescriptor, 38, z1.f88597a, str40);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
        } else {
            bVarB.i(serialDescriptor, 39, z1.f88597a, str39);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
        } else {
            bVarB.i(serialDescriptor, 40, z1.f88597a, str38);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
        } else {
            bVarB.i(serialDescriptor, 41, z1.f88597a, str37);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
        } else {
            bVarB.i(serialDescriptor, 42, z1.f88597a, str36);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
        } else {
            bVarB.i(serialDescriptor, 43, z1.f88597a, str35);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
        } else {
            bVarB.i(serialDescriptor, 44, z1.f88597a, str34);
        }
        bVarB.z(serialDescriptor, 45, value.T);
        bVarB.z(serialDescriptor, 46, value.U);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
        } else {
            bVarB.i(serialDescriptor, 47, z1.f88597a, str33);
        }
        bVarB.z(serialDescriptor, 48, value.W);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
        } else {
            bVarB.i(serialDescriptor, 49, z1.f88597a, str32);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 50, z1.f88597a, str);
        } else {
            bVarB.i(serialDescriptor, 50, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
        } else {
            bVarB.i(serialDescriptor, 51, z1.f88597a, str30);
        }
        z1Var = z1.f88597a;
        bVarB.i(serialDescriptor, 52, z1Var, value.a0);
        bVarB.z(serialDescriptor, 53, value.b0);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 54, z1Var, str29);
        } else {
            bVarB.i(serialDescriptor, 54, z1Var, str29);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 55, z1Var, str28);
        } else {
            bVarB.i(serialDescriptor, 55, z1Var, str28);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 56, z1Var, str27);
        } else {
            bVarB.i(serialDescriptor, 56, z1Var, str27);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 57, z1Var, str26);
        } else {
            bVarB.i(serialDescriptor, 57, z1Var, str26);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 58, z1Var, str25);
        } else {
            bVarB.i(serialDescriptor, 58, z1Var, str25);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 59, z1Var, str24);
        } else {
            bVarB.i(serialDescriptor, 59, z1Var, str24);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 60, z1Var, str23);
        } else {
            bVarB.i(serialDescriptor, 60, z1Var, str23);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 61, z1Var, str22);
        } else {
            bVarB.i(serialDescriptor, 61, z1Var, str22);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 62, z1Var, value.k0);
        } else {
            bVarB.i(serialDescriptor, 62, z1Var, value.k0);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
