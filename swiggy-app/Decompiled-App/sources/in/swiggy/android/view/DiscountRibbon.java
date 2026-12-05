package in.swiggy.android.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import in.swiggy.android.commonapp.databinding.q4;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class DiscountRibbon extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q4 f68160a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscountRibbon(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i3 = q4.B;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        q4 q4Var = (q4) z.s(layoutInflaterFrom, in.swiggy.android.commonapp.i.layout_discount_ribbon, this, true, null);
        q4Var.getClass();
        this.f68160a = q4Var;
        int[] iArr = in.swiggy.android.commonapp.o.DiscountRibbon;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        setPadding(typedArrayObtainStyledAttributes);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.a.colorPrimary, typedValue, true);
        setRibbonBackgroundColor(typedArrayObtainStyledAttributes.getColor(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonBackgroundColor, typedValue.data));
        setTextSize(typedArrayObtainStyledAttributes);
        String string = typedArrayObtainStyledAttributes.getString(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonText);
        String string2 = typedArrayObtainStyledAttributes.getString(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonValue);
        setText(string);
        setValue(string2);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final com.google.android.material.shape.i getBottomEdge() {
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        d dVar = new d(0, this);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar3;
        oVar.f22345h = aVar4;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = dVar;
        oVar.f22349l = eVar3;
        return new com.google.android.material.shape.i(oVar);
    }

    private final void setPadding(TypedArray typedArray) {
        float dimension = typedArray.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        setPadding((int) typedArray.getDimension(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonPaddingStart, dimension), (int) typedArray.getDimension(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonPaddingTop, dimension), (int) typedArray.getDimension(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonPaddingEnd, dimension), (int) typedArray.getDimension(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonPaddingBottom, dimension));
    }

    private final void setTextSize(TypedArray typedArray) {
        float dimensionPixelSize = typedArray.getDimensionPixelSize(in.swiggy.android.commonapp.o.DiscountRibbon_ribbonTextSize, typedArray.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_13sp));
        q4 q4Var = this.f68160a;
        q4Var.w.setTextSize(0, dimensionPixelSize);
        q4Var.x.setTextSize(0, dimensionPixelSize);
    }

    public final void setRibbonBackgroundColor(int i2) {
        com.google.android.material.shape.i bottomEdge = getBottomEdge();
        bottomEdge.l(ColorStateList.valueOf(i2));
        setBackground(bottomEdge);
    }

    public final void setText(String str) {
        this.f68160a.Z(str);
    }

    public final void setValue(String str) {
        this.f68160a.a0(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscountRibbon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscountRibbon(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DiscountRibbon(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
