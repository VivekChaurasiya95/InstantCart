package in.swiggy.dls.componentkit.menuitem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/MenuHeaderRatingViewV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/z;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/z;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/z;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuHeaderRatingViewV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f80952a;
    public final in.swiggy.dls.componentkit.databinding.y b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRatingViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MenuHeaderRatingViewV2$binding$1.b);
        aVarO.getClass();
        this.b = (in.swiggy.dls.componentkit.databinding.y) aVarO;
    }

    public void setDataModel(@NotNull z model) {
        int color;
        model.getClass();
        this.f80952a = model;
        boolean z = model.f81176d;
        String str = model.f81177e;
        float f2 = model.f81174a;
        in.swiggy.dls.componentkit.databinding.y yVar = this.b;
        if (z) {
            if (f2 != -1.0f || str == null) {
                Context context = getContext();
                int i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
                if (3.0f <= f2 && f2 < 4.0f) {
                    i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
                } else if (f2 >= 4.0f) {
                    i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
                }
                color = context.getColor(i2);
            } else {
                color = getContext().getColor(StringsKt.K(str, "NEW", false) ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4 : in.swiggy.dls.componentkit.d.dls_ck_dish_rating_fallback_color);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(color);
            float dimensionPixelOffset = getResources().getDimensionPixelOffset(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset});
            setBackground(gradientDrawable);
        } else {
            AppCompatImageView appCompatImageView = yVar.f80804c;
            Context context2 = getContext();
            int i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
            if (3.0f <= f2 && f2 < 4.0f) {
                i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
            } else if (f2 >= 4.0f) {
                i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
            }
            appCompatImageView.setImageTintList(ColorStateList.valueOf(context2.getColor(i3)));
            MaterialTextView materialTextView = yVar.b;
            Context context3 = getContext();
            int i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
            if (3.0f <= f2 && f2 < 4.0f) {
                i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
            } else if (f2 >= 4.0f) {
                i4 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5;
            }
            materialTextView.setTextColor(context3.getColor(i4));
        }
        if (f2 != -1.0f || str == null) {
            yVar.b.setText(String.valueOf(f2));
        } else {
            yVar.b.setText(str);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public z m374getDataModel() {
        return this.f80952a;
    }

    public /* synthetic */ MenuHeaderRatingViewV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
