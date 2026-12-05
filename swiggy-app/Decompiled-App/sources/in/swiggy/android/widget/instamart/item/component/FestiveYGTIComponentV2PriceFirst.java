package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b'\u0010\u001eR\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/FestiveYGTIComponentV2PriceFirst;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/m;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemWidth", "", "setItemWidth", "(Ljava/lang/Integer;)V", "Lin/swiggy/dls/im/componentkit/models/j;", "dataModel", "setItemVariantQuantityTags", "(Lin/swiggy/dls/im/componentkit/models/j;)V", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "inStock", "setAvailable", "(Z)V", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/m;)V", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/m;", "quantity", "setQuantity", "(I)V", "setUpdatedDataModel", "Lin/swiggy/android/widget/instamart/item/component/h;", "b", "Lkotlin/Lazy;", "getCustomViewPool", "()Lin/swiggy/android/widget/instamart/item/component/h;", "customViewPool", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FestiveYGTIComponentV2PriceFirst extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f73777e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.h f73778a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy customViewPool;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.m f73779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f73780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponentV2PriceFirst(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, FestiveYGTIComponentV2PriceFirst$binding$1.b);
        aVarO.getClass();
        this.f73778a = (in.swiggy.android.widget_instamart_item.databinding.h) aVarO;
        this.customViewPool = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 11));
        this.f73780d = -1.0f;
    }

    private final h getCustomViewPool() {
        return (h) this.customViewPool.getF87262a();
    }

    private final void setAddButton(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        in.swiggy.dls.im.componentkit.items.m mVar = this.f73779c;
        in.swiggy.dls.im.componentkit.items.l lVar = mVar != null ? mVar.b : null;
        in.swiggy.android.widget_instamart_item.databinding.h hVar = this.f73778a;
        if (lVar != null) {
            hVar.f79110c.E(addButtonDataModel, lVar.f83885e, lVar.f83886f, lVar.f83887g, lVar.f83888h, lVar.f83889i, lVar.f83891k, lVar.f83892l);
        } else {
            hVar.f79110c.setDataModel(addButtonDataModel);
        }
    }

    private final void setAvailable(boolean inStock) {
        float f2 = inStock ? 1.0f : 0.5f;
        in.swiggy.android.widget_instamart_item.databinding.h hVar = this.f73778a;
        hVar.f79110c.setVisibility(inStock ? 0 : 8);
        hVar.f79116i.setAlpha(f2);
        hVar.f79117j.setAlpha(f2);
        hVar.f79112e.setAlpha(f2);
        hVar.b.setAlpha(f2);
        hVar.f79115h.setVisibility(inStock ? 8 : 0);
    }

    private final void setItemVariantQuantityTags(in.swiggy.dls.im.componentkit.models.j dataModel) {
        in.swiggy.android.widget_instamart_item.databinding.h hVar = this.f73778a;
        if (dataModel == null) {
            hVar.f79117j.setVisibility(8);
            return;
        }
        hVar.f79117j.setVisibility(0);
        SwiggyFlowView swiggyFlowView = hVar.f79117j;
        swiggyFlowView.setSharedViewPool(getCustomViewPool());
        swiggyFlowView.setDataModel(dataModel);
    }

    private final void setItemWidth(Integer itemWidth) {
        if (itemWidth != null) {
            int iIntValue = itemWidth.intValue();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null || layoutParams.width == iIntValue) {
                return;
            }
            layoutParams.width = iIntValue;
            setLayoutParams(layoutParams);
        }
    }

    @NotNull
    public final View getEntryView() {
        View view = this.f73778a.f79109a;
        view.getClass();
        return view;
    }

    public final void l(in.swiggy.dls.im.componentkit.items.m mVar, boolean z) {
        int width;
        in.swiggy.dls.im.componentkit.items.l lVar;
        float dimensionPixelSize;
        int i2;
        in.swiggy.android.widget_instamart_item.databinding.h hVar = this.f73778a;
        SwiggyImageView swiggyImageView = hVar.f79111d;
        DlsStrikethroughTextView dlsStrikethroughTextView = hVar.b;
        DlsTextView dlsTextView = hVar.f79112e;
        DlsTextView dlsTextView2 = hVar.f79116i;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(swiggyImageView, 8, false);
        SwiggyImageView swiggyImageView2 = hVar.f79111d;
        swiggyImageView2.setImageDrawable(null);
        AppCompatImageView appCompatImageView = hVar.f79113f;
        appCompatImageView.setAlpha(1.0f);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(hVar.f79117j, 8, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(hVar.f79110c, 0, false);
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(hVar.f79115h, 8, false);
        in.swiggy.dls.im.componentkit.items.l lVar2 = mVar.b;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = mVar.f83896a;
        boolean z2 = n0Var.f83923m;
        setItemWidth(lVar2 != null ? lVar2.s : null);
        in.swiggy.android.dls.imageloading.e eVar = lVar2 != null ? lVar2.f83890j : null;
        if (eVar == null) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(swiggyImageView2, 8, false);
        } else {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(swiggyImageView2, 0, false);
            in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
            String str = eVar.f45173a;
            in.swiggy.dls.im.componentkit.items.m mVar2 = this.f73779c;
            if (mVar2 == null || (lVar = mVar2.b) == null) {
                width = mVar2 != null ? mVar2.f83896a.o : swiggyImageView2.getWidth();
            } else {
                width = lVar.s.intValue();
            }
            in.swiggy.dls.im.componentkit.items.m mVar3 = this.f73779c;
            eVar.f45174c.a(hVar2.a(str, -1, width, mVar3 != null ? mVar3.f83896a.b : null), swiggyImageView2, new in.swiggy.android.mxn.feature.floatingwidget.view.a(16));
        }
        in.swiggy.android.dls.imageloading.e eVar2 = n0Var.f83912a;
        int iIntValue = n0Var.o;
        HashMap map = n0Var.b;
        if (lVar2 != null) {
            Float f2 = lVar2.n;
            dimensionPixelSize = f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small);
        }
        float f3 = dimensionPixelSize * getResources().getDisplayMetrics().density;
        if (this.f73780d == f3) {
            i2 = 0;
        } else {
            this.f73780d = f3;
            FrameLayout frameLayout = hVar.f79114g;
            i2 = 0;
            frameLayout.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(16, f3, false));
            frameLayout.setClipToOutline(true);
            frameLayout.invalidateOutline();
        }
        if (lVar2 != null) {
            appCompatImageView.setBackgroundColor(in.swiggy.android.dish.dishviewmodels.h0.W(i2, lVar2.f83893m));
        }
        if (lVar2 != null) {
            iIntValue = lVar2.s.intValue();
        }
        eVar2.f45174c.a(eVar2.b.a(eVar2.f45173a, iIntValue, iIntValue, map), appCompatImageView, new in.swiggy.android.mxn_common.helpers.b(16));
        appCompatImageView.setAlpha(z2 ? 1.0f : 0.5f);
        String str2 = n0Var.f83916f;
        String str3 = lVar2 != null ? lVar2.f83882a : null;
        if (str2 == null) {
            str2 = "";
        }
        dlsTextView2.setText(str2);
        dlsTextView2.setTextColor(in.swiggy.android.dish.dishviewmodels.h0.W(-1, str3));
        setItemVariantQuantityTags(n0Var.e0);
        String str4 = n0Var.f83922l;
        String str5 = lVar2 != null ? lVar2.b : null;
        if (str4 == null) {
            str4 = "";
        }
        dlsTextView.setText(str4);
        dlsTextView.setTextColor(in.swiggy.android.dish.dishviewmodels.h0.W(-1, str5));
        String str6 = n0Var.f83921k;
        String str7 = lVar2 != null ? lVar2.f83883c : null;
        dlsStrikethroughTextView.setText(str6 != null ? str6 : "");
        dlsStrikethroughTextView.setTextColor(in.swiggy.android.dish.dishviewmodels.h0.W(-1, str7));
        if (!z) {
            setAddButton(n0Var.r);
        }
        setAvailable(z2);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.m model) {
        model.getClass();
        this.f73779c = model;
        l(model, false);
    }

    public final void setQuantity(int quantity) {
        this.f73778a.f79110c.B(quantity);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.m model) {
        if (model != null) {
            this.f73779c = model;
            l(model, true);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.m m320getDataModel() {
        return this.f73779c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponentV2PriceFirst(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FestiveYGTIComponentV2PriceFirst(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FestiveYGTIComponentV2PriceFirst(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
