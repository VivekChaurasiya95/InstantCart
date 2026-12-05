package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.afollestad.materialdialogs.LayoutMode;
import com.afollestad.materialdialogs.b;
import com.afollestad.materialdialogs.g;
import com.afollestad.materialdialogs.h;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.button.DialogActionButtonLayout;
import com.afollestad.materialdialogs.internal.message.DialogContentLayout;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13918a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f13919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f13920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f13923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DialogTitleLayout f13924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DialogContentLayout f13925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DialogActionButtonLayout f13926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LayoutMode f13927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f13928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13929m;
    public final Path n;
    public final RectF o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f13919c = new float[0];
        int i2 = g.md_dialog_frame_margin_vertical;
        Context context2 = getContext();
        context2.getClass();
        this.f13921e = context2.getResources().getDimensionPixelSize(i2);
        int i3 = g.md_dialog_frame_margin_vertical_less;
        Context context3 = getContext();
        context3.getClass();
        this.f13922f = context3.getResources().getDimensionPixelSize(i3);
        this.f13927k = LayoutMode.WRAP_CONTENT;
        this.f13928l = true;
        this.f13929m = -1;
        this.n = new Path();
        this.o = new RectF();
    }

    public static void a(DialogLayout dialogLayout, Canvas canvas, int i2, float f2) {
        canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, dialogLayout.getMeasuredWidth(), f2, dialogLayout.b(1.0f, i2));
    }

    public static void c(DialogLayout dialogLayout, Canvas canvas, int i2, float f2) {
        canvas.drawLine(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, dialogLayout.getMeasuredHeight(), dialogLayout.b(1.0f, i2));
    }

    public final Paint b(float f2, int i2) {
        if (this.f13920d == null) {
            Paint paint = new Paint();
            paint.setStrokeWidth(in.swiggy.android.widget.list.label.di.a.s(this, 1));
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            this.f13920d = paint;
        }
        Paint paint2 = this.f13920d;
        if (paint2 == null) {
            Intrinsics.j();
        }
        paint2.setColor(i2);
        setAlpha(f2);
        return paint2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (!(this.f13919c.length == 0)) {
            canvas.clipPath(this.n);
        }
        super.dispatchDraw(canvas);
    }

    public final DialogActionButtonLayout getButtonsLayout() {
        return this.f13926j;
    }

    @NotNull
    public final DialogContentLayout getContentLayout() {
        DialogContentLayout dialogContentLayout = this.f13925i;
        if (dialogContentLayout != null) {
            return dialogContentLayout;
        }
        Intrinsics.l("contentLayout");
        throw null;
    }

    @NotNull
    public final float[] getCornerRadii() {
        return this.f13919c;
    }

    public final boolean getDebugMode() {
        return this.b;
    }

    @NotNull
    public final b getDialog() {
        b bVar = this.f13923g;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("dialog");
        throw null;
    }

    public final int getFrameMarginVertical$core() {
        return this.f13921e;
    }

    public final int getFrameMarginVerticalLess$core() {
        return this.f13922f;
    }

    @Override // android.view.ViewGroup
    @NotNull
    public final LayoutMode getLayoutMode() {
        return this.f13927k;
    }

    public final int getMaxHeight() {
        return this.f13918a;
    }

    @NotNull
    public final DialogTitleLayout getTitleLayout() {
        DialogTitleLayout dialogTitleLayout = this.f13924h;
        if (dialogTitleLayout != null) {
            return dialogTitleLayout;
        }
        Intrinsics.l("titleLayout");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Point point = new Point();
        ((WindowManager) systemService).getDefaultDisplay().getSize(point);
        this.f13929m = ((Number) new Pair(Integer.valueOf(point.x), Integer.valueOf(point.y)).b).intValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.b) {
            c(this, canvas, -16776961, in.swiggy.android.widget.list.label.di.a.s(this, 24));
            a(this, canvas, -16776961, in.swiggy.android.widget.list.label.di.a.s(this, 24));
            c(this, canvas, -16776961, getMeasuredWidth() - in.swiggy.android.widget.list.label.di.a.s(this, 24));
            DialogTitleLayout dialogTitleLayout = this.f13924h;
            if (dialogTitleLayout == null) {
                Intrinsics.l("titleLayout");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogTitleLayout)) {
                DialogTitleLayout dialogTitleLayout2 = this.f13924h;
                if (dialogTitleLayout2 == null) {
                    Intrinsics.l("titleLayout");
                    throw null;
                }
                a(this, canvas, -65536, dialogTitleLayout2.getBottom());
            }
            DialogContentLayout dialogContentLayout = this.f13925i;
            if (dialogContentLayout == null) {
                Intrinsics.l("contentLayout");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogContentLayout)) {
                DialogContentLayout dialogContentLayout2 = this.f13925i;
                if (dialogContentLayout2 == null) {
                    Intrinsics.l("contentLayout");
                    throw null;
                }
                a(this, canvas, -256, dialogContentLayout2.getTop());
            }
            if (in.swiggy.android.widget.clustercard.di.a.J(this.f13926j)) {
                c(this, canvas, -16711681, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.B(this) ? in.swiggy.android.widget.list.label.di.a.s(this, 8) : getMeasuredWidth() - in.swiggy.android.widget.list.label.di.a.s(this, 8));
                DialogActionButtonLayout dialogActionButtonLayout = this.f13926j;
                if (dialogActionButtonLayout == null || !dialogActionButtonLayout.getStackButtons$core()) {
                    DialogActionButtonLayout dialogActionButtonLayout2 = this.f13926j;
                    if (dialogActionButtonLayout2 != null) {
                        for (DialogActionButton dialogActionButton : dialogActionButtonLayout2.getVisibleButtons()) {
                            DialogActionButtonLayout dialogActionButtonLayout3 = this.f13926j;
                            if (dialogActionButtonLayout3 == null) {
                                Intrinsics.j();
                            }
                            float top = dialogActionButtonLayout3.getTop() + dialogActionButton.getTop() + in.swiggy.android.widget.list.label.di.a.s(this, 8);
                            DialogActionButtonLayout dialogActionButtonLayout4 = this.f13926j;
                            if (dialogActionButtonLayout4 == null) {
                                Intrinsics.j();
                            }
                            canvas.drawRect(in.swiggy.android.widget.list.label.di.a.s(this, 4) + dialogActionButton.getLeft(), top, dialogActionButton.getRight() - in.swiggy.android.widget.list.label.di.a.s(this, 4), dialogActionButtonLayout4.getBottom() - in.swiggy.android.widget.list.label.di.a.s(this, 8), b(0.4f, -16711681));
                        }
                        DialogActionButtonLayout dialogActionButtonLayout5 = this.f13926j;
                        if (dialogActionButtonLayout5 == null) {
                            Intrinsics.j();
                        }
                        a(this, canvas, -65281, dialogActionButtonLayout5.getTop());
                        float measuredHeight = getMeasuredHeight() - (in.swiggy.android.widget.list.label.di.a.s(this, 52) - in.swiggy.android.widget.list.label.di.a.s(this, 8));
                        float measuredHeight2 = getMeasuredHeight() - in.swiggy.android.widget.list.label.di.a.s(this, 8);
                        a(this, canvas, -65536, measuredHeight);
                        a(this, canvas, -65536, measuredHeight2);
                        a(this, canvas, -16776961, measuredHeight - in.swiggy.android.widget.list.label.di.a.s(this, 8));
                        return;
                    }
                    return;
                }
                DialogActionButtonLayout dialogActionButtonLayout6 = this.f13926j;
                if (dialogActionButtonLayout6 == null) {
                    Intrinsics.j();
                }
                float fS = in.swiggy.android.widget.list.label.di.a.s(this, 8) + dialogActionButtonLayout6.getTop();
                DialogActionButtonLayout dialogActionButtonLayout7 = this.f13926j;
                if (dialogActionButtonLayout7 == null) {
                    Intrinsics.j();
                }
                float fS2 = fS;
                for (DialogActionButton dialogActionButton2 : dialogActionButtonLayout7.getVisibleButtons()) {
                    float fS3 = in.swiggy.android.widget.list.label.di.a.s(this, 36) + fS2;
                    canvas.drawRect(dialogActionButton2.getLeft(), fS2, getMeasuredWidth() - in.swiggy.android.widget.list.label.di.a.s(this, 8), fS3, b(0.4f, -16711681));
                    fS2 = in.swiggy.android.widget.list.label.di.a.s(this, 16) + fS3;
                }
                DialogActionButtonLayout dialogActionButtonLayout8 = this.f13926j;
                if (dialogActionButtonLayout8 == null) {
                    Intrinsics.j();
                }
                a(this, canvas, -16776961, dialogActionButtonLayout8.getTop());
                DialogActionButtonLayout dialogActionButtonLayout9 = this.f13926j;
                if (dialogActionButtonLayout9 == null) {
                    Intrinsics.j();
                }
                float fS4 = in.swiggy.android.widget.list.label.di.a.s(this, 8) + dialogActionButtonLayout9.getTop();
                float measuredHeight3 = getMeasuredHeight() - in.swiggy.android.widget.list.label.di.a.s(this, 8);
                a(this, canvas, -65536, fS4);
                a(this, canvas, -65536, measuredHeight3);
            }
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(h.md_title_layout);
        viewFindViewById.getClass();
        this.f13924h = (DialogTitleLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(h.md_content_layout);
        viewFindViewById2.getClass();
        this.f13925i = (DialogContentLayout) viewFindViewById2;
        this.f13926j = (DialogActionButtonLayout) findViewById(h.md_button_layout);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredHeight;
        int measuredWidth = getMeasuredWidth();
        DialogTitleLayout dialogTitleLayout = this.f13924h;
        if (dialogTitleLayout == null) {
            Intrinsics.l("titleLayout");
            throw null;
        }
        int measuredHeight2 = dialogTitleLayout.getMeasuredHeight();
        DialogTitleLayout dialogTitleLayout2 = this.f13924h;
        if (dialogTitleLayout2 == null) {
            Intrinsics.l("titleLayout");
            throw null;
        }
        dialogTitleLayout2.layout(0, 0, measuredWidth, measuredHeight2);
        if (this.f13928l) {
            int measuredHeight3 = getMeasuredHeight();
            DialogActionButtonLayout dialogActionButtonLayout = this.f13926j;
            measuredHeight = measuredHeight3 - (dialogActionButtonLayout != null ? dialogActionButtonLayout.getMeasuredHeight() : 0);
            if (in.swiggy.android.widget.clustercard.di.a.J(this.f13926j)) {
                int measuredWidth2 = getMeasuredWidth();
                int measuredHeight4 = getMeasuredHeight();
                DialogActionButtonLayout dialogActionButtonLayout2 = this.f13926j;
                if (dialogActionButtonLayout2 == null) {
                    Intrinsics.j();
                }
                dialogActionButtonLayout2.layout(0, measuredHeight, measuredWidth2, measuredHeight4);
            }
        } else {
            measuredHeight = getMeasuredHeight();
        }
        int measuredWidth3 = getMeasuredWidth();
        DialogContentLayout dialogContentLayout = this.f13925i;
        if (dialogContentLayout != null) {
            dialogContentLayout.layout(0, measuredHeight2, measuredWidth3, measuredHeight);
        } else {
            Intrinsics.l("contentLayout");
            throw null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int i4 = this.f13918a;
        if (1 <= i4 && size2 > i4) {
            size2 = i4;
        }
        DialogTitleLayout dialogTitleLayout = this.f13924h;
        if (dialogTitleLayout == null) {
            Intrinsics.l("titleLayout");
            throw null;
        }
        dialogTitleLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (in.swiggy.android.widget.clustercard.di.a.J(this.f13926j)) {
            DialogActionButtonLayout dialogActionButtonLayout = this.f13926j;
            if (dialogActionButtonLayout == null) {
                Intrinsics.j();
            }
            dialogActionButtonLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        DialogTitleLayout dialogTitleLayout2 = this.f13924h;
        if (dialogTitleLayout2 == null) {
            Intrinsics.l("titleLayout");
            throw null;
        }
        int measuredHeight = dialogTitleLayout2.getMeasuredHeight();
        DialogActionButtonLayout dialogActionButtonLayout2 = this.f13926j;
        int measuredHeight2 = size2 - (measuredHeight + (dialogActionButtonLayout2 != null ? dialogActionButtonLayout2.getMeasuredHeight() : 0));
        DialogContentLayout dialogContentLayout = this.f13925i;
        if (dialogContentLayout == null) {
            Intrinsics.l("contentLayout");
            throw null;
        }
        dialogContentLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Integer.MIN_VALUE));
        if (this.f13927k == LayoutMode.WRAP_CONTENT) {
            DialogTitleLayout dialogTitleLayout3 = this.f13924h;
            if (dialogTitleLayout3 == null) {
                Intrinsics.l("titleLayout");
                throw null;
            }
            int measuredHeight3 = dialogTitleLayout3.getMeasuredHeight();
            DialogContentLayout dialogContentLayout2 = this.f13925i;
            if (dialogContentLayout2 == null) {
                Intrinsics.l("contentLayout");
                throw null;
            }
            int measuredHeight4 = dialogContentLayout2.getMeasuredHeight() + measuredHeight3;
            DialogActionButtonLayout dialogActionButtonLayout3 = this.f13926j;
            setMeasuredDimension(size, measuredHeight4 + (dialogActionButtonLayout3 != null ? dialogActionButtonLayout3.getMeasuredHeight() : 0));
        } else {
            setMeasuredDimension(size, this.f13929m);
        }
        if (this.f13919c.length == 0) {
            return;
        }
        RectF rectF = this.o;
        rectF.left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        rectF.top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        rectF.right = getMeasuredWidth();
        rectF.bottom = getMeasuredHeight();
        this.n.addRoundRect(rectF, this.f13919c, Path.Direction.CW);
    }

    public final void setButtonsLayout(DialogActionButtonLayout dialogActionButtonLayout) {
        this.f13926j = dialogActionButtonLayout;
    }

    public final void setContentLayout(@NotNull DialogContentLayout dialogContentLayout) {
        dialogContentLayout.getClass();
        this.f13925i = dialogContentLayout;
    }

    public final void setCornerRadii(@NotNull float[] fArr) {
        fArr.getClass();
        this.f13919c = fArr;
        Path path = this.n;
        if (!path.isEmpty()) {
            path.reset();
        }
        invalidate();
    }

    public final void setDebugMode(boolean z) {
        this.b = z;
        setWillNotDraw(!z);
    }

    public final void setDialog(@NotNull b bVar) {
        bVar.getClass();
        this.f13923g = bVar;
    }

    public final void setLayoutMode(@NotNull LayoutMode layoutMode) {
        layoutMode.getClass();
        this.f13927k = layoutMode;
    }

    public final void setMaxHeight(int i2) {
        this.f13918a = i2;
    }

    public final void setTitleLayout(@NotNull DialogTitleLayout dialogTitleLayout) {
        dialogTitleLayout.getClass();
        this.f13924h = dialogTitleLayout;
    }
}
