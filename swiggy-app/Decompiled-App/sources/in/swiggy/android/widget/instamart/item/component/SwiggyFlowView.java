package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class SwiggyFlowView extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f73860h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.w f73861a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.models.j f73862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f73865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f73866g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyFlowView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f73861a = new androidx.collection.w(36);
        this.b = -1;
        this.f73865f = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 16));
    }

    public static void e(View view, String str, int i2) {
        DlsTextView dlsTextView = view instanceof DlsTextView ? (DlsTextView) view : null;
        if (dlsTextView != null) {
            dlsTextView.setText("+" + i2 + str);
        }
    }

    private final h getActivePool() {
        h hVar = this.f73866g;
        return hVar == null ? getOwnedDefaultPool() : hVar;
    }

    private final h getOwnedDefaultPool() {
        return (h) this.f73865f.getF87262a();
    }

    public final void a(DlsTextView dlsTextView, TextStyleV2 textStyleV2, in.swiggy.dls.im.componentkit.models.c cVar) {
        dlsTextView.setMaxLines(1);
        dlsTextView.setSingleLine(true);
        dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
        dlsTextView.setTextStyleV2(textStyleV2);
        if (cVar instanceof in.swiggy.dls.im.componentkit.models.b) {
            dlsTextView.setTextColor(((in.swiggy.dls.im.componentkit.models.b) cVar).f84213a);
        } else {
            if (!(cVar instanceof in.swiggy.dls.im.componentkit.models.a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            dlsTextView.setTextColor(((in.swiggy.dls.im.componentkit.models.a) cVar).f84212a);
        }
        dlsTextView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.dls.im.componentkit.models.j jVar = this.f73862c;
        dlsTextView.setMaxWidth(jVar != null ? jVar.f84230c : Integer.MAX_VALUE);
        dlsTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    public final View b(in.swiggy.dls.im.componentkit.models.i iVar) {
        View view;
        in.swiggy.dls.im.componentkit.models.d dVar;
        in.swiggy.dls.common_component_kit.model.l lVar;
        boolean z = iVar instanceof in.swiggy.dls.im.componentkit.models.h;
        if (z) {
            h activePool = getActivePool();
            Context context = getContext();
            context.getClass();
            activePool.getClass();
            CustomViewPool$Key customViewPool$Key = CustomViewPool$Key.TEXT_VIEW;
            Map map = (Map) activePool.f73957a.getF87262a();
            Object arrayDeque = map.get(customViewPool$Key);
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                map.put(customViewPool$Key, arrayDeque);
            }
            Object objPollFirst = ((ArrayDeque) arrayDeque).pollFirst();
            DlsTextView dlsTextView = objPollFirst instanceof DlsTextView ? (DlsTextView) objPollFirst : null;
            if (dlsTextView == null) {
                dlsTextView = new DlsTextView(context, null, 2, null);
            }
            in.swiggy.dls.im.componentkit.models.h hVar = (in.swiggy.dls.im.componentkit.models.h) iVar;
            a(dlsTextView, hVar.f84227d, hVar.f84228e);
            dlsTextView.setText(hVar.f84225a);
            view = dlsTextView;
        } else if (iVar instanceof in.swiggy.dls.im.componentkit.models.f) {
            h activePool2 = getActivePool();
            Context context2 = getContext();
            context2.getClass();
            activePool2.getClass();
            CustomViewPool$Key customViewPool$Key2 = CustomViewPool$Key.TEXT_VIEW;
            Map map2 = (Map) activePool2.f73957a.getF87262a();
            Object arrayDeque2 = map2.get(customViewPool$Key2);
            if (arrayDeque2 == null) {
                arrayDeque2 = new ArrayDeque();
                map2.put(customViewPool$Key2, arrayDeque2);
            }
            Object objPollFirst2 = ((ArrayDeque) arrayDeque2).pollFirst();
            DlsTextView dlsTextView2 = objPollFirst2 instanceof DlsTextView ? (DlsTextView) objPollFirst2 : null;
            if (dlsTextView2 == null) {
                dlsTextView2 = new DlsTextView(context2, null, 2, null);
            }
            in.swiggy.dls.im.componentkit.models.f fVar = (in.swiggy.dls.im.componentkit.models.f) iVar;
            a(dlsTextView2, fVar.f84220d, fVar.f84221e);
            view = dlsTextView2;
        } else {
            if (!(iVar instanceof in.swiggy.dls.im.componentkit.models.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            h activePool3 = getActivePool();
            Context context3 = getContext();
            context3.getClass();
            activePool3.getClass();
            CustomViewPool$Key customViewPool$Key3 = CustomViewPool$Key.SWATCH;
            Map map3 = (Map) activePool3.f73957a.getF87262a();
            Object arrayDeque3 = map3.get(customViewPool$Key3);
            if (arrayDeque3 == null) {
                arrayDeque3 = new ArrayDeque();
                map3.put(customViewPool$Key3, arrayDeque3);
            }
            Object objPollFirst3 = ((ArrayDeque) arrayDeque3).pollFirst();
            r0 r0Var = objPollFirst3 instanceof r0 ? (r0) objPollFirst3 : null;
            if (r0Var == null) {
                r0Var = new r0(context3);
            }
            in.swiggy.dls.im.componentkit.models.g gVar = (in.swiggy.dls.im.componentkit.models.g) iVar;
            r0Var.a(in.swiggy.android.widget.grid.rxcards.view.di.b.Z(gVar.f84222a, 0), gVar.b);
            r0Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            view = r0Var;
        }
        if (z) {
            dVar = ((in.swiggy.dls.im.componentkit.models.h) iVar).b;
        } else if (iVar instanceof in.swiggy.dls.im.componentkit.models.f) {
            dVar = ((in.swiggy.dls.im.componentkit.models.f) iVar).f84218a;
        } else {
            if (!(iVar instanceof in.swiggy.dls.im.componentkit.models.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            dVar = ((in.swiggy.dls.im.componentkit.models.g) iVar).f84223c;
        }
        if (dVar != null) {
            h activePool4 = getActivePool();
            activePool4.getClass();
            CustomViewPool$Key customViewPool$Key4 = CustomViewPool$Key.GRADIENT_DRAWABLE;
            Map map4 = (Map) activePool4.f73957a.getF87262a();
            Object arrayDeque4 = map4.get(customViewPool$Key4);
            if (arrayDeque4 == null) {
                arrayDeque4 = new ArrayDeque();
                map4.put(customViewPool$Key4, arrayDeque4);
            }
            Object objPollFirst4 = ((ArrayDeque) arrayDeque4).pollFirst();
            GradientDrawable gradientDrawable = objPollFirst4 instanceof GradientDrawable ? (GradientDrawable) objPollFirst4 : null;
            if (gradientDrawable == null) {
                gradientDrawable = new GradientDrawable();
            }
            CornerRadius cornerRadius = dVar.f84214a;
            gradientDrawable.setShape(0);
            Float f2 = cornerRadius.f79598a;
            Float f3 = cornerRadius.f79599c;
            Float f4 = cornerRadius.f79600d;
            Float f5 = cornerRadius.b;
            float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fFloatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f6 = cornerRadius.f79598a;
            float fFloatValue3 = f6 != null ? f6.floatValue() : 0.0f;
            float fFloatValue4 = f5 != null ? f5.floatValue() : 0.0f;
            float fFloatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            float fFloatValue6 = f4 != null ? f4.floatValue() : 0.0f;
            float fFloatValue7 = f4 != null ? f4.floatValue() : 0.0f;
            float fFloatValue8 = f3 != null ? f3.floatValue() : 0.0f;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            }
            gradientDrawable.setCornerRadii(new float[]{fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue});
            gradientDrawable.setColor(dVar.f84215c);
            in.swiggy.dls.im.componentkit.models.e eVar = dVar.b;
            gradientDrawable.setStroke(eVar.f84217a, eVar.b);
            view.setBackground(gradientDrawable);
            view.setClipToOutline(true);
        } else {
            getActivePool().c(view);
            view.setClipToOutline(false);
        }
        if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
            lVar = ((in.swiggy.dls.im.componentkit.models.h) iVar).f84226c;
        } else if (iVar instanceof in.swiggy.dls.im.componentkit.models.f) {
            lVar = ((in.swiggy.dls.im.componentkit.models.f) iVar).b;
        } else {
            if (!(iVar instanceof in.swiggy.dls.im.componentkit.models.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            lVar = ((in.swiggy.dls.im.componentkit.models.g) iVar).f84224d;
        }
        view.setPadding((int) lVar.f79671a, (int) lVar.b, (int) lVar.f79672c, (int) lVar.f79673d);
        return view;
    }

    public final void c(int i2, int i3, int i4, int i5) {
        int paddingLeft = getPaddingLeft();
        while (i2 < i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int iA = defpackage.w.a(i5, measuredHeight, 2, i4);
                childAt.layout(paddingLeft, iA, paddingLeft + measuredWidth, measuredHeight + iA);
                paddingLeft = measuredWidth + this.f73863d + paddingLeft;
            }
            i2++;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null;
    }

    public final h d() {
        return getActivePool();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        if (measuredWidth < 0) {
            measuredWidth = 0;
        }
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        int iMax = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                int measuredWidth2 = childAt.getMeasuredWidth();
                int i10 = (i6 > 0 ? this.f73863d : 0) + measuredWidth2;
                if (i6 > 0 && i10 + i8 > measuredWidth) {
                    c(i7, i9, paddingTop, iMax);
                    paddingTop += iMax + this.f73864e;
                    i6 = 0;
                    iMax = 0;
                    i8 = 0;
                    i7 = i9;
                }
                if (i6 > 0) {
                    measuredWidth2 += this.f73863d;
                }
                i8 += measuredWidth2;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                i6++;
            }
        }
        if (i6 > 0) {
            c(i7, getChildCount(), paddingTop, iMax);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int iMin;
        View view;
        int i4;
        int i5;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        in.swiggy.dls.im.componentkit.models.j jVar = this.f73862c;
        Integer num = null;
        if (jVar != null) {
            int i6 = jVar.f84230c;
            Integer numValueOf = Integer.valueOf(i6);
            if (i6 > 0) {
                num = numValueOf;
            }
        }
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            if (num != null) {
                iMin = Math.min(num.intValue(), size);
            } else {
                iMin = size;
            }
        } else if (num != null) {
            iMin = num.intValue();
        } else {
            iMin = size;
        }
        if (iMin < 0) {
            iMin = 0;
        }
        int paddingLeft = (iMin - getPaddingLeft()) - getPaddingRight();
        if (paddingLeft < 0) {
            paddingLeft = 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        int iMax = 0;
        int i9 = 0;
        int i10 = 0;
        int iMax2 = 0;
        int i11 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec2);
                if ((childAt.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a) && childAt.getMeasuredHeight() < childAt.getMinimumHeight()) {
                    childAt.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(childAt.getMinimumHeight(), 1073741824));
                }
                if (childAt.getBackground() instanceof in.swiggy.dls.im.componentkit.items.switchstyle.a) {
                    view = childAt;
                    i4 = 0;
                    childAt.getBackground().setBounds(0, 0, childAt.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    view = childAt;
                    i4 = 0;
                }
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int i12 = (i8 > 0 ? this.f73863d : i4) + measuredWidth;
                if (i8 <= 0 || i12 + i9 <= paddingLeft) {
                    i5 = iMax2;
                } else {
                    iMax = Math.max(iMax, i9);
                    i10 += iMax2;
                    if (i11 > 0) {
                        i10 += this.f73864e;
                    }
                    i11++;
                    i5 = i4;
                    i8 = i5;
                    i9 = i8;
                }
                if (i8 > 0) {
                    measuredWidth += this.f73863d;
                }
                i9 += measuredWidth;
                iMax2 = Math.max(i5, measuredHeight);
                i8++;
            } else {
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            i7++;
            iMakeMeasureSpec = iMakeMeasureSpec;
        }
        if (i8 > 0) {
            iMax = Math.max(iMax, i9);
            i10 += iMax2;
            if (i11 > 0) {
                i10 += this.f73864e;
            }
        }
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, getPaddingRight() + getPaddingLeft() + iMax);
        } else if (mode != 1073741824) {
            size = getPaddingRight() + getPaddingLeft() + iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, getPaddingBottom() + getPaddingTop() + i10);
        } else if (mode2 != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop() + i10;
        }
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (size < suggestedMinimumWidth) {
            size = suggestedMinimumWidth;
        }
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (size2 < suggestedMinimumHeight) {
            size2 = suggestedMinimumHeight;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01c3  */
    public final void setDataModel(in.swiggy.dls.im.componentkit.models.j jVar) {
        in.swiggy.dls.im.componentkit.models.i iVar;
        int iIntValue;
        if (Intrinsics.e(this.f73862c, jVar)) {
            return;
        }
        this.f73862c = jVar;
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            removeViewInLayout(childAt);
            h activePool = getActivePool();
            childAt.getClass();
            activePool.b(childAt);
        }
        in.swiggy.dls.im.componentkit.models.j jVar2 = this.f73862c;
        int i2 = 0;
        if (jVar2 != null) {
            int i3 = jVar2.f84230c;
            if (jVar2.f84229a.isEmpty() || i3 <= 0) {
                this.f73863d = 0;
                this.f73864e = 0;
            } else {
                int paddingLeft = (i3 - getPaddingLeft()) - getPaddingRight();
                if (paddingLeft > 0) {
                    int i4 = jVar2.f84231d;
                    if (i4 < 0) {
                        i4 = 0;
                    }
                    this.f73863d = i4;
                    this.f73864e = jVar2.f84232e;
                    int i5 = this.b;
                    androidx.collection.w wVar = this.f73861a;
                    if (i3 != i5) {
                        wVar.evictAll();
                        this.b = i3;
                    }
                    int i6 = jVar2.f84233f;
                    if (i6 < 1) {
                        i6 = 1;
                    }
                    in.swiggy.dls.im.componentkit.models.j jVar3 = this.f73862c;
                    if (jVar3 != null) {
                        List list = jVar3.f84229a;
                        if (!list.isEmpty()) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            ArrayList arrayList = new ArrayList(list.size());
                            int size = list.size();
                            int i7 = 0;
                            int i8 = 0;
                            int iIntValue2 = 0;
                            int i9 = 0;
                            while (true) {
                                if (i7 >= size) {
                                    list = list;
                                    break;
                                }
                                in.swiggy.dls.im.componentkit.models.i iVar2 = (in.swiggy.dls.im.componentkit.models.i) list.get(i7);
                                View viewB = b(iVar2);
                                Integer num = (Integer) wVar.get(iVar2);
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                                    int measuredWidth = viewB.getMeasuredWidth();
                                    wVar.put(iVar2, Integer.valueOf(measuredWidth));
                                    iIntValue = measuredWidth;
                                }
                                int i10 = (i8 > 0 ? this.f73863d : 0) + iIntValue;
                                if (i8 > 0 && i10 + iIntValue2 > paddingLeft) {
                                    i9++;
                                    if (i9 >= i6) {
                                        getActivePool().b(viewB);
                                        break;
                                    } else {
                                        i8 = 0;
                                        iIntValue2 = 0;
                                    }
                                }
                                int i11 = i6;
                                int i12 = iIntValue;
                                addViewInLayout(viewB, -1, new ViewGroup.LayoutParams(-2, -2), true);
                                iIntValue2 += i8 > 0 ? this.f73863d + i12 : i12;
                                i8++;
                                i2++;
                                arrayList.add(Integer.valueOf(i12));
                                i7++;
                                i6 = i11;
                                list = list;
                            }
                            if (i2 < list.size() && (iVar = jVar3.b) != null) {
                                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                                boolean z = iVar instanceof in.swiggy.dls.im.componentkit.models.f;
                                View viewB2 = b(iVar);
                                if (z) {
                                    e(viewB2, ((in.swiggy.dls.im.componentkit.models.f) iVar).f84219c, list.size() - i2);
                                }
                                viewB2.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                                int measuredWidth2 = viewB2.getMeasuredWidth();
                                if (this.f73863d + iIntValue2 + measuredWidth2 <= paddingLeft) {
                                    addViewInLayout(viewB2, -1, new ViewGroup.LayoutParams(-2, -2), true);
                                } else {
                                    while (i8 > 1 && this.f73863d + iIntValue2 + measuredWidth2 > paddingLeft) {
                                        i2--;
                                        i8--;
                                        View childAt2 = getChildAt(getChildCount() - 1);
                                        removeViewInLayout(childAt2);
                                        childAt2.getClass();
                                        getActivePool().b(childAt2);
                                        iIntValue2 -= ((Number) arrayList.get(i2)).intValue() + this.f73863d;
                                    }
                                    if (z) {
                                        e(viewB2, ((in.swiggy.dls.im.componentkit.models.f) iVar).f84219c, list.size() - i2);
                                        viewB2.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                                        measuredWidth2 = viewB2.getMeasuredWidth();
                                    }
                                    if (i8 == 1) {
                                        View childAt3 = getChildAt(getChildCount() - 1);
                                        childAt3.getClass();
                                        int i13 = (paddingLeft - this.f73863d) - measuredWidth2;
                                        int i14 = i13 < 0 ? 0 : i13;
                                        if (i14 > 0) {
                                            DlsTextView dlsTextView = childAt3 instanceof DlsTextView ? (DlsTextView) childAt3 : null;
                                            if (dlsTextView != null) {
                                                dlsTextView.setMaxWidth(i14);
                                            }
                                        }
                                    }
                                    addViewInLayout(viewB2, -1, new ViewGroup.LayoutParams(-2, -2), true);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            this.f73863d = 0;
            this.f73864e = 0;
        }
        requestLayout();
        invalidate();
    }

    public final void setSharedViewPool(h hVar) {
        if (this.f73866g == hVar) {
            return;
        }
        this.f73866g = hVar;
        if (hVar != null) {
            h ownedDefaultPool = getOwnedDefaultPool();
            Iterator it = ((Map) ownedDefaultPool.f73957a.getF87262a()).values().iterator();
            while (it.hasNext()) {
                ((ArrayDeque) it.next()).clear();
            }
            ((Map) ownedDefaultPool.f73957a.getF87262a()).clear();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.LayoutParams(layoutParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggyFlowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggyFlowView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggyFlowView(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ SwiggyFlowView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
