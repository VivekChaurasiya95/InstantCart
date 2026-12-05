package in.swiggy.android.compose.screen.host;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kf implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kf f35167a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        kf kfVar = new kf();
        f35167a = kfVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("menu", kfVar, 58);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, true);
        l1Var.k("deeplinkRestId", true);
        l1Var.k("brandId", true);
        l1Var.k("slug", true);
        l1Var.k("isSld", true);
        l1Var.k("source", true);
        l1Var.k("sourceRequestId", true);
        l1Var.k("sourceSessionId", true);
        l1Var.k("subSource", true);
        l1Var.k("query", true);
        l1Var.k("submitAction", true);
        l1Var.k("suggestType", true);
        l1Var.k(APIConstants.PAYMENT_API_META_DATA, true);
        l1Var.k("sessionRef", true);
        l1Var.k("suggestionTitle", true);
        l1Var.k("offerIds", true);
        l1Var.k("collectionId", true);
        l1Var.k("menuItemId", true);
        l1Var.k("menuScrollIdentifierId", true);
        l1Var.k("qrEnabled", true);
        l1Var.k("ctx", true);
        l1Var.k("groupCartId", true);
        l1Var.k("groupCartHost", true);
        l1Var.k("requestContexts", true);
        l1Var.k("flow", true);
        l1Var.k("flowStartTime", true);
        l1Var.k("flowEndTime", true);
        l1Var.k("flowOffsetTime", true);
        l1Var.k("startTime", true);
        l1Var.k("endTime", true);
        l1Var.k("offsetTime", true);
        l1Var.k("launchSource", true);
        l1Var.k("sourcePackage", true);
        l1Var.k("deliveryDate", true);
        l1Var.k("tabs", true);
        l1Var.k("isPromoted", true);
        l1Var.k("isFromReorderWidget", true);
        l1Var.k("launchedFromMagicCart", true);
        l1Var.k("restaurantMetaData", true);
        l1Var.k("kidsCategoryFrequencyCapping", true);
        l1Var.k("landingActivity", true);
        l1Var.k("navigationSearchMetaMap", true);
        l1Var.k("isIrctcFlow", true);
        l1Var.k("isSeoFlow", true);
        l1Var.k("resolveMenuRestaurantName", true);
        l1Var.k("comparisonFixtureFile", true);
        l1Var.k("comparisonCrossSellFixtureFile", true);
        l1Var.k("comparisonFixtureId", true);
        l1Var.k("comparisonFixtureDelayMs", true);
        l1Var.k("showChrome", true);
        l1Var.k("deeplink", true);
        l1Var.k("cartScope", true);
        l1Var.k("sourceWidgetId", true);
        l1Var.k("sourceWidgetCached", true);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        l1Var.k("launchId", true);
        l1Var.k("prefetchKey", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = MenuRoute.g1;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        kotlinx.serialization.internal.v0 v0Var = kotlinx.serialization.internal.v0.f88578a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), hVar, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[23].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[34].getF87262a(), hVar, com.facebook.appevents.j.x(hVar), hVar, com.facebook.appevents.j.x(z1Var), kotlinx.serialization.internal.o0.f88561a, com.facebook.appevents.j.x(z1Var), lazyArr[41].getF87262a(), hVar, hVar, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(v0Var), hVar, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), hVar, com.facebook.appevents.j.x(z1Var), z1Var, z1Var, com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        Boolean bool;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = MenuRoute.g1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i3 = 0;
        Map map = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        Long l2 = null;
        boolean z = true;
        boolean z2 = false;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        String str18 = null;
        String str19 = null;
        String str20 = null;
        String str21 = null;
        String str22 = null;
        String str23 = null;
        String str24 = null;
        int i4 = 0;
        String str25 = null;
        String str26 = null;
        String str27 = null;
        String str28 = null;
        String str29 = null;
        String str30 = null;
        String str31 = null;
        String str32 = null;
        String str33 = null;
        List list = null;
        String str34 = null;
        boolean z3 = false;
        Long l3 = null;
        boolean z4 = false;
        Long l4 = null;
        int iK = 0;
        Long l5 = null;
        Long l6 = null;
        boolean z5 = false;
        boolean z6 = false;
        Long l7 = null;
        Long l8 = null;
        String str35 = null;
        String str36 = null;
        String str37 = null;
        boolean z7 = false;
        List list2 = null;
        Boolean bool2 = null;
        boolean z8 = false;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    String str38 = str5;
                    String str39 = str14;
                    int i5 = i4;
                    String str40 = str25;
                    z = false;
                    i2 = i5;
                    str13 = str13;
                    str5 = str38;
                    str11 = str11;
                    str25 = str40;
                    str20 = str20;
                    str16 = str16;
                    str14 = str39;
                    str12 = str12;
                    str2 = str2;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 0:
                    String str41 = str5;
                    String str42 = str14;
                    int i6 = i4;
                    String str43 = str25;
                    i2 = i6 | 1;
                    str13 = str13;
                    str5 = str41;
                    str2 = str2;
                    str11 = str11;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str43;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str42;
                    str12 = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str12);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 1:
                    String str44 = str2;
                    String str45 = str5;
                    String str46 = str14;
                    int i7 = i4;
                    String str47 = str25;
                    str13 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str13);
                    i2 = i7 | 2;
                    str5 = str45;
                    str2 = str44;
                    str11 = str11;
                    str = str;
                    bool2 = bool2;
                    list2 = list2;
                    z7 = z7;
                    str37 = str37;
                    str36 = str36;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    z6 = z6;
                    z5 = z5;
                    l6 = l6;
                    l5 = l5;
                    iK = iK;
                    l4 = l4;
                    z4 = z4;
                    l3 = l3;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str47;
                    str24 = str24;
                    str23 = str23;
                    str22 = str22;
                    str21 = str21;
                    str20 = str20;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str46;
                    str12 = str12;
                    str3 = str3;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 2:
                    String str48 = str5;
                    int i8 = i4;
                    String str49 = str25;
                    String str50 = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str14);
                    i2 = i8 | 4;
                    str12 = str12;
                    str13 = str13;
                    str5 = str48;
                    str2 = str2;
                    str11 = str11;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str49;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str50;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 3:
                    String str51 = str5;
                    int i9 = i4;
                    String str52 = str25;
                    String str53 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str15);
                    i2 = i9 | 8;
                    str12 = str12;
                    str14 = str14;
                    str5 = str51;
                    str2 = str2;
                    str11 = str11;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str52;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str53;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 4:
                    String str54 = str5;
                    int i10 = i4;
                    String str55 = str25;
                    i2 = i10 | 16;
                    z2 = aVarB.z(serialDescriptor, 4);
                    str12 = str12;
                    str5 = str54;
                    str11 = str11;
                    str = str;
                    str14 = str14;
                    str13 = str13;
                    str25 = str55;
                    str20 = str20;
                    str16 = str16;
                    str2 = str2;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 5:
                    String str56 = str5;
                    int i11 = i4;
                    String str57 = str25;
                    String str58 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str16);
                    i2 = i11 | 32;
                    str12 = str12;
                    str15 = str15;
                    str5 = str56;
                    str2 = str2;
                    str11 = str11;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str57;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str58;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 6:
                    String str59 = str5;
                    int i12 = i4;
                    String str60 = str25;
                    String str61 = (String) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str17);
                    i2 = i12 | 64;
                    str12 = str12;
                    str16 = str16;
                    str5 = str59;
                    str2 = str2;
                    str11 = str11;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str60;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str61;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 7:
                    String str62 = str5;
                    int i13 = i4;
                    String str63 = str25;
                    String str64 = (String) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str18);
                    i2 = i13 | 128;
                    str12 = str12;
                    str17 = str17;
                    str5 = str62;
                    str2 = str2;
                    str11 = str11;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str63;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str64;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 8:
                    String str65 = str5;
                    int i14 = i4;
                    String str66 = str25;
                    String str67 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str19);
                    i2 = i14 | 256;
                    str12 = str12;
                    str18 = str18;
                    str5 = str65;
                    str2 = str2;
                    str11 = str11;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str66;
                    str24 = str24;
                    str22 = str22;
                    str21 = str21;
                    str19 = str67;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 9:
                    String str68 = str5;
                    int i15 = i4;
                    String str69 = str25;
                    i2 = i15 | 512;
                    str12 = str12;
                    str5 = str68;
                    str11 = str11;
                    str = str;
                    str16 = str16;
                    str14 = str14;
                    str13 = str13;
                    str25 = str69;
                    str20 = (String) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str20);
                    str2 = str2;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 10:
                    String str70 = str5;
                    int i16 = i4;
                    String str71 = str25;
                    i2 = i16 | 1024;
                    str12 = str12;
                    str5 = str70;
                    str2 = str2;
                    str11 = str11;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str35 = str35;
                    str13 = str13;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str71;
                    str24 = str24;
                    str22 = str22;
                    str21 = (String) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str21);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 11:
                    String str72 = str5;
                    int i17 = i4;
                    String str73 = str25;
                    String str74 = (String) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str22);
                    i2 = i17 | Barcode.FORMAT_PDF417;
                    str12 = str12;
                    str21 = str21;
                    str5 = str72;
                    str2 = str2;
                    str11 = str11;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str35 = str35;
                    str14 = str14;
                    l8 = l8;
                    str13 = str13;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str73;
                    str24 = str24;
                    str22 = str74;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 12:
                    String str75 = str5;
                    int i18 = i4;
                    String str76 = str25;
                    i2 = i18 | 4096;
                    str5 = str75;
                    str2 = str2;
                    str = str;
                    str34 = str34;
                    str25 = str76;
                    str23 = (String) aVarB.n(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str23);
                    str11 = str11;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 13:
                    String str77 = str25;
                    i2 = i4 | 8192;
                    str12 = str12;
                    str5 = str5;
                    str2 = str2;
                    str11 = str11;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str35 = str35;
                    str16 = str16;
                    l8 = l8;
                    str15 = str15;
                    l7 = l7;
                    str14 = str14;
                    str13 = str13;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str77;
                    str24 = (String) aVarB.n(serialDescriptor, 13, kotlinx.serialization.internal.z1.f88597a, str24);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 14:
                    String str78 = (String) aVarB.n(serialDescriptor, 14, kotlinx.serialization.internal.z1.f88597a, str25);
                    i2 = i4 | 16384;
                    str12 = str12;
                    str24 = str24;
                    str5 = str5;
                    str11 = str11;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str35 = str35;
                    str17 = str17;
                    l8 = l8;
                    str16 = str16;
                    l7 = l7;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str78;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 15:
                    String str79 = str5;
                    String str80 = (String) aVarB.n(serialDescriptor, 15, kotlinx.serialization.internal.z1.f88597a, str26);
                    int i19 = i4 | MessageValidator.MAX_MESSAGE_LEN;
                    str12 = str12;
                    str24 = str24;
                    str25 = str25;
                    str11 = str11;
                    i2 = i19;
                    str5 = str79;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str35 = str35;
                    str16 = str16;
                    l8 = l8;
                    str15 = str15;
                    l7 = l7;
                    str14 = str14;
                    str13 = str13;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str80;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 16:
                    String str81 = str5;
                    String str82 = (String) aVarB.n(serialDescriptor, 16, kotlinx.serialization.internal.z1.f88597a, str27);
                    int i20 = i4 | Streams.DEFAULT_BUFFER_SIZE;
                    str12 = str12;
                    str24 = str24;
                    str26 = str26;
                    str11 = str11;
                    str25 = str25;
                    i2 = i20;
                    str22 = str22;
                    str5 = str81;
                    str21 = str21;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str35 = str35;
                    str15 = str15;
                    l8 = l8;
                    str14 = str14;
                    l7 = l7;
                    str13 = str13;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str82;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 17:
                    String str83 = str5;
                    String str84 = (String) aVarB.n(serialDescriptor, 17, kotlinx.serialization.internal.z1.f88597a, str28);
                    int i21 = i4 | 131072;
                    str12 = str12;
                    str24 = str24;
                    str27 = str27;
                    str11 = str11;
                    str26 = str26;
                    str22 = str22;
                    str25 = str25;
                    i2 = i21;
                    str21 = str21;
                    str5 = str83;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str35 = str35;
                    str14 = str14;
                    l8 = l8;
                    str13 = str13;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str84;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 18:
                    String str85 = str5;
                    String str86 = (String) aVarB.n(serialDescriptor, 18, kotlinx.serialization.internal.z1.f88597a, str29);
                    int i22 = i4 | 262144;
                    str12 = str12;
                    str24 = str24;
                    str28 = str28;
                    str11 = str11;
                    str27 = str27;
                    str22 = str22;
                    str26 = str26;
                    str21 = str21;
                    str25 = str25;
                    i2 = i22;
                    str5 = str85;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str35 = str35;
                    str13 = str13;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str86;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    String str87 = str5;
                    String str88 = (String) aVarB.n(serialDescriptor, 19, kotlinx.serialization.internal.z1.f88597a, str30);
                    int i23 = i4 | 524288;
                    str12 = str12;
                    str24 = str24;
                    str29 = str29;
                    str11 = str11;
                    str28 = str28;
                    str22 = str22;
                    str27 = str27;
                    str21 = str21;
                    str26 = str26;
                    str25 = str25;
                    i2 = i23;
                    str19 = str19;
                    str5 = str87;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str88;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 20:
                    String str89 = str5;
                    String str90 = (String) aVarB.n(serialDescriptor, 20, kotlinx.serialization.internal.z1.f88597a, str31);
                    int i24 = i4 | 1048576;
                    str12 = str12;
                    str24 = str24;
                    str30 = str30;
                    str11 = str11;
                    str29 = str29;
                    str22 = str22;
                    str28 = str28;
                    str21 = str21;
                    str27 = str27;
                    str26 = str26;
                    str19 = str19;
                    str25 = str25;
                    i2 = i24;
                    str18 = str18;
                    str5 = str89;
                    str17 = str17;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str32;
                    str31 = str90;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 21:
                    String str91 = str5;
                    String str92 = (String) aVarB.n(serialDescriptor, 21, kotlinx.serialization.internal.z1.f88597a, str32);
                    int i25 = i4 | 2097152;
                    str12 = str12;
                    str24 = str24;
                    str31 = str31;
                    str11 = str11;
                    str30 = str30;
                    str22 = str22;
                    str29 = str29;
                    str21 = str21;
                    str28 = str28;
                    str27 = str27;
                    str19 = str19;
                    str26 = str26;
                    str18 = str18;
                    str25 = str25;
                    i2 = i25;
                    str17 = str17;
                    str5 = str91;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str33;
                    str32 = str92;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 22:
                    String str93 = str5;
                    String str94 = (String) aVarB.n(serialDescriptor, 22, kotlinx.serialization.internal.z1.f88597a, str33);
                    int i26 = i4 | 4194304;
                    str12 = str12;
                    str24 = str24;
                    str32 = str32;
                    str11 = str11;
                    str31 = str31;
                    str22 = str22;
                    str30 = str30;
                    str21 = str21;
                    str29 = str29;
                    str28 = str28;
                    str19 = str19;
                    str27 = str27;
                    str18 = str18;
                    str26 = str26;
                    str17 = str17;
                    str25 = str25;
                    i2 = i26;
                    str16 = str16;
                    str5 = str93;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = l3;
                    str33 = str94;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 23:
                    String str95 = str11;
                    String str96 = str34;
                    list = (List) aVarB.x(serialDescriptor, 23, (kotlinx.serialization.b) lazyArr[23].getF87262a(), list);
                    str5 = str5;
                    bool2 = bool2;
                    list2 = list2;
                    z7 = z7;
                    str37 = str37;
                    str36 = str36;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    z6 = z6;
                    z5 = z5;
                    l6 = l6;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str96;
                    str12 = str12;
                    str11 = str95;
                    str3 = str3;
                    i2 = i4 | 8388608;
                    str = str;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 24:
                    str5 = str5;
                    str23 = str23;
                    str25 = str25;
                    i2 = i4 | 16777216;
                    str = str;
                    str34 = (String) aVarB.n(serialDescriptor, 24, kotlinx.serialization.internal.z1.f88597a, str34);
                    str11 = str11;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 25:
                    String str97 = str5;
                    int i27 = i4 | 33554432;
                    str12 = str12;
                    str24 = str24;
                    str11 = str11;
                    str22 = str22;
                    str21 = str21;
                    str33 = str33;
                    str32 = str32;
                    str19 = str19;
                    str31 = str31;
                    str18 = str18;
                    str30 = str30;
                    str17 = str17;
                    str29 = str29;
                    str16 = str16;
                    str28 = str28;
                    str15 = str15;
                    str27 = str27;
                    str14 = str14;
                    str26 = str26;
                    str13 = str13;
                    str25 = str25;
                    i2 = i27;
                    str5 = str97;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = l4;
                    l3 = (Long) aVarB.n(serialDescriptor, 25, kotlinx.serialization.internal.v0.f88578a, l3);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 26:
                    String str98 = str5;
                    int i28 = i4 | 67108864;
                    str12 = str12;
                    str24 = str24;
                    str11 = str11;
                    l3 = l3;
                    str22 = str22;
                    str21 = str21;
                    str19 = str19;
                    str33 = str33;
                    str18 = str18;
                    str32 = str32;
                    str17 = str17;
                    str31 = str31;
                    str16 = str16;
                    str30 = str30;
                    str15 = str15;
                    str29 = str29;
                    str14 = str14;
                    str28 = str28;
                    str13 = str13;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i28;
                    str5 = str98;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = l5;
                    l4 = (Long) aVarB.n(serialDescriptor, 26, kotlinx.serialization.internal.v0.f88578a, l4);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    String str99 = str5;
                    int i29 = i4 | 134217728;
                    str12 = str12;
                    str24 = str24;
                    str11 = str11;
                    l4 = l4;
                    str22 = str22;
                    str21 = str21;
                    l3 = l3;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str33 = str33;
                    str16 = str16;
                    str32 = str32;
                    str15 = str15;
                    str31 = str31;
                    str14 = str14;
                    str30 = str30;
                    str13 = str13;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i29;
                    str5 = str99;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l6;
                    l5 = (Long) aVarB.n(serialDescriptor, 27, kotlinx.serialization.internal.v0.f88578a, l5);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 28:
                    String str100 = str5;
                    Long l9 = (Long) aVarB.n(serialDescriptor, 28, kotlinx.serialization.internal.v0.f88578a, l6);
                    int i30 = i4 | 268435456;
                    str12 = str12;
                    str24 = str24;
                    l5 = l5;
                    str11 = str11;
                    str22 = str22;
                    l4 = l4;
                    str21 = str21;
                    l3 = l3;
                    str19 = str19;
                    str18 = str18;
                    str17 = str17;
                    str16 = str16;
                    str33 = str33;
                    str15 = str15;
                    str32 = str32;
                    str14 = str14;
                    str31 = str31;
                    str13 = str13;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i30;
                    str5 = str100;
                    str35 = str35;
                    l8 = l8;
                    l7 = l7;
                    l6 = l9;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 29:
                    String str101 = str5;
                    int i31 = i4 | 536870912;
                    str12 = str12;
                    str24 = str24;
                    str11 = str11;
                    str22 = str22;
                    l6 = l6;
                    str21 = str21;
                    l5 = l5;
                    str19 = str19;
                    l4 = l4;
                    str18 = str18;
                    str17 = str17;
                    l3 = l3;
                    str16 = str16;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i31;
                    str5 = str101;
                    str35 = str35;
                    l8 = l8;
                    l7 = (Long) aVarB.n(serialDescriptor, 29, kotlinx.serialization.internal.v0.f88578a, l7);
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 30:
                    String str102 = str5;
                    Long l10 = (Long) aVarB.n(serialDescriptor, 30, kotlinx.serialization.internal.v0.f88578a, l8);
                    int i32 = i4 | 1073741824;
                    str12 = str12;
                    str24 = str24;
                    l7 = l7;
                    str11 = str11;
                    str22 = str22;
                    str21 = str21;
                    l6 = l6;
                    l5 = l5;
                    str19 = str19;
                    str18 = str18;
                    l4 = l4;
                    str17 = str17;
                    str16 = str16;
                    l3 = l3;
                    str15 = str15;
                    str14 = str14;
                    str13 = str13;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i32;
                    str5 = str102;
                    str35 = str35;
                    l8 = l10;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 31:
                    String str103 = str5;
                    String str104 = (String) aVarB.n(serialDescriptor, 31, kotlinx.serialization.internal.z1.f88597a, str35);
                    int i33 = i4 | Integer.MIN_VALUE;
                    str12 = str12;
                    str24 = str24;
                    l8 = l8;
                    str11 = str11;
                    l7 = l7;
                    str22 = str22;
                    str21 = str21;
                    l6 = l6;
                    str19 = str19;
                    l5 = l5;
                    str18 = str18;
                    str17 = str17;
                    l4 = l4;
                    str16 = str16;
                    str15 = str15;
                    l3 = l3;
                    str14 = str14;
                    str13 = str13;
                    str33 = str33;
                    str32 = str32;
                    str31 = str31;
                    str30 = str30;
                    str29 = str29;
                    str28 = str28;
                    str27 = str27;
                    str26 = str26;
                    str25 = str25;
                    i2 = i33;
                    str5 = str103;
                    str35 = str104;
                    str = str;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 32:
                    String str105 = str;
                    String str106 = (String) aVarB.n(serialDescriptor, 32, kotlinx.serialization.internal.z1.f88597a, str36);
                    i3 |= 1;
                    str12 = str12;
                    str35 = str35;
                    str5 = str5;
                    str11 = str11;
                    str3 = str3;
                    l8 = l8;
                    bool2 = bool2;
                    l7 = l7;
                    list2 = list2;
                    z6 = z6;
                    z7 = z7;
                    z5 = z5;
                    str37 = str37;
                    str36 = str106;
                    str = str105;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 33:
                    String str107 = str;
                    String str108 = (String) aVarB.n(serialDescriptor, 33, kotlinx.serialization.internal.z1.f88597a, str37);
                    i3 |= 2;
                    str12 = str12;
                    str36 = str36;
                    str5 = str5;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    list2 = list2;
                    z7 = z7;
                    str37 = str108;
                    z6 = z6;
                    str = str107;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 34:
                    String str109 = str;
                    List list3 = (List) aVarB.x(serialDescriptor, 34, (kotlinx.serialization.b) lazyArr[34].getF87262a(), list2);
                    i3 |= 4;
                    str12 = str12;
                    z7 = z7;
                    str5 = str5;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    list2 = list3;
                    str = str109;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    bool = bool2;
                    z3 = aVarB.z(serialDescriptor, 35);
                    i3 |= 8;
                    str5 = str5;
                    bool2 = bool;
                    str3 = str3;
                    z7 = z7;
                    str = str;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 36:
                    bool = (Boolean) aVarB.n(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool2);
                    i3 |= 16;
                    str5 = str5;
                    str11 = str11;
                    bool2 = bool;
                    str3 = str3;
                    z7 = z7;
                    str = str;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 37:
                    z4 = aVarB.z(serialDescriptor, 37);
                    i3 |= 32;
                    str5 = str5;
                    str = str;
                    str3 = str3;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 38:
                    str5 = (String) aVarB.n(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str5);
                    i3 |= 64;
                    str11 = str11;
                    str = str;
                    str3 = str3;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 39:
                    iK = aVarB.k(serialDescriptor, 39);
                    i3 |= 128;
                    str = str;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 40:
                    str11 = (String) aVarB.n(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str11);
                    i3 |= 256;
                    str = str;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    map = (Map) aVarB.x(serialDescriptor, 41, (kotlinx.serialization.b) lazyArr[41].getF87262a(), map);
                    i3 |= 512;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 42:
                    z5 = aVarB.z(serialDescriptor, 42);
                    i3 |= 1024;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 43:
                    z6 = aVarB.z(serialDescriptor, 43);
                    i3 |= Barcode.FORMAT_PDF417;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 44:
                    str7 = (String) aVarB.n(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, str7);
                    i3 |= 4096;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 45:
                    str8 = (String) aVarB.n(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, str8);
                    i3 |= 8192;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 46:
                    str9 = (String) aVarB.n(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, str9);
                    i3 |= 16384;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 47:
                    str10 = (String) aVarB.n(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, str10);
                    i3 |= MessageValidator.MAX_MESSAGE_LEN;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    l2 = (Long) aVarB.n(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, l2);
                    i3 |= Streams.DEFAULT_BUFFER_SIZE;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 49:
                    z7 = aVarB.z(serialDescriptor, 49);
                    i3 |= 131072;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 50:
                    str6 = (String) aVarB.n(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, str6);
                    i3 |= 262144;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 51:
                    str4 = (String) aVarB.n(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, str4);
                    i3 |= 524288;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 52:
                    str3 = (String) aVarB.n(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, str3);
                    i3 |= 1048576;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 53:
                    z8 = aVarB.z(serialDescriptor, 53);
                    i3 |= 2097152;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 54:
                    str2 = (String) aVarB.n(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, str2);
                    i3 |= 4194304;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 55:
                    strM = aVarB.m(serialDescriptor, 55);
                    i3 |= 8388608;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 56:
                    strM2 = aVarB.m(serialDescriptor, 56);
                    i3 |= 16777216;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                case 57:
                    str = (String) aVarB.n(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, str);
                    i3 |= 33554432;
                    str11 = str11;
                    str3 = str3;
                    bool2 = bool2;
                    z7 = z7;
                    z6 = z6;
                    z5 = z5;
                    iK = iK;
                    z4 = z4;
                    z3 = z3;
                    str34 = str34;
                    list = list;
                    i2 = i4;
                    str14 = str14;
                    str13 = str13;
                    str3 = str3;
                    str13 = str13;
                    str14 = str14;
                    str15 = str15;
                    str16 = str16;
                    str17 = str17;
                    str18 = str18;
                    str19 = str19;
                    str20 = str20;
                    str21 = str21;
                    str22 = str22;
                    str23 = str23;
                    str24 = str24;
                    i4 = i2;
                    str25 = str25;
                    str26 = str26;
                    str27 = str27;
                    str28 = str28;
                    str29 = str29;
                    str30 = str30;
                    str31 = str31;
                    str32 = str32;
                    str33 = str33;
                    list = list;
                    str34 = str34;
                    z3 = z3;
                    l3 = l3;
                    z4 = z4;
                    l4 = l4;
                    iK = iK;
                    l5 = l5;
                    l6 = l6;
                    z5 = z5;
                    z6 = z6;
                    l7 = l7;
                    l8 = l8;
                    str35 = str35;
                    str36 = str36;
                    str37 = str37;
                    z7 = z7;
                    list2 = list2;
                    bool2 = bool2;
                    str12 = str12;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str110 = str;
        String str111 = str2;
        String str112 = str5;
        String str113 = str11;
        int i34 = i4;
        aVarB.c(serialDescriptor);
        return new MenuRoute(i34, i3, str12, str13, str14, str15, z2, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, list, str34, l3, l4, l5, l6, l7, l8, str35, str36, str37, list2, z3, bool2, z4, str112, iK, str113, map, z5, z6, str7, str8, str9, str10, l2, z7, str6, str4, str3, z8, str111, strM, strM2, str110);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0256  */
    /* JADX WARN: Code duplicated, block: B:134:0x0268  */
    /* JADX WARN: Code duplicated, block: B:139:0x027a  */
    /* JADX WARN: Code duplicated, block: B:144:0x028c  */
    /* JADX WARN: Code duplicated, block: B:149:0x029e  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:177:0x0307  */
    /* JADX WARN: Code duplicated, block: B:178:0x030a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0328 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x032a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0338 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x033a  */
    /* JADX WARN: Code duplicated, block: B:194:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x034c  */
    /* JADX WARN: Code duplicated, block: B:199:0x035a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x035c  */
    /* JADX WARN: Code duplicated, block: B:204:0x036c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x036e  */
    /* JADX WARN: Code duplicated, block: B:209:0x037c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x037e  */
    /* JADX WARN: Code duplicated, block: B:213:0x038d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0390  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:225:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:229:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:230:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:236:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:238:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:242:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:244:0x0400  */
    /* JADX WARN: Code duplicated, block: B:248:0x0410  */
    /* JADX WARN: Code duplicated, block: B:250:0x0414  */
    /* JADX WARN: Code duplicated, block: B:254:0x0424  */
    /* JADX WARN: Code duplicated, block: B:256:0x0428  */
    /* JADX WARN: Code duplicated, block: B:260:0x0438  */
    /* JADX WARN: Code duplicated, block: B:262:0x043c  */
    /* JADX WARN: Code duplicated, block: B:266:0x044a  */
    /* JADX WARN: Code duplicated, block: B:268:0x044e  */
    /* JADX WARN: Code duplicated, block: B:272:0x045e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0462  */
    /* JADX WARN: Code duplicated, block: B:278:0x0472  */
    /* JADX WARN: Code duplicated, block: B:280:0x0476  */
    /* JADX WARN: Code duplicated, block: B:284:0x0486  */
    /* JADX WARN: Code duplicated, block: B:286:0x048a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0498  */
    /* JADX WARN: Code duplicated, block: B:292:0x049c  */
    /* JADX WARN: Code duplicated, block: B:296:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:298:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:302:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:308:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:310:0x04f2  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        List list;
        List list2;
        Map map;
        MenuRoute menuRoute;
        String str;
        String string;
        String str2;
        String string2;
        MenuRoute menuRoute2 = (MenuRoute) obj;
        menuRoute2.getClass();
        boolean z = menuRoute2.R;
        boolean z2 = menuRoute2.Q;
        Map map2 = menuRoute2.P;
        String str3 = menuRoute2.O;
        int i2 = menuRoute2.N;
        String str4 = menuRoute2.M;
        boolean z3 = menuRoute2.L;
        Boolean bool = menuRoute2.K;
        boolean z4 = menuRoute2.J;
        List list3 = menuRoute2.I;
        String str5 = menuRoute2.H;
        String str6 = menuRoute2.G;
        String str7 = menuRoute2.F;
        Long l2 = menuRoute2.E;
        Long l3 = menuRoute2.D;
        Long l4 = menuRoute2.C;
        Long l5 = menuRoute2.B;
        Long l6 = menuRoute2.A;
        Long l7 = menuRoute2.z;
        String str8 = menuRoute2.y;
        List list4 = menuRoute2.x;
        String str9 = menuRoute2.w;
        String str10 = menuRoute2.v;
        String str11 = menuRoute2.u;
        String str12 = menuRoute2.t;
        String str13 = menuRoute2.s;
        String str14 = menuRoute2.r;
        String str15 = menuRoute2.q;
        String str16 = menuRoute2.p;
        String str17 = menuRoute2.o;
        String str18 = menuRoute2.n;
        String str19 = menuRoute2.f34507m;
        String str20 = menuRoute2.f34506l;
        String str21 = menuRoute2.f34505k;
        String str22 = menuRoute2.f34504j;
        String str23 = menuRoute2.f34503i;
        String str24 = menuRoute2.f34502h;
        String str25 = menuRoute2.f34501g;
        String str26 = menuRoute2.f34500f;
        boolean z5 = menuRoute2.f34499e;
        String str27 = menuRoute2.f34498d;
        String str28 = menuRoute2.f34497c;
        String str29 = menuRoute2.b;
        String str30 = menuRoute2.f34496a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = MenuRoute.g1;
        if (bVarB.o(serialDescriptor) || str30 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str30);
        }
        if (bVarB.o(serialDescriptor) || str29 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str29);
        }
        if (bVarB.o(serialDescriptor) || str28 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str28);
        }
        if (bVarB.o(serialDescriptor) || str27 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str27);
        }
        if (bVarB.o(serialDescriptor) || z5) {
            bVarB.y(serialDescriptor, 4, z5);
        }
        if (bVarB.o(serialDescriptor) || str26 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str26);
        }
        if (bVarB.o(serialDescriptor) || str25 != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str25);
        }
        if (bVarB.o(serialDescriptor) || str24 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str24);
        }
        if (bVarB.o(serialDescriptor) || str23 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str23);
        }
        if (bVarB.o(serialDescriptor) || str22 != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str22);
        }
        if (bVarB.o(serialDescriptor) || str21 != null) {
            bVarB.i(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str21);
        }
        if (bVarB.o(serialDescriptor) || str20 != null) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str20);
        }
        if (bVarB.o(serialDescriptor) || str19 != 0) {
            bVarB.i(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str19);
        }
        if (bVarB.o(serialDescriptor) || str18 != 0) {
            bVarB.i(serialDescriptor, 13, kotlinx.serialization.internal.z1.f88597a, str18);
        }
        if (bVarB.o(serialDescriptor) || str17 != null) {
            bVarB.i(serialDescriptor, 14, kotlinx.serialization.internal.z1.f88597a, str17);
        }
        if (bVarB.o(serialDescriptor) || str16 != null) {
            bVarB.i(serialDescriptor, 15, kotlinx.serialization.internal.z1.f88597a, str16);
        }
        if (bVarB.o(serialDescriptor) || str15 != null) {
            bVarB.i(serialDescriptor, 16, kotlinx.serialization.internal.z1.f88597a, str15);
        }
        if (bVarB.o(serialDescriptor) || str14 != null) {
            bVarB.i(serialDescriptor, 17, kotlinx.serialization.internal.z1.f88597a, str14);
        }
        if (bVarB.o(serialDescriptor) || str13 != null) {
            bVarB.i(serialDescriptor, 18, kotlinx.serialization.internal.z1.f88597a, str13);
        }
        if (bVarB.o(serialDescriptor) || str12 != null) {
            bVarB.i(serialDescriptor, 19, kotlinx.serialization.internal.z1.f88597a, str12);
        }
        if (bVarB.o(serialDescriptor) || str11 != null) {
            bVarB.i(serialDescriptor, 20, kotlinx.serialization.internal.z1.f88597a, str11);
        }
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 21, kotlinx.serialization.internal.z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || str9 != null) {
            bVarB.i(serialDescriptor, 22, kotlinx.serialization.internal.z1.f88597a, str9);
        }
        if (!bVarB.o(serialDescriptor)) {
            list = list4;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor) || str8 != null) {
                bVarB.i(serialDescriptor, 24, kotlinx.serialization.internal.z1.f88597a, str8);
            }
            if (bVarB.o(serialDescriptor) || l7 != null) {
                bVarB.i(serialDescriptor, 25, kotlinx.serialization.internal.v0.f88578a, l7);
            }
            if (bVarB.o(serialDescriptor) || l6 != null) {
                bVarB.i(serialDescriptor, 26, kotlinx.serialization.internal.v0.f88578a, l6);
            }
            if (bVarB.o(serialDescriptor) || l5 != null) {
                bVarB.i(serialDescriptor, 27, kotlinx.serialization.internal.v0.f88578a, l5);
            }
            if (bVarB.o(serialDescriptor) || l4 != null) {
                bVarB.i(serialDescriptor, 28, kotlinx.serialization.internal.v0.f88578a, l4);
            }
            if (bVarB.o(serialDescriptor) || l3 != null) {
                bVarB.i(serialDescriptor, 29, kotlinx.serialization.internal.v0.f88578a, l3);
            }
            if (bVarB.o(serialDescriptor) || l2 != null) {
                bVarB.i(serialDescriptor, 30, kotlinx.serialization.internal.v0.f88578a, l2);
            }
            if (bVarB.o(serialDescriptor) || str7 != null) {
                bVarB.i(serialDescriptor, 31, kotlinx.serialization.internal.z1.f88597a, str7);
            }
            if (bVarB.o(serialDescriptor) || str6 != null) {
                bVarB.i(serialDescriptor, 32, kotlinx.serialization.internal.z1.f88597a, str6);
            }
            if (bVarB.o(serialDescriptor) || str5 != null) {
                bVarB.i(serialDescriptor, 33, kotlinx.serialization.internal.z1.f88597a, str5);
            }
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor) || z4) {
                    bVarB.y(serialDescriptor, 35, z4);
                }
                if (bVarB.o(serialDescriptor) || bool != null) {
                    bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
                }
                if (bVarB.o(serialDescriptor) || z3) {
                    bVarB.y(serialDescriptor, 37, z3);
                }
                if (bVarB.o(serialDescriptor) || str4 != null) {
                    bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
                }
                if (bVarB.o(serialDescriptor) || i2 != 0) {
                    bVarB.u(39, i2, serialDescriptor);
                }
                if (bVarB.o(serialDescriptor) || str3 != null) {
                    bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
                    }
                    if (bVarB.o(serialDescriptor) || z2) {
                        bVarB.y(serialDescriptor, 42, z2);
                    }
                    if (bVarB.o(serialDescriptor) || z) {
                        bVarB.y(serialDescriptor, 43, z);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        menuRoute = menuRoute2;
                        if (menuRoute.S != null) {
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.T != null) {
                            bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.U != null) {
                            bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.V != null) {
                            bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.W != null) {
                            bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                        }
                        if (bVarB.o(serialDescriptor) || !menuRoute.X) {
                            bVarB.y(serialDescriptor, 49, menuRoute.X);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.Y != null) {
                            bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.Z != null) {
                            bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.c0 != null) {
                            bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.p0) {
                            bVarB.y(serialDescriptor, 53, menuRoute.p0);
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.A0 != null) {
                            bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.z(serialDescriptor, 55, menuRoute.C0);
                        } else {
                            str2 = menuRoute.C0;
                            string2 = UUID.randomUUID().toString();
                            string2.getClass();
                            if (!Intrinsics.e(str2, string2)) {
                                bVarB.z(serialDescriptor, 55, menuRoute.C0);
                            }
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.z(serialDescriptor, 56, menuRoute.c1);
                        } else {
                            str = menuRoute.c1;
                            string = UUID.randomUUID().toString();
                            string.getClass();
                            if (!Intrinsics.e(str, string)) {
                                bVarB.z(serialDescriptor, 56, menuRoute.c1);
                            }
                        }
                        if (bVarB.o(serialDescriptor) || menuRoute.e1 != null) {
                            bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    menuRoute = menuRoute2;
                    bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    } else {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    } else {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    } else {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    } else {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    } else {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    } else {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    } else {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    } else {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    } else {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    } else {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    } else {
                        str2 = menuRoute.C0;
                        string2 = UUID.randomUUID().toString();
                        string2.getClass();
                        if (!Intrinsics.e(str2, string2)) {
                            bVarB.z(serialDescriptor, 55, menuRoute.C0);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    } else {
                        str = menuRoute.c1;
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        if (!Intrinsics.e(str, string)) {
                            bVarB.z(serialDescriptor, 56, menuRoute.c1);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    } else {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.C(serialDescriptor, 41, (kotlinx.serialization.h) lazyArr[41].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 42, z2);
                } else {
                    bVarB.y(serialDescriptor, 42, z2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 43, z);
                } else {
                    bVarB.y(serialDescriptor, 43, z);
                }
                if (bVarB.o(serialDescriptor)) {
                    menuRoute = menuRoute2;
                    if (menuRoute.S != null) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    } else {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    } else {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    } else {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    } else {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    } else {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    } else {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    } else {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    } else {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    } else {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    } else {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    } else {
                        str2 = menuRoute.C0;
                        string2 = UUID.randomUUID().toString();
                        string2.getClass();
                        if (!Intrinsics.e(str2, string2)) {
                            bVarB.z(serialDescriptor, 55, menuRoute.C0);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    } else {
                        str = menuRoute.c1;
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        if (!Intrinsics.e(str, string)) {
                            bVarB.z(serialDescriptor, 56, menuRoute.c1);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    } else {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    }
                    bVarB.c(serialDescriptor);
                }
                menuRoute = menuRoute2;
                bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 34, (kotlinx.serialization.h) lazyArr[34].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 35, z4);
            } else {
                bVarB.y(serialDescriptor, 35, z4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
            } else {
                bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 37, z3);
            } else {
                bVarB.y(serialDescriptor, 37, z3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
            } else {
                bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.u(39, i2, serialDescriptor);
            } else {
                bVarB.u(39, i2, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 42, z2);
                } else {
                    bVarB.y(serialDescriptor, 42, z2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 43, z);
                } else {
                    bVarB.y(serialDescriptor, 43, z);
                }
                if (bVarB.o(serialDescriptor)) {
                    menuRoute = menuRoute2;
                    if (menuRoute.S != null) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    } else {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    } else {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    } else {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    } else {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    } else {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    } else {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    } else {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    } else {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    } else {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    } else {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    } else {
                        str2 = menuRoute.C0;
                        string2 = UUID.randomUUID().toString();
                        string2.getClass();
                        if (!Intrinsics.e(str2, string2)) {
                            bVarB.z(serialDescriptor, 55, menuRoute.C0);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    } else {
                        str = menuRoute.c1;
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        if (!Intrinsics.e(str, string)) {
                            bVarB.z(serialDescriptor, 56, menuRoute.c1);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    } else {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    }
                    bVarB.c(serialDescriptor);
                }
                menuRoute = menuRoute2;
                bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.C(serialDescriptor, 41, (kotlinx.serialization.h) lazyArr[41].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 42, z2);
            } else {
                bVarB.y(serialDescriptor, 42, z2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 43, z);
            } else {
                bVarB.y(serialDescriptor, 43, z);
            }
            if (bVarB.o(serialDescriptor)) {
                menuRoute = menuRoute2;
                if (menuRoute.S != null) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            menuRoute = menuRoute2;
            bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            } else {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            } else {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            } else {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            } else {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            } else {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            } else {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            } else {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            } else {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            } else {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            } else {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 55, menuRoute.C0);
            } else {
                str2 = menuRoute.C0;
                string2 = UUID.randomUUID().toString();
                string2.getClass();
                if (!Intrinsics.e(str2, string2)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 56, menuRoute.c1);
            } else {
                str = menuRoute.c1;
                string = UUID.randomUUID().toString();
                string.getClass();
                if (!Intrinsics.e(str, string)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            } else {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            }
            bVarB.c(serialDescriptor);
        }
        list = list4;
        bVarB.C(serialDescriptor, 23, (kotlinx.serialization.h) lazyArr[23].getF87262a(), list);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 24, kotlinx.serialization.internal.z1.f88597a, str8);
        } else {
            bVarB.i(serialDescriptor, 24, kotlinx.serialization.internal.z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 25, kotlinx.serialization.internal.v0.f88578a, l7);
        } else {
            bVarB.i(serialDescriptor, 25, kotlinx.serialization.internal.v0.f88578a, l7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 26, kotlinx.serialization.internal.v0.f88578a, l6);
        } else {
            bVarB.i(serialDescriptor, 26, kotlinx.serialization.internal.v0.f88578a, l6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 27, kotlinx.serialization.internal.v0.f88578a, l5);
        } else {
            bVarB.i(serialDescriptor, 27, kotlinx.serialization.internal.v0.f88578a, l5);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 28, kotlinx.serialization.internal.v0.f88578a, l4);
        } else {
            bVarB.i(serialDescriptor, 28, kotlinx.serialization.internal.v0.f88578a, l4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 29, kotlinx.serialization.internal.v0.f88578a, l3);
        } else {
            bVarB.i(serialDescriptor, 29, kotlinx.serialization.internal.v0.f88578a, l3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 30, kotlinx.serialization.internal.v0.f88578a, l2);
        } else {
            bVarB.i(serialDescriptor, 30, kotlinx.serialization.internal.v0.f88578a, l2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 31, kotlinx.serialization.internal.z1.f88597a, str7);
        } else {
            bVarB.i(serialDescriptor, 31, kotlinx.serialization.internal.z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 32, kotlinx.serialization.internal.z1.f88597a, str6);
        } else {
            bVarB.i(serialDescriptor, 32, kotlinx.serialization.internal.z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 33, kotlinx.serialization.internal.z1.f88597a, str5);
        } else {
            bVarB.i(serialDescriptor, 33, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor)) {
            list2 = list3;
            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 35, z4);
            } else {
                bVarB.y(serialDescriptor, 35, z4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
            } else {
                bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 37, z3);
            } else {
                bVarB.y(serialDescriptor, 37, z3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
            } else {
                bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.u(39, i2, serialDescriptor);
            } else {
                bVarB.u(39, i2, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 42, z2);
                } else {
                    bVarB.y(serialDescriptor, 42, z2);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 43, z);
                } else {
                    bVarB.y(serialDescriptor, 43, z);
                }
                if (bVarB.o(serialDescriptor)) {
                    menuRoute = menuRoute2;
                    if (menuRoute.S != null) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    } else {
                        bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    } else {
                        bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    } else {
                        bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    } else {
                        bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    } else {
                        bVarB.y(serialDescriptor, 49, menuRoute.X);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    } else {
                        bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    } else {
                        bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    } else {
                        bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    } else {
                        bVarB.y(serialDescriptor, 53, menuRoute.p0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    } else {
                        bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    } else {
                        str2 = menuRoute.C0;
                        string2 = UUID.randomUUID().toString();
                        string2.getClass();
                        if (!Intrinsics.e(str2, string2)) {
                            bVarB.z(serialDescriptor, 55, menuRoute.C0);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    } else {
                        str = menuRoute.c1;
                        string = UUID.randomUUID().toString();
                        string.getClass();
                        if (!Intrinsics.e(str, string)) {
                            bVarB.z(serialDescriptor, 56, menuRoute.c1);
                        }
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    } else {
                        bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                    }
                    bVarB.c(serialDescriptor);
                }
                menuRoute = menuRoute2;
                bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.C(serialDescriptor, 41, (kotlinx.serialization.h) lazyArr[41].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 42, z2);
            } else {
                bVarB.y(serialDescriptor, 42, z2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 43, z);
            } else {
                bVarB.y(serialDescriptor, 43, z);
            }
            if (bVarB.o(serialDescriptor)) {
                menuRoute = menuRoute2;
                if (menuRoute.S != null) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            menuRoute = menuRoute2;
            bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            } else {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            } else {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            } else {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            } else {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            } else {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            } else {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            } else {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            } else {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            } else {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            } else {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 55, menuRoute.C0);
            } else {
                str2 = menuRoute.C0;
                string2 = UUID.randomUUID().toString();
                string2.getClass();
                if (!Intrinsics.e(str2, string2)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 56, menuRoute.c1);
            } else {
                str = menuRoute.c1;
                string = UUID.randomUUID().toString();
                string.getClass();
                if (!Intrinsics.e(str, string)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            } else {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            }
            bVarB.c(serialDescriptor);
        }
        list2 = list3;
        bVarB.C(serialDescriptor, 34, (kotlinx.serialization.h) lazyArr[34].getF87262a(), list2);
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 35, z4);
        } else {
            bVarB.y(serialDescriptor, 35, z4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
        } else {
            bVarB.i(serialDescriptor, 36, kotlinx.serialization.internal.h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 37, z3);
        } else {
            bVarB.y(serialDescriptor, 37, z3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
        } else {
            bVarB.i(serialDescriptor, 38, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(39, i2, serialDescriptor);
        } else {
            bVarB.u(39, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
        } else {
            bVarB.i(serialDescriptor, 40, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor)) {
            map = map2;
            if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 42, z2);
            } else {
                bVarB.y(serialDescriptor, 42, z2);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 43, z);
            } else {
                bVarB.y(serialDescriptor, 43, z);
            }
            if (bVarB.o(serialDescriptor)) {
                menuRoute = menuRoute2;
                if (menuRoute.S != null) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                } else {
                    bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                } else {
                    bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                } else {
                    bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                } else {
                    bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                } else {
                    bVarB.y(serialDescriptor, 49, menuRoute.X);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                } else {
                    bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                } else {
                    bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                } else {
                    bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                } else {
                    bVarB.y(serialDescriptor, 53, menuRoute.p0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                } else {
                    bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                } else {
                    str2 = menuRoute.C0;
                    string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    if (!Intrinsics.e(str2, string2)) {
                        bVarB.z(serialDescriptor, 55, menuRoute.C0);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                } else {
                    str = menuRoute.c1;
                    string = UUID.randomUUID().toString();
                    string.getClass();
                    if (!Intrinsics.e(str, string)) {
                        bVarB.z(serialDescriptor, 56, menuRoute.c1);
                    }
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                } else {
                    bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
                }
                bVarB.c(serialDescriptor);
            }
            menuRoute = menuRoute2;
            bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            } else {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            } else {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            } else {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            } else {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            } else {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            } else {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            } else {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            } else {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            } else {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            } else {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 55, menuRoute.C0);
            } else {
                str2 = menuRoute.C0;
                string2 = UUID.randomUUID().toString();
                string2.getClass();
                if (!Intrinsics.e(str2, string2)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 56, menuRoute.c1);
            } else {
                str = menuRoute.c1;
                string = UUID.randomUUID().toString();
                string.getClass();
                if (!Intrinsics.e(str, string)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            } else {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            }
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.C(serialDescriptor, 41, (kotlinx.serialization.h) lazyArr[41].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 42, z2);
        } else {
            bVarB.y(serialDescriptor, 42, z2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 43, z);
        } else {
            bVarB.y(serialDescriptor, 43, z);
        }
        if (bVarB.o(serialDescriptor)) {
            menuRoute = menuRoute2;
            if (menuRoute.S != null) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            } else {
                bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            } else {
                bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            } else {
                bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            } else {
                bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            } else {
                bVarB.y(serialDescriptor, 49, menuRoute.X);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            } else {
                bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            } else {
                bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            } else {
                bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            } else {
                bVarB.y(serialDescriptor, 53, menuRoute.p0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            } else {
                bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 55, menuRoute.C0);
            } else {
                str2 = menuRoute.C0;
                string2 = UUID.randomUUID().toString();
                string2.getClass();
                if (!Intrinsics.e(str2, string2)) {
                    bVarB.z(serialDescriptor, 55, menuRoute.C0);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.z(serialDescriptor, 56, menuRoute.c1);
            } else {
                str = menuRoute.c1;
                string = UUID.randomUUID().toString();
                string.getClass();
                if (!Intrinsics.e(str, string)) {
                    bVarB.z(serialDescriptor, 56, menuRoute.c1);
                }
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            } else {
                bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
            }
            bVarB.c(serialDescriptor);
        }
        menuRoute = menuRoute2;
        bVarB.i(serialDescriptor, 44, kotlinx.serialization.internal.z1.f88597a, menuRoute.S);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
        } else {
            bVarB.i(serialDescriptor, 45, kotlinx.serialization.internal.z1.f88597a, menuRoute.T);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
        } else {
            bVarB.i(serialDescriptor, 46, kotlinx.serialization.internal.z1.f88597a, menuRoute.U);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
        } else {
            bVarB.i(serialDescriptor, 47, kotlinx.serialization.internal.z1.f88597a, menuRoute.V);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
        } else {
            bVarB.i(serialDescriptor, 48, kotlinx.serialization.internal.v0.f88578a, menuRoute.W);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 49, menuRoute.X);
        } else {
            bVarB.y(serialDescriptor, 49, menuRoute.X);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
        } else {
            bVarB.i(serialDescriptor, 50, kotlinx.serialization.internal.z1.f88597a, menuRoute.Y);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
        } else {
            bVarB.i(serialDescriptor, 51, kotlinx.serialization.internal.z1.f88597a, menuRoute.Z);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
        } else {
            bVarB.i(serialDescriptor, 52, kotlinx.serialization.internal.z1.f88597a, menuRoute.c0);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 53, menuRoute.p0);
        } else {
            bVarB.y(serialDescriptor, 53, menuRoute.p0);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
        } else {
            bVarB.i(serialDescriptor, 54, kotlinx.serialization.internal.z1.f88597a, menuRoute.A0);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 55, menuRoute.C0);
        } else {
            str2 = menuRoute.C0;
            string2 = UUID.randomUUID().toString();
            string2.getClass();
            if (!Intrinsics.e(str2, string2)) {
                bVarB.z(serialDescriptor, 55, menuRoute.C0);
            }
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 56, menuRoute.c1);
        } else {
            str = menuRoute.c1;
            string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                bVarB.z(serialDescriptor, 56, menuRoute.c1);
            }
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
        } else {
            bVarB.i(serialDescriptor, 57, kotlinx.serialization.internal.z1.f88597a, menuRoute.e1);
        }
        bVarB.c(serialDescriptor);
    }
}
