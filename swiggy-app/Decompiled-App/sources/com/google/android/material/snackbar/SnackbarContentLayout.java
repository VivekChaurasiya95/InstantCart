package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SnackbarContentLayout extends LinearLayout implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f22399a;
    public Button b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22401d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.l.SnackbarLayout);
        this.f22400c = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.SnackbarLayout_android_maxWidth, -1);
        this.f22401d = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.SnackbarLayout_maxActionInlineWidth, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.material.snackbar.m
    public final void a() {
        this.f22399a.setAlpha(1.0f);
        this.f22399a.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(180L).setStartDelay(0L).start();
        if (this.b.getVisibility() == 0) {
            this.b.setAlpha(1.0f);
            this.b.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(180L).setStartDelay(0L).start();
        }
    }

    @Override // com.google.android.material.snackbar.m
    public final void b() {
        this.f22399a.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f22399a.animate().alpha(1.0f).setDuration(180L).setStartDelay(70L).start();
        if (this.b.getVisibility() == 0) {
            this.b.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.b.animate().alpha(1.0f).setDuration(180L).setStartDelay(70L).start();
        }
    }

    public final boolean c(int i2, int i3, int i4) {
        boolean z;
        if (i2 != getOrientation()) {
            setOrientation(i2);
            z = true;
        } else {
            z = false;
        }
        if (this.f22399a.getPaddingTop() == i3 && this.f22399a.getPaddingBottom() == i4) {
            return z;
        }
        TextView textView = this.f22399a;
        WeakHashMap weakHashMap = x0.f10008a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i3, textView.getPaddingEnd(), i4);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i3, textView.getPaddingRight(), i4);
        return true;
    }

    public Button getActionView() {
        return this.b;
    }

    public TextView getMessageView() {
        return this.f22399a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f22399a = (TextView) findViewById(com.google.android.material.f.snackbar_text);
        this.b = (Button) findViewById(com.google.android.material.f.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = this.f22400c;
        if (i4 > 0 && getMeasuredWidth() > i4) {
            i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            super.onMeasure(i2, i3);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.google.android.material.d.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.google.android.material.d.design_snackbar_padding_vertical);
        boolean z = this.f22399a.getLayout().getLineCount() > 1;
        if (!z || this.f22401d <= 0 || this.b.getMeasuredWidth() <= this.f22401d) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!c(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!c(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i2, i3);
    }

    public void setMaxInlineActionWidth(int i2) {
        this.f22401d = i2;
    }

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }
}
