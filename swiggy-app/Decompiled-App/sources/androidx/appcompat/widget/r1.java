package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class r1 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f787a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p1 f792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.core.widget.e f796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.appcompat.app.y f797l;

    public r1(Context context, boolean z) {
        super(context, null, androidx.appcompat.a.dropDownListViewStyle);
        this.f787a = new Rect();
        this.b = 0;
        this.f788c = 0;
        this.f789d = 0;
        this.f790e = 0;
        this.f794i = z;
        setCacheColorHint(0);
    }

    public final int a(int i2, int i3) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i4 = 0;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = adapter.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            view = adapter.getView(i5, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i6 = layoutParams.height;
            view.measure(i2, i6 > 0 ? View.MeasureSpec.makeMeasureSpec(i6, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i5 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i3) {
                return i3;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean b(MotionEvent motionEvent, int i2) {
        boolean z;
        boolean zA;
        View childAt;
        View childAt2;
        androidx.core.widget.e eVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z || z2) {
                this.f795j = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f791f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            eVar = this.f796k;
            if (z) {
                if (eVar == null) {
                    this.f796k = new androidx.core.widget.e(this);
                }
                androidx.core.widget.e eVar2 = this.f796k;
                boolean z3 = eVar2.p;
                eVar2.p = true;
                eVar2.onTouch(this, motionEvent);
            } else if (eVar != null) {
                if (eVar.p) {
                    eVar.d();
                }
                eVar.p = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i2);
        if (iFindPointerIndex < 0) {
            z = false;
            z2 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f2 = x;
                float f3 = y;
                this.f795j = true;
                m1.a(this, f2, f3);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i3 = this.f791f;
                if (i3 != -1 && (childAt = getChildAt(i3 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f791f = iPointToPosition;
                m1.a(childAt3, f2 - childAt3.getLeft(), f3 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z4 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z4) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f787a;
                rect.set(left, top, right, bottom);
                rect.left -= this.b;
                rect.top -= this.f788c;
                rect.right += this.f789d;
                rect.bottom += this.f790e;
                if (Build.VERSION.SDK_INT >= 33) {
                    zA = o1.a(this);
                } else {
                    Field field = q1.f778a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e2) {
                            e2.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z5 = !zA;
                    if (Build.VERSION.SDK_INT >= 33) {
                        o1.b(this, z5);
                    } else {
                        Field field2 = q1.f778a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z5));
                            } catch (IllegalAccessException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z4) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f2, f3);
                }
                p1 p1Var = this.f792g;
                if (p1Var != null) {
                    p1Var.b = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z2 = false;
                z = true;
            }
        }
        if (z) {
            this.f795j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f791f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f795j = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f791f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        eVar = this.f796k;
        if (z) {
            if (eVar == null) {
                this.f796k = new androidx.core.widget.e(this);
            }
            androidx.core.widget.e eVar3 = this.f796k;
            boolean z6 = eVar3.p;
            eVar3.p = true;
            eVar3.onTouch(this, motionEvent);
        } else if (eVar != null) {
            if (eVar.p) {
                eVar.d();
            }
            eVar.p = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f787a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f797l != null) {
            return;
        }
        super.drawableStateChanged();
        p1 p1Var = this.f792g;
        if (p1Var != null) {
            p1Var.b = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f795j && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f794i || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f794i || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f794i || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f794i && this.f793h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f797l = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f797l == null) {
            androidx.appcompat.app.y yVar = new androidx.appcompat.app.y(this, 2);
            this.f797l = yVar;
            post(yVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i2 < 30 || !n1.f763d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        n1.f761a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        n1.b.invoke(this, Integer.valueOf(iPointToPosition));
                        n1.f762c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (InvocationTargetException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f795j && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f791f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        androidx.appcompat.app.y yVar = this.f797l;
        if (yVar != null) {
            r1 r1Var = (r1) yVar.b;
            r1Var.f797l = null;
            r1Var.removeCallbacks(yVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f793h = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        p1 p1Var = null;
        if (drawable != null) {
            p1 p1Var2 = new p1();
            Drawable drawable2 = p1Var2.f777a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            p1Var2.f777a = drawable;
            drawable.setCallback(p1Var2);
            p1Var2.b = true;
            p1Var = p1Var2;
        }
        this.f792g = p1Var;
        super.setSelector(p1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.b = rect.left;
        this.f788c = rect.top;
        this.f789d = rect.right;
        this.f790e = rect.bottom;
    }
}
