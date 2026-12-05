package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TouchConsumerConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f32753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchConsumerConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            q qVar = this.f32753a;
            if (qVar != null) {
                qVar.r1();
            }
            this.f32753a = null;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setOnUserTouchedListener(@NotNull q qVar) {
        qVar.getClass();
        this.f32753a = qVar;
    }
}
