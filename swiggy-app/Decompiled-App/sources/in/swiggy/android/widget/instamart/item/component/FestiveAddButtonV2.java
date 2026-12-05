package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/FestiveAddButtonV2;", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lin/swiggy/android/dls/addbutton/g;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/addbutton/g;)V", "Lin/swiggy/android/widget/instamart/item/component/l;", "festiveModel", "setFestiveDataModel", "(Lin/swiggy/android/widget/instamart/item/component/l;)V", "getDataModel", "()Lin/swiggy/android/dls/addbutton/g;", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FestiveAddButtonV2 extends AddItemButtonV2 {
    public l H;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FestiveAddButtonV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public final void B(int i2) {
        super.B(i2);
        if (this.H != null) {
            D(i2);
        }
    }

    public final void D(int i2) {
        l lVar = this.H;
        if (lVar != null) {
            String str = lVar.f73976c;
            in.swiggy.android.dls.databinding.b binding = getBinding();
            int color = -1;
            if (i2 == 0) {
                String str2 = lVar.f73980g;
                int iZ = str2 != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str2, 0) : -1;
                binding.f44978g.setImageTintList(ColorStateList.valueOf(iZ));
                binding.f44975d.setImageTintList(ColorStateList.valueOf(iZ));
            } else {
                int iZ2 = str != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str, 0) : -16711936;
                binding.f44978g.setImageTintList(ColorStateList.valueOf(iZ2));
                binding.f44975d.setImageTintList(ColorStateList.valueOf(iZ2));
            }
            in.swiggy.android.dls.databinding.b binding2 = getBinding();
            ImageView imageView = binding2.f44978g;
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
            imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            ImageView imageView2 = binding2.f44975d;
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
            imageView2.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            View currentView = getButtonTextSwitcher().getCurrentView();
            TextView textView = currentView instanceof TextView ? (TextView) currentView : null;
            if (textView != null) {
                if (i2 == 0) {
                    textView.setTextColor(-1);
                } else {
                    textView.setTextColor(str != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str, 0) : -16711936);
                }
            }
            in.swiggy.android.dls.databinding.b binding3 = getBinding();
            binding3.f44978g.setImageResource(in.swiggy.android.dls.i.ic_add_icon_green);
            binding3.f44975d.setImageResource(in.swiggy.android.dls.i.ic_sub_icon_green);
            Float f2 = lVar.f73981h;
            l lVar2 = this.H;
            if (lVar2 != null) {
                GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
                String str3 = lVar2.b;
                gradientDrawableD.setStroke(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp), str3 != null ? in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str3, 0) : Color.parseColor("#660050FF"));
                gradientDrawableD.setCornerRadius(f2 != null ? f2.floatValue() * getResources().getDisplayMetrics().density : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small));
                if (i2 == 0) {
                    String str4 = lVar2.f73976c;
                    if (str4 != null) {
                        gradientDrawableD.setColor(in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str4, 0));
                    } else {
                        gradientDrawableD.setColor(0);
                    }
                } else {
                    String str5 = lVar2.f73980g;
                    if (str5 != null) {
                        try {
                            color = Color.parseColor(str5);
                        } catch (Exception unused) {
                        }
                    }
                    gradientDrawableD.setColor(color);
                }
                getBinding().b.setBackground(gradientDrawableD);
            }
        }
    }

    public final void E(in.swiggy.android.dls.addbutton.g gVar, String str, String str2, String str3, String str4, String str5, String str6, Float f2) {
        gVar.getClass();
        super.setDataModel(gVar);
        setFestiveDataModel(new l(gVar, str, str2, str3, str4, str5, str6, f2));
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    /* JADX INFO: renamed from: getDataModel */
    public in.swiggy.android.dls.addbutton.g mo284getDataModel() {
        in.swiggy.android.dls.addbutton.g gVar;
        l lVar = this.H;
        return (lVar == null || (gVar = lVar.f73975a) == null) ? super.mo284getDataModel() : gVar;
    }

    @Override // in.swiggy.android.dls.addbutton.AddItemButtonV2
    public void setDataModel(@NotNull in.swiggy.android.dls.addbutton.g model) {
        model.getClass();
        super.setDataModel(model);
        setFestiveDataModel(new l(model, null, null, null, null, null, null, null));
    }

    public final void setFestiveDataModel(@NotNull l festiveModel) {
        festiveModel.getClass();
        this.H = festiveModel;
        D(getQuantity());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestiveAddButtonV2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ FestiveAddButtonV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
