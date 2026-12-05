package in.swiggy.android.fragments.dynamicWidget;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.e1;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.firebase.sessions.settings.RemoteSettings;
import dagger.android.support.DaggerDialogFragment;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.databinding.s4;
import in.swiggy.android.commonapp.databinding.t1;
import in.swiggy.android.commonapp.databinding.t4;
import in.swiggy.android.commonapp.databinding.u4;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.dagger.a2;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import in.swiggy.android.fragments.p004dynamicwidget.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.home.model.DynamicData;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.track.i;
import in.swiggy.android.view.SwiggyImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.serialization.json.r;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/dynamicWidget/DynamicWidgetFragment;", "Ldagger/android/support/DaggerDialogFragment;", "Lin/swiggy/android/fragments/dynamicwidget/j;", "Lin/swiggy/android/swiggylynx/plugin/dynamicHeight/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicWidgetFragment extends DaggerDialogFragment implements j, in.swiggy.android.swiggylynx.plugin.dynamicHeight.a {
    public t1 A2;
    public SharedPreferences B2;
    public LynxFragment C2;
    public e0 D2;
    public in.swiggy.android.commonsui.exoplayer.f E2;
    public boolean F2;
    public DLSLottieAnimationView G2;
    public final TimeUnit H2;
    public float I2;
    public float J2;
    public float K2;
    public Integer O;
    public ValueAnimator V1;
    public Boolean W1;
    public utils.b Y1;
    public PopUpSource Z1;
    public String a2;
    public boolean g2;
    public Boolean h2;
    public boolean i2;
    public a2 k2;
    public in.swiggy.android.commons.utils.contextservice.c l2;
    public k m2;
    public dagger.a n2;
    public l p2;
    public in.swiggy.android.deeplink.c q2;
    public in.swiggy.android.analytics.interfaces.a r2;
    public k s2;
    public in.swiggy.android.overlay.handler.b t2;
    public d0 u2;
    public in.swiggy.android.analytics.newrelic.b v2;
    public final Lazy x2;
    public final Lazy y2;
    public final Lazy z2;
    public static final /* synthetic */ kotlin.reflect.k[] M2 = {new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "cardType", "getCardType()Lin/swiggy/android/tejas/feature/home/model/pageconfig/CardType;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, DynamicWidgetFragment.class, "cardTransparency", "getCardTransparency()Z", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "bannerType", "getBannerType()Lin/swiggy/android/tejas/feature/home/model/pageconfig/BannerType;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, PaymentConstants.URL, "getUrl()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "isDismissible", "isDismissible()Z", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "enableFullGesture", "getEnableFullGesture()Z", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "crossButtonPosition", "getCrossButtonPosition()Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpWidgetCrossButtonPosition;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "ratio", "getRatio()F", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "horizontalMargin", "getHorizontalMargin()F", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "nextStepData", "getNextStepData()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "autoDismiss", "getAutoDismiss()Z", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "backgroundTransparency", "getBackgroundTransparency()Z", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "pageName", "getPageName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "autoCloseTime", "getAutoCloseTime()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "cta", "getCta()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "frequencyCapping", "getFrequencyCapping()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "entityId", "getEntityId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "entityType", "getEntityType()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "serverTimeInMillis", "getServerTimeInMillis()Ljava/lang/Long;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "lottieStyle", "getLottieStyle()Lin/swiggy/android/tejas/feature/home/model/pageconfig/LottieStyle;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, CLConstants.DYNAMIC_DATA_FIELD, "getDynamicData()Ljava/util/List;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "dynamicDataV2", "getDynamicDataV2()Ljava/util/List;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "periodicFrequencyCap", "getPeriodicFrequencyCap()Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpPeriodicFrequencyCap;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "isDynamicHeight", "isDynamicHeight()Ljava/lang/Boolean;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "sendGenericDynamicWidgetEvents", "getSendGenericDynamicWidgetEvents()Ljava/lang/Boolean;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "itemId", "getItemId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "storeId", "getStoreId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "orderType", "getOrderType()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "orderId", "getOrderId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "darkTheme", "getDarkTheme()Ljava/lang/Boolean;", 0), new MutablePropertyReference1Impl(DynamicWidgetFragment.class, "darkStatusBarIcons", "getDarkStatusBarIcons()Ljava/lang/Boolean;", 0)};
    public static final in.swiggy.android.commonapp.navigator.d L2 = new in.swiggy.android.commonapp.navigator.d(20);
    public final in.swiggy.android.commonapp.navigator.e P = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e Q = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e R = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e S = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e T = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e U = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e V = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e W = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e X = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e Y = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e Z = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e c0 = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e p0 = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.e A0 = in.swiggy.android.instamart_widgets.di.a.f(this);
    public final in.swiggy.android.commonapp.navigator.a C0 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a c1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a e1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a g1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a p1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a x1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a y1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a A1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a C1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a T1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a U1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a X1 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a b2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a c2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a d2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a e2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a f2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final in.swiggy.android.commonapp.navigator.a j2 = in.swiggy.android.instamart_widgets.di.a.g(this);
    public final Lazy o2 = LazyKt.lazy(new a(this, 0));
    public boolean w2 = true;

    public DynamicWidgetFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(this, 1));
        this.y2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(this, 2));
        h hVar = new h(this, q.a(in.swiggy.android.mvvm.viewmodels.dynamicWidget.a.class), this);
        Lazy lazy = p.f32020a;
        this.z2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) hVar);
        this.H2 = TimeUnit.SECONDS;
    }

    public static Unit u1(DynamicWidgetFragment dynamicWidgetFragment) {
        Boolean boolValueOf;
        Window window;
        Window window2;
        Window window3;
        Boolean bool;
        Window window4;
        com.facebook.appevents.cloudbridge.c m2Var;
        Window window5;
        Window window6;
        com.facebook.appevents.cloudbridge.c m2Var2;
        super.onStart();
        Boolean bool2 = dynamicWidgetFragment.h2;
        kotlin.reflect.k[] kVarArr = M2;
        if (bool2 != null) {
            boolValueOf = Boolean.valueOf(!bool2.booleanValue());
        } else {
            boolValueOf = (Boolean) dynamicWidgetFragment.j2.getValue(dynamicWidgetFragment, kVarArr[31]);
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                boolValueOf = null;
            }
        }
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            Dialog dialog = dynamicWidgetFragment.getDialog();
            if (dialog != null && (window6 = dialog.getWindow()) != null) {
                v vVar = new v(window6.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    m2Var2 = new o2(window6, vVar);
                } else if (i2 >= 30) {
                    m2Var2 = new n2(window6, vVar);
                } else {
                    m2Var2 = i2 >= 26 ? new m2(window6, vVar) : new l2(window6, vVar);
                }
                m2Var2.Z(zBooleanValue);
            }
        }
        if (((Boolean) dynamicWidgetFragment.p0.getValue(dynamicWidgetFragment, kVarArr[12])).booleanValue()) {
            try {
                Dialog dialog2 = dynamicWidgetFragment.getDialog();
                if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
                    window3.setBackgroundDrawable(new ColorDrawable(0));
                }
                Dialog dialog3 = dynamicWidgetFragment.getDialog();
                if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
                    window2.setDimAmount(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                Dialog dialog4 = dynamicWidgetFragment.getDialog();
                if (dialog4 != null && (window = dialog4.getWindow()) != null) {
                    window.setStatusBarColor(0);
                }
            } catch (Exception e2) {
                w.l("DynamicWidgetFragment", e2);
            }
        } else if (Build.VERSION.SDK_INT >= 29 && dynamicWidgetFragment.D1() == CardType.HALF_CARD) {
            try {
                Dialog dialog5 = dynamicWidgetFragment.getDialog();
                if (dialog5 != null && (window5 = dialog5.getWindow()) != null) {
                    if (dynamicWidgetFragment.W1 == null) {
                        dynamicWidgetFragment.W1 = Boolean.valueOf(window5.isNavigationBarContrastEnforced());
                    }
                    window5.setNavigationBarContrastEnforced(true);
                }
            } catch (Exception e3) {
                w.l("DynamicWidgetFragment", e3);
            }
        }
        if (dynamicWidgetFragment.D1() == CardType.HALF_CARD && ((bool = dynamicWidgetFragment.h2) != null || dynamicWidgetFragment.g2)) {
            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : dynamicWidgetFragment.g2;
            Dialog dialog6 = dynamicWidgetFragment.getDialog();
            if (dialog6 != null && (window4 = dialog6.getWindow()) != null) {
                Context contextRequireContext = dynamicWidgetFragment.requireContext();
                contextRequireContext.getClass();
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(contextRequireContext, zBooleanValue2 ? in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light).getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.canvasSecondary});
                typedArrayObtainStyledAttributes.getClass();
                int color = typedArrayObtainStyledAttributes.getColor(0, -1);
                typedArrayObtainStyledAttributes.recycle();
                window4.setNavigationBarColor(color);
                v vVar2 = new v(window4.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    m2Var = new o2(window4, vVar2);
                } else if (i3 >= 30) {
                    m2Var = new n2(window4, vVar2);
                } else {
                    m2Var = i3 >= 26 ? new m2(window4, vVar2) : new l2(window4, vVar2);
                }
                m2Var.Y(!zBooleanValue2);
                if (Build.VERSION.SDK_INT >= 29) {
                    window4.setNavigationBarContrastEnforced(false);
                }
            }
        }
        return Unit.f87273a;
    }

    public final BannerType A1() {
        return (BannerType) this.R.getValue(this, M2[2]);
    }

    public final BusinessLine B1() {
        return (BusinessLine) this.T.getValue(this, M2[4]);
    }

    public final boolean C1() {
        return ((Boolean) this.Q.getValue(this, M2[1])).booleanValue();
    }

    public final CardType D1() {
        return (CardType) this.P.getValue(this, M2[0]);
    }

    public final PopUpWidgetCrossButtonPosition E1() {
        return (PopUpWidgetCrossButtonPosition) this.W.getValue(this, M2[7]);
    }

    public final CTA F1() {
        return (CTA) this.c1.getValue(this, M2[15]);
    }

    public final String H1() {
        return (String) this.g1.getValue(this, M2[17]);
    }

    public final in.swiggy.android.commons.utils.contextservice.c I1() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.l2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("iContextService");
        throw null;
    }

    public final float J1() {
        return ((Number) this.X.getValue(this, M2[8])).floatValue();
    }

    public final k L1() {
        k kVar = this.s2;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final SharedPreferences M1() {
        SharedPreferences sharedPreferences = this.B2;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final String N1() {
        return (String) this.S.getValue(this, M2[3]);
    }

    public final in.swiggy.android.mvvm.viewmodels.dynamicWidget.a O1() {
        return (in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) this.z2.getF87262a();
    }

    public final boolean P1() {
        return ((Boolean) this.U.getValue(this, M2[5])).booleanValue();
    }

    public final void Q1() {
        S1(null);
        CTA ctaF1 = F1();
        String link = ctaF1 != null ? ctaF1.getLink() : null;
        if (link != null && link.length() != 0) {
            try {
                if (Intrinsics.e(Uri.parse(link).getQueryParameter("tag"), "moviebeam")) {
                    in.swiggy.android.moviebeam.context.b.g();
                }
            } catch (Exception e2) {
                w.f("DynamicWidgetFragment", "Exception parsing deeplink:", e2);
            }
        }
        CTA ctaF2 = F1();
        if (ctaF2 != null && ctaF2.getLink() != null && ctaF2.getType().length() > 0) {
            in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.feature.home.viewmodel.delegates.a) this.y2.getF87262a(), ctaF2.getType(), ctaF2.getLink(), null, 4);
        }
        w1();
    }

    public final void R1() {
        if (this.D2 != null) {
            in.swiggy.android.commonsui.exoplayer.f fVar = this.E2;
            if (fVar != null) {
                fVar.a();
            }
            this.E2 = null;
            e0 e0Var = this.D2;
            if (e0Var == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            e0Var.v(false);
            e0 e0Var2 = this.D2;
            if (e0Var2 == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            e0Var2.release();
        }
        DLSLottieAnimationView dLSLottieAnimationView = this.G2;
        if (dLSLottieAnimationView != null) {
            try {
                dLSLottieAnimationView.f();
            } catch (Throwable th) {
                w.l("DynamicWidgetFragment", th);
            }
        }
        LynxFragment lynxFragment = this.C2;
        if (lynxFragment != null) {
            lynxFragment.z2 = null;
        }
        this.Y1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x011a  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0144  */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:45:0x014c  */
    public final void S1(DynamicWidgetDismissType dynamicWidgetDismissType) {
        String link;
        String str;
        HashMap map;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.analytics.gtm.c cVarI;
        in.swiggy.android.analytics.interfaces.a aVar2;
        kotlin.reflect.k[] kVarArr = M2;
        if (Intrinsics.e((Boolean) this.X1.getValue(this, kVarArr[25]), Boolean.FALSE)) {
            return;
        }
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d("{}", L1().getString(m.banner_type), A1().toString()), L1().getString(m.card_type), D1().toString()), L1().getString(m.url), N1());
        String string = L1().getString(m.entityId);
        String strH1 = H1();
        String str2 = "";
        if (strH1 == null) {
            strH1 = "";
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, string, strH1);
        String str3 = (String) this.e2.getValue(this, kVarArr[29]);
        if (str3 != null) {
            strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.order_id), str3);
        }
        String str4 = (String) this.b2.getValue(this, kVarArr[26]);
        if (str4 != null) {
            strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.item_id), str4);
        }
        String str5 = (String) this.c2.getValue(this, kVarArr[27]);
        if (str5 != null) {
            strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.store_id), str5);
        }
        String str6 = (String) this.d2.getValue(this, kVarArr[28]);
        if (str6 != null) {
            strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.order_type), str6);
        }
        String strT = x.t(v1(strD2), RemoteSettings.FORWARD_SLASH_STRING, "", false);
        if (dynamicWidgetDismissType == null) {
            CTA ctaF1 = F1();
            if (ctaF1 != null && (link = ctaF1.getLink()) != null) {
                str = link;
            }
            map = new HashMap();
            if (B1() != BusinessLine.Instamart || this.Z1 == PopUpSource.POPUP_SOURCE_HABIT_FORMING) {
                map.put("bl", "IM");
            }
            if (dynamicWidgetDismissType != null) {
                map.put("dismiss_type", dynamicWidgetDismissType.getAnalyticsValue());
            }
            aVar = this.r2;
            if (aVar != null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            cVarI = aVar.i((String) this.A0.getValue(this, kVarArr[13]), "click-popup-widget", str, "", strT, map);
            aVar2 = this.r2;
            if (aVar2 != null) {
                aVar2.d(cVarI);
            } else {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
        }
        str2 = "dismiss-click";
        str = str2;
        map = new HashMap();
        if (B1() != BusinessLine.Instamart) {
            map.put("bl", "IM");
        } else {
            map.put("bl", "IM");
        }
        if (dynamicWidgetDismissType != null) {
            map.put("dismiss_type", dynamicWidgetDismissType.getAnalyticsValue());
        }
        aVar = this.r2;
        if (aVar != null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        cVarI = aVar.i((String) this.A0.getValue(this, kVarArr[13]), "click-popup-widget", str, "", strT, map);
        aVar2 = this.r2;
        if (aVar2 != null) {
            aVar2.d(cVarI);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    public final void T1(float f2) {
        if (D1() != CardType.HALF_CARD) {
            return;
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new DynamicWidgetFragment$setHeight$1(this, f2, null), 2);
    }

    public final void U1(boolean z, float f2, AppCompatImageView appCompatImageView) {
        e0 e0Var = this.D2;
        if (z) {
            if (e0Var == null) {
                Intrinsics.l("videoPlayer");
                throw null;
            }
            e0Var.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            appCompatImageView.setImageResource(in.swiggy.android.commonapp.g.drawable_video_mute);
            O1().Z3().f(L1().getString(m.unmute));
            O1().Y3().f(L1().getString(m.mute));
            return;
        }
        if (e0Var == null) {
            Intrinsics.l("videoPlayer");
            throw null;
        }
        e0Var.T(f2);
        appCompatImageView.setImageResource(in.swiggy.android.commonapp.g.drawable_video_unmute);
        O1().Z3().f(L1().getString(m.mute));
        O1().Y3().f(L1().getString(m.unmute));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        if (!this.i2) {
            this.i2 = true;
            S1(DynamicWidgetDismissType.OTHER);
        }
        super.dismiss();
        R1();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        if (!this.i2) {
            this.i2 = true;
            S1(DynamicWidgetDismissType.OTHER);
        }
        if (isAdded()) {
            super.dismissAllowingStateLoss();
        }
        R1();
        if (this.w2) {
            in.swiggy.android.overlay.handler.b bVar = this.t2;
            if (bVar == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.DYNAMIC_WIDGET_OVERLAY, OverlayRemovalState.ALL_SCREENS);
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVar.a(gVar, false);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        if (this.i2) {
            return;
        }
        this.i2 = true;
        S1(DynamicWidgetDismissType.OUTSIDE_CLICK);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = d.f51397a[D1().ordinal()];
        if (i2 == 1) {
            setStyle(0, in.swiggy.android.commonapp.n.BottomSheetDialogStyle);
            return;
        }
        if (i2 == 2) {
            setStyle(0, o.DialogStyle);
            return;
        }
        if (i2 != 3) {
            androidx.work.impl.model.p.j();
            return;
        }
        if (A1() == BannerType.WEBVIEW) {
            setStyle(0, in.swiggy.android.commonapp.n.DynamicWidgetFullScreenDialogTheme);
        } else if (C1()) {
            setStyle(0, o.Theme_AppCompat_Light_NoActionBar_FullScreen_Transparent);
        } else {
            setStyle(0, o.Theme_AppCompat_Light_NoActionBar_FullScreen);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        this.A2 = t1.Z(getLayoutInflater(), viewGroup);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(P1());
        }
        t1 t1Var = this.A2;
        t1Var.getClass();
        View view = t1Var.f10142e;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.A2 = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ValueAnimator valueAnimator = this.V1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.V1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        DLSLottieAnimationView dLSLottieAnimationView = this.G2;
        if (dLSLottieAnimationView != null) {
            dLSLottieAnimationView.f();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        Window window;
        super.onPause();
        e0 e0Var = this.D2;
        if (e0Var != null) {
            e0Var.v(false);
        }
        if (this.C2 != null) {
            FragmentActivity activity = getActivity();
            this.O = (activity == null || (window = activity.getWindow()) == null) ? null : Integer.valueOf(window.getStatusBarColor());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e0 e0Var = this.D2;
        if (e0Var != null) {
            e0Var.v(true);
        }
        Integer num = this.O;
        if (num != null) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.A(num.intValue(), requireActivity());
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new a(this, 3));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        Boolean bool;
        Window window;
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 || (bool = this.W1) == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setNavigationBarContrastEnforced(zBooleanValue);
            }
        } catch (Exception e2) {
            w.l("DynamicWidgetFragment", e2);
        }
        this.W1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:314:0x0823  */
    /* JADX WARN: Code duplicated, block: B:329:0x0877  */
    /* JADX WARN: Code duplicated, block: B:40:0x0189  */
    /* JADX WARN: Code duplicated, block: B:83:0x0277  */
    /* JADX WARN: Code duplicated, block: B:84:0x027f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0288  */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        int iWidth;
        int iHeight;
        boolean z;
        int iIntValue2;
        float f2;
        int iMin;
        int i2;
        int iJ1;
        int i3;
        int i4;
        int i5;
        Dialog dialog;
        Window window;
        Boolean boolQ0;
        int iIntValue3;
        Boolean boolValueOf;
        boolean z2;
        int iIntValue4;
        boolean z3;
        String strN1;
        int i6;
        int i7;
        DynamicData dynamicData;
        DynamicData dynamicData2;
        Integer repeatCount;
        view.getClass();
        super.onViewCreated(view, bundle);
        O1().f57508a = getArguments();
        O1().init();
        O1().b4().f(N1());
        O1().e4().f(Boolean.valueOf(P1()));
        O1().S3().f(Boolean.valueOf(C1()));
        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVarO1 = O1();
        String strH1 = H1();
        if (strH1 == null) {
            strH1 = N1();
        }
        kotlin.reflect.k[] kVarArr = M2;
        aVarO1.c4(strH1, (Long) this.x1.getValue(this, kVarArr[19]), (PopUpPeriodicFrequencyCap) this.T1.getValue(this, kVarArr[23]));
        O1().g4(this);
        kotlin.reflect.k kVar = kVarArr[20];
        in.swiggy.android.commonapp.navigator.a aVar = this.y1;
        LottieStyle lottieStyle = (LottieStyle) aVar.getValue(this, kVar);
        if ((lottieStyle != null ? lottieStyle.getRepeatCount() : null) != null) {
            LottieStyle lottieStyle2 = (LottieStyle) aVar.getValue(this, kVarArr[20]);
            iIntValue = ((lottieStyle2 == null || (repeatCount = lottieStyle2.getRepeatCount()) == null) ? -1 : repeatCount.intValue()) - 1;
        } else {
            iIntValue = -1;
        }
        if (iIntValue < 0) {
            iIntValue = -1;
        }
        O1().a4().f(iIntValue);
        O1().d4(F1());
        O1().W3().f(((Boolean) this.V.getValue(this, kVarArr[6])).booleanValue());
        if (this.a2 != null) {
            DisplayMetrics displayMetrics = (DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) I1()).u().f12685c;
            O1().R3().f(in.swiggy.android.commons.utils.contextservice.c.l(I1(), displayMetrics.heightPixels, displayMetrics.widthPixels, this.a2, BusinessLine.Instamart, 48));
        }
        t1 t1Var = this.A2;
        t1Var.getClass();
        t1Var.a0(O1());
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = requireActivity().getWindowManager().getCurrentWindowMetrics().getBounds();
            bounds.getClass();
            iWidth = bounds.width();
            iHeight = bounds.height();
        } else {
            iWidth = getResources().getDisplayMetrics().widthPixels;
            iHeight = getResources().getDisplayMetrics().heightPixels;
        }
        if (in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp)) {
            dagger.a aVar2 = this.n2;
            if (aVar2 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = ((IFeatureFlags) aVar2.get()).getValue("large_screen_support_enabled");
            if (value == null) {
                value = "true";
            }
            if (com.facebook.appevents.j.O(value, false)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            iIntValue2 = Math.min(in.swiggy.android.discovery.viewmodels.l.t(contextRequireContext), iWidth);
        } else {
            iIntValue2 = iWidth;
        }
        CardType cardTypeD1 = D1();
        int[] iArr = d.f51397a;
        int i8 = iArr[cardTypeD1.ordinal()];
        if (i8 == 1) {
            Context contextRequireContext2 = requireContext();
            contextRequireContext2.getClass();
            Integer numV = com.facebook.appevents.c.E(contextRequireContext2) ? b0.V(iWidth) : null;
            if ((numV != null || z) && J1() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
                int dimensionPixelSize = iHeight - getResources().getDimensionPixelSize(in.swiggy.android.commonapp.f.halfcard_top_padding);
                if (numV != null) {
                    iIntValue2 = numV.intValue();
                }
                iMin = Math.min(iIntValue2, (int) (dimensionPixelSize / J1()));
            } else {
                f2 = 0.0f;
                if (numV != null) {
                    iMin = numV.intValue();
                } else {
                    i2 = iIntValue2;
                }
                if (J1() > f2) {
                    iJ1 = (int) (J1() * i2);
                } else {
                    iJ1 = i2;
                }
                if (numV == null || z) {
                    i3 = 81;
                } else {
                    i3 = 80;
                }
                float fB = in.swiggy.android.apputils.x.b(getF30397e(), 24);
                t1 t1Var2 = this.A2;
                t1Var2.getClass();
                t1Var2.w.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(fB, 6));
                t1 t1Var3 = this.A2;
                t1Var3.getClass();
                t1Var3.w.setClipToOutline(true);
                i4 = iJ1;
                i5 = i3;
            }
            i2 = iMin;
            if (J1() > f2) {
                iJ1 = (int) (J1() * i2);
            } else {
                iJ1 = i2;
            }
            if (numV == null) {
                i3 = 81;
            } else {
                i3 = 81;
            }
            float fB2 = in.swiggy.android.apputils.x.b(getF30397e(), 24);
            t1 t1Var4 = this.A2;
            t1Var4.getClass();
            t1Var4.w.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(fB2, 6));
            t1 t1Var5 = this.A2;
            t1Var5.getClass();
            t1Var5.w.setClipToOutline(true);
            i4 = iJ1;
            i5 = i3;
        } else if (i8 == 2) {
            int iB = iIntValue2 - androidx.camera.camera2.internal.compat.a.b(((Number) this.Y.getValue(this, kVarArr[9])).floatValue() * 2.0f);
            int iJ2 = J1() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? (int) (J1() * iB) : iB;
            int i9 = iJ2 > iHeight ? -1 : iJ2;
            t1 t1Var6 = this.A2;
            t1Var6.getClass();
            FrameLayout frameLayout = t1Var6.w;
            k kVar2 = this.m2;
            if (kVar2 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            frameLayout.setBackground(kVar2.f(i.rounded_dialog_24dp));
            t1 t1Var7 = this.A2;
            t1Var7.getClass();
            t1Var7.w.setClipToOutline(true);
            i5 = 17;
            i4 = i9;
            f2 = 0.0f;
            i2 = iB;
        } else {
            if (i8 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            i5 = 119;
            f2 = 0.0f;
            i4 = -1;
            i2 = -1;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i4, i5);
        t1 t1Var8 = this.A2;
        t1Var8.getClass();
        t1Var8.w.setLayoutParams(layoutParams);
        if (C1()) {
            t1 t1Var9 = this.A2;
            t1Var9.getClass();
            t1Var9.w.setBackground(new ColorDrawable(0));
        }
        int i10 = d.b[A1().ordinal()];
        if (i10 != 1) {
            int i11 = 10;
            in.swiggy.android.commonapp.navigator.a aVar3 = this.f2;
            if (i10 == 2) {
                String strN2 = N1();
                d0 d0Var = this.u2;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                String strS = b0.s(strN2, d0Var.i());
                Uri uri = Uri.parse(strS);
                boolean z4 = B1() == BusinessLine.Dineout || x.q(uri.getQueryParameter(CollectionLinkProcessor.THEME), "dineout", true);
                String queryParameter = uri.getQueryParameter("darkTheme");
                if (queryParameter == null || (boolQ0 = StringsKt.q0(queryParameter)) == null) {
                    boolQ0 = (Boolean) aVar3.getValue(this, kVarArr[30]);
                }
                d0 d0Var2 = this.u2;
                if (d0Var2 == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                boolean zI = d0Var2.i();
                boolean z5 = !z4 || (boolQ0 != null && (zI || !boolQ0.booleanValue()));
                if (!z4) {
                    zI = Intrinsics.e(boolQ0, Boolean.TRUE);
                }
                this.h2 = z4 ? Boolean.valueOf(zI) : null;
                this.g2 = z4 && z5 && zI;
                LynxData lynxData = new LynxData(strS, false, 0, null, Intrinsics.e((Boolean) this.U1.getValue(this, kVarArr[24]), Boolean.TRUE) ? x0.b(SwiggyLynxPluginData.DynamicHeightWebViewPluginData.f64925a) : EmptySet.f87282a, null, false, null, 238, null);
                Intent intent = new Intent(requireActivity(), (Class<?>) LynxActivity.class);
                intent.putExtra("landingActivity", "webviewV2");
                intent.putExtras(new in.swiggy.android.swiggylynx.ui.fragment.m(lynxData, (String) this.Z.getValue(this, kVarArr[10]), null, 24).c());
                intent.putExtra("isExternalWidget", true);
                intent.putExtra("widgetBackgroundTransparency", C1());
                intent.putExtra("cross_button_postion", E1());
                if (z5) {
                    intent.putExtra("darkTheme", zI);
                }
                Bundle extras = intent.getExtras();
                extras.getClass();
                LynxFragment lynxFragment = new LynxFragment();
                lynxFragment.setArguments(extras);
                this.C2 = lynxFragment;
                q1 q1VarBeginTransaction = getChildFragmentManager().beginTransaction();
                q1VarBeginTransaction.getClass();
                t1 t1Var10 = this.A2;
                t1Var10.getClass();
                int id = t1Var10.w.getId();
                LynxFragment lynxFragment2 = this.C2;
                if (lynxFragment2 == null) {
                    Intrinsics.l("lynxFragment");
                    throw null;
                }
                q1VarBeginTransaction.g(id, lynxFragment2, null, 1);
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                LynxFragment lynxFragment3 = this.C2;
                if (lynxFragment3 == null) {
                    Intrinsics.l("lynxFragment");
                    throw null;
                }
                lynxFragment3.z2 = new DynamicWidgetFragment$initWebViewBanner$2(this);
                Integer numY1 = y1();
                if (numY1 != null && (iIntValue3 = numY1.intValue()) > 0 && z1()) {
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new DynamicWidgetFragment$initWebViewBanner$3$1(this, iIntValue3, null), 2);
                }
            } else if (i10 != 3) {
                int i12 = 7;
                if (i10 == 4) {
                    t1 t1Var11 = this.A2;
                    t1Var11.getClass();
                    ViewStub viewStub = (ViewStub) t1Var11.z.f6552a;
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                    String string = M1().getString("android_external_widget_video_config", "{\"show_progress_bar\":false,\"is_video_muted\": false,\"show_mute_button\": false}");
                    String str = string != null ? string : "{\"show_progress_bar\":false,\"is_video_muted\": false,\"show_mute_button\": false}";
                    r rVar = t.f32023a;
                    rVar.getClass();
                    in.swiggy.android.dynamicwidget.model.c cVar = (in.swiggy.android.dynamicwidget.model.c) rVar.b(str, in.swiggy.android.dynamicwidget.model.c.Companion.serializer());
                    boolean zB = cVar.b();
                    final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    ref$BooleanRef.f87424a = cVar.c();
                    boolean zA = cVar.a();
                    t1 t1Var12 = this.A2;
                    t1Var12.getClass();
                    z zVar = (z) t1Var12.z.b;
                    if (zVar instanceof u4) {
                        this.F2 = false;
                        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        u4 u4Var = (u4) zVar;
                        AppCompatImageView appCompatImageView = u4Var.y;
                        appCompatImageView.getClass();
                        ref$ObjectRef.f87429a = appCompatImageView;
                        StyledPlayerView styledPlayerView = u4Var.A;
                        styledPlayerView.getClass();
                        styledPlayerView.setResizeMode(1);
                        int i13 = iArr[D1().ordinal()];
                        if (i13 == 1) {
                            styledPlayerView.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(in.swiggy.android.apputils.x.b(getF30397e(), 24), 7));
                            styledPlayerView.setClipToOutline(true);
                        } else if (i13 == 2) {
                            k kVar3 = this.m2;
                            if (kVar3 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            styledPlayerView.setBackground(kVar3.f(i.rounded_dialog_24dp));
                            styledPlayerView.setClipToOutline(true);
                        }
                        Context context = getF30397e();
                        if (context != null) {
                            this.D2 = new com.google.android.exoplayer2.q(context).a();
                        }
                        e0 e0Var = this.D2;
                        if (e0Var == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        this.E2 = new in.swiggy.android.commonsui.exoplayer.f(e0Var, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(22, styledPlayerView, this));
                        e0 e0Var2 = this.D2;
                        if (e0Var2 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        styledPlayerView.setPlayer(e0Var2);
                        e0 e0Var3 = this.D2;
                        if (e0Var3 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var3.v(true);
                        if (((Boolean) this.o2.getF87262a()).booleanValue()) {
                            t1 t1Var13 = this.A2;
                            t1Var13.getClass();
                            int i14 = t1Var13.w.getLayoutParams().width;
                            Integer numValueOf = Integer.valueOf(i14);
                            if (i14 <= 0) {
                                numValueOf = null;
                            }
                            int iIntValue5 = numValueOf != null ? numValueOf.intValue() : ((in.swiggy.android.commons.utils.contextservice.b) I1()).b.d();
                            t1 t1Var14 = this.A2;
                            t1Var14.getClass();
                            int i15 = t1Var14.w.getLayoutParams().height;
                            Integer numValueOf2 = Integer.valueOf(i15);
                            if (i15 <= 0) {
                                numValueOf2 = null;
                            }
                            int iIntValue6 = numValueOf2 != null ? numValueOf2.intValue() : ((in.swiggy.android.commons.utils.contextservice.b) I1()).b.c();
                            Uri uri2 = Uri.parse(N1());
                            uri2.getClass();
                            Context context2 = styledPlayerView.getContext();
                            context2.getClass();
                            BusinessLine businessLineB1 = B1();
                            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                            strN1 = uri2.toString();
                            strN1.getClass();
                            String strA = in.swiggy.android.commons.utils.imageutil.c.a(strN1);
                            if (strA == null) {
                                z3 = zA;
                            } else {
                                if (uri2.getAuthority() != null) {
                                    z3 = zA;
                                    if (!in.swiggy.android.commons.utils.imageutil.g.u.f(StringsKt.n0(strA, IOUtils.DIR_SEPARATOR_UNIX))) {
                                    }
                                } else {
                                    z3 = zA;
                                }
                                String strEncode = Uri.encode(strA, RemoteSettings.FORWARD_SLASH_STRING);
                                strEncode.getClass();
                                strN1 = in.swiggy.android.commons.utils.imageutil.g.r(strEncode, context2, iIntValue6, iIntValue5, false, businessLineB1, false);
                                String authority = uri2.getAuthority();
                                if (authority != null) {
                                    strN1 = Uri.parse(strN1).buildUpon().authority(authority).build().toString();
                                    strN1.getClass();
                                }
                            }
                        } else {
                            z3 = zA;
                            strN1 = N1();
                        }
                        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                        Context context3 = styledPlayerView.getContext();
                        context3.getClass();
                        j0 j0VarProvidesMediaSource$default = VideoPlayerUtil.providesMediaSource$default(videoPlayerUtil, context3, M1(), strN1, null, 8, null);
                        e0 e0Var4 = this.D2;
                        if (e0Var4 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var4.k(j0VarProvidesMediaSource$default);
                        e0 e0Var5 = this.D2;
                        if (e0Var5 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var5.b();
                        e0 e0Var6 = this.D2;
                        if (e0Var6 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var6.f0(1);
                        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                        e0 e0Var7 = this.D2;
                        if (e0Var7 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        final float fO = e0Var7.O();
                        e0 e0Var8 = this.D2;
                        if (e0Var8 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var8.T((z3 || !ref$BooleanRef.f87424a) ? fO : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        int i16 = d.f51398c[E1().ordinal()];
                        if (i16 == 1) {
                            i6 = 0;
                            u4Var.z.setVisibility(0);
                            ref$ObjectRef.f87429a = appCompatImageView;
                        } else if (i16 != 2) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            u4Var.w.setVisibility(0);
                            AppCompatImageView appCompatImageView2 = u4Var.x;
                            appCompatImageView2.getClass();
                            ref$ObjectRef.f87429a = appCompatImageView2;
                        }
                        if (z3) {
                            ((AppCompatImageView) ref$ObjectRef.f87429a).setVisibility(i6);
                            U1(ref$BooleanRef.f87424a, fO, (AppCompatImageView) ref$ObjectRef.f87429a);
                            ref$BooleanRef.f87424a = !ref$BooleanRef.f87424a;
                            ((AppCompatImageView) ref$ObjectRef.f87429a).setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.fragments.dynamicWidget.b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
                                    Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                                    this.f51392a.U1(ref$BooleanRef3.f87424a, fO, (AppCompatImageView) ref$ObjectRef.f87429a);
                                    ref$BooleanRef3.f87424a = !ref$BooleanRef3.f87424a;
                                }
                            });
                        }
                        e0 e0Var9 = this.D2;
                        if (e0Var9 == null) {
                            Intrinsics.l("videoPlayer");
                            throw null;
                        }
                        e0Var9.W(new g(zB, this, zVar, ref$BooleanRef2, strN1, styledPlayerView));
                    }
                } else {
                    if (i10 != 5) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    t1 t1Var15 = this.A2;
                    t1Var15.getClass();
                    ViewStub viewStub2 = (ViewStub) t1Var15.y.f6552a;
                    if (viewStub2 != null) {
                        viewStub2.inflate();
                    }
                    t1 t1Var16 = this.A2;
                    t1Var16.getClass();
                    z zVar2 = (z) t1Var16.y.b;
                    if (zVar2 instanceof t4) {
                        t4 t4Var = (t4) zVar2;
                        SwiggyImageView swiggyImageView = t4Var.w;
                        DLSLottieAnimationView dLSLottieAnimationView = t4Var.D;
                        dLSLottieAnimationView.getClass();
                        this.G2 = dLSLottieAnimationView;
                        if (((List) this.C1.getValue(this, kVarArr[22])) != null) {
                            O1().U3().c();
                        }
                        kotlin.reflect.k kVar4 = kVarArr[21];
                        in.swiggy.android.commonapp.navigator.a aVar4 = this.A1;
                        List list = (List) aVar4.getValue(this, kVar4);
                        if (list != null && !list.isEmpty()) {
                            com.airbnb.lottie.j0 j0Var = new com.airbnb.lottie.j0(dLSLottieAnimationView);
                            List list2 = (List) aVar4.getValue(this, kVarArr[21]);
                            String id2 = (list2 == null || (dynamicData2 = (DynamicData) list2.get(0)) == null) ? null : dynamicData2.getId();
                            List list3 = (List) aVar4.getValue(this, kVarArr[21]);
                            j0Var.a(id2, (list3 == null || (dynamicData = (DynamicData) list3.get(0)) == null) ? null : dynamicData.getValue());
                            dLSLottieAnimationView.setTextDelegate(j0Var);
                        }
                        if (this.Z1 == PopUpSource.POPUP_SOURCE_HABIT_FORMING) {
                            swiggyImageView.setAlpha(f2);
                            swiggyImageView.setVisibility(0);
                            ViewPropertyAnimator duration = swiggyImageView.animate().alpha(1.0f).setDuration(500L);
                            duration.getClass();
                            duration.start();
                            DLSLottieAnimationView dLSLottieAnimationView2 = this.G2;
                            if (dLSLottieAnimationView2 == null) {
                                Intrinsics.l("lottieAnimationView");
                                throw null;
                            }
                            if (!dLSLottieAnimationView2.isLaidOut() || dLSLottieAnimationView2.isLayoutRequested()) {
                                i7 = 0;
                                dLSLottieAnimationView2.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(this, i12));
                            } else if (isAdded()) {
                                DLSLottieAnimationView dLSLottieAnimationView3 = this.G2;
                                if (dLSLottieAnimationView3 == null) {
                                    Intrinsics.l("lottieAnimationView");
                                    throw null;
                                }
                                dLSLottieAnimationView3.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                DLSLottieAnimationView dLSLottieAnimationView4 = this.G2;
                                if (dLSLottieAnimationView4 == null) {
                                    Intrinsics.l("lottieAnimationView");
                                    throw null;
                                }
                                dLSLottieAnimationView4.i();
                                utils.b bVar = this.Y1;
                                if (bVar != null) {
                                    float fC = bVar.c();
                                    utils.b bVar2 = this.Y1;
                                    if (bVar2 != null) {
                                        float fD = bVar2.d();
                                        try {
                                            utils.b bVar3 = this.Y1;
                                            i7 = 0;
                                            try {
                                                float fB3 = (bVar3 != null ? bVar3.b() : dLSLottieAnimationView2.getWidth()) / dLSLottieAnimationView2.getWidth();
                                                dLSLottieAnimationView2.setScaleX(fB3);
                                                dLSLottieAnimationView2.setScaleY(fB3);
                                                dLSLottieAnimationView2.setPivotX(dLSLottieAnimationView2.getWidth() / 2.0f);
                                                dLSLottieAnimationView2.setPivotY(dLSLottieAnimationView2.getHeight() / 2.0f);
                                                int[] iArr2 = new int[2];
                                                dLSLottieAnimationView2.getLocationOnScreen(iArr2);
                                                float f3 = iArr2[0];
                                                float f4 = iArr2[1];
                                                float width = fC - (((dLSLottieAnimationView2.getWidth() * dLSLottieAnimationView2.getScaleX()) / 2.0f) + f3);
                                                float height = fD - (((dLSLottieAnimationView2.getHeight() * dLSLottieAnimationView2.getScaleY()) / 2.0f) + f4);
                                                dLSLottieAnimationView2.setTranslationX(dLSLottieAnimationView2.getTranslationX() + width);
                                                dLSLottieAnimationView2.setTranslationY(dLSLottieAnimationView2.getTranslationY() + height);
                                                DLSLottieAnimationView dLSLottieAnimationView5 = this.G2;
                                                if (dLSLottieAnimationView5 == null) {
                                                    Intrinsics.l("lottieAnimationView");
                                                    throw null;
                                                }
                                                this.K2 = dLSLottieAnimationView5.getScaleX();
                                                this.I2 = dLSLottieAnimationView5.getTranslationX();
                                                this.J2 = dLSLottieAnimationView5.getTranslationY();
                                                DLSLottieAnimationView dLSLottieAnimationView6 = this.G2;
                                                if (dLSLottieAnimationView6 == null) {
                                                    Intrinsics.l("lottieAnimationView");
                                                    throw null;
                                                }
                                                ViewPropertyAnimator viewPropertyAnimatorWithEndAction = dLSLottieAnimationView6.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setInterpolator(new AccelerateDecelerateInterpolator()).setStartDelay(200L).withEndAction(new com.google.android.material.snackbar.g(this, i11));
                                                viewPropertyAnimatorWithEndAction.getClass();
                                                utils.b bVar4 = this.Y1;
                                                if (bVar4 != null) {
                                                    bVar4.a().invoke();
                                                }
                                                viewPropertyAnimatorWithEndAction.start();
                                            } catch (Exception unused) {
                                            }
                                        } catch (Exception unused2) {
                                            i7 = 0;
                                        }
                                    } else {
                                        i7 = 0;
                                    }
                                } else {
                                    i7 = 0;
                                }
                            } else {
                                i7 = 0;
                            }
                        } else {
                            i7 = 0;
                            dLSLottieAnimationView.j();
                        }
                        int i17 = d.f51398c[E1().ordinal()];
                        if (i17 == 1) {
                            t4Var.x.setVisibility(i7);
                        } else if (i17 == 2) {
                            t4Var.y.setVisibility(i7);
                        }
                        dLSLottieAnimationView.c(new e(this, dLSLottieAnimationView, zVar2));
                    }
                }
            } else {
                if (B1() == BusinessLine.Dineout && Intrinsics.e((Boolean) aVar3.getValue(this, kVarArr[30]), Boolean.TRUE)) {
                    d0 d0Var3 = this.u2;
                    if (d0Var3 == null) {
                        Intrinsics.l("themeManager");
                        throw null;
                    }
                    boolValueOf = Boolean.valueOf(d0Var3.i());
                } else {
                    boolValueOf = (Boolean) aVar3.getValue(this, kVarArr[30]);
                }
                this.h2 = boolValueOf;
                Boolean bool = Boolean.TRUE;
                this.g2 = Intrinsics.e(boolValueOf, bool);
                t1 t1Var17 = this.A2;
                t1Var17.getClass();
                ViewStub viewStub3 = (ViewStub) t1Var17.x.f6552a;
                if (viewStub3 != null) {
                    viewStub3.inflate();
                }
                t1 t1Var18 = this.A2;
                t1Var18.getClass();
                z zVar3 = (z) t1Var18.x.b;
                if (zVar3 instanceof s4) {
                    boolean zE = Intrinsics.e(boolValueOf, bool);
                    ObservableField observableFieldX3 = O1().X3();
                    in.swiggy.android.commons.utils.contextservice.c cVarI1 = I1();
                    s4 s4Var = (s4) zVar3;
                    ImageView imageView = s4Var.y;
                    int height2 = imageView.getHeight();
                    int width2 = imageView.getWidth();
                    String strN3 = N1();
                    BusinessLine businessLineB2 = B1();
                    if (zE) {
                        d0 d0Var4 = this.u2;
                        if (d0Var4 == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        if (d0Var4.h()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    observableFieldX3.f(((in.swiggy.android.commons.utils.contextservice.b) cVarI1).x(height2, width2, strN3, businessLineB2, zE, z2));
                    int i18 = d.f51398c[E1().ordinal()];
                    if (i18 == 1) {
                        s4Var.w.setVisibility(0);
                    } else if (i18 == 2) {
                        s4Var.x.setVisibility(0);
                    }
                    Integer numY2 = y1();
                    if (numY2 != null && (iIntValue4 = numY2.intValue()) > 0 && z1()) {
                        LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                        n.w(lifecycleScope2, kotlinx.coroutines.internal.m.f88127a, null, new DynamicWidgetFragment$initImageBanner$1$1(this, iIntValue4, null), 2);
                    }
                }
            }
        } else {
            x1(DynamicWidgetDismissType.OTHER);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new in.swiggy.android.commonsui.ui.fragment.d(this, 2));
        }
        if (!Intrinsics.e((Boolean) this.X1.getValue(this, kVarArr[25]), Boolean.FALSE)) {
            String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d("{}", L1().getString(m.banner_type), A1().toString()), L1().getString(m.card_type), D1().toString()), L1().getString(m.url), N1());
            String string2 = L1().getString(m.entityId);
            String strH2 = H1();
            if (strH2 == null) {
                strH2 = "";
            }
            String strD2 = in.swiggy.android.searchutils.c.d(strD, string2, strH2);
            String str2 = (String) this.e2.getValue(this, kVarArr[29]);
            if (str2 != null) {
                strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.order_id), str2);
            }
            String str3 = (String) this.b2.getValue(this, kVarArr[26]);
            if (str3 != null) {
                strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.item_id), str3);
            }
            String str4 = (String) this.c2.getValue(this, kVarArr[27]);
            if (str4 != null) {
                strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.store_id), str4);
            }
            String str5 = (String) this.d2.getValue(this, kVarArr[28]);
            if (str5 != null) {
                strD2 = in.swiggy.android.searchutils.c.d(strD2, L1().getString(m.order_type), str5);
            }
            String strV1 = v1(x.t(strD2, RemoteSettings.FORWARD_SLASH_STRING, "", false));
            HashMap map = new HashMap();
            if (B1() == BusinessLine.Instamart || this.Z1 == PopUpSource.POPUP_SOURCE_HABIT_FORMING) {
                map.put("bl", "IM");
            }
            in.swiggy.android.analytics.interfaces.a aVar5 = this.r2;
            if (aVar5 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarI = aVar5.i((String) this.A0.getValue(this, kVarArr[13]), "impression-popup-widget", H1(), "", strV1, map);
            in.swiggy.android.analytics.interfaces.a aVar6 = this.r2;
            if (aVar6 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            aVar6.a(cVarI);
        }
        if (Build.VERSION.SDK_INT < 28 || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setNavigationBarDividerColor(0);
    }

    public final String v1(String str) {
        ArrayList<DynamicInfoV2> arrayList;
        List list = (List) this.C1.getValue(this, M2[22]);
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DynamicInfoV2) obj).getDynamicValue() instanceof DynamicValue.Value) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            for (DynamicInfoV2 dynamicInfoV2 : arrayList) {
                String key = dynamicInfoV2.getKey();
                DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
                dynamicValue.getClass();
                str = in.swiggy.android.searchutils.c.d(str, key, ((DynamicValue.Value) dynamicValue).getValue());
            }
        }
        return str;
    }

    public final void w1() {
        if (this.i2) {
            return;
        }
        this.i2 = true;
        CTA ctaF1 = F1();
        String link = ctaF1 != null ? ctaF1.getLink() : null;
        if (link != null && link.length() != 0) {
            try {
                if (Intrinsics.e(Uri.parse(link).getQueryParameter("tag"), "moviebeam")) {
                    in.swiggy.android.moviebeam.context.b.i();
                }
            } catch (Exception e2) {
                w.f("DynamicWidgetFragment", "Exception parsing deeplink:", e2);
            }
        }
        if (this.Z1 != PopUpSource.POPUP_SOURCE_HABIT_FORMING) {
            dismissAllowingStateLoss();
            return;
        }
        if (this.G2 == null) {
            dismissAllowingStateLoss();
            return;
        }
        t1 t1Var = this.A2;
        t1Var.getClass();
        z zVar = (z) t1Var.y.b;
        if (zVar instanceof t4) {
            ((t4) zVar).y.setClickable(false);
            DLSLottieAnimationView dLSLottieAnimationView = this.G2;
            if (dLSLottieAnimationView == null) {
                Intrinsics.l("lottieAnimationView");
                throw null;
            }
            dLSLottieAnimationView.setProgress(1.0f);
            DLSLottieAnimationView dLSLottieAnimationView2 = this.G2;
            if (dLSLottieAnimationView2 == null) {
                Intrinsics.l("lottieAnimationView");
                throw null;
            }
            dLSLottieAnimationView2.setSpeed(-1.0f);
            DLSLottieAnimationView dLSLottieAnimationView3 = this.G2;
            if (dLSLottieAnimationView3 == null) {
                Intrinsics.l("lottieAnimationView");
                throw null;
            }
            dLSLottieAnimationView3.c(new e1(6, this, zVar));
            DLSLottieAnimationView dLSLottieAnimationView4 = this.G2;
            if (dLSLottieAnimationView4 != null) {
                dLSLottieAnimationView4.j();
            } else {
                Intrinsics.l("lottieAnimationView");
                throw null;
            }
        }
    }

    public final void x1(DynamicWidgetDismissType dynamicWidgetDismissType) {
        dynamicWidgetDismissType.getClass();
        if (this.i2) {
            return;
        }
        S1(dynamicWidgetDismissType);
        w1();
    }

    public final Integer y1() {
        return (Integer) this.C0.getValue(this, M2[14]);
    }

    public final boolean z1() {
        return ((Boolean) this.c0.getValue(this, M2[11])).booleanValue();
    }
}
