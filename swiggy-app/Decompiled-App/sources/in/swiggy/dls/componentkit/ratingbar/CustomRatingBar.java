package in.swiggy.dls.componentkit.ratingbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import in.swiggy.dls.componentkit.n;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class CustomRatingBar extends d {
    public final Drawable M;
    public final Drawable N;
    public final Drawable O;
    public final boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomRatingBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, n.CustomRatingBar);
            typedArrayObtainStyledAttributes.getClass();
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.CustomRatingBar_srb_starEmpty, 0);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(n.CustomRatingBar_srb_starFill, 0);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(n.CustomRatingBar_srb_starHalf, 0);
                if (resourceId != 0 && resourceId2 != 0) {
                    this.P = true;
                    this.M = getContext().getDrawable(resourceId);
                    this.N = getContext().getDrawable(resourceId2);
                    if (resourceId3 != 0) {
                        this.O = getContext().getDrawable(resourceId3);
                    }
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    @Override // in.swiggy.dls.componentkit.ratingbar.d
    public final void c(Canvas canvas, float f2, float f3, float f4, SimpleRatingBar$Gravity simpleRatingBar$Gravity) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        canvas.getClass();
        simpleRatingBar$Gravity.getClass();
        if (!this.P || (drawable = this.M) == null || (drawable2 = this.N) == null) {
            super.c(canvas, f2, f3, f4, simpleRatingBar$Gravity);
            return;
        }
        int iB = kotlin.math.c.b(getStarSize());
        int iB2 = kotlin.math.c.b(getStarSize());
        if (f4 >= 0.9f) {
            drawable = drawable2;
        } else if (f4 > 0.1f && (drawable3 = this.O) != null) {
            drawable = drawable3;
        }
        if (drawable != null) {
            drawable.setBounds((int) f2, (int) f3, (int) (f2 + iB), (int) (f3 + iB2));
        }
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomRatingBar(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ CustomRatingBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
