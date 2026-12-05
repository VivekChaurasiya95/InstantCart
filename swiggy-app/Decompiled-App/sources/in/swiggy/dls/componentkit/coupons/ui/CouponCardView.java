package in.swiggy.dls.componentkit.coupons.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.k;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import com.google.android.material.tabs.j;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.scratchCards.ui.n;
import in.swiggy.android.feature.scratchCards.ui.p;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.widget_instamart_item.databinding.z;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CouponCardView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f80305a;
    public in.swiggy.dls.componentkit.coupons.datamodels.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f80306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f80308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f80309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f80310g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponCardView(Context context, AttributeSet attributeSet) {
        View viewU;
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(i.dls_ck_coupon_card_view, this);
        int i2 = g.alternative_bg_iv;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i2);
        if (imageView != null) {
            i2 = g.alternative_cta_container;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i2);
            if (frameLayout != null) {
                i2 = g.alternative_cta_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsTextView != null) {
                    i2 = g.claim_now_btn;
                    NormalButton normalButton = (NormalButton) com.facebook.appevents.c.u(this, i2);
                    if (normalButton != null) {
                        i2 = g.copy_icon_iv;
                        ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(this, i2);
                        if (imageView2 != null) {
                            i2 = g.coupon_code_tv;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView2 != null) {
                                i2 = g.dashed_divider_view;
                                DlsCkDashedLineView dlsCkDashedLineView = (DlsCkDashedLineView) com.facebook.appevents.c.u(this, i2);
                                if (dlsCkDashedLineView != null) {
                                    i2 = g.fallback_coupon_iv;
                                    ImageView imageView3 = (ImageView) com.facebook.appevents.c.u(this, i2);
                                    if (imageView3 != null) {
                                        i2 = g.inner_container;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                        if (constraintLayout != null) {
                                            i2 = g.logo_iv;
                                            ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                                            if (shapeableImageView != null) {
                                                i2 = g.logo_text_tv;
                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                if (dlsTextView3 != null) {
                                                    i2 = g.main_container;
                                                    FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(this, i2);
                                                    if (frameLayout2 != null) {
                                                        i2 = g.offer_text_tv;
                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                        if (dlsTextView4 != null && (viewU = com.facebook.appevents.c.u(this, (i2 = g.shimmer_view))) != null) {
                                                            this.f80305a = new z(this, imageView, frameLayout, dlsTextView, normalButton, imageView2, dlsTextView2, dlsCkDashedLineView, imageView3, constraintLayout, shapeableImageView, dlsTextView3, frameLayout2, dlsTextView4, viewU);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public static void n(DlsTextView dlsTextView, String str) {
        if (str == null || StringsKt.T(str)) {
            androidx.work.impl.utils.a.f(dlsTextView, false);
        } else {
            dlsTextView.setText(str);
            androidx.work.impl.utils.a.q(dlsTextView, false);
        }
    }

    private final void setupBetterLuckCoupon(e eVar) {
        if (eVar != null) {
            z zVar = this.f80305a;
            ((FrameLayout) zVar.n).setPadding(0, 0, 0, 0);
            androidx.work.impl.utils.a.f((ConstraintLayout) zVar.f79271k, false);
            androidx.work.impl.utils.a.f((ImageView) zVar.f79265e, false);
            m(this.f80307d ? TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()) : TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics()), 0);
            ((FrameLayout) zVar.n).setClipToOutline(true);
            eVar.f45174c.a(eVar.b.b((int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height), (int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width), eVar.f45173a), (ImageView) zVar.f79270j, new a0(this, 11));
        }
    }

    @NotNull
    public final DlsTextView getCouponCodeTextView() {
        return this.f80305a.f79263c;
    }

    public final in.swiggy.dls.componentkit.coupons.datamodels.a getDataModel() {
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("model");
        throw null;
    }

    public final void l() {
        boolean z = this.f80307d;
        z zVar = this.f80305a;
        if (!z) {
            NormalButton normalButton = (NormalButton) zVar.f79267g;
            DlsCkDashedLineView dlsCkDashedLineView = (DlsCkDashedLineView) zVar.f79269i;
            DlsTextView dlsTextView = zVar.f79263c;
            DlsTextView dlsTextView2 = (DlsTextView) zVar.o;
            ImageView imageView = (ImageView) zVar.f79268h;
            ConstraintLayout constraintLayout = (ConstraintLayout) zVar.f79271k;
            androidx.work.impl.utils.a.q(normalButton, false);
            androidx.work.impl.utils.a.f((FrameLayout) zVar.f79266f, false);
            androidx.work.impl.utils.a.f((ImageView) zVar.f79265e, false);
            m(getResources().getDimension(h.corner_radius_x_large), getContext().getColor(in.swiggy.android.dls.g.chalk100));
            ((FrameLayout) zVar.n).setClipToOutline(false);
            ((DlsTextView) zVar.f79273m).setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
            dlsTextView2.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            dlsTextView2.setTextStyleV2(TextStyleV2.HEADER1_NEUTRAL_BOLD);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            imageView.setImageResource(f.dls_ck_copy_icon_larger);
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setTintList(null);
            }
            dlsCkDashedLineView.setLineColor(TextColor.DIVIDER_COLOR);
            androidx.work.impl.utils.a.q(dlsCkDashedLineView, false);
            constraintLayout.setBackground(null);
            int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_x_small);
            q qVar = new q();
            qVar.g(constraintLayout);
            qVar.k(dlsTextView.getId(), 0);
            qVar.n(dlsTextView.getId()).f9491e.W = 0;
            qVar.n(dlsTextView.getId()).f9491e.x = 0.5f;
            qVar.w(imageView.getId(), 6, dimensionPixelSize);
            qVar.k(imageView.getId(), -2);
            qVar.j(imageView.getId(), -2);
            qVar.b(constraintLayout);
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), getResources().getDimensionPixelSize(h.spacing_x_small));
            o oVar = this.f80309f;
            if (oVar != null) {
                ((ShapeableImageView) zVar.f79272l).setShapeAppearanceModel(oVar);
                return;
            }
            return;
        }
        NormalButton normalButton2 = (NormalButton) zVar.f79267g;
        ShapeableImageView shapeableImageView = (ShapeableImageView) zVar.f79272l;
        DlsTextView dlsTextView3 = zVar.f79263c;
        DlsTextView dlsTextView4 = (DlsTextView) zVar.o;
        FrameLayout frameLayout = (FrameLayout) zVar.n;
        FrameLayout frameLayout2 = (FrameLayout) zVar.f79266f;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) zVar.f79271k;
        ImageView imageView2 = (ImageView) zVar.f79268h;
        androidx.work.impl.utils.a.f(normalButton2, false);
        androidx.work.impl.utils.a.q(frameLayout2, false);
        DlsTextView dlsTextView5 = zVar.b;
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        dlsTextView5.setText(aVar.f80299h);
        m(TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics()), 0);
        frameLayout.setClipToOutline(true);
        DlsTextView dlsTextView6 = (DlsTextView) zVar.f79273m;
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
        dlsTextView6.setTextColor(textColor);
        dlsTextView4.setTextStyleV2(TextStyleV2.HEADER1_NEUTRAL_BLACK);
        dlsTextView4.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
        dlsTextView3.setTextColor(textColor);
        imageView2.setImageResource(f.dls_ck_copy_icon);
        Drawable drawable2 = imageView2.getDrawable();
        if (drawable2 != null) {
            drawable2.setTint(getContext().getColor(in.swiggy.android.dls.g.chalkAlpha60));
        }
        androidx.work.impl.utils.a.f((DlsCkDashedLineView) zVar.f79269i, false);
        frameLayout.setForeground(new in.swiggy.dls.componentkit.view.a(Color.parseColor("#0FFFFFFF"), Color.parseColor("#4EFFFFFF"), 270, TypedValue.applyDimension(1, 1.25f, getResources().getDisplayMetrics()), TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics())));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 4.0f, displayMetrics);
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, displayMetrics);
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 17.0f, displayMetrics);
        q qVar2 = new q();
        qVar2.g(constraintLayout2);
        qVar2.k(dlsTextView3.getId(), -2);
        qVar2.n(dlsTextView3.getId()).f9491e.W = 2;
        qVar2.n(dlsTextView3.getId()).f9491e.x = 0.5f;
        qVar2.w(imageView2.getId(), 6, iApplyDimension);
        qVar2.k(imageView2.getId(), iApplyDimension2);
        qVar2.j(imageView2.getId(), iApplyDimension3);
        qVar2.b(constraintLayout2);
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), getResources().getDimensionPixelSize(h.spacing_small));
        if (this.f80309f == null) {
            this.f80309f = shapeableImageView.getShapeAppearanceModel();
        }
        l lVar = new l();
        l lVar2 = new l();
        l lVar3 = new l();
        l lVar4 = new l();
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        k kVar = new k(0.5f);
        o oVar2 = new o();
        oVar2.f22339a = lVar;
        oVar2.b = lVar2;
        oVar2.f22340c = lVar3;
        oVar2.f22341d = lVar4;
        oVar2.f22342e = kVar;
        oVar2.f22343f = kVar;
        oVar2.f22344g = kVar;
        oVar2.f22345h = kVar;
        oVar2.f22346i = eVar;
        oVar2.f22347j = eVar2;
        oVar2.f22348k = eVar3;
        oVar2.f22349l = eVar4;
        shapeableImageView.setShapeAppearanceModel(oVar2);
        ObjectAnimator objectAnimator = this.f80308e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f80308e = null;
        View view = zVar.p;
        if (!frameLayout2.isLaidOut() || frameLayout2.isLayoutRequested()) {
            frameLayout2.addOnLayoutChangeListener(new j(6, (Object) view, (Object) this));
            return;
        }
        if (view.isAttachedToWindow()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -view.getWidth(), frameLayout2.getWidth());
            objectAnimatorOfFloat.setDuration(787L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.741f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.275f, 1.0f));
            objectAnimatorOfFloat.addListener(new com.google.android.material.transformation.c(view));
            objectAnimatorOfFloat.start();
            this.f80308e = objectAnimatorOfFloat;
        }
    }

    public final void m(float f2, int i2) {
        FrameLayout frameLayout = (FrameLayout) this.f80305a.n;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setColor(i2);
        frameLayout.setBackground(gradientDrawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f80306c = null;
        this.f80310g = null;
        ObjectAnimator objectAnimator = this.f80308e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f80308e = null;
    }

    public final void setAlternativeMode(boolean z) {
        this.f80307d = z;
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = this.b;
        if (aVar == null) {
            e eVar = this.f80310g;
            if (eVar != null) {
                setupBetterLuckCoupon(eVar);
                return;
            }
            return;
        }
        if (aVar.f80296e) {
            l();
        } else if (aVar.f80295d) {
            setupBetterLuckCoupon(aVar.f80303l);
        }
    }

    public final void setBackgroundImage(e eVar) {
        if (eVar == null) {
            return;
        }
        z zVar = this.f80305a;
        androidx.work.impl.utils.a.q((ImageView) zVar.f79265e, false);
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        String str = eVar.f45173a;
        eVar.f45174c.a(hVar.b((int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height), (int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width), str), (ImageView) zVar.f79265e, new in.swiggy.android.mxn.feature.floatingwidget.view.a(27));
    }

    public final void setClaimNowBtnTheme(@NotNull ThemeType themeType) {
        themeType.getClass();
        ((NormalButton) this.f80305a.f79267g).f(themeType);
    }

    public final void setDataModel(in.swiggy.dls.componentkit.coupons.datamodels.a aVar) {
        if (aVar != null) {
            this.b = aVar;
            if (!aVar.f80296e) {
                if (aVar.f80295d) {
                    setupBetterLuckCoupon(aVar.f80303l);
                    return;
                }
                return;
            }
            e eVar = aVar.f80300i;
            z zVar = this.f80305a;
            ShapeableImageView shapeableImageView = (ShapeableImageView) zVar.f79272l;
            shapeableImageView.setContentDescription(aVar.f80301j);
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            String str = eVar.f45173a;
            eVar.f45174c.a(hVar.b(shapeableImageView.getHeight(), shapeableImageView.getWidth(), str), shapeableImageView, new in.swiggy.android.mxn_common.helpers.b(27));
            in.swiggy.dls.componentkit.coupons.datamodels.a aVar2 = this.b;
            if (aVar2 == null) {
                Intrinsics.l("model");
                throw null;
            }
            n((DlsTextView) zVar.f79273m, aVar2.f80301j);
            in.swiggy.dls.componentkit.coupons.datamodels.a aVar3 = this.b;
            if (aVar3 == null) {
                Intrinsics.l("model");
                throw null;
            }
            n((DlsTextView) zVar.o, aVar3.b);
            in.swiggy.dls.componentkit.coupons.datamodels.a aVar4 = this.b;
            if (aVar4 == null) {
                Intrinsics.l("model");
                throw null;
            }
            n(zVar.f79263c, aVar4.f80297f);
            NormalButton normalButton = (NormalButton) zVar.f79267g;
            in.swiggy.dls.componentkit.coupons.datamodels.a aVar5 = this.b;
            if (aVar5 == null) {
                Intrinsics.l("model");
                throw null;
            }
            normalButton.setText(aVar5.f80299h);
            normalButton.setButtonType(ButtonType.Secondary);
            final int i2 = 1;
            normalButton.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.coupons.ui.a
                public final /* synthetic */ CouponCardView b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    CouponCardView couponCardView = this.b;
                    switch (i3) {
                        case 0:
                            b bVar = couponCardView.f80306c;
                            if (bVar != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar6 = couponCardView.b;
                                if (aVar6 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                String str2 = aVar6.f80297f;
                                str2.getClass();
                                p pVar = ((n) bVar).f50121a;
                                pVar.W3("click-scratch-card-item-copy", pVar.S3(), (MapBuilder) pVar.T3());
                                pVar.V.setValue(new in.swiggy.android.feature.scratchCards.ui.c(str2));
                                return;
                            }
                            return;
                        case 1:
                            b bVar2 = couponCardView.f80306c;
                            if (bVar2 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar7 = couponCardView.b;
                                if (aVar7 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar2).a(aVar7.f80298g, aVar7.f80297f);
                                return;
                            }
                            return;
                        default:
                            b bVar3 = couponCardView.f80306c;
                            if (bVar3 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar8 = couponCardView.b;
                                if (aVar8 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar3).a(aVar8.f80298g, aVar8.f80297f);
                                return;
                            }
                            return;
                    }
                }
            });
            final int i3 = 2;
            ((FrameLayout) zVar.f79266f).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.coupons.ui.a
                public final /* synthetic */ CouponCardView b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    CouponCardView couponCardView = this.b;
                    switch (i4) {
                        case 0:
                            b bVar = couponCardView.f80306c;
                            if (bVar != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar6 = couponCardView.b;
                                if (aVar6 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                String str2 = aVar6.f80297f;
                                str2.getClass();
                                p pVar = ((n) bVar).f50121a;
                                pVar.W3("click-scratch-card-item-copy", pVar.S3(), (MapBuilder) pVar.T3());
                                pVar.V.setValue(new in.swiggy.android.feature.scratchCards.ui.c(str2));
                                return;
                            }
                            return;
                        case 1:
                            b bVar2 = couponCardView.f80306c;
                            if (bVar2 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar7 = couponCardView.b;
                                if (aVar7 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar2).a(aVar7.f80298g, aVar7.f80297f);
                                return;
                            }
                            return;
                        default:
                            b bVar3 = couponCardView.f80306c;
                            if (bVar3 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar8 = couponCardView.b;
                                if (aVar8 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar3).a(aVar8.f80298g, aVar8.f80297f);
                                return;
                            }
                            return;
                    }
                }
            });
            final int i4 = 0;
            ((ImageView) zVar.f79268h).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.coupons.ui.a
                public final /* synthetic */ CouponCardView b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i5 = i4;
                    CouponCardView couponCardView = this.b;
                    switch (i5) {
                        case 0:
                            b bVar = couponCardView.f80306c;
                            if (bVar != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar6 = couponCardView.b;
                                if (aVar6 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                String str2 = aVar6.f80297f;
                                str2.getClass();
                                p pVar = ((n) bVar).f50121a;
                                pVar.W3("click-scratch-card-item-copy", pVar.S3(), (MapBuilder) pVar.T3());
                                pVar.V.setValue(new in.swiggy.android.feature.scratchCards.ui.c(str2));
                                return;
                            }
                            return;
                        case 1:
                            b bVar2 = couponCardView.f80306c;
                            if (bVar2 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar7 = couponCardView.b;
                                if (aVar7 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar2).a(aVar7.f80298g, aVar7.f80297f);
                                return;
                            }
                            return;
                        default:
                            b bVar3 = couponCardView.f80306c;
                            if (bVar3 != null) {
                                in.swiggy.dls.componentkit.coupons.datamodels.a aVar8 = couponCardView.b;
                                if (aVar8 == null) {
                                    Intrinsics.l("model");
                                    throw null;
                                }
                                ((n) bVar3).a(aVar8.f80298g, aVar8.f80297f);
                                return;
                            }
                            return;
                    }
                }
            });
            int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_small);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(h.spacing_x_small);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(h.spacing_x_large);
            ((FrameLayout) zVar.n).setPadding(0, 0, 0, 0);
            ConstraintLayout constraintLayout = (ConstraintLayout) zVar.f79271k;
            constraintLayout.setPadding(dimensionPixelSize, dimensionPixelSize3, dimensionPixelSize, dimensionPixelSize2);
            androidx.work.impl.utils.a.q(constraintLayout, false);
            androidx.work.impl.utils.a.f((ImageView) zVar.f79270j, false);
            ((DlsCkDashedLineView) zVar.f79269i).setLineColor(TextColor.DIVIDER_COLOR);
            l();
        }
    }

    public final void setFallbackCouponImage(e eVar) {
        if (getDataModel() == null) {
            this.f80310g = eVar;
            setupBetterLuckCoupon(eVar);
        }
    }

    public final void setListener(b bVar) {
        if (this.b != null) {
            this.f80306c = bVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CouponCardView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CouponCardView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
