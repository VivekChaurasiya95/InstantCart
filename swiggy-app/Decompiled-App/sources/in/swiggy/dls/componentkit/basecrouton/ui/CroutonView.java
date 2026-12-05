package in.swiggy.dls.componentkit.basecrouton.ui;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.foundation.lazy.layout.v0;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import defpackage.w;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.basecrouton.models.CroutonBannerCreativeType;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageCornerSize;
import in.swiggy.dls.componentkit.basecrouton.models.LeadingImageSize;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeIconDirection;
import in.swiggy.dls.componentkit.basecrouton.models.NudgeVariant;
import in.swiggy.dls.componentkit.basecrouton.models.b0;
import in.swiggy.dls.componentkit.basecrouton.models.c0;
import in.swiggy.dls.componentkit.basecrouton.models.d0;
import in.swiggy.dls.componentkit.basecrouton.models.e0;
import in.swiggy.dls.componentkit.basecrouton.models.f0;
import in.swiggy.dls.componentkit.basecrouton.models.g0;
import in.swiggy.dls.componentkit.basecrouton.models.h0;
import in.swiggy.dls.componentkit.basecrouton.models.i0;
import in.swiggy.dls.componentkit.basecrouton.models.j0;
import in.swiggy.dls.componentkit.basecrouton.models.l0;
import in.swiggy.dls.componentkit.basecrouton.models.m0;
import in.swiggy.dls.componentkit.basecrouton.models.n0;
import in.swiggy.dls.componentkit.basecrouton.models.o0;
import in.swiggy.dls.componentkit.basecrouton.models.p0;
import in.swiggy.dls.componentkit.basecrouton.models.q0;
import in.swiggy.dls.componentkit.basecrouton.models.r0;
import in.swiggy.dls.componentkit.basecrouton.models.s0;
import in.swiggy.dls.componentkit.basecrouton.models.t0;
import in.swiggy.dls.componentkit.basecrouton.models.u0;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CroutonView extends ConstraintLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f80181i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.componentkit.basecrouton.models.i f80182a;
    public in.swiggy.android.widget.multisizemxn.item.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f80183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.basecrouton.models.h f80184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.databinding.h f80185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CustomRatingBar f80186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f80187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f80188h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CroutonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_crouton_view, this);
        int i2 = in.swiggy.dls.componentkit.g.barrier_leading_end;
        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
            i2 = in.swiggy.dls.componentkit.g.barrier_trailing_start;
            if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
                i2 = in.swiggy.dls.componentkit.g.content_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                if (constraintLayout != null) {
                    i2 = in.swiggy.dls.componentkit.g.croutonBanner;
                    FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                    if (frameLayout != null) {
                        i2 = in.swiggy.dls.componentkit.g.croutonBannerImage;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                        if (shapeableImageView != null) {
                            i2 = in.swiggy.dls.componentkit.g.croutonBannerLottie;
                            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i2);
                            if (dLSLottieAnimationView != null) {
                                i2 = in.swiggy.dls.componentkit.g.croutonButton;
                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                if (linearLayout != null) {
                                    i2 = in.swiggy.dls.componentkit.g.croutonButtonIcon;
                                    ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i2);
                                    if (imageView != null) {
                                        i2 = in.swiggy.dls.componentkit.g.croutonButtonSubtitle;
                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                        if (dlsTextView != null) {
                                            i2 = in.swiggy.dls.componentkit.g.croutonButtonTitle;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView2 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.crouton_card_container;
                                                CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                                                if (cardContainer != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.croutonNudge;
                                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                    if (dlsTextView3 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.crouton_root_layout;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                        if (constraintLayout2 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.leadingImage;
                                                            ShapeableImageView shapeableImageView2 = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                                                            if (shapeableImageView2 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.leadingImageStack;
                                                                FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                                                                if (frameLayout2 != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.rating_bar;
                                                                    CustomRatingBar customRatingBar = (CustomRatingBar) com.facebook.appevents.c.u(this, i2);
                                                                    if (customRatingBar != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.subtitle_text_view;
                                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                        if (dlsTextView4 != null) {
                                                                            i2 = in.swiggy.dls.componentkit.g.title_text_view;
                                                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                            if (dlsTextView5 != null) {
                                                                                i2 = in.swiggy.dls.componentkit.g.title_trailing_icon;
                                                                                DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(this, i2);
                                                                                if (dlsIcon != null) {
                                                                                    i2 = in.swiggy.dls.componentkit.g.track_eta_pill_icon;
                                                                                    ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(this, i2);
                                                                                    if (imageView2 != null) {
                                                                                        i2 = in.swiggy.dls.componentkit.g.track_eta_pill_icon_time_number;
                                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                        if (dlsTextView6 != null) {
                                                                                            i2 = in.swiggy.dls.componentkit.g.track_eta_pill_icon_time_text;
                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                                            if (dlsTextView7 != null) {
                                                                                                i2 = in.swiggy.dls.componentkit.g.track_eta_pill_root;
                                                                                                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) com.facebook.appevents.c.u(this, i2);
                                                                                                if (linearLayoutCompat != null) {
                                                                                                    i2 = in.swiggy.dls.componentkit.g.trailingIcon;
                                                                                                    DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(this, i2);
                                                                                                    if (dlsIcon2 != null) {
                                                                                                        i2 = in.swiggy.dls.componentkit.g.trailingIconAsset;
                                                                                                        ShapeableImageView shapeableImageView3 = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                                                                                                        if (shapeableImageView3 != null) {
                                                                                                            i2 = in.swiggy.dls.componentkit.g.trailingIconContainer;
                                                                                                            LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                                                                                                            if (linearLayout2 != null) {
                                                                                                                this.f80185e = new in.swiggy.dls.componentkit.databinding.h(this, constraintLayout, frameLayout, shapeableImageView, dLSLottieAnimationView, linearLayout, imageView, dlsTextView, dlsTextView2, cardContainer, dlsTextView3, constraintLayout2, shapeableImageView2, frameLayout2, customRatingBar, dlsTextView4, dlsTextView5, dlsIcon, imageView2, dlsTextView6, dlsTextView7, linearLayoutCompat, dlsIcon2, shapeableImageView3, linearLayout2);
                                                                                                                this.f80186f = customRatingBar;
                                                                                                                this.f80187g = linearLayout.getMinimumWidth();
                                                                                                                this.f80188h = linearLayout.getMinimumHeight();
                                                                                                                return;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public static void p(ImageView imageView, in.swiggy.android.dls.imageloading.a aVar, String str, Function0 function0, Function0 function1, Function0 function2) {
        in.swiggy.android.compose.instamart.giftcard.orders.ui.c cVar = new in.swiggy.android.compose.instamart.giftcard.orders.ui.c(imageView, aVar, str, function1, function2, function0, 1);
        if (imageView.getWidth() <= 0 || imageView.getHeight() <= 0) {
            imageView.post(new in.swiggy.android.widget.multisizemxn.item.e(cVar, 5));
        } else {
            cVar.invoke();
        }
    }

    public static Integer q(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (Integer) (failure instanceof Result.Failure ? null : failure);
    }

    private final void setupBanner(in.swiggy.dls.componentkit.basecrouton.models.h hVar) {
        CroutonBannerCreativeType croutonBannerCreativeType;
        in.swiggy.dls.componentkit.basecrouton.models.h hVar2 = (hVar == null || StringsKt.T(hVar.b) || !((croutonBannerCreativeType = hVar.f80026a) == CroutonBannerCreativeType.IMAGE || croutonBannerCreativeType == CroutonBannerCreativeType.LOTTIE)) ? null : hVar;
        if (hVar2 == null) {
            m();
            if (this.f80183c) {
                n();
                return;
            }
            return;
        }
        CroutonBannerCreativeType croutonBannerCreativeType2 = hVar2.f80026a;
        if (this.f80183c && this.f80184d == hVar2) {
            return;
        }
        m();
        this.f80184d = hVar2;
        this.f80183c = true;
        in.swiggy.dls.componentkit.databinding.h hVar3 = this.f80185e;
        ConstraintLayout constraintLayout = hVar3.f80507l;
        FrameLayout frameLayout = hVar3.f80498c;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        constraintLayout.setLayoutParams(eVar);
        hVar3.f80507l.setMinimumHeight(getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp));
        frameLayout.setOnClickListener(null);
        in.swiggy.android.foodcartcommons.services.c.Z(frameLayout, false);
        ShapeableImageView shapeableImageView = hVar3.f80499d;
        CroutonBannerCreativeType croutonBannerCreativeType3 = CroutonBannerCreativeType.IMAGE;
        shapeableImageView.setVisibility(croutonBannerCreativeType2 == croutonBannerCreativeType3 ? 0 : 8);
        hVar3.f80500e.setVisibility(croutonBannerCreativeType2 == CroutonBannerCreativeType.LOTTIE ? 0 : 8);
        qa qaVar = new qa(this, hVar2, frameLayout, croutonBannerCreativeType2 == croutonBannerCreativeType3, 5);
        if (frameLayout.getWidth() > 0) {
            qaVar.invoke();
        } else {
            frameLayout.post(new in.swiggy.android.widget.multisizemxn.item.e(qaVar, 7));
        }
        long j2 = hVar2.f80029e;
        if (j2 > 0) {
            in.swiggy.android.widget.multisizemxn.item.e eVar2 = new in.swiggy.android.widget.multisizemxn.item.e(this, 6);
            this.b = eVar2;
            frameLayout.postDelayed(eVar2, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    private final void setupButton(in.swiggy.dls.componentkit.basecrouton.models.a aVar) {
        int iIntValue;
        Integer num;
        Object failure;
        Object failure2;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        LinearLayout linearLayout = hVar.f80501f;
        LinearLayout linearLayout2 = hVar.f80501f;
        in.swiggy.android.foodcartcommons.services.c.Z(linearLayout, aVar != null);
        if (aVar == null) {
            return;
        }
        String str = aVar.f79989j;
        Float f2 = aVar.f79988i;
        boolean z = aVar.f79990k;
        o0 o0Var = aVar.f79981a;
        DlsTextView dlsTextView = hVar.f80504i;
        dlsTextView.setText(o0Var.f80107a);
        in.swiggy.android.foodcartcommons.services.c.f(dlsTextView, o0Var.b, null, null);
        o0 o0Var2 = aVar.b;
        DlsTextView dlsTextView2 = hVar.f80503h;
        if (o0Var2 != null) {
            dlsTextView2.setText(o0Var2.f80107a);
            in.swiggy.android.foodcartcommons.services.c.f(dlsTextView2, o0Var2.b, null, null);
            in.swiggy.android.foodcartcommons.services.c.Z(dlsTextView2, true);
        } else {
            in.swiggy.android.foodcartcommons.services.c.Z(dlsTextView2, false);
        }
        Integer num2 = aVar.f79983d;
        if (num2 != null) {
            linearLayout2.setBackgroundResource(num2.intValue());
        }
        setupButtonIcon(aVar.f79985f);
        float f3 = getResources().getDisplayMetrics().density;
        Integer num3 = aVar.f79986g;
        Integer numValueOf = num3 != null ? Integer.valueOf((int) (num3.intValue() * f3)) : null;
        linearLayout2.setMinimumWidth(z ? 0 : this.f80187g);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = z ? 0 : this.f80188h;
        }
        linearLayout2.setMinimumHeight(iIntValue);
        ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = numValueOf != null ? numValueOf.intValue() : -2;
        linearLayout2.setLayoutParams(layoutParams);
        in.swiggy.dls.componentkit.basecrouton.models.c cVar = aVar.f79987h;
        if (cVar != null) {
            Float f4 = cVar.f79996a;
            int iFloatValue = f4 != null ? (int) (f4.floatValue() * f3) : linearLayout2.getPaddingStart();
            Float f5 = cVar.f79997c;
            int iFloatValue2 = f5 != null ? (int) (f5.floatValue() * f3) : linearLayout2.getPaddingTop();
            Float f6 = cVar.b;
            int iFloatValue3 = f6 != null ? (int) (f6.floatValue() * f3) : linearLayout2.getPaddingEnd();
            Float f7 = cVar.f79998d;
            linearLayout2.setPadding(iFloatValue, iFloatValue2, iFloatValue3, f7 != null ? (int) (f7.floatValue() * f3) : linearLayout2.getPaddingBottom());
        }
        String str2 = aVar.f79984e;
        if (str2 == null) {
            num = null;
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                try {
                    kotlin.k kVar = Result.b;
                    failure2 = Integer.valueOf(Color.parseColor(str2));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure2 = new Result.Failure(th);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                num = (Integer) failure2;
            } else {
                num = null;
            }
        }
        boolean z2 = f2 != null;
        boolean z3 = str != null;
        if (z2 || z3 || num != null) {
            Drawable background = linearLayout2.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable == null) {
                gradientDrawable = new GradientDrawable();
                linearLayout2.setBackground(gradientDrawable);
            }
            if (num != null) {
                gradientDrawable.setColor(num.intValue());
            }
            if (f2 != null) {
                gradientDrawable.setCornerRadius(f2.floatValue() * f3);
            }
            if (z3) {
                try {
                    kotlin.k kVar3 = Result.b;
                    failure = Integer.valueOf(Color.parseColor(str));
                } catch (Throwable th2) {
                    kotlin.k kVar4 = Result.b;
                    failure = new Result.Failure(th2);
                }
                Integer num4 = (Integer) (failure instanceof Result.Failure ? null : failure);
                int i2 = (int) (f3 * 1.0f);
                if (num4 != null) {
                    gradientDrawable.setStroke(i2, num4.intValue());
                }
            }
        }
        in.swiggy.android.foodcartcommons.services.c.a0(linearLayout2, aVar.f79982c);
    }

    private final void setupButtonContentLayout(boolean z) {
    }

    private final void setupButtonIcon(in.swiggy.dls.componentkit.basecrouton.models.b bVar) {
        in.swiggy.dls.componentkit.basecrouton.models.a aVar;
        final int i2 = 0;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (bVar != null) {
            String str = bVar.f79992a;
            if (!StringsKt.T(str)) {
                final int i3 = 1;
                setupButtonContentLayout(true);
                float f2 = getResources().getDisplayMetrics().density;
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = this.f80182a;
                boolean z = (iVar == null || (aVar = iVar.f80039e) == null || !aVar.f79990k) ? false : true;
                if (z) {
                    in.swiggy.android.foodcartcommons.services.c.Z(hVar.f80502g, false);
                } else {
                    in.swiggy.android.foodcartcommons.services.c.Z(hVar.f80502g, true);
                }
                ImageView imageView = hVar.f80502g;
                final boolean z2 = z;
                p(imageView, bVar.b, str, new Function0() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i2;
                        CroutonView croutonView = this;
                        boolean z3 = z2;
                        switch (i4) {
                            case 0:
                                in.swiggy.dls.componentkit.databinding.h hVar2 = croutonView.f80185e;
                                if (z3) {
                                    in.swiggy.android.foodcartcommons.services.c.Z(hVar2.f80502g, false);
                                } else {
                                    hVar2.f80502g.setVisibility(4);
                                }
                                break;
                            default:
                                if (z3) {
                                    in.swiggy.android.foodcartcommons.services.c.Z(croutonView.f80185e.f80502g, true);
                                } else {
                                    int i5 = CroutonView.f80181i;
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new in.swiggy.android.widget.menu.filter.badge.compose.b(26, this, bVar), new Function0() { // from class: in.swiggy.dls.componentkit.basecrouton.ui.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        CroutonView croutonView = this;
                        boolean z3 = z2;
                        switch (i4) {
                            case 0:
                                in.swiggy.dls.componentkit.databinding.h hVar2 = croutonView.f80185e;
                                if (z3) {
                                    in.swiggy.android.foodcartcommons.services.c.Z(hVar2.f80502g, false);
                                } else {
                                    hVar2.f80502g.setVisibility(4);
                                }
                                break;
                            default:
                                if (z3) {
                                    in.swiggy.android.foodcartcommons.services.c.Z(croutonView.f80185e.f80502g, true);
                                } else {
                                    int i5 = CroutonView.f80181i;
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                return;
            }
        }
        in.swiggy.android.foodcartcommons.services.c.Z(hVar.f80502g, false);
    }

    private final void setupClickHandlers(in.swiggy.dls.componentkit.basecrouton.models.d dVar) {
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        in.swiggy.android.foodcartcommons.services.c.a0(hVar.f80507l, dVar.f80004c);
        in.swiggy.android.foodcartcommons.services.c.a0(hVar.q, dVar.f80003a);
        in.swiggy.android.foodcartcommons.services.c.a0(hVar.p, dVar.b);
        ShapeableImageView shapeableImageView = hVar.f80508m;
        Function0 function0 = dVar.f80005d;
        in.swiggy.android.foodcartcommons.services.c.a0(shapeableImageView, function0);
        in.swiggy.android.foodcartcommons.services.c.a0(hVar.n, function0);
    }

    private final void setupEtaPill(l0 l0Var) {
        GradientDrawable gradientDrawable;
        int color;
        int color2;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        LinearLayoutCompat linearLayoutCompat = hVar.v;
        DlsTextView dlsTextView = hVar.u;
        DlsTextView dlsTextView2 = hVar.t;
        ImageView imageView = hVar.s;
        LayoutTransition layoutTransition = linearLayoutCompat.getLayoutTransition();
        int color3 = 0;
        if (layoutTransition != null) {
            layoutTransition.setAnimateParentHierarchy(false);
        }
        in.swiggy.android.foodcartcommons.services.c.Z(linearLayoutCompat, true);
        c0 c0Var = l0Var.b;
        b0 b0Var = l0Var.f80077a;
        in.swiggy.android.foodcartcommons.services.c.Z(imageView, c0Var != null);
        in.swiggy.android.foodcartcommons.services.c.Z(dlsTextView2, b0Var != null);
        in.swiggy.android.foodcartcommons.services.c.Z(dlsTextView, b0Var != null);
        if (b0Var != null) {
            o0 o0Var = b0Var.f79995d;
            o0 o0Var2 = b0Var.f79993a;
            dlsTextView2.setText(o0Var2.f80107a);
            p0 p0Var = o0Var2.b;
            if (p0Var != null) {
                in.swiggy.android.foodcartcommons.services.c.f(dlsTextView2, p0Var, null, null);
            }
            dlsTextView.setText(o0Var.f80107a);
            p0 p0Var2 = o0Var.b;
            if (p0Var2 != null) {
                in.swiggy.android.foodcartcommons.services.c.f(dlsTextView, p0Var2, null, null);
            }
        }
        Integer num = l0Var.f80078c;
        if (num != null) {
            linearLayoutCompat.setBackground(getContext().getDrawable(num.intValue()));
            List list = l0Var.f80079d;
            if (list != null) {
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp);
                if (list.size() == 1) {
                    Drawable drawableMutate = linearLayoutCompat.getBackground().mutate();
                    gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                    if (gradientDrawable != null) {
                        try {
                            color2 = Color.parseColor((String) CollectionsKt.U(list));
                        } catch (Exception unused) {
                            color2 = 0;
                        }
                        gradientDrawable.setColor(color2);
                        try {
                            color3 = Color.parseColor((String) CollectionsKt.U(list));
                        } catch (Exception unused2) {
                        }
                        gradientDrawable.setStroke(dimensionPixelSize, color3);
                    }
                } else if (list.size() >= 2) {
                    Drawable drawableMutate2 = linearLayoutCompat.getBackground().mutate();
                    gradientDrawable = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setOrientation(l0Var.f80080e);
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            try {
                                color = Color.parseColor((String) it.next());
                            } catch (Exception unused3) {
                                color = 0;
                            }
                            arrayList.add(Integer.valueOf(color));
                        }
                        gradientDrawable.setColors(CollectionsKt.D0(arrayList));
                        try {
                            color3 = Color.parseColor((String) CollectionsKt.U(list));
                        } catch (Exception unused4) {
                        }
                        gradientDrawable.setStroke(dimensionPixelSize, color3);
                    }
                }
            }
        }
        c0 c0Var2 = l0Var.b;
        if (c0Var2 != null) {
            imageView.setImageResource(c0Var2.f79999a);
            Integer num2 = c0Var2.b;
            if (num2 != null) {
                imageView.getDrawable().setTint(getContext().getColor(num2.intValue()));
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupLayout(h0 h0Var) {
        if (h0Var == null) {
            return;
        }
        in.swiggy.android.discovery.viewmodels.l lVar = h0Var.f80033a;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (lVar != null && !(lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.f)) {
            if (lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.g) {
                ConstraintLayout constraintLayout = hVar.f80507l;
                constraintLayout.setMinHeight(constraintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_86dp));
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                layoutParams.getClass();
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                ((ViewGroup.MarginLayoutParams) eVar).height = -2;
                constraintLayout.setLayoutParams(eVar);
            } else {
                if (!(lVar instanceof in.swiggy.dls.componentkit.basecrouton.models.e)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                ConstraintLayout constraintLayout2 = hVar.f80507l;
                ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
                layoutParams2.getClass();
                androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
                ((ViewGroup.MarginLayoutParams) eVar2).height = constraintLayout2.getContext().getResources().getDimensionPixelSize(((in.swiggy.dls.componentkit.basecrouton.models.e) lVar).f80015c);
                constraintLayout2.setLayoutParams(eVar2);
            }
        }
        Integer num = h0Var.f80034c;
        if (num != null) {
            int iIntValue = num.intValue();
            CardContainer cardContainer = hVar.f80505j;
            ViewGroup.LayoutParams layoutParams3 = cardContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(iIntValue);
                marginLayoutParams.setMarginEnd(iIntValue);
                cardContainer.setLayoutParams(marginLayoutParams);
            }
        }
        Integer num2 = h0Var.f80035d;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            ConstraintLayout constraintLayout3 = hVar.b;
            constraintLayout3.setPadding(iIntValue2, constraintLayout3.getPaddingTop(), iIntValue2, hVar.b.getPaddingBottom());
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupLeadingImage(g0 g0Var) {
        int i2;
        int iG0;
        Object failure;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        boolean z = false;
        int i3 = 1;
        in.swiggy.android.foodcartcommons.services.c.Z(hVar.f80508m, (g0Var == null || (g0Var instanceof e0)) ? false : true);
        in.swiggy.android.foodcartcommons.services.c.Z(hVar.n, g0Var instanceof e0);
        if (g0Var == null) {
            return;
        }
        int i4 = 24;
        AttributeSet attributeSet = null;
        if (g0Var instanceof d0) {
            d0 d0Var = (d0) g0Var;
            float f2 = getContext().getResources().getDisplayMetrics().density;
            Resources resources = getContext().getResources();
            LeadingImageSize leadingImageSize = d0Var.b;
            in.swiggy.android.dls.imageloading.e eVar = d0Var.f80006a;
            int dimensionPixelSize = resources.getDimensionPixelSize(leadingImageSize.getDimen());
            Integer num = d0Var.f80010f;
            int iB = num != null ? kotlin.math.c.b(num.intValue() * f2) : dimensionPixelSize;
            Integer num2 = d0Var.f80011g;
            if (num2 != null) {
                dimensionPixelSize = kotlin.math.c.b(num2.intValue() * f2);
            }
            ShapeableImageView shapeableImageView = getBinding().f80508m;
            ViewGroup.LayoutParams layoutParams = getBinding().f80508m.getLayoutParams();
            layoutParams.width = iB;
            layoutParams.height = dimensionPixelSize;
            shapeableImageView.setLayoutParams(layoutParams);
            LeadingImageCornerSize leadingImageCornerSize = d0Var.f80007c;
            in.swiggy.android.foodcartcommons.services.c.Y(this, leadingImageCornerSize != null ? Integer.valueOf(leadingImageCornerSize.getDimen()) : null, d0Var.f80012h);
            Float f3 = d0Var.f80013i;
            String str = d0Var.f80014j;
            if (f3 == null || f3.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                getBinding().f80508m.setStrokeWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                getBinding().f80508m.setStrokeColor(null);
                getBinding().f80508m.setPadding(0, 0, 0, 0);
            } else {
                float fFloatValue = getContext().getResources().getDisplayMetrics().density * f3.floatValue();
                getBinding().f80508m.setStrokeWidth(fFloatValue);
                if (str == null) {
                    Context context = getContext();
                    context.getClass();
                    iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBorderSecondary);
                } else {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        try {
                            kotlin.k kVar = Result.b;
                            failure = Integer.valueOf(Color.parseColor(str));
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Integer num3 = (Integer) (failure instanceof Result.Failure ? null : failure);
                        if (num3 != null) {
                            iG0 = num3.intValue();
                        } else {
                            Context context2 = getContext();
                            context2.getClass();
                            iG0 = in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBorderSecondary);
                        }
                    } else {
                        Context context3 = getContext();
                        context3.getClass();
                        iG0 = in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.colorBorderSecondary);
                    }
                }
                getBinding().f80508m.setStrokeColor(ColorStateList.valueOf(iG0));
                int iB2 = kotlin.math.c.b(fFloatValue);
                i3 = iB2 >= 1 ? iB2 : 1;
                getBinding().f80508m.setPadding(i3, i3, i3, i3);
            }
            eVar.f45174c.a(eVar.b.b(dimensionPixelSize, iB, eVar.f45173a), getBinding().f80508m, new in.swiggy.android.mndutils.n(d0Var, this, z, i4));
            if (d0Var.f80008d) {
                ShapeableImageView shapeableImageView2 = getBinding().f80508m;
                shapeableImageView2.setElevation(shapeableImageView2.getContext().getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp));
                Context context4 = shapeableImageView2.getContext();
                context4.getClass();
                shapeableImageView2.setStrokeColor(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context4, in.swiggy.android.dls.f.colorBackgroundPrimary)));
                shapeableImageView2.setStrokeWidth(shapeableImageView2.getContext().getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp));
                int dimensionPixelSize2 = shapeableImageView2.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp);
                shapeableImageView2.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
                ConstraintLayout constraintLayout = getBinding().b;
                if (getBinding().f80508m.getVisibility() == 0) {
                    constraintLayout.setClipChildren(false);
                    constraintLayout.setClipToPadding(false);
                    return;
                }
                return;
            }
            return;
        }
        if (g0Var instanceof f0) {
            f0 f0Var = (f0) g0Var;
            ShapeableImageView shapeableImageView3 = getBinding().f80508m;
            in.swiggy.android.foodcartcommons.services.c.b0(this, f0Var.f80022c.getDimen());
            LeadingImageCornerSize leadingImageCornerSize2 = f0Var.f80023d;
            in.swiggy.android.foodcartcommons.services.c.Y(this, leadingImageCornerSize2 != null ? Integer.valueOf(leadingImageCornerSize2.getDimen()) : null, null);
            f0Var.b.a(f0Var.f80021a, getBinding().f80508m, new in.swiggy.android.web.intentChooser.a(i4, f0Var, shapeableImageView3));
            return;
        }
        if (g0Var instanceof c0) {
            c0 c0Var = (c0) g0Var;
            ShapeableImageView shapeableImageView4 = getBinding().f80508m;
            try {
                in.swiggy.android.foodcartcommons.services.c.b0(this, c0Var.f80000c.getDimen());
                LeadingImageCornerSize leadingImageCornerSize3 = c0Var.f80001d;
                in.swiggy.android.foodcartcommons.services.c.Y(this, leadingImageCornerSize3 != null ? Integer.valueOf(leadingImageCornerSize3.getDimen()) : null, null);
                shapeableImageView4.setImageResource(c0Var.f79999a);
                Integer num4 = c0Var.b;
                shapeableImageView4.setImageTintList(num4 != null ? ColorStateList.valueOf(shapeableImageView4.getContext().getColor(num4.intValue())) : null);
                return;
            } catch (Exception unused) {
                Integer num5 = c0Var.f80002e;
                if (num5 != null) {
                    shapeableImageView4.setImageResource(num5.intValue());
                    return;
                }
                return;
            }
        }
        if (!(g0Var instanceof e0)) {
            androidx.work.impl.model.p.j();
            return;
        }
        e0 e0Var = (e0) g0Var;
        FrameLayout frameLayout = getBinding().n;
        frameLayout.removeAllViews();
        float f4 = getContext().getResources().getDisplayMetrics().density;
        Resources resources2 = getContext().getResources();
        LeadingImageSize leadingImageSize2 = e0Var.b;
        ArrayList arrayList = e0Var.f80016a;
        int dimensionPixelSize3 = resources2.getDimensionPixelSize(leadingImageSize2.getDimen());
        in.swiggy.android.dls.cardcontainer.a aVar = e0Var.f80019e;
        int dimensionPixelSize4 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
        int i5 = (dimensionPixelSize4 * 2) + dimensionPixelSize3;
        int i6 = (int) ((e0Var.f80017c * f4) + 0.5f);
        float f5 = dimensionPixelSize3 / 2.0f;
        int i7 = 0;
        for (Object obj : CollectionsKt.w0(arrayList, 3)) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                ?? r18 = attributeSet;
                a0.p();
                throw r18;
            }
            f0 f0Var2 = (f0) obj;
            int i9 = i3;
            ShapeableImageView shapeableImageView5 = new ShapeableImageView(getContext());
            com.google.android.material.shape.m mVarE = shapeableImageView5.getShapeAppearanceModel().e();
            mVarE.c(f5);
            shapeableImageView5.setShapeAppearanceModel(mVarE.a());
            shapeableImageView5.setScaleType(ImageView.ScaleType.CENTER_CROP);
            Context context5 = shapeableImageView5.getContext();
            context5.getClass();
            shapeableImageView5.setStrokeColor(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context5, in.swiggy.android.dls.f.colorBackgroundPrimary)));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i5, i5);
            layoutParams2.setMarginStart(i7 * i6);
            layoutParams2.gravity = 16;
            Context context6 = getContext();
            context6.getClass();
            CardContainer cardContainer = new CardContainer(context6, attributeSet);
            cardContainer.setDataModel(aVar);
            cardContainer.setPadding(dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4);
            cardContainer.addView(shapeableImageView5, new ViewGroup.LayoutParams(-1, -1));
            frameLayout.addView(cardContainer, layoutParams2);
            f0Var2.b.a(f0Var2.f80021a, shapeableImageView5, new in.swiggy.android.web.intentChooser.b(i4, f0Var2, shapeableImageView5));
            i7 = i8;
            i3 = i9;
            attributeSet = attributeSet;
        }
        if (arrayList.isEmpty()) {
            i2 = 0;
        } else {
            int size = arrayList.size();
            i2 = (((size > 3 ? 3 : size) - 1) * i6) + i5;
        }
        ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = i2;
        } else {
            layoutParams3 = new FrameLayout.LayoutParams(i2, -2);
        }
        frameLayout.setLayoutParams(layoutParams3);
    }

    private final void setupNudge(i0 i0Var) {
        in.swiggy.android.foodcartcommons.services.c.Z(this.f80185e.f80506k, i0Var != null);
        if (i0Var == null) {
            return;
        }
        String strM = i0Var.b;
        String str = i0Var.f80049c;
        if (str != null && !StringsKt.T(str)) {
            strM = w.m(strM, "  ", str);
        }
        String str2 = strM;
        l(i0Var, str2, null);
        j0 j0Var = i0Var.f80054h;
        if (j0Var != null) {
            j0 j0Var2 = !StringsKt.T(j0Var.f80059a) ? j0Var : null;
            if (j0Var2 != null) {
                in.swiggy.android.dls.imageloading.a aVar = j0Var2.b;
                NudgeVariant nudgeVariant = i0Var.f80048a;
                in.swiggy.android.widget.grid.dish.first.compose.factory.j jVar = new in.swiggy.android.widget.grid.dish.first.compose.factory.j(this, j0Var2, i0Var, str2, 10);
                Integer iconWidthPx = nudgeVariant.getIconWidthPx();
                if (iconWidthPx != null) {
                    int iIntValue = iconWidthPx.intValue();
                    Integer iconHeightPx = nudgeVariant.getIconHeightPx();
                    if (iconHeightPx != null) {
                        int iIntValue2 = iconHeightPx.intValue();
                        float f2 = getContext().getResources().getDisplayMetrics().density;
                        aVar.b.R(aVar.f45171a.b(kotlin.math.c.b(iIntValue2 * f2), kotlin.math.c.b(iIntValue * f2), j0Var2.f80059a), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(jVar, 13));
                    }
                }
            }
        }
    }

    private final void setupRating(m0 m0Var) {
        CustomRatingBar customRatingBar = this.f80185e.o;
        in.swiggy.android.foodcartcommons.services.c.Z(customRatingBar, true);
        m0Var.getClass();
        customRatingBar.setRating(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupSimpleTitle(o0 o0Var) {
        Integer num;
        DlsTextView dlsTextView = this.f80185e.q;
        p0 p0Var = o0Var.b;
        String str = o0Var.f80107a;
        int iIntValue = 1;
        CharSequence charSequenceA = str;
        if (p0Var != null) {
            charSequenceA = str;
            if (p0Var.f80118c) {
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e(str);
                eVar.j();
                Context context = dlsTextView.getContext();
                context.getClass();
                charSequenceA = eVar.a(context);
            }
        }
        dlsTextView.setText(charSequenceA);
        if (p0Var != null && (num = p0Var.f80119d) != null) {
            iIntValue = num.intValue();
        }
        dlsTextView.setMaxLines(iIntValue);
        in.swiggy.android.foodcartcommons.services.c.f(dlsTextView, p0Var, in.swiggy.dls.componentkit.basecrouton.models.j.f80056a, in.swiggy.dls.componentkit.basecrouton.models.j.b);
    }

    private final void setupSpecialComponent(n0 n0Var) {
        if (n0Var == null) {
            return;
        }
        if (n0Var instanceof l0) {
            setupEtaPill((l0) n0Var);
        } else if (n0Var instanceof m0) {
            setupRating((m0) n0Var);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    private final void setupStyledTitle(List<o0> list) {
        CharSequence charSequenceA;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        if (list.isEmpty()) {
            charSequenceA = new SpannableString("");
        } else {
            in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e("");
            for (o0 o0Var : list) {
                String str = o0Var.f80107a;
                p0 p0Var = o0Var.b;
                eVar.i(str);
                if (p0Var != null && (textColor = p0Var.f80117a) != null) {
                    eVar.b(textColor);
                }
                if (p0Var != null && (textStyleV2 = p0Var.b) != null) {
                    eVar.h(textStyleV2);
                }
            }
            Context context = getContext();
            context.getClass();
            charSequenceA = eVar.a(context);
        }
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        hVar.q.setText(charSequenceA);
        hVar.q.setMaxLines(1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupSubtitle(o0 o0Var) {
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        in.swiggy.android.foodcartcommons.services.c.Z(hVar.p, o0Var != null);
        if (o0Var == null) {
            return;
        }
        String str = o0Var.f80107a;
        p0 p0Var = o0Var.b;
        DlsTextView dlsTextView = hVar.p;
        dlsTextView.setSelected(true);
        CharSequence charSequenceA = str;
        if (p0Var != null) {
            charSequenceA = str;
            if (p0Var.f80118c) {
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e(str);
                eVar.j();
                Context context = dlsTextView.getContext();
                context.getClass();
                charSequenceA = eVar.a(context);
            }
        }
        dlsTextView.setText(charSequenceA);
        in.swiggy.android.foodcartcommons.services.c.f(dlsTextView, p0Var, in.swiggy.dls.componentkit.basecrouton.models.j.f80057c, in.swiggy.dls.componentkit.basecrouton.models.j.f80058d);
    }

    private final void setupTitleFromConfig(s0 s0Var) {
        if (s0Var instanceof r0) {
            setupSimpleTitle(((r0) s0Var).f80139a);
        } else if (s0Var instanceof q0) {
            setupStyledTitle(((q0) s0Var).f80130a);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    private final void setupTitleSubtitleVisibility(in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        o0 o0Var = iVar.b;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (o0Var == null) {
            in.swiggy.android.foodcartcommons.services.c.Z(hVar.q, true);
        } else {
            in.swiggy.android.foodcartcommons.services.c.Z(hVar.q, true);
            in.swiggy.android.foodcartcommons.services.c.Z(hVar.p, true);
        }
    }

    private final void setupTitleTrailingIcon(Icon icon) {
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (icon == null) {
            in.swiggy.android.foodcartcommons.services.c.Z(hVar.r, false);
        } else {
            in.swiggy.android.foodcartcommons.services.c.Z(hVar.r, true);
            hVar.r.setIcon(icon);
        }
    }

    private final void setupTrailingIcon(u0 u0Var) {
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        LinearLayout linearLayout = hVar.y;
        DlsIcon dlsIcon = hVar.w;
        ShapeableImageView shapeableImageView = hVar.x;
        in.swiggy.android.foodcartcommons.services.c.Z(linearLayout, u0Var != null);
        if (u0Var == null) {
            return;
        }
        v0 v0Var = u0Var.f80157a;
        t0 t0Var = u0Var.f80158c;
        if (t0Var == null || StringsKt.T(t0Var.f80152a)) {
            t0Var = null;
        }
        if (t0Var == null) {
            in.swiggy.android.foodcartcommons.services.c.Z(dlsIcon, true);
            in.swiggy.android.foodcartcommons.services.c.Z(shapeableImageView, false);
            dlsIcon.setIcon((Icon) v0Var.b);
        } else {
            in.swiggy.android.foodcartcommons.services.c.Z(dlsIcon, false);
            in.swiggy.android.foodcartcommons.services.c.Z(shapeableImageView, true);
            Icon icon = (Icon) v0Var.b;
            float f2 = getResources().getDisplayMetrics().density;
            Float f3 = t0Var.f80155e;
            if (f3 != null) {
                float fFloatValue = f3.floatValue();
                com.google.android.material.shape.m mVarE = shapeableImageView.getShapeAppearanceModel().e();
                mVarE.c(fFloatValue * f2);
                shapeableImageView.setShapeAppearanceModel(mVarE.a());
            }
            Integer num = t0Var.f80153c;
            if (num != null) {
                int iIntValue = num.intValue();
                ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                } else {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = kotlin.math.c.b(iIntValue * f2);
                    shapeableImageView.setLayoutParams(layoutParams2);
                }
            }
            Integer num2 = t0Var.f80154d;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                ViewGroup.LayoutParams layoutParams3 = shapeableImageView.getLayoutParams();
                if (layoutParams3 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                } else {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.height = kotlin.math.c.b(iIntValue2 * f2);
                    shapeableImageView.setLayoutParams(layoutParams4);
                }
            }
            p(shapeableImageView, t0Var.b, t0Var.f80152a, new in.swiggy.android.widget.menu.filter.badge.compose.b(24, this, icon), new in.swiggy.android.widget.menu.filter.badge.compose.b(25, this, t0Var), new in.swiggy.android.widget.stackedDiscovery.utils.b(11));
        }
        in.swiggy.android.foodcartcommons.services.c.a0(hVar.y, u0Var.b);
    }

    @NotNull
    public final in.swiggy.dls.componentkit.databinding.h getBinding() {
        return this.f80185e;
    }

    public final in.swiggy.dls.componentkit.basecrouton.models.i getDataModel() {
        return this.f80182a;
    }

    @NotNull
    public final CustomRatingBar getRatingBar() {
        return this.f80186f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a A[PHI: r15
  0x006a: PHI (r15v3 android.graphics.drawable.Drawable) = (r15v0 android.graphics.drawable.Drawable), (r15v10 android.graphics.drawable.Drawable) binds: [B:17:0x004f, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    public final void l(i0 i0Var, String str, Drawable drawable) {
        Integer iconWidthPx;
        SpannableString spannableString;
        String strK;
        Integer numQ;
        int i2;
        int i3;
        Pair pair;
        NudgeVariant nudgeVariant = i0Var.f80048a;
        String str2 = i0Var.b;
        String str3 = i0Var.f80053g;
        if (nudgeVariant.getIconDirection() == null || (iconWidthPx = nudgeVariant.getIconWidthPx()) == null) {
            spannableString = new SpannableString(str);
        } else {
            int iIntValue = iconWidthPx.intValue();
            Integer iconHeightPx = nudgeVariant.getIconHeightPx();
            if (iconHeightPx != null) {
                int iIntValue2 = iconHeightPx.intValue();
                NudgeIconDirection iconDirection = nudgeVariant.getIconDirection();
                int[] iArr = g.f80216a;
                int i4 = iArr[iconDirection.ordinal()];
                if (i4 == 1) {
                    strK = w.k("   ", str);
                } else {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    strK = androidx.camera.camera2.internal.l.o(str, "   ");
                }
                SpannableString spannableString2 = new SpannableString(strK);
                if (drawable != null) {
                    numQ = q(str3);
                    if (numQ != null) {
                        drawable.mutate().setTint(numQ.intValue());
                    }
                    float f2 = getContext().getResources().getDisplayMetrics().density;
                    drawable.setBounds(0, 0, kotlin.math.c.b(iIntValue * f2), kotlin.math.c.b(iIntValue2 * f2));
                    if (Build.VERSION.SDK_INT >= 29) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    i3 = iArr[nudgeVariant.getIconDirection().ordinal()];
                    if (i3 != 1) {
                        pair = new Pair(0, 1);
                    } else {
                        if (i3 == 2) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        pair = new Pair(Integer.valueOf(strK.length() - 1), Integer.valueOf(strK.length()));
                    }
                    spannableString2.setSpan(new ImageSpan(drawable, i2), ((Number) pair.f87263a).intValue(), ((Number) pair.b).intValue(), nudgeVariant.getSpanFlag());
                } else {
                    Integer iconRes = nudgeVariant.getIconRes();
                    drawable = iconRes != null ? getContext().getDrawable(iconRes.intValue()) : null;
                    if (drawable != null) {
                        numQ = q(str3);
                        if (numQ != null) {
                            drawable.mutate().setTint(numQ.intValue());
                        }
                        float f3 = getContext().getResources().getDisplayMetrics().density;
                        drawable.setBounds(0, 0, kotlin.math.c.b(iIntValue * f3), kotlin.math.c.b(iIntValue2 * f3));
                        if (Build.VERSION.SDK_INT >= 29) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                        i3 = iArr[nudgeVariant.getIconDirection().ordinal()];
                        if (i3 != 1) {
                            pair = new Pair(0, 1);
                        } else {
                            if (i3 == 2) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            pair = new Pair(Integer.valueOf(strK.length() - 1), Integer.valueOf(strK.length()));
                        }
                        spannableString2.setSpan(new ImageSpan(drawable, i2), ((Number) pair.f87263a).intValue(), ((Number) pair.b).intValue(), nudgeVariant.getSpanFlag());
                    }
                }
                spannableString = spannableString2;
            } else {
                spannableString = new SpannableString(str);
            }
        }
        Integer numQ2 = q(i0Var.f80050d);
        Integer numQ3 = q(i0Var.f80051e);
        if (numQ2 != null || numQ3 != null) {
            String string = spannableString.toString();
            string.getClass();
            int iR = StringsKt.R(string, str2, 0, false, 6);
            if (iR >= 0 && numQ2 != null) {
                spannableString.setSpan(new ForegroundColorSpan(numQ2.intValue()), iR, str2.length() + iR, 33);
            }
            String str4 = i0Var.f80049c;
            if (str4 != null && numQ3 != null) {
                int iR2 = StringsKt.R(string, str4, iR >= 0 ? str2.length() + iR : 0, false, 4);
                if (iR2 >= 0) {
                    spannableString.setSpan(new ForegroundColorSpan(numQ3.intValue()), iR2, str4.length() + iR2, 33);
                }
            }
        }
        DlsTextView dlsTextView = this.f80185e.f80506k;
        dlsTextView.setText(spannableString);
        if (numQ2 == null && numQ3 == null) {
            dlsTextView.setTextColor(nudgeVariant.getTextColor());
        }
        TextStyleV2 textStyleV2 = i0Var.f80055i;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        dlsTextView.setBackgroundResource(nudgeVariant.getBackgroundRes());
        Integer numQ4 = q(i0Var.f80052f);
        if (numQ4 != null) {
            int iIntValue3 = numQ4.intValue();
            Drawable background = dlsTextView.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iIntValue3);
            }
        }
    }

    public final void m() {
        in.swiggy.android.widget.multisizemxn.item.e eVar = this.b;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (eVar != null) {
            hVar.f80498c.removeCallbacks(eVar);
        }
        this.b = null;
        hVar.f80500e.f();
    }

    public final void n() {
        h0 h0Var;
        h0 h0Var2;
        m();
        this.f80184d = null;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        FrameLayout frameLayout = hVar.f80498c;
        ConstraintLayout constraintLayout = hVar.f80507l;
        in.swiggy.android.foodcartcommons.services.c.Z(frameLayout, false);
        hVar.f80499d.setVisibility(8);
        hVar.f80500e.setVisibility(8);
        this.f80183c = false;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = this.f80182a;
        boolean z = ((iVar == null || (h0Var2 = iVar.f80043i) == null) ? null : h0Var2.f80033a) instanceof in.swiggy.dls.componentkit.basecrouton.models.e;
        boolean z2 = ((iVar == null || (h0Var = iVar.f80043i) == null) ? null : h0Var.f80033a) instanceof in.swiggy.dls.componentkit.basecrouton.models.g;
        if (z || z2) {
            setupLayout(iVar != null ? iVar.f80043i : null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_60dp);
        constraintLayout.setLayoutParams(eVar);
        constraintLayout.setMinimumHeight(0);
    }

    public final boolean o(in.swiggy.dls.componentkit.basecrouton.models.h hVar) {
        if (this.f80184d != hVar) {
            return false;
        }
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = this.f80182a;
        return (iVar != null ? iVar.f80047m : null) == hVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m();
        this.f80184d = null;
        this.f80183c = false;
        super.onDetachedFromWindow();
    }

    public final void setDataModel(in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        h0 h0Var;
        if (iVar == null) {
            return;
        }
        this.f80182a = iVar;
        setupTitleSubtitleVisibility(iVar);
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = this.f80182a;
        in.swiggy.dls.componentkit.databinding.h hVar = this.f80185e;
        if (iVar2 == null || (h0Var = iVar2.f80043i) == null || h0Var.b) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
            if (typedValue.data == Color.parseColor("#FDD06D")) {
                ConstraintLayout constraintLayout = hVar.f80507l;
                Context context = getContext();
                context.getClass();
                constraintLayout.setBackground(new d(context, "#434548", null));
            } else {
                ConstraintLayout constraintLayout2 = hVar.f80507l;
                Context context2 = getContext();
                context2.getClass();
                constraintLayout2.setBackground(new d(context2, "#787A8040", null));
            }
        } else {
            hVar.f80507l.setBackground(null);
        }
        setupLayout(iVar.f80043i);
        setupLeadingImage(iVar.f80037c);
        setupTitleFromConfig(iVar.f80036a);
        setupTitleTrailingIcon(iVar.f80044j);
        setupSubtitle(iVar.b);
        setupTrailingIcon(iVar.f80038d);
        setupButton(iVar.f80039e);
        setupNudge(iVar.f80040f);
        setupSpecialComponent(iVar.f80041g);
        setupBanner(iVar.f80047m);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        if (hVar.f80508m.getVisibility() != 0 && hVar.n.getVisibility() != 0 && hVar.v.getVisibility() != 0) {
            dimensionPixelSize = 0;
        }
        DlsTextView dlsTextView = hVar.q;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        if (eVar.getMarginStart() != dimensionPixelSize) {
            eVar.setMarginStart(dimensionPixelSize);
        }
        dlsTextView.setLayoutParams(eVar);
        DlsTextView dlsTextView2 = hVar.p;
        ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        if (eVar2.getMarginStart() != dimensionPixelSize) {
            eVar2.setMarginStart(dimensionPixelSize);
        }
        dlsTextView2.setLayoutParams(eVar2);
        in.swiggy.dls.componentkit.basecrouton.models.d dVar = iVar.f80042h;
        if (dVar != null) {
            setupClickHandlers(dVar);
        }
    }

    public /* synthetic */ CroutonView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
