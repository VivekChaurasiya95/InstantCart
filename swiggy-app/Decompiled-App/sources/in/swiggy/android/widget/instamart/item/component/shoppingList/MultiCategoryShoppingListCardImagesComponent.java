package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.dls.im.componentkit.databinding.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/shoppingList/MultiCategoryShoppingListCardImagesComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "", "Lin/swiggy/android/widget/instamart/item/component/shoppingList/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Ljava/util/List;", "model", "", "setDataModel", "(Ljava/util/List;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCategoryShoppingListCardImagesComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f74053a;
    public List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCategoryShoppingListCardImagesComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, MultiCategoryShoppingListCardImagesComponent$binding$1.b);
        aVarO.getClass();
        this.f74053a = (m) aVarO;
    }

    public final Integer l(Dimension dimension) {
        if (f.f74078a[dimension.getType().ordinal()] == 1) {
            return Integer.valueOf((int) (dimension.getValue() * getResources().getDisplayMetrics().density));
        }
        return null;
    }

    public void setDataModel(@NotNull List<d> model) {
        Integer numL;
        Integer numL2;
        model.getClass();
        this.b = model;
        m mVar = this.f74053a;
        MaterialCardView materialCardView = mVar.f83676c;
        ShapeableImageView shapeableImageView = mVar.f83680g;
        ShapeableImageView shapeableImageView2 = mVar.b;
        ShapeableImageView shapeableImageView3 = mVar.f83679f;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView, 8, false);
        MaterialCardView materialCardView2 = mVar.f83677d;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView2, 8, false);
        MaterialCardView materialCardView3 = mVar.f83678e;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView3, 8, false);
        materialCardView2.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        MaterialCardView materialCardView4 = mVar.f83676c;
        materialCardView4.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        materialCardView3.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (model.isEmpty()) {
            return;
        }
        int size = CollectionsKt.w0(model, 3).size();
        int i2 = 2;
        boolean z = true;
        List listJ = size != 1 ? size != 2 ? a0.j(new Pair(materialCardView2, shapeableImageView3), new Pair(materialCardView4, shapeableImageView2), new Pair(materialCardView3, shapeableImageView)) : a0.j(new Pair(materialCardView2, shapeableImageView3), new Pair(materialCardView3, shapeableImageView)) : z.c(new Pair(materialCardView4, shapeableImageView2));
        int i3 = 0;
        for (Object obj : listJ) {
            int i4 = i3 + 1;
            Integer numValueOf = null;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            Pair pair = (Pair) obj;
            Object obj2 = pair.f87263a;
            obj2.getClass();
            MaterialCardView materialCardView5 = (MaterialCardView) obj2;
            Object obj3 = pair.b;
            obj3.getClass();
            ShapeableImageView shapeableImageView4 = (ShapeableImageView) obj3;
            boolean z2 = (size < i2 || i3 != 0) ? false : z;
            boolean z3 = (size < i2 || i3 != size + (-1)) ? false : z;
            d dVar = model.get(i3);
            try {
                String str = dVar.f74075e;
                if (str != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        numValueOf = Integer.valueOf(Color.parseColor(str));
                    }
                }
            } catch (Exception unused) {
            }
            int iB = -1;
            int color = numValueOf == null ? getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_shopping_list_image_bg_color) : -1;
            boolean z4 = dVar.f74074d;
            ItemStyle itemStyle = dVar.b;
            if (z4) {
                iB = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_shopping_list_image_border_color);
            } else if (numValueOf != null) {
                iB = androidx.core.graphics.b.b(0.06f, numValueOf.intValue(), 0);
            }
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(materialCardView5, 0, false);
            shapeableImageView4.setBackgroundColor(color);
            materialCardView5.setStrokeColor(iB);
            ViewGroup.LayoutParams layoutParams = materialCardView5.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            int iIntValue = (int) (51.0f * getResources().getDisplayMetrics().density);
            int iIntValue2 = (itemStyle == null || (numL2 = l(itemStyle.getWidth())) == null) ? iIntValue : numL2.intValue();
            if (itemStyle != null && (numL = l(itemStyle.getHeight())) != null) {
                iIntValue = numL.intValue();
            }
            layoutParams.width = iIntValue2;
            layoutParams.height = iIntValue;
            materialCardView5.setLayoutParams(layoutParams);
            int i5 = materialCardView5.getLayoutParams().width;
            int i6 = dVar.f74073c;
            float f2 = (i5 * i6) / 100;
            if (!z2 || i6 <= 0) {
                f2 = (!z3 || i6 <= 0) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : -f2;
            }
            materialCardView5.setTranslationX(f2);
            in.swiggy.android.dls.imageloading.e eVar = dVar.f74072a;
            eVar.f45174c.a(eVar.b.b(shapeableImageView4.getLayoutParams().height, shapeableImageView4.getLayoutParams().width, eVar.f45173a), shapeableImageView4, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(24));
            i3 = i4;
            i2 = 2;
            z = true;
        }
    }

    public List<d> getDataModel() {
        return this.b;
    }
}
