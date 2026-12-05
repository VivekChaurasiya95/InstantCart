package in.swiggy.dls.im.componentkit;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.n;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/dls/im/componentkit/SemiSmallAddButtonV2;", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SemiSmallAddButtonV2 extends AddItemButtonV2 {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SemiSmallAddButtonV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public final void n(w wVar) {
        n nVar;
        super.n(wVar);
        in.swiggy.android.dls.databinding.b binding = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
        ConstraintLayout constraintLayout = binding.b;
        ImageView imageView = binding.f44975d;
        ImageView imageView2 = binding.f44978g;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = getResources().getDimensionPixelSize(b.im_ck_dimen_52dp);
        ((ViewGroup.MarginLayoutParams) eVar).height = getResources().getDimensionPixelSize(b.im_ck_dimen_28dp);
        constraintLayout.setLayoutParams(eVar);
        TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        p(new in.swiggy.android.dls.addbutton.c(0, 0, 0, textStyleV2, TextStyle.BUTTON1, null));
        imageView2.setImageResource(in.swiggy.android.dls.i.ic_add_icon_green_medium);
        imageView.setImageResource(in.swiggy.android.dls.i.ic_sub_icon_green_medium);
        Context context = getContext();
        context.getClass();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.specialPositive));
        colorStateListValueOf.getClass();
        imageView2.setImageTintList(colorStateListValueOf);
        imageView.setImageTintList(colorStateListValueOf);
        in.swiggy.android.dls.addbutton.g gVarMo284getDataModel = mo284getDataModel();
        if (gVarMo284getDataModel != null && (nVar = gVarMo284getDataModel.p) != null) {
            if (!nVar.f43979a) {
                Context context2 = getContext();
                context2.getClass();
                imageView2.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.textColorDisabled)));
            } else if (getQuantity() >= nVar.b) {
                Context context3 = getContext();
                context3.getClass();
                imageView2.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.colorBackgroundDisabled)));
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_6);
        imageView2.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_6);
        imageView.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        getButtonTextSwitcher().setTextStyle(textStyleV2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemiSmallAddButtonV2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ SemiSmallAddButtonV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
