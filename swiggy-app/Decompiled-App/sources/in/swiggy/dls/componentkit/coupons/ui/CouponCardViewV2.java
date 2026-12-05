package in.swiggy.dls.componentkit.coupons.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.scratchCards.ui.n;
import in.swiggy.android.feature.scratchCards.ui.p;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.dls.componentkit.d;
import in.swiggy.dls.componentkit.databinding.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CouponCardViewV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f80311a;
    public in.swiggy.dls.componentkit.coupons.datamodels.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f80312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f80314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f80315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponCardViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(i.dls_ck_coupon_card_view_v2, this);
        int i2 = in.swiggy.dls.componentkit.g.background_iv;
        ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
        if (shapeableImageView != null) {
            i2 = in.swiggy.dls.componentkit.g.claim_cta;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.dls.componentkit.g.claim_cta_container;
                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                if (linearLayout != null) {
                    i2 = in.swiggy.dls.componentkit.g.claim_cta_icon;
                    ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i2);
                    if (imageView != null) {
                        i2 = in.swiggy.dls.componentkit.g.copy_icon_iv;
                        ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(this, i2);
                        if (imageView2 != null) {
                            i2 = in.swiggy.dls.componentkit.g.coupon_code_container;
                            LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i2);
                            if (linearLayout2 != null) {
                                i2 = in.swiggy.dls.componentkit.g.coupon_code_tv;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.divider_view;
                                    DlsCkDashedLineView dlsCkDashedLineView = (DlsCkDashedLineView) com.facebook.appevents.c.u(this, i2);
                                    if (dlsCkDashedLineView != null) {
                                        i2 = in.swiggy.dls.componentkit.g.error_icon;
                                        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(this, i2);
                                        if (dlsIcon != null) {
                                            i2 = in.swiggy.dls.componentkit.g.error_state_container;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                            if (constraintLayout != null) {
                                                i2 = in.swiggy.dls.componentkit.g.error_text_tv;
                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                if (dlsTextView3 != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.fallback_coupon_iv;
                                                    ShapeableImageView shapeableImageView2 = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                                                    if (shapeableImageView2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.inner_container;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                        if (constraintLayout2 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.logo_iv;
                                                            ShapeableImageView shapeableImageView3 = (ShapeableImageView) com.facebook.appevents.c.u(this, i2);
                                                            if (shapeableImageView3 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.logo_text_tv;
                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                if (dlsTextView4 != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.main_container;
                                                                    if (((FrameLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.offer_text_tv;
                                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                        if (dlsTextView5 != null) {
                                                                            this.f80311a = new g(this, shapeableImageView, dlsTextView, linearLayout, imageView, imageView2, linearLayout2, dlsTextView2, dlsCkDashedLineView, dlsIcon, constraintLayout, dlsTextView3, shapeableImageView2, constraintLayout2, shapeableImageView3, dlsTextView4, dlsTextView5);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public static void o(DlsTextView dlsTextView, String str) {
        if (str == null || StringsKt.T(str)) {
            androidx.work.impl.utils.a.f(dlsTextView, false);
        } else {
            dlsTextView.setText(str);
            androidx.work.impl.utils.a.q(dlsTextView, false);
        }
    }

    @NotNull
    public final DlsTextView getCouponCodeTextView() {
        return this.f80311a.f80479d;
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
        boolean z = this.f80313d;
        g gVar = this.f80311a;
        if (!z) {
            gVar.f80482g.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            DlsTextView dlsTextView = gVar.f80485j;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            dlsTextView.setTextColor(textColor);
            gVar.f80479d.setTextColor(TextColor.TEXT_COLOR_DISABLED);
            Drawable drawable = ((ImageView) gVar.p).getDrawable();
            if (drawable != null) {
                drawable.setTint(getContext().getColor(in.swiggy.android.dls.g.slateAlpha30));
            }
            ((DlsCkDashedLineView) gVar.q).setLineColor(d.dls_ck_coupon_divider_color);
            gVar.f80478c.setTextColor(textColor);
            Drawable drawable2 = ((ImageView) gVar.o).getDrawable();
            if (drawable2 != null) {
                drawable2.setTint(getContext().getColor(in.swiggy.android.dls.g.orange1));
            }
            gVar.f80481f.setTextColor(textColor);
            ((DlsIcon) gVar.r).setIconTint(IconColor.TEXT_COLOR_HIGH_EMPHASIS);
            return;
        }
        gVar.f80483h.setBackground(new in.swiggy.dls.componentkit.view.a(Color.parseColor("#0FFFFFFF"), Color.parseColor("#4EFFFFFF"), 270, TypedValue.applyDimension(1, 1.25f, getResources().getDisplayMetrics()), getResources().getDimension(h.corner_radius_small)));
        DlsTextView dlsTextView2 = gVar.f80482g;
        TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
        dlsTextView2.setTextColor(textColor2);
        DlsTextView dlsTextView3 = gVar.f80485j;
        TextColor textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        dlsTextView3.setTextColor(textColor3);
        gVar.f80479d.setTextColor(textColor2);
        Drawable drawable3 = ((ImageView) gVar.p).getDrawable();
        if (drawable3 != null) {
            drawable3.setTint(getContext().getColor(in.swiggy.android.dls.g.chalkAlpha45));
        }
        ((DlsCkDashedLineView) gVar.q).setLineColor(d.dls_ck_coupon_divider_color_dark);
        gVar.f80478c.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
        Drawable drawable4 = ((ImageView) gVar.o).getDrawable();
        if (drawable4 != null) {
            drawable4.setTint(getContext().getColor(in.swiggy.android.dls.g.chalkAlpha75));
        }
        gVar.f80481f.setTextColor(textColor3);
        ((DlsIcon) gVar.r).setIconTint(IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
    }

    public final void m() {
        CharSequence charSequence = this.f80314e;
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        Drawable drawable = this.f80315f;
        if (drawable == null) {
            if (getDataModel() != null) {
                n();
            }
        } else {
            g gVar = this.f80311a;
            ShapeableImageView shapeableImageView = (ShapeableImageView) gVar.n;
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) gVar.n;
            shapeableImageView.setImageDrawable(drawable);
            shapeableImageView2.setContentDescription(string);
            androidx.work.impl.utils.a.q(shapeableImageView2, false);
        }
    }

    public final void n() {
        in.swiggy.dls.componentkit.coupons.datamodels.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        e eVar = aVar.f80300i;
        g gVar = this.f80311a;
        ShapeableImageView shapeableImageView = (ShapeableImageView) gVar.n;
        if (aVar == null) {
            Intrinsics.l("model");
            throw null;
        }
        shapeableImageView.setContentDescription(aVar.f80301j);
        ((ShapeableImageView) gVar.n).setForeground(new in.swiggy.dls.componentkit.view.a(Color.parseColor("#59FFFFFF"), Color.parseColor("#00FFFFFF"), 50, TypedValue.applyDimension(1, 1.25f, getResources().getDisplayMetrics()), getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_50dp)));
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_44dp);
        eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), shapeableImageView, new f(28));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f80312c = null;
    }

    public final void p() {
        in.swiggy.dls.componentkit.coupons.datamodels.a dataModel = getDataModel();
        g gVar = this.f80311a;
        if (dataModel == null) {
            androidx.work.impl.utils.a.q((ShapeableImageView) gVar.n, false);
            androidx.work.impl.utils.a.f(gVar.f80482g, false);
            androidx.work.impl.utils.a.f(gVar.f80485j, false);
            androidx.work.impl.utils.a.f(gVar.f80484i, false);
            androidx.work.impl.utils.a.f((DlsCkDashedLineView) gVar.q, false);
            androidx.work.impl.utils.a.f(gVar.f80480e, false);
            return;
        }
        androidx.work.impl.utils.a.q((ShapeableImageView) gVar.n, false);
        androidx.work.impl.utils.a.q(gVar.f80482g, false);
        androidx.work.impl.utils.a.q(gVar.f80485j, false);
        androidx.work.impl.utils.a.q(gVar.f80484i, false);
        androidx.work.impl.utils.a.q((DlsCkDashedLineView) gVar.q, false);
        androidx.work.impl.utils.a.q(gVar.f80480e, false);
        androidx.work.impl.utils.a.f(gVar.b, false);
    }

    public final void setBackgroundImage(e eVar) {
        if (eVar != null) {
            in.swiggy.android.dls.imageloading.h hVar = eVar.b;
            String str = eVar.f45173a;
            eVar.f45174c.a(hVar.b((int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_height_v2), (int) getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_scratch_card_width_v2), str), (ShapeableImageView) this.f80311a.f80487l, new in.swiggy.android.dochatbot.databinding.b(this, 26));
        }
    }

    public final void setDataModel(in.swiggy.dls.componentkit.coupons.datamodels.a aVar) {
        final int i2 = 0;
        g gVar = this.f80311a;
        if (aVar != null) {
            this.b = aVar;
            if (aVar.f80296e) {
                p();
                n();
                in.swiggy.dls.componentkit.coupons.datamodels.a aVar2 = this.b;
                if (aVar2 == null) {
                    Intrinsics.l("model");
                    throw null;
                }
                o(gVar.f80482g, aVar2.f80301j);
                in.swiggy.dls.componentkit.coupons.datamodels.a aVar3 = this.b;
                if (aVar3 == null) {
                    Intrinsics.l("model");
                    throw null;
                }
                o(gVar.f80485j, aVar3.b);
                in.swiggy.dls.componentkit.coupons.datamodels.a aVar4 = this.b;
                if (aVar4 == null) {
                    Intrinsics.l("model");
                    throw null;
                }
                o(gVar.f80479d, aVar4.f80297f);
                DlsTextView dlsTextView = gVar.f80478c;
                in.swiggy.dls.componentkit.coupons.datamodels.a aVar5 = this.b;
                if (aVar5 == null) {
                    Intrinsics.l("model");
                    throw null;
                }
                dlsTextView.setText(aVar5.f80299h);
                gVar.f80480e.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.coupons.ui.c
                    public final /* synthetic */ CouponCardViewV2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        CouponCardViewV2 couponCardViewV2 = this.b;
                        switch (i3) {
                            case 0:
                                b bVar = couponCardViewV2.f80312c;
                                if (bVar != null) {
                                    in.swiggy.dls.componentkit.coupons.datamodels.a aVar6 = couponCardViewV2.b;
                                    if (aVar6 == null) {
                                        Intrinsics.l("model");
                                        throw null;
                                    }
                                    ((n) bVar).a(aVar6.f80298g, aVar6.f80297f);
                                    return;
                                }
                                return;
                            default:
                                b bVar2 = couponCardViewV2.f80312c;
                                if (bVar2 != null) {
                                    in.swiggy.dls.componentkit.coupons.datamodels.a aVar7 = couponCardViewV2.b;
                                    if (aVar7 == null) {
                                        Intrinsics.l("model");
                                        throw null;
                                    }
                                    String str = aVar7.f80297f;
                                    str.getClass();
                                    p pVar = ((n) bVar2).f50121a;
                                    pVar.W3("click-scratch-card-item-copy", pVar.S3(), (MapBuilder) pVar.T3());
                                    pVar.V.setValue(new in.swiggy.android.feature.scratchCards.ui.c(str));
                                    return;
                                }
                                return;
                        }
                    }
                });
                final int i3 = 1;
                gVar.f80484i.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.coupons.ui.c
                    public final /* synthetic */ CouponCardViewV2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i3;
                        CouponCardViewV2 couponCardViewV2 = this.b;
                        switch (i4) {
                            case 0:
                                b bVar = couponCardViewV2.f80312c;
                                if (bVar != null) {
                                    in.swiggy.dls.componentkit.coupons.datamodels.a aVar6 = couponCardViewV2.b;
                                    if (aVar6 == null) {
                                        Intrinsics.l("model");
                                        throw null;
                                    }
                                    ((n) bVar).a(aVar6.f80298g, aVar6.f80297f);
                                    return;
                                }
                                return;
                            default:
                                b bVar2 = couponCardViewV2.f80312c;
                                if (bVar2 != null) {
                                    in.swiggy.dls.componentkit.coupons.datamodels.a aVar7 = couponCardViewV2.b;
                                    if (aVar7 == null) {
                                        Intrinsics.l("model");
                                        throw null;
                                    }
                                    String str = aVar7.f80297f;
                                    str.getClass();
                                    p pVar = ((n) bVar2).f50121a;
                                    pVar.W3("click-scratch-card-item-copy", pVar.S3(), (MapBuilder) pVar.T3());
                                    pVar.V.setValue(new in.swiggy.android.feature.scratchCards.ui.c(str));
                                    return;
                                }
                                return;
                        }
                    }
                });
                androidx.work.impl.utils.a.q(gVar.f80483h, false);
                androidx.work.impl.utils.a.f((ShapeableImageView) gVar.f80488m, false);
                androidx.work.impl.utils.a.f(gVar.b, false);
                l();
            }
        }
        if (aVar == null) {
            androidx.work.impl.utils.a.f((ShapeableImageView) gVar.f80488m, false);
            androidx.work.impl.utils.a.q(gVar.f80483h, false);
            p();
            m();
            gVar.f80481f.setText(getContext().getString(l.dls_ck_scratch_card_offer_not_found));
            androidx.work.impl.utils.a.q(gVar.b, false);
            l();
        }
    }

    public final void setHeaderLogoDrawable(Drawable drawable) {
        this.f80315f = drawable;
        if (getDataModel() == null) {
            m();
        }
    }

    public final void setHeaderTitle(CharSequence charSequence) {
        this.f80314e = charSequence;
        if (getDataModel() == null) {
            m();
        }
    }

    public final void setInvertedColors(boolean z) {
        this.f80313d = z;
        l();
    }

    public final void setListener(b bVar) {
        if (this.b != null) {
            this.f80312c = bVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CouponCardViewV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CouponCardViewV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
