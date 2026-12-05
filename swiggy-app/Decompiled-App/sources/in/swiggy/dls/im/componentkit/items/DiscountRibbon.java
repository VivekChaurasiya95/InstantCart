package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class DiscountRibbon extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscountRibbon(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        int[] iArr = in.swiggy.dls.im.componentkit.i.ImCkDiscountRibbon;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(in.swiggy.android.dls.f.specialPrimary, typedValue, true);
        setRibbonBackgroundColor(typedArrayObtainStyledAttributes.getColor(in.swiggy.dls.im.componentkit.i.ImCkDiscountRibbon_im_ck_ribbonBackgroundColor, typedValue.data));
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
        in.swiggy.android.view.d dVar = new in.swiggy.android.view.d(1, this);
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

    private final void setRibbonBackgroundColor(int i2) {
        com.google.android.material.shape.i bottomEdge = getBottomEdge();
        bottomEdge.l(ColorStateList.valueOf(i2));
        setBackground(bottomEdge);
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
