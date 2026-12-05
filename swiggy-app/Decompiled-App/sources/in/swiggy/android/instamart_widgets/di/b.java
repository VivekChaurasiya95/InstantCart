package in.swiggy.android.instamart_widgets.di;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.lazy.o;
import androidx.compose.material.b3;
import androidx.compose.material.h4;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.v1;
import androidx.compose.material.v3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.tooling.DiagnosticComposeException;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.q1;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.appsflyer.attribution.RequestError;
import com.bumptech.glide.f;
import com.facebook.internal.x;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.n1;
import com.google.common.collect.o1;
import com.google.common.collect.p1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.n0;
import com.swiggy.android.dw.schema.model.v2.q0;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e0;
import com.swiggy.android.dw.schema.properties.g1;
import com.swiggy.android.dw.schema.properties.h5;
import com.swiggy.android.dw.schema.properties.z7;
import defpackage.w;
import in.swiggy.android.SwiggyFCMListenerService;
import in.swiggy.android.analytics.gtm.h;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commonsui.ui.fragment.FragmentTransitionType;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.composer.common.e;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.nudge.callout.compose.NudgeCallOutStyle;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.dls.componentkit.d;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.util.g;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper;
import in.swiggy.swiggylytics.core.impl.ConfigManager;
import in.swiggy.swiggylytics.core.impl.Dispatcher;
import in.swiggy.swiggylytics.core.impl.EventManager;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import io.ktor.http.Url;
import io.reactivex.j;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f54523a = 3;
    public static ComposeView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f54524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static s f54525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f54526e;

    public static final t A() {
        t tVar = t.b;
        return t.f8450d;
    }

    public static final int B(boolean z, boolean z2) {
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final int C(t tVar, int i2) {
        t tVar2 = t.b;
        return B(tVar.compareTo(t.f8450d) >= 0, i2 == 1);
    }

    public static long D(RatingAssetBracket ratingAssetBracket, m mVar) {
        ratingAssetBracket.getClass();
        switch (g.f82243a[ratingAssetBracket.ordinal()]) {
            case 1:
                i0 i0Var = (i0) mVar;
                i0Var.j0(-929958569);
                long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slate45);
                i0Var.s(false);
                return jN;
            case 2:
                i0 i0Var2 = (i0) mVar;
                i0Var2.j0(-929955700);
                long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, d.dls_ck_rating_yellow);
                i0Var2.s(false);
                return jN2;
            case 3:
                i0 i0Var3 = (i0) mVar;
                i0Var3.j0(-929953194);
                long jN3 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.dls.g.green1);
                i0Var3.s(false);
                return jN3;
            case 4:
                i0 i0Var4 = (i0) mVar;
                i0Var4.j0(-929950324);
                long jN4 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, d.dls_ck_rating_green2);
                i0Var4.s(false);
                return jN4;
            case 5:
                i0 i0Var5 = (i0) mVar;
                i0Var5.j0(-929947380);
                i0Var5.s(false);
                return a0.f7014j;
            case 6:
                i0 i0Var6 = (i0) mVar;
                i0Var6.j0(-929945780);
                i0Var6.s(false);
                return a0.f7014j;
            default:
                throw w.y(-929959848, (i0) mVar, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    public static final List E(ICartServiceProvider iCartServiceProvider, String str) {
        boolean z;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (iCartServiceProvider == null || StringsKt.T(string)) {
            return EmptyList.f87280a;
        }
        if (f.F(string) == null) {
            return EmptyList.f87280a;
        }
        List<MroCartEntry> activeCartEntries = iCartServiceProvider.getActiveCartEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : activeCartEntries) {
            if (!((MroCartEntry) obj).getCart().isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            String strU = U((MroCartEntry) obj2);
            if (strU == null) {
                z = false;
            } else {
                if (StringsKt.T(strU)) {
                    strU = null;
                }
                if (strU != null) {
                    z = !strU.equals(string);
                } else {
                    z = false;
                }
            }
            if (z) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static int F(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt("giftingTooltipShownCount", 0)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    public static final MroCartEntry G(ICartServiceProvider iCartServiceProvider, String str) {
        Map mapO0;
        boolean z;
        Object obj = null;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (iCartServiceProvider == null || StringsKt.T(string) || f.F(string) != null) {
            return null;
        }
        for (Object obj2 : iCartServiceProvider.getActiveCartEntries()) {
            MroCartEntry mroCartEntry = (MroCartEntry) obj2;
            boolean z2 = false;
            if (!mroCartEntry.getCart().isEmpty() && (mapO0 = mroCartEntry.getCart().o0()) != null && mapO0.containsKey("on_premise_fulfilment_order")) {
                String strU = U(mroCartEntry);
                if (strU == null) {
                    z = false;
                } else {
                    if (StringsKt.T(strU)) {
                        strU = null;
                    }
                    if (strU != null) {
                        z = !strU.equals(string);
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                obj = obj2;
                break;
            }
        }
        return (MroCartEntry) obj;
    }

    public static int H(RatingAssetBracket ratingAssetBracket) {
        ratingAssetBracket.getClass();
        switch (g.f82243a[ratingAssetBracket.ordinal()]) {
            case 1:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star;
            case 2:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star;
            case 3:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star;
            case 4:
                return in.swiggy.dls.componentkit.f.dls_ck_rating_star;
            case 5:
                return i.dls_ic_rating_20dp;
            case 6:
                return i.dls_ic_rating_20dp;
            default:
                p.j();
                return 0;
        }
    }

    public static a0 I(String str) {
        if (str == null || str.length() == 0 || !e.a(str)) {
            return null;
        }
        return new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
    }

    public static c2 J(RatingAssetBracket ratingAssetBracket) {
        ratingAssetBracket.getClass();
        int i2 = g.f82243a[ratingAssetBracket.ordinal()];
        return (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) ? new c2(3.0f, 2.0f, 3.0f, 2.0f) : new c2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static void K(SwiggyFCMListenerService swiggyFCMListenerService, Map map, in.swiggy.android.dependencyconfig.a aVar, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences, SwiggylyticsConfigManager swiggylyticsConfigManager, Set set) {
        if (p(map)) {
            String str = (String) map.get("action");
            if ("flush".equalsIgnoreCase(str)) {
                h hVarB = h.b(swiggyFCMListenerService, aVar, aVar2, sharedPreferences, swiggylyticsConfigManager, set);
                if (hVarB.f30047f) {
                    SwiggylyticsCore swiggylyticsCore = hVarB.f30043a.b;
                    ConfigManager configManager = swiggylyticsCore.f85502a;
                    int iG = configManager.g();
                    int iH = swiggylyticsCore.o ? configManager.h() : 0;
                    Set set2 = swiggylyticsCore.p.f85434a;
                    ArrayList arrayList = new ArrayList(b0.q(set2, 10));
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((EventHandler) it.next()).d()));
                    }
                    swiggylyticsCore.x(iG, iH, arrayList, false);
                    return;
                }
                return;
            }
            if ("purge".equalsIgnoreCase(str)) {
                SwiggylyticsCore swiggylyticsCore2 = h.b(swiggyFCMListenerService, aVar, aVar2, sharedPreferences, swiggylyticsConfigManager, set).f30043a.b;
                EventManager eventManager = swiggylyticsCore2.f85503c;
                LinkedBlockingDeque linkedBlockingDeque = eventManager.f85490j;
                EventRouterWrapper eventRouterWrapper = eventManager.z;
                linkedBlockingDeque.clear();
                eventManager.f85491k.clear();
                eventManager.f85492l.clear();
                Iterator it2 = eventRouterWrapper.f85434a.iterator();
                while (it2.hasNext()) {
                    ((EventHandler) it2.next()).f85421e.clear();
                }
                eventManager.n.d("EventManager", "reset dispatch flags");
                eventManager.s = true;
                eventManager.t = true;
                eventManager.u = true;
                Iterator it3 = eventRouterWrapper.f85434a.iterator();
                while (it3.hasNext()) {
                    ((EventHandler) it3.next()).l(true);
                }
                Dispatcher dispatcher = swiggylyticsCore2.f85504d;
                dispatcher.getClass();
                dispatcher.f85480l = null;
                dispatcher.n = null;
                dispatcher.f85481m = null;
                Iterator it4 = swiggylyticsCore2.p.f85434a.iterator();
                while (it4.hasNext()) {
                    ((EventHandler) it4.next()).e().f85432c = null;
                }
                swiggylyticsCore2.f85505e.getClass();
                j.fromCallable(new in.juspay.airborne.ota.h(5)).subscribeOn(BoundedSchedulers.a());
            }
        }
    }

    public static int L(Set set) {
        Iterator it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static n1 M(Set set, ImmutableSet immutableSet) {
        com.google.android.gms.dynamite.f.O(set, "set1");
        com.google.android.gms.dynamite.f.O(immutableSet, "set2");
        return new n1(set, immutableSet, 1);
    }

    public static boolean N(String str) {
        return O(3, f0(str));
    }

    public static boolean O(int i2, String str) {
        return f54523a <= i2 || Log.isLoggable(str, i2);
    }

    public static String P(String str, String str2, String str3, String str4) {
        str.getClass();
        return CollectionsKt.b0(kotlin.collections.a0.j("cart_id=".concat(str), "restaurant_id=".concat(str2), "restaurant_name=".concat(str3), "menu_item_id=".concat(str4)), " ", null, null, null, 62);
    }

    public static WindowInsets Q(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, FragmentContainerView fragmentContainerView, WindowInsets windowInsets) {
        onApplyWindowInsetsListener.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(fragmentContainerView, windowInsets);
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    public static final Object R(Optional optional) {
        optional.getClass();
        if (optional.isPresent()) {
            return optional.get();
        }
        return null;
    }

    public static long S(com.bumptech.glide.util.a aVar, int i2, int i3) {
        aVar.A(i2);
        if (aVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iD = aVar.d();
        if ((8388608 & iD) != 0 || ((2096896 & iD) >> 8) != i3 || (iD & 32) == 0 || aVar.q() < 7 || aVar.a() < 7 || (aVar.q() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        aVar.c(0, bArr, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final void T(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        lottieAnimationView.k();
        lottieAnimationView.f();
    }

    public static String U(MroCartEntry mroCartEntry) {
        String string;
        String restaurantId = mroCartEntry.getContext().getRestaurantId();
        if (StringsKt.T(restaurantId)) {
            restaurantId = null;
        }
        if (restaurantId != null) {
            return restaurantId;
        }
        String strG0 = mroCartEntry.getCart().g0();
        if (strG0 == null || (string = StringsKt.u0(strG0).toString()) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    public static final int V(String str, int i2) {
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{3}){1,2}$");
        if (str != null) {
            if (patternCompile.matcher(str).matches()) {
                return Color.parseColor(str);
            }
            if (patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches()) {
                return Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str));
            }
        }
        return i2;
    }

    public static int W(String str) {
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{3,4}){1,2}$");
        if (str == null) {
            return 0;
        }
        if (patternCompile.matcher(str).matches()) {
            return Color.parseColor(str);
        }
        if (patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches()) {
            return Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str));
        }
        return 0;
    }

    public static final void X(View view, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void Y(Context context, ConstraintLayout constraintLayout, long j2, SharedPreferences sharedPreferences, Function0 function0) {
        constraintLayout.getClass();
        sharedPreferences.getClass();
        if (b != null || f54524c || F(sharedPreferences) >= 3) {
            return;
        }
        try {
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            byte b2 = 0;
            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.discovery.gifting.d(j2, b2, b2), true, 1414860686));
            b = composeView;
            constraintLayout.addView(composeView);
            function0.invoke();
            com.facebook.appevents.internal.e.P(sharedPreferences, "giftingTooltipShownCount", Integer.valueOf(F(sharedPreferences) + 1));
            f54524c = true;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("GiftingTooltipManager", e2);
            t();
        }
    }

    public static final DlsFont Z(LabelFont labelFont, DlsFont dlsFont) {
        switch (labelFont == null ? -1 : in.swiggy.android.dlsutils.f.f45338a[labelFont.ordinal()]) {
            case 1:
                return DlsFont.Header1;
            case 2:
                return DlsFont.Header2;
            case 3:
                return DlsFont.Header3;
            case 4:
                return DlsFont.Header4;
            case 5:
                return DlsFont.Header5;
            case 6:
                return DlsFont.Header5Black;
            case 7:
                return DlsFont.ButtonBT2;
            case 8:
                return DlsFont.Header3Regular;
            case 9:
                return DlsFont.Header3Medium;
            case 10:
                return DlsFont.SubHeader1Regular;
            case 11:
                return DlsFont.Body1Regular;
            case 12:
                return DlsFont.Body2Regular;
            case 13:
                return DlsFont.Body3Regular;
            case 14:
                return DlsFont.Body1Medium;
            case 15:
                return DlsFont.Body2Medium;
            case 16:
                return DlsFont.Body3Medium;
            case 17:
                return DlsFont.Body3Bold;
            case 18:
                return DlsFont.Body1Bold;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return DlsFont.Body2Bold;
            case 20:
                return DlsFont.ButtonBT1;
            case 21:
                return DlsFont.ButtonBT3;
            case 22:
                return DlsFont.ButtonBT4;
            case 23:
                return DlsFont.ButtonBT5;
            case 24:
                return DlsFont.DiscountMain;
            case 25:
                return DlsFont.DiscountSubtext;
            case 26:
                return DlsFont.DiscountOneTitleLarge;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return DlsFont.DiscountOneTitleSmall;
            case 28:
                return DlsFont.DiscountOneSubtextLarge;
            case 29:
                return DlsFont.DiscountOneSubtextSmall;
            case 30:
                return DlsFont.TagText;
            case 31:
                return DlsFont.AC1;
            case 32:
                return DlsFont.CaptionText;
            case 33:
                return DlsFont.SubHeader1Bold;
            case 34:
                return DlsFont.DiscountInactive;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return DlsFont.DiscountHeader1;
            case 36:
                return DlsFont.DiscountHeader2;
            case 37:
                return DlsFont.DiscountHeader3;
            case 38:
                return DlsFont.DiscountHeader4;
            case 39:
                return DlsFont.DiscountSubHeader1;
            case 40:
                return DlsFont.DiscountSubHeader2;
            case RequestError.NO_DEV_KEY /* 41 */:
                return DlsFont.DiscountBody1;
            default:
                return dlsFont == null ? DlsFont.NOT_FOUND : dlsFont;
        }
    }

    public static final void a(q qVar, in.swiggy.android.dls.icon.compose.b bVar, String str, boolean z, boolean z2, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        long jK;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(836873152);
        int i3 = i2 | 6 | (i0Var2.g(bVar) ? 32 : 16) | (i0Var2.h(z2) ? 16384 : 8192) | (i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            boolean z3 = (458752 & i3) == 131072;
            Object objU = i0Var2.U();
            if (z3 || objU == l.f6605a) {
                objU = new v1(7, function0);
                i0Var2.t0(objU);
            }
            qVar2 = n.b;
            q qVarS = n2.s(v.v(qVar2, (Function0) objU), 112.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarS);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            q qVarK = k.k(qVar2, 12.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarK);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, null, z2 ? IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var2, (i3 >> 3) & 126, 20);
            androidx.compose.foundation.layout.n1.a(i0Var2, n2.s(qVar2, 8.0f));
            x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 54, 0, 8184);
            i0Var = i0Var2;
            i0Var.s(true);
            if (z) {
                i0Var.j0(-51254717);
                if (z2) {
                    i0Var.j0(1106728012);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar.d();
                    i0Var.s(false);
                } else {
                    i0Var.j0(1106730029);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar2.K();
                    i0Var.s(false);
                }
                androidx.compose.material.l.d(null, jK, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 0, 13);
                i0Var = i0Var;
            } else {
                i0Var.j0(-60756372);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h4(qVar2, bVar, str, z, z2, function0, i2);
        }
    }

    public static final void b(final String str, final String str2, final boolean z, final String str3, final in.swiggy.android.dls.icon.compose.b bVar, final boolean z2, final float f2, final float f3, final Function0 function0, final int i2, in.swiggy.address.searchLocation.sources.data.a aVar, Function0 function1, Function0 function2, Function0 function3, Function0 function4, m mVar, final int i3, final int i4, final int i5) {
        int i6;
        boolean z3;
        in.swiggy.address.searchLocation.sources.data.a aVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        final Function0 function5;
        final Function0 function6;
        final in.swiggy.address.searchLocation.sources.data.a aVar3;
        i0 i0Var;
        final Function0 function7;
        final Function0 function8;
        int i12;
        in.swiggy.address.searchLocation.sources.data.a aVar4;
        int i13;
        Function0 function9;
        Function0 function10;
        Function0 function11;
        Function0 function12;
        boolean z4;
        str.getClass();
        str2.getClass();
        bVar.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(480377233);
        if ((i3 & 6) == 0) {
            i6 = (i0Var2.g(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            z3 = z;
            i6 |= i0Var2.h(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i3 & 3072) == 0) {
            i6 |= i0Var2.g(str3) ? 2048 : 1024;
        }
        int i14 = i6 | (i0Var2.g(bVar) ? 16384 : 8192);
        if ((i3 & 196608) == 0) {
            i14 |= i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 1572864) == 0) {
            i14 |= i0Var2.d(f2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i14 |= i0Var2.d(f3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i14 |= i0Var2.i(function0) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i14 |= i0Var2.e(i2) ? 536870912 : 268435456;
        }
        int i15 = i5 & 1024;
        if (i15 != 0) {
            aVar2 = aVar;
            i7 = 6;
        } else {
            aVar2 = aVar;
            if ((i4 & 6) == 0) {
                i7 = i4 | (i0Var2.g(aVar2) ? 4 : 2);
            } else {
                i7 = i4;
            }
        }
        int i16 = i5 & Barcode.FORMAT_PDF417;
        if (i16 != 0) {
            i8 = i7 | 48;
        } else {
            i8 = i7 | (i0Var2.i(function1) ? 32 : 16);
        }
        int i17 = i8;
        int i18 = i14;
        int i19 = i5 & 4096;
        if (i19 != 0) {
            i9 = i17 | 384;
        } else {
            i9 = i17 | (i0Var2.i(function2) ? 256 : 128);
        }
        int i20 = i5 & 8192;
        if (i20 != 0) {
            i10 = i9 | 3072;
        } else {
            i10 = i9 | (i0Var2.i(function3) ? 2048 : 1024);
        }
        int i21 = i5 & 16384;
        if (i21 != 0) {
            i11 = i10 | 24576;
        } else {
            i11 = i10 | (i0Var2.i(function4) ? 16384 : 8192);
        }
        if (i0Var2.Z(i18 & 1, ((i18 & 306783379) == 306783378 && (i11 & 9363) == 9362) ? false : true)) {
            if (i15 != 0) {
                aVar4 = null;
                i12 = i20;
            } else {
                i12 = i20;
                aVar4 = aVar2;
            }
            w0 w0Var = l.f6605a;
            if (i16 != 0) {
                Object objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = new com.swiggy.sand.badges.v1.a(24);
                    i0Var2.t0(objU);
                }
                function9 = (Function0) objU;
                i13 = i18;
            } else {
                i13 = i18;
                function9 = function1;
            }
            if (i19 != 0) {
                Object objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new com.swiggy.sand.badges.v1.a(25);
                    i0Var2.t0(objU2);
                }
                function10 = (Function0) objU2;
            } else {
                function10 = function2;
            }
            if (i12 != 0) {
                Object objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = new com.swiggy.sand.badges.v1.a(26);
                    i0Var2.t0(objU3);
                }
                function11 = (Function0) objU3;
            } else {
                function11 = function3;
            }
            if (i21 != 0) {
                Object objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    objU4 = new com.swiggy.sand.badges.v1.a(27);
                    i0Var2.t0(objU4);
                }
                function12 = (Function0) objU4;
            } else {
                function12 = function4;
            }
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            int i22 = i11;
            boolean zI = ((i13 & 234881024) == 67108864) | i0Var2.i(view);
            Object objU5 = i0Var2.U();
            if (zI || objU5 == w0Var) {
                objU5 = new in.swiggy.address.formV2.ui.buildingPhoto.f(6, view, function0);
                i0Var2.t0(objU5);
            }
            n nVar = n.b;
            q qVarO = k.o(k.o(v.v(nVar, (Function0) objU5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            Function0 function13 = function12;
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function14 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function14);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            int i23 = i22 << 21;
            d(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), str, str2, z3, str3, bVar, aVar4, i2, function9, function10, function11, function13, i0Var2, ((i13 << 3) & 524272) | ((i22 << 18) & 3670016) | (29360128 & (i13 >> 6)) | (i23 & 234881024) | (i23 & 1879048192), (i22 >> 9) & 126);
            in.swiggy.address.searchLocation.sources.data.a aVar5 = aVar4;
            if (z2) {
                i0Var2.j0(782550484);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                z4 = false;
                i0Var2.s(false);
                androidx.compose.material.l.d(null, wVar.K(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var2, 0, 13);
            } else {
                z4 = false;
                i0Var2.j0(778334887);
            }
            i0Var2.s(z4);
            i0Var2.s(true);
            aVar3 = aVar5;
            i0Var = i0Var2;
            function5 = function9;
            function7 = function10;
            function8 = function11;
            function6 = function13;
        } else {
            i0Var2.c0();
            function5 = function1;
            function6 = function4;
            aVar3 = aVar2;
            i0Var = i0Var2;
            function7 = function2;
            function8 = function3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.addressComponent.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    in.swiggy.android.instamart_widgets.di.b.b(str, str2, z, str3, bVar, z2, f2, f3, function0, i2, aVar3, function5, function7, function8, function6, (m) obj, iT, iT2, i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final DlsFontV2 b0(LabelFont labelFont, DlsFontV2 dlsFontV2) {
        labelFont.getClass();
        switch (in.swiggy.android.dlsutils.f.f45338a[labelFont.ordinal()]) {
            case 42:
                return DlsFontV2.V2HeroNeutralBlack;
            case 43:
                return DlsFontV2.V2HeroNeutralBold;
            case 44:
                return DlsFontV2.V2Header1NeutralBlack;
            case 45:
                return DlsFontV2.V2Header1NeutralBold;
            case 46:
                return DlsFontV2.V2Header2NeutralBlack;
            case 47:
                return DlsFontV2.V2Header2NeutralBold;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return DlsFontV2.V2Subheading1NeutralBlack;
            case 49:
                return DlsFontV2.V2Subheading1NeutralMedium;
            case 50:
                return DlsFontV2.V2Subheading2NeutralBlack;
            case 51:
                return DlsFontV2.V2Subheading2NeutralMedium;
            case 52:
                return DlsFontV2.V2Subheading2NeutralBold;
            case 53:
                return DlsFontV2.V2Body1NeutralBlack;
            case 54:
                return DlsFontV2.V2Body1NeutralMedium;
            case 55:
                return DlsFontV2.V2Body1NeutralRegular;
            case 56:
                return DlsFontV2.V2Body2NeutralBold;
            case 57:
                return DlsFontV2.V2Body2NeutralMedium;
            case 58:
                return DlsFontV2.V2Body2NeutralRegular;
            case 59:
                return DlsFontV2.V2Body3NeutralBlack;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return DlsFontV2.V2Body3NeutralMedium;
            case 61:
                return DlsFontV2.V2Body3NeutralRegular;
            case 62:
                return DlsFontV2.V2OverlineNeutralBlack;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return DlsFontV2.V2CaptionNeutralBlack;
            case 64:
                return DlsFontV2.V2CaptionNeutralBold;
            case 65:
                return DlsFontV2.V2Body1NeutralBold;
            case 66:
                return DlsFontV2.V2Body3NeutralBold;
            case 67:
                return DlsFontV2.V2OverlineNeutralBoldSpaced;
            case 68:
                return DlsFontV2.V2OverlineNeutralMedium;
            case 69:
                return DlsFontV2.V2CaptionNeutralMedium;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return DlsFontV2.V2OverlineNeutralRegular;
            case 71:
                return DlsFontV2.V2OverlineNeutralBold;
            case 72:
                return DlsFontV2.V2OverlineSmallNeutralBlack;
            case 73:
                return DlsFontV2.V2OverlineSmallNeutralMedium;
            case 74:
                return DlsFontV2.V2OverlineSmallNeutralBoldSpaced;
            case 75:
                return DlsFontV2.V2OverlineSmallNeutralBold;
            case 76:
                return DlsFontV2.V2OverlineSmallNeutralRegular;
            case 77:
                return DlsFontV2.V2OverlineTightNeutralBold;
            case 78:
                return DlsFontV2.V2HeaderH2BiggerBlack;
            case 79:
                return DlsFontV2.V2HeaderH3BiggerBlack;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return DlsFontV2.V2HeaderH4BiggerBlack;
            default:
                return dlsFontV2 == null ? DlsFontV2.V2Body1NeutralBlack : dlsFontV2;
        }
    }

    public static final void c(String str, in.swiggy.address.searchLocation.sources.data.a aVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-150507021);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zF = c.F((ThemeType) i0Var.k(in.swiggy.android.composer.common.s.f37745a));
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = Integer.valueOf(dVar.S(18.0f));
                i0Var.t0(objU2);
            }
            int iIntValue = ((Number) objU2).intValue();
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zI = ((i3 & 896) == 256) | i0Var.i(view);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new in.swiggy.address.searchLocation.ui.addressComponent.b(function0, view, h1Var);
                i0Var.t0(objU3);
            }
            q qVarV = v.v(nVar, (Function0) objU3);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dovoucher.di.a.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_kebab_16dp);
                in.swiggy.android.dovoucher.di.a.b = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, w.k("Action ", str), qVarV, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3072, 16);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-646814129);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
                long j2 = ((long) iIntValue) & 4294967295L;
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = new o(11, h1Var);
                    i0Var.t0(objU4);
                }
                in.swiggy.android.composer.common.w.a(gVar, j2, (Function0) objU4, null, androidx.compose.runtime.internal.g.d(1937871940, new in.swiggy.address.searchLocation.ui.addressComponent.a(zF, aVar, view, function1, function2, function3, h1Var, 0), i0Var), i0Var, 25014, 8);
                i0Var = i0Var;
            } else {
                i0Var.j0(-652140983);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(str, aVar, function0, function1, function2, function3, i2, 5);
        }
    }

    public static final void d(final q qVar, final String str, final String str2, final boolean z, final String str3, final in.swiggy.android.dls.icon.compose.b bVar, final in.swiggy.address.searchLocation.sources.data.a aVar, final int i2, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, m mVar, final int i3, final int i4) {
        int i5;
        int i6;
        i0 i0Var;
        String str4;
        n nVar;
        boolean z2;
        boolean z3;
        str.getClass();
        str2.getClass();
        bVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1577343781);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(qVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.g(str2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(str3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= (262144 & i3) == 0 ? i0Var2.g(bVar) : i0Var2.i(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i3) == 0) {
            i5 |= i0Var2.g(aVar) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i5 |= i0Var2.e(i2) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i5 |= i0Var2.i(function0) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var2.i(function1) ? 536870912 : 268435456;
        }
        int i7 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (i0Var2.i(function2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.i(function3) ? 32 : 16;
        }
        int i8 = i6;
        if (i0Var2.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 19) == 18) ? false : true)) {
            boolean zF = c.F((ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
            n nVar2 = n.b;
            q qVarA = j2.a(nVar2, 1.0f);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
            q qVarP = n2.p(nVar2, 48.0f, 42.0f);
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            q qVarD3 = androidx.compose.foundation.p.d(qVarP, wVar.S(), androidx.compose.foundation.shape.g.b(10.0f));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarD3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function9);
            k0 k0Var = n2.f3607c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var2, k0Var);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function6);
            androidx.activity.a.u(iHashCode4, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function9);
            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            int i9 = 1;
            if (i2 == 1) {
                str4 = "home_icon";
            } else if (i2 != 2) {
                str4 = "other_icon";
                if (i2 != 3 && i2 == 4) {
                    str4 = "friends_family_icon";
                }
            } else {
                str4 = "work_icon";
            }
            int i10 = i7 >> 15;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str4, null, zF ? IconColor.TEXT_COLOR_HIGHEST_EMPHASIS : null, zF, i0Var2, i10 & 14, 4);
            androidx.compose.animation.o.f(str3 != null, null, null, null, null, androidx.compose.runtime.internal.g.d(-811012855, new v3(str3, i9), i0Var2), i0Var2, 1572870, 30);
            i0Var2.s(true);
            i0Var2.s(true);
            q qVarM = k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(j2.a(nVar2, 1.0f))));
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode5 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
            q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarM);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM5, function6);
            androidx.activity.a.u(iHashCode5, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD6, function9);
            q qVarE = n2.e(nVar2, 1.0f);
            i2 i2VarA3 = g2.a(fVar2, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode6 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
            q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarE);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA3, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM6, function6);
            androidx.activity.a.u(iHashCode6, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD7, function9);
            q qVarD8 = in.swiggy.android.composer.utils.a.d(in.swiggy.android.menu.header.s.l(nVar2, str), "tv_area_name");
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            int i11 = (i7 >> 3) & 14;
            x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarD8.then(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var2, i11 | 1597872, 0, 8096);
            if (z) {
                i0Var2.j0(501277536);
                q qVarO = k.o(nVar2, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                nVar = nVar2;
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                z3 = false;
                i0Var2.s(false);
                q qVarD9 = androidx.compose.foundation.p.d(qVarO, wVar2.k0(), androidx.compose.foundation.shape.g.b(10.0f));
                z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode7 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                q qVarD10 = androidx.compose.ui.j.d(i0Var2, qVarD9);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, function5);
                androidx.compose.runtime.j.r(i0Var2, kVarM7, function6);
                androidx.activity.a.u(iHashCode7, i0Var2, function7, i0Var2, function8);
                androidx.compose.runtime.j.r(i0Var2, qVarD10, function9);
                if (zF) {
                    i0Var2.j0(263987921);
                    in.swiggy.address.searchLocation.ui.addressComponent.f.f28672a.invoke(i0Var2, 6);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(264073543);
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1288355959, new g1(26), i0Var2), i0Var2, 54);
                    i0Var2.s(false);
                }
                z2 = true;
                i0Var2.s(true);
            } else {
                nVar = nVar2;
                z2 = true;
                z3 = false;
                i0Var2.j0(488140511);
            }
            i0Var2.s(z3);
            i0Var2.s(z2);
            boolean z4 = z3;
            x.g(str2, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var2, ((i7 >> 6) & 14) | 1600944, 0, 8096);
            i0Var = i0Var2;
            i0Var.s(z2);
            i0Var.s(z2);
            if (aVar != null) {
                i0Var.j0(231781477);
                int i12 = i7 >> 18;
                int i13 = i11 | (i10 & 112) | (i12 & 896) | (i12 & 7168);
                int i14 = i8 << 12;
                c(str, aVar, function0, function1, function2, function3, i0Var, i13 | (57344 & i14) | (i14 & 458752));
            } else {
                i0Var.j0(216840097);
            }
            i0Var.s(z4);
            i0Var.s(z2);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.addressComponent.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    in.swiggy.android.instamart_widgets.di.b.d(qVar, str, str2, z, str3, bVar, aVar, i2, function0, function1, function2, function3, (m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final IconColor d0(TextColor textColor) {
        textColor.getClass();
        switch (in.swiggy.android.dlsutils.f.b[textColor.ordinal()]) {
            case 1:
                return IconColor.COLOR_PRIMARY;
            case 2:
                return IconColor.COLOR_SECONDARY;
            case 3:
                return IconColor.COLOR_PRIMARY_SUB;
            case 4:
                return IconColor.COLOR_POSITIVE;
            case 5:
                return IconColor.COLOR_NEGATIVE;
            case 6:
                return IconColor.COLOR_BACKGROUND_PRIMARY;
            case 7:
                return IconColor.COLOR_BACKGROUND_SECONDARY;
            case 8:
                return IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            case 9:
                return IconColor.TEXT_COLOR_HIGH_EMPHASIS;
            case 10:
                return IconColor.TEXT_COLOR_MED_EMPHASIS;
            case 11:
                return IconColor.TEXT_COLOR_LOW_EMPHASIS;
            case 12:
                return IconColor.DIVIDER_COLOR;
            case 13:
                return IconColor.COLOR_HIGHLIGHT;
            case 14:
                return IconColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
            case 15:
                return IconColor.COLOR_BACKGROUND_OVERLAY_DARK;
            case 16:
                return IconColor.TEXT_COLOR_BUTTON_PRIMARY;
            case 17:
                return IconColor.TEXT_COLOR_BUTTON_SECONDARY;
            case 18:
                return IconColor.TEXT_COLOR_BUTTON_TERTIARY;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return IconColor.TEXT_COLOR_BUTTON_DISABLED;
            case 20:
                return IconColor.COLOR_SWIGGY_ONE;
            case 21:
                return IconColor.TEXT_COLOR_OVERLAY_HEADING;
            case 22:
                return IconColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING;
            case 23:
                return IconColor.TEXT_COLOR_OVERLAY_HEADING;
            case 24:
                return IconColor.TEXT_COLOR_OVERLAY_SUBHEADING;
            case 25:
                return IconColor.COLOR_POSITIVE_SUB;
            case 26:
                return IconColor.COLOR_NEGATIVE_SUB;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return IconColor.COLOR_HIGHLIGHT_SUB;
            case 28:
                return IconColor.COLOR_RAIN;
            case 29:
                return IconColor.COLOR_RAIN_SUB;
            case 30:
                return IconColor.COLOR_MC_LAVENDER;
            case 31:
                return IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            case 32:
                return IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            case 33:
                return IconColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW;
            case 34:
                return IconColor.TEXT_COLOR_DISABLED;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return IconColor.TEXT_COLOR_DISABLED_INVERSE;
            case 36:
                return IconColor.COLOR_PRIMARY_ACCENT;
            case 37:
                return IconColor.COLOR_PRIMARY_INSTAMART;
            case 38:
                return IconColor.COLOR_PRIMARY_DINEOUT;
            case 39:
                return IconColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
            case 40:
                return IconColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
            case RequestError.NO_DEV_KEY /* 41 */:
                return IconColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
            case 42:
                return IconColor.COLOR_PRIMARY_ONE_BLCK;
            case 43:
                return IconColor.COLOR_SECONDARY_ONE_BLCK;
            case 44:
                return IconColor.COLOR_BLUE_YONDER_700;
            case 45:
                return IconColor.COLOR_SLATE_75;
            case 46:
                return IconColor.COLOR_SLATE_ALPHA_45;
            case 47:
                return IconColor.COLOR_PRIMARY_ONE_BLCK_SUB;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return IconColor.COLOR_SECONDARY_ONE_BLCK_SUB;
            case 49:
                return IconColor.COLOR_PRIMARY_HANDPICKED;
            case 50:
                return IconColor.COLOR_SECONDARY_HANDPICKED;
            case 51:
                return IconColor.TEXT_COLOR_ADD_BUTTON;
            case 52:
                return IconColor.COLOR_NOTEWORTHY;
            case 53:
                return IconColor.COLOR_IPL_ONLY;
            case 54:
                return IconColor.COLOR_PRIMARY_POP;
            case 55:
                return IconColor.COLOR_SLATE_ALPHA_05;
            case 56:
                return IconColor.COLOR_PHARMA_GREEN;
            case 57:
                return IconColor.COLOR_PRIMARY_GOURMET;
            case 58:
                return IconColor.RATING_EXCELLENT;
            case 59:
                return IconColor.RATING_VERY_GOOD;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return IconColor.RATING_MEDIUM;
            case 61:
                return IconColor.RATING_LOW;
            case 62:
                return IconColor.RATING_NONE;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return IconColor.SPECIAL_POSITIVE;
            case 64:
                return IconColor.SPECIAL_PRIMARY;
            case 65:
                return IconColor.MAX_SAVER_PRIMARY;
            case 66:
                return IconColor.MAX_SAVER_SECONDARY;
            case 67:
                return IconColor.MAX_SAVER_TERTIARY;
            case 68:
                return IconColor.SUB_BRANDS_DINE_CASH_PRIMARY;
            case 69:
                return IconColor.SUB_BRANDS_DINE_CASH_TERTIARY;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return IconColor.SUB_BRANDS_DINE_CASH_SECONDARY;
            case 71:
                return IconColor.SPECIAL_BUTTON_TEXT;
            case 72:
                return IconColor.COLOR_INFO;
            case 73:
                return IconColor.TEXT_COLOR_BUTTON_TERTIARY_LOW;
            case 74:
                return IconColor.COLOR_BACKGROUND_TERTIARY;
            case 75:
                return IconColor.COLOR_BACKGROUND_VERY_SUB;
            case 76:
                return IconColor.COLOR_BACKGROUND_SECONDARY_ALPHA;
            case 77:
                return IconColor.COLOR_BACKGROUND_DISABLED;
            case 78:
                return IconColor.COLOR_BACKGROUND_SECONDARY;
            case 79:
                return IconColor.COLOR_BORDER_SUB_SECONDARY;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return IconColor.COLOR_BORDER_TERTIARY;
            case 81:
                return IconColor.COLOR_BORDER_SELECTED;
            case 82:
                return IconColor.COLOR_BORDER_PRIMARY_INVERSE;
            case 83:
                return IconColor.COLOR_BORDER_SECONDARY_INVERSE;
            case 84:
                return IconColor.COLOR_BORDER_TERTIARY_INVERSE;
            case 85:
                return IconColor.COLOR_BACKGROUND_BUTTON_TERTIARY_SUB;
            case 86:
                return IconColor.CANVAS_PRIMARY;
            case 87:
                return IconColor.GIFTABLE_SECONDARY;
            case 88:
                return IconColor.GIFTABLE_TERTIARY;
            case 89:
                return IconColor.PERISHABLE_DEAL_RUSH_PRIMARY;
            case 90:
                return IconColor.COLOR_BOLT;
            case 91:
                return IconColor.BRAND_PROTEINATOR_PRIMARY;
            case 92:
                return IconColor.FOOD_DEAL_RUSH_PRIMARY;
            case 93:
                return IconColor.FOOD_DEAL_RUSH_SECONDARY;
            case 94:
                return IconColor.INSTAMART_SAMPLING_PRIMARY;
            case 95:
                return IconColor.INSTAMART_SAMPLING_SECONDARY;
            case 96:
                return IconColor.SPECIAL_PRICE_TEXT;
            case 97:
                return IconColor.SPECIAL_PRICE_BACKGROUND;
            case 98:
                return IconColor.SUB_BRANDS_IM_UPGRADE_PRIMARY;
            case 99:
                return IconColor.COLOR_WARNING;
            case 100:
                return IconColor.COLOR_WARNING_SUB;
            case 101:
                return IconColor.ITEM_PASS_PRIMARY;
            case 102:
                return IconColor.SPECIAL_PRICE_AIP_TEXT_DARK;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return IconColor.SPECIAL_PRICE_AIP_TEXT_LIGHT;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return IconColor.SUB_BRANDS_SWITCH_PRIMARY_COLOR;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                return IconColor.SUB_BRANDS_DINE_CASH_CONTAINER;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return IconColor.GRADIENT_FADE_BASE;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return IconColor.GRADIENT_FADE_MID;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return IconColor.GRADIENT_FADE_EDGE;
            case 109:
                return IconColor.COLOR_BACKGROUND_QUATERNARY;
            case 110:
                return IconColor.CANVAS_SECONDARY;
            case 111:
                return IconColor.CONTAINER_BORDER_QUATERNARY;
            case 112:
                return IconColor.TEXT_COLOR_BUTTON_SELECTED;
            case 113:
                return IconColor.UI_CONSTANT_WHITE_HIGHEST_EMPHASIS;
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                return IconColor.UI_CONSTANT_WHITE_HIGH_EMPHASIS;
            case 115:
                return IconColor.UI_CONSTANT_WHITE_MED_EMPHASIS;
            case 116:
                return IconColor.UI_CONSTANT_WHITE_LOW_EMPHASIS;
            case 117:
                return IconColor.UI_CONSTANT_BLACK_HIGHEST_EMPHASIS;
            case 118:
                return IconColor.UI_CONSTANT_BLACK_HIGH_EMPHASIS;
            case 119:
                return IconColor.UI_CONSTANT_BLACK_MED_EMPHASIS;
            case 120:
                return IconColor.UI_CONSTANT_BLACK_LOW_EMPHASIS;
            case 121:
                return IconColor.GRADIENT_AI_BORDER_H1;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                return IconColor.GRADIENT_AI_BORDER_H2;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                return IconColor.GRADIENT_AI_TEXT_H1;
            case 124:
                return IconColor.GRADIENT_AI_TEXT_H2;
            case 125:
                return IconColor.GRADIENT_AI_TEXT_H3;
            case 126:
                return IconColor.GRADIENT_AI_CONTAINER_H1;
            case 127:
                return IconColor.GRADIENT_AI_CONTAINER_H2;
            case 128:
                return IconColor.GRADIENT_AI_CONTAINER_H3;
            case 129:
                return IconColor.CONTAINER_BORDER_LEXUS_PRIMARY;
            case 130:
                return IconColor.CONTAINER_BORDER_PRIMARY_INVERSE;
            default:
                p.j();
                return null;
        }
    }

    public static final void e(in.swiggy.android.widget.rdp.footer.compose.kit.a aVar, int i2, y yVar, q qVar, m mVar, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1185825293);
        if ((i3 & 48) == 0) {
            i4 = ((i3 & 64) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 32 : 16) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.g(yVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9361) != 9360)) {
            q qVarG = n2.g(qVar, 54.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            String str = aVar.f76695d;
            c cVar = (Intrinsics.e(str, "secondary") || Intrinsics.e(str, "disabled")) ? in.swiggy.android.dls.compose.superbutton.l.b : in.swiggy.android.dls.compose.superbutton.k.b;
            in.swiggy.android.dls.compose.superbutton.f fVar = aVar.f76696e ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str2 = aVar.f76693a;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            boolean z = ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((i4 & 112) == 32 || ((i4 & 64) != 0 && i0Var.i(aVar)));
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new com.moengage.pushbase.internal.r(yVar, i2, aVar, 19);
                i0Var.t0(objU);
            }
            i(new in.swiggy.android.dls.compose.superbutton.y(oVar, cVar, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, (String) null, hVar, (Function0) objU, 1280), null, null, null, null, null, i0Var, 0, 62);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(aVar, i2, yVar, qVar, i3, 19);
        }
    }

    public static final void e0(View view, boolean z) {
        view.getClass();
        if (z) {
            int i2 = view.getResources().getDisplayMetrics().widthPixels;
            view.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", i2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
        }
    }

    public static final void f(in.swiggy.android.composer.feature.manageAddress.state.e eVar, m mVar, int i2) {
        String upperCase;
        eVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(623778231);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarN = k.n(androidx.compose.foundation.p.d(n2.w(n2.e(nVar, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape0), androidx.compose.ui.graphics.i0.b), 16.0f, 16.0f, 16.0f, 16.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            q qVarG = f0.g(nVar, "text_header");
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.commonsui.ui.arch.c(eVar, 13);
                i0Var.t0(objU);
            }
            q qVarB = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU);
            String str = (String) eVar.f37986a.getValue();
            if (str != null) {
                upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                upperCase = "";
            }
            in.swiggy.android.commons.utils.c.p(upperCase, qVarB, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape70), 0L, null, com.google.android.gms.dynamite.f.n0(0.1d), new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var.k(s5.b)).f5930g, 0L, com.google.android.gms.dynamite.f.o0(11), null, null, 0L, 0, 0L, null, null, 16777213), i0Var), false, i0Var, 12582912, 0, 195960);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(eVar, i2, 18);
        }
    }

    public static String f0(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static final void g(in.swiggy.android.widget.rdp.footer.compose.kit.c cVar, y yVar, q qVar, m mVar, int i2) {
        q qVar2;
        long j2;
        float f2;
        n nVar;
        Function2 function2;
        u0 u0Var;
        boolean z;
        in.swiggy.android.widget.rdp.footer.compose.kit.a aVar = cVar.f76704d;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1866953784);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2 | (i0Var.g(yVar) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.rdp.footer.compose.kit.a aVar2 = cVar.f76705e;
            if (aVar == null && aVar2 == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.rdp.footer.compose.b(cVar, yVar, i2);
                    return;
                }
                return;
            }
            long jC = cVar.f76707g == ThemeColorMode.Dark ? androidx.compose.ui.graphics.i0.c(4279966491L) : a0.f7009e;
            n nVar2 = n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            in.swiggy.dls.common_component_kit.model.k kVar = cVar.f76706f;
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            if (kVar != null) {
                i0Var.j0(1884067169);
                f2 = 1.0f;
                j2 = jC;
                nVar = nVar2;
                function2 = function4;
                u0Var = u0Var2;
                in.swiggy.android.nudge.callout.compose.c.a(kVar, k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), NudgeCallOutStyle.Standalone, ThemeColorMode.DineoutLight, false, i0Var, 3504, 240);
                i0Var = i0Var;
                r.a(androidx.compose.foundation.p.d(n2.g(n2.e(nVar, 1.0f), 16.0f), j2, u0Var), i0Var, 0);
                i0Var.s(false);
            } else {
                j2 = jC;
                f2 = 1.0f;
                nVar = nVar2;
                function2 = function4;
                u0Var = u0Var2;
                i0Var.j0(1884682922);
                r.a(androidx.compose.foundation.p.c(n2.g(n2.e(nVar, 1.0f), 32.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new a0(a0.f7014j), new a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
                i0Var.s(false);
            }
            q qVarO = k.o(androidx.compose.foundation.p.d(n2.e(nVar, f2), j2, u0Var), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            if (aVar == 0) {
                i0Var.j0(-608595780);
                z = false;
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(-608595779);
                e(aVar, 0, yVar, j2.a(nVar, f2), i0Var, 390 | ((i3 << 6) & 7168));
                i0Var.s(false);
            }
            if (aVar2 == null) {
                i0Var.j0(-608478724);
            } else {
                i0Var.j0(-608478723);
                e(aVar2, 1, yVar, j2.a(nVar, f2), i0Var, 390 | ((i3 << 6) & 7168));
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(cVar, yVar, qVar2, i2, 8);
        }
    }

    public static final boolean g0(Throwable th, Function0 function0) {
        DiagnosticComposeException diagnosticComposeException;
        th.getClass();
        List listB = kotlin.internal.c.f87386a.b(th);
        int size = listB.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listB.get(i2)) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            androidx.compose.runtime.tooling.a aVar = (androidx.compose.runtime.tooling.a) function0.invoke();
            if (aVar != null) {
                boolean z2 = aVar.b;
                List list = aVar.f6803a;
                if (z2) {
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((androidx.compose.runtime.tooling.b) list.get(i3)).getClass();
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                }
            }
            if (z) {
                aVar.getClass();
                diagnosticComposeException = new DiagnosticComposeException(aVar);
            } else {
                diagnosticComposeException = null;
            }
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (diagnosticComposeException != null) {
            kotlin.e.a(th, diagnosticComposeException);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:99:0x0110  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.foundation.layout.j] */
    /* JADX WARN: Type inference failed for: r13v9 */
    public static final void h(t0 t0Var, com.swiggy.android.dw.schema.model.v2.w wVar, q qVar, m mVar, int i2) {
        boolean z;
        q r1Var;
        q r1Var2;
        Float fValueOf = Float.valueOf(1.0f);
        t0Var.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1345333584);
        int i3 = i2 | (i0Var.i(t0Var) ? 4 : 2) | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            k1 k1Var = t0Var.f26113d;
            List list = t0Var.f26114e;
            int i4 = t0Var.f26116g;
            if (k1Var.f26057h) {
                i0Var.j0(-1801748956);
                com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
                List list2 = (List) i0Var.k(com.swiggy.android.dw.renderer.compose.o.b);
                int i5 = (i3 >> 3) & 112;
                int i6 = i3 << 6;
                q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, t0Var, i0Var, (i6 & 7168) | i5 | (i6 & 896));
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6889l;
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
                com.swiggy.android.dw.schema.properties.f.Companion.getClass();
                if (i4 == 1 || i4 == 2 || i4 == 3) {
                    fVar = fVar3;
                } else if (i4 == 4 || i4 == 5 || i4 == 6) {
                    fVar = fVar2;
                } else if (i4 != 7 && i4 != 8 && i4 != 9) {
                    fVar = fVar3;
                }
                androidx.compose.ui.e eVar = androidx.compose.ui.b.o;
                androidx.compose.ui.e eVar2 = androidx.compose.ui.b.n;
                androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
                if (i4 == 1 || i4 == 4 || i4 == 7) {
                    eVar = eVar3;
                } else if (i4 == 2 || i4 == 5 || i4 == 8) {
                    eVar = eVar2;
                } else if (i4 != 3 && i4 != 6 && i4 != 9) {
                    eVar = eVar3;
                }
                androidx.compose.foundation.layout.g gVar = k.f3589e;
                androidx.compose.foundation.layout.d dVar = k.f3587c;
                ?? r13 = dVar;
                r13 = dVar;
                if (i4 != 1 && i4 != 2) {
                    r13 = dVar;
                    if (i4 != 3) {
                        if (i4 == 4 || i4 == 5 || i4 == 6) {
                            r13 = gVar;
                        } else {
                            androidx.compose.foundation.layout.d dVar2 = k.f3588d;
                            if (i4 == 7 || i4 == 8) {
                                r13 = dVar2;
                            } else {
                                r13 = dVar;
                                if (i4 == 9) {
                                    r13 = dVar2;
                                }
                            }
                        }
                    }
                }
                androidx.compose.foundation.layout.f fVar4 = k.f3586a;
                if (i4 == 1 || i4 == 4 || i4 == 7) {
                    gVar = fVar4;
                } else if (i4 != 2 && i4 != 5 && i4 != 8) {
                    gVar = k.b;
                    if (i4 != 3 && i4 != 6 && i4 != 9) {
                        gVar = fVar4;
                    }
                }
                q0 q0Var = wVar instanceof q0 ? (q0) wVar : null;
                float f2 = q0Var != null ? q0Var.b : 0.0f;
                int i7 = t0Var.f26115f;
                h5.Companion.getClass();
                n nVar = n.b;
                int i8 = RibbonData.CONTENT_MODE_TEXT;
                if (i7 == 0) {
                    i0Var.j0(-1801162405);
                    boolean z2 = !Intrinsics.e(k1Var.f26052c, b8.INSTANCE) || f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    q qVarR = r(qVarB, t0Var);
                    i2 i2VarA = g2.a(gVar, fVar, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarR);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(1361848896);
                    int i9 = 0;
                    for (Object obj : list) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        n0 n0Var = (n0) obj;
                        q0 q0Var2 = n0Var.f26073c;
                        q0Var2.getClass();
                        float f3 = q0Var2.b;
                        Float fValueOf2 = f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(f3);
                        if (fValueOf2 == null) {
                            List list3 = n0Var.b.b().r;
                            e0.Companion.getClass();
                            fValueOf2 = list3.contains(new e0(i8)) ? fValueOf : null;
                        }
                        if (fValueOf2 != null) {
                            float fFloatValue = fValueOf2.floatValue();
                            if (fFloatValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                            }
                            if (fFloatValue > Float.MAX_VALUE) {
                                fFloatValue = Float.MAX_VALUE;
                            }
                            r1Var2 = new r1(fFloatValue, z2);
                        } else {
                            r1Var2 = nVar;
                        }
                        com.swiggy.android.dw.renderer.compose.f.a(n0Var.b, n0Var.f26073c, r1Var2, CollectionsKt.k0(Integer.valueOf(i9), list2), i0Var, 0, 0);
                        i9 = i10;
                    }
                } else {
                    i0Var.j0(-1800149449);
                    boolean z3 = !Intrinsics.e(k1Var.f26053d, b8.INSTANCE) || f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    q qVarR2 = r(qVarB, t0Var);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(r13, eVar, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarR2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(1468813531);
                    int i11 = 0;
                    for (Object obj2 : list) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        n0 n0Var2 = (n0) obj2;
                        q0 q0Var3 = n0Var2.f26073c;
                        q0Var3.getClass();
                        float f4 = q0Var3.b;
                        Float fValueOf3 = f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(f4);
                        if (fValueOf3 == null) {
                            List list4 = n0Var2.b.b().r;
                            e0.Companion.getClass();
                            fValueOf3 = list4.contains(new e0(i8)) ? fValueOf : null;
                        }
                        if (fValueOf3 != null) {
                            float fFloatValue2 = fValueOf3.floatValue();
                            if (fFloatValue2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                            }
                            if (fFloatValue2 > Float.MAX_VALUE) {
                                fFloatValue2 = Float.MAX_VALUE;
                            }
                            r1Var = new r1(fFloatValue2, z3);
                        } else {
                            r1Var = nVar;
                        }
                        boolean z4 = z3;
                        com.swiggy.android.dw.renderer.compose.f.a(n0Var2.b, n0Var2.f26073c, r1Var, CollectionsKt.k0(Integer.valueOf(i11), list2), i0Var, 0, 0);
                        z3 = z4;
                        i11 = i12;
                    }
                }
                z = false;
                a1.x(i0Var, false, true, false);
            } else {
                z = false;
                i0Var.j0(-1803507214);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 6, qVar, t0Var, wVar);
        }
    }

    public static void h0(String str, String str2) {
        String strF0 = f0(str);
        if (O(5, strF0)) {
            Log.w(strF0, str2);
        }
    }

    public static final void i(in.swiggy.android.dls.compose.superbutton.y yVar, q qVar, Haptic haptic, Haptic haptic2, Haptic haptic3, Haptic haptic4, m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        Haptic haptic5;
        Haptic haptic6;
        Haptic haptic7;
        Haptic haptic8;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2030324543);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i6 = i4 | 3456;
        int i7 = i3 & 16;
        if (i7 != 0) {
            i6 = i4 | 28032;
        } else if ((i2 & 24576) == 0) {
            i6 |= i0Var.e(haptic3 == null ? -1 : haptic3.ordinal()) ? 16384 : 8192;
        }
        int i8 = i3 & 32;
        if (i8 != 0) {
            i6 |= 196608;
        } else if ((196608 & i2) == 0) {
            i6 |= i0Var.e(haptic4 != null ? haptic4.ordinal() : -1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i6 & 74899) == 74898 && i0Var.I()) {
            i0Var.c0();
            qVar2 = qVar;
            haptic8 = haptic;
            haptic5 = haptic2;
            haptic7 = haptic3;
            haptic6 = haptic4;
        } else {
            qVar2 = i5 != 0 ? n.b : qVar;
            Haptic haptic9 = Haptic.Weak;
            haptic5 = Haptic.Neutral;
            Haptic haptic10 = i7 != 0 ? haptic5 : haptic3;
            haptic6 = i8 != 0 ? haptic5 : haptic4;
            z2 z2Var = in.swiggy.android.dls.compose.theme.v.f44894a;
            i0Var.j0(369937283);
            boolean zBooleanValue = ((Boolean) i0Var.k(in.swiggy.android.dls.compose.theme.v.b)).booleanValue();
            boolean z = false;
            i0Var.s(false);
            if (zBooleanValue && Intrinsics.e(yVar.b, in.swiggy.android.dls.compose.superbutton.k.b)) {
                z = true;
            }
            androidx.compose.runtime.j.a(z2Var.a(Boolean.valueOf(z)), androidx.compose.runtime.internal.g.d(53214847, new in.swiggy.android.dls.compose.superbutton.c0(yVar, qVar2, haptic10, haptic5, haptic9, haptic6), i0Var), i0Var, 56);
            haptic7 = haptic10;
            haptic8 = haptic9;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.common.b(yVar, qVar2, haptic8, haptic5, haptic7, haptic6, i2, i3);
        }
    }

    public static void i0(String str, String str2, Throwable th) {
        String strF0 = f0(str);
        if (O(5, strF0)) {
            Log.w(strF0, str2, th);
        }
    }

    public static final Url j(String str) {
        str.getClass();
        io.ktor.http.y yVar = new io.ktor.http.y();
        io.ktor.http.z.b(yVar, str);
        return yVar.b();
    }

    public static final void k(View view) {
        View viewFindViewById = view.findViewById(in.swiggy.android.mxn.k.gradientOverlay);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(null);
            viewFindViewById.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            androidx.work.impl.utils.a.f(viewFindViewById, false);
        }
    }

    public static final int l(int i2, Float f2) {
        if (f2 == null || Math.abs(f2.floatValue()) > Float.MAX_VALUE) {
            return i2;
        }
        return androidx.core.graphics.b.e(i2, kotlin.math.c.b((i2 >>> 24) * kotlin.ranges.r.c(f2.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)));
    }

    public static final androidx.compose.ui.graphics.painter.c m(coil3.j jVar, Context context, int i2) {
        if (jVar instanceof coil3.a) {
            return in.swiggy.android.widget.list.label.di.a.b(new androidx.compose.ui.graphics.i(((coil3.a) jVar).f13451a), i2);
        }
        return jVar instanceof coil3.e ? new com.google.accompanist.drawablepainter.c(in.swiggy.android.listingkit.e.m(jVar, context.getResources()).mutate()) : new coil3.compose.o(jVar);
    }

    public static final void n(Throwable th, Function0 function0) {
        g0(th, function0);
    }

    public static BigInteger o(BigInteger bigInteger, BigInteger bigInteger2, int i2) {
        boolean z = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i2 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i2);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(org.bouncycastle.math.ec.a.b);
        }
        return z ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }

    public static boolean p(Map map) {
        return map.containsKey("swiggylytics");
    }

    public static final void q(ICartServiceProvider iCartServiceProvider, List list) {
        list.getClass();
        if (iCartServiceProvider == null || list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList<MroCartEntry> arrayList = new ArrayList();
        for (Object obj : list) {
            MroCartEntry mroCartEntry = (MroCartEntry) obj;
            if (hashSet.add(new Pair(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()))) {
                arrayList.add(obj);
            }
        }
        for (MroCartEntry mroCartEntry2 : arrayList) {
            String strU = U(mroCartEntry2);
            if (strU != null) {
                iCartServiceProvider.clearFoodCart(new CartServiceProviderContext(strU, mroCartEntry2.getContext().getScope()));
            }
        }
    }

    public static final q r(q qVar, t0 t0Var) {
        boolean z;
        n0 n0Var;
        int i2 = t0Var.f26115f;
        List list = t0Var.f26114e;
        h5.Companion.getClass();
        boolean z2 = false;
        boolean z3 = i2 == 0;
        k1 k1Var = t0Var.f26113d;
        c8 c8Var = z3 ? k1Var.f26053d : k1Var.f26052c;
        List list2 = list;
        boolean z4 = list2 instanceof Collection;
        if (!z4 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                n0 n0Var2 = (n0) it.next();
                if (Intrinsics.e(z3 ? n0Var2.b.b().f26053d : n0Var2.b.b().f26052c, z7.INSTANCE)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!Intrinsics.e(c8Var, b8.INSTANCE) || !z) {
            return qVar;
        }
        if (!z4 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                n0Var = (n0) it2.next();
            } while (Intrinsics.e(z3 ? n0Var.b.b().f26053d : n0Var.b.b().f26052c, z7.INSTANCE));
        } else {
            z2 = true;
            break;
        }
        if (z2 && z3) {
            return n2.c(qVar, 1.0f);
        }
        if (z2) {
            return n2.e(qVar, 1.0f);
        }
        return z3 ? androidx.compose.foundation.layout.n1.e(qVar, IntrinsicSize.Max) : androidx.compose.foundation.layout.n1.i(qVar, IntrinsicSize.Max);
    }

    public static void s(String str, String str2) {
        String strF0 = f0(str);
        if (O(3, strF0)) {
            Log.d(strF0, str2);
        }
    }

    public static void t() {
        ComposeView composeView = b;
        if (composeView != null) {
            b = null;
            ViewParent parent = composeView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                return;
            }
            viewGroup.post(new in.swiggy.android.commonsui.bindingadapters.b(8, composeView, viewGroup));
        }
    }

    public static void u(String str, String str2) {
        String strF0 = f0(str);
        if (O(6, strF0)) {
            Log.e(strF0, str2);
        }
    }

    public static void v(String str, String str2, Throwable th) {
        String strF0 = f0(str);
        if (O(6, strF0)) {
            Log.e(strF0, str2, th);
        }
    }

    public static final void w(q1 q1Var, FragmentTransitionType fragmentTransitionType) {
        fragmentTransitionType.getClass();
        if (q1Var != null) {
            switch (in.swiggy.android.commonsui.extensions.c.f32261a[fragmentTransitionType.ordinal()]) {
                case 1:
                    q1Var.k(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_in_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_current_activity);
                    break;
                case 2:
                    int i2 = in.swiggy.android.commonsui.ui.b.activity_slide_up;
                    int i3 = in.swiggy.android.commonsui.ui.b.activity_slide_down;
                    q1Var.k(i2, i3, i2, i3);
                    break;
                case 3:
                    int i4 = in.swiggy.android.commonsui.ui.b.fragment_fade_in;
                    int i5 = in.swiggy.android.commonsui.ui.b.activity_slide_down;
                    q1Var.k(i4, i5, i4, i5);
                    break;
                case 4:
                    int i6 = in.swiggy.android.commonsui.ui.b.fragment_fade_in;
                    int i7 = in.swiggy.android.commonsui.ui.b.fragment_fade_out;
                    q1Var.k(i6, i7, i6, i7);
                    break;
                case 5:
                    q1Var.k(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_in_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_current_activity);
                    break;
                case 6:
                    break;
                default:
                    p.j();
                    break;
            }
        }
    }

    public static boolean x(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static o1 y(Set set, com.google.common.base.m mVar) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof o1)) {
                return new p1(set2, mVar);
            }
            o1 o1Var = (o1) set2;
            return new p1((SortedSet) o1Var.f23070a, com.google.common.base.n.a(o1Var.b, mVar));
        }
        if (!(set instanceof o1)) {
            set.getClass();
            return new o1(set, mVar);
        }
        o1 o1Var2 = (o1) set;
        return new o1(o1Var2.f23070a, com.google.common.base.n.a(o1Var2.b, mVar));
    }

    public static RectF z(PointF pointF, float f2, float f3) {
        float f4 = pointF.x;
        float f5 = f2 / 2.0f;
        float f6 = pointF.y;
        float f7 = f3 / 2.0f;
        return new RectF(f4 - f5, f6 - f7, f4 + f5, f6 + f7);
    }
}
