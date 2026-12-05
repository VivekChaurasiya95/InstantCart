package in.swiggy.android.mxn.feature.stackedwidget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f59180a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.titleBar.delegate.f f59181c;

    public i(RecyclerView recyclerView, Ref$BooleanRef ref$BooleanRef, in.swiggy.android.dls.titleBar.delegate.f fVar) {
        this.f59180a = recyclerView;
        this.b = ref$BooleanRef;
        this.f59181c = fVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        motionEvent2.getClass();
        RecyclerView recyclerView = this.f59180a;
        boolean zCanScrollHorizontally = recyclerView.canScrollHorizontally(1);
        boolean zCanScrollHorizontally2 = recyclerView.canScrollHorizontally(-1);
        in.swiggy.android.dls.titleBar.delegate.f fVar = this.f59181c;
        Ref$BooleanRef ref$BooleanRef = this.b;
        if (f2 < -100.0f && !zCanScrollHorizontally) {
            ref$BooleanRef.f87424a = true;
            fVar.t();
            return true;
        }
        if (f2 <= 100.0f || zCanScrollHorizontally2) {
            return false;
        }
        ref$BooleanRef.f87424a = true;
        fVar.u();
        return true;
    }
}
