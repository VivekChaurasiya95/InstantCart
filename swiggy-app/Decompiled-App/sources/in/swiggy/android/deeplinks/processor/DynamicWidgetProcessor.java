package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.interfaces.IDynamicWidgetLinkResolver;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001kB!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u00100J\u0017\u00103\u001a\u0002022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u0010-J\u0017\u00106\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010-J\u0017\u00107\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010-J\u0017\u00108\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u0010-J\u0017\u00109\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b9\u0010-J\u0019\u0010:\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010'J\u0019\u0010;\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b;\u0010'J\u0019\u0010<\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010'J\u0019\u0010=\u001a\u0004\u0018\u00010%2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b=\u0010'Jñ\u0001\u0010W\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020.2\b\u0010E\u001a\u0004\u0018\u00010(2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010G\u001a\u0004\u0018\u0001022\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+2\b\b\u0002\u0010J\u001a\u00020+2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K2\b\b\u0002\u0010M\u001a\u00020+2\b\b\u0002\u0010N\u001a\u00020+2\b\b\u0002\u0010O\u001a\u00020+2\b\u0010P\u001a\u0004\u0018\u00010%2\b\u0010Q\u001a\u0004\u0018\u00010%2\b\u0010R\u001a\u0004\u0018\u00010%2\b\u0010S\u001a\u0004\u0018\u00010%2\b\u0010T\u001a\u0004\u0018\u00010+2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bW\u0010XJ!\u0010Y\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DynamicWidgetProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDynamicWidgetLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "dynamicWidgetLinkResolver", "Lin/swiggy/android/deeplink/interfaces/a;", "bottomBarNavigator", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDynamicWidgetLinkResolver;Lin/swiggy/android/deeplink/interfaces/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "Landroid/net/Uri;", "data", "addInvalidCardTypeInstrumentation", "(Landroid/net/Uri;)V", "", "Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/DynamicInfoV2;", "getDynamicInfoV2", "(Landroid/net/Uri;)Ljava/util/List;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", "getCardType", "(Landroid/net/Uri;)Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", "getBannerType", "(Landroid/net/Uri;)Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", "getPositionType", "(Landroid/net/Uri;)Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", "", "getUrl", "(Landroid/net/Uri;)Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "(Landroid/net/Uri;)Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "", "getDismissible", "(Landroid/net/Uri;)Z", "", "getRatio", "(Landroid/net/Uri;)F", "getHorizontalMargin", "", "getAutoCloseTime", "(Landroid/net/Uri;)I", "getAutoDismiss", "getBackgroundTransparency", "getCardTransparency", "getIsDynamicHeight", "getSendGenericDynamicWidgetEvents", "getOrderType", "getOrderId", "getStoreId", "getItemId", "cardType", "bannerType", PaymentConstants.URL, "isDismissible", "position", "ratio", "horizontalMargin", "cta", "dynamicInfoV2", "autoCloseTime", "autoDismiss", "backgroundTransparency", "cardTransparency", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", "lottieStyle", "enableFullScreenGesture", "isDynamicHeight", "sendGenericDynamicWidgetEvents", "storeId", "itemId", "orderType", "orderId", "darkTheme", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "businessLine", "renderDynamicWidget", "(Landroidx/appcompat/app/AppCompatActivity;Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;Ljava/lang/String;ZLin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;FFLin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/util/List;Ljava/lang/Integer;ZZZLin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lin/swiggy/android/commons/utils/imageutil/BusinessLine;)V", "startHomeActivityWithExtras", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/net/Uri;)V", "Lin/swiggy/android/deeplink/interfaces/a;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lin/swiggy/android/analytics/interfaces/a;", "mSwiggyEventHandler", "Lin/swiggy/android/analytics/interfaces/a;", "getMSwiggyEventHandler", "()Lin/swiggy/android/analytics/interfaces/a;", "setMSwiggyEventHandler", "(Lin/swiggy/android/analytics/interfaces/a;)V", "Companion", "in/swiggy/android/deeplinks/processor/n", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicWidgetProcessor extends BaseLinkProcessor<IDynamicWidgetLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final n Companion = new n();

    @NotNull
    public static final String DEEPLINK = "deeplink";

    @NotNull
    public static final String QUERY_PARAM_ITEM_ID = "item_id";

    @NotNull
    public static final String QUERY_PARAM_ORDER_ID = "order_id";

    @NotNull
    public static final String QUERY_PARAM_ORDER_TYPE = "order_type";

    @NotNull
    public static final String QUERY_PARAM_STORE_ID = "store_id";

    @NotNull
    private final in.swiggy.android.deeplink.interfaces.a bottomBarNavigator;
    public in.swiggy.android.analytics.interfaces.a mSwiggyEventHandler;
    public SharedPreferences sharedPreferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IDynamicWidgetLinkResolver iDynamicWidgetLinkResolver, @NotNull in.swiggy.android.deeplink.interfaces.a aVar) {
        super(commonAppApplication, iDynamicWidgetLinkResolver);
        commonAppApplication.getClass();
        iDynamicWidgetLinkResolver.getClass();
        aVar.getClass();
        this.bottomBarNavigator = aVar;
    }

    private final void addInvalidCardTypeInstrumentation(Uri data) {
        String name;
        String queryParameter;
        Object obj = null;
        if (data != null && (queryParameter = data.getQueryParameter(APIConstants.BIN_INFO_CARD_TYPE)) != null) {
            for (Object obj2 : CardType.getEntries()) {
                if (Intrinsics.e(((CardType) obj2).name(), queryParameter)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (CardType) obj;
        }
        if (obj != null) {
            return;
        }
        if (DynamicWidgetProcessor.class.isAnonymousClass()) {
            name = DynamicWidgetProcessor.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = "DynamicWidgetProcessor";
        }
        in.swiggy.android.commons.utils.w.l(name, new Throwable(String.valueOf(data)));
        getMSwiggyEventHandler().a(getMSwiggyEventHandler().f(0, "invalid_deeplink_instrumentation", "deeplink", String.valueOf(data), "processor"));
    }

    private final int getAutoCloseTime(Uri data) {
        String queryParameter = data.getQueryParameter("auto_close_time");
        if (queryParameter != null) {
            return com.facebook.appevents.j.S(0, queryParameter);
        }
        return 0;
    }

    private final boolean getAutoDismiss(Uri data) {
        return data.getBooleanQueryParameter("auto_dismiss", false);
    }

    private final boolean getBackgroundTransparency(Uri data) {
        return data.getBooleanQueryParameter("background_transparency", false);
    }

    private final BannerType getBannerType(Uri data) {
        String queryParameter = data.getQueryParameter("banner_type");
        Object obj = null;
        if (queryParameter == null) {
            return null;
        }
        for (Object obj2 : BannerType.getEntries()) {
            if (Intrinsics.e(((BannerType) obj2).name(), queryParameter)) {
                obj = obj2;
                break;
            }
        }
        return (BannerType) obj;
    }

    private final boolean getCardTransparency(Uri data) {
        return data.getBooleanQueryParameter("widget_background_transparency", false);
    }

    private final CardType getCardType(Uri data) {
        String queryParameter = data.getQueryParameter(APIConstants.BIN_INFO_CARD_TYPE);
        CardType cardType = null;
        Object obj = null;
        if (queryParameter != null) {
            for (Object obj2 : CardType.getEntries()) {
                if (Intrinsics.e(((CardType) obj2).name(), queryParameter)) {
                    obj = obj2;
                    break;
                }
            }
            cardType = (CardType) obj;
            if (cardType == null) {
                return CardType.HALF_CARD;
            }
        }
        return cardType;
    }

    private final CTA getCta(Uri data) {
        String queryParameter = data.getQueryParameter("cta_link");
        if (queryParameter != null) {
            return new CTA(queryParameter, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "deeplink", null, null, null, null, null, null, null, null, null, 4088, null);
        }
        return null;
    }

    private final boolean getDismissible(Uri data) {
        return data.getBooleanQueryParameter("dismissable", true);
    }

    private final List<DynamicInfoV2> getDynamicInfoV2(Uri data) {
        List listSplit$default;
        String queryParameter = data != null ? data.getQueryParameter("dynamicInfoV2") : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (queryParameter != null && (listSplit$default = StringsKt__StringsKt.split$default(queryParameter, new String[]{CLConstants.SALT_DELIMETER}, false, 0, 6, null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"::"}, false, 0, 6, null);
                if (listSplit$default2.size() == 2) {
                    linkedHashMap.put((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new DynamicInfoV2((String) entry.getKey(), new DynamicValue.Value((String) entry.getValue())));
        }
        return arrayList;
    }

    private final float getHorizontalMargin(Uri data) {
        String queryParameter = data.getQueryParameter("horizontal_margin");
        if (queryParameter != null) {
            return com.facebook.appevents.j.R(16.0f, queryParameter);
        }
        return 16.0f;
    }

    private final boolean getIsDynamicHeight(Uri data) {
        return data.getBooleanQueryParameter("is_dynamic_widget", false);
    }

    private final String getItemId(Uri data) {
        return data.getQueryParameter("item_id");
    }

    private final String getOrderId(Uri data) {
        return data.getQueryParameter("order_id");
    }

    private final String getOrderType(Uri data) {
        return data.getQueryParameter(QUERY_PARAM_ORDER_TYPE);
    }

    private final PopUpWidgetCrossButtonPosition getPositionType(Uri data) {
        String queryParameter = data.getQueryParameter("cross_button_position");
        Object obj = null;
        if (queryParameter == null) {
            return null;
        }
        for (Object obj2 : PopUpWidgetCrossButtonPosition.getEntries()) {
            if (Intrinsics.e(((PopUpWidgetCrossButtonPosition) obj2).name(), queryParameter)) {
                obj = obj2;
                break;
            }
        }
        return (PopUpWidgetCrossButtonPosition) obj;
    }

    private final float getRatio(Uri data) {
        String queryParameter = data.getQueryParameter("ratio");
        if (queryParameter != null) {
            return com.facebook.appevents.j.R(1.0f, queryParameter);
        }
        return 1.0f;
    }

    private final boolean getSendGenericDynamicWidgetEvents(Uri data) {
        return data.getBooleanQueryParameter("sendGenericDynamicWidgetEvents", true);
    }

    private final String getStoreId(Uri data) {
        return data.getQueryParameter("store_id");
    }

    private final String getUrl(Uri data) {
        return data.getQueryParameter(PaymentConstants.URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderDynamicWidget(AppCompatActivity activity, CardType cardType, BannerType bannerType, String url, boolean isDismissible, PopUpWidgetCrossButtonPosition position, float ratio, float horizontalMargin, CTA cta, List<DynamicInfoV2> dynamicInfoV2, Integer autoCloseTime, boolean autoDismiss, boolean backgroundTransparency, boolean cardTransparency, LottieStyle lottieStyle, boolean enableFullScreenGesture, boolean isDynamicHeight, boolean sendGenericDynamicWidgetEvents, String storeId, String itemId, String orderType, String orderId, Boolean darkTheme, BusinessLine businessLine) {
        DynamicWidgetFragment dynamicWidgetFragmentB = in.swiggy.android.commonapp.navigator.d.B(DynamicWidgetFragment.L2, cardType, bannerType, url, isDismissible, position, ratio, horizontalMargin, autoDismiss, backgroundTransparency, "popup-screen", autoCloseTime, cta, null, null, null, null, null, businessLine, cardTransparency, lottieStyle, null, dynamicInfoV2, null, enableFullScreenGesture, isDynamicHeight, sendGenericDynamicWidgetEvents, null, null, null, storeId, itemId, orderType, orderId, false, darkTheme, 475131904, 2);
        if (activity.getSupportFragmentManager().isDestroyed()) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(dynamicWidgetFragmentB, activity.getSupportFragmentManager(), "DynamicWidgetFragment", false);
    }

    private final void startHomeActivityWithExtras(AppCompatActivity activity, Uri data) {
        Intent intent = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent.putExtra("landingActivity", "externalWidget");
        intent.setData(data);
        ((in.swiggy.android.discovery.dynamicbottombar.b) this.bottomBarNavigator).b = null;
        activity.startActivity(intent);
    }

    @NotNull
    public final in.swiggy.android.analytics.interfaces.a getMSwiggyEventHandler() {
        in.swiggy.android.analytics.interfaces.a aVar = this.mSwiggyEventHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return intent;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        PopUpWidgetCrossButtonPosition positionType;
        Boolean bool;
        BusinessLine businessLine;
        String queryParameter;
        childIntent.getClass();
        activity.getClass();
        Uri data = childIntent.getData();
        CardType cardType = data != null ? getCardType(data) : null;
        Uri data2 = childIntent.getData();
        BannerType bannerType = data2 != null ? getBannerType(data2) : null;
        Uri data3 = childIntent.getData();
        String url = data3 != null ? getUrl(data3) : null;
        Uri data4 = childIntent.getData();
        boolean dismissible = data4 != null ? getDismissible(data4) : true;
        Uri data5 = childIntent.getData();
        if (data5 == null || (positionType = getPositionType(data5)) == null) {
            positionType = PopUpWidgetCrossButtonPosition.NONE;
        }
        Uri data6 = childIntent.getData();
        float ratio = data6 != null ? getRatio(data6) : 1.0f;
        Uri data7 = childIntent.getData();
        float horizontalMargin = data7 != null ? getHorizontalMargin(data7) : 16.0f;
        addInvalidCardTypeInstrumentation(childIntent.getData());
        if (cardType == null || bannerType == null || url == null) {
            return;
        }
        String strE = in.swiggy.android.discovery.services.b0.E(url);
        Uri data8 = childIntent.getData();
        CTA cta = data8 != null ? getCta(data8) : null;
        Uri data9 = childIntent.getData();
        boolean zE = Intrinsics.e(data9 != null ? data9.getQueryParameter("enable_full_screen_gesture") : null, "true");
        Uri data10 = childIntent.getData();
        List<DynamicInfoV2> dynamicInfoV2 = data10 != null ? getDynamicInfoV2(data10) : null;
        Uri data11 = childIntent.getData();
        int autoCloseTime = data11 != null ? getAutoCloseTime(data11) : 0;
        Uri data12 = childIntent.getData();
        boolean autoDismiss = data12 != null ? getAutoDismiss(data12) : false;
        Uri data13 = childIntent.getData();
        boolean backgroundTransparency = data13 != null ? getBackgroundTransparency(data13) : false;
        Uri data14 = childIntent.getData();
        boolean cardTransparency = data14 != null ? getCardTransparency(data14) : false;
        Uri data15 = childIntent.getData();
        LottieStyle lottieStyleK = data15 != null ? in.swiggy.android.discovery.services.b0.K(data15) : null;
        CardType cardType2 = cardType;
        Uri data16 = childIntent.getData();
        boolean isDynamicHeight = data16 != null ? getIsDynamicHeight(data16) : false;
        Uri data17 = childIntent.getData();
        boolean sendGenericDynamicWidgetEvents = data17 != null ? getSendGenericDynamicWidgetEvents(data17) : true;
        Uri data18 = childIntent.getData();
        String itemId = data18 != null ? getItemId(data18) : null;
        Uri data19 = childIntent.getData();
        String storeId = data19 != null ? getStoreId(data19) : null;
        Uri data20 = childIntent.getData();
        String orderType = data20 != null ? getOrderType(data20) : null;
        Uri data21 = childIntent.getData();
        String orderId = data21 != null ? getOrderId(data21) : null;
        if (activity instanceof DeepLinkActivity) {
            startHomeActivityWithExtras(activity, childIntent.getData());
            return;
        }
        if (in.swiggy.android.foodcartcommons.services.c.G(getSharedPreferences(), "android_page_load_external_widget_popup_enabled", "true")) {
            Uri data22 = childIntent.getData();
            Boolean boolQ0 = (data22 == null || (queryParameter = data22.getQueryParameter("darkTheme")) == null) ? null : StringsKt.q0(queryParameter);
            if (bannerType == BannerType.IMAGE) {
                Uri data23 = childIntent.getData();
                bool = boolQ0;
                if (kotlin.text.x.q(data23 != null ? data23.getQueryParameter(CollectionLinkProcessor.THEME) : null, "dineout", true)) {
                    businessLine = BusinessLine.Dineout;
                }
                boolean z = cardTransparency;
                renderDynamicWidget(activity, cardType2, bannerType, strE, dismissible, positionType, ratio, horizontalMargin, cta, dynamicInfoV2, Integer.valueOf(autoCloseTime), autoDismiss, backgroundTransparency, z, lottieStyleK, zE, isDynamicHeight, sendGenericDynamicWidgetEvents, storeId, itemId, orderType, orderId, bool, businessLine);
            }
            bool = boolQ0;
            businessLine = BusinessLine.Food;
            boolean z2 = cardTransparency;
            renderDynamicWidget(activity, cardType2, bannerType, strE, dismissible, positionType, ratio, horizontalMargin, cta, dynamicInfoV2, Integer.valueOf(autoCloseTime), autoDismiss, backgroundTransparency, z2, lottieStyleK, zE, isDynamicHeight, sendGenericDynamicWidgetEvents, storeId, itemId, orderType, orderId, bool, businessLine);
        }
    }

    public final void setMSwiggyEventHandler(@NotNull in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.mSwiggyEventHandler = aVar;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
    }
}
