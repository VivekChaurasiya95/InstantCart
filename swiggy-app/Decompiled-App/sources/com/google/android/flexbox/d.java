package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.grid.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f19985a;
    public boolean[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f19986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f19987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f19988e;

    public d(a aVar) {
        this.f19985a = aVar;
    }

    public static ArrayList e(int i2, int i3, List list) {
        int i4 = (i2 - i3) / 2;
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.f19977g = i4;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add((b) list.get(i5));
            if (i5 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i2, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i4 = cVar.f19984a;
            iArr[i3] = i4;
            sparseIntArray.append(i4, cVar.b);
            i3++;
        }
        return iArr;
    }

    public final void a(List list, b bVar, int i2, int i3) {
        bVar.f19983m = i3;
        this.f19985a.h(bVar);
        bVar.p = i2;
        list.add(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    public final void b(w wVar, int i2, int i3, int i4, int i5, int i6, List list) {
        int iE;
        FlexItem flexItem;
        int i7;
        boolean z;
        int i8 = i2;
        a aVar = this.f19985a;
        boolean zK = aVar.k();
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        List arrayList = list == null ? new ArrayList() : list;
        wVar.b = arrayList;
        boolean z2 = i6 == -1;
        int paddingStart = zK ? aVar.getPaddingStart() : aVar.getPaddingTop();
        int paddingEnd = zK ? aVar.getPaddingEnd() : aVar.getPaddingBottom();
        int paddingTop = zK ? aVar.getPaddingTop() : aVar.getPaddingStart();
        int paddingBottom = zK ? aVar.getPaddingBottom() : aVar.getPaddingEnd();
        b bVar = new b();
        int i9 = i5;
        int i10 = 1;
        bVar.o = i9;
        int i11 = paddingStart + paddingEnd;
        bVar.f19975e = i11;
        int flexItemCount = aVar.getFlexItemCount();
        boolean z3 = z2;
        int i12 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i13 = 0;
        int i14 = 0;
        while (i9 < flexItemCount) {
            int i15 = flexItemCount;
            View viewI = aVar.i(i9);
            if (viewI != null) {
                if (viewI.getVisibility() == 8) {
                    bVar.f19979i++;
                    bVar.f19978h++;
                    if (i9 == i15 - 1 && bVar.a() != 0) {
                        a(arrayList, bVar, i9, i13);
                    }
                } else {
                    if (viewI instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewI;
                        FlexItem flexItem2 = (FlexItem) compoundButton.getLayoutParams();
                        int iV = flexItem2.v();
                        int iJ1 = flexItem2.j1();
                        Drawable buttonDrawable = compoundButton.getButtonDrawable();
                        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
                        int minimumHeight = buttonDrawable == null ? 0 : buttonDrawable.getMinimumHeight();
                        if (iV == -1) {
                            iV = minimumWidth;
                        }
                        flexItem2.D0(iV);
                        if (iJ1 == -1) {
                            iJ1 = minimumHeight;
                        }
                        flexItem2.S(iJ1);
                    }
                    FlexItem flexItem3 = (FlexItem) viewI.getLayoutParams();
                    if (flexItem3.k() == 4) {
                        bVar.n.add(Integer.valueOf(i9));
                    }
                    int width = zK ? flexItem3.getWidth() : flexItem3.getHeight();
                    if (flexItem3.X() != -1.0f && mode == 1073741824) {
                        width = Math.round(size * flexItem3.X());
                    }
                    if (zK) {
                        iE = aVar.c(i8, i11 + flexItem3.H0() + flexItem3.g1(), width);
                        int iE2 = aVar.e(i3, paddingTop + paddingBottom + flexItem3.P() + flexItem3.E0() + i13, flexItem3.getHeight());
                        viewI.measure(iE, iE2);
                        v(i9, iE, iE2, viewI);
                    } else {
                        int iC = aVar.c(i3, paddingTop + paddingBottom + flexItem3.H0() + flexItem3.g1() + i13, flexItem3.getWidth());
                        iE = aVar.e(i8, i11 + flexItem3.P() + flexItem3.E0(), width);
                        viewI.measure(iC, iE);
                        v(i9, iC, iE, viewI);
                    }
                    aVar.f(viewI, i9);
                    c(viewI, i9);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewI.getMeasuredState());
                    int i16 = bVar.f19975e;
                    int measuredWidth = (zK ? viewI.getMeasuredWidth() : viewI.getMeasuredHeight()) + (zK ? flexItem3.H0() : flexItem3.P()) + (zK ? flexItem3.g1() : flexItem3.E0());
                    int size2 = arrayList.size();
                    if (aVar.getFlexWrap() != 0) {
                        if (flexItem3.b0()) {
                            flexItem = flexItem3;
                        } else {
                            if (mode == 0) {
                                flexItem = flexItem3;
                            } else {
                                flexItem = flexItem3;
                                int maxLine = aVar.getMaxLine();
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    int iJ = aVar.j(viewI, i9, i14);
                                    if (iJ > 0) {
                                        measuredWidth += iJ;
                                    }
                                    if (size < i16 + measuredWidth) {
                                    }
                                }
                            }
                            i11 = i11;
                            arrayList = arrayList;
                            bVar.f19978h += i10;
                            i14++;
                            i7 = i12;
                        }
                        if (bVar.a() > 0) {
                            arrayList = arrayList;
                            a(arrayList, bVar, i9 > 0 ? i9 - 1 : 0, i13);
                            i13 += bVar.f19977g;
                        } else {
                            arrayList = arrayList;
                        }
                        if (zK) {
                            if (flexItem.getHeight() == -1) {
                                viewI.measure(iE, aVar.e(i3, aVar.getPaddingBottom() + aVar.getPaddingTop() + flexItem.P() + flexItem.E0() + i13, flexItem.getHeight()));
                                c(viewI, i9);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            viewI.measure(aVar.c(i3, aVar.getPaddingRight() + aVar.getPaddingLeft() + flexItem.H0() + flexItem.g1() + i13, flexItem.getWidth()), iE);
                            c(viewI, i9);
                        }
                        bVar = new b();
                        bVar.f19978h = i10;
                        i11 = i11;
                        bVar.f19975e = i11;
                        bVar.o = i9;
                        i7 = Integer.MIN_VALUE;
                        i14 = 0;
                    } else {
                        flexItem = flexItem3;
                        i11 = i11;
                        arrayList = arrayList;
                        bVar.f19978h += i10;
                        i14++;
                        i7 = i12;
                    }
                    bVar.q |= flexItem.U() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    bVar.r |= flexItem.q() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    int[] iArr = this.f19986c;
                    if (iArr != null) {
                        iArr[i9] = arrayList.size();
                    }
                    bVar.f19975e = (zK ? viewI.getMeasuredWidth() : viewI.getMeasuredHeight()) + (zK ? flexItem.H0() : flexItem.P()) + (zK ? flexItem.g1() : flexItem.E0()) + bVar.f19975e;
                    bVar.f19980j += flexItem.U();
                    bVar.f19981k += flexItem.q();
                    aVar.b(viewI, i9, i14, bVar);
                    int iMax = Math.max(i7, aVar.g(viewI) + (zK ? viewI.getMeasuredHeight() : viewI.getMeasuredWidth()) + (zK ? flexItem.P() : flexItem.H0()) + (zK ? flexItem.E0() : flexItem.g1()));
                    bVar.f19977g = Math.max(bVar.f19977g, iMax);
                    if (zK) {
                        int flexWrap = aVar.getFlexWrap();
                        int i17 = bVar.f19982l;
                        i12 = iMax;
                        if (flexWrap != 2) {
                            bVar.f19982l = Math.max(i17, viewI.getBaseline() + flexItem.P());
                        } else {
                            bVar.f19982l = Math.max(i17, (viewI.getMeasuredHeight() - viewI.getBaseline()) + flexItem.E0());
                        }
                    } else {
                        i12 = iMax;
                    }
                    if (i9 == i15 - 1 && bVar.a() != 0) {
                        a(arrayList, bVar, i9, i13);
                        i13 += bVar.f19977g;
                    }
                    if (i6 != -1 && arrayList.size() > 0) {
                        if (((b) l.h(1, arrayList)).p >= i6 && i9 >= i6 && !z3) {
                            i13 = -bVar.f19977g;
                            z = true;
                        }
                        if (i13 > i4 && z) {
                            break;
                        }
                    }
                    z = z3;
                    if (i13 > i4) {
                        continue;
                    }
                }
                i9++;
                i8 = i2;
                z3 = z;
                flexItemCount = i15;
                i10 = 1;
            } else if (i9 == i15 - 1 && bVar.a() != 0) {
                a(arrayList, bVar, i9, i13);
            }
            z = z3;
            i9++;
            i8 = i2;
            z3 = z;
            flexItemCount = i15;
            i10 = 1;
        }
        wVar.f3871a = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(View view, int i2) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth >= flexItem.v()) {
            if (measuredWidth > flexItem.g0()) {
                measuredWidth = flexItem.g0();
            } else {
                z = false;
            }
            if (measuredHeight < flexItem.j1()) {
                measuredHeight = flexItem.j1();
            } else if (measuredHeight > flexItem.n1()) {
                measuredHeight = flexItem.n1();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f19985a.f(view, i2);
            }
        }
        measuredWidth = flexItem.v();
        z = true;
        if (measuredHeight < flexItem.j1()) {
            measuredHeight = flexItem.j1();
        } else if (measuredHeight > flexItem.n1()) {
            measuredHeight = flexItem.n1();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(i2, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f19985a.f(view, i2);
        }
    }

    public final void d(int i2, List list) {
        int i3 = this.f19986c[i2];
        if (i3 == -1) {
            i3 = 0;
        }
        if (list.size() > i3) {
            list.subList(i3, list.size()).clear();
        }
        int[] iArr = this.f19986c;
        int length = iArr.length - 1;
        if (i2 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i2, length, -1);
        }
        long[] jArr = this.f19987d;
        int length2 = jArr.length - 1;
        if (i2 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i2, length2, 0L);
        }
    }

    public final ArrayList f(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            FlexItem flexItem = (FlexItem) this.f19985a.d(i3).getLayoutParams();
            c cVar = new c();
            cVar.b = flexItem.getOrder();
            cVar.f19984a = i3;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final void g(int i2, int i3, int i4) {
        int mode;
        int size;
        a aVar = this.f19985a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            mode = mode2;
            size = size2;
        } else if (flexDirection != 2 && flexDirection != 3) {
            com.google.gson.internal.c.t(l.i(flexDirection, "Invalid flex direction: "));
            return;
        } else {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        }
        List<b> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i4;
            int i5 = 0;
            if (flexLinesInternal.size() == 1) {
                ((b) flexLinesInternal.get(0)).f19977g = size - i4;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    b bVar = new b();
                    bVar.f19977g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i5 < size4) {
                        arrayList.add((b) flexLinesInternal.get(i5));
                        if (i5 != flexLinesInternal.size() - 1) {
                            b bVar2 = new b();
                            if (i5 == flexLinesInternal.size() - 2) {
                                bVar2.f19977g = Math.round(f2 + size3);
                                f2 = 0.0f;
                            } else {
                                bVar2.f19977g = Math.round(size3);
                            }
                            int i6 = bVar2.f19977g;
                            float f3 = (size3 - i6) + f2;
                            if (f3 > 1.0f) {
                                bVar2.f19977g = i6 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                bVar2.f19977g = i6 - 1;
                                f3 += 1.0f;
                            }
                            f2 = f3;
                            arrayList.add(bVar2);
                        }
                        i5++;
                    }
                    aVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    b bVar3 = new b();
                    bVar3.f19977g = size5;
                    for (b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    aVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i5 < size7) {
                        b bVar5 = (b) flexLinesInternal.get(i5);
                        float f5 = bVar5.f19977g + size6;
                        if (i5 == flexLinesInternal.size() - 1) {
                            f5 += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(f5);
                        float f6 = (f5 - iRound) + f4;
                        if (f6 > 1.0f) {
                            iRound++;
                            f6 -= 1.0f;
                        } else if (f6 < -1.0f) {
                            iRound--;
                            f6 += 1.0f;
                        }
                        f4 = f6;
                        bVar5.f19977g = iRound;
                        i5++;
                    }
                }
            }
        }
    }

    public final void h(int i2, int i3, int i4) {
        int size;
        int paddingLeft;
        int paddingRight;
        d dVar;
        int i5;
        int i6;
        a aVar = this.f19985a;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i4 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            int largestMainSize = aVar.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                com.google.gson.internal.c.t(l.i(flexDirection, "Invalid flex direction: "));
                return;
            }
            int mode2 = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            if (mode2 != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        }
        int i7 = paddingRight + paddingLeft;
        int i8 = size;
        int[] iArr = this.f19986c;
        int i9 = iArr != null ? iArr[i4] : 0;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i9 < size2) {
            b bVar = (b) flexLinesInternal.get(i9);
            int i10 = bVar.f19975e;
            if (i10 >= i8 || !bVar.q) {
                dVar = this;
                i5 = i2;
                i6 = i3;
                if (i10 > i8 && bVar.r) {
                    dVar.q(i5, i6, bVar, i8, i7, false);
                }
            } else {
                dVar = this;
                i5 = i2;
                i6 = i3;
                dVar.l(i5, i6, bVar, i8, i7, false);
            }
            i9++;
            this = dVar;
            i2 = i5;
            i3 = i6;
        }
    }

    public final void i(int i2) {
        int[] iArr = this.f19986c;
        if (iArr == null) {
            this.f19986c = new int[Math.max(i2, 10)];
        } else if (iArr.length < i2) {
            this.f19986c = Arrays.copyOf(this.f19986c, Math.max(iArr.length * 2, i2));
        }
    }

    public final void j(int i2) {
        long[] jArr = this.f19987d;
        if (jArr == null) {
            this.f19987d = new long[Math.max(i2, 10)];
        } else if (jArr.length < i2) {
            this.f19987d = Arrays.copyOf(this.f19987d, Math.max(jArr.length * 2, i2));
        }
    }

    public final void k(int i2) {
        long[] jArr = this.f19988e;
        if (jArr == null) {
            this.f19988e = new long[Math.max(i2, 10)];
        } else if (jArr.length < i2) {
            this.f19988e = Arrays.copyOf(this.f19988e, Math.max(jArr.length * 2, i2));
        }
    }

    public final void l(int i2, int i3, b bVar, int i4, int i5, boolean z) {
        int i6;
        float f2;
        float f3;
        boolean z2;
        int i7;
        int iMax;
        double d2;
        boolean z3;
        double d3;
        float f4 = bVar.f19980j;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || i4 < (i6 = bVar.f19975e)) {
            return;
        }
        float f6 = (i4 - i6) / f4;
        bVar.f19975e = i5 + bVar.f19976f;
        if (!z) {
            bVar.f19977g = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z4 = false;
        int i9 = 0;
        float f7 = 0.0f;
        while (i8 < bVar.f19978h) {
            int i10 = bVar.o + i8;
            a aVar = this.f19985a;
            View viewI = aVar.i(i10);
            if (viewI == null || viewI.getVisibility() == 8) {
                f2 = f5;
                i6 = i6;
                f3 = f6;
                z2 = z4;
                i7 = i8;
            } else {
                FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                f2 = f5;
                if (flexDirection == 0 || flexDirection == 1) {
                    i6 = i6;
                    float f8 = f6;
                    z2 = z4;
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f19988e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i10];
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f19988e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i10] >> 32);
                    }
                    if (this.b[i10] || flexItem.U() <= f2) {
                        i7 = i8;
                        f3 = f8;
                    } else {
                        float fU = (f8 * flexItem.U()) + measuredWidth;
                        if (i8 == bVar.f19978h - 1) {
                            fU += f7;
                            f7 = f2;
                        }
                        int iRound = Math.round(fU);
                        if (iRound > flexItem.g0()) {
                            iRound = flexItem.g0();
                            this.b[i10] = true;
                            bVar.f19980j -= flexItem.U();
                            z2 = true;
                            i7 = i8;
                            f3 = f8;
                        } else {
                            float f9 = (fU - iRound) + f7;
                            i7 = i8;
                            f3 = f8;
                            double d4 = f9;
                            if (d4 > 1.0d) {
                                iRound++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound--;
                                d2 = d4 + 1.0d;
                            } else {
                                f7 = f9;
                            }
                            f7 = (float) d2;
                        }
                        int iM = m(i3, flexItem, bVar.f19983m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        v(i10, iMakeMeasureSpec, iM, viewI);
                        aVar.f(viewI, i10);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, aVar.g(viewI) + measuredHeight + flexItem.P() + flexItem.E0());
                    bVar.f19975e = measuredWidth + flexItem.H0() + flexItem.g1() + bVar.f19975e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f19988e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i10] >> 32);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f19988e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i10];
                    }
                    if (this.b[i10] || flexItem.U() <= f2) {
                        i6 = i6;
                        z3 = z4;
                    } else {
                        float fU2 = (flexItem.U() * f6) + measuredHeight3;
                        if (i8 == bVar.f19978h - 1) {
                            fU2 += f7;
                            f7 = f2;
                        }
                        int iRound2 = Math.round(fU2);
                        if (iRound2 > flexItem.n1()) {
                            iRound2 = flexItem.n1();
                            this.b[i10] = true;
                            bVar.f19980j -= flexItem.U();
                            z3 = true;
                        } else {
                            float f10 = (fU2 - iRound2) + f7;
                            double d5 = f10;
                            if (d5 > 1.0d) {
                                iRound2++;
                                d3 = d5 - 1.0d;
                            } else {
                                if (d5 < -1.0d) {
                                    iRound2--;
                                    d3 = d5 + 1.0d;
                                } else {
                                    f7 = f10;
                                }
                                z3 = z4;
                            }
                            f7 = (float) d3;
                            z3 = z4;
                        }
                        int iN = n(i2, flexItem, bVar.f19983m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewI.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        v(i10, iN, iMakeMeasureSpec2, viewI);
                        aVar.f(viewI, i10);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, aVar.g(viewI) + measuredWidth3 + flexItem.H0() + flexItem.g1());
                    bVar.f19975e = measuredHeight3 + flexItem.P() + flexItem.E0() + bVar.f19975e;
                    f3 = f6;
                    z2 = z3;
                    i7 = i8;
                }
                bVar.f19977g = Math.max(bVar.f19977g, iMax);
                i9 = iMax;
            }
            i8 = i7 + 1;
            f6 = f3;
            f5 = f2;
            i6 = i6;
            z4 = z2;
        }
        int i11 = i6;
        if (!z4 || i11 == bVar.f19975e) {
            return;
        }
        l(i2, i3, bVar, i4, i5, true);
    }

    public final int m(int i2, FlexItem flexItem, int i3) {
        a aVar = this.f19985a;
        int iE = aVar.e(i2, aVar.getPaddingBottom() + aVar.getPaddingTop() + flexItem.P() + flexItem.E0() + i3, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iE);
        if (size > flexItem.n1()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.n1(), View.MeasureSpec.getMode(iE));
        }
        return size < flexItem.j1() ? View.MeasureSpec.makeMeasureSpec(flexItem.j1(), View.MeasureSpec.getMode(iE)) : iE;
    }

    public final int n(int i2, FlexItem flexItem, int i3) {
        a aVar = this.f19985a;
        int iC = aVar.c(i2, aVar.getPaddingRight() + aVar.getPaddingLeft() + flexItem.H0() + flexItem.g1() + i3, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iC);
        if (size > flexItem.g0()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.g0(), View.MeasureSpec.getMode(iC));
        }
        return size < flexItem.v() ? View.MeasureSpec.makeMeasureSpec(flexItem.v(), View.MeasureSpec.getMode(iC)) : iC;
    }

    public final void o(View view, b bVar, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        a aVar = this.f19985a;
        int alignItems = aVar.getAlignItems();
        if (flexItem.k() != -1) {
            alignItems = flexItem.k();
        }
        int i6 = bVar.f19977g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (aVar.getFlexWrap() != 2) {
                    int i7 = i3 + i6;
                    view.layout(i2, (i7 - view.getMeasuredHeight()) - flexItem.E0(), i4, i7 - flexItem.E0());
                    return;
                } else {
                    view.layout(i2, view.getMeasuredHeight() + (i3 - i6) + flexItem.P(), i4, view.getMeasuredHeight() + (i5 - i6) + flexItem.P());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i6 - view.getMeasuredHeight()) + flexItem.P()) - flexItem.E0()) / 2;
                if (aVar.getFlexWrap() != 2) {
                    int i8 = i3 + measuredHeight;
                    view.layout(i2, i8, i4, view.getMeasuredHeight() + i8);
                    return;
                } else {
                    int i9 = i3 - measuredHeight;
                    view.layout(i2, i9, i4, view.getMeasuredHeight() + i9);
                    return;
                }
            }
            if (alignItems == 3) {
                int flexWrap = aVar.getFlexWrap();
                int i10 = bVar.f19982l;
                if (flexWrap != 2) {
                    int iMax = Math.max(i10 - view.getBaseline(), flexItem.P());
                    view.layout(i2, i3 + iMax, i4, i5 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (i10 - view.getMeasuredHeight()), flexItem.E0());
                    view.layout(i2, i3 - iMax2, i4, i5 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i2, i3 + flexItem.P(), i4, i5 + flexItem.P());
        } else {
            view.layout(i2, i3 - flexItem.E0(), i4, i5 - flexItem.E0());
        }
    }

    public final void p(View view, b bVar, boolean z, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f19985a.getAlignItems();
        if (flexItem.k() != -1) {
            alignItems = flexItem.k();
        }
        int i6 = bVar.f19977g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i2 + i6) - view.getMeasuredWidth()) - flexItem.g1(), i3, ((i4 + i6) - view.getMeasuredWidth()) - flexItem.g1(), i5);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i2 - i6) + flexItem.H0(), i3, view.getMeasuredWidth() + (i4 - i6) + flexItem.H0(), i5);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i6 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    view.layout(i2 - marginStart, i3, i4 - marginStart, i5);
                    return;
                } else {
                    view.layout(i2 + marginStart, i3, i4 + marginStart, i5);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i2 - flexItem.g1(), i3, i4 - flexItem.g1(), i5);
        } else {
            view.layout(i2 + flexItem.H0(), i3, i4 + flexItem.H0(), i5);
        }
    }

    public final void q(int i2, int i3, b bVar, int i4, int i5, boolean z) {
        float f2;
        int iMax;
        int iV;
        int iJ1;
        int i6 = bVar.f19975e;
        float f3 = bVar.f19981k;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || i4 > i6) {
            return;
        }
        float f5 = (i6 - i4) / f3;
        bVar.f19975e = i5 + bVar.f19976f;
        if (!z) {
            bVar.f19977g = Integer.MIN_VALUE;
        }
        int i7 = 0;
        boolean z2 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < bVar.f19978h) {
            int i9 = bVar.o + i7;
            a aVar = this.f19985a;
            View viewI = aVar.i(i9);
            if (viewI == null || viewI.getVisibility() == 8) {
                f2 = f4;
                f5 = f5;
            } else {
                FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                f2 = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    f5 = f5;
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.f19988e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i9];
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.f19988e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i9] >> 32);
                    }
                    if (!this.b[i9] && flexItem.q() > f2) {
                        float fQ = measuredWidth - (f5 * flexItem.q());
                        if (i7 == bVar.f19978h - 1) {
                            fQ += f6;
                            f6 = f2;
                        }
                        int iRound = Math.round(fQ);
                        if (iRound < flexItem.v()) {
                            iV = flexItem.v();
                            this.b[i9] = true;
                            bVar.f19981k -= flexItem.q();
                            z2 = true;
                        } else {
                            float f7 = (fQ - iRound) + f6;
                            double d2 = f7;
                            if (d2 > 1.0d) {
                                iV = iRound + 1;
                                f7 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iV = iRound - 1;
                                f7 += 1.0f;
                            } else {
                                iV = iRound;
                            }
                            f6 = f7;
                        }
                        int iM = m(i3, flexItem, bVar.f19983m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iV, 1073741824);
                        viewI.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        v(i9, iMakeMeasureSpec, iM, viewI);
                        aVar.f(viewI, i9);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, aVar.g(viewI) + measuredHeight + flexItem.P() + flexItem.E0());
                    bVar.f19975e = measuredWidth + flexItem.H0() + flexItem.g1() + bVar.f19975e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.f19988e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i9] >> 32);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.f19988e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i9];
                    }
                    if (this.b[i9] || flexItem.q() <= f2) {
                        f5 = f5;
                    } else {
                        float fQ2 = measuredHeight3 - (flexItem.q() * f5);
                        if (i7 == bVar.f19978h - 1) {
                            fQ2 += f6;
                            f6 = f2;
                        }
                        int iRound2 = Math.round(fQ2);
                        if (iRound2 < flexItem.j1()) {
                            iJ1 = flexItem.j1();
                            this.b[i9] = true;
                            bVar.f19981k -= flexItem.q();
                            z2 = true;
                        } else {
                            float f8 = (fQ2 - iRound2) + f6;
                            double d3 = f8;
                            if (d3 > 1.0d) {
                                iJ1 = iRound2 + 1;
                                f8 -= 1.0f;
                            } else if (d3 < -1.0d) {
                                iJ1 = iRound2 - 1;
                                f8 += 1.0f;
                            } else {
                                iJ1 = iRound2;
                            }
                            f6 = f8;
                        }
                        int iN = n(i2, flexItem, bVar.f19983m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iJ1, 1073741824);
                        viewI.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        v(i9, iN, iMakeMeasureSpec2, viewI);
                        aVar.f(viewI, i9);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, aVar.g(viewI) + measuredWidth3 + flexItem.H0() + flexItem.g1());
                    bVar.f19975e = measuredHeight3 + flexItem.P() + flexItem.E0() + bVar.f19975e;
                }
                bVar.f19977g = Math.max(bVar.f19977g, iMax);
                i8 = iMax;
            }
            i7++;
            f4 = f2;
            f5 = f5;
        }
        if (!z2 || i6 == bVar.f19975e) {
            return;
        }
        q(i2, i3, bVar, i4, i5, true);
    }

    public final void s(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iH0 = (i2 - flexItem.H0()) - flexItem.g1();
        a aVar = this.f19985a;
        int iMin = Math.min(Math.max(iH0 - aVar.g(view), flexItem.v()), flexItem.g0());
        long[] jArr = this.f19988e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i3] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(i3, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        aVar.f(view, i3);
    }

    public final void t(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iP = (i2 - flexItem.P()) - flexItem.E0();
        a aVar = this.f19985a;
        int iMin = Math.min(Math.max(iP - aVar.g(view), flexItem.j1()), flexItem.n1());
        long[] jArr = this.f19988e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i3] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(i3, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        aVar.f(view, i3);
    }

    public final void u(int i2) {
        View viewI;
        a aVar = this.f19985a;
        if (i2 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() != 4) {
            for (b bVar : aVar.getFlexLinesInternal()) {
                for (Integer num : bVar.n) {
                    View viewI2 = aVar.i(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(viewI2, bVar.f19977g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            com.google.gson.internal.c.t(l.i(flexDirection, "Invalid flex direction: "));
                            return;
                        }
                        s(viewI2, bVar.f19977g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f19986c;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
            b bVar2 = (b) flexLinesInternal.get(i3);
            int i4 = bVar2.f19978h;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = bVar2.o + i5;
                if (i5 < aVar.getFlexItemCount() && (viewI = aVar.i(i6)) != null && viewI.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                    if (flexItem.k() == -1 || flexItem.k() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(viewI, bVar2.f19977g, i6);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                com.google.gson.internal.c.t(l.i(flexDirection, "Invalid flex direction: "));
                                return;
                            }
                            s(viewI, bVar2.f19977g, i6);
                        }
                    }
                }
            }
        }
    }

    public final void v(int i2, int i3, int i4, View view) {
        long[] jArr = this.f19987d;
        if (jArr != null) {
            jArr[i2] = (((long) i3) & 4294967295L) | (((long) i4) << 32);
        }
        long[] jArr2 = this.f19988e;
        if (jArr2 != null) {
            jArr2[i2] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }
}
