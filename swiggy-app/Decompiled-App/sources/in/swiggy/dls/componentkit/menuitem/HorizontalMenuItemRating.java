package in.swiggy.dls.componentkit.menuitem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/z;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/z;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/z;)V", "getCardContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "cardContainer", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalMenuItemRating extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f80944a;
    public final in.swiggy.dls.componentkit.databinding.b0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMenuItemRating(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalMenuItemRating$binding$1.b);
        aVarO.getClass();
        this.b = (in.swiggy.dls.componentkit.databinding.b0) aVarO;
    }

    private final ConstraintLayout getCardContainer() {
        return this.b.f80347e;
    }

    public void setDataModel(@NotNull z model) {
        int color;
        model.getClass();
        this.f80944a = model;
        boolean z = model.f81176d;
        String str = model.b;
        int i2 = model.f81179g;
        String str2 = model.f81177e;
        float f2 = model.f81174a;
        in.swiggy.dls.componentkit.databinding.b0 b0Var = this.b;
        if (z) {
            ConstraintLayout cardContainer = getCardContainer();
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            setPadding(getResources().getDimensionPixelOffset(in.swiggy.android.dls.h.spacing_x_small), getResources().getDimensionPixelOffset(in.swiggy.android.dls.h.spacing_xxx_small), getResources().getDimensionPixelOffset(in.swiggy.android.dls.h.spacing_x_small), getResources().getDimensionPixelOffset(in.swiggy.android.dls.h.spacing_xxx_small));
            cardContainer.setLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            if (f2 != -1.0f || str2 == null) {
                Context context = getContext();
                int i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
                if (3.0f <= f2 && f2 < 4.0f) {
                    i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
                } else if (f2 >= 4.0f) {
                    i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
                }
                color = context.getColor(i3);
            } else {
                color = getContext().getColor(StringsKt.K(str2, "NEW", false) ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4 : in.swiggy.dls.componentkit.d.dls_ck_dish_rating_fallback_color);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(color);
            float dimensionPixelOffset = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset});
            setBackground(gradientDrawable);
        } else {
            b0Var.f80346d.setImageTintList(ColorStateList.valueOf(getContext().getColor(i2)));
            b0Var.b.setTextColor(getContext().getColor(i2));
        }
        if (model.f81183k) {
            ConstraintLayout cardContainer2 = getCardContainer();
            ViewGroup.LayoutParams layoutParams2 = cardContainer2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                cardContainer2.setLayoutParams(layoutParams2);
            }
        } else {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.rating_v2_card_height);
            ConstraintLayout cardContainer3 = getCardContainer();
            ViewGroup.LayoutParams layoutParams3 = cardContainer3.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams3.width = -2;
                layoutParams3.height = dimensionPixelSize;
                cardContainer3.setLayoutParams(layoutParams3);
            }
        }
        if (f2 != -1.0f || str2 == null) {
            b0Var.b.setText(String.valueOf(f2));
        } else {
            b0Var.b.setText(str2);
        }
        DlsTextView dlsTextView = b0Var.f80345c;
        View view = b0Var.f80348f;
        MaterialTextView materialTextView = b0Var.b;
        dlsTextView.setTextStyleV2(model.f81181i);
        dlsTextView.setVisibility(str != null ? 0 : 8);
        dlsTextView.setText(str);
        dlsTextView.setTextColor(model.f81182j);
        ViewGroup.LayoutParams layoutParams4 = materialTextView.getLayoutParams();
        layoutParams4.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams.setMargins(getContext().getResources().getDimensionPixelSize(model.f81184l), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        if (model.f81180h != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(materialTextView, in.swiggy.android.dls.f.textAppearanceDiscountSubtext);
        } else if (model.f81178f == RatingInfoSize.Normal) {
            materialTextView.setTextAppearance(in.swiggy.android.dls.q.TextAppearance_Swiggy_Button4_Bold);
            view.setVisibility(0);
        } else {
            materialTextView.setTextAppearance(in.swiggy.android.dls.q.TextAppearance_Swiggy_Body3_Bold);
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public z m371getDataModel() {
        return this.f80944a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalMenuItemRating(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HorizontalMenuItemRating(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
