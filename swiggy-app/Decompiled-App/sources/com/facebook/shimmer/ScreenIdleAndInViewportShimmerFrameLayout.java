package com.facebook.shimmer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.im.componentkit.i;
import kotlin.Metadata;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0015J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0015J\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0015J\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0015J7\u0010$\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u0015J\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u0015J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0011\u0010H\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bH\u0010\u0019¨\u0006I"}, d2 = {"Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", LogCategory.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "init", "Lcom/facebook/shimmer/Shimmer;", "shimmer", "setShimmer", "(Lcom/facebook/shimmer/Shimmer;)Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerFrameLayout;", "addVisibleInViewportListeners", "()V", "removeVisibleInViewportListeners", "", "isVisibleInViewport", "()Z", "startShimmer", "stopShimmer", "isShimmerVisible", "runIfInViewportShimmerAnimation", "stopListeningShimmerInViewportAnimation", "changed", "left", ComposeSessionReplayConstants.CSS.TOP, ComposeSessionReplayConstants.CSS.RIGHT, "bottom", "onLayout", "(ZIIII)V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/drawable/Drawable;", "who", "verifyDrawable", "(Landroid/graphics/drawable/Drawable;)Z", "Landroid/graphics/Paint;", "mContentPaint", "Landroid/graphics/Paint;", "Lcom/facebook/shimmer/ShimmerDrawable;", "mShimmerDrawable", "Lcom/facebook/shimmer/ShimmerDrawable;", "Z", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "shimmerVisibilityListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "killAnimationListeners", "Lkotlinx/coroutines/g1;", "animationJob", "Lkotlinx/coroutines/g1;", "", "animationDelayIfScreenIdle", "J", "Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerInterface;", "callBackInterface", "Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerInterface;", "getCallBackInterface", "()Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerInterface;", "setCallBackInterface", "(Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerInterface;)V", "isShimmerStarted", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScreenIdleAndInViewportShimmerFrameLayout extends FrameLayout {
    public static final int $stable = 8;
    private long animationDelayIfScreenIdle;
    private g1 animationJob;
    private ScreenIdleAndInViewportShimmerInterface callBackInterface;
    private boolean isShimmerVisible;
    private boolean killAnimationListeners;

    @NotNull
    private final Paint mContentPaint;

    @NotNull
    private final ShimmerDrawable mShimmerDrawable;
    private ViewTreeObserver.OnGlobalLayoutListener shimmerVisibilityListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenIdleAndInViewportShimmerFrameLayout(@NotNull Context context) {
        super(context);
        context.getClass();
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        init(context, null);
    }

    private final void addVisibleInViewportListeners() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.shimmerVisibilityListener;
        if (onGlobalLayoutListener != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void init(Context context, AttributeSet attrs) {
        setWillNotDraw(false);
        this.mShimmerDrawable.setCallback(this);
        if (attrs == null) {
            setShimmer(new Shimmer.AlphaHighlightBuilder().build());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ShimmerFrameLayout, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, i.Im_Ck_ScreenIdleAndInViewportShimmerFrameLayout, 0, 0);
        typedArrayObtainStyledAttributes2.getClass();
        try {
            setShimmer(((typedArrayObtainStyledAttributes.hasValue(R.styleable.ShimmerFrameLayout_shimmer_colored) && typedArrayObtainStyledAttributes.getBoolean(R.styleable.ShimmerFrameLayout_shimmer_colored, false)) ? new Shimmer.ColorHighlightBuilder() : new Shimmer.AlphaHighlightBuilder()).consumeAttributes(typedArrayObtainStyledAttributes).build());
            this.animationDelayIfScreenIdle = typedArrayObtainStyledAttributes2.getInt(i.Im_Ck_ScreenIdleAndInViewportShimmerFrameLayout_im_ck_shimmer_after_screen_idle_for_ms, 2000);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVisibleInViewport() {
        Rect rect = new Rect();
        return getGlobalVisibleRect(rect) && new Rect(0, 0, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels).intersect(rect);
    }

    private final void removeVisibleInViewportListeners() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.shimmerVisibilityListener;
        if (onGlobalLayoutListener != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runIfInViewportShimmerAnimation$lambda$0(ScreenIdleAndInViewportShimmerFrameLayout screenIdleAndInViewportShimmerFrameLayout) {
        ScreenIdleAndInViewportShimmerInterface screenIdleAndInViewportShimmerInterface;
        if (screenIdleAndInViewportShimmerFrameLayout.isVisibleInViewport() && !screenIdleAndInViewportShimmerFrameLayout.isShimmerStarted()) {
            ScreenIdleAndInViewportShimmerInterface screenIdleAndInViewportShimmerInterface2 = screenIdleAndInViewportShimmerFrameLayout.callBackInterface;
            if (screenIdleAndInViewportShimmerInterface2 != null) {
                screenIdleAndInViewportShimmerInterface2.doOnShimmerViewInsideViewPort();
            }
            e eVar = o0.f88175a;
            screenIdleAndInViewportShimmerFrameLayout.animationJob = n.w(n.a(m.f88127a.f87714d), null, null, new ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1(screenIdleAndInViewportShimmerFrameLayout, null), 3);
            return;
        }
        if (screenIdleAndInViewportShimmerFrameLayout.killAnimationListeners) {
            g1 g1Var = screenIdleAndInViewportShimmerFrameLayout.animationJob;
            if (g1Var != null) {
                g1Var.e(null);
            }
            screenIdleAndInViewportShimmerFrameLayout.removeVisibleInViewportListeners();
            screenIdleAndInViewportShimmerFrameLayout.invalidate();
            return;
        }
        if (screenIdleAndInViewportShimmerFrameLayout.isShimmerStarted() && screenIdleAndInViewportShimmerFrameLayout.isShimmerVisible && (screenIdleAndInViewportShimmerInterface = screenIdleAndInViewportShimmerFrameLayout.callBackInterface) != null) {
            screenIdleAndInViewportShimmerInterface.doOnShimmerViewOutsideViewPort();
        }
    }

    private final ScreenIdleAndInViewportShimmerFrameLayout setShimmer(Shimmer shimmer) {
        this.mShimmerDrawable.setShimmer(shimmer);
        if (shimmer == null || !shimmer.clipToChildren) {
            setLayerType(0, null);
            return this;
        }
        setLayerType(2, this.mContentPaint);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        this.mShimmerDrawable.draw(canvas);
    }

    public final ScreenIdleAndInViewportShimmerInterface getCallBackInterface() {
        return this.callBackInterface;
    }

    public final boolean isShimmerStarted() {
        return this.mShimmerDrawable.isShimmerStarted();
    }

    /* JADX INFO: renamed from: isShimmerVisible, reason: from getter */
    public final boolean getIsShimmerVisible() {
        return this.isShimmerVisible;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mShimmerDrawable.maybeStartShimmer();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeVisibleInViewportListeners();
        this.shimmerVisibilityListener = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        this.mShimmerDrawable.setBounds(0, 0, getWidth(), getHeight());
    }

    public final void runIfInViewportShimmerAnimation() {
        this.shimmerVisibilityListener = new a(this, 0);
        addVisibleInViewportListeners();
    }

    public final void setCallBackInterface(ScreenIdleAndInViewportShimmerInterface screenIdleAndInViewportShimmerInterface) {
        this.callBackInterface = screenIdleAndInViewportShimmerInterface;
    }

    public final void startShimmer() {
        if (this.isShimmerVisible) {
            this.mShimmerDrawable.startShimmer();
        }
    }

    public final void stopListeningShimmerInViewportAnimation() {
        this.killAnimationListeners = true;
    }

    public final void stopShimmer() {
        this.isShimmerVisible = false;
        this.mShimmerDrawable.stopShimmer();
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NotNull Drawable who) {
        who.getClass();
        return super.verifyDrawable(who) || who == this.mShimmerDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenIdleAndInViewportShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenIdleAndInViewportShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenIdleAndInViewportShimmerFrameLayout(@NotNull Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.mContentPaint = new Paint();
        this.mShimmerDrawable = new ShimmerDrawable();
        init(context, attributeSet);
    }
}
