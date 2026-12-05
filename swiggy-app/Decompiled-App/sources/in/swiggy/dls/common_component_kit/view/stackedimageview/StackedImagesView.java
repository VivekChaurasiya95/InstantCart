package in.swiggy.dls.common_component_kit.view.stackedimageview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class StackedImagesView extends FrameLayout {
    public /* synthetic */ StackedImagesView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final void setDataModel(a aVar) {
        removeAllViews();
        if (aVar != null) {
            int i2 = 0;
            for (Object obj : CollectionsKt.n0(aVar.f79905a)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                String str = (String) obj;
                float dimension = getContext().getResources().getDimension(aVar.f79909f);
                float dimension2 = getContext().getResources().getDimension(aVar.f79910g);
                Context context = getContext();
                context.getClass();
                CardContainer cardContainer = new CardContainer(context, null);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = ((int) cardContainer.getResources().getDisplayMetrics().density) * 2;
                layoutParams.bottomMargin = ((int) cardContainer.getResources().getDisplayMetrics().density) * 2;
                if (aVar.f79908e) {
                    layoutParams.gravity = 8388613;
                    layoutParams.setMarginEnd(i2 * ((int) dimension2));
                } else {
                    layoutParams.gravity = 8388611;
                    layoutParams.setMarginStart(i2 * ((int) dimension2));
                }
                cardContainer.setLayoutParams(layoutParams);
                in.swiggy.android.dls.cardcontainer.a aVar2 = aVar.f79912i;
                if (aVar2 != null) {
                    cardContainer.setDataModel(aVar2);
                }
                ImageView imageView = new ImageView(cardContainer.getContext());
                int i4 = (int) dimension;
                imageView.setLayoutParams(new ViewGroup.LayoutParams(i4, i4));
                imageView.setScaleType(aVar.f79907d);
                aVar.f79906c.a(aVar.b.b(i4, i4, str), imageView, new f(27));
                cardContainer.addView(imageView);
                addView(cardContainer);
                i2 = i3;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImagesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedImagesView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StackedImagesView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
