package in.swiggy.android.searchsuggestion.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.c;

/* JADX INFO: loaded from: classes7.dex */
public final class GradientBackgroundConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f64214a;

    public /* synthetic */ GradientBackgroundConstraintLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public final a getDataModel() {
        return this.f64214a;
    }

    public final int l(float f2) {
        return c.b(getResources().getDisplayMetrics().density * f2);
    }

    public final void setDataModel(a aVar) {
        Iterable iterable;
        this.f64214a = aVar;
        if (aVar == null || (iterable = aVar.f64215a) == null) {
            iterable = EmptyList.f87280a;
        }
        int i2 = aVar != null ? aVar.b : 0;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            Integer numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                numValueOf = Integer.valueOf(Color.parseColor((String) it.next()));
            } catch (Exception unused) {
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.size() == 0) {
            setBackground(null);
        } else {
            if (arrayList2.size() == 1) {
                arrayList2.add(CollectionsKt.U(arrayList2));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt.D0(arrayList2));
            gradientDrawable.setCornerRadius(i2 * getContext().getResources().getDisplayMetrics().density);
            setBackground(gradientDrawable);
        }
        Padding padding = aVar != null ? aVar.f64216c : new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO);
        setPadding(l(padding.getLeft()), l(padding.getTop()), l(padding.getRight()), l(padding.getBottom()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientBackgroundConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientBackgroundConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientBackgroundConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
