package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class MediaDotsView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f73809a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f73809a = com.bumptech.glide.e.q(context, in.swiggy.android.widget_instamart_item.d.im_ck_media_dot_active);
        this.b = com.bumptech.glide.e.q(context, in.swiggy.android.widget_instamart_item.d.im_ck_media_dot_inactive);
        this.f73810c = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
        this.f73811d = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
    }

    public final void a(int i2, int i3) {
        int i4;
        int i5 = 2;
        if (i2 < 2) {
            i5 = 0;
        } else if (i2 != 2) {
            i5 = 3;
        }
        if (i5 == 0 || i3 <= 0) {
            i4 = 0;
        } else {
            i4 = i3 >= i2 - 1 ? i5 - 1 : 1;
        }
        boolean z = this.f73812e != i5;
        boolean z2 = this.f73813f != i4;
        if (z || z2) {
            this.f73812e = i5;
            this.f73813f = i4;
            int i6 = i5 == 0 ? 8 : 0;
            boolean z3 = getVisibility() != i6;
            if (z3) {
                setVisibility(i6);
            }
            if (i6 == 8 || z3) {
                return;
            }
            if (z) {
                requestLayout();
            } else {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int i2 = this.f73812e;
        int i3 = 0;
        while (i3 < i2) {
            Drawable drawable = i3 == this.f73813f ? this.f73809a : this.b;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int i4 = this.f73811d;
                int i5 = this.f73810c;
                int iA = defpackage.w.a(i5, intrinsicWidth, 2, (i4 + i5) * i3);
                int height = (getHeight() - intrinsicHeight) / 2;
                drawable.setBounds(iA, height, intrinsicWidth + iA, intrinsicHeight + height);
                drawable.draw(canvas);
            }
            i3++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5 = this.f73812e;
        int i6 = this.f73810c;
        if (i5 == 0) {
            i4 = 0;
        } else {
            i4 = ((i5 - 1) * this.f73811d) + (i5 * i6);
        }
        setMeasuredDimension(View.resolveSize(i4, i2), View.resolveSize(i6, i3));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaDotsView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ MediaDotsView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
