package androidx.appcompat.widget;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f643a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c2(Object obj, int i2) {
        this.f643a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f643a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d2 d2Var = (d2) obj;
                z1 z1Var = d2Var.q;
                Handler handler = d2Var.u;
                b0 b0Var = d2Var.y;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && b0Var != null && b0Var.isShowing() && x >= 0 && x < b0Var.getWidth() && y >= 0 && y < b0Var.getHeight()) {
                    handler.postDelayed(z1Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(z1Var);
                }
                return false;
            default:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) obj).onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
