package com.google.android.material.tabs;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.q0;
import androidx.core.view.x0;
import com.google.android.material.badge.BadgeDrawable$SavedState;
import in.swiggy.android.discovery.services.b0;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f22458l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f22459a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f22460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f22461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.badge.a f22462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f22463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f22464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f22465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f22466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ TabLayout f22468k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TabLayout tabLayout, Context context) {
        super(context);
        this.f22468k = tabLayout;
        this.f22467j = 2;
        e(context);
        int i2 = tabLayout.f22433d;
        int i3 = tabLayout.f22434e;
        int i4 = tabLayout.f22435f;
        int i5 = tabLayout.f22436g;
        WeakHashMap weakHashMap = x0.f10008a;
        setPaddingRelative(i2, i3, i4, i5);
        setGravity(17);
        setOrientation(!tabLayout.z ? 1 : 0);
        setClickable(true);
        q0.a(this, PointerIcon.getSystemIcon(getContext(), 1002));
    }

    private com.google.android.material.badge.a getBadge() {
        return this.f22462e;
    }

    @NonNull
    private com.google.android.material.badge.a getOrCreateBadge() {
        int iMax;
        if (this.f22462e == null) {
            Context context = getContext();
            int i2 = com.google.android.material.badge.a.r;
            int i3 = com.google.android.material.badge.a.q;
            com.google.android.material.badge.a aVar = new com.google.android.material.badge.a(context);
            int[] iArr = com.google.android.material.l.Badge;
            com.google.android.material.internal.k.a(context, null, i2, i3);
            com.google.android.material.internal.k.b(context, null, iArr, i2, i3, new int[0]);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, i2, i3);
            int i4 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.Badge_maxCharacterCount, 4);
            BadgeDrawable$SavedState badgeDrawable$SavedState = aVar.f21914h;
            int i5 = badgeDrawable$SavedState.f21899e;
            com.google.android.material.internal.i iVar = aVar.f21909c;
            if (i5 != i4) {
                badgeDrawable$SavedState.f21899e = i4;
                aVar.f21917k = ((int) Math.pow(10.0d, ((double) i4) - 1.0d)) - 1;
                iVar.f22193d = true;
                aVar.f();
                aVar.invalidateSelf();
            }
            if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.Badge_number) && badgeDrawable$SavedState.f21898d != (iMax = Math.max(0, typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.Badge_number, 0)))) {
                badgeDrawable$SavedState.f21898d = iMax;
                iVar.f22193d = true;
                aVar.f();
                aVar.invalidateSelf();
            }
            int defaultColor = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.Badge_backgroundColor).getDefaultColor();
            badgeDrawable$SavedState.f21896a = defaultColor;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(defaultColor);
            com.google.android.material.shape.i iVar2 = aVar.b;
            if (iVar2.f22313a.f22302c != colorStateListValueOf) {
                iVar2.l(colorStateListValueOf);
                aVar.invalidateSelf();
            }
            if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.Badge_badgeTextColor)) {
                int defaultColor2 = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, com.google.android.material.l.Badge_badgeTextColor).getDefaultColor();
                badgeDrawable$SavedState.b = defaultColor2;
                if (iVar.f22191a.getColor() != defaultColor2) {
                    iVar.f22191a.setColor(defaultColor2);
                    aVar.invalidateSelf();
                }
            }
            int i6 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.Badge_badgeGravity, 8388661);
            if (badgeDrawable$SavedState.f21903i != i6) {
                badgeDrawable$SavedState.f21903i = i6;
                WeakReference weakReference = aVar.o;
                if (weakReference != null && weakReference.get() != null) {
                    View view = (View) aVar.o.get();
                    WeakReference weakReference2 = aVar.p;
                    aVar.e(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
                }
            }
            badgeDrawable$SavedState.f21905k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.Badge_horizontalOffset, 0);
            aVar.f();
            badgeDrawable$SavedState.f21906l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(com.google.android.material.l.Badge_verticalOffset, 0);
            aVar.f();
            typedArrayObtainStyledAttributes.recycle();
            this.f22462e = aVar;
        }
        b();
        com.google.android.material.badge.a aVar2 = this.f22462e;
        if (aVar2 != null) {
            return aVar2;
        }
        defpackage.e.f("Unable to create badge");
        return null;
    }

    public final void a() {
        if (this.f22462e != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f22461d;
            if (view != null) {
                com.google.android.material.badge.a aVar = this.f22462e;
                if (aVar != null) {
                    WeakReference weakReference = aVar.p;
                    if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                        WeakReference weakReference2 = aVar.p;
                        (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f22461d = null;
            }
        }
    }

    public final void b() {
        if (this.f22462e != null) {
            if (this.f22463f != null) {
                a();
                return;
            }
            TextView textView = this.b;
            if (textView == null || this.f22459a == null) {
                a();
                return;
            }
            if (this.f22461d == textView) {
                c(textView);
                return;
            }
            a();
            TextView textView2 = this.b;
            if (this.f22462e == null || textView2 == null) {
                return;
            }
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            com.google.android.material.badge.a aVar = this.f22462e;
            Rect rect = new Rect();
            textView2.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.e(textView2, null);
            WeakReference weakReference = aVar.p;
            if ((weakReference != null ? (FrameLayout) weakReference.get() : null) != null) {
                WeakReference weakReference2 = aVar.p;
                (weakReference2 != null ? (FrameLayout) weakReference2.get() : null).setForeground(aVar);
            } else {
                textView2.getOverlay().add(aVar);
            }
            this.f22461d = textView2;
        }
    }

    public final void c(View view) {
        com.google.android.material.badge.a aVar = this.f22462e;
        if (aVar == null || view != this.f22461d) {
            return;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.e(view, null);
    }

    public final void d() {
        h hVar = this.f22459a;
        View view = hVar != null ? hVar.b : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view);
            }
            this.f22463f = view;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f22460c;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f22460c.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f22464g = textView2;
            if (textView2 != null) {
                this.f22467j = textView2.getMaxLines();
            }
            this.f22465h = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.f22463f;
            if (view2 != null) {
                removeView(view2);
                this.f22463f = null;
            }
            this.f22464g = null;
            this.f22465h = null;
        }
        boolean z = false;
        z = false;
        if (this.f22463f == null) {
            if (this.f22460c == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.google.android.material.h.design_layout_tab_icon, (ViewGroup) this, false);
                this.f22460c = imageView2;
                addView(imageView2, 0);
            }
            if (this.b == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.google.android.material.h.design_layout_tab_text, (ViewGroup) this, false);
                this.b = textView3;
                addView(textView3);
                this.f22467j = this.b.getMaxLines();
            }
            TextView textView4 = this.b;
            TabLayout tabLayout = this.f22468k;
            textView4.setTextAppearance(tabLayout.f22437h);
            ColorStateList colorStateList = tabLayout.f22438i;
            if (colorStateList != null) {
                this.b.setTextColor(colorStateList);
            }
            f(this.b, this.f22460c);
            b();
            ImageView imageView3 = this.f22460c;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new j(z ? 1 : 0, (View) imageView3, (Object) this));
            }
            TextView textView5 = this.b;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new j(z ? 1 : 0, (View) textView5, (Object) this));
            }
        } else {
            TextView textView6 = this.f22464g;
            if (textView6 != null || this.f22465h != null) {
                f(textView6, this.f22465h);
            }
        }
        if (hVar != null && !TextUtils.isEmpty(null)) {
            setContentDescription(null);
        }
        if (hVar != null) {
            TabLayout tabLayout2 = hVar.f22452c;
            if (tabLayout2 == null) {
                com.google.gson.internal.c.t("Tab not attached to a TabLayout");
                return;
            } else if (tabLayout2.getSelectedTabPosition() == hVar.f22451a) {
                z = true;
            }
        }
        setSelected(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f22466i;
        if ((drawable == null || !drawable.isStateful()) ? false : this.f22466i.setState(drawableState)) {
            invalidate();
            this.f22468k.invalidate();
        }
    }

    public final void e(Context context) {
        TabLayout tabLayout = this.f22468k;
        int i2 = tabLayout.p;
        if (i2 != 0) {
            Drawable drawableQ = com.bumptech.glide.e.q(context, i2);
            this.f22466i = drawableQ;
            if (drawableQ != null && drawableQ.isStateful()) {
                this.f22466i.setState(getDrawableState());
            }
        } else {
            this.f22466i = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (tabLayout.f22440k != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList = tabLayout.f22440k;
            int[] iArr = com.google.android.material.ripple.a.f22283c;
            int colorForState = colorStateList != null ? colorStateList.getColorForState(com.google.android.material.ripple.a.b, colorStateList.getDefaultColor()) : 0;
            int iE = androidx.core.graphics.b.e(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
            int[][] iArr2 = {iArr, StateSet.NOTHING};
            int colorForState2 = colorStateList != null ? colorStateList.getColorForState(com.google.android.material.ripple.a.f22282a, colorStateList.getDefaultColor()) : 0;
            ColorStateList colorStateList2 = new ColorStateList(iArr2, new int[]{iE, androidx.core.graphics.b.e(colorForState2, Math.min(Color.alpha(colorForState2) * 2, 255))});
            boolean z = tabLayout.C;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateList2, gradientDrawable3, z ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = x0.f10008a;
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void f(TextView textView, ImageView imageView) {
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(null);
        if (textView != null) {
            if (zIsEmpty) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            } else {
                textView.setText((CharSequence) null);
                this.f22459a.getClass();
                textView.setVisibility(0);
                setVisibility(0);
            }
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iP = (zIsEmpty || imageView.getVisibility() != 0) ? 0 : (int) com.facebook.appevents.c.p(getContext(), 8);
            if (this.f22468k.z) {
                if (iP != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iP);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iP != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iP;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        b0.Z(this, null);
    }

    public int getContentHeight() {
        View[] viewArr = {this.b, this.f22460c, this.f22463f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i2 = 0; i2 < 3; i2++) {
            View view = viewArr[i2];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.b, this.f22460c, this.f22463f};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i2 = 0; i2 < 3; i2++) {
            View view = viewArr[i2];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public h getTab() {
        return this.f22459a;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.f22462e;
        if (aVar != null && aVar.isVisible()) {
            CharSequence contentDescription = getContentDescription();
            StringBuilder sb = new StringBuilder();
            sb.append((Object) contentDescription);
            sb.append(", ");
            com.google.android.material.badge.a aVar2 = this.f22462e;
            BadgeDrawable$SavedState badgeDrawable$SavedState = aVar2.f21914h;
            String quantityString = null;
            if (aVar2.isVisible()) {
                if (!aVar2.d()) {
                    quantityString = badgeDrawable$SavedState.f21900f;
                } else if (badgeDrawable$SavedState.f21901g > 0 && (context = (Context) aVar2.f21908a.get()) != null) {
                    int iC = aVar2.c();
                    int i2 = aVar2.f21917k;
                    quantityString = iC <= i2 ? context.getResources().getQuantityString(badgeDrawable$SavedState.f21901g, aVar2.c(), Integer.valueOf(aVar2.c())) : context.getString(badgeDrawable$SavedState.f21902h, Integer.valueOf(i2));
                }
            }
            sb.append((Object) quantityString);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(isSelected(), 0, 1, this.f22459a.f22451a, 1).f6452a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) androidx.core.view.accessibility.b.f9870f.f9878a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.google.android.material.j.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        TabLayout tabLayout = this.f22468k;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i2 = View.MeasureSpec.makeMeasureSpec(tabLayout.q, Integer.MIN_VALUE);
        }
        super.onMeasure(i2, i3);
        if (this.b != null) {
            float f2 = tabLayout.n;
            int i4 = this.f22467j;
            ImageView imageView = this.f22460c;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.b;
                if (textView != null && textView.getLineCount() > 1) {
                    f2 = tabLayout.o;
                }
            } else {
                i4 = 1;
            }
            float textSize = this.b.getTextSize();
            int lineCount = this.b.getLineCount();
            int maxLines = this.b.getMaxLines();
            if (f2 != textSize || (maxLines >= 0 && i4 != maxLines)) {
                if (tabLayout.y == 1 && f2 > textSize && lineCount == 1) {
                    Layout layout = this.b.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f2 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.b.setTextSize(0, f2);
                this.b.setMaxLines(i4);
                super.onMeasure(i2, i3);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f22459a == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        this.f22459a.a();
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.b;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.f22460c;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.f22463f;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(h hVar) {
        if (hVar != this.f22459a) {
            this.f22459a = hVar;
            d();
        }
    }
}
