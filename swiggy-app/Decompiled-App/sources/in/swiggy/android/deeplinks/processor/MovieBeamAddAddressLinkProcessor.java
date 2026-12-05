package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.MovieBeamAddressContext;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.MovieBeamAddAddressLinkResolver;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006%"}, d2 = {"Lin/swiggy/android/deeplinks/processor/MovieBeamAddAddressLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/MovieBeamAddAddressLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "movieBeamAddAddressLinkResolver", "Lin/swiggy/android/swiggylocation/base/a;", "addressPresentation", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/MovieBeamAddAddressLinkResolver;Lin/swiggy/android/swiggylocation/base/a;)V", "", "deepLink", "Landroid/content/Intent;", "createAddressFormIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "addressJson", "createFormIntent", "Lin/swiggy/android/commons/utils/g0;", "uri", "Lin/swiggy/android/tejas/feature/address/model/Address;", "parseAddressFromDeeplink", "(Lin/swiggy/android/commons/utils/g0;)Lin/swiggy/android/tejas/feature/address/model/Address;", MovieBeamAddAddressLinkProcessor.PARAM_SAVE_AS, MovieBeamAddAddressLinkProcessor.PARAM_ADDRESS_CATEGORY, MovieBeamAddAddressLinkProcessor.PARAM_USER_INTENT_ADDRESS_CATEGORY, "determineAnnotationString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "categoryParam", "convertAddressCategory", "(Ljava/lang/String;)Ljava/lang/String;", "convertStringCategory", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/swiggylocation/base/a;", "Companion", "in/swiggy/android/deeplinks/processor/v", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MovieBeamAddAddressLinkProcessor extends BaseLinkProcessor<MovieBeamAddAddressLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final v Companion = new v();

    @NotNull
    private static final String PARAM_ADDRESS = "address";

    @NotNull
    private static final String PARAM_ADDRESS_CATEGORY = "addressCategory";

    @NotNull
    private static final String PARAM_ADDRESS_LINE_1 = "addressLine1";

    @NotNull
    private static final String PARAM_ADDRESS_LINE_2 = "addressLine2";

    @NotNull
    private static final String PARAM_AREA = "area";

    @NotNull
    private static final String PARAM_CITY = "city";

    @NotNull
    private static final String PARAM_DELIVERY_INSTRUCTIONS = "deliveryInstructions";

    @NotNull
    private static final String PARAM_LAT = "lat";

    @NotNull
    private static final String PARAM_LONG = "long";

    @NotNull
    private static final String PARAM_POSTAL_CODE = "postalCode";

    @NotNull
    private static final String PARAM_SAVE_AS = "saveAs";

    @NotNull
    private static final String PARAM_USER_INTENT_ADDRESS_CATEGORY = "userIntentAddressCategory";

    @NotNull
    private static final String SCREEN_SOURCE = "add_address";

    @NotNull
    private final in.swiggy.android.swiggylocation.base.a addressPresentation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieBeamAddAddressLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull MovieBeamAddAddressLinkResolver movieBeamAddAddressLinkResolver, @NotNull in.swiggy.android.swiggylocation.base.a aVar) {
        super(swiggyApplication, movieBeamAddAddressLinkResolver);
        swiggyApplication.getClass();
        movieBeamAddAddressLinkResolver.getClass();
        aVar.getClass();
        this.addressPresentation = aVar;
    }

    private final String convertAddressCategory(String categoryParam) {
        if (StringsKt.T(categoryParam)) {
            return null;
        }
        Integer intOrNull = StringsKt.toIntOrNull(categoryParam);
        if (intOrNull != null && intOrNull.intValue() == 1) {
            return "Home";
        }
        if (intOrNull != null && intOrNull.intValue() == 2) {
            return "Work";
        }
        if (intOrNull != null && intOrNull.intValue() == 3) {
            return "Other";
        }
        return (intOrNull != null && intOrNull.intValue() == 4) ? "Friends and Family" : convertStringCategory(categoryParam);
    }

    private final String convertStringCategory(String categoryParam) {
        Locale locale = Locale.ROOT;
        String lowerCase = categoryParam.toLowerCase(locale);
        lowerCase.getClass();
        String str = "Home";
        if (!Intrinsics.e(lowerCase, "home")) {
            String lowerCase2 = "Home".toLowerCase(locale);
            lowerCase2.getClass();
            if (!Intrinsics.e(lowerCase, lowerCase2)) {
                str = "Work";
                if (!Intrinsics.e(lowerCase, Destination.CUSTOMER_WORK)) {
                    String lowerCase3 = "Work".toLowerCase(locale);
                    lowerCase3.getClass();
                    if (!Intrinsics.e(lowerCase, lowerCase3)) {
                        str = "Friends and Family";
                        if (!Intrinsics.e(lowerCase, "friends and family")) {
                            String lowerCase4 = "Friends and Family".toLowerCase(locale);
                            lowerCase4.getClass();
                            if (!Intrinsics.e(lowerCase, lowerCase4)) {
                                return "Other";
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    private final Intent createAddressFormIntent(String deepLink) {
        return createFormIntent(parseAddressFromDeeplink(new in.swiggy.android.commons.utils.g0(deepLink)).t1());
    }

    private final Intent createFormIntent(String addressJson) {
        in.swiggy.android.moviebeam.context.a aVarB = in.swiggy.android.moviebeam.context.b.b();
        Intent intentC = in.swiggy.android.utils.c.c(getMApp(), addressJson, aVarB != null ? new MovieBeamAddressContext(aVarB.a(), aVarB.b(), aVarB.c()) : null, BusinessLine.Food, Intrinsics.e(aVarB != null ? aVarB.c() : null, "GEO_TAG") ? AddressFormFocusField.ADDRESS_LINE_1 : null);
        intentC.putExtra("landingActivity", "moviebeam");
        return intentC;
    }

    private final String determineAnnotationString(String saveAs, String addressCategory, String userIntentAddressCategory) {
        if (saveAs.length() > 0) {
            return saveAs;
        }
        if (addressCategory == null && userIntentAddressCategory == null) {
            return "Other";
        }
        if (addressCategory == null) {
            return userIntentAddressCategory == null ? "Other" : userIntentAddressCategory;
        }
        return addressCategory;
    }

    private final Address parseAddressFromDeeplink(in.swiggy.android.commons.utils.g0 uri) {
        String strA = uri.a(PARAM_SAVE_AS);
        if (strA == null) {
            strA = "";
        }
        String strA2 = uri.a(PARAM_LAT);
        if (strA2 == null) {
            strA2 = "";
        }
        String strA3 = uri.a(PARAM_LONG);
        if (strA3 == null) {
            strA3 = "";
        }
        String strA4 = uri.a("area");
        if (strA4 == null) {
            strA4 = "";
        }
        String strA5 = uri.a(PARAM_ADDRESS);
        if (strA5 == null) {
            strA5 = "";
        }
        String strA6 = uri.a(PARAM_ADDRESS_CATEGORY);
        if (strA6 == null) {
            strA6 = "";
        }
        String strA7 = uri.a(PARAM_USER_INTENT_ADDRESS_CATEGORY);
        if (strA7 == null) {
            strA7 = "";
        }
        Address address = new Address();
        address.z0(strA4);
        if (strA5.length() != 0) {
            strA4 = strA5;
        }
        address.v0(strA4);
        String strA8 = uri.a(PARAM_POSTAL_CODE);
        if (strA8 == null) {
            strA8 = "";
        }
        address.b1(strA8);
        String strA9 = uri.a("city");
        if (strA9 == null) {
            strA9 = "";
        }
        address.A0(strA9);
        Double dF = kotlin.text.w.f(strA2);
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        address.T0(dF != null ? dF.doubleValue() : 0.0d);
        Double dF2 = kotlin.text.w.f(strA3);
        if (dF2 != null) {
            dDoubleValue = dF2.doubleValue();
        }
        address.U0(dDoubleValue);
        String strA10 = uri.a(PARAM_ADDRESS_LINE_1);
        if (strA10 == null) {
            strA10 = "";
        }
        address.N0(strA10);
        String strA11 = uri.a(PARAM_ADDRESS_LINE_2);
        if (strA11 == null) {
            strA11 = "";
        }
        address.t0(strA11);
        address.Z0(strA);
        String strA12 = uri.a(PARAM_DELIVERY_INSTRUCTIONS);
        address.K0(strA12 != null ? strA12 : "");
        address.q0(convertAddressCategory(strA6));
        address.o1(convertAddressCategory(strA7));
        address.x0(determineAnnotationString(strA, address.getAddressCategory(), address.getUserIntentAddressCategory()));
        address.l1(kotlin.collections.z.c("MOVIEBEAM"));
        return address;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Application mApp = getMApp();
        mApp.getClass();
        dagger.a aVar = ((CommonAppApplication) mApp).f29220f;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) obj)).T();
        in.swiggy.android.moviebeam.context.a aVarK = in.swiggy.android.moviebeam.context.b.k(dataString);
        if (aVarK != null) {
            in.swiggy.android.moviebeam.context.b.m(aVarK.a(), aVarK.b(), aVarK.c(), dataString);
        }
        if (zT) {
            in.swiggy.android.moviebeam.context.b.f();
            return createAddressFormIntent(dataString);
        }
        in.swiggy.android.moviebeam.context.b.h();
        Intent intent2 = new Intent(getMApp(), (Class<?>) LoginActivity.class);
        intent2.putExtra("landingActivity", "moviebeam");
        return intent2;
    }
}
