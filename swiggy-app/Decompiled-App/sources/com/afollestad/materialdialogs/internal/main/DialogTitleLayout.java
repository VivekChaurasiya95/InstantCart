package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.afollestad.materialdialogs.g;
import com.afollestad.materialdialogs.h;
import com.afollestad.materialdialogs.utils.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogTitleLayout extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f13936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f13937k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogTitleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f13931e = b.a(g.md_dialog_frame_margin_vertical, this);
        this.f13932f = b.a(g.md_dialog_title_layout_margin_bottom, this);
        this.f13933g = b.a(g.md_dialog_frame_margin_horizontal, this);
        this.f13934h = b.a(g.md_icon_margin, this);
        this.f13935i = b.a(g.md_icon_size, this);
    }

    public final boolean b() {
        ImageView imageView = this.f13936j;
        if (imageView == null) {
            Intrinsics.l("iconView");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(imageView)) {
            return false;
        }
        TextView textView = this.f13937k;
        if (textView != null) {
            return !in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(textView);
        }
        Intrinsics.l("titleView");
        throw null;
    }

    @NotNull
    public final ImageView getIconView$core() {
        ImageView imageView = this.f13936j;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.l("iconView");
        throw null;
    }

    @NotNull
    public final TextView getTitleView$core() {
        TextView textView = this.f13937k;
        if (textView != null) {
            return textView;
        }
        Intrinsics.l("titleView");
        throw null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (getDrawDivider()) {
            canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getMeasuredHeight() - getDividerHeight(), getMeasuredWidth(), getMeasuredHeight(), a());
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(h.md_icon_title);
        viewFindViewById.getClass();
        this.f13936j = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(h.md_text_title);
        viewFindViewById2.getClass();
        this.f13937k = (TextView) viewFindViewById2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        if (b()) {
            return;
        }
        int measuredHeight = getMeasuredHeight() - this.f13932f;
        int i6 = measuredHeight - ((measuredHeight - this.f13931e) / 2);
        TextView textView = this.f13937k;
        if (textView == null) {
            Intrinsics.l("titleView");
            throw null;
        }
        int measuredHeight2 = textView.getMeasuredHeight() / 2;
        int i7 = i6 - measuredHeight2;
        int i8 = measuredHeight2 + i6;
        TextView textView2 = this.f13937k;
        if (textView2 == null) {
            Intrinsics.l("titleView");
            throw null;
        }
        TextPaint paint = textView2.getPaint();
        paint.getClass();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.descent - fontMetrics.ascent;
        int measuredHeight3 = i8 + (f2 > ((float) textView2.getMeasuredHeight()) ? (int) (f2 - textView2.getMeasuredHeight()) : 0);
        boolean zB = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.B(this);
        int measuredWidth4 = this.f13933g;
        if (zB) {
            measuredWidth = getMeasuredWidth() - measuredWidth4;
            TextView textView3 = this.f13937k;
            if (textView3 == null) {
                Intrinsics.l("titleView");
                throw null;
            }
            measuredWidth4 = measuredWidth - textView3.getMeasuredWidth();
        } else {
            TextView textView4 = this.f13937k;
            if (textView4 == null) {
                Intrinsics.l("titleView");
                throw null;
            }
            measuredWidth = textView4.getMeasuredWidth() + measuredWidth4;
        }
        ImageView imageView = this.f13936j;
        if (imageView == null) {
            Intrinsics.l("iconView");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(imageView)) {
            ImageView imageView2 = this.f13936j;
            if (imageView2 == null) {
                Intrinsics.l("iconView");
                throw null;
            }
            int measuredHeight4 = imageView2.getMeasuredHeight() / 2;
            int i9 = i6 - measuredHeight4;
            int i10 = i6 + measuredHeight4;
            boolean zB2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.B(this);
            ImageView imageView3 = this.f13936j;
            int i11 = this.f13934h;
            if (zB2) {
                if (imageView3 == null) {
                    Intrinsics.l("iconView");
                    throw null;
                }
                measuredWidth4 = measuredWidth - imageView3.getMeasuredWidth();
                measuredWidth2 = measuredWidth4 - i11;
                TextView textView5 = this.f13937k;
                if (textView5 == null) {
                    Intrinsics.l("titleView");
                    throw null;
                }
                measuredWidth3 = measuredWidth2 - textView5.getMeasuredWidth();
            } else {
                if (imageView3 == null) {
                    Intrinsics.l("iconView");
                    throw null;
                }
                measuredWidth = imageView3.getMeasuredWidth() + measuredWidth4;
                int i12 = i11 + measuredWidth;
                TextView textView6 = this.f13937k;
                if (textView6 == null) {
                    Intrinsics.l("titleView");
                    throw null;
                }
                measuredWidth2 = textView6.getMeasuredWidth() + i12;
                measuredWidth3 = i12;
            }
            ImageView imageView4 = this.f13936j;
            if (imageView4 == null) {
                Intrinsics.l("iconView");
                throw null;
            }
            imageView4.layout(measuredWidth4, i9, measuredWidth, i10);
            measuredWidth = measuredWidth2;
            measuredWidth4 = measuredWidth3;
        }
        TextView textView7 = this.f13937k;
        if (textView7 != null) {
            textView7.layout(measuredWidth4, i7, measuredWidth, measuredHeight3);
        } else {
            Intrinsics.l("titleView");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int measuredHeight = 0;
        if (b()) {
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        int measuredWidth = size - (this.f13933g * 2);
        ImageView imageView = this.f13936j;
        if (imageView == null) {
            Intrinsics.l("iconView");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(imageView)) {
            ImageView imageView2 = this.f13936j;
            if (imageView2 == null) {
                Intrinsics.l("iconView");
                throw null;
            }
            int i4 = this.f13935i;
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            ImageView imageView3 = this.f13936j;
            if (imageView3 == null) {
                Intrinsics.l("iconView");
                throw null;
            }
            measuredWidth -= imageView3.getMeasuredWidth() + this.f13934h;
        }
        TextView textView = this.f13937k;
        if (textView == null) {
            Intrinsics.l("titleView");
            throw null;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        ImageView imageView4 = this.f13936j;
        if (imageView4 == null) {
            Intrinsics.l("iconView");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(imageView4)) {
            ImageView imageView5 = this.f13936j;
            if (imageView5 == null) {
                Intrinsics.l("iconView");
                throw null;
            }
            measuredHeight = imageView5.getMeasuredHeight();
        }
        TextView textView2 = this.f13937k;
        if (textView2 == null) {
            Intrinsics.l("titleView");
            throw null;
        }
        int measuredHeight2 = textView2.getMeasuredHeight();
        if (measuredHeight < measuredHeight2) {
            measuredHeight = measuredHeight2;
        }
        setMeasuredDimension(size, measuredHeight + this.f13931e + this.f13932f);
    }

    public final void setIconView$core(@NotNull ImageView imageView) {
        imageView.getClass();
        this.f13936j = imageView;
    }

    public final void setTitleView$core(@NotNull TextView textView) {
        textView.getClass();
        this.f13937k = textView;
    }

    public /* synthetic */ DialogTitleLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
