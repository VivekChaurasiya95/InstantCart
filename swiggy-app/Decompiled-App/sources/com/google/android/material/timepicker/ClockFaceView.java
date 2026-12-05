package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.core.view.x0;
import androidx.viewpager.widget.e;
import com.google.android.material.f;
import com.google.android.material.h;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.k;
import com.google.android.material.shape.m;
import com.google.android.material.snackbar.g;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ClockFaceView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f22536a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f22537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ClockHandView f22538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f22539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f22540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray f22541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f22542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f22543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f22544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f22545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f22546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f22547m;
    public final int n;
    public final String[] o;
    public float p;
    public final ColorStateList q;

    public ClockFaceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        LayoutInflater.from(context).inflate(h.material_radial_view_group, this);
        i iVar = new i();
        this.f22537c = iVar;
        k kVar = new k(0.5f);
        m mVarE = iVar.f22313a.f22301a.e();
        mVarE.f22330e = kVar;
        mVarE.f22331f = kVar;
        mVarE.f22332g = kVar;
        mVarE.f22333h = kVar;
        iVar.setShapeAppearanceModel(mVarE.a());
        this.f22537c.l(ColorStateList.valueOf(-1));
        Drawable drawable = this.f22537c;
        WeakHashMap weakHashMap = x0.f10008a;
        setBackground(drawable);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.RadialViewGroup, i2, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.RadialViewGroup_materialCircleRadius, 0);
        this.f22536a = new g(this, 1);
        typedArrayObtainStyledAttributes.recycle();
        this.f22539e = new Rect();
        this.f22540f = new RectF();
        SparseArray sparseArray = new SparseArray();
        this.f22541g = sparseArray;
        this.f22544j = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, l.ClockFaceView, i2, com.google.android.material.k.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes2, l.ClockFaceView_clockNumberTextColor);
        this.q = colorStateListM;
        LayoutInflater.from(context).inflate(h.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(f.material_clock_hand);
        this.f22538d = clockHandView;
        this.f22545k = resources.getDimensionPixelSize(com.google.android.material.d.material_clock_hand_padding);
        int colorForState = colorStateListM.getColorForState(new int[]{R.attr.state_selected}, colorStateListM.getDefaultColor());
        this.f22543i = new int[]{colorForState, colorForState, colorStateListM.getDefaultColor()};
        clockHandView.f22548a.add(this);
        int defaultColor = androidx.compose.ui.graphics.b.b(context, com.google.android.material.c.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM2 = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes2, l.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListM2 != null ? colorStateListM2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new androidx.coordinatorlayout.widget.f(2, this));
        setFocusable(true);
        typedArrayObtainStyledAttributes2.recycle();
        this.f22542h = new e(this, 7);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.o = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i3 = 0; i3 < Math.max(this.o.length, size); i3++) {
            TextView textView = (TextView) sparseArray.get(i3);
            if (i3 >= this.o.length) {
                removeView(textView);
                sparseArray.remove(i3);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(h.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i3, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.o[i3]);
                textView.setTag(f.material_value_index, Integer.valueOf(i3));
                x0.o(textView, this.f22542h);
                textView.setTextColor(this.q);
            }
        }
        this.f22546l = resources.getDimensionPixelSize(com.google.android.material.d.material_time_picker_minimum_screen_height);
        this.f22547m = resources.getDimensionPixelSize(com.google.android.material.d.material_time_picker_minimum_screen_width);
        this.n = resources.getDimensionPixelSize(com.google.android.material.d.material_clock_size);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = x0.f10008a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            g gVar = this.f22536a;
            handler.removeCallbacks(gVar);
            handler.post(gVar);
        }
    }

    public final void l() {
        RadialGradient radialGradient;
        RectF rectF = this.f22538d.f22551e;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f22541g;
            if (i2 >= sparseArray.size()) {
                return;
            }
            TextView textView = (TextView) sparseArray.get(i2);
            if (textView != null) {
                Rect rect = this.f22539e;
                textView.getDrawingRect(rect);
                rect.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, rect);
                RectF rectF2 = this.f22540f;
                rectF2.set(rect);
                if (RectF.intersects(rectF, rectF2)) {
                    radialGradient = new RadialGradient(rectF.centerX() - rectF2.left, rectF.centerY() - rectF2.top, 0.5f * rectF.width(), this.f22543i, this.f22544j, Shader.TileMode.CLAMP);
                } else {
                    radialGradient = null;
                }
                textView.getPaint().setShader(radialGradient);
                textView.invalidate();
            }
            i2++;
        }
    }

    public final void m() {
        int childCount = getChildCount();
        int i2 = 1;
        for (int i3 = 0; i3 < childCount; i3++) {
            if ("skip".equals(getChildAt(i3).getTag())) {
                i2++;
            }
        }
        q qVar = new q();
        qVar.g(this);
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getId() != f.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i5 = f.circle_center;
                int i6 = this.b;
                androidx.constraintlayout.widget.m mVar = qVar.n(id).f9491e;
                mVar.A = i5;
                mVar.B = i6;
                mVar.C = f2;
                f2 = (360.0f / (childCount - i2)) + f2;
            }
        }
        qVar.b(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) androidx.core.view.accessibility.d.a(1, this.o.length, 1).f9881a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        l();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.n / Math.max(Math.max(this.f22546l / displayMetrics.heightPixels, this.f22547m / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            g gVar = this.f22536a;
            handler.removeCallbacks(gVar);
            handler.post(gVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i2) {
        this.f22537c.l(ColorStateList.valueOf(i2));
    }

    public ClockFaceView(Context context) {
        this(context, null);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.materialClockStyle);
    }
}
