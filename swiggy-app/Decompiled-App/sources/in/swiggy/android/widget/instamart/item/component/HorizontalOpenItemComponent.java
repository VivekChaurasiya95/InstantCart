package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b%\u0010$J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020)¢\u0006\u0004\b\u0019\u0010*¨\u0006+"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/HorizontalOpenItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/items/y0;", "slaTagDataModel", "", "setSlaTag", "(Lin/swiggy/dls/im/componentkit/items/y0;)V", "", "inStock", "setAvailable", "(Z)V", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "quantity", "setQuantity", FirebaseAnalytics.Param.DISCOUNT, "setDiscount", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "Landroid/view/View;", "getEntryView", "()Landroid/view/View;", "", "(I)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalOpenItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.c f73793a;
    public final Haptic b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.n f73794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.floatingwidget.view.a f73796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalOpenItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73793a = new in.swiggy.dls.componentkit.snackbar.helpers.c(7);
        Haptic haptic = Haptic.Weak;
        this.b = haptic;
        this.b = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalOpenItemComponent$binding$1.b);
        aVarO.getClass();
        this.f73794c = (in.swiggy.android.widget_instamart_item.databinding.n) aVarO;
        this.f73796e = new in.swiggy.android.mxn.feature.floatingwidget.view.a(17);
    }

    private final void setActualPrice(String price) {
        DlsStrikethroughTextView dlsStrikethroughTextView = this.f73794c.b;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setAvailable(boolean inStock) {
        in.swiggy.android.widget_instamart_item.databinding.n nVar = this.f73794c;
        if (inStock) {
            nVar.f79151c.setVisibility(0);
            nVar.f79158j.setVisibility(8);
            return;
        }
        AddItemButtonV2 addItemButtonV2 = nVar.f79151c;
        UnavailableItemButtonV2 unavailableItemButtonV2 = nVar.f79158j;
        addItemButtonV2.setVisibility(8);
        unavailableItemButtonV2.setVisibility(0);
        unavailableItemButtonV2.setLabel(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        this.f73794c.f79151c.setDataModel(addButtonDataModel);
    }

    private final void setDiscount(String discount) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        in.swiggy.android.widget_instamart_item.databinding.n nVar = this.f73794c;
        if (discount == null || discount.length() == 0) {
            nVar.f79157i.setText("");
            dimensionPixelSize = 0;
        } else {
            nVar.f79157i.setText(discount);
        }
        View view = nVar.f79153e;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(dimensionPixelSize);
        view.setLayoutParams(marginLayoutParams);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = this.f73794c.f79154f;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setQuantity(String quantity) {
        DlsTextView dlsTextView = this.f73794c.f79159k;
        if (quantity == null) {
            quantity = "";
        }
        dlsTextView.setText(quantity);
    }

    private final void setSlaTag(in.swiggy.dls.im.componentkit.items.y0 slaTagDataModel) {
        if (slaTagDataModel == null) {
            return;
        }
        in.swiggy.android.widget_instamart_item.databinding.n nVar = this.f73794c;
        nVar.n.setDataModel(slaTagDataModel);
        SlaTag slaTag = nVar.n;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73795d;
        slaTag.setVisibility((n0Var == null || !n0Var.f83923m) ? 8 : 0);
    }

    @NotNull
    public final View getEntryView() {
        View view = this.f73794c.f79150a;
        view.getClass();
        return view;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_272dp), 1073741824), i3);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        String str;
        model.getClass();
        this.f73795d = model;
        in.swiggy.android.widget_instamart_item.databinding.n nVar = this.f73794c;
        SlaTag slaTag = nVar.n;
        AppCompatImageView appCompatImageView = nVar.f79161m;
        DlsTextView dlsTextView = nVar.f79159k;
        slaTag.setVisibility(8);
        in.swiggy.android.dls.imageloading.e eVar = model.f83912a;
        in.swiggy.dls.im.componentkit.items.y0 y0Var = model.w;
        HashMap map = model.b;
        boolean z = model.f83923m;
        ShapeableImageView shapeableImageView = nVar.f79155g;
        AppCompatImageView appCompatImageView2 = nVar.o;
        shapeableImageView.setAlpha(z ? 1.0f : 0.5f);
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        String strA = hVar.a(eVar.f45173a, getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_128dp), getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_128dp), map);
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar = this.f73796e;
        gVar.a(strA, shapeableImageView, aVar);
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73795d;
        final int i2 = 0;
        appCompatImageView2.setVisibility((n0Var != null ? n0Var.K : null) != null ? 0 : 8);
        in.swiggy.dls.im.componentkit.items.n0 n0Var2 = this.f73795d;
        if (n0Var2 != null && (str = n0Var2.K) != null) {
            gVar.a(eVar.b.b(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_74dp), getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_85dp), str), appCompatImageView2, aVar);
        }
        String str2 = model.f83918h;
        String str3 = model.f83916f;
        DlsTextView dlsTextView2 = nVar.f79152d;
        dlsTextView2.setText(str3 + " " + str2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
        in.swiggy.dls.im.componentkit.items.n0 n0Var3 = this.f73795d;
        if ((n0Var3 == null || n0Var3.f83923m) && y0Var != null) {
            dlsTextView2.setMaxLines(2);
        } else {
            dlsTextView2.setMaxLines(3);
            dimensionPixelSize = 0;
        }
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = dimensionPixelSize;
        dlsTextView.setLayoutParams(marginLayoutParams);
        setQuantity(model.f83920j);
        setActualPrice(model.f83921k);
        setFinalPrice(model.f83922l);
        setDiscount(model.f83919i);
        setDataModels(model.r);
        setAvailable(z);
        setSlaTag(y0Var);
        boolean z2 = model.A;
        appCompatImageView.setVisibility(z2 ? 0 : 8);
        appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.widget.instamart.item.component.n
            public final /* synthetic */ HorizontalOpenItemComponent b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0 function0;
                Function1 function1;
                int i3 = i2;
                HorizontalOpenItemComponent horizontalOpenItemComponent = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(horizontalOpenItemComponent.f73794c.f79161m, Haptic.Weak);
                        in.swiggy.dls.im.componentkit.items.n0 n0Var4 = horizontalOpenItemComponent.f73795d;
                        if (n0Var4 != null && (function0 = n0Var4.B) != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(horizontalOpenItemComponent.f73794c.f79155g, horizontalOpenItemComponent.b);
                        in.swiggy.dls.im.componentkit.items.n0 n0Var5 = horizontalOpenItemComponent.f73795d;
                        if (n0Var5 != null && (function1 = n0Var5.s) != null) {
                            function1.invoke(horizontalOpenItemComponent);
                            break;
                        }
                        break;
                }
            }
        });
        dlsTextView.setOnClickListener(new in.swiggy.android.dls.compose.inputfield.core.p(this, z2));
        in.swiggy.android.dish.dishviewmodels.h0.l(this);
        FrameLayout frameLayout = nVar.f79156h;
        in.swiggy.android.dish.dishviewmodels.h0.l(frameLayout);
        final int i3 = 1;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.widget.instamart.item.component.n
            public final /* synthetic */ HorizontalOpenItemComponent b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0 function0;
                Function1 function1;
                int i4 = i3;
                HorizontalOpenItemComponent horizontalOpenItemComponent = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(horizontalOpenItemComponent.f73794c.f79161m, Haptic.Weak);
                        in.swiggy.dls.im.componentkit.items.n0 n0Var4 = horizontalOpenItemComponent.f73795d;
                        if (n0Var4 != null && (function0 = n0Var4.B) != null) {
                            function0.invoke();
                            break;
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(horizontalOpenItemComponent.f73794c.f79155g, horizontalOpenItemComponent.b);
                        in.swiggy.dls.im.componentkit.items.n0 n0Var5 = horizontalOpenItemComponent.f73795d;
                        if (n0Var5 != null && (function1 = n0Var5.s) != null) {
                            function1.invoke(horizontalOpenItemComponent);
                            break;
                        }
                        break;
                }
            }
        });
        IMProductRating iMProductRating = nVar.f79160l;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = model.S;
        SlaTag slaTag2 = nVar.n;
        this.f73793a.getClass();
        in.swiggy.dls.componentkit.snackbar.helpers.c.u(iMProductRating, bVar, slaTag2, false);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            setDataModel(model);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m322getDataModel() {
        return this.f73795d;
    }

    public final void setQuantity(int quantity) {
        this.f73794c.f79151c.B(quantity);
    }
}
