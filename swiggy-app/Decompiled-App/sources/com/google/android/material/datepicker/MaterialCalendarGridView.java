package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.x0;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f22057a;
    public final boolean b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f22057a = b0.f(null);
        if (MaterialDatePicker.v1(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.google.android.material.f.cancel_button);
            setNextFocusRightId(com.google.android.material.f.confirm_button);
        }
        this.b = MaterialDatePicker.v1(getContext(), com.google.android.material.b.nestedScrollable);
        x0.o(this, new androidx.core.widget.f(2));
    }

    public final s a() {
        return (s) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (s) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((s) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iE;
        int width;
        int iE2;
        int width2;
        int i2;
        int width3;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        s sVar = (s) super.getAdapter();
        DateSelector dateSelector = sVar.b;
        androidx.constraintlayout.core.motion.utils.f fVar = sVar.f22100d;
        Month month = sVar.f22098a;
        int iE3 = month.e();
        int i3 = month.f22060d;
        Long item = sVar.getItem(iE3);
        Long item2 = sVar.getItem(sVar.b());
        Iterator it = dateSelector.s0().iterator();
        while (it.hasNext()) {
            androidx.core.util.b bVar = (androidx.core.util.b) it.next();
            Object obj = bVar.f9858a;
            if (obj != null) {
                if (bVar.b != null) {
                    Long l2 = (Long) obj;
                    long jLongValue = l2.longValue();
                    Long l3 = (Long) bVar.b;
                    long jLongValue2 = l3.longValue();
                    if (item == null || item2 == null || l2.longValue() > item2.longValue() || l3.longValue() < item.longValue()) {
                        materialCalendarGridView = this;
                        sVar = sVar;
                        it = it;
                    } else {
                        boolean zC = com.facebook.appevents.c.C(materialCalendarGridView);
                        long jLongValue3 = item.longValue();
                        Calendar calendar = materialCalendarGridView.f22057a;
                        if (jLongValue < jLongValue3) {
                            iE = month.e();
                            if (iE % i3 == 0) {
                                width = 0;
                            } else {
                                width = !zC ? materialCalendarGridView.getChildAt(iE - 1).getRight() : materialCalendarGridView.getChildAt(iE - 1).getLeft();
                            }
                        } else {
                            calendar.setTimeInMillis(jLongValue);
                            iE = (calendar.get(5) - 1) + month.e();
                            View childAt = materialCalendarGridView.getChildAt(iE);
                            width = (childAt.getWidth() / 2) + childAt.getLeft();
                        }
                        if (jLongValue2 > item2.longValue()) {
                            iE2 = Math.min(sVar.b(), materialCalendarGridView.getChildCount() - 1);
                            if ((iE2 + 1) % i3 == 0) {
                                width2 = materialCalendarGridView.getWidth();
                            } else {
                                width2 = !zC ? materialCalendarGridView.getChildAt(iE2).getRight() : materialCalendarGridView.getChildAt(iE2).getLeft();
                            }
                        } else {
                            calendar.setTimeInMillis(jLongValue2);
                            iE2 = (calendar.get(5) - 1) + month.e();
                            View childAt2 = materialCalendarGridView.getChildAt(iE2);
                            width2 = (childAt2.getWidth() / 2) + childAt2.getLeft();
                        }
                        int itemId = (int) sVar.getItemId(iE);
                        int itemId2 = (int) sVar.getItemId(iE2);
                        while (itemId <= itemId2) {
                            int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                            s sVar2 = sVar;
                            int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                            View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                            int top = childAt3.getTop() + ((Rect) ((c) fVar.b).b).top;
                            Iterator it2 = it;
                            int bottom = childAt3.getBottom() - ((Rect) ((c) fVar.b).b).bottom;
                            if (zC) {
                                int i4 = iE2 > numColumns2 ? 0 : width2;
                                int width4 = numColumns > iE ? getWidth() : width;
                                i2 = i4;
                                width3 = width4;
                            } else {
                                i2 = numColumns > iE ? 0 : width;
                                width3 = iE2 > numColumns2 ? getWidth() : width2;
                            }
                            canvas.drawRect(i2, top, width3, bottom, (Paint) fVar.f9036i);
                            itemId++;
                            materialCalendarGridView = this;
                            sVar = sVar2;
                            it = it2;
                        }
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i2, rect);
            return;
        }
        if (i2 == 33) {
            setSelection(((s) super.getAdapter()).b());
        } else if (i2 == 130) {
            setSelection(((s) super.getAdapter()).f22098a.e());
        } else {
            super.onFocusChanged(true, i2, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!super.onKeyDown(i2, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((s) super.getAdapter()).f22098a.e()) {
            return true;
        }
        if (19 != i2) {
            return false;
        }
        setSelection(((s) super.getAdapter()).f22098a.e());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!this.b) {
            super.onMeasure(i2, i3);
            return;
        }
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof s) {
            super.setAdapter(listAdapter);
        } else {
            kotlinx.io.a.m("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), s.class.getCanonicalName()});
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i2) {
        if (i2 < ((s) super.getAdapter()).f22098a.e()) {
            super.setSelection(((s) super.getAdapter()).f22098a.e());
        } else {
            super.setSelection(i2);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (s) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }
}
