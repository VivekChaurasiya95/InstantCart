package in.swiggy.android.dodineoutwidgets.di;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.core.impl.utils.executor.d;
import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.material.h3;
import androidx.compose.material.i3;
import androidx.compose.material.q3;
import androidx.compose.material.v1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.e0;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.google.android.gms.ads.y;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import com.newrelic.agent.android.util.Streams;
import com.payu.payuanalytics.analytics.factory.AnalyticsFactory;
import com.payu.payuanalytics.analytics.model.AnalyticsType;
import com.payu.payuanalytics.analytics.model.PayUAnalytics;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dlsutils.g;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.services.EdmPostFeedbackWorker;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.widget.label.compose.LabelHorizontalPlacement;
import in.swiggy.android.widget.label.compose.c;
import in.swiggy.android.widget.label.compose.f;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final defpackage.a f46549a = new defpackage.a(3);
    public static PayUAnalytics b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Activity f46550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f46551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f46552e;

    public static final boolean A(Fragment fragment) {
        return (fragment.isRemoving() || fragment.getActivity() == null || fragment.isDetached() || !fragment.isAdded() || fragment.getView() == null) ? false : true;
    }

    public static boolean B(String str) {
        return str != null && (StringsKt.K(str, "http", false) || StringsKt.K(str, "swiggy://", false) || StringsKt.K(str, "swiggydiners://", false) || StringsKt.K(str, "swiggyirctc://", false) || StringsKt.K(str, "toing://", false));
    }

    public static d C() {
        if (i.f1564a != null) {
            return i.f1564a;
        }
        synchronized (i.class) {
            try {
                if (i.f1564a == null) {
                    i.f1564a = new d(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i.f1564a;
    }

    public static final int D(Fragment fragment) {
        int size;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        List<Fragment> fragments2;
        fragment.getClass();
        FragmentManager fragmentManagerJ = J(fragment);
        int size2 = 0;
        if (fragmentManagerJ == null || (fragments2 = fragmentManagerJ.getFragments()) == null) {
            size = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : fragments2) {
                Fragment fragment2 = (Fragment) obj;
                if ((fragment2 instanceof DialogFragment) && ((DialogFragment) fragment2).isVisible()) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : fragments) {
                Fragment fragment3 = (Fragment) obj2;
                if ((fragment3 instanceof DialogFragment) && ((DialogFragment) fragment3).isVisible()) {
                    arrayList2.add(obj2);
                }
            }
            size2 = arrayList2.size();
        }
        return size + size2;
    }

    public static void E(com.google.android.exoplayer2.text.a aVar) {
        aVar.f18989k = -3.4028235E38f;
        aVar.f18988j = Integer.MIN_VALUE;
        CharSequence charSequence = aVar.f18980a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                aVar.f18980a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = aVar.f18980a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static final void F(AppCompatImageView appCompatImageView, e eVar, int i2, int i3, Function0 function0) {
        appCompatImageView.getClass();
        eVar.getClass();
        eVar.f45174c.a(eVar.b.b(i2, i3, eVar.f45173a), appCompatImageView, new in.swiggy.android.composer.feature.settings.ui.d(function0));
    }

    public static /* synthetic */ void G(AppCompatImageView appCompatImageView, e eVar, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        F(appCompatImageView, eVar, i2, i3, null);
    }

    public static Integer H(in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar, k kVar, ThemeType themeType) {
        CtaMetaInfo meta;
        String ctaBgColor;
        int i2;
        CTA ctaC = aVar.c();
        if (ctaC == null || (meta = ctaC.getMeta()) == null || (ctaBgColor = meta.getCtaBgColor()) == null) {
            return null;
        }
        int iF = in.swiggy.android.dlsutils.e.f(ctaBgColor, "button_background_primary");
        int i3 = g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = q.Theme_Swiggy_Dineout_Light;
        }
        return Integer.valueOf(kVar.t(iF, i2));
    }

    public static float I(float f2, int i2, int i3, int i4) {
        float f3;
        if (f2 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i2 == 0) {
            f3 = i4;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    return -3.4028235E38f;
                }
                return f2;
            }
            f3 = i3;
        }
        return f2 * f3;
    }

    public static final FragmentManager J(Fragment fragment) {
        fragment.getClass();
        if (fragment.isAdded()) {
            return fragment.getChildFragmentManager();
        }
        return null;
    }

    public static final float K(float f2) {
        Float fValueOf = Float.valueOf(f2);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(f2) > Float.MAX_VALUE || fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        return fValueOf != null ? fValueOf.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final void L(BaseBottomSheetDialogFragment baseBottomSheetDialogFragment) {
        Object failure;
        if (baseBottomSheetDialogFragment.isAdded()) {
            try {
                kotlin.k kVar = Result.b;
                failure = h.s(baseBottomSheetDialogFragment);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            androidx.navigation.q qVar = (androidx.navigation.q) failure;
            if (qVar == null) {
                return;
            }
            NavigationController.navigateUp(qVar);
        }
    }

    public static final void M(DialogFragment dialogFragment, FragmentManager fragmentManager, String str, boolean z) {
        if (!h(fragmentManager) || fragmentManager == null) {
            return;
        }
        if (z && dialogFragment.isVisible()) {
            return;
        }
        try {
            if (!z) {
                dialogFragment.show(fragmentManager, str);
                return;
            }
            q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
            if (dialogFragment.isAdded()) {
                q1VarBeginTransaction.n(dialogFragment);
            } else {
                q1VarBeginTransaction.g(0, dialogFragment, str, 1);
            }
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        } catch (WindowManager.BadTokenException unused) {
            if (dialogFragment.isAdded()) {
                dialogFragment.dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (dialogFragment.isAdded()) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    public static final void O(DialogFragment dialogFragment, FragmentManager fragmentManager, String str) {
        fragmentManager.getClass();
        str.getClass();
        M(dialogFragment, fragmentManager, str, true);
    }

    public static final void P(DlsTextView dlsTextView, TextStyleV2 textStyleV2) {
        dlsTextView.getClass();
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
    }

    public static void Q(Object obj, EdmPostableRating edmPostableRating) {
        edmPostableRating.getClass();
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EdmPostFeedbackWorker.edmPostableFeedback", m.t().c(edmPostableRating));
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        t tVar = new t(EdmPostFeedbackWorker.class);
        tVar.f12388c.f12657e = gVar;
        tVar.f12388c.f12662j = eVar;
        u uVar = (u) tVar.b();
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.APPEND_OR_REPLACE;
        existingWorkPolicy.getClass();
        if (obj instanceof p) {
            ((p) obj).b("EdmPostFeedbackWorker", existingWorkPolicy, uVar);
        } else if (obj instanceof e0) {
            ((e0) obj).c("EdmPostFeedbackWorker", existingWorkPolicy, uVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0201  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    public static final f R(LabelEntity labelEntity, String str, BusinessLine businessLine) {
        TextStyle textStyleL;
        TextStyle textStyleValueOf;
        boolean z;
        TextColor textColor;
        float fIntValue;
        String string;
        Integer intOrNull;
        TextColor textColorG;
        businessLine.getClass();
        SearchLabel data = labelEntity.getData();
        LabelFont fontName = data.getFontName();
        switch (in.swiggy.android.widget.label.compose.factory.d.f74586a[fontName.ordinal()]) {
            case 1:
                textStyleL = TextStyle.BODY1_REGULAR;
                break;
            case 2:
                textStyleL = TextStyle.BODY1_MEDIUM;
                break;
            case 3:
                textStyleL = TextStyle.BODY1_BOLD;
                break;
            case 4:
                textStyleL = TextStyle.BODY2_REGULAR;
                break;
            case 5:
                textStyleL = TextStyle.BODY2_MEDIUM;
                break;
            case 6:
                textStyleL = TextStyle.BODY2_BOLD;
                break;
            case 7:
                textStyleL = TextStyle.BODY3_REGULAR;
                break;
            case 8:
                textStyleL = TextStyle.BODY3_MEDIUM;
                break;
            case 9:
                textStyleL = TextStyle.BODY3_BOLD;
                break;
            case 10:
                textStyleL = TextStyle.BODY1_BOLD;
                break;
            case 11:
                textStyleL = TextStyle.BODY3_BOLD;
                break;
            case 12:
                textStyleL = TextStyle.SUBHEADER1_BOLD;
                break;
            case 13:
                textStyleL = TextStyle.SUBHEADER1_REGULAR;
                break;
            case 14:
                textStyleL = TextStyle.SUBHEADER1_BOLD;
                break;
            case 15:
                textStyleL = TextStyle.SUBHEADER1_REGULAR;
                break;
            case 16:
                textStyleL = TextStyle.SUBHEADER1_BOLD;
                break;
            case 17:
                textStyleL = TextStyle.HEADER1;
                break;
            case 18:
                textStyleL = TextStyle.HEADER1;
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                textStyleL = TextStyle.HEADER1;
                break;
            case 20:
                textStyleL = TextStyle.HEADER1;
                break;
            case 21:
                textStyleL = TextStyle.HEADER2;
                break;
            case 22:
                textStyleL = TextStyle.HEADER2;
                break;
            case 23:
                textStyleL = TextStyle.HEADER2;
                break;
            case 24:
                textStyleL = TextStyle.HEADER3;
                break;
            case 25:
                textStyleL = TextStyle.HEADER4;
                break;
            case 26:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case 28:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case 29:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case 30:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case 31:
                textStyleL = TextStyle.ALL_CAPS1;
                break;
            case 32:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 33:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 34:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 36:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 37:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 38:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            case 39:
                textStyleL = TextStyle.CAPTION_TEXT;
                break;
            default:
                textStyleL = in.swiggy.android.widget.clustercard.di.a.L(in.swiggy.android.instamart_widgets.di.b.Z(fontName, null));
                break;
        }
        TextStyle textStyle = textStyleL;
        try {
            textStyleValueOf = TextStyle.valueOf(x.t(textStyle.toString(), "REGULAR", "BOLD", false));
        } catch (IllegalArgumentException unused) {
            textStyleValueOf = textStyle;
        }
        textStyle.getClass();
        switch (in.swiggy.android.dls.compose.utils.i.f44962a[textStyle.ordinal()]) {
            case 23:
            case 24:
            case 25:
            case 26:
            case 30:
            case 33:
            case 34:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
                z = true;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
            case 29:
            case 31:
            case 32:
            default:
                z = false;
                break;
        }
        int iF = in.swiggy.android.dlsutils.e.f(data.getTextColorString(), "button_background_primary");
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(iF, textColor2);
        String highlightedColor = data.getHighlightedColor();
        if (highlightedColor == null) {
            textColor = textColorG2;
        } else {
            if (highlightedColor.length() <= 0) {
                highlightedColor = null;
            }
            if (highlightedColor == null || (textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(highlightedColor, "button_background_primary"), textColor2)) == null) {
                textColor = textColorG2;
            } else {
                textColor = textColorG;
            }
        }
        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
        String text = data.getText();
        String strF = in.swiggy.android.commons.utils.p.f(data.getPreString());
        if (strF == null) {
            strF = "{{";
        }
        String strF2 = in.swiggy.android.commons.utils.p.f(data.getPostString());
        if (strF2 == null) {
            strF2 = "}}";
        }
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, text, strF, strF2);
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            in.swiggy.android.widget.label.compose.e eVar = hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e ? new in.swiggy.android.widget.label.compose.e(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a(), false) : hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a ? new in.swiggy.android.widget.label.compose.e(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a(), true) : null;
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        kotlinx.collections.immutable.implementations.immutableList.a aVarL0 = org.slf4j.helpers.g.l0(arrayList);
        String text2 = data.getText();
        boolean highlightedTextUnderlined = data.getHighlightedTextUnderlined();
        LabelHorizontalPlacement labelHorizontalPlacement = data.getAlignment() == LabelAlignment.CenterAlignment ? LabelHorizontalPlacement.CENTER : LabelHorizontalPlacement.START;
        in.swiggy.android.widget.label.compose.d dVarS = S(data.getMargin());
        in.swiggy.android.widget.label.compose.d dVarS2 = S(data.getPadding());
        String backgroundColorString = data.getBackgroundColorString();
        boolean zH = in.swiggy.android.dlsutils.e.h(backgroundColorString);
        in.swiggy.android.widget.label.compose.b bVar = in.swiggy.android.widget.label.compose.b.f74562a;
        c aVar = zH ? bVar : new in.swiggy.android.widget.label.compose.a(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(backgroundColorString, "button_background_primary"), TextColor.COLOR_BACKGROUND_PRIMARY));
        String borderColorString = data.getBorderColorString();
        c aVar2 = in.swiggy.android.dlsutils.e.h(borderColorString) ? bVar : new in.swiggy.android.widget.label.compose.a(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(borderColorString, "button_background_primary"), TextColor.COLOR_BACKGROUND_PRIMARY));
        float fK = K(data.getBorderWidth());
        float fK2 = K(data.getBorderRadius());
        int maxLines = data.getMaxLines();
        boolean showDivider = data.getShowDivider();
        String iconUrl = data.getIconUrl();
        String str2 = (iconUrl == null || StringsKt.T(iconUrl)) ? null : iconUrl;
        String iconSize = data.getIconSize();
        if (iconSize == null || (string = StringsKt.u0(iconSize).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) {
            fIntValue = 14.0f;
        } else {
            if (intOrNull.intValue() <= 0) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                fIntValue = intOrNull.intValue();
            } else {
                fIntValue = 14.0f;
            }
        }
        float f2 = fIntValue;
        boolean zE = Intrinsics.e(data.getShowLeadingDivider(), Boolean.TRUE);
        TextColor textColorG3 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(data.getLeadingDividerColor(), "divider_color"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        CTA cta = data.getCta();
        String link = cta != null ? cta.getLink() : null;
        return new f(str, businessLine, aVarL0, text2, textStyle, textStyleValueOf, z, textColorG2, textColor, highlightedTextUnderlined, labelHorizontalPlacement, dVarS, dVarS2, aVar, aVar2, fK, fK2, maxLines, showDivider, str2, f2, zE, textColorG3, !(link == null || link.length() == 0));
    }

    public static final in.swiggy.android.widget.label.compose.d S(LabelSpacing labelSpacing) {
        return new in.swiggy.android.widget.label.compose.d(K(labelSpacing.getLeft()), K(labelSpacing.getTop()), K(labelSpacing.getRight()), K(labelSpacing.getBottom()));
    }

    public static String T(int i2) {
        if (i2 == 0) {
            return "Clamp";
        }
        if (i2 == 1) {
            return "Repeated";
        }
        if (i2 == 2) {
            return "Mirror";
        }
        return i2 == 3 ? "Decal" : "Unknown";
    }

    public static final void U(ViewPager2 viewPager2, int i2) {
        w1 w1VarL;
        View view;
        View childAt = viewPager2.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (w1VarL = recyclerView.L(i2)) == null || (view = w1VarL.f11577a) == null) {
            return;
        }
        view.post(new in.swiggy.android.splashrevamped.helper.e(3, view, viewPager2));
    }

    public static final void a(final List list, final in.swiggy.android.composer.feature.manageAddress.state.f fVar, final in.swiggy.android.composer.feature.manageAddress.state.e eVar, final in.swiggy.android.composer.feature.manageAddress.state.g gVar, final in.swiggy.android.composer.feature.manageAddress.state.a aVar, final y2 y2Var, final y2 y2Var2, final y2 y2Var3, final y2 y2Var4, final in.swiggy.android.composer.feature.manageAddress.state.d dVar, final y2 y2Var5, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        list.getClass();
        y2Var3.getClass();
        y2Var4.getClass();
        y2Var5.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(933984725);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.g(fVar) ? 32 : 16) | (i0Var2.g(eVar) ? 256 : 128) | (i0Var2.g(gVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(aVar) ? 16384 : 8192) | (i0Var2.g(y2Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(y2Var2) ? 1048576 : 524288) | (i0Var2.g(y2Var3) ? 8388608 : 4194304) | (i0Var2.g(y2Var4) ? 67108864 : 33554432) | (i0Var2.g(dVar) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, ((306783379 & i3) == 306783378 && ((i0Var2.g(y2Var5) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            final i3 i3VarD = h3.d(i0Var2);
            i0Var = i0Var2;
            h3.a(n2.w(n2.e(n.b, 1.0f), null, 3), i3VarD, null, null, androidx.compose.runtime.internal.g.d(-513895492, new v(i3VarD, 17), i0Var2), null, 0, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0L, 0L, 0L, 0L, androidx.compose.runtime.internal.g.d(-208729129, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.manageAddress.a
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    u0 u0Var;
                    List list2;
                    in.swiggy.android.composer.feature.manageAddress.state.a aVar2;
                    w0 w0Var;
                    int i4;
                    in.swiggy.android.composer.feature.manageAddress.state.c cVar;
                    a2 a2Var = (a2) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    a2Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(a2Var) ? 4 : 2;
                    }
                    final int i5 = 0;
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int i6 = iIntValue;
                        d0 d0VarA = g0.a(0, 0, i0Var3, 3);
                        y2 y2Var6 = y2Var5;
                        boolean zBooleanValue = ((Boolean) y2Var6.getValue()).booleanValue();
                        u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
                        List list3 = list;
                        in.swiggy.android.composer.feature.manageAddress.state.a aVar3 = aVar;
                        w0 w0Var2 = l.f6605a;
                        if (zBooleanValue) {
                            u0Var = u0Var2;
                            list2 = list3;
                            aVar2 = aVar3;
                            w0Var = w0Var2;
                            i4 = 859433643;
                            i0Var3.j0(859433643);
                        } else {
                            i0Var3.j0(863329630);
                            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.w(n2.e(n.b, 1.0f), null, 3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.white), u0Var2);
                            in.swiggy.android.composer.feature.manageAddress.state.g gVar2 = gVar;
                            boolean zG = i0Var3.g(gVar2);
                            in.swiggy.android.composer.feature.manageAddress.state.e eVar2 = eVar;
                            boolean zG2 = zG | i0Var3.g(eVar2) | i0Var3.i(list3) | i0Var3.g(aVar3);
                            Object objU = i0Var3.U();
                            if (zG2 || objU == w0Var2) {
                                list2 = list3;
                                objU = new androidx.compose.animation.core.a(gVar2, eVar2, list2, aVar3, 14);
                                aVar2 = aVar3;
                                i0Var3.t0(objU);
                            } else {
                                list2 = list3;
                                aVar2 = aVar3;
                            }
                            w0Var = w0Var2;
                            u0Var = u0Var2;
                            i4 = 859433643;
                            s.a(qVarD, d0VarA, a2Var, null, null, null, false, null, (Function1) objU, i0Var3, (i6 << 6) & 896, 504);
                        }
                        i0Var3.s(false);
                        if (((Boolean) y2Var6.getValue()).booleanValue()) {
                            i0Var3.j0(864943738);
                            k0 k0Var = n2.f3607c;
                            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var3, 48);
                            int iHashCode = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            androidx.compose.ui.q qVarD2 = j.d(i0Var3, k0Var);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function0);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            in.swiggy.android.composer.feature.manageAddress.ui.c.b(com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d, 1.0f, true), dVar, i0Var3, 0);
                            if (aVar2 == null) {
                                i0Var3.j0(1356524862);
                            } else {
                                i0Var3.j0(1356524863);
                                in.swiggy.android.dish.dishviewmodels.s.b(aVar2, i0Var3, 0);
                            }
                            i0Var3.s(false);
                            i0Var3.s(true);
                        } else {
                            i0Var3.j0(i4);
                        }
                        i0Var3.s(false);
                        Object objU2 = i0Var3.U();
                        w0 w0Var3 = w0Var;
                        if (objU2 == w0Var3) {
                            objU2 = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0VarA, 13));
                            i0Var3.t0(objU2);
                        }
                        y2 y2Var7 = (y2) objU2;
                        List list4 = list2;
                        if (list4 == null || list4.isEmpty()) {
                            i0Var3.j0(i4);
                        } else {
                            i0Var3.j0(865748591);
                            if (((Boolean) y2Var7.getValue()).booleanValue()) {
                                i0Var3.j0(i4);
                            } else {
                                i0Var3.j0(865783838);
                                k0 k0Var2 = n2.f3607c;
                                z0 z0VarD = r.d(androidx.compose.ui.b.f6884g, false);
                                int iHashCode2 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                androidx.compose.ui.q qVarD3 = j.d(i0Var3, k0Var2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function1 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function1);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var3, qVarD3, androidx.compose.ui.node.f.f7794d);
                                if (aVar2 == null) {
                                    i0Var3.j0(1040925402);
                                } else {
                                    i0Var3.j0(1040925403);
                                    in.swiggy.android.dish.dishviewmodels.s.b(aVar2, i0Var3, 0);
                                }
                                i0Var3.s(false);
                                i0Var3.s(true);
                            }
                            i0Var3.s(false);
                        }
                        i0Var3.s(false);
                        final in.swiggy.android.composer.feature.manageAddress.state.f fVar2 = fVar;
                        if (fVar2 == null) {
                            i0Var3.j0(866296701);
                        } else {
                            i0Var3.j0(866296702);
                            int i7 = fVar2.f37987a;
                            y2 y2Var8 = fVar2.b;
                            y2 y2Var9 = fVar2.f37988c;
                            String str = fVar2.f37989d;
                            String str2 = fVar2.f37990e;
                            boolean zG3 = i0Var3.g(fVar2);
                            Object objU3 = i0Var3.U();
                            if (zG3 || objU3 == w0Var3) {
                                objU3 = new Function0() { // from class: in.swiggy.android.composer.feature.manageAddress.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i8 = i5;
                                        in.swiggy.android.composer.feature.manageAddress.state.f fVar3 = fVar2;
                                        switch (i8) {
                                            case 0:
                                                fVar3.f37991f.invoke();
                                                break;
                                            default:
                                                fVar3.f37993h.invoke();
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU3);
                            }
                            Function0 function2 = (Function0) objU3;
                            String str3 = fVar2.f37992g;
                            boolean zG4 = i0Var3.g(fVar2);
                            Object objU4 = i0Var3.U();
                            if (zG4 || objU4 == w0Var3) {
                                final int i8 = 1;
                                objU4 = new Function0() { // from class: in.swiggy.android.composer.feature.manageAddress.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i9 = i8;
                                        in.swiggy.android.composer.feature.manageAddress.state.f fVar3 = fVar2;
                                        switch (i9) {
                                            case 0:
                                                fVar3.f37991f.invoke();
                                                break;
                                            default:
                                                fVar3.f37993h.invoke();
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU4);
                            }
                            in.swiggy.android.composer.common.g.h(i7, y2Var8, y2Var9, str, str2, function2, str3, (Function0) objU4, fVar2.f37994i, fVar2.f37995j, i0Var3, 0);
                        }
                        i0Var3.s(false);
                        i3 i3Var = i3VarD;
                        in.swiggy.android.menu.header.s.c(i3Var.f5655a, i0Var3, 0);
                        y2 y2Var10 = y2Var;
                        in.swiggy.android.composer.feature.manageAddress.state.h hVar = y2Var10 != null ? (in.swiggy.android.composer.feature.manageAddress.state.h) y2Var10.getValue() : null;
                        if (hVar == null) {
                            i0Var3.j0(867085093);
                            i0Var3.s(false);
                            cVar = null;
                        } else {
                            i0Var3.j0(867085094);
                            q3 q3Var = i3Var.f5655a;
                            boolean zG5 = i0Var3.g(i3Var) | i0Var3.g(hVar);
                            Object objU5 = i0Var3.U();
                            if (zG5 || objU5 == w0Var3) {
                                cVar = null;
                                objU5 = new AddressScreenKt$AddressScreen$2$5$1$1(i3Var, hVar, null);
                                i0Var3.t0(objU5);
                            } else {
                                cVar = null;
                            }
                            androidx.compose.runtime.j.g(i0Var3, q3Var, (Function2) objU5);
                            i0Var3.s(false);
                        }
                        y2 y2Var11 = y2Var2;
                        in.swiggy.android.composer.feature.manageAddress.state.c cVar2 = y2Var11 != null ? (in.swiggy.android.composer.feature.manageAddress.state.c) y2Var11.getValue() : cVar;
                        if (cVar2 == null) {
                            i0Var3.j0(867628709);
                        } else {
                            i0Var3.j0(867628710);
                            in.swiggy.android.instamart_widgets.di.a.c(cVar2, i0Var3, 0);
                        }
                        i0Var3.s(false);
                        y2 y2Var12 = y2Var3;
                        Boolean bool = y2Var12 != null ? (Boolean) y2Var12.getValue() : cVar;
                        if (bool == 0) {
                            i0Var3.j0(867831666);
                        } else {
                            i0Var3.j0(867831667);
                            if (bool.booleanValue()) {
                                i0Var3.j0(-157565485);
                                androidx.compose.ui.q qVarD4 = androidx.compose.foundation.p.d(n2.f3607c, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.white50), u0Var);
                                z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                                int iHashCode3 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                                androidx.compose.ui.q qVarD5 = j.d(i0Var3, qVarD4);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function3 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function3);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, z0VarD2, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var3, kVarM3, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var3, qVarD5, androidx.compose.ui.node.f.f7794d);
                                in.swiggy.android.composer.common.g.b(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.transparent)), new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.orange100))), i0Var3, 390);
                                i0Var3.s(true);
                            } else {
                                i0Var3.j0(-165988185);
                            }
                            i0Var3.s(false);
                        }
                        i0Var3.s(false);
                        y2 y2Var13 = y2Var4;
                        Boolean bool2 = y2Var13 != null ? (Boolean) y2Var13.getValue() : cVar;
                        if (bool2 == 0) {
                            i0Var3.j0(868600001);
                        } else {
                            i0Var3.j0(868600002);
                            if (bool2.booleanValue()) {
                                i0Var3.j0(1944251683);
                                in.swiggy.android.foodcartcommons.services.c.a(in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 2000, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.blackGrape0), i0Var3), i0Var3, 0);
                            } else {
                                i0Var3.j0(1935060648);
                            }
                            i0Var3.s(false);
                        }
                        i0Var3.s(false);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 24582);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.e(list, fVar, eVar, gVar, aVar, y2Var, y2Var2, y2Var3, y2Var4, dVar, y2Var5, i2);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, d0 d0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        d0Var.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-988478661);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(d0Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0Var, i4));
                i0Var.t0(objU);
            }
            y2 y2Var = (y2) objU;
            boolean zD = i0Var.d(((Number) y2Var.getValue()).floatValue());
            Object objU2 = i0Var.U();
            if (zD || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new in.swiggy.address.requestAddress.ui.d(y2Var, i4));
                i0Var.t0(objU2);
            }
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            kotlin.jvm.internal.u.b(qVar, null, androidx.compose.ui.graphics.a0.c(((Number) y2Var.getValue()).floatValue(), androidx.compose.ui.graphics.a0.f7009e, 14), 0L, null, ((Number) ((y2) objU2).getValue()).floatValue(), androidx.compose.runtime.internal.g.d(823239295, new in.swiggy.address.requestAddress.ui.common.a(z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3698g, i0Var).d(), function0, y2Var), i0Var), i0Var, (i3 & 14) | 1572864, 26);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(qVar, d0Var, function0, i2, 16);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, float f2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(377262981);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            n nVar = n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 36.0f);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new v1(6, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = j.d(i0Var, qVarV);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarA = w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
            b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Back", qVarA, null, false, i0Var, 48, 24);
            i0Var.s(true);
            n1.a(i0Var, n2.s(nVar, 10.0f));
            com.facebook.internal.x.g("Share Address", TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, y.j(new r1(1.0f, true), f2), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a((Object) qVar, f2, function0, i2, 1);
        }
    }

    public static JSONObject d(Activity activity) throws JSONException {
        Context applicationContext;
        JSONObject jSONObject = new JSONObject();
        String str = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT).format(new Date());
        str.getClass();
        jSONObject.put("ts", str);
        String packageName = null;
        StackTraceElement stackTraceElement = null;
        for (StackTraceElement stackTraceElement2 : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement2.getClassName();
            className.getClass();
            if (x.x(className, "com.payu", false)) {
                stackTraceElement = stackTraceElement2;
            }
        }
        jSONObject.put(PayU3DS2Constants.SDK_INTEGRATION, stackTraceElement != null ? stackTraceElement.getClassName() : null);
        jSONObject.put("SDK version", "1.1.3");
        Activity activity2 = f46550c;
        if (activity2 != null && (applicationContext = activity2.getApplicationContext()) != null) {
            packageName = applicationContext.getPackageName();
        }
        jSONObject.put("application_version", packageName);
        jSONObject.put(PayU3DS2Constants.THREEDS_LOGGING_SDK, "com.payu.threeDS2 1.1.3");
        jSONObject.put("txnid", in.swiggy.android.commons.utils.c.b);
        jSONObject.put("merchant_key", in.swiggy.android.commons.utils.c.f31943a);
        String str2 = Build.MANUFACTURER + '_' + Build.MODEL;
        int i2 = Build.VERSION.SDK_INT;
        try {
            Object systemService = activity.getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j2 = memoryInfo.totalMem / FileUtils.ONE_MB;
            Object systemService2 = activity.getSystemService("activity");
            if (systemService2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService2).getMemoryInfo(memoryInfo2);
            jSONObject.put(PayU3DS2Constants.THREEDS_DEVICE_DETAILS, str2 + '_' + i2 + '_' + (((memoryInfo2.availMem / FileUtils.ONE_MB) * 100) / j2) + '%');
            return jSONObject;
        } catch (Exception unused) {
            jSONObject.put(PayU3DS2Constants.THREEDS_DEVICE_DETAILS, str2 + '_' + i2);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(long j2, Activity activity, String str, String str2) throws JSONException {
        activity.getClass();
        str2.getClass();
        if (b == null) {
            f46550c = activity;
            b = (PayUAnalytics) new AnalyticsFactory(activity, null, 2, 0 == true ? 1 : 0).getAnalyticsClass(AnalyticsType.PAYU_ANALYTICS);
        }
        JSONObject jSONObjectD = d(activity);
        jSONObjectD.put("event_key", str);
        jSONObjectD.put("event_value", str2);
        jSONObjectD.put(PayU3DS2Constants.PAYU_SDK_TIME, String.valueOf(j2));
        PayUAnalytics payUAnalytics = b;
        if (payUAnalytics != null) {
            String string = JSONObjectInstrumentation.toString(jSONObjectD);
            string.getClass();
            payUAnalytics.log(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(Activity activity, String str, String str2) throws JSONException {
        if (b == null) {
            f46550c = activity;
            b = (PayUAnalytics) new AnalyticsFactory(activity, null, 2, 0 == true ? 1 : 0).getAnalyticsClass(AnalyticsType.PAYU_ANALYTICS);
        }
        JSONObject jSONObjectD = d(activity);
        jSONObjectD.put("event_key", str);
        jSONObjectD.put("event_value", str2);
        PayUAnalytics payUAnalytics = b;
        if (payUAnalytics != null) {
            String string = JSONObjectInstrumentation.toString(jSONObjectD);
            string.getClass();
            payUAnalytics.log(string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0178  */
    public static DinersoneRestaurantEntity g(DinersoneRestaurantEntity dinersoneRestaurantEntity, DinersoneSectionType dinersoneSectionType, String str, int i2, AnalyticsData analyticsData, HashMap map, String str2) {
        String id;
        String strM;
        String context;
        String impressionObjectName;
        String strConcat;
        boolean z;
        String clickObjectName;
        String strConcat2;
        String value;
        String strValueOf;
        Map<String, String> mapE;
        String text;
        LocalOfferPresentationV2 vendorOffer;
        String title;
        LocalOfferPresentationV2 vendorOffer2;
        String subtitle;
        LocalOfferPresentationV2 vendorOffer3;
        String subtext;
        String distanceString;
        String screenName;
        dinersoneSectionType.getClass();
        str.getClass();
        String str3 = str2 == null ? "" : str2;
        AnalyticsData analyticsData2 = dinersoneRestaurantEntity.getAnalyticsData();
        String str4 = (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? str : screenName;
        AnalyticsData analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData3 == null || (id = analyticsData3.getValue()) == null) {
            id = dinersoneRestaurantEntity.getData().getId();
        }
        String str5 = id;
        AnalyticsData analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData4 == null || (strM = analyticsData4.getContext()) == null) {
            String str6 = "{}";
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                AnalyticsData analyticsData5 = dinersoneRestaurantEntity.getAnalyticsData();
                if (analyticsData5 == null || (context = analyticsData5.getContext()) == null) {
                    context = "{}";
                }
                JSONObject jSONObject = new JSONObject(context);
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.getString(next));
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("DinersoneRxUtil", e2);
            }
            if (analyticsData != null) {
                try {
                    String context2 = analyticsData.getContext();
                    if (context2 != null) {
                        str6 = context2;
                    }
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("DinersoneRxUtil", e3);
                }
            }
            JSONObject jSONObject2 = new JSONObject(str6);
            Iterator<String> itKeys2 = jSONObject2.keys();
            itKeys2.getClass();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                linkedHashMap.put(next2, jSONObject2.getString(next2));
            }
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, dinersoneSectionType.name());
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            String adTrackingId = dinersoneRestaurantEntity.getData().getAdTrackingId();
            String strB0 = CollectionsKt.b0(linkedHashMap.entrySet(), "~~", null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(13), 30);
            strM = (adTrackingId == null || StringsKt.T(adTrackingId)) ? strB0 : defpackage.w.m(adTrackingId, "~~", strB0);
        }
        AnalyticsData analyticsData6 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData6 == null || (strConcat = analyticsData6.getImpressionObjectName()) == null) {
            AnalyticsData analyticsData7 = dinersoneRestaurantEntity.getAnalyticsData();
            if (analyticsData7 == null || (impressionObjectName = analyticsData7.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-rx";
            }
            String adTrackingId2 = dinersoneRestaurantEntity.getData().getAdTrackingId();
            strConcat = impressionObjectName.concat((adTrackingId2 == null || StringsKt.T(adTrackingId2)) ? "" : "-ad");
        }
        AnalyticsData analyticsData8 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData8 == null || (strConcat2 = analyticsData8.getClickObjectName()) == null) {
            String link = dinersoneRestaurantEntity.getCta().getLink();
            boolean z2 = false;
            if (link == null || StringsKt.T(link)) {
                z = false;
            } else {
                try {
                    String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                    if (queryParameter == null || !queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (Exception unused) {
                }
            }
            CTA secondaryCta = dinersoneRestaurantEntity.getSecondaryCta();
            String link2 = secondaryCta != null ? secondaryCta.getLink() : null;
            if (link2 != null && !StringsKt.T(link2)) {
                try {
                    String queryParameter2 = Uri.parse(link2).getQueryParameter("subPage");
                    if (queryParameter2 != null && queryParameter2.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                        z2 = true;
                    }
                } catch (Exception unused2) {
                }
            }
            if (z || z2) {
                clickObjectName = "scan-qr-paybill-btn";
            } else {
                AnalyticsData analyticsData9 = dinersoneRestaurantEntity.getAnalyticsData();
                if (analyticsData9 == null || (clickObjectName = analyticsData9.getClickObjectName()) == null) {
                    clickObjectName = "click-rx";
                }
            }
            String adTrackingId3 = dinersoneRestaurantEntity.getData().getAdTrackingId();
            strConcat2 = clickObjectName.concat((adTrackingId3 == null || StringsKt.T(adTrackingId3)) ? "" : "-ad");
        }
        String str7 = strConcat2;
        Integer numValueOf = Integer.valueOf(i2);
        AnalyticsData analyticsData10 = dinersoneRestaurantEntity.getAnalyticsData();
        if (analyticsData10 == null || (mapE = analyticsData10.getExtraData()) == null) {
            String strName = dinersoneSectionType.name();
            strName.getClass();
            String id2 = dinersoneRestaurantEntity.getData().getId();
            if (id2 == null) {
                id2 = "";
            }
            String name = dinersoneRestaurantEntity.getData().getName();
            if (name == null) {
                name = "";
            }
            Rating rating = dinersoneRestaurantEntity.getData().getRating();
            if (rating == null || (value = rating.getValue()) == null) {
                value = "";
            }
            LocationInfo locationInfo = dinersoneRestaurantEntity.getData().getLocationInfo();
            String str8 = (locationInfo == null || (distanceString = locationInfo.getDistanceString()) == null) ? "" : distanceString;
            LocalOfferInfoV3 offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
            String str9 = (offerInfoV3 == null || (vendorOffer3 = offerInfoV3.getVendorOffer()) == null || (subtext = vendorOffer3.getSubtext()) == null) ? "" : subtext;
            LocalOfferInfoV3 offerInfoV4 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
            String str10 = (offerInfoV4 == null || (vendorOffer2 = offerInfoV4.getVendorOffer()) == null || (subtitle = vendorOffer2.getSubtitle()) == null) ? "" : subtitle;
            LocalOfferInfoV3 offerInfoV5 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
            String str11 = (offerInfoV5 == null || (vendorOffer = offerInfoV5.getVendorOffer()) == null || (title = vendorOffer.getTitle()) == null) ? "" : title;
            RestaurantRibbon restaurantRibbon = dinersoneRestaurantEntity.getData().getRestaurantRibbon();
            String str12 = (restaurantRibbon == null || (text = restaurantRibbon.getText()) == null) ? "" : text;
            List<LocalRestaurantHighlightsV2> restaurantHighlightsV2 = dinersoneRestaurantEntity.getData().getRestaurantHighlightsV2();
            String strB1 = restaurantHighlightsV2 != null ? CollectionsKt.b0(restaurantHighlightsV2, null, null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(12), 31) : "";
            Boolean boolIsFavourite = dinersoneRestaurantEntity.getData().isFavourite();
            if (boolIsFavourite == null || (strValueOf = String.valueOf(boolIsFavourite.booleanValue())) == null) {
                strValueOf = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            Media media = (Media) CollectionsKt.firstOrNull(dinersoneRestaurantEntity.getData().getMediaFiles());
            Object obj = x.q(media != null ? media.getType() : null, "IMAGE", true) ? "1" : "0";
            Media media2 = (Media) CollectionsKt.firstOrNull(dinersoneRestaurantEntity.getData().getMediaFiles());
            String str13 = str11;
            mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, id2), new Pair("restaurant_name", name), new Pair(FeeDetail.FEE_TYPE_LONG_DISTANCE, str8), new Pair("rating", value), new Pair("offer", str13), new Pair("offer_count", str9), new Pair("growth_tag", str12), new Pair("highlight_tag", strB1), new Pair("wishlist", strValueOf), new Pair("collection_id", str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, strName), new Pair("horizontal_position_of_rx", String.valueOf(i2)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, dinersoneRestaurantEntity.getWidgetType().name()), new Pair("is_image", obj), new Pair("is_video", x.q(media2 != null ? media2.getType() : null, "VIDEO", true) ? "1" : "0"), new Pair("offer_description", defpackage.w.m(str13, " ", str10)));
        } else {
            strM = strM;
        }
        return new DinersoneRestaurantEntity(dinersoneRestaurantEntity.getWidgetType(), dinersoneRestaurantEntity.getData(), dinersoneRestaurantEntity.getCta(), dinersoneRestaurantEntity.getSecondaryCta(), new AnalyticsData(str4, str5, strM, strConcat, str7, numValueOf, null, mapE, 64, null));
    }

    public static final boolean h(FragmentManager fragmentManager) {
        return (fragmentManager == null || fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) ? false : true;
    }

    public static final String i(String str) {
        str.getClass();
        return CollectionsKt.b0(StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null), ", ", null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(26), 30);
    }

    public static final String j(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = lowerCase.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? k.a.K(cCharAt) : String.valueOf(cCharAt)));
        sb.append(lowerCase.substring(1));
        return sb.toString();
    }

    public static final String k(String str) {
        if (str == null) {
            return "";
        }
        if (StringsKt.T(str)) {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static org.bouncycastle.math.ec.q l(org.bouncycastle.math.ec.h hVar, byte[] bArr) {
        org.bouncycastle.math.ec.m mVarJ;
        org.bouncycastle.math.ec.m mVarJ2 = hVar.j(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        org.bouncycastle.math.ec.m mVarJ3 = hVar.j(new BigInteger(1, bArr));
        org.bouncycastle.math.ec.m mVarA = mVarJ3;
        for (int i2 = 1; i2 < mVarJ3.f(); i2++) {
            mVarA = mVarA.o().a(mVarJ3);
        }
        if (!mVarA.equals(hVar.b)) {
            mVarJ3 = mVarJ3.b();
        }
        if (mVarJ3.i()) {
            mVarJ = hVar.f89735c.n();
        } else {
            org.bouncycastle.math.ec.m mVarA2 = mVarJ3.o().g().j(hVar.f89735c).a(hVar.b).a(mVarJ3);
            if (!mVarA2.i()) {
                org.bouncycastle.math.ec.m mVarJ4 = hVar.j(org.bouncycastle.math.ec.a.f89546a);
                Random random = new Random();
                int iF = mVarA2.f();
                while (true) {
                    org.bouncycastle.math.ec.m mVarJ5 = hVar.j(new BigInteger(iF, random));
                    org.bouncycastle.math.ec.m mVarA3 = mVarA2;
                    org.bouncycastle.math.ec.m mVarA4 = mVarJ4;
                    for (int i3 = 1; i3 <= iF - 1; i3++) {
                        org.bouncycastle.math.ec.m mVarO = mVarA3.o();
                        mVarA4 = mVarA4.o().a(mVarO.j(mVarJ5));
                        mVarA3 = mVarO.a(mVarA2);
                    }
                    if (!mVarA3.i()) {
                        mVarA2 = null;
                        break;
                    }
                    if (!mVarA4.o().a(mVarA4).i()) {
                        mVarA2 = mVarA4;
                        break;
                    }
                }
            }
            if (mVarA2 != null) {
                org.bouncycastle.math.ec.m mVarA5 = mVarA2;
                for (int i4 = 1; i4 < mVarA2.f(); i4++) {
                    mVarA5 = mVarA5.o().a(mVarA2);
                }
                if (!mVarA5.equals(mVarJ2)) {
                    mVarA2 = mVarA2.b();
                }
                mVarJ = mVarJ3.j(mVarA2);
            } else {
                mVarJ = null;
            }
        }
        if (mVarJ != null) {
            return hVar.s(mVarJ3.t(), mVarJ.t());
        }
        com.google.gson.internal.c.t("Invalid point compression");
        return null;
    }

    public static androidx.camera.core.impl.utils.executor.a m() {
        if (androidx.camera.core.impl.utils.executor.a.b != null) {
            return androidx.camera.core.impl.utils.executor.a.b;
        }
        synchronized (androidx.camera.core.impl.utils.executor.a.class) {
            try {
                if (androidx.camera.core.impl.utils.executor.a.b == null) {
                    androidx.camera.core.impl.utils.executor.a.b = new androidx.camera.core.impl.utils.executor.a(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return androidx.camera.core.impl.utils.executor.a.b;
    }

    public static String n(Variation variation) {
        if (variation.getPrice().getDiscounted() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || variation.getPrice().getActual() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return Uri.parse("swiggy://instamart/giftCustomize").buildUpon().appendQueryParameter("spinId", variation.getSpinId()).build().toString();
        }
        return null;
    }

    public static final Intent o(Context context, String str) {
        context.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        listQueryIntentActivities.getClass();
        Iterator<T> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
            String str2 = activityInfo.packageName;
            String str3 = activityInfo.name;
            str2.getClass();
            String string = context.getResources().getString(in.swiggy.android.nux_kit.c.package_name_subtext_swiggy);
            string.getClass();
            if (StringsKt.K(str2, string, true)) {
                arrayList2.add(new ComponentName(str2, str3));
            } else {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.setComponent(new ComponentName(str2, str3));
                intent2.setPackage(str2);
                arrayList.add(intent2);
            }
        }
        Intent intentCreateChooser = Intent.createChooser(intent, context.getResources().getString(in.swiggy.android.nux_kit.c.browser_intent_chooser_title));
        intentCreateChooser.getClass();
        intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", (Parcelable[]) arrayList2.toArray(new ComponentName[0]));
        return intentCreateChooser;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ICartService p(ICartServiceProvider iCartServiceProvider, String str, boolean z, ICartService iCartService) {
        iCartServiceProvider.getClass();
        str.getClass();
        if (z) {
            return iCartService == null ? CartServiceProviderExtensionsKt.getDefaultCartService(iCartServiceProvider) : iCartService;
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002c  */
    /* JADX WARN: Code duplicated, block: B:25:0x002e  */
    public static int q(int i2) {
        if (i2 == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 6;
        if (i3 < 34) {
            switch (i2) {
                case 21:
                case 23:
                case 26:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    i2 = 4;
                    break;
                case 25:
                    i2 = 0;
                    break;
            }
        }
        if (i3 >= 30) {
            i4 = i2;
        } else if (i2 == 12) {
            i4 = 1;
        } else if (i2 != 13) {
            if (i2 == 16) {
                i4 = 1;
            } else if (i2 != 17) {
                i4 = i2;
            } else {
                i4 = 0;
            }
        }
        if (i3 >= 27 || !(i4 == 7 || i4 == 8 || i4 == 9)) {
            return i4;
        }
        return -1;
    }

    public static final void r(DialogFragment dialogFragment, Function0 function0) {
        dialogFragment.getClass();
        try {
            function0.invoke();
        } catch (WindowManager.BadTokenException unused) {
            if (dialogFragment.isAdded()) {
                dialogFragment.dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (dialogFragment.isAdded()) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    public static androidx.camera.core.impl.utils.executor.f s() {
        if (androidx.camera.core.impl.utils.executor.f.b != null) {
            return androidx.camera.core.impl.utils.executor.f.b;
        }
        synchronized (androidx.camera.core.impl.utils.executor.f.class) {
            try {
                if (androidx.camera.core.impl.utils.executor.f.b == null) {
                    androidx.camera.core.impl.utils.executor.f.b = new androidx.camera.core.impl.utils.executor.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return androidx.camera.core.impl.utils.executor.f.b;
    }

    public static androidx.camera.core.impl.utils.executor.h t() {
        if (androidx.camera.core.impl.utils.executor.h.b != null) {
            return androidx.camera.core.impl.utils.executor.h.b;
        }
        synchronized (androidx.camera.core.impl.utils.executor.h.class) {
            try {
                if (androidx.camera.core.impl.utils.executor.h.b == null) {
                    androidx.camera.core.impl.utils.executor.h.b = new androidx.camera.core.impl.utils.executor.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return androidx.camera.core.impl.utils.executor.h.b;
    }

    public static final boolean u(in.swiggy.matchhours_kit.state.f fVar) {
        fVar.getClass();
        return (fVar instanceof in.swiggy.matchhours_kit.state.d) || (fVar instanceof in.swiggy.matchhours_kit.state.a) || (fVar instanceof in.swiggy.matchhours_kit.state.e);
    }

    public static final boolean v(FragmentActivity fragmentActivity) {
        fragmentActivity.getClass();
        return (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) ? false : true;
    }

    public static final boolean w(in.swiggy.matchhours_kit.state.f fVar) {
        fVar.getClass();
        return (fVar instanceof in.swiggy.matchhours_kit.state.d) || (fVar instanceof in.swiggy.matchhours_kit.state.a);
    }

    public static boolean x(List list) {
        list.getClass();
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (String str : list2) {
            if (str != null && !StringsKt.T(str) && StringsKt.K(str, "Bolt", true)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean y(Fragment fragment) {
        return fragment.isRemoving() || fragment.isDetached();
    }

    public static final boolean z(Fragment fragment) {
        fragment.getClass();
        FragmentActivity activity = fragment.getActivity();
        return (activity == null || !fragment.isAdded() || fragment.isRemoving() || fragment.isDetached() || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
