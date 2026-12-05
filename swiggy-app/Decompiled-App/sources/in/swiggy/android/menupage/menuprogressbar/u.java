package in.swiggy.android.menupage.menuprogressbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.menuprogressbar.MenuProgressBarState;
import in.swiggy.android.menupage.databinding.t0;
import in.swiggy.android.menupage.databinding.y;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImagePosition;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f56471a = new u();

    public static double a(MenuFragmentV4 menuFragmentV4, String str) {
        ICartServiceProvider iCartServiceProvider = menuFragmentV4.C0;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        if (str == null) {
            str = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null)).getCart();
        return cart != null ? cart.l() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static MenuProgressBarState b(OfferNudgePresentationInfo offerNudgePresentationInfo, Boolean bool, boolean z, MenuFragmentV4 menuFragmentV4) {
        String name;
        CircularProgressIndicator circularProgressIndicator;
        Integer progress;
        Integer progress2;
        Integer progress3;
        try {
            if (offerNudgePresentationInfo.equals(new OfferNudgePresentationInfo((String) null, (String) null, (Integer) null, false, (InlineImage) null, (InlineImage) null, 127))) {
                return MenuProgressBarState.DEFAULT;
            }
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var != null && (circularProgressIndicator = t0Var.z) != null) {
                Integer progress4 = offerNudgePresentationInfo.getProgress();
                if (progress4 != null && progress4.intValue() == 100) {
                    return MenuProgressBarState.UNLOCKED;
                }
                if (z && ((progress3 = offerNudgePresentationInfo.getProgress()) == null || progress3.intValue() != 100)) {
                    if (circularProgressIndicator.getVisibility() == 0 && circularProgressIndicator.getProgress() == 100) {
                        return MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE;
                    }
                }
                if (!z && ((progress2 = offerNudgePresentationInfo.getProgress()) == null || progress2.intValue() != 100)) {
                    if (bool.equals(Boolean.TRUE)) {
                        return MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE;
                    }
                }
                if (!z && ((progress = offerNudgePresentationInfo.getProgress()) == null || progress.intValue() != 100)) {
                    if (circularProgressIndicator.getVisibility() == 0 && circularProgressIndicator.getProgress() == 100) {
                        return MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE;
                    }
                }
                Integer progress5 = offerNudgePresentationInfo.getProgress();
                if (progress5 != null && progress5.intValue() == 100) {
                    return MenuProgressBarState.DEFAULT;
                }
                return MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE;
            }
            return MenuProgressBarState.DEFAULT;
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
            return MenuProgressBarState.DEFAULT;
        }
    }

    public static float c(MenuFragmentV4 menuFragmentV4, in.swiggy.android.mvvm.services.k kVar, boolean z) {
        int i2;
        if (menuFragmentV4.J1()) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_84dp;
        } else if (menuFragmentV4.L1() && z) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_170dp;
        } else if (menuFragmentV4.L1() && ((in.swiggy.android.menupage.viewmodel.s) menuFragmentV4.u1()).D.Q.b) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_135dp;
        } else if (menuFragmentV4.L1()) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_125dp;
        } else if (z) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_133dp;
        } else {
            i2 = (((in.swiggy.android.menupage.viewmodel.s) menuFragmentV4.u1()).D.v.b && !((in.swiggy.android.menupage.viewmodel.s) menuFragmentV4.u1()).D.H.b && ((in.swiggy.android.menupage.viewmodel.s) menuFragmentV4.u1()).D.Q.b) ? in.swiggy.android.commonsui.ui.g.dimen_98dp : in.swiggy.android.commonsui.ui.g.dimen_88dp;
        }
        return kVar.n(i2);
    }

    public static long d(int i2, int i3) {
        return Math.abs((long) Math.ceil(((i3 - i2) / 100.0f) * 250.0f));
    }

    public static boolean f(MenuFragmentV4 menuFragmentV4, OfferNudgePresentationInfo offerNudgePresentationInfo) {
        t0 t0Var = menuFragmentV4.m2;
        return (t0Var == null || !Intrinsics.e(t0Var.F.getText().toString(), offerNudgePresentationInfo.getHeader()) || Intrinsics.e(t0Var.L.getText().toString(), offerNudgePresentationInfo.getSubHeader())) ? false : true;
    }

    public static void g(CircularProgressIndicator circularProgressIndicator) {
        circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
        layoutParams.height = circularProgressIndicator.getMeasuredHeight();
        circularProgressIndicator.setLayoutParams(layoutParams);
    }

    public static ObjectAnimator h(ProgressBar progressBar, int i2, long j2) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), i2);
        objectAnimatorOfInt.setDuration(j2);
        return objectAnimatorOfInt;
    }

    public static void i(MenuFragmentV4 menuFragmentV4) {
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            LinearLayout linearLayout = t0Var.H;
            linearLayout.getClass();
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.B;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.N;
            dLSLottieAnimationView2.getClass();
            DLSLottieAnimationView dLSLottieAnimationView3 = t0Var.O;
            dLSLottieAnimationView3.getClass();
            linearLayout.setVisibility(8);
            circularProgressIndicator.setVisibility(8);
            circularProgressIndicator2.setVisibility(8);
            dlsTextView.setVisibility(8);
            dlsTextView2.setVisibility(8);
            dlsTextView3.setVisibility(8);
            dLSLottieAnimationView2.setVisibility(8);
            dLSLottieAnimationView3.setVisibility(8);
            dLSLottieAnimationView.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = circularProgressIndicator2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
            }
            g(circularProgressIndicator2);
            g(circularProgressIndicator);
            circularProgressIndicator.setProgress(0);
            circularProgressIndicator2.setProgress(0);
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams2.height = linearLayout.getMeasuredHeight();
            linearLayout.setLayoutParams(layoutParams2);
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void j(MenuProgressBarState menuProgressBarState, SharedPreferences sharedPreferences) {
        String name;
        List offerNudgePresentationInfo;
        OfferNudgePresentationInfo offerNudgePresentationInfo2;
        try {
            NudgeOfferDetails nudgeOfferDetailsA = in.swiggy.android.feature.menuprogressbar.a.a(sharedPreferences);
            if (nudgeOfferDetailsA != null && (offerNudgePresentationInfo = nudgeOfferDetailsA.getOfferNudgePresentationInfo()) != null && (offerNudgePresentationInfo2 = (OfferNudgePresentationInfo) offerNudgePresentationInfo.get(0)) != null) {
                offerNudgePresentationInfo2.l(menuProgressBarState.name());
            }
            if (nudgeOfferDetailsA != null) {
                try {
                    com.facebook.appevents.internal.e.P(sharedPreferences, "MenuProgressBarCacheData", kotlin.jvm.internal.m.t().c(nudgeOfferDetailsA));
                } catch (Exception e2) {
                    w.e("k", e2.toString());
                }
            }
        } catch (Exception e3) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e3.toString());
        }
    }

    public static void k(DlsTextView dlsTextView, String str, InlineImage inlineImage, boolean z) {
        String strM;
        CharSequence charSequenceA;
        CharSequence charSequenceFromHtml = str;
        if (inlineImage == null) {
            if (z) {
                charSequenceFromHtml = Html.fromHtml(str);
            }
            dlsTextView.setText(charSequenceFromHtml);
            return;
        }
        String placeholderText = inlineImage.getPlaceholderText();
        if (z) {
            charSequenceA = Html.fromHtml(str);
            if (placeholderText != null && inlineImage.getPosition() == InlineImagePosition.PREFIX) {
                charSequenceA = new SpannableStringBuilder(placeholderText.concat(" ")).append(charSequenceA);
            } else if (placeholderText != null) {
                charSequenceA = new SpannableStringBuilder(charSequenceA).append((CharSequence) " ".concat(placeholderText));
            }
            charSequenceA.getClass();
        } else {
            if (placeholderText == null || inlineImage.getPosition() != InlineImagePosition.PREFIX) {
                strM = placeholderText != null ? defpackage.w.m(str, " ", placeholderText) : str;
            } else {
                strM = defpackage.w.m(placeholderText, " ", str);
            }
            in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
            eVar.i(strM);
            Context context = dlsTextView.getContext();
            context.getClass();
            charSequenceA = eVar.a(context);
        }
        dlsTextView.setText(charSequenceA);
        String url = inlineImage.getUrl();
        if (url == null) {
            return;
        }
        Context context2 = dlsTextView.getContext();
        context2.getClass();
        Activity activityQ = com.facebook.appevents.internal.e.q(context2);
        if (activityQ == null || activityQ.isDestroyed() || activityQ.isFinishing()) {
            return;
        }
        int dimensionPixelSize = dlsTextView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_17dp);
        com.bumptech.glide.o oVarE = com.bumptech.glide.c.b(activityQ).e(activityQ);
        if (!x.x(url, "http://", false) && !x.x(url, "https://", false)) {
            url = "https://media-assets.swiggy.com/swiggy/image/upload/".concat(url);
        }
        com.bumptech.glide.l lVarT = oVarE.t(url);
        lVarT.Q(new i(dimensionPixelSize, dlsTextView, str, inlineImage, z), null, lVarT, com.bumptech.glide.util.f.f15609a);
    }

    public static void l(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            t0Var.B.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            circularProgressIndicator.setVisibility(0);
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.setProgress(1.0f);
            dLSLottieAnimationView2.setVisibility(8);
            float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            AnimatorSet animatorSet = new AnimatorSet();
            int progress = circularProgressIndicator2.getProgress();
            Integer progress2 = offerNudgePresentationInfo.getProgress();
            long jD = d(progress, progress2 != null ? progress2.intValue() : 0);
            Integer progress3 = offerNudgePresentationInfo.getProgress();
            ObjectAnimator objectAnimatorH = h(circularProgressIndicator2, progress3 != null ? progress3.intValue() : 0, jD);
            ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) View.TRANSLATION_X, fN, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration.getClass();
            long jCeil = (long) Math.ceil((jD * 40) / 100.0f);
            duration.setStartDelay(jCeil);
            Property property = View.ALPHA;
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration2.getClass();
            long j3 = jD + jCeil;
            duration2.setStartDelay(j3);
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration3.getClass();
            duration3.setStartDelay(j3);
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration4.getClass();
            duration4.setStartDelay(j3);
            animatorSet.play(objectAnimatorH).with(duration).with(duration3).with(duration4).with(duration2);
            animatorSet.setStartDelay(j2);
            animatorSet.start();
            animatorSet.addListener(new j(animatorSet, circularProgressIndicator2, dlsTextView, dlsTextView2, offerNudgePresentationInfo, dlsTextView3, menuFragmentV4, str, kVar, aVar, sharedPreferences, 0));
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void m(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            t0Var.B.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            circularProgressIndicator.setVisibility(0);
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.setProgress(1.0f);
            float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            dLSLottieAnimationView2.setAlpha(1.0f);
            dLSLottieAnimationView2.setMaxProgress(1.0f);
            dLSLottieAnimationView2.setProgress(1.0f);
            dLSLottieAnimationView2.setVisibility(0);
            circularProgressIndicator2.setProgress(100);
            circularProgressIndicator2.setAlpha(1.0f);
            circularProgressIndicator2.setVisibility(0);
            Property property = View.ALPHA;
            ObjectAnimator duration = ObjectAnimator.ofFloat(dLSLottieAnimationView2, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration.getClass();
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration2.getClass();
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView3, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration3.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(duration).with(duration2).with(duration3);
            animatorSet.setStartDelay(j2);
            animatorSet.start();
            animatorSet.addListener(new m(animatorSet, dLSLottieAnimationView2, dlsTextView3, dlsTextView, offerNudgePresentationInfo, dlsTextView2, circularProgressIndicator2, fN, kVar, menuFragmentV4, str, aVar, sharedPreferences));
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void n(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        String name;
        int i2 = 0;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            t0Var.B.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            circularProgressIndicator.setVisibility(0);
            circularProgressIndicator2.setVisibility(8);
            dlsTextView.setVisibility(8);
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.setProgress(1.0f);
            dLSLottieAnimationView2.clearAnimation();
            dLSLottieAnimationView2.setVisibility(0);
            dLSLottieAnimationView2.setAlpha(1.0f);
            dLSLottieAnimationView2.setMinFrame(33);
            dLSLottieAnimationView2.setProgress(0.43f);
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            ObjectAnimator duration = ObjectAnimator.ofFloat(dLSLottieAnimationView2, (Property<DLSLottieAnimationView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
            duration.getClass();
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration2.getClass();
            duration2.addListener(new n(dlsTextView2, offerNudgePresentationInfo, dlsTextView3, i2));
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(dLSLottieAnimationView2, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration3.getClass();
            duration3.setStartDelay(250L);
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView3, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration4.getClass();
            ObjectAnimator duration5 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
            duration5.getClass();
            duration5.setStartDelay(250L);
            ObjectAnimator duration6 = ObjectAnimator.ofFloat(dlsTextView3, (Property<DlsTextView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
            duration6.getClass();
            duration6.setStartDelay(250L);
            animatorSet.play(duration2).with(duration4).with(duration5).with(duration6).with(duration).with(duration3);
            animatorSet.setStartDelay(j2);
            animatorSet.start();
            animatorSet.addListener(new o(animatorSet, dLSLottieAnimationView2, menuFragmentV4, str, kVar, aVar, sharedPreferences, 0));
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void p(in.swiggy.android.analytics.interfaces.a aVar, String str, OfferNudgePresentationInfo offerNudgePresentationInfo, boolean z, double d2) throws JSONException {
        List unlockedOfferIds;
        String lockedOfferId;
        String nudgeOffersMeta;
        if (str != null) {
            NudgeOfferDetails nudgeOfferDetails = in.swiggy.android.feature.menuprogressbar.a.f49572e;
            JSONObject jSONObjectP = com.appsflyer.internal.k.p(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_forward_progress", z ? "1" : "0");
            jSONObject.put("coupon_text", offerNudgePresentationInfo.getHeader() + " " + offerNudgePresentationInfo.getSubHeader());
            jSONObject.put("unlock_item_total", d2);
            if (nudgeOfferDetails != null && (nudgeOffersMeta = nudgeOfferDetails.getNudgeOffersMeta()) != null) {
                if (StringsKt.T(nudgeOffersMeta)) {
                    nudgeOffersMeta = null;
                }
                if (nudgeOffersMeta != null) {
                    jSONObject.put("nudge_offers_meta", nudgeOffersMeta);
                }
            }
            if (nudgeOfferDetails != null && (lockedOfferId = nudgeOfferDetails.getLockedOfferId()) != null) {
                if (StringsKt.T(lockedOfferId)) {
                    lockedOfferId = null;
                }
                if (lockedOfferId != null) {
                    jSONObject.put("locked_offer_id", lockedOfferId);
                }
            }
            if (nudgeOfferDetails != null && (unlockedOfferIds = nudgeOfferDetails.getUnlockedOfferIds()) != null) {
                List list = unlockedOfferIds.isEmpty() ? null : unlockedOfferIds;
                if (list != null) {
                    jSONObject.put("unlocked_offer_id", CollectionsKt.b0(list, ", ", null, null, null, 62));
                }
            }
            aVar.a(aVar.q("menu", "impression-offer-progress-nudge", JSONObjectInstrumentation.toString(jSONObjectP), null, JSONObjectInstrumentation.toString(jSONObject)));
        }
    }

    public static void r(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        String name;
        ObjectAnimator objectAnimatorH;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dlsTextView3.setVisibility(8);
            dLSLottieAnimationView2.setVisibility(8);
            Integer progress = offerNudgePresentationInfo.getProgress();
            if (progress != null) {
                int iIntValue = progress.intValue();
                g(circularProgressIndicator);
                g(circularProgressIndicator2);
                if (circularProgressIndicator2.getVisibility() == 0) {
                    objectAnimatorH = h(circularProgressIndicator2, iIntValue, d(circularProgressIndicator2.getProgress(), iIntValue));
                } else {
                    dLSLottieAnimationView.setVisibility(8);
                    objectAnimatorH = h(circularProgressIndicator, iIntValue, d(circularProgressIndicator.getProgress(), iIntValue));
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorH);
                animatorSet.setStartDelay(j2);
                animatorSet.addListener(new n(dlsTextView, offerNudgePresentationInfo, dlsTextView2, 1));
                animatorSet.start();
                animatorSet.addListener(new k(animatorSet, menuFragmentV4, str, kVar, aVar, sharedPreferences, 3));
            }
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void t(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, long j2) {
        int i2;
        String name;
        t0 t0Var;
        try {
            y yVar = menuFragmentV4.l2;
            if (yVar == null || (t0Var = menuFragmentV4.m2) == null) {
                return;
            }
            CardView cardView = yVar.B;
            cardView.getClass();
            MaterialCardView materialCardView = yVar.D;
            materialCardView.getClass();
            LinearLayout linearLayout = t0Var.H;
            linearLayout.getClass();
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dLSLottieAnimationView.setVisibility(8);
            dLSLottieAnimationView2.setVisibility(8);
            circularProgressIndicator2.setVisibility(8);
            dlsTextView3.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = circularProgressIndicator2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
            }
            g(circularProgressIndicator2);
            long jD = d(circularProgressIndicator.getProgress(), 0);
            ObjectAnimator objectAnimatorH = h(circularProgressIndicator, 0, jD);
            long jCeil = (long) Math.ceil((jD * 40) / 100.0f);
            float fC = c(menuFragmentV4, kVar, false);
            i2 = 0;
            try {
                ObjectAnimator duration = ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.TRANSLATION_Y, cardView.getTranslationY(), -fC).setDuration(250L);
                duration.getClass();
                duration.setStartDelay(jCeil);
                Property property = View.ALPHA;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(circularProgressIndicator, (Property<CircularProgressIndicator, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration2.getClass();
                duration2.setStartDelay(jCeil);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration3.getClass();
                duration3.setStartDelay(jCeil);
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration4.getClass();
                duration4.setStartDelay(jCeil);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorH).with(duration2).with(duration3).with(duration4).with(duration);
                animatorSet.setStartDelay(j2);
                animatorSet.start();
                h0.n(linearLayout, Long.valueOf(jCeil), new b(circularProgressIndicator, dlsTextView, dlsTextView2, materialCardView, fC, menuFragmentV4, str, kVar, aVar, sharedPreferences, 0));
                return;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            i2 = 0;
        }
        if (u.class.isAnonymousClass()) {
            name = u.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = u.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(i2, 23);
            }
        }
        w.e(name, e.toString());
    }

    public static void u(final MenuFragmentV4 menuFragmentV4, final String str, final in.swiggy.android.mvvm.services.k kVar, final in.swiggy.android.analytics.interfaces.a aVar, final SharedPreferences sharedPreferences, long j2) {
        String name;
        t0 t0Var;
        try {
            y yVar = menuFragmentV4.l2;
            if (yVar == null || (t0Var = menuFragmentV4.m2) == null) {
                return;
            }
            CardView cardView = yVar.B;
            cardView.getClass();
            final MaterialCardView materialCardView = yVar.D;
            materialCardView.getClass();
            LinearLayout linearLayout = t0Var.H;
            linearLayout.getClass();
            final CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            final CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            final DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            final DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dlsTextView3.setVisibility(8);
            dLSLottieAnimationView2.setVisibility(8);
            long jD = d(circularProgressIndicator2.getProgress(), 0);
            ObjectAnimator objectAnimatorH = h(circularProgressIndicator2, 0, jD);
            circularProgressIndicator.setVisibility(4);
            ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) View.TRANSLATION_X, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration.getClass();
            duration.addListener(new in.swiggy.android.clusterwidget.b(10, duration, circularProgressIndicator2));
            double d2 = (jD * 40) / 100.0f;
            duration.setStartDelay((long) Math.ceil(d2));
            final float fC = c(menuFragmentV4, kVar, false);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.TRANSLATION_Y, cardView.getTranslationY(), -fC).setDuration(250L);
            duration2.getClass();
            duration2.setStartDelay((long) Math.ceil(d2));
            Property property = View.ALPHA;
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(dLSLottieAnimationView, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration3.getClass();
            duration3.setStartDelay((long) Math.ceil(d2));
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration4.getClass();
            duration4.setStartDelay((long) Math.ceil(d2));
            ObjectAnimator duration5 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration5.getClass();
            duration5.setStartDelay((long) Math.ceil(d2));
            ObjectAnimator duration6 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration6.getClass();
            duration6.setStartDelay((long) Math.ceil(d2));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorH).with(duration3).with(duration4).with(duration5).with(duration6).with(duration2).with(duration);
            animatorSet.setStartDelay(j2);
            animatorSet.start();
            h0.n(linearLayout, Long.valueOf((long) Math.ceil(d2)), new Function0() { // from class: in.swiggy.android.menupage.menuprogressbar.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    circularProgressIndicator.setVisibility(8);
                    CircularProgressIndicator circularProgressIndicator3 = circularProgressIndicator2;
                    ViewGroup.LayoutParams layoutParams = circularProgressIndicator3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginEnd(0);
                    }
                    u.g(circularProgressIndicator3);
                    circularProgressIndicator3.setVisibility(8);
                    dlsTextView.setVisibility(8);
                    dlsTextView2.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams2 = materialCardView.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.bottomMargin = (int) fC;
                    }
                    u.f56471a.o(menuFragmentV4, str, kVar, aVar, sharedPreferences);
                    return Unit.f87273a;
                }
            });
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    public static void v(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        int i2;
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            t0Var.B.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            circularProgressIndicator.setVisibility(0);
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.setProgress(1.0f);
            dLSLottieAnimationView2.setVisibility(8);
            float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            AnimatorSet animatorSet = new AnimatorSet();
            int progress = circularProgressIndicator2.getProgress();
            Integer progress2 = offerNudgePresentationInfo.getProgress();
            long jD = d(progress, progress2 != null ? progress2.intValue() : 0);
            Integer progress3 = offerNudgePresentationInfo.getProgress();
            ObjectAnimator objectAnimatorH = h(circularProgressIndicator2, progress3 != null ? progress3.intValue() : 0, jD);
            i2 = 0;
            try {
                ObjectAnimator duration = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) View.TRANSLATION_X, fN, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration.getClass();
                long jCeil = (long) Math.ceil((jD * 40) / 100.0f);
                duration.setStartDelay(jCeil);
                Property property = View.ALPHA;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(circularProgressIndicator2, (Property<CircularProgressIndicator, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration2.getClass();
                long j3 = jD + jCeil;
                duration2.setStartDelay(j3);
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration3.getClass();
                duration3.setStartDelay(j3);
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration4.getClass();
                duration4.setStartDelay(j3);
                animatorSet.play(objectAnimatorH).with(duration).with(duration3).with(duration4).with(duration2);
                animatorSet.setStartDelay(j2);
                animatorSet.start();
                animatorSet.addListener(new r(animatorSet, circularProgressIndicator2, dlsTextView3, dlsTextView, offerNudgePresentationInfo, dlsTextView2, dLSLottieAnimationView, circularProgressIndicator, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                return;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            i2 = 0;
        }
        if (u.class.isAnonymousClass()) {
            name = u.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = u.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(i2, 23);
            }
        }
        w.e(name, e.toString());
    }

    public static void w(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, long j2) {
        int i2;
        String name;
        t0 t0Var;
        try {
            y yVar = menuFragmentV4.l2;
            if (yVar == null || (t0Var = menuFragmentV4.m2) == null) {
                return;
            }
            CardView cardView = yVar.B;
            cardView.getClass();
            MaterialCardView materialCardView = yVar.D;
            materialCardView.getClass();
            LinearLayout linearLayout = t0Var.H;
            linearLayout.getClass();
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dLSLottieAnimationView2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = circularProgressIndicator2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
            }
            g(circularProgressIndicator2);
            circularProgressIndicator2.setVisibility(8);
            dlsTextView.setVisibility(8);
            circularProgressIndicator.setVisibility(4);
            dLSLottieAnimationView.setVisibility(0);
            dLSLottieAnimationView.setAlpha(1.0f);
            dLSLottieAnimationView.setMinFrame(33);
            dLSLottieAnimationView.setMaxProgress(1.0f);
            dLSLottieAnimationView.setProgress(1.0f);
            float fC = c(menuFragmentV4, kVar, false);
            i2 = 0;
            try {
                ObjectAnimator duration = ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.TRANSLATION_Y, cardView.getTranslationY(), -fC).setDuration(250L);
                duration.getClass();
                Property property = View.ALPHA;
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(dLSLottieAnimationView, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration2.getClass();
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration3.getClass();
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView3, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                duration4.getClass();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(duration2).with(duration3).with(duration4).with(duration);
                animatorSet.setStartDelay(j2);
                animatorSet.start();
                h0.n(linearLayout, null, new b(circularProgressIndicator, dlsTextView2, dlsTextView3, materialCardView, fC, menuFragmentV4, str, kVar, aVar, sharedPreferences, 1));
                return;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            i2 = 0;
        }
        if (u.class.isAnonymousClass()) {
            name = u.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = u.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(i2, 23);
            }
        }
        w.e(name, e.toString());
    }

    public static void x(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo, long j2) {
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dLSLottieAnimationView2.setVisibility(8);
            circularProgressIndicator.setVisibility(0);
            circularProgressIndicator.setAlpha(1.0f);
            ViewGroup.LayoutParams layoutParams = circularProgressIndicator2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
            }
            g(circularProgressIndicator);
            g(circularProgressIndicator2);
            circularProgressIndicator2.setVisibility(8);
            Property property = View.ALPHA;
            ObjectAnimator duration = ObjectAnimator.ofFloat(dLSLottieAnimationView, (Property<DLSLottieAnimationView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration.getClass();
            int progress = circularProgressIndicator.getProgress();
            Integer progress2 = offerNudgePresentationInfo.getProgress();
            long jD = d(progress, progress2 != null ? progress2.intValue() : 0);
            Integer progress3 = offerNudgePresentationInfo.getProgress();
            ObjectAnimator objectAnimatorH = h(circularProgressIndicator, progress3 != null ? progress3.intValue() : 0, jD);
            objectAnimatorH.setStartDelay(250L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration2.getClass();
            duration2.setStartDelay(250L);
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView3, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
            duration3.getClass();
            duration3.setStartDelay(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(duration).with(objectAnimatorH).with(duration2).with(duration3);
            animatorSet.setStartDelay(j2);
            animatorSet.start();
            animatorSet.addListener(new j(animatorSet, dLSLottieAnimationView, dlsTextView3, dlsTextView, offerNudgePresentationInfo, dlsTextView2, menuFragmentV4, str, kVar, aVar, sharedPreferences, 2));
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01be  */
    /* JADX WARN: Code duplicated, block: B:153:0x020a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0238  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, NudgeOfferDetails nudgeOfferDetails, long j2) {
        char c2;
        char c3;
        List offerNudgePresentationInfo;
        boolean z;
        List offerNudgePresentationInfo2;
        CharSequence text;
        List offerNudgePresentationInfo3;
        List offerNudgePresentationInfo4;
        List offerNudgePresentationInfo5;
        int i2;
        List offerNudgePresentationInfo6;
        List offerNudgePresentationInfo7;
        InlineImage subheaderImage;
        InlineImage headerImage;
        List offerNudgePresentationInfo8;
        List offerNudgePresentationInfo9;
        List offerNudgePresentationInfo10;
        menuFragmentV4.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        if (menuFragmentV4.d2) {
            menuFragmentV4.g2 = new a(menuFragmentV4, str, aVar, sharedPreferences, kVar, nudgeOfferDetails, j2);
            return;
        }
        NudgeOfferDetails nudgeOfferDetails2 = in.swiggy.android.feature.menuprogressbar.a.b;
        if (Intrinsics.e((nudgeOfferDetails == null || (offerNudgePresentationInfo9 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? null : Integer.valueOf(offerNudgePresentationInfo9.size()), (nudgeOfferDetails2 == null || (offerNudgePresentationInfo10 = nudgeOfferDetails2.getOfferNudgePresentationInfo()) == null) ? null : Integer.valueOf(offerNudgePresentationInfo10.size()))) {
            if (nudgeOfferDetails == null || (offerNudgePresentationInfo7 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) {
                i2 = 0;
            } else {
                i2 = 0;
                int i3 = 0;
                for (Object obj : offerNudgePresentationInfo7) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    OfferNudgePresentationInfo offerNudgePresentationInfo11 = (OfferNudgePresentationInfo) obj;
                    NudgeOfferDetails nudgeOfferDetails3 = in.swiggy.android.feature.menuprogressbar.a.b;
                    OfferNudgePresentationInfo offerNudgePresentationInfo12 = (nudgeOfferDetails3 == null || (offerNudgePresentationInfo8 = nudgeOfferDetails3.getOfferNudgePresentationInfo()) == null) ? null : (OfferNudgePresentationInfo) offerNudgePresentationInfo8.get(i3);
                    if (Intrinsics.e(offerNudgePresentationInfo11.getProgress(), offerNudgePresentationInfo12 != null ? offerNudgePresentationInfo12.getProgress() : null)) {
                        if (Intrinsics.e(offerNudgePresentationInfo11.getHeader(), offerNudgePresentationInfo12 != null ? offerNudgePresentationInfo12.getHeader() : null)) {
                            if (Intrinsics.e(offerNudgePresentationInfo11.getSubHeader(), offerNudgePresentationInfo12 != null ? offerNudgePresentationInfo12.getSubHeader() : null)) {
                                InlineImage headerImage2 = offerNudgePresentationInfo11.getHeaderImage();
                                if (Intrinsics.e(headerImage2 != null ? headerImage2.getUrl() : null, (offerNudgePresentationInfo12 == null || (headerImage = offerNudgePresentationInfo12.getHeaderImage()) == null) ? null : headerImage.getUrl())) {
                                    InlineImage subheaderImage2 = offerNudgePresentationInfo11.getSubheaderImage();
                                    if (Intrinsics.e(subheaderImage2 != null ? subheaderImage2.getUrl() : null, (offerNudgePresentationInfo12 == null || (subheaderImage = offerNudgePresentationInfo12.getSubheaderImage()) == null) ? null : subheaderImage.getUrl())) {
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                    i3 = i4;
                }
            }
            if (nudgeOfferDetails != null && (offerNudgePresentationInfo6 = nudgeOfferDetails.getOfferNudgePresentationInfo()) != null && i2 == offerNudgePresentationInfo6.size()) {
                return;
            }
        }
        if (in.swiggy.android.feature.menuprogressbar.a.f49571d) {
            in.swiggy.android.feature.menuprogressbar.a.f49570c = nudgeOfferDetails;
            return;
        }
        in.swiggy.android.feature.menuprogressbar.a.f49572e = nudgeOfferDetails;
        in.swiggy.android.feature.menuprogressbar.a.f49573f = 0;
        int size = (nudgeOfferDetails == null || (offerNudgePresentationInfo5 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? 0 : offerNudgePresentationInfo5.size();
        char c4 = 1;
        if (size <= 1) {
            c4 = 1;
            c2 = 0;
        } else {
            int size2 = ((nudgeOfferDetails == null || (offerNudgePresentationInfo4 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? 1 : offerNudgePresentationInfo4.size()) - 1;
            OfferNudgePresentationInfo offerNudgePresentationInfo13 = (nudgeOfferDetails == null || (offerNudgePresentationInfo3 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? null : (OfferNudgePresentationInfo) offerNudgePresentationInfo3.get(size2);
            offerNudgePresentationInfo13.getClass();
            String state = offerNudgePresentationInfo13.getState();
            Boolean boolValueOf = nudgeOfferDetails != null ? Boolean.valueOf(nudgeOfferDetails.getIsForwardProgress()) : null;
            t0 t0Var = menuFragmentV4.m2;
            DlsTextView dlsTextView = t0Var != null ? t0Var.F : null;
            boolean z2 = Intrinsics.e(state, "NUDGE_WITH_TWO_CIRCLE") && in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.UNLOCKED && Intrinsics.e(boolValueOf, Boolean.FALSE);
            if (!Intrinsics.e(state, "NUDGE_WITH_TWO_CIRCLE") || in.swiggy.android.feature.menuprogressbar.a.f49569a != MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE || !Intrinsics.e(boolValueOf, Boolean.FALSE)) {
                z = false;
            } else if (Intrinsics.e((dlsTextView == null || (text = dlsTextView.getText()) == null) ? null : text.toString(), Html.fromHtml(offerNudgePresentationInfo13.getSubHeader()).toString())) {
                z = true;
            } else {
                z = false;
            }
            if (z2 || z) {
                in.swiggy.android.feature.menuprogressbar.a.f49573f = size2;
                in.swiggy.android.feature.menuprogressbar.a.b = nudgeOfferDetails;
                q(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo13, Boolean.valueOf(((nudgeOfferDetails == null || (offerNudgePresentationInfo2 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? 0 : offerNudgePresentationInfo2.size()) > 1), nudgeOfferDetails != null ? Boolean.valueOf(nudgeOfferDetails.getIsForwardProgress()) : null, j2, z);
                c2 = c4;
            } else {
                c4 = 1;
                c2 = 0;
            }
        }
        if (c2 == 0) {
            if (nudgeOfferDetails == null || nudgeOfferDetails.equals(new NudgeOfferDetails(null, null, false, null, 63))) {
                c3 = c4;
            } else {
                List offerNudgePresentationInfo14 = nudgeOfferDetails.getOfferNudgePresentationInfo();
                if (((offerNudgePresentationInfo14 == null || offerNudgePresentationInfo14.isEmpty()) ? c4 : (char) 0) != 0) {
                    c3 = c4;
                } else {
                    c3 = 0;
                }
            }
            if (c3 != 0) {
                in.swiggy.android.feature.menuprogressbar.a.b = nudgeOfferDetails;
                OfferNudgePresentationInfo offerNudgePresentationInfo15 = new OfferNudgePresentationInfo((String) null, (String) null, (Integer) null, false, (InlineImage) null, (InlineImage) null, 127);
                Boolean bool = Boolean.FALSE;
                q(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo15, bool, bool, j2, false);
                return;
            }
            OfferNudgePresentationInfo offerNudgePresentationInfo16 = (nudgeOfferDetails == null || (offerNudgePresentationInfo = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null) ? null : (OfferNudgePresentationInfo) CollectionsKt.W(0, offerNudgePresentationInfo);
            if (offerNudgePresentationInfo16 != null) {
                in.swiggy.android.feature.menuprogressbar.a.b = nudgeOfferDetails;
                q(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo16, Boolean.valueOf(size > c4 ? c4 : 0), nudgeOfferDetails != null ? Boolean.valueOf(nudgeOfferDetails.getIsForwardProgress()) : null, j2, false);
            }
        }
    }

    public final void o(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        String name;
        List offerNudgePresentationInfo;
        List offerNudgePresentationInfo2;
        try {
            if (in.swiggy.android.feature.menuprogressbar.a.f49570c != null) {
                in.swiggy.android.feature.menuprogressbar.a.f49571d = false;
                NudgeOfferDetails nudgeOfferDetails = in.swiggy.android.feature.menuprogressbar.a.f49570c;
                in.swiggy.android.feature.menuprogressbar.a.f49570c = null;
                e(menuFragmentV4, str, aVar, sharedPreferences, kVar, nudgeOfferDetails, 1000L);
                return;
            }
            boolean z = true;
            int i2 = in.swiggy.android.feature.menuprogressbar.a.f49573f + 1;
            NudgeOfferDetails nudgeOfferDetails2 = in.swiggy.android.feature.menuprogressbar.a.f49572e;
            OfferNudgePresentationInfo offerNudgePresentationInfo3 = (nudgeOfferDetails2 == null || (offerNudgePresentationInfo2 = nudgeOfferDetails2.getOfferNudgePresentationInfo()) == null) ? null : (OfferNudgePresentationInfo) CollectionsKt.W(i2, offerNudgePresentationInfo2);
            if (offerNudgePresentationInfo3 == null) {
                in.swiggy.android.feature.menuprogressbar.a.f49571d = false;
                return;
            }
            in.swiggy.android.feature.menuprogressbar.a.f49573f = i2;
            in.swiggy.android.feature.menuprogressbar.a.f49571d = true;
            in.swiggy.android.feature.menuprogressbar.a.b = in.swiggy.android.feature.menuprogressbar.a.f49572e;
            NudgeOfferDetails nudgeOfferDetails3 = in.swiggy.android.feature.menuprogressbar.a.f49572e;
            if (((nudgeOfferDetails3 == null || (offerNudgePresentationInfo = nudgeOfferDetails3.getOfferNudgePresentationInfo()) == null) ? 0 : offerNudgePresentationInfo.size()) <= 1) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            NudgeOfferDetails nudgeOfferDetails4 = in.swiggy.android.feature.menuprogressbar.a.f49572e;
            q(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo3, boolValueOf, nudgeOfferDetails4 != null ? Boolean.valueOf(nudgeOfferDetails4.getIsForwardProgress()) : null, 1000L, false);
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    public final void q(final MenuFragmentV4 menuFragmentV4, final String str, final in.swiggy.android.mvvm.services.k kVar, final in.swiggy.android.analytics.interfaces.a aVar, final SharedPreferences sharedPreferences, final OfferNudgePresentationInfo offerNudgePresentationInfo, Boolean bool, Boolean bool2, long j2, boolean z) throws JSONException {
        MenuProgressBarState menuProgressBarState;
        MenuProgressBarState menuProgressBarState2;
        MenuProgressBarState menuProgressBarState3;
        String name;
        MenuProgressBarState menuProgressBarState4;
        String name2;
        String name3;
        String name4;
        MenuProgressBarState menuProgressBarState5;
        String name5;
        t0 t0Var;
        MenuProgressBarState menuProgressBarState6;
        String name6;
        t0 t0Var2;
        int i2;
        String name7;
        t0 t0Var3;
        if (!Intrinsics.e(bool2, Boolean.TRUE)) {
            if (Intrinsics.e(bool2, Boolean.FALSE)) {
                MenuProgressBarState menuProgressBarStateB = b(offerNudgePresentationInfo, bool, false, menuFragmentV4);
                MenuProgressBarState menuProgressBarState7 = MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE;
                if (menuProgressBarStateB == menuProgressBarState7 && offerNudgePresentationInfo.getState() == null) {
                    Integer progress = offerNudgePresentationInfo.getProgress();
                    menuProgressBarStateB = (progress != null && progress.intValue() == 100) ? MenuProgressBarState.DEFAULT : MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE;
                }
                MenuProgressBarState menuProgressBarState8 = menuProgressBarStateB;
                MenuProgressBarState menuProgressBarState9 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                MenuProgressBarState menuProgressBarState10 = MenuProgressBarState.DEFAULT;
                in.swiggy.android.feature.menuprogressbar.a.f49571d = (menuProgressBarState8 == menuProgressBarState10 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState10) ? false : true;
                if (menuProgressBarState8 != menuProgressBarState10) {
                    p(aVar, str, offerNudgePresentationInfo, false, a(menuFragmentV4, str));
                }
                if (menuProgressBarState8 == menuProgressBarState10 && in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE) {
                    t(menuFragmentV4, str, kVar, aVar, sharedPreferences, j2);
                } else if (menuProgressBarState8 == menuProgressBarState10 && in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.UNLOCKED) {
                    w(menuFragmentV4, str, kVar, aVar, sharedPreferences, j2);
                } else if (menuProgressBarState8 == menuProgressBarState10 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState7) {
                    u(menuFragmentV4, str, kVar, aVar, sharedPreferences, j2);
                } else {
                    MenuProgressBarState menuProgressBarState11 = MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE;
                    if (menuProgressBarState8 == menuProgressBarState11 && in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.UNLOCKED) {
                        x(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                    } else if (menuProgressBarState8 == menuProgressBarState11 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState7 && !z) {
                        v(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                    } else {
                        MenuProgressBarState menuProgressBarState12 = MenuProgressBarState.UNLOCKED;
                        if (menuProgressBarState8 == menuProgressBarState12 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState7) {
                            l(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                        } else if (menuProgressBarState8 == menuProgressBarState7 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState12) {
                            m(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                        } else if (in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState12 && menuProgressBarState8 == menuProgressBarState12 && f(menuFragmentV4, offerNudgePresentationInfo)) {
                            s(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo);
                        } else if (menuProgressBarState8 == menuProgressBarState12 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState12) {
                            n(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                        } else if (menuProgressBarState8 == menuProgressBarState11 || menuProgressBarState8 == menuProgressBarState7) {
                            j(menuProgressBarState8, sharedPreferences);
                            r(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                        }
                    }
                }
                menuProgressBarState8.getClass();
                in.swiggy.android.feature.menuprogressbar.a.f49569a = menuProgressBarState8;
                return;
            }
            return;
        }
        MenuProgressBarState menuProgressBarStateB2 = Intrinsics.e(offerNudgePresentationInfo.getState(), "NUDGE_WITH_TWO_CIRCLE") ? MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE : b(offerNudgePresentationInfo, bool, true, menuFragmentV4);
        MenuProgressBarState menuProgressBarState13 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
        MenuProgressBarState menuProgressBarState14 = MenuProgressBarState.DEFAULT;
        in.swiggy.android.feature.menuprogressbar.a.f49571d = (menuProgressBarStateB2 == menuProgressBarState14 && in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState14) ? false : true;
        if (menuProgressBarStateB2 != menuProgressBarState14) {
            p(aVar, str, offerNudgePresentationInfo, true, a(menuFragmentV4, str));
        }
        if (in.swiggy.android.feature.menuprogressbar.a.f49569a != menuProgressBarState14 || menuProgressBarStateB2 != MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE) {
            if (in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState14 && menuProgressBarStateB2 == MenuProgressBarState.UNLOCKED) {
                try {
                    y yVar = menuFragmentV4.l2;
                    if (yVar == null || (t0Var2 = menuFragmentV4.m2) == null) {
                        menuProgressBarState6 = menuProgressBarStateB2;
                    } else {
                        CardView cardView = yVar.B;
                        cardView.getClass();
                        MaterialCardView materialCardView = yVar.D;
                        materialCardView.getClass();
                        final LinearLayout linearLayout = t0Var2.H;
                        linearLayout.getClass();
                        final CircularProgressIndicator circularProgressIndicator = t0Var2.z;
                        circularProgressIndicator.getClass();
                        MenuProgressBarState menuProgressBarState15 = menuProgressBarStateB2;
                        try {
                            final CircularProgressIndicator circularProgressIndicator2 = t0Var2.A;
                            circularProgressIndicator2.getClass();
                            DlsTextView dlsTextView = t0Var2.E;
                            dlsTextView.getClass();
                            final DlsTextView dlsTextView2 = t0Var2.F;
                            dlsTextView2.getClass();
                            final DlsTextView dlsTextView3 = t0Var2.L;
                            dlsTextView3.getClass();
                            final DLSLottieAnimationView dLSLottieAnimationView = t0Var2.B;
                            dLSLottieAnimationView.getClass();
                            final DLSLottieAnimationView dLSLottieAnimationView2 = t0Var2.N;
                            dLSLottieAnimationView2.getClass();
                            DLSLottieAnimationView dLSLottieAnimationView3 = t0Var2.O;
                            dLSLottieAnimationView3.getClass();
                            dLSLottieAnimationView2.clearAnimation();
                            dLSLottieAnimationView.clearAnimation();
                            dLSLottieAnimationView3.setVisibility(8);
                            dLSLottieAnimationView2.setVisibility(8);
                            circularProgressIndicator.setVisibility(8);
                            circularProgressIndicator2.setVisibility(8);
                            dlsTextView.setVisibility(8);
                            dlsTextView2.setVisibility(8);
                            dlsTextView3.setVisibility(8);
                            circularProgressIndicator.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            linearLayout.setVisibility(0);
                            float fC = c(menuFragmentV4, kVar, true);
                            ObjectAnimator duration = ObjectAnimator.ofFloat(cardView, (Property<CardView, Float>) View.TRANSLATION_Y, cardView.getTranslationY(), -fC).setDuration(250L);
                            duration.getClass();
                            duration.addListener(new h(fC, duration, materialCardView, 3));
                            duration.start();
                            menuProgressBarState6 = menuProgressBarState15;
                            try {
                                h0.r(linearLayout, Integer.valueOf(circularProgressIndicator.getMeasuredHeight()), 250L, Long.valueOf(j2), new Function0() { // from class: in.swiggy.android.menupage.menuprogressbar.e
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        CircularProgressIndicator circularProgressIndicator3 = circularProgressIndicator2;
                                        ViewGroup.LayoutParams layoutParams = circularProgressIndicator3.getLayoutParams();
                                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                                        if (marginLayoutParams != null) {
                                            marginLayoutParams.setMarginEnd(0);
                                        }
                                        u.g(circularProgressIndicator3);
                                        CircularProgressIndicator circularProgressIndicator4 = circularProgressIndicator;
                                        circularProgressIndicator4.setVisibility(4);
                                        DLSLottieAnimationView dLSLottieAnimationView4 = dLSLottieAnimationView2;
                                        dLSLottieAnimationView4.setAlpha(1.0f);
                                        dLSLottieAnimationView4.setMaxProgress(1.0f);
                                        dLSLottieAnimationView4.setMinProgress(0.44f);
                                        dLSLottieAnimationView4.setProgress(0.5f);
                                        dLSLottieAnimationView4.setVisibility(0);
                                        DlsTextView dlsTextView4 = dlsTextView2;
                                        dlsTextView4.setVisibility(0);
                                        OfferNudgePresentationInfo offerNudgePresentationInfo2 = offerNudgePresentationInfo;
                                        String header = offerNudgePresentationInfo2.getHeader();
                                        if (header == null) {
                                            header = "";
                                        }
                                        u.k(dlsTextView4, header, offerNudgePresentationInfo2.getHeaderImage(), false);
                                        Property property = View.ALPHA;
                                        ObjectAnimator objectAnimatorC = j4.c(dlsTextView4, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                                        DlsTextView dlsTextView5 = dlsTextView3;
                                        dlsTextView5.setVisibility(0);
                                        String subHeader = offerNudgePresentationInfo2.getSubHeader();
                                        u.k(dlsTextView5, subHeader != null ? subHeader : "", offerNudgePresentationInfo2.getSubheaderImage(), false);
                                        ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView5, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(dLSLottieAnimationView4, (Property<DLSLottieAnimationView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
                                        duration2.getClass();
                                        duration2.addListener(new in.swiggy.android.clusterwidget.b(9, offerNudgePresentationInfo2, linearLayout));
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.play(objectAnimatorC).with(objectAnimatorC2).with(duration2);
                                        animatorSet.start();
                                        animatorSet.addListener(new p(animatorSet, circularProgressIndicator4, dLSLottieAnimationView4, offerNudgePresentationInfo2, dLSLottieAnimationView, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                                        return Unit.f87273a;
                                    }
                                });
                            } catch (Exception e2) {
                                e = e2;
                                if (u.class.isAnonymousClass()) {
                                    name6 = u.class.getName();
                                    if (name6.length() > 23) {
                                        name6 = name6.substring(name6.length() - 23, name6.length());
                                    }
                                } else {
                                    name6 = u.class.getSimpleName();
                                    if (name6.length() > 23) {
                                        name6 = name6.substring(0, 23);
                                    }
                                }
                                w.e(name6, e.toString());
                            }
                        } catch (Exception e3) {
                            e = e3;
                            menuProgressBarState6 = menuProgressBarState15;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    menuProgressBarState6 = menuProgressBarStateB2;
                }
                menuProgressBarState = menuProgressBarState6;
            } else {
                MenuProgressBarState menuProgressBarState16 = menuProgressBarStateB2;
                if (in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState14 && menuProgressBarState16 == MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE) {
                    try {
                        y yVar2 = menuFragmentV4.l2;
                        if (yVar2 == null || (t0Var = menuFragmentV4.m2) == null) {
                            menuProgressBarState5 = menuProgressBarState16;
                        } else {
                            CardView cardView2 = yVar2.B;
                            cardView2.getClass();
                            MaterialCardView materialCardView2 = yVar2.D;
                            materialCardView2.getClass();
                            LinearLayout linearLayout2 = t0Var.H;
                            linearLayout2.getClass();
                            CircularProgressIndicator circularProgressIndicator3 = t0Var.z;
                            circularProgressIndicator3.getClass();
                            CircularProgressIndicator circularProgressIndicator4 = t0Var.A;
                            circularProgressIndicator4.getClass();
                            DlsTextView dlsTextView4 = t0Var.E;
                            dlsTextView4.getClass();
                            DlsTextView dlsTextView5 = t0Var.F;
                            dlsTextView5.getClass();
                            DlsTextView dlsTextView6 = t0Var.L;
                            dlsTextView6.getClass();
                            DLSLottieAnimationView dLSLottieAnimationView4 = t0Var.N;
                            dLSLottieAnimationView4.getClass();
                            DLSLottieAnimationView dLSLottieAnimationView5 = t0Var.O;
                            dLSLottieAnimationView5.getClass();
                            dLSLottieAnimationView4.clearAnimation();
                            dLSLottieAnimationView4.setVisibility(8);
                            circularProgressIndicator3.setVisibility(8);
                            circularProgressIndicator4.setVisibility(8);
                            dlsTextView4.setVisibility(8);
                            dlsTextView5.setVisibility(8);
                            dlsTextView6.setVisibility(8);
                            dLSLottieAnimationView5.setVisibility(8);
                            circularProgressIndicator3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            linearLayout2.setVisibility(0);
                            float fC2 = c(menuFragmentV4, kVar, true);
                            ObjectAnimator duration2 = ObjectAnimator.ofFloat(cardView2, (Property<CardView, Float>) View.TRANSLATION_Y, cardView2.getTranslationY(), -fC2).setDuration(250L);
                            duration2.getClass();
                            duration2.addListener(new h(fC2, duration2, materialCardView2, 2));
                            duration2.start();
                            menuProgressBarState5 = menuProgressBarState16;
                            try {
                                h0.r(linearLayout2, Integer.valueOf(circularProgressIndicator3.getMeasuredHeight()), 250L, Long.valueOf(j2), new c(circularProgressIndicator4, kVar, circularProgressIndicator3, dLSLottieAnimationView4, dlsTextView4, offerNudgePresentationInfo, dlsTextView5, menuFragmentV4, str, aVar, sharedPreferences));
                            } catch (Exception e5) {
                                e = e5;
                                if (u.class.isAnonymousClass()) {
                                    name5 = u.class.getName();
                                    if (name5.length() > 23) {
                                        name5 = name5.substring(name5.length() - 23, name5.length());
                                    }
                                } else {
                                    name5 = u.class.getSimpleName();
                                    if (name5.length() > 23) {
                                        name5 = name5.substring(0, 23);
                                    }
                                }
                                w.e(name5, e.toString());
                            }
                        }
                    } catch (Exception e6) {
                        e = e6;
                        menuProgressBarState5 = menuProgressBarState16;
                    }
                } else {
                    MenuProgressBarState menuProgressBarState17 = menuProgressBarState16;
                    MenuProgressBarState menuProgressBarState18 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                    MenuProgressBarState menuProgressBarState19 = MenuProgressBarState.NUDGE_WITH_ONE_CIRCLE;
                    if (menuProgressBarState18 == menuProgressBarState19) {
                        menuProgressBarState = menuProgressBarState17;
                        if (menuProgressBarState == MenuProgressBarState.UNLOCKED) {
                            try {
                                t0 t0Var4 = menuFragmentV4.m2;
                                if (t0Var4 != null) {
                                    LinearLayout linearLayout3 = t0Var4.H;
                                    linearLayout3.getClass();
                                    CircularProgressIndicator circularProgressIndicator5 = t0Var4.z;
                                    circularProgressIndicator5.getClass();
                                    CircularProgressIndicator circularProgressIndicator6 = t0Var4.A;
                                    circularProgressIndicator6.getClass();
                                    DlsTextView dlsTextView7 = t0Var4.E;
                                    dlsTextView7.getClass();
                                    DlsTextView dlsTextView8 = t0Var4.F;
                                    dlsTextView8.getClass();
                                    DlsTextView dlsTextView9 = t0Var4.L;
                                    dlsTextView9.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView6 = t0Var4.B;
                                    dLSLottieAnimationView6.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView7 = t0Var4.N;
                                    dLSLottieAnimationView7.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView8 = t0Var4.O;
                                    dLSLottieAnimationView8.getClass();
                                    dLSLottieAnimationView7.clearAnimation();
                                    dLSLottieAnimationView6.clearAnimation();
                                    dLSLottieAnimationView8.setVisibility(8);
                                    ViewGroup.LayoutParams layoutParams = circularProgressIndicator6.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.setMarginEnd(0);
                                    }
                                    g(circularProgressIndicator6);
                                    int progress2 = circularProgressIndicator5.getProgress();
                                    Integer progress3 = offerNudgePresentationInfo.getProgress();
                                    long jD = d(progress2, progress3 != null ? progress3.intValue() : 0);
                                    Integer progress4 = offerNudgePresentationInfo.getProgress();
                                    ObjectAnimator objectAnimatorH = h(circularProgressIndicator5, progress4 != null ? progress4.intValue() : 0, jD);
                                    objectAnimatorH.addListener(new q(dLSLottieAnimationView7, offerNudgePresentationInfo, linearLayout3, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                                    long jCeil = (long) Math.ceil((jD * 80) / 100.0f);
                                    Property property = View.ALPHA;
                                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(dlsTextView7, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                    duration3.getClass();
                                    duration3.setStartDelay(jCeil);
                                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(dlsTextView8, (Property<DlsTextView, Float>) property, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                    duration4.getClass();
                                    duration4.setStartDelay(jCeil);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.play(objectAnimatorH).with(duration3).with(duration4);
                                    animatorSet.setStartDelay(j2);
                                    animatorSet.start();
                                    animatorSet.addListener(new in.swiggy.android.instamart_widgets_kit.bindingadapters.k(animatorSet, dlsTextView7, dlsTextView8, offerNudgePresentationInfo, dlsTextView9, dLSLottieAnimationView6, 1));
                                }
                            } catch (Exception e7) {
                                if (u.class.isAnonymousClass()) {
                                    name4 = u.class.getName();
                                    if (name4.length() > 23) {
                                        name4 = name4.substring(name4.length() - 23, name4.length());
                                    }
                                } else {
                                    name4 = u.class.getSimpleName();
                                    if (name4.length() > 23) {
                                        name4 = name4.substring(0, 23);
                                    }
                                }
                                w.e(name4, e7.toString());
                            }
                        }
                    } else {
                        menuProgressBarState = menuProgressBarState17;
                    }
                    MenuProgressBarState menuProgressBarState20 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                    MenuProgressBarState menuProgressBarState21 = MenuProgressBarState.UNLOCKED;
                    if (menuProgressBarState20 == menuProgressBarState21 && menuProgressBarState == MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE) {
                        try {
                            t0 t0Var5 = menuFragmentV4.m2;
                            if (t0Var5 != null) {
                                CircularProgressIndicator circularProgressIndicator7 = t0Var5.z;
                                circularProgressIndicator7.getClass();
                                CircularProgressIndicator circularProgressIndicator8 = t0Var5.A;
                                circularProgressIndicator8.getClass();
                                DlsTextView dlsTextView10 = t0Var5.E;
                                dlsTextView10.getClass();
                                DlsTextView dlsTextView11 = t0Var5.F;
                                dlsTextView11.getClass();
                                DlsTextView dlsTextView12 = t0Var5.L;
                                dlsTextView12.getClass();
                                DLSLottieAnimationView dLSLottieAnimationView9 = t0Var5.N;
                                dLSLottieAnimationView9.getClass();
                                DLSLottieAnimationView dLSLottieAnimationView10 = t0Var5.O;
                                dLSLottieAnimationView10.getClass();
                                circularProgressIndicator7.setVisibility(0);
                                dLSLottieAnimationView9.setVisibility(0);
                                dLSLottieAnimationView9.setProgress(1.0f);
                                dLSLottieAnimationView10.setVisibility(8);
                                float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                Property property2 = View.ALPHA;
                                ObjectAnimator duration5 = ObjectAnimator.ofFloat(dlsTextView11, (Property<DlsTextView, Float>) property2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                duration5.getClass();
                                ObjectAnimator duration6 = ObjectAnimator.ofFloat(dlsTextView12, (Property<DlsTextView, Float>) property2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                duration6.getClass();
                                animatorSet2.play(duration5).with(duration6);
                                animatorSet2.setStartDelay(j2);
                                animatorSet2.start();
                                animatorSet2.addListener(new t(dlsTextView12, circularProgressIndicator8, dlsTextView10, offerNudgePresentationInfo, dlsTextView11, fN, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                            }
                        } catch (Exception e8) {
                            if (u.class.isAnonymousClass()) {
                                name3 = u.class.getName();
                                if (name3.length() > 23) {
                                    name3 = name3.substring(name3.length() - 23, name3.length());
                                }
                            } else {
                                name3 = u.class.getSimpleName();
                                if (name3.length() > 23) {
                                    name3 = name3.substring(0, 23);
                                }
                            }
                            w.e(name3, e8.toString());
                        }
                    } else {
                        MenuProgressBarState menuProgressBarState22 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                        MenuProgressBarState menuProgressBarState23 = MenuProgressBarState.NUDGE_WITH_TWO_CIRCLE;
                        if (menuProgressBarState22 == menuProgressBarState23 && menuProgressBarState == menuProgressBarState21) {
                            try {
                                t0 t0Var6 = menuFragmentV4.m2;
                                if (t0Var6 == null) {
                                    menuProgressBarState4 = menuProgressBarState;
                                } else {
                                    LinearLayout linearLayout4 = t0Var6.H;
                                    linearLayout4.getClass();
                                    CircularProgressIndicator circularProgressIndicator9 = t0Var6.z;
                                    circularProgressIndicator9.getClass();
                                    CircularProgressIndicator circularProgressIndicator10 = t0Var6.A;
                                    circularProgressIndicator10.getClass();
                                    DlsTextView dlsTextView13 = t0Var6.E;
                                    dlsTextView13.getClass();
                                    DlsTextView dlsTextView14 = t0Var6.F;
                                    dlsTextView14.getClass();
                                    DlsTextView dlsTextView15 = t0Var6.L;
                                    dlsTextView15.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView11 = t0Var6.B;
                                    dLSLottieAnimationView11.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView12 = t0Var6.N;
                                    dLSLottieAnimationView12.getClass();
                                    DLSLottieAnimationView dLSLottieAnimationView13 = t0Var6.O;
                                    dLSLottieAnimationView13.getClass();
                                    float fN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                                    dLSLottieAnimationView13.clearAnimation();
                                    dLSLottieAnimationView11.clearAnimation();
                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                    Property property3 = View.ALPHA;
                                    ObjectAnimator duration7 = ObjectAnimator.ofFloat(dlsTextView13, (Property<DlsTextView, Float>) property3, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                    duration7.getClass();
                                    duration7.setStartDelay(250L);
                                    duration7.addListener(new s(dlsTextView13, circularProgressIndicator10, dlsTextView14, offerNudgePresentationInfo, dlsTextView15, fN2, dLSLottieAnimationView13));
                                    ObjectAnimator duration8 = ObjectAnimator.ofFloat(dlsTextView14, (Property<DlsTextView, Float>) property3, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L);
                                    duration8.getClass();
                                    duration8.setStartDelay(250L);
                                    Integer progress5 = offerNudgePresentationInfo.getProgress();
                                    ObjectAnimator objectAnimatorH2 = h(circularProgressIndicator10, progress5 != null ? progress5.intValue() : 0, 250L);
                                    menuProgressBarState4 = menuProgressBarState;
                                    try {
                                        objectAnimatorH2.addListener(new m(dLSLottieAnimationView13, fN2, offerNudgePresentationInfo, linearLayout4, dLSLottieAnimationView12, circularProgressIndicator9, circularProgressIndicator10, dLSLottieAnimationView11, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                                        animatorSet3.play(duration7).with(duration8).with(objectAnimatorH2);
                                        animatorSet3.setStartDelay(j2);
                                        animatorSet3.start();
                                    } catch (Exception e9) {
                                        e = e9;
                                        if (u.class.isAnonymousClass()) {
                                            name2 = u.class.getName();
                                            if (name2.length() > 23) {
                                                name2 = name2.substring(name2.length() - 23, name2.length());
                                            }
                                        } else {
                                            name2 = u.class.getSimpleName();
                                            if (name2.length() > 23) {
                                                name2 = name2.substring(0, 23);
                                            }
                                        }
                                        w.e(name2, e.toString());
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                menuProgressBarState4 = menuProgressBarState;
                            }
                            menuProgressBarState = menuProgressBarState4;
                        } else {
                            MenuProgressBarState menuProgressBarState24 = menuProgressBarState;
                            if (in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState21) {
                                menuProgressBarState2 = menuProgressBarState24;
                                if (menuProgressBarState2 == menuProgressBarState21 && f(menuFragmentV4, offerNudgePresentationInfo)) {
                                    s(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo);
                                    menuProgressBarState = menuProgressBarState2;
                                }
                            } else {
                                menuProgressBarState2 = menuProgressBarState24;
                            }
                            if (in.swiggy.android.feature.menuprogressbar.a.f49569a == menuProgressBarState21 && menuProgressBarState2 == menuProgressBarState21) {
                                try {
                                    t0 t0Var7 = menuFragmentV4.m2;
                                    if (t0Var7 == null) {
                                        menuProgressBarState3 = menuProgressBarState2;
                                    } else {
                                        MenuProgressBarState menuProgressBarState25 = menuProgressBarState2;
                                        try {
                                            LinearLayout linearLayout5 = t0Var7.H;
                                            linearLayout5.getClass();
                                            CircularProgressIndicator circularProgressIndicator11 = t0Var7.z;
                                            circularProgressIndicator11.getClass();
                                            CircularProgressIndicator circularProgressIndicator12 = t0Var7.A;
                                            circularProgressIndicator12.getClass();
                                            DlsTextView dlsTextView16 = t0Var7.E;
                                            dlsTextView16.getClass();
                                            DlsTextView dlsTextView17 = t0Var7.F;
                                            dlsTextView17.getClass();
                                            DlsTextView dlsTextView18 = t0Var7.L;
                                            dlsTextView18.getClass();
                                            DLSLottieAnimationView dLSLottieAnimationView14 = t0Var7.B;
                                            dLSLottieAnimationView14.getClass();
                                            DLSLottieAnimationView dLSLottieAnimationView15 = t0Var7.N;
                                            dLSLottieAnimationView15.getClass();
                                            DLSLottieAnimationView dLSLottieAnimationView16 = t0Var7.O;
                                            dLSLottieAnimationView16.getClass();
                                            circularProgressIndicator11.setVisibility(0);
                                            circularProgressIndicator12.setVisibility(8);
                                            dlsTextView16.setVisibility(8);
                                            dLSLottieAnimationView15.setVisibility(0);
                                            dLSLottieAnimationView15.setProgress(1.0f);
                                            dLSLottieAnimationView16.clearAnimation();
                                            dLSLottieAnimationView14.clearAnimation();
                                            menuProgressBarState3 = menuProgressBarState25;
                                            try {
                                                dLSLottieAnimationView16.c(new j(dlsTextView17, dlsTextView18, offerNudgePresentationInfo, linearLayout5, dLSLottieAnimationView16, dLSLottieAnimationView14, menuFragmentV4, str, kVar, aVar, sharedPreferences));
                                                dLSLottieAnimationView16.setVisibility(0);
                                                dLSLottieAnimationView16.setAlpha(1.0f);
                                                dLSLottieAnimationView16.setMinFrame(33);
                                                dLSLottieAnimationView16.setMaxProgress(1.0f);
                                                dLSLottieAnimationView16.postDelayed(new in.swiggy.android.commonsui.bindingadapters.y(dLSLottieAnimationView16, 2), j2);
                                            } catch (Exception e11) {
                                                e = e11;
                                                if (u.class.isAnonymousClass()) {
                                                    name = u.class.getName();
                                                    if (name.length() > 23) {
                                                        name = name.substring(name.length() - 23, name.length());
                                                    }
                                                } else {
                                                    name = u.class.getSimpleName();
                                                    if (name.length() > 23) {
                                                        name = name.substring(0, 23);
                                                    }
                                                }
                                                w.e(name, e.toString());
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            menuProgressBarState3 = menuProgressBarState25;
                                        }
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                    menuProgressBarState3 = menuProgressBarState2;
                                }
                                menuProgressBarState = menuProgressBarState3;
                            } else {
                                menuProgressBarState = menuProgressBarState2;
                                if (menuProgressBarState == menuProgressBarState19 || menuProgressBarState == menuProgressBarState23) {
                                    j(menuProgressBarState, sharedPreferences);
                                    r(menuFragmentV4, str, kVar, aVar, sharedPreferences, offerNudgePresentationInfo, j2);
                                }
                            }
                        }
                    }
                }
            }
            MenuProgressBarState menuProgressBarState26 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
            menuProgressBarState.getClass();
            in.swiggy.android.feature.menuprogressbar.a.f49569a = menuProgressBarState;
        }
        try {
            y yVar3 = menuFragmentV4.l2;
            if (yVar3 == null || (t0Var3 = menuFragmentV4.m2) == null) {
                menuProgressBarState5 = menuProgressBarStateB2;
            } else {
                CardView cardView3 = yVar3.B;
                cardView3.getClass();
                MaterialCardView materialCardView3 = yVar3.D;
                materialCardView3.getClass();
                LinearLayout linearLayout6 = t0Var3.H;
                linearLayout6.getClass();
                final CircularProgressIndicator circularProgressIndicator13 = t0Var3.z;
                circularProgressIndicator13.getClass();
                menuProgressBarState5 = menuProgressBarStateB2;
                try {
                    final CircularProgressIndicator circularProgressIndicator14 = t0Var3.A;
                    circularProgressIndicator14.getClass();
                    final DlsTextView dlsTextView19 = t0Var3.E;
                    dlsTextView19.getClass();
                    final DlsTextView dlsTextView20 = t0Var3.F;
                    dlsTextView20.getClass();
                    DlsTextView dlsTextView21 = t0Var3.L;
                    dlsTextView21.getClass();
                    DLSLottieAnimationView dLSLottieAnimationView17 = t0Var3.N;
                    dLSLottieAnimationView17.getClass();
                    DLSLottieAnimationView dLSLottieAnimationView18 = t0Var3.O;
                    dLSLottieAnimationView18.getClass();
                    circularProgressIndicator13.setVisibility(8);
                    circularProgressIndicator14.setVisibility(8);
                    dlsTextView19.setVisibility(8);
                    dlsTextView20.setVisibility(8);
                    dlsTextView21.setVisibility(8);
                    dLSLottieAnimationView17.setVisibility(8);
                    dLSLottieAnimationView18.setVisibility(8);
                    circularProgressIndicator13.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    linearLayout6.setVisibility(0);
                    float fC3 = c(menuFragmentV4, kVar, true);
                    ObjectAnimator duration9 = ObjectAnimator.ofFloat(cardView3, (Property<CardView, Float>) View.TRANSLATION_Y, cardView3.getTranslationY(), -fC3).setDuration(250L);
                    duration9.getClass();
                    duration9.addListener(new h(fC3, duration9, materialCardView3, 1));
                    duration9.start();
                    i2 = 23;
                    try {
                        h0.r(linearLayout6, Integer.valueOf(circularProgressIndicator13.getMeasuredHeight()), 250L, Long.valueOf(j2), new Function0() { // from class: in.swiggy.android.menupage.menuprogressbar.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                CircularProgressIndicator circularProgressIndicator15 = circularProgressIndicator14;
                                ViewGroup.LayoutParams layoutParams2 = circularProgressIndicator15.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                                if (marginLayoutParams2 != null) {
                                    marginLayoutParams2.setMarginEnd(0);
                                }
                                u.g(circularProgressIndicator15);
                                CircularProgressIndicator circularProgressIndicator16 = circularProgressIndicator13;
                                circularProgressIndicator16.setProgress(0);
                                circularProgressIndicator16.setVisibility(0);
                                u.g(circularProgressIndicator16);
                                DlsTextView dlsTextView22 = dlsTextView19;
                                dlsTextView22.setVisibility(0);
                                OfferNudgePresentationInfo offerNudgePresentationInfo2 = offerNudgePresentationInfo;
                                String header = offerNudgePresentationInfo2.getHeader();
                                if (header == null) {
                                    header = "";
                                }
                                u.k(dlsTextView22, header, offerNudgePresentationInfo2.getHeaderImage(), false);
                                DlsTextView dlsTextView23 = dlsTextView20;
                                dlsTextView23.setVisibility(0);
                                String subHeader = offerNudgePresentationInfo2.getSubHeader();
                                u.k(dlsTextView23, subHeader != null ? subHeader : "", offerNudgePresentationInfo2.getSubheaderImage(), true);
                                Property property4 = View.ALPHA;
                                ObjectAnimator duration10 = ObjectAnimator.ofFloat(circularProgressIndicator16, (Property<CircularProgressIndicator, Float>) property4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(250L);
                                duration10.getClass();
                                int progress6 = circularProgressIndicator16.getProgress();
                                Integer progress7 = offerNudgePresentationInfo2.getProgress();
                                long jD2 = u.d(progress6, progress7 != null ? progress7.intValue() : 0);
                                Integer progress8 = offerNudgePresentationInfo2.getProgress();
                                ObjectAnimator objectAnimatorH3 = u.h(circularProgressIndicator16, progress8 != null ? progress8.intValue() : 0, jD2);
                                objectAnimatorH3.setStartDelay(250L);
                                ObjectAnimator objectAnimatorC = j4.c(dlsTextView22, property4, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                                ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView23, property4, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                                AnimatorSet animatorSet4 = new AnimatorSet();
                                animatorSet4.play(duration10).with(objectAnimatorC).with(objectAnimatorC2).with(objectAnimatorH3);
                                animatorSet4.start();
                                animatorSet4.addListener(new k(animatorSet4, menuFragmentV4, str, kVar, aVar, sharedPreferences, 2));
                                return Unit.f87273a;
                            }
                        });
                    } catch (Exception e14) {
                        e = e14;
                        if (u.class.isAnonymousClass()) {
                            name7 = u.class.getName();
                            if (name7.length() > i2) {
                                name7 = name7.substring(name7.length() - i2, name7.length());
                            }
                        } else {
                            name7 = u.class.getSimpleName();
                            if (name7.length() > i2) {
                                name7 = name7.substring(0, i2);
                            }
                        }
                        w.e(name7, e.toString());
                    }
                } catch (Exception e15) {
                    e = e15;
                    i2 = 23;
                    if (u.class.isAnonymousClass()) {
                        name7 = u.class.getSimpleName();
                        if (name7.length() > i2) {
                            name7 = name7.substring(0, i2);
                        }
                    } else {
                        name7 = u.class.getName();
                        if (name7.length() > i2) {
                            name7 = name7.substring(name7.length() - i2, name7.length());
                        }
                    }
                    w.e(name7, e.toString());
                    menuProgressBarState = menuProgressBarState5;
                    MenuProgressBarState menuProgressBarState27 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
                    menuProgressBarState.getClass();
                    in.swiggy.android.feature.menuprogressbar.a.f49569a = menuProgressBarState;
                }
            }
        } catch (Exception e16) {
            e = e16;
            menuProgressBarState5 = menuProgressBarStateB2;
        }
        menuProgressBarState = menuProgressBarState5;
        MenuProgressBarState menuProgressBarState28 = in.swiggy.android.feature.menuprogressbar.a.f49569a;
        menuProgressBarState.getClass();
        in.swiggy.android.feature.menuprogressbar.a.f49569a = menuProgressBarState;
    }

    public final void s(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, OfferNudgePresentationInfo offerNudgePresentationInfo) {
        String name;
        try {
            t0 t0Var = menuFragmentV4.m2;
            if (t0Var == null) {
                return;
            }
            CircularProgressIndicator circularProgressIndicator = t0Var.z;
            circularProgressIndicator.getClass();
            CircularProgressIndicator circularProgressIndicator2 = t0Var.A;
            circularProgressIndicator2.getClass();
            DlsTextView dlsTextView = t0Var.E;
            dlsTextView.getClass();
            DlsTextView dlsTextView2 = t0Var.F;
            dlsTextView2.getClass();
            DlsTextView dlsTextView3 = t0Var.L;
            dlsTextView3.getClass();
            DLSLottieAnimationView dLSLottieAnimationView = t0Var.N;
            dLSLottieAnimationView.getClass();
            DLSLottieAnimationView dLSLottieAnimationView2 = t0Var.O;
            dLSLottieAnimationView2.getClass();
            dlsTextView.setVisibility(8);
            circularProgressIndicator.setVisibility(0);
            dLSLottieAnimationView.setVisibility(0);
            circularProgressIndicator2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = circularProgressIndicator2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(0);
            }
            g(circularProgressIndicator2);
            dLSLottieAnimationView2.setVisibility(8);
            dlsTextView2.setVisibility(0);
            String header = offerNudgePresentationInfo.getHeader();
            String str2 = "";
            if (header == null) {
                header = "";
            }
            k(dlsTextView2, header, offerNudgePresentationInfo.getHeaderImage(), false);
            dlsTextView3.setVisibility(0);
            String subHeader = offerNudgePresentationInfo.getSubHeader();
            if (subHeader != null) {
                str2 = subHeader;
            }
            k(dlsTextView3, str2, offerNudgePresentationInfo.getSubheaderImage(), false);
            o(menuFragmentV4, str, kVar, aVar, sharedPreferences);
        } catch (Exception e2) {
            if (u.class.isAnonymousClass()) {
                name = u.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = u.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
        }
    }
}
