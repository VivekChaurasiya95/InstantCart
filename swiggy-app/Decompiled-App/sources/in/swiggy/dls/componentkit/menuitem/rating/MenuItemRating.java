package in.swiggy.dls.componentkit.menuitem.rating;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.databinding.z0;
import in.swiggy.dls.componentkit.f;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/rating/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/rating/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/rating/e;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuItemRating extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f81126a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f81127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f81128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f81129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemRating(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MenuItemRating$binding$1.b);
        aVarO.getClass();
        z0 z0Var = (z0) aVarO;
        this.b = z0Var.f80831d;
        this.f81127c = z0Var.b;
        this.f81128d = z0Var.f80830c;
        this.f81129e = z0Var.f80832e;
    }

    public static GradientDrawable l(List list, GradientDrawable.Orientation orientation, float f2, boolean z) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() != 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics()));
            return gradientDrawable;
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList2);
        if (iArrD0.length < 2) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(0);
            gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics()));
            return gradientDrawable2;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, iArrD0);
        float fApplyDimension = TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics());
        if (z) {
            gradientDrawable3.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fApplyDimension, fApplyDimension});
            return gradientDrawable3;
        }
        gradientDrawable3.setCornerRadius(fApplyDimension);
        return gradientDrawable3;
    }

    public void setDataModel(e model) {
        Integer num;
        this.f81126a = model;
        ConstraintLayout constraintLayout = this.f81129e;
        int i2 = 8;
        if (model == null) {
            constraintLayout.setVisibility(8);
            return;
        }
        float f2 = model.f81141a;
        b bVar = model.f81146g;
        d dVar = model.f81150k;
        String str = model.f81142c;
        constraintLayout.setVisibility(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : 8);
        if (constraintLayout.getVisibility() == 0) {
            String str2 = model.f81152m ? String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)) : NumberFormat.getNumberInstance().format(Float.valueOf(f2));
            DlsTextView dlsTextView = this.f81127c;
            dlsTextView.setText(str2);
            DlsTextView dlsTextView2 = this.f81128d;
            dlsTextView2.setText(str);
            if (str != null && str.length() != 0) {
                i2 = 0;
            }
            dlsTextView2.setVisibility(i2);
            Integer num2 = model.f81147h;
            AppCompatImageView appCompatImageView = this.b;
            if (num2 != null) {
                appCompatImageView.setImageResource(num2.intValue());
                Context context = getContext();
                context.getClass();
                appCompatImageView.getDrawable().setTint(in.swiggy.android.foodcartcommons.services.c.h0(context, model.f81143d, 0));
            } else {
                int color = getContext().getColor(f2 >= 4.0f ? in.swiggy.dls.componentkit.d.dls_ck_dish_first_star_positive : in.swiggy.dls.componentkit.d.dls_ck_dish_first_star_teal);
                Drawable drawable = appCompatImageView.getDrawable();
                if (drawable != null && (drawable instanceof LayerDrawable)) {
                    ((LayerDrawable) drawable).getDrawable(0).setTint(color);
                } else if (drawable != null) {
                    drawable.setTint(color);
                }
            }
            TextStyleV2 textStyleV2 = model.f81148i;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            }
            TextStyleV2 textStyleV3 = model.f81149j;
            if (textStyleV3 != null) {
                dlsTextView2.setTextStyleV2(textStyleV3);
            }
            dlsTextView.setTextColor(model.f81144e);
            dlsTextView2.setTextColor(model.f81145f);
            if (dVar != null) {
                Integer num3 = dVar.f81137a;
                if (num3 != null) {
                    constraintLayout.getLayoutParams().height = getResources().getDimensionPixelSize(num3.intValue());
                }
                Integer num4 = dVar.b;
                if (num4 != null) {
                    int iIntValue = num4.intValue();
                    appCompatImageView.getLayoutParams().height = getResources().getDimensionPixelSize(iIntValue);
                    appCompatImageView.getLayoutParams().width = getResources().getDimensionPixelSize(iIntValue);
                }
                c cVar = dVar.f81139d;
                if (cVar != null) {
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    layoutParams.getClass();
                    androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar.setMarginStart(getResources().getDimensionPixelSize(cVar.f81134a));
                    eVar.setMarginEnd(getResources().getDimensionPixelSize(cVar.b));
                    ((ViewGroup.MarginLayoutParams) eVar).topMargin = getResources().getDimensionPixelSize(cVar.f81135c);
                    ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = getResources().getDimensionPixelSize(cVar.f81136d);
                }
                c cVar2 = dVar.f81140e;
                if (cVar2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
                    layoutParams2.getClass();
                    androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
                    eVar2.setMarginStart(getResources().getDimensionPixelSize(cVar2.f81134a));
                    eVar2.setMarginEnd(getResources().getDimensionPixelSize(cVar2.b));
                    ((ViewGroup.MarginLayoutParams) eVar2).topMargin = getResources().getDimensionPixelSize(cVar2.f81135c);
                    ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = getResources().getDimensionPixelSize(cVar2.f81136d);
                }
            }
            if (bVar != null) {
                List list = bVar.f81133a;
                if (!list.isEmpty()) {
                    try {
                        a aVar = model.f81151l;
                        String str3 = aVar != null ? aVar.f81131c : null;
                        constraintLayout.setBackground(l(list, bVar.b, getResources().getDimension((dVar == null || (num = dVar.f81138c) == null) ? in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp : num.intValue()) / getResources().getDisplayMetrics().density, !(str3 == null || str3.length() == 0)));
                        return;
                    } catch (Exception unused) {
                        constraintLayout.setBackground(getContext().getDrawable(f.dls_ck_preview_gradient_container));
                        return;
                    }
                }
            }
            constraintLayout.setBackground(getContext().getDrawable(f.dls_ck_preview_gradient_container));
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m382getDataModel() {
        return this.f81126a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MenuItemRating(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MenuItemRating(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MenuItemRating(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
