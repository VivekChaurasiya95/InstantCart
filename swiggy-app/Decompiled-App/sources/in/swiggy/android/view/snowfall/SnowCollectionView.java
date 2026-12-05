package in.swiggy.android.view.snowfall;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class SnowCollectionView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f68302a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowCollectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f68302a = new ArrayList();
        setClickable(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Iterator it = this.f68302a.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getAction() != 2) {
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Iterator it = this.f68302a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            float f2 = (float) (fVar.f68345h - ((double) x));
            float f3 = (float) (fVar.f68346i - ((double) y));
            float f4 = (f3 * f3) + (f2 * f2);
            int i2 = fVar.f68340c;
            if (f4 <= i2 * i2) {
                it.remove();
            }
        }
        invalidate();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowCollectionView(Context context) {
        super(context);
        context.getClass();
        this.f68302a = new ArrayList();
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowCollectionView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.f68302a = new ArrayList();
        setClickable(true);
    }
}
