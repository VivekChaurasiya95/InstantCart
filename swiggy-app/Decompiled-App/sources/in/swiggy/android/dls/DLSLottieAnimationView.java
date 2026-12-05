package in.swiggy.android.dls;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public class DLSLottieAnimationView extends LottieAnimationView {
    public static final Logger p = Logger.getLogger("DLSLottieAnimationView");
    public u1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DLSLottieAnimationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        setIgnoreDisabledSystemAnimations(true);
        setFailureListener(new com.airbnb.lottie.f(this));
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        try {
            super.onDraw(canvas);
        } catch (Throwable th) {
            p.log(Level.SEVERE, th.getMessage());
        }
    }

    public final void q() {
        LifecycleCoroutineScope lifecycleScope;
        Object systemService = getContext().getSystemService("accessibility");
        u1 u1VarW = null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            u1 u1Var = this.o;
            if (u1Var != null) {
                u1Var.e(null);
            }
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
            if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                u1VarW = kotlinx.coroutines.n.w(lifecycleScope, null, null, new DLSLottieAnimationView$scheduleA11yAnimationStop$1(this, null), 3);
            }
            this.o = u1VarW;
        }
    }

    public final void setIsInForeground(boolean z) {
        if (z) {
            m();
            q();
            return;
        }
        i();
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DLSLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ DLSLottieAnimationView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DLSLottieAnimationView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
