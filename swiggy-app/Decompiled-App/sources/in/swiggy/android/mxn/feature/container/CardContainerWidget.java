package in.swiggy.android.mxn.feature.container;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.j;
import com.airbnb.lottie.n;
import com.airbnb.lottie.z;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.apputils.x;
import in.swiggy.android.commonsui.utils.b0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.viewmodels.p;
import in.swiggy.android.mxn.databinding.v2;
import in.swiggy.android.mxn.feature.container.model.AnimationStatus;
import in.swiggy.android.mxn.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/mxn/feature/container/CardContainerWidget;", "Lcom/google/android/material/card/MaterialCardView;", "", "Lin/swiggy/android/mxn/feature/container/model/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/mxn/feature/container/model/b;", "model", "", "setDataModel", "(Lin/swiggy/android/mxn/feature/container/model/b;)V", "Landroid/animation/AnimatorSet;", "getTitleAndRecyclerAnimator", "()Landroid/animation/AnimatorSet;", "", ComposeSessionReplayConstants.CSS.HEIGHT, "setInitialHeight", "(I)V", "getTextAndRecyclerAnimatorSet", "Landroid/animation/ObjectAnimator;", "getRecyclerAnimator", "()Landroid/animation/ObjectAnimator;", "value", "v", "Lin/swiggy/android/mxn/feature/container/model/b;", "setModel", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CardContainerWidget extends MaterialCardView {
    public static final /* synthetic */ int x = 0;
    public final Animation o;
    public final Animation p;
    public final in.swiggy.android.commonapp.navigator.d q;
    public final Handler r;
    public a s;
    public boolean t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public in.swiggy.android.mxn.feature.container.model.b model;
    public final v2 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardContainerWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.q = new in.swiggy.android.commonapp.navigator.d(29);
        this.p = AnimationUtils.loadAnimation(context, in.swiggy.dls.componentkit.c.slide_out_up);
        this.o = AnimationUtils.loadAnimation(context, in.swiggy.dls.componentkit.c.slide_in_up);
        this.r = new Handler(Looper.getMainLooper());
        this.w = (v2) h.d(LayoutInflater.from(context), l.widget_card_container, this, true, null);
    }

    public static void e(CardContainerWidget cardContainerWidget, in.swiggy.android.mxn.feature.container.model.b bVar, j jVar) {
        AnimatorSet animatorSet;
        String str;
        String str2;
        in.swiggy.android.mxn.feature.container.model.b bVar2 = cardContainerWidget.model;
        v2 v2Var = cardContainerWidget.w;
        if (bVar2 != bVar) {
            return;
        }
        ValueAnimator valueAnimatorJ = null;
        if ((bVar2 != null ? bVar2.v : null) == AnimationStatus.IDLE) {
            if (bVar2 != null) {
                bVar2.a(AnimationStatus.IN_PROGRESS);
            }
            v2Var.y.setComposition(jVar);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v2Var.y, "progress", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat.setDuration(kotlin.math.c.c(jVar.b()));
            in.swiggy.android.mxn.feature.container.model.b bVar3 = cardContainerWidget.model;
            if (bVar3 != null && bVar3.o && bVar3.f58458a.f58470a != null && (str = bVar3.b.f58470a) != null && (str == null || str.length() != 0)) {
                in.swiggy.android.mxn.feature.container.model.b bVar4 = cardContainerWidget.model;
                if (!Intrinsics.e(bVar4 != null ? bVar4.f58458a.f58470a : null, bVar4 != null ? bVar4.b.f58470a : null)) {
                    in.swiggy.android.mxn.feature.container.model.b bVar5 = cardContainerWidget.model;
                    if (bVar5 == null || (str2 = bVar5.b.f58470a) == null) {
                        str2 = "";
                    }
                    DlsTextView dlsTextView = v2Var.B;
                    dlsTextView.getClass();
                    valueAnimatorJ = cardContainerWidget.j(dlsTextView, str2);
                }
            }
            ObjectAnimator recyclerAnimator = cardContainerWidget.getRecyclerAnimator();
            ValueAnimator valueAnimatorI = cardContainerWidget.i();
            if (valueAnimatorI != null) {
                animatorSet = new AnimatorSet();
                if (valueAnimatorJ != null) {
                    animatorSet.playTogether(valueAnimatorJ, recyclerAnimator, valueAnimatorI);
                } else {
                    animatorSet.playTogether(recyclerAnimator, valueAnimatorI);
                }
            } else {
                animatorSet = new AnimatorSet();
                if (valueAnimatorJ != null) {
                    animatorSet.playTogether(valueAnimatorJ, recyclerAnimator);
                } else {
                    animatorSet.playTogether(recyclerAnimator);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.addListener(new d(cardContainerWidget, 2));
            long duration = (long) (objectAnimatorOfFloat.getDuration() * 0.55d);
            animatorSet2.play(objectAnimatorOfFloat);
            in.swiggy.android.mxn.feature.container.model.b bVar6 = cardContainerWidget.model;
            if (bVar6 == null || !bVar6.p) {
                animatorSet2.play(animatorSet).after(objectAnimatorOfFloat);
            } else {
                animatorSet2.play(animatorSet).after(duration);
            }
            animatorSet2.start();
        }
    }

    public static void f(CardContainerWidget cardContainerWidget, in.swiggy.android.mxn.feature.container.model.b bVar) {
        in.swiggy.android.mxn.feature.container.model.b bVar2 = cardContainerWidget.model;
        if (bVar2 != bVar) {
            return;
        }
        if (bVar2 != null) {
            cardContainerWidget.k(bVar2);
        }
        cardContainerWidget.getTitleAndRecyclerAnimator().start();
        ValueAnimator valueAnimatorI = cardContainerWidget.i();
        if (valueAnimatorI != null) {
            valueAnimatorI.start();
        }
    }

    private final ObjectAnimator getRecyclerAnimator() {
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        if (bVar == null) {
            return null;
        }
        boolean z = bVar.p;
        v2 v2Var = this.w;
        if (!z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v2Var.z, (Property<RecyclerView, Float>) View.ALPHA, 1.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(0L);
            objectAnimatorOfFloat.addListener(new d(this, 0));
            return objectAnimatorOfFloat;
        }
        RecyclerView recyclerView = v2Var.z;
        RecyclerView recyclerView2 = v2Var.z;
        recyclerView.measure(-1, -2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(recyclerView2, (Property<RecyclerView, Float>) View.TRANSLATION_X, recyclerView2.getMeasuredWidth(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat2.getClass();
        objectAnimatorOfFloat2.addListener(new d(this, 1));
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        return objectAnimatorOfFloat2;
    }

    private final AnimatorSet getTextAndRecyclerAnimatorSet() {
        String str;
        String str2;
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        ValueAnimator valueAnimatorJ = null;
        if (bVar != null && bVar.o && bVar.f58458a.f58470a != null && (str = bVar.b.f58470a) != null && (str == null || str.length() != 0)) {
            in.swiggy.android.mxn.feature.container.model.b bVar2 = this.model;
            if (!Intrinsics.e(bVar2 != null ? bVar2.f58458a.f58470a : null, bVar2 != null ? bVar2.b.f58470a : null)) {
                in.swiggy.android.mxn.feature.container.model.b bVar3 = this.model;
                if (bVar3 == null || (str2 = bVar3.b.f58470a) == null) {
                    str2 = "";
                }
                DlsTextView dlsTextView = this.w.B;
                dlsTextView.getClass();
                valueAnimatorJ = j(dlsTextView, str2);
            }
        }
        ObjectAnimator recyclerAnimator = getRecyclerAnimator();
        AnimatorSet animatorSet = new AnimatorSet();
        if (valueAnimatorJ != null) {
            animatorSet.playTogether(valueAnimatorJ, recyclerAnimator);
            return animatorSet;
        }
        animatorSet.playTogether(recyclerAnimator);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimatorSet getTitleAndRecyclerAnimator() {
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        if (bVar != null) {
            bVar.a(AnimationStatus.COMPLETED);
        }
        return getTextAndRecyclerAnimatorSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInitialHeight(int height) {
        getLayoutParams().height = height;
        requestLayout();
    }

    private final void setModel(in.swiggy.android.mxn.feature.container.model.b bVar) {
        if (this.model != bVar || (this.s == null && !this.t)) {
            m();
            this.model = bVar;
            this.u = false;
            if (bVar != null) {
                this.w.Z(bVar);
                n(bVar);
            }
        }
    }

    public final ValueAnimator i() {
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        if (bVar == null || !bVar.f58466j) {
            return null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getMeasuredHeight(), bVar.r.intValue());
        valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 9));
        valueAnimatorOfInt.setDuration(200L);
        return valueAnimatorOfInt;
    }

    public final ValueAnimator j(TextView textView, String str) {
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        if (bVar == null) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -textView.getHeight());
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new androidx.camera.view.l(textView, 16));
        valueAnimatorOfFloat.addListener(new p(2, textView, str, bVar));
        return valueAnimatorOfFloat;
    }

    public final void k(in.swiggy.android.mxn.feature.container.model.b bVar) {
        bVar.a(AnimationStatus.COMPLETED);
        int dimensionPixelSize = getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp);
        in.swiggy.android.dls.imageloading.e eVar = bVar.f58461e;
        String strB = eVar != null ? eVar.b.b(-1, dimensionPixelSize, eVar.f45173a) : null;
        if (strB != null) {
            boolean z = bVar.t;
            in.swiggy.android.commonapp.navigator.d dVar = this.q;
            v2 v2Var = this.w;
            if (!z) {
                AppCompatImageView appCompatImageView = v2Var.x;
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.q(appCompatImageView, false);
                g gVar = eVar.f45174c;
                AppCompatImageView appCompatImageView2 = v2Var.x;
                appCompatImageView2.getClass();
                gVar.a(strB, appCompatImageView2, dVar);
                return;
            }
            int iIntValue = bVar.f58467k.intValue();
            AppCompatImageView appCompatImageView3 = v2Var.C;
            AppCompatImageView appCompatImageView4 = v2Var.w;
            appCompatImageView3.getClass();
            int i2 = appCompatImageView3.getVisibility() == 0 ? v2Var.C.getLayoutParams().height : 0;
            appCompatImageView4.getClass();
            androidx.work.impl.utils.a.q(appCompatImageView4, false);
            g gVar2 = eVar.f45174c;
            appCompatImageView4.getClass();
            gVar2.a(strB, appCompatImageView4, dVar);
            appCompatImageView4.getClass();
            ViewGroup.LayoutParams layoutParams = appCompatImageView4.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            if (i2 != 0) {
                iIntValue -= i2;
            }
            layoutParams.height = iIntValue;
            appCompatImageView4.setLayoutParams(layoutParams);
        }
    }

    public final void l() {
        final in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        Context context = getContext();
        in.swiggy.android.mxn.feature.container.model.b bVar2 = this.model;
        d0 d0VarK = n.k(context, bVar2 != null ? bVar2.f58459c : null);
        final int i2 = 0;
        d0VarK.b(new z(this) { // from class: in.swiggy.android.mxn.feature.container.b
            public final /* synthetic */ CardContainerWidget b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                int i3 = i2;
                in.swiggy.android.mxn.feature.container.model.b bVar3 = bVar;
                CardContainerWidget cardContainerWidget = this.b;
                switch (i3) {
                    case 0:
                        CardContainerWidget.e(cardContainerWidget, bVar3, (j) obj);
                        break;
                    default:
                        CardContainerWidget.f(cardContainerWidget, bVar3);
                        break;
                }
            }
        });
        final int i3 = 1;
        d0VarK.a(new z(this) { // from class: in.swiggy.android.mxn.feature.container.b
            public final /* synthetic */ CardContainerWidget b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                int i4 = i3;
                in.swiggy.android.mxn.feature.container.model.b bVar3 = bVar;
                CardContainerWidget cardContainerWidget = this.b;
                switch (i4) {
                    case 0:
                        CardContainerWidget.e(cardContainerWidget, bVar3, (j) obj);
                        break;
                    default:
                        CardContainerWidget.f(cardContainerWidget, bVar3);
                        break;
                }
            }
        });
    }

    public final void m() {
        a aVar = this.s;
        if (aVar != null) {
            this.r.removeCallbacks(aVar);
        }
        this.s = null;
        this.t = false;
        Animation animation = getAnimation();
        if (animation != null) {
            animation.setAnimationListener(null);
        }
        clearAnimation();
        in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
        if (bVar == null) {
            return;
        }
        if (bVar.w == AnimationStatus.IN_PROGRESS) {
            AnimationStatus animationStatus = AnimationStatus.COMPLETED;
            animationStatus.getClass();
            bVar.w = animationStatus;
        }
        AnimationStatus animationStatus2 = bVar.w;
        AnimationStatus animationStatus3 = AnimationStatus.COMPLETED;
        if (animationStatus2 != animationStatus3 || bVar.v == animationStatus3) {
            return;
        }
        bVar.a(animationStatus3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [in.swiggy.android.mxn.feature.container.a, java.lang.Runnable] */
    public final void n(in.swiggy.android.mxn.feature.container.model.b bVar) {
        String str;
        boolean z = bVar.p;
        in.swiggy.android.dls.imageloading.e eVar = bVar.f58462f;
        String str2 = bVar.f58459c;
        boolean z2 = bVar.q;
        String str3 = bVar.f58458a.f58470a;
        String str4 = bVar.b.f58470a;
        v2 v2Var = this.w;
        if (z) {
            in.swiggy.android.mxn.feature.container.model.b bVar2 = this.model;
            String str5 = bVar2 != null ? bVar2.n : null;
            int iG0 = -1;
            if (str5 != null && !StringsKt.T(str5)) {
                if (in.swiggy.android.dlsutils.e.h(str5)) {
                    iG0 = in.swiggy.android.instamart_widgets.di.b.V(str5, -1);
                } else {
                    Context context = getContext();
                    context.getClass();
                    iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str5, "button_background_primary"));
                }
            }
            setCardBackgroundColor(iG0);
            v2Var.A.setBackgroundColor(0);
            v2Var.y.setBackgroundColor(0);
            v2Var.z.setBackgroundColor(0);
            setRadius(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            setClipToOutline(true);
            setElevation(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_3dp));
            in.swiggy.android.mxn.feature.container.model.b bVar3 = this.model;
            if (bVar3 == null || bVar3.t || !((str = bVar3.n) == null || StringsKt.T(str))) {
                setStrokeColor(iG0);
                setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1dp));
            } else {
                Context context2 = getContext();
                context2.getClass();
                setStrokeColor(in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBorderSecondary));
                setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_1dp));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineSpotShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_shadow_spot_2));
                setOutlineAmbientShadowColor(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_shadow_ambient_2));
            }
        } else if (bVar.t && !z2) {
            setCardBackgroundColor(0);
            setBackgroundColor(0);
            setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setMaxCardElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            setStrokeWidth(0);
            setUseCompatPadding(false);
            setPreventCornerOverlap(false);
            v2Var.A.setBackgroundColor(0);
            v2Var.y.setBackgroundColor(0);
            v2Var.z.setBackgroundColor(0);
        }
        in.swiggy.android.mxn.feature.container.model.b bVar4 = this.model;
        if (bVar4 != null) {
            in.swiggy.android.mxn.feature.container.model.c cVar = bVar4.f58458a;
            v2Var.B.setTextColor(cVar.b);
            v2Var.B.setTextStyleV2(cVar.f58471c);
        }
        in.swiggy.android.mxn.feature.container.model.b bVar5 = this.model;
        AnimationStatus animationStatus = bVar5 != null ? bVar5.v : null;
        AnimationStatus animationStatus2 = AnimationStatus.COMPLETED;
        if (animationStatus != animationStatus2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            setLayoutParams(marginLayoutParams);
        } else {
            int iB = x.b(getContext(), bVar5 != null ? (int) bVar5.f58469m : 0);
            in.swiggy.android.mxn.feature.container.model.b bVar6 = this.model;
            int iB2 = x.b(getContext(), bVar6 != null ? (int) bVar6.f58468l : 0);
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = iB2;
            marginLayoutParams2.bottomMargin = iB;
            setLayoutParams(marginLayoutParams2);
        }
        DLSLottieAnimationView dLSLottieAnimationView = v2Var.y;
        AppCompatImageView appCompatImageView = v2Var.C;
        DlsTextView dlsTextView = v2Var.B;
        RecyclerView recyclerView = v2Var.z;
        AppCompatImageView appCompatImageView2 = v2Var.w;
        AppCompatImageView appCompatImageView3 = v2Var.x;
        dLSLottieAnimationView.f();
        v2Var.y.setImageResource(0);
        appCompatImageView3.setImageResource(0);
        androidx.work.impl.utils.a.f(appCompatImageView3, false);
        appCompatImageView2.setImageResource(0);
        androidx.work.impl.utils.a.f(appCompatImageView2, false);
        if (bVar.v == animationStatus2) {
            recyclerView.getClass();
            androidx.work.impl.utils.a.q(recyclerView, false);
            recyclerView.setBackgroundColor(0);
            setVisibility(0);
            if (str4 == null || str4.length() <= 0) {
                dlsTextView.setText(str3);
            } else {
                dlsTextView.setText(str4);
            }
        } else {
            if (bVar.o) {
                dlsTextView.setText(str3);
            } else {
                if (str4 != null) {
                    if (str4.length() <= 0) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        str3 = str4;
                    }
                }
                dlsTextView.setText(str3);
            }
            recyclerView.setVisibility(8);
            setVisibility(8);
        }
        if (z2) {
            final in.swiggy.android.mxn.feature.container.model.a aVar = bVar.f58460d;
            in.swiggy.android.mxn.feature.container.model.b bVar7 = this.model;
            final int iIntValue = bVar7 != null ? bVar7.f58467k.intValue() : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_290dp);
            in.swiggy.android.mxn.feature.container.model.b bVar8 = this.model;
            if ((bVar8 != null ? bVar8.v : null) != animationStatus2) {
                if ((bVar8 != null ? bVar8.w : null) == AnimationStatus.IDLE) {
                    setInitialHeight(0);
                    in.swiggy.android.mxn.feature.container.model.b bVar9 = this.model;
                    if (bVar9 != null) {
                        AnimationStatus animationStatus3 = AnimationStatus.IN_PROGRESS;
                        animationStatus3.getClass();
                        bVar9.w = animationStatus3;
                    }
                    in.swiggy.android.mxn.feature.container.model.b bVar10 = this.model;
                    final int iB3 = x.b(getContext(), bVar10 != null ? (int) bVar10.f58469m : 0);
                    in.swiggy.android.mxn.feature.container.model.b bVar11 = this.model;
                    final int iB4 = x.b(getContext(), bVar11 != null ? (int) bVar11.f58468l : 0);
                    ?? r0 = new Runnable() { // from class: in.swiggy.android.mxn.feature.container.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            CardContainerWidget cardContainerWidget = this.f58434a;
                            cardContainerWidget.s = null;
                            if (cardContainerWidget.getVisibility() == 0) {
                                return;
                            }
                            cardContainerWidget.t = true;
                            long j2 = aVar.f58457a;
                            int i2 = iB4;
                            int i3 = iB3;
                            int i4 = iIntValue;
                            c cVar2 = new c(cardContainerWidget, i2, i3, i4);
                            if (cardContainerWidget.getVisibility() == 0) {
                                return;
                            }
                            cardContainerWidget.getLayoutParams().height = 1;
                            cardContainerWidget.setVisibility(0);
                            b0 b0Var = new b0(cardContainerWidget, i4, 4);
                            b0Var.setDuration(j2);
                            b0Var.setInterpolator(new DecelerateInterpolator());
                            b0Var.setAnimationListener(cVar2);
                            cardContainerWidget.startAnimation(b0Var);
                        }
                    };
                    this.r.postDelayed(r0, aVar.b);
                    this.s = r0;
                }
            } else if (bVar8 == null || !bVar8.f58466j) {
                setInitialHeight(iIntValue);
            } else {
                setInitialHeight(bVar8.r.intValue());
            }
        } else {
            int iIntValue2 = bVar.f58467k.intValue();
            if (bVar.w != AnimationStatus.IDLE) {
                setInitialHeight(iIntValue2);
                setVisibility(0);
                recyclerView.getClass();
                androidx.work.impl.utils.a.q(recyclerView, false);
            } else {
                setInitialHeight(iIntValue2);
                setVisibility(0);
                animationStatus2.getClass();
                bVar.w = animationStatus2;
                bVar.s.invoke();
                if (StringsKt.T(str2)) {
                    getTitleAndRecyclerAnimator().start();
                } else {
                    l();
                }
                if (eVar != null) {
                    appCompatImageView.getClass();
                    androidx.work.impl.utils.a.q(appCompatImageView, false);
                }
            }
        }
        if (StringsKt.T(str2) || bVar.v == animationStatus2) {
            k(bVar);
        }
        int i2 = bVar.f58463g;
        int i3 = bVar.f58464h;
        String strB = eVar != null ? eVar.b.b(i3, i2, eVar.f45173a) : null;
        if (strB != null) {
            if (bVar.v == animationStatus2 || bVar.w == animationStatus2) {
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.q(appCompatImageView, false);
            }
            g gVar = eVar.f45174c;
            appCompatImageView.getClass();
            gVar.a(strB, appCompatImageView, this.q);
            appCompatImageView.getClass();
            ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams3.width = i2;
                layoutParams3.height = i3;
                appCompatImageView.setLayoutParams(layoutParams3);
            }
        }
        in.swiggy.android.mxn.feature.container.model.b bVar12 = this.model;
        if (bVar12 == null || !bVar12.p) {
            ViewGroup.LayoutParams layoutParams4 = dlsTextView.getLayoutParams();
            layoutParams4.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_18dp);
        }
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.u) {
            this.u = false;
            in.swiggy.android.mxn.feature.container.model.b bVar = this.model;
            if (bVar != null) {
                n(bVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s != null || this.t) {
            m();
            this.u = true;
        }
    }

    public void setDataModel(@NotNull in.swiggy.android.mxn.feature.container.model.b model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.mxn.feature.container.model.b m305getDataModel() {
        return this.model;
    }
}
