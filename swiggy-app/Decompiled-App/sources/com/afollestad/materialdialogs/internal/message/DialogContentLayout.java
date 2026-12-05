package com.afollestad.materialdialogs.internal.message;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.afollestad.materialdialogs.e;
import com.afollestad.materialdialogs.g;
import com.afollestad.materialdialogs.i;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.internal.main.DialogScrollView;
import com.afollestad.materialdialogs.utils.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogContentLayout extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f13941g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f13942a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DialogScrollView f13944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DialogRecyclerView f13945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f13946f;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CallableReference.NO_RECEIVER, q.a(DialogContentLayout.class).d(), "frameHorizontalMargin", "getFrameHorizontalMargin()I", 0);
        q.f87457a.getClass();
        f13941g = new k[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f13943c = LazyKt.lazy(new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.message.DialogContentLayout$frameHorizontalMargin$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(this.b.getResources().getDimensionPixelSize(g.md_dialog_frame_margin_horizontal));
            }
        });
    }

    private final int getFrameHorizontalMargin() {
        k kVar = f13941g[0];
        return ((Number) this.f13943c.getF87262a()).intValue();
    }

    private final DialogLayout getRootLayout() {
        ViewParent parent = getParent();
        if (parent != null) {
            return (DialogLayout) parent;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.afollestad.materialdialogs.internal.main.DialogLayout");
    }

    public final void a(int i2, int i3) {
        if (i2 != -1) {
            b.d(i2, 0, 13, getChildAt(0));
        }
        if (i3 != -1) {
            b.d(0, i3, 7, getChildAt(getChildCount() - 1));
        }
    }

    public final void b(com.afollestad.materialdialogs.b bVar, CharSequence charSequence, Typeface typeface, Float f2) {
        AppCompatActivity appCompatActivity = bVar.f13902k;
        if (this.f13944d == null) {
            DialogScrollView dialogScrollView = (DialogScrollView) LayoutInflater.from(getContext()).inflate(i.md_dialog_stub_scrollview, (ViewGroup) this, false);
            dialogScrollView.setRootView(getRootLayout());
            View childAt = dialogScrollView.getChildAt(0);
            if (childAt == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            this.f13942a = (ViewGroup) childAt;
            b.d(0, b.a(g.md_dialog_frame_margin_vertical, dialogScrollView), 7, dialogScrollView);
            this.f13944d = dialogScrollView;
            addView(dialogScrollView);
        }
        if (this.b == null) {
            int i2 = i.md_dialog_stub_message;
            ViewGroup viewGroup = this.f13942a;
            if (viewGroup == null) {
                Intrinsics.j();
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(i2, viewGroup, false);
            ViewGroup viewGroup2 = this.f13942a;
            if (viewGroup2 == null) {
                Intrinsics.j();
            }
            viewGroup2.addView(textView);
            this.b = textView;
        }
        TextView textView2 = this.b;
        if (textView2 == null) {
            Intrinsics.j();
        }
        textView2.getClass();
        TextView textView3 = this.b;
        if (textView3 != null) {
            if (typeface != null) {
                textView3.setTypeface(typeface);
            }
            b.b(textView3, appCompatActivity, Integer.valueOf(e.md_color_content));
            int i3 = e.md_line_spacing_body;
            appCompatActivity.getClass();
            TypedArray typedArrayObtainStyledAttributes = appCompatActivity.getTheme().obtainStyledAttributes(new int[]{i3});
            try {
                float f3 = typedArrayObtainStyledAttributes.getFloat(0, 1.1f);
                typedArrayObtainStyledAttributes.recycle();
                textView2.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3);
                CharSequence charSequence2 = null;
                if (charSequence == null) {
                    charSequence = null;
                }
                if (charSequence != null) {
                    charSequence2 = charSequence;
                } else {
                    appCompatActivity.getClass();
                }
                textView2.setText(charSequence2);
                textView3.setTextSize(0, f2.floatValue());
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
    }

    public final View getCustomView() {
        return this.f13946f;
    }

    public final DialogRecyclerView getRecyclerView() {
        return this.f13945e;
    }

    public final DialogScrollView getScrollView() {
        return this.f13944d;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            childAt.getClass();
            int measuredHeight = childAt.getMeasuredHeight() + i7;
            childAt.equals(this.f13946f);
            childAt.layout(0, i7, getMeasuredWidth(), measuredHeight);
            i6++;
            i7 = measuredHeight;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        DialogScrollView dialogScrollView = this.f13944d;
        if (dialogScrollView != null) {
            dialogScrollView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        DialogScrollView dialogScrollView2 = this.f13944d;
        int measuredHeight = dialogScrollView2 != null ? dialogScrollView2.getMeasuredHeight() : 0;
        int i4 = size2 - measuredHeight;
        int childCount = this.f13944d != null ? getChildCount() - 1 : getChildCount();
        if (childCount == 0) {
            setMeasuredDimension(size, measuredHeight);
            return;
        }
        int i5 = i4 / childCount;
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt = getChildAt(i6);
            childAt.getClass();
            int id = childAt.getId();
            DialogScrollView dialogScrollView3 = this.f13944d;
            if (dialogScrollView3 == null || id != dialogScrollView3.getId()) {
                childAt.equals(this.f13946f);
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
                measuredHeight = childAt.getMeasuredHeight() + measuredHeight;
            }
        }
        setMeasuredDimension(size, measuredHeight);
    }

    public final void setCustomView(View view) {
        this.f13946f = view;
    }

    public final void setRecyclerView(DialogRecyclerView dialogRecyclerView) {
        this.f13945e = dialogRecyclerView;
    }

    public final void setScrollView(DialogScrollView dialogScrollView) {
        this.f13944d = dialogScrollView;
    }

    public /* synthetic */ DialogContentLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
