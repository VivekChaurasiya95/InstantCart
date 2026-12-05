package in.swiggy.android.supertooltips;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.c;
import androidx.compose.ui.graphics.layer.k;
import com.google.android.exoplayer2.upstream.p;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends LinearLayout implements ViewTreeObserver.OnPreDrawListener, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f64703a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f64704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f64705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f64708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f64709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f64710i;

    private void setContentView(View view) {
        this.f64703a.removeAllViews();
        this.f64703a.addView(view);
    }

    public final void a() {
        int[] iArr = new int[2];
        this.f64704c.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f64704c.getWindowVisibleDisplayFrame(rect);
        int[] iArr2 = new int[2];
        ((View) getParent()).getLocationOnScreen(iArr2);
        int height = this.f64704c.getHeight();
        this.f64708g = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        this.f64707f = i2;
        int height2 = i2 - getHeight();
        int iMax = Math.max(0, this.f64707f + height);
        int i3 = this.f64708g;
        int i4 = this.f64709h;
        int i5 = i3 + i4;
        int i6 = rect.right;
        if (i5 > i6) {
            i3 = i6 - i4;
        }
        if (i3 < 0) {
            i3 = 32;
        }
        setX(iArr[0]);
        if (height2 < 0) {
            height2 = iMax;
        }
        p pVar = this.b;
        if (pVar.f19639a) {
            height2 = iMax + 32;
        }
        if (((ToolTip$AnimationType) pVar.f19641d) == ToolTip$AnimationType.NONE) {
            setTranslationY(height2);
            setTranslationX(i3);
        } else {
            ArrayList arrayList = new ArrayList(5);
            ToolTip$AnimationType toolTip$AnimationType = (ToolTip$AnimationType) this.b.f19641d;
            if (toolTip$AnimationType == ToolTip$AnimationType.FROM_MASTER_VIEW) {
                arrayList.add(ObjectAnimator.ofFloat(this, "translationY", ((this.f64704c.getHeight() / 2.0f) + this.f64707f) - (getHeight() / 2.0f), height2));
                arrayList.add(ObjectAnimator.ofFloat(this, "translationX", ((this.f64704c.getWidth() / 2.0f) + this.f64708g) - (this.f64709h / 2.0f), i3));
            } else if (toolTip$AnimationType == ToolTip$AnimationType.FROM_TOP) {
                arrayList.add(ObjectAnimator.ofFloat(this, "translationY", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height2));
            }
            arrayList.add(ObjectAnimator.ofFloat(this, "scaleX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this, "scaleY", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this, "alpha", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.start();
        }
        this.f64705d.setVisibility(0);
    }

    public final void b() {
        if (((ToolTip$AnimationType) this.b.f19641d) == ToolTip$AnimationType.NONE) {
            if (getParent() != null) {
                ((ViewManager) getParent()).removeView(this);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList(5);
        if (((ToolTip$AnimationType) this.b.f19641d) == ToolTip$AnimationType.FROM_MASTER_VIEW) {
            arrayList.add(ObjectAnimator.ofFloat(this, "translationY", (int) getY(), ((this.f64704c.getHeight() / 2.0f) + this.f64707f) - (getHeight() / 2.0f)));
            arrayList.add(ObjectAnimator.ofFloat(this, "translationX", (int) getX(), ((this.f64704c.getWidth() / 2.0f) + this.f64708g) - (this.f64709h / 2.0f)));
        } else {
            arrayList.add(ObjectAnimator.ofFloat(this, "translationY", getY(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, "scaleX", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        arrayList.add(ObjectAnimator.ofFloat(this, "scaleY", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        arrayList.add(ObjectAnimator.ofFloat(this, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new c(this, 19));
        animatorSet.start();
    }

    public final void c(p pVar, View view) {
        this.b = pVar;
        this.f64704c = view;
        this.b.getClass();
        this.b.getClass();
        int i2 = this.b.b;
        if (i2 != 0) {
            setColor(i2);
        }
        View view2 = (View) this.b.f19640c;
        if (view2 != null) {
            setContentView(view2);
        }
        if (((Integer) this.b.f19642e).intValue() != -1) {
            this.f64703a.setBackgroundResource(((Integer) this.b.f19642e).intValue());
        }
        if (this.f64706e) {
            a();
        }
    }

    @Override // android.view.View
    public float getX() {
        return super.getX();
    }

    @Override // android.view.View
    public float getY() {
        return super.getY();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b();
        a aVar = this.f64710i;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.f64706e = true;
        this.f64709h = this.f64703a.getWidth() + ((ViewGroup.MarginLayoutParams) this.f64703a.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) this.f64703a.getLayoutParams()).rightMargin;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.width = this.f64709h;
        setLayoutParams(layoutParams);
        if (this.b != null) {
            a();
            this.f64703a.setOutlineProvider(new k(5));
        }
        return true;
    }

    public void setColor(int i2) {
        this.f64703a.setBackgroundColor(i2);
    }

    public void setOnToolTipViewClickedListener(a aVar) {
        this.f64710i = aVar;
    }

    @Override // android.view.View
    public void setX(float f2) {
        super.setX(f2);
    }

    @Override // android.view.View
    public void setY(float f2) {
        super.setY(f2);
    }
}
