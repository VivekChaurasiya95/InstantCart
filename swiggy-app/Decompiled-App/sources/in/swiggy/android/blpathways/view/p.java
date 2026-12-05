package in.swiggy.android.blpathways.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.snapshots.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30725a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f30726c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(context);
        context.getClass();
        this.f30725a = new ArrayList(4);
    }

    public final void a(View view, MotionEvent motionEvent) {
        float translationX = view.getTranslationX() + view.getLeft();
        float translationY = view.getTranslationY() + view.getTop();
        motionEvent.offsetLocation(-translationX, -translationY);
        view.dispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(translationX, translationY);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.f30726c = null;
        }
    }

    public final void b(Collection collection) {
        collection.getClass();
        ArrayList arrayList = this.f30725a;
        if (arrayList.size() == collection.size() && arrayList.containsAll(collection)) {
            return;
        }
        this.f30726c = null;
        arrayList.clear();
        arrayList.addAll(collection);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object objPrevious;
        motionEvent.getClass();
        View view = this.f30726c;
        if (view != null) {
            a(view, motionEvent);
            return true;
        }
        if (motionEvent.getActionMasked() == 0) {
            ArrayList arrayList = this.f30725a;
            if (!arrayList.isEmpty() && motionEvent.getX() < this.b) {
                Iterator it = new s0(arrayList).iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((h0) it).b;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    View view2 = (View) objPrevious;
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float translationX = view2.getTranslationX() + view2.getLeft();
                    float translationY = view2.getTranslationY() + view2.getTop();
                    if (x >= translationX && x < translationX + view2.getWidth() && y >= translationY && y < translationY + view2.getHeight()) {
                        break;
                    }
                }
                View view3 = (View) objPrevious;
                if (view3 == null) {
                    return true;
                }
                this.f30726c = view3;
                a(view3, motionEvent);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        canvas.getClass();
        view.getClass();
        ArrayList arrayList = this.f30725a;
        if (arrayList.isEmpty() || arrayList.contains(view)) {
            return super.drawChild(canvas, view, j2);
        }
        int iSave = canvas.save();
        canvas.clipRect(this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
        boolean zDrawChild = super.drawChild(canvas, view, j2);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }
}
