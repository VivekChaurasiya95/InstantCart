package in.swiggy.android.instamart_widgets_kit.usecase;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f55051a;

    public a(boolean z) {
        this.f55051a = z;
    }

    public final void a(RecyclerView recyclerView) {
        if (this.f55051a && recyclerView.getWidth() != 0) {
            float paddingLeft = recyclerView.getPaddingLeft() - 80.0f;
            float f2 = paddingLeft - 250.0f;
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != null) {
                    float left = childAt.getLeft();
                    if (left >= paddingLeft) {
                        childAt.setRotationY(b.DEFAULT_ASPECT_RATIO);
                        childAt.setPivotX(childAt.getWidth() / 2.0f);
                        childAt.setPivotY(childAt.getHeight() / 2.0f);
                    } else if (left >= paddingLeft || left <= f2) {
                        childAt.setRotationY(-35.0f);
                        childAt.setPivotX(childAt.getWidth());
                        childAt.setPivotY(childAt.getHeight() / 2.0f);
                    } else {
                        float fC = r.c((paddingLeft - left) / (paddingLeft - f2), b.DEFAULT_ASPECT_RATIO, 1.0f) * (-35.0f);
                        childAt.setPivotX(childAt.getWidth());
                        childAt.setPivotY(childAt.getHeight() / 2.0f);
                        childAt.setRotationY(fC);
                    }
                }
            }
        }
    }
}
