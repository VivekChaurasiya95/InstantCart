package in.swiggy.android.feature.homevideopopup.gesture;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.utils.k;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetector f49139a;
    public final ObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f49140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f49141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f49142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49144g;

    public b(GestureDetector gestureDetector, in.swiggy.android.feature.homevideopopup.model.b bVar, ObservableBoolean observableBoolean, Function1 function1) {
        observableBoolean.getClass();
        this.f49139a = gestureDetector;
        this.b = observableBoolean;
        this.f49140c = function1;
        this.f49143f = bVar.f49152a;
        this.f49144g = bVar.b;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float fAbs;
        view.getClass();
        motionEvent.getClass();
        if (!this.f49139a.onTouchEvent(motionEvent)) {
            if (!this.b.b) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f49141d = view.getX() - motionEvent.getRawX();
                    this.f49142e = view.getY() - motionEvent.getRawY();
                    return true;
                }
                if (action != 2) {
                    return false;
                }
                float rawX = motionEvent.getRawX() + this.f49141d;
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (rawX <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fAbs = 0.0f;
                } else {
                    float rawX2 = motionEvent.getRawX() + this.f49141d + view.getWidth();
                    float f3 = this.f49144g;
                    fAbs = rawX2 >= f3 ? Math.abs(f3 - view.getWidth()) : motionEvent.getRawX() + this.f49141d;
                }
                if (motionEvent.getRawY() + this.f49142e > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float rawY = motionEvent.getRawY() + this.f49142e;
                    int iF = k.f(56);
                    int i2 = this.f49143f;
                    f2 = rawY >= ((float) ((i2 - iF) - view.getHeight())) ? (i2 - k.f(56)) - view.getHeight() : motionEvent.getRawY() + this.f49142e;
                }
                view.setX(fAbs);
                view.setY(f2);
                return true;
            }
            if (motionEvent.getAction() == 1) {
                this.f49140c.invoke(Boolean.FALSE);
            }
        }
        return true;
    }
}
