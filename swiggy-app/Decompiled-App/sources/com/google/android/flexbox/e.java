package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.grid.w;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends ViewGroup implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19989a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f19994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f19995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f20000m;
    public SparseIntArray n;
    public d o;
    public List p;
    public w q;

    public final void a(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) this.p.get(i2);
            for (int i3 = 0; i3 < bVar.f19978h; i3++) {
                int i4 = bVar.o + i3;
                View viewO = o(i4);
                if (viewO != null && viewO.getVisibility() != 8) {
                    FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                    if (p(i4, i3)) {
                        n(canvas, z ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).leftMargin) - this.f19999l, bVar.b, bVar.f19977g);
                    }
                    if (i3 == bVar.f19978h - 1 && (this.f19997j & 4) > 0) {
                        n(canvas, z ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).leftMargin) - this.f19999l : viewO.getRight() + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).rightMargin, bVar.b, bVar.f19977g);
                    }
                }
            }
            if (q(i2)) {
                m(canvas, paddingLeft, z2 ? bVar.f19974d : bVar.b - this.f19998k, iMax);
            }
            if (r(i2) && (this.f19996i & 4) > 0) {
                m(canvas, paddingLeft, z2 ? bVar.b - this.f19998k : bVar.f19974d, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        d dVar = this.o;
        SparseIntArray sparseIntArray = this.n;
        a aVar = dVar.f19985a;
        int flexItemCount = aVar.getFlexItemCount();
        ArrayList arrayListF = dVar.f(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.b = 1;
        } else {
            cVar.b = ((FlexItem) layoutParams).getOrder();
        }
        if (i2 == -1 || i2 == flexItemCount || i2 >= aVar.getFlexItemCount()) {
            cVar.f19984a = flexItemCount;
        } else {
            cVar.f19984a = i2;
            for (int i3 = i2; i3 < flexItemCount; i3++) {
                ((c) arrayListF.get(i3)).f19984a++;
            }
        }
        arrayListF.add(cVar);
        this.f20000m = d.r(flexItemCount + 1, arrayListF, sparseIntArray);
        super.addView(view, i2, layoutParams);
    }

    @Override // com.google.android.flexbox.a
    public final void b(View view, int i2, int i3, b bVar) {
        if (p(i2, i3)) {
            boolean zK = k();
            int i4 = bVar.f19975e;
            if (zK) {
                int i5 = this.f19999l;
                bVar.f19975e = i4 + i5;
                bVar.f19976f += i5;
            } else {
                int i6 = this.f19998k;
                bVar.f19975e = i4 + i6;
                bVar.f19976f += i6;
            }
        }
    }

    @Override // com.google.android.flexbox.a
    public final int c(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof FlexboxLayout$LayoutParams;
    }

    @Override // com.google.android.flexbox.a
    public final View d(int i2) {
        return getChildAt(i2);
    }

    @Override // com.google.android.flexbox.a
    public final int e(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.google.android.flexbox.a
    public final int g(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof FlexboxLayout$LayoutParams) {
            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) layoutParams;
            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams2 = new FlexboxLayout$LayoutParams(flexboxLayout$LayoutParams);
            flexboxLayout$LayoutParams2.f19953a = 1;
            flexboxLayout$LayoutParams2.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            flexboxLayout$LayoutParams2.f19954c = 1.0f;
            flexboxLayout$LayoutParams2.f19955d = -1;
            flexboxLayout$LayoutParams2.f19956e = -1.0f;
            flexboxLayout$LayoutParams2.f19957f = -1;
            flexboxLayout$LayoutParams2.f19958g = -1;
            flexboxLayout$LayoutParams2.f19959h = 16777215;
            flexboxLayout$LayoutParams2.f19960i = 16777215;
            flexboxLayout$LayoutParams2.f19953a = flexboxLayout$LayoutParams.f19953a;
            flexboxLayout$LayoutParams2.b = flexboxLayout$LayoutParams.b;
            flexboxLayout$LayoutParams2.f19954c = flexboxLayout$LayoutParams.f19954c;
            flexboxLayout$LayoutParams2.f19955d = flexboxLayout$LayoutParams.f19955d;
            flexboxLayout$LayoutParams2.f19956e = flexboxLayout$LayoutParams.f19956e;
            flexboxLayout$LayoutParams2.f19957f = flexboxLayout$LayoutParams.f19957f;
            flexboxLayout$LayoutParams2.f19958g = flexboxLayout$LayoutParams.f19958g;
            flexboxLayout$LayoutParams2.f19959h = flexboxLayout$LayoutParams.f19959h;
            flexboxLayout$LayoutParams2.f19960i = flexboxLayout$LayoutParams.f19960i;
            flexboxLayout$LayoutParams2.f19961j = flexboxLayout$LayoutParams.f19961j;
            return flexboxLayout$LayoutParams2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams3 = new FlexboxLayout$LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            flexboxLayout$LayoutParams3.f19953a = 1;
            flexboxLayout$LayoutParams3.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            flexboxLayout$LayoutParams3.f19954c = 1.0f;
            flexboxLayout$LayoutParams3.f19955d = -1;
            flexboxLayout$LayoutParams3.f19956e = -1.0f;
            flexboxLayout$LayoutParams3.f19957f = -1;
            flexboxLayout$LayoutParams3.f19958g = -1;
            flexboxLayout$LayoutParams3.f19959h = 16777215;
            flexboxLayout$LayoutParams3.f19960i = 16777215;
            return flexboxLayout$LayoutParams3;
        }
        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams4 = new FlexboxLayout$LayoutParams(layoutParams);
        flexboxLayout$LayoutParams4.f19953a = 1;
        flexboxLayout$LayoutParams4.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        flexboxLayout$LayoutParams4.f19954c = 1.0f;
        flexboxLayout$LayoutParams4.f19955d = -1;
        flexboxLayout$LayoutParams4.f19956e = -1.0f;
        flexboxLayout$LayoutParams4.f19957f = -1;
        flexboxLayout$LayoutParams4.f19958g = -1;
        flexboxLayout$LayoutParams4.f19959h = 16777215;
        flexboxLayout$LayoutParams4.f19960i = 16777215;
        return flexboxLayout$LayoutParams4;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.f19992e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.f19991d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f19994g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f19995h;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.f19989a;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.p.size());
        for (b bVar : this.p) {
            if (bVar.a() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<b> getFlexLinesInternal() {
        return this.p;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.f19990c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator it = this.p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((b) it.next()).f19975e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public int getMaxLine() {
        return this.f19993f;
    }

    public int getShowDividerHorizontal() {
        return this.f19996i;
    }

    public int getShowDividerVertical() {
        return this.f19997j;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.p.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) this.p.get(i3);
            if (q(i3)) {
                i2 += k() ? this.f19998k : this.f19999l;
            }
            if (r(i3)) {
                i2 += k() ? this.f19998k : this.f19999l;
            }
            i2 += bVar.f19977g;
        }
        return i2;
    }

    @Override // com.google.android.flexbox.a
    public final void h(b bVar) {
        if (k()) {
            if ((this.f19997j & 4) > 0) {
                int i2 = bVar.f19975e;
                int i3 = this.f19999l;
                bVar.f19975e = i2 + i3;
                bVar.f19976f += i3;
                return;
            }
            return;
        }
        if ((this.f19996i & 4) > 0) {
            int i4 = bVar.f19975e;
            int i5 = this.f19998k;
            bVar.f19975e = i4 + i5;
            bVar.f19976f += i5;
        }
    }

    @Override // com.google.android.flexbox.a
    public final View i(int i2) {
        return o(i2);
    }

    @Override // com.google.android.flexbox.a
    public final int j(View view, int i2, int i3) {
        int i4;
        int i5;
        if (k()) {
            i4 = p(i2, i3) ? this.f19999l : 0;
            if ((this.f19997j & 4) <= 0) {
                return i4;
            }
            i5 = this.f19999l;
        } else {
            i4 = p(i2, i3) ? this.f19998k : 0;
            if ((this.f19996i & 4) <= 0) {
                return i4;
            }
            i5 = this.f19998k;
        }
        return i4 + i5;
    }

    @Override // com.google.android.flexbox.a
    public final boolean k() {
        int i2 = this.f19989a;
        return i2 == 0 || i2 == 1;
    }

    public final void l(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) this.p.get(i2);
            for (int i3 = 0; i3 < bVar.f19978h; i3++) {
                int i4 = bVar.o + i3;
                View viewO = o(i4);
                if (viewO != null && viewO.getVisibility() != 8) {
                    FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                    if (p(i4, i3)) {
                        m(canvas, bVar.f19972a, z2 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin) - this.f19998k, bVar.f19977g);
                    }
                    if (i3 == bVar.f19978h - 1 && (this.f19996i & 4) > 0) {
                        m(canvas, bVar.f19972a, z2 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin) - this.f19998k : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin, bVar.f19977g);
                    }
                }
            }
            if (q(i2)) {
                n(canvas, z ? bVar.f19973c : bVar.f19972a - this.f19999l, paddingTop, iMax);
            }
            if (r(i2) && (this.f19997j & 4) > 0) {
                n(canvas, z ? bVar.f19972a - this.f19999l : bVar.f19973c, paddingTop, iMax);
            }
        }
    }

    public final void m(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.f19994g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, i4 + i2, this.f19998k + i3);
        this.f19994g.draw(canvas);
    }

    public final void n(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.f19995h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, this.f19999l + i2, i4 + i3);
        this.f19995h.draw(canvas);
    }

    public final View o(int i2) {
        if (i2 < 0) {
            return null;
        }
        int[] iArr = this.f20000m;
        if (i2 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f19995h == null && this.f19994g == null) {
            return;
        }
        if (this.f19996i == 0 && this.f19997j == 0) {
            return;
        }
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = getLayoutDirection();
        int i2 = this.f19989a;
        if (i2 == 0) {
            a(canvas, layoutDirection == 1, this.b == 2);
            return;
        }
        if (i2 == 1) {
            a(canvas, layoutDirection != 1, this.b == 2);
            return;
        }
        if (i2 == 2) {
            boolean z = layoutDirection == 1;
            if (this.b == 2) {
                z = !z;
            }
            l(canvas, z, false);
            return;
        }
        if (i2 != 3) {
            return;
        }
        boolean z2 = layoutDirection == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        l(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        WeakHashMap weakHashMap = x0.f10008a;
        int layoutDirection = getLayoutDirection();
        int i6 = this.f19989a;
        if (i6 == 0) {
            s(layoutDirection == 1, i2, i3, i4, i5);
            return;
        }
        if (i6 == 1) {
            s(layoutDirection != 1, i2, i3, i4, i5);
            return;
        }
        if (i6 == 2) {
            z2 = layoutDirection == 1;
            if (this.b == 2) {
                z2 = !z2;
            }
            t(i2, i3, i4, i5, z2, false);
            return;
        }
        if (i6 != 3) {
            com.facebook.appevents.h.e(this.f19989a, "Invalid flex direction is set: ");
            return;
        }
        z2 = layoutDirection == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        t(i2, i3, i4, i5, z2, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        w wVar = this.q;
        d dVar = this.o;
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        a aVar = dVar.f19985a;
        int flexItemCount = aVar.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.n;
            int flexItemCount2 = dVar.f19985a.getFlexItemCount();
            this.f20000m = d.r(flexItemCount2, dVar.f(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i4 = 0; i4 < flexItemCount; i4++) {
            View viewD = aVar.d(i4);
            if (viewD != null && ((FlexItem) viewD.getLayoutParams()).getOrder() != sparseIntArray.get(i4)) {
                SparseIntArray sparseIntArray3 = this.n;
                int flexItemCount3 = dVar.f19985a.getFlexItemCount();
                this.f20000m = d.r(flexItemCount3, dVar.f(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i5 = this.f19989a;
        if (i5 != 0 && i5 != 1) {
            if (i5 != 2 && i5 != 3) {
                com.facebook.appevents.h.e(this.f19989a, "Invalid value for the flex direction is set: ");
                return;
            }
            this.p.clear();
            wVar.b = null;
            wVar.f3871a = 0;
            this.o.b(this.q, i3, i2, Integer.MAX_VALUE, 0, -1, null);
            this.p = wVar.b;
            dVar.h(i2, i3, 0);
            dVar.g(i2, i3, getPaddingRight() + getPaddingLeft());
            dVar.u(0);
            u(this.f19989a, i2, i3, wVar.f3871a);
            return;
        }
        this.p.clear();
        wVar.b = null;
        wVar.f3871a = 0;
        this.o.b(this.q, i2, i3, Integer.MAX_VALUE, 0, -1, null);
        this.p = wVar.b;
        dVar.h(i2, i3, 0);
        if (this.f19991d == 3) {
            for (b bVar : this.p) {
                int iMax = Integer.MIN_VALUE;
                for (int i6 = 0; i6 < bVar.f19978h; i6++) {
                    View viewO = o(bVar.o + i6);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                        int i7 = this.b;
                        int i8 = bVar.f19982l;
                        iMax = i7 != 2 ? Math.max(iMax, viewO.getMeasuredHeight() + Math.max(i8 - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin) : Math.max(iMax, viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin + Math.max(viewO.getBaseline() + (i8 - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin));
                    }
                }
                bVar.f19977g = iMax;
            }
        }
        dVar.g(i2, i3, getPaddingBottom() + getPaddingTop());
        dVar.u(0);
        u(this.f19989a, i2, i3, wVar.f3871a);
    }

    public final boolean p(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View viewO = o(i2 - i4);
            if (viewO != null && viewO.getVisibility() != 8) {
                if (k()) {
                    return (this.f19997j & 2) != 0;
                }
                return (this.f19996i & 2) != 0;
            }
        }
        if (k()) {
            return (this.f19997j & 1) != 0;
        }
        return (this.f19996i & 1) != 0;
    }

    public final boolean q(int i2) {
        if (i2 >= 0 && i2 < this.p.size()) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (((b) this.p.get(i3)).a() > 0) {
                    if (k()) {
                        return (this.f19996i & 2) != 0;
                    }
                    return (this.f19997j & 2) != 0;
                }
            }
            if (k()) {
                return (this.f19996i & 1) != 0;
            }
            if ((this.f19997j & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(int i2) {
        if (i2 >= 0 && i2 < this.p.size()) {
            for (int i3 = i2 + 1; i3 < this.p.size(); i3++) {
                if (((b) this.p.get(i3)).a() > 0) {
                    return false;
                }
            }
            if (k()) {
                return (this.f19996i & 4) != 0;
            }
            if ((this.f19997j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01df  */
    public final void s(boolean z, int i2, int i3, int i4, int i5) {
        float measuredWidth;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        View viewO;
        boolean z2;
        int i8;
        int i9;
        float f4;
        float f5;
        int i10;
        float f6;
        int i11;
        View view;
        d dVar;
        b bVar;
        d dVar2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i4 - i2;
        int paddingBottom = (i5 - i3) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.p.size();
        for (int i13 = 0; i13 < size; i13++) {
            b bVar2 = (b) this.p.get(i13);
            if (q(i13)) {
                int i14 = this.f19998k;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = paddingBottom;
            int i16 = this.f19990c;
            char c2 = 4;
            int i17 = 2;
            boolean z3 = true;
            if (i16 == 0) {
                measuredWidth = paddingLeft;
                f2 = i12 - paddingRight;
            } else if (i16 != 1) {
                if (i16 == 2) {
                    int i18 = bVar2.f19975e;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f2 = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i16 == 3) {
                    measuredWidth = paddingLeft;
                    int iA = bVar2.a();
                    f3 = (i12 - bVar2.f19975e) / (iA != 1 ? iA - 1 : 1.0f);
                    f2 = i12 - paddingRight;
                } else if (i16 == 4) {
                    int iA2 = bVar2.a();
                    float f7 = iA2 != 0 ? (i12 - bVar2.f19975e) / iA2 : 0.0f;
                    float f8 = f7 / 2.0f;
                    measuredWidth = paddingLeft + f8;
                    float f9 = (i12 - paddingRight) - f8;
                    f3 = f7;
                    f2 = f9;
                } else {
                    if (i16 != 5) {
                        com.facebook.appevents.h.e(this.f19990c, "Invalid justifyContent is set: ");
                        return;
                    }
                    int iA3 = bVar2.a();
                    f3 = iA3 != 0 ? (i12 - bVar2.f19975e) / (iA3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f3;
                    f2 = (i12 - paddingRight) - f3;
                }
                fMax = Math.max(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i6 = 0;
                while (i6 < bVar2.f19978h) {
                    i7 = bVar2.o + i6;
                    viewO = o(i7);
                    char c3 = c2;
                    if (viewO != null) {
                        z2 = z3;
                        if (viewO.getVisibility() == 8) {
                            z2 = z2;
                        } else {
                            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                            f4 = measuredWidth + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).leftMargin;
                            f5 = f2 - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).rightMargin;
                            if (p(i7, i6)) {
                                int i19 = this.f19999l;
                                float f10 = i19;
                                f4 += f10;
                                f5 -= f10;
                                i10 = i19;
                            } else {
                                i10 = 0;
                            }
                            f6 = f5;
                            if (i6 == bVar2.f19978h - 1 || (this.f19997j & 4) <= 0) {
                                i11 = 0;
                            } else {
                                i11 = this.f19999l;
                            }
                            if (this.b == i17) {
                                i9 = i17;
                                dVar2 = this.o;
                                if (z) {
                                    view = viewO;
                                    dVar2.o(view, bVar2, Math.round(f6) - viewO.getMeasuredWidth(), i15 - viewO.getMeasuredHeight(), Math.round(f6), i15);
                                } else {
                                    view = viewO;
                                    dVar2.o(view, bVar2, Math.round(f4), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f4), i15);
                                }
                                i8 = i15;
                            } else {
                                i6 = i6;
                                view = viewO;
                                z2 = z2;
                                i9 = i17;
                                i8 = i15;
                                dVar = this.o;
                                if (z) {
                                    dVar.o(view, bVar2, Math.round(f6) - view.getMeasuredWidth(), paddingTop, Math.round(f6), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i20 = paddingTop;
                                    dVar.o(view, bVar2, Math.round(f4), i20, view.getMeasuredWidth() + Math.round(f4), view.getMeasuredHeight() + i20);
                                    paddingTop = i20;
                                }
                            }
                            measuredWidth = f4 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).rightMargin;
                            float measuredWidth2 = f6 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).leftMargin);
                            if (z) {
                                bVar = bVar2;
                                bVar.b(view, i11, 0, i10, 0);
                            } else {
                                bVar = bVar2;
                                bVar.b(view, i10, 0, i11, 0);
                            }
                            bVar2 = bVar;
                            f2 = measuredWidth2;
                        }
                        i6++;
                        c2 = c3;
                        i17 = i9;
                        z3 = z2;
                        i15 = i8;
                    } else {
                        z2 = z3;
                    }
                    i9 = i17;
                    i6 = i6;
                    i8 = i15;
                    i6++;
                    c2 = c3;
                    i17 = i9;
                    z3 = z2;
                    i15 = i8;
                }
                int i21 = bVar2.f19977g;
                paddingTop += i21;
                paddingBottom = i15 - i21;
            } else {
                int i22 = bVar2.f19975e;
                f2 = i22 - paddingLeft;
                measuredWidth = (i12 - i22) + paddingRight;
            }
            f3 = 0.0f;
            fMax = Math.max(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i6 = 0;
            while (i6 < bVar2.f19978h) {
                i7 = bVar2.o + i6;
                viewO = o(i7);
                char c4 = c2;
                if (viewO != null) {
                    z2 = z3;
                    if (viewO.getVisibility() == 8) {
                        z2 = z2;
                    } else {
                        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams2 = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                        f4 = measuredWidth + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).leftMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).rightMargin;
                        if (p(i7, i6)) {
                            int i110 = this.f19999l;
                            float f11 = i110;
                            f4 += f11;
                            f5 -= f11;
                            i10 = i110;
                        } else {
                            i10 = 0;
                        }
                        f6 = f5;
                        if (i6 == bVar2.f19978h - 1) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                        }
                        if (this.b == i17) {
                            i9 = i17;
                            dVar2 = this.o;
                            if (z) {
                                view = viewO;
                                dVar2.o(view, bVar2, Math.round(f6) - viewO.getMeasuredWidth(), i15 - viewO.getMeasuredHeight(), Math.round(f6), i15);
                            } else {
                                view = viewO;
                                dVar2.o(view, bVar2, Math.round(f4), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f4), i15);
                            }
                            i8 = i15;
                        } else {
                            i6 = i6;
                            view = viewO;
                            z2 = z2;
                            i9 = i17;
                            i8 = i15;
                            dVar = this.o;
                            if (z) {
                                dVar.o(view, bVar2, Math.round(f6) - view.getMeasuredWidth(), paddingTop, Math.round(f6), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i23 = paddingTop;
                                dVar.o(view, bVar2, Math.round(f4), i23, view.getMeasuredWidth() + Math.round(f4), view.getMeasuredHeight() + i23);
                                paddingTop = i23;
                            }
                        }
                        measuredWidth = f4 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).rightMargin;
                        float measuredWidth3 = f6 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).leftMargin);
                        if (z) {
                            bVar = bVar2;
                            bVar.b(view, i11, 0, i10, 0);
                        } else {
                            bVar = bVar2;
                            bVar.b(view, i10, 0, i11, 0);
                        }
                        bVar2 = bVar;
                        f2 = measuredWidth3;
                    }
                    i6++;
                    c2 = c4;
                    i17 = i9;
                    z3 = z2;
                    i15 = i8;
                } else {
                    z2 = z3;
                }
                i9 = i17;
                i6 = i6;
                i8 = i15;
                i6++;
                c2 = c4;
                i17 = i9;
                z3 = z2;
                i15 = i8;
            }
            int i24 = bVar2.f19977g;
            paddingTop += i24;
            paddingBottom = i15 - i24;
        }
    }

    public void setAlignContent(int i2) {
        if (this.f19992e != i2) {
            this.f19992e = i2;
            requestLayout();
        }
    }

    public void setAlignItems(int i2) {
        if (this.f19991d != i2) {
            this.f19991d = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f19994g) {
            return;
        }
        this.f19994g = drawable;
        if (drawable != null) {
            this.f19998k = drawable.getIntrinsicHeight();
        } else {
            this.f19998k = 0;
        }
        if (this.f19994g == null && this.f19995h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f19995h) {
            return;
        }
        this.f19995h = drawable;
        if (drawable != null) {
            this.f19999l = drawable.getIntrinsicWidth();
        } else {
            this.f19999l = 0;
        }
        if (this.f19994g == null && this.f19995h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i2) {
        if (this.f19989a != i2) {
            this.f19989a = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<b> list) {
        this.p = list;
    }

    public void setFlexWrap(int i2) {
        if (this.b != i2) {
            this.b = i2;
            requestLayout();
        }
    }

    public void setJustifyContent(int i2) {
        if (this.f19990c != i2) {
            this.f19990c = i2;
            requestLayout();
        }
    }

    public void setMaxLine(int i2) {
        if (this.f19993f != i2) {
            this.f19993f = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.f19996i) {
            this.f19996i = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.f19997j) {
            this.f19997j = i2;
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x015c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    public final void t(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        float measuredHeight;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        int i8;
        View viewO;
        char c2;
        int i9;
        int i10;
        float f4;
        float f5;
        int i11;
        float f6;
        int i12;
        d dVar;
        b bVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i5 - i3;
        int i14 = (i4 - i2) - paddingRight;
        int size = this.p.size();
        for (int i15 = 0; i15 < size; i15++) {
            b bVar2 = (b) this.p.get(i15);
            if (q(i15)) {
                int i16 = this.f19999l;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = i14;
            int i18 = this.f19990c;
            char c3 = 4;
            int i19 = 1;
            if (i18 == 0) {
                measuredHeight = paddingTop;
                f2 = i13 - paddingBottom;
            } else if (i18 != 1) {
                if (i18 == 2) {
                    float f7 = (i13 - bVar2.f19975e) / 2.0f;
                    measuredHeight = paddingTop + f7;
                    f2 = (i13 - paddingBottom) - f7;
                } else if (i18 == 3) {
                    measuredHeight = paddingTop;
                    int iA = bVar2.a();
                    f3 = (i13 - bVar2.f19975e) / (iA != 1 ? iA - 1 : 1.0f);
                    f2 = i13 - paddingBottom;
                } else if (i18 == 4) {
                    int iA2 = bVar2.a();
                    f3 = iA2 != 0 ? (i13 - bVar2.f19975e) / iA2 : 0.0f;
                    float f8 = f3 / 2.0f;
                    measuredHeight = paddingTop + f8;
                    f2 = (i13 - paddingBottom) - f8;
                } else {
                    if (i18 != 5) {
                        com.facebook.appevents.h.e(this.f19990c, "Invalid justifyContent is set: ");
                        return;
                    }
                    int iA3 = bVar2.a();
                    f3 = iA3 != 0 ? (i13 - bVar2.f19975e) / (iA3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f3;
                    f2 = (i13 - paddingBottom) - f3;
                }
                fMax = Math.max(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i6 = 0;
                while (i6 < bVar2.f19978h) {
                    i7 = bVar2.o + i6;
                    i8 = i19;
                    viewO = o(i7);
                    if (viewO != null) {
                        c2 = c3;
                        if (viewO.getVisibility() == 8) {
                            FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                            f4 = measuredHeight + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin;
                            f5 = f2 - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin;
                            if (p(i7, i6)) {
                                i11 = this.f19998k;
                                float f9 = i11;
                                f4 += f9;
                                f5 -= f9;
                            } else {
                                i11 = 0;
                            }
                            f6 = f5;
                            if (i6 == bVar2.f19978h - i8 || (this.f19996i & 4) <= 0) {
                                i12 = 0;
                            } else {
                                i12 = this.f19998k;
                            }
                            i10 = i6;
                            dVar = this.o;
                            if (z) {
                                if (z2) {
                                    dVar.p(viewO, bVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f6) - viewO.getMeasuredHeight(), i17, Math.round(f6));
                                } else {
                                    dVar.p(viewO, bVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f4), i17, viewO.getMeasuredHeight() + Math.round(f4));
                                }
                                i9 = i17;
                            } else {
                                i10 = i10;
                                i8 = i8;
                                i9 = i17;
                                if (z2) {
                                    dVar.p(viewO, bVar2, false, paddingLeft, Math.round(f6) - viewO.getMeasuredHeight(), viewO.getMeasuredWidth() + paddingLeft, Math.round(f6));
                                } else {
                                    int i20 = paddingLeft;
                                    dVar.p(viewO, bVar2, false, i20, Math.round(f4), viewO.getMeasuredWidth() + i20, viewO.getMeasuredHeight() + Math.round(f4));
                                    paddingLeft = i20;
                                }
                            }
                            measuredHeight = f4 + viewO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).bottomMargin;
                            float measuredHeight2 = f6 - ((viewO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams).topMargin);
                            if (z2) {
                                bVar = bVar2;
                                bVar.b(viewO, 0, i12, 0, i11);
                            } else {
                                bVar = bVar2;
                                bVar.b(viewO, 0, i11, 0, i12);
                            }
                            bVar2 = bVar;
                            f2 = measuredHeight2;
                        }
                        i6 = i10 + 1;
                        c3 = c2;
                        i19 = i8;
                        i17 = i9;
                    } else {
                        c2 = c3;
                    }
                    i10 = i6;
                    i8 = i8;
                    i9 = i17;
                    i6 = i10 + 1;
                    c3 = c2;
                    i19 = i8;
                    i17 = i9;
                }
                int i21 = bVar2.f19977g;
                paddingLeft += i21;
                i14 = i17 - i21;
            } else {
                int i22 = bVar2.f19975e;
                f2 = i22 - paddingTop;
                measuredHeight = (i13 - i22) + paddingBottom;
            }
            f3 = 0.0f;
            fMax = Math.max(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i6 = 0;
            while (i6 < bVar2.f19978h) {
                i7 = bVar2.o + i6;
                i8 = i19;
                viewO = o(i7);
                if (viewO != null) {
                    c2 = c3;
                    if (viewO.getVisibility() == 8) {
                        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams2 = (FlexboxLayout$LayoutParams) viewO.getLayoutParams();
                        f4 = measuredHeight + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).topMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).bottomMargin;
                        if (p(i7, i6)) {
                            i11 = this.f19998k;
                            float f10 = i11;
                            f4 += f10;
                            f5 -= f10;
                        } else {
                            i11 = 0;
                        }
                        f6 = f5;
                        if (i6 == bVar2.f19978h - i8) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                        i10 = i6;
                        dVar = this.o;
                        if (z) {
                            if (z2) {
                                dVar.p(viewO, bVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f6) - viewO.getMeasuredHeight(), i17, Math.round(f6));
                            } else {
                                dVar.p(viewO, bVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f4), i17, viewO.getMeasuredHeight() + Math.round(f4));
                            }
                            i9 = i17;
                        } else {
                            i10 = i10;
                            i8 = i8;
                            i9 = i17;
                            if (z2) {
                                dVar.p(viewO, bVar2, false, paddingLeft, Math.round(f6) - viewO.getMeasuredHeight(), viewO.getMeasuredWidth() + paddingLeft, Math.round(f6));
                            } else {
                                int i23 = paddingLeft;
                                dVar.p(viewO, bVar2, false, i23, Math.round(f4), viewO.getMeasuredWidth() + i23, viewO.getMeasuredHeight() + Math.round(f4));
                                paddingLeft = i23;
                            }
                        }
                        measuredHeight = f4 + viewO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).bottomMargin;
                        float measuredHeight3 = f6 - ((viewO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) flexboxLayout$LayoutParams2).topMargin);
                        if (z2) {
                            bVar = bVar2;
                            bVar.b(viewO, 0, i12, 0, i11);
                        } else {
                            bVar = bVar2;
                            bVar.b(viewO, 0, i11, 0, i12);
                        }
                        bVar2 = bVar;
                        f2 = measuredHeight3;
                    }
                    i6 = i10 + 1;
                    c3 = c2;
                    i19 = i8;
                    i17 = i9;
                } else {
                    c2 = c3;
                }
                i10 = i6;
                i8 = i8;
                i9 = i17;
                i6 = i10 + 1;
                c3 = c2;
                i19 = i8;
                i17 = i9;
            }
            int i24 = bVar2.f19977g;
            paddingLeft += i24;
            i14 = i17 - i24;
        }
    }

    public final void u(int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i2 != 2 && i2 != 3) {
                com.google.gson.internal.c.t(l.i(i2, "Invalid flex direction: "));
                return;
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i3, i5);
        } else if (mode != 1073741824) {
            defpackage.e.f(l.i(mode, "Unknown width mode is set: "));
            return;
        } else {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i4, i5);
        } else if (mode2 != 1073741824) {
            defpackage.e.f(l.i(mode2, "Unknown height mode is set: "));
            return;
        } else {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.google.android.flexbox.a
    public final void f(View view, int i2) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        FlexboxLayout$LayoutParams flexboxLayout$LayoutParams = new FlexboxLayout$LayoutParams(context, attributeSet);
        flexboxLayout$LayoutParams.f19953a = 1;
        flexboxLayout$LayoutParams.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        flexboxLayout$LayoutParams.f19954c = 1.0f;
        flexboxLayout$LayoutParams.f19955d = -1;
        flexboxLayout$LayoutParams.f19956e = -1.0f;
        flexboxLayout$LayoutParams.f19957f = -1;
        flexboxLayout$LayoutParams.f19958g = -1;
        flexboxLayout$LayoutParams.f19959h = 16777215;
        flexboxLayout$LayoutParams.f19960i = 16777215;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.FlexboxLayout_Layout);
        flexboxLayout$LayoutParams.f19953a = typedArrayObtainStyledAttributes.getInt(j.FlexboxLayout_Layout_layout_order, 1);
        flexboxLayout$LayoutParams.b = typedArrayObtainStyledAttributes.getFloat(j.FlexboxLayout_Layout_layout_flexGrow, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        flexboxLayout$LayoutParams.f19954c = typedArrayObtainStyledAttributes.getFloat(j.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
        flexboxLayout$LayoutParams.f19955d = typedArrayObtainStyledAttributes.getInt(j.FlexboxLayout_Layout_layout_alignSelf, -1);
        flexboxLayout$LayoutParams.f19956e = typedArrayObtainStyledAttributes.getFraction(j.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
        flexboxLayout$LayoutParams.f19957f = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FlexboxLayout_Layout_layout_minWidth, -1);
        flexboxLayout$LayoutParams.f19958g = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FlexboxLayout_Layout_layout_minHeight, -1);
        flexboxLayout$LayoutParams.f19959h = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FlexboxLayout_Layout_layout_maxWidth, 16777215);
        flexboxLayout$LayoutParams.f19960i = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FlexboxLayout_Layout_layout_maxHeight, 16777215);
        flexboxLayout$LayoutParams.f19961j = typedArrayObtainStyledAttributes.getBoolean(j.FlexboxLayout_Layout_layout_wrapBefore, false);
        typedArrayObtainStyledAttributes.recycle();
        return flexboxLayout$LayoutParams;
    }
}
