package in.swiggy.dls.im.componentkit.items.productRating;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.c;
import in.swiggy.dls.im.componentkit.databinding.j;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/productRating/IMProductRating;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/productRating/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/productRating/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/productRating/b;)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IMProductRating extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f83955a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f83956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f83957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f83959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f83960g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMProductRating(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, IMProductRating$binding$1.b);
        aVarO.getClass();
        j jVar = (j) aVarO;
        this.b = jVar;
        this.f83956c = new HashMap(2);
        this.f83957d = jVar.f83665d;
        this.f83958e = jVar.b;
        this.f83959f = jVar.f83664c;
        this.f83960g = jVar.f83666e;
    }

    public static GradientDrawable l(List list, GradientDrawable.Orientation orientation, float f2) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.Z((String) it.next(), 0)));
        }
        int[] iArrD0 = CollectionsKt.D0(arrayList);
        if (iArrD0.length >= 2) {
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArrD0);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics()));
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(0);
        gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, f2, Resources.getSystem().getDisplayMetrics()));
        return gradientDrawable2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    public void setDataModel(b model) {
        int dimensionPixelSize;
        this.f83955a = model;
        LinearLayout linearLayout = this.f83960g;
        int i2 = 8;
        if (model == null) {
            linearLayout.setVisibility(8);
            return;
        }
        float f2 = model.f83962a;
        Integer num = model.f83972l;
        Integer num2 = model.f83971k;
        String str = model.f83963c;
        linearLayout.setVisibility(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : 8);
        if (linearLayout.getVisibility() == 0) {
            String str2 = NumberFormat.getNumberInstance().format(Float.valueOf(f2));
            DlsTextView dlsTextView = this.f83958e;
            dlsTextView.setText(str2);
            DlsTextView dlsTextView2 = this.f83959f;
            dlsTextView2.setText(str);
            if (str != null && str.length() != 0) {
                i2 = 0;
            }
            dlsTextView2.setVisibility(i2);
            Integer num3 = model.f83968h;
            AppCompatImageView appCompatImageView = this.f83957d;
            if (num3 != null) {
                appCompatImageView.setImageResource(num3.intValue());
                Context context = getContext();
                context.getClass();
                appCompatImageView.getDrawable().setTint(in.swiggy.android.widget.grid.rxcards.view.di.b.p0(context, model.f83964d));
            } else {
                Context context2 = getContext();
                int i3 = in.swiggy.dls.im.componentkit.a.im_ck_color_transparent;
                if (3.0f <= f2 && f2 < 4.0f) {
                    i3 = in.swiggy.dls.im.componentkit.a.im_ck_first_star_teal;
                } else if (f2 >= 4.0f) {
                    i3 = in.swiggy.dls.im.componentkit.a.im_ck_first_star_positive;
                }
                int color = context2.getColor(i3);
                Drawable drawable = appCompatImageView.getDrawable();
                drawable.getClass();
                ((LayerDrawable) drawable).getDrawable(0).setTint(color);
            }
            TextStyleV2 textStyleV2 = model.f83969i;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            }
            TextStyleV2 textStyleV3 = model.f83970j;
            if (textStyleV3 != null) {
                dlsTextView2.setTextStyleV2(textStyleV3);
            }
            dlsTextView.setTextColor(model.f83965e);
            dlsTextView2.setTextColor(model.f83966f);
            boolean z = model.n;
            a aVar = model.f83967g;
            if (z) {
                if (aVar != null) {
                    List list = aVar.f83961a;
                    if (list.isEmpty()) {
                        linearLayout.setBackground(getContext().getDrawable(c.im_ck_preview_gradient_container));
                    } else {
                        try {
                            HashMap map = this.f83956c;
                            Object objL = map.get(list);
                            if (objL == null) {
                                objL = l(list, aVar.b, getResources().getDimension(model.f83973m) / getResources().getDisplayMetrics().density);
                                map.put(list, objL);
                            }
                            linearLayout.setBackground((GradientDrawable) objL);
                        } catch (Exception unused) {
                            linearLayout.setBackground(getContext().getDrawable(c.im_ck_preview_gradient_container));
                        }
                    }
                } else {
                    linearLayout.setBackground(getContext().getDrawable(c.im_ck_preview_gradient_container));
                }
            }
            j jVar = this.b;
            if (num2 != null && jVar.f83666e.getLayoutParams().height != (dimensionPixelSize = getResources().getDimensionPixelSize(num2.intValue()))) {
                LinearLayout linearLayout2 = jVar.f83666e;
                ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.height = dimensionPixelSize;
                    linearLayout2.setLayoutParams(layoutParams);
                }
            }
            if (num != null) {
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(num.intValue());
                AppCompatImageView appCompatImageView2 = jVar.f83665d;
                if (appCompatImageView2.getLayoutParams().height == dimensionPixelSize2 && appCompatImageView2.getLayoutParams().width == dimensionPixelSize2) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams2.height = dimensionPixelSize2;
                layoutParams2.width = dimensionPixelSize2;
                appCompatImageView2.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m482getDataModel() {
        return this.f83955a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMProductRating(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMProductRating(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ IMProductRating(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
