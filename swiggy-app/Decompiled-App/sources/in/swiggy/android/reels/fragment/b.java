package in.swiggy.android.reels.fragment;

import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.v0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f62453a;
    public final /* synthetic */ ReelsFragment b;

    public b(ReelsFragment reelsFragment) {
        this.b = reelsFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f62453a = motionEvent.getY();
            return true;
        }
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return true;
        }
        float y = motionEvent.getY() - this.f62453a;
        ReelsFragment reelsFragment = this.b;
        if (y < -100.0f) {
            int currentItem = ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getCurrentItem() + 1;
            v0 adapter = ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.getAdapter();
            if (currentItem < (adapter != null ? adapter.e() : -1)) {
                ((in.swiggy.android.reels.databinding.b) reelsFragment.t1()).D.i(currentItem, true);
            }
        }
        ((e) reelsFragment.u1()).H.f(false);
        SharedPreferences sharedPreferences = reelsFragment.g1;
        if (sharedPreferences != null) {
            com.facebook.appevents.internal.e.P(sharedPreferences, "food_reel_education_shown", Boolean.TRUE);
            return true;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }
}
