package in.swiggy.android.foodcommons.adapters;

import android.view.MotionEvent;
import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51339a;
    public final /* synthetic */ Haptic b;

    public /* synthetic */ a(Haptic haptic, int i2) {
        this.f51339a = i2;
        this.b = haptic;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f51339a;
        Haptic haptic = this.b;
        switch (i2) {
            case 0:
                if (motionEvent.getAction() == 0 && view.hasOnClickListeners() && view.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                }
                break;
            default:
                if (motionEvent.getAction() == 0 && view.hasOnClickListeners() && view.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                }
                break;
        }
        return false;
    }
}
