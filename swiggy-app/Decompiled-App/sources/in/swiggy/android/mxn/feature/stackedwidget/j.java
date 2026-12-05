package in.swiggy.android.mxn.feature.stackedwidget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f59182a;
    public final /* synthetic */ Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f59183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f59184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.titleBar.delegate.f f59185e;

    public j(GestureDetector gestureDetector, Ref$FloatRef ref$FloatRef, Ref$BooleanRef ref$BooleanRef, float f2, in.swiggy.android.dls.titleBar.delegate.f fVar) {
        this.f59182a = gestureDetector;
        this.b = ref$FloatRef;
        this.f59183c = ref$BooleanRef;
        this.f59184d = f2;
        this.f59185e = fVar;
    }

    @Override // androidx.recyclerview.widget.h1
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        motionEvent.getClass();
        this.f59182a.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        Ref$FloatRef ref$FloatRef = this.b;
        Ref$BooleanRef ref$BooleanRef = this.f59183c;
        if (actionMasked == 0) {
            ref$FloatRef.f87426a = motionEvent.getX();
            ref$BooleanRef.f87424a = false;
            return false;
        }
        if ((actionMasked == 1 || actionMasked == 3) && !ref$BooleanRef.f87424a) {
            float x = ref$FloatRef.f87426a - motionEvent.getX();
            boolean zCanScrollHorizontally = recyclerView.canScrollHorizontally(1);
            boolean zCanScrollHorizontally2 = recyclerView.canScrollHorizontally(-1);
            float f2 = this.f59184d;
            in.swiggy.android.dls.titleBar.delegate.f fVar = this.f59185e;
            if (x > f2 && !zCanScrollHorizontally) {
                fVar.t();
                return false;
            }
            if (x < (-f2) && !zCanScrollHorizontally2) {
                fVar.u();
            }
        }
        return false;
    }
}
