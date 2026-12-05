package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55094a;
    public final /* synthetic */ SplitPageOverlayFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutCompat f55095c;

    public /* synthetic */ b(SplitPageOverlayFragment splitPageOverlayFragment, LinearLayoutCompat linearLayoutCompat, int i2) {
        this.f55094a = i2;
        this.b = splitPageOverlayFragment;
        this.f55095c = linearLayoutCompat;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01db  */
    /* JADX WARN: Code duplicated, block: B:80:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x020b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0219  */
    /* JADX WARN: Code duplicated, block: B:84:0x021d  */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if (r14 != 3) goto L9;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float fAbs;
        int i2 = this.f55094a;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        LinearLayoutCompat linearLayoutCompat = this.f55095c;
        SplitPageOverlayFragment splitPageOverlayFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                view.getClass();
                RecyclerView recyclerView = (RecyclerView) view;
                int action = motionEvent.getAction();
                if (action == 0) {
                    splitPageOverlayFragment.p0 = motionEvent.getRawY();
                    splitPageOverlayFragment.c1 = false;
                    splitPageOverlayFragment.C1().clear();
                    splitPageOverlayFragment.C1().addMovement(motionEvent);
                } else if (action == 1) {
                    splitPageOverlayFragment.p0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    splitPageOverlayFragment.C1().addMovement(motionEvent);
                    splitPageOverlayFragment.C1().computeCurrentVelocity(1000);
                    fAbs = Math.abs(splitPageOverlayFragment.C1().getYVelocity());
                    if (splitPageOverlayFragment.c1) {
                        if (fAbs > splitPageOverlayFragment.g1) {
                            if (splitPageOverlayFragment.C0) {
                                com.swiggy.gandalf.widgets.v2.h.g(linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(Math.min((long) ((Math.abs(linearLayoutCompat.getTranslationY()) / fAbs) * 1000.0f), 100L))).withEndAction(new c(recyclerView, fAbs, 0)).start();
                            } else {
                                splitPageOverlayFragment.B1();
                            }
                        } else if (linearLayoutCompat.getTranslationY() > linearLayoutCompat.getHeight() / 3) {
                            splitPageOverlayFragment.B1();
                        } else {
                            linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(150L).start();
                        }
                        splitPageOverlayFragment.c1 = false;
                        return true;
                    }
                } else if (action == 2) {
                    splitPageOverlayFragment.C0 = motionEvent.getRawY() < splitPageOverlayFragment.A0;
                    splitPageOverlayFragment.A0 = motionEvent.getRawY();
                    VelocityTracker velocityTrackerC1 = splitPageOverlayFragment.C1();
                    if (velocityTrackerC1 != null) {
                        velocityTrackerC1.addMovement(motionEvent);
                    }
                    if ((!recyclerView.canScrollVertically(-1) && motionEvent.getRawY() > splitPageOverlayFragment.p0) || linearLayoutCompat.getTranslationY() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        if (!splitPageOverlayFragment.c1) {
                            splitPageOverlayFragment.p0 = motionEvent.getRawY();
                            splitPageOverlayFragment.c1 = true;
                        }
                        linearLayoutCompat.setTranslationY(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, motionEvent.getRawY() - splitPageOverlayFragment.p0));
                        return true;
                    }
                } else if (action == 3) {
                    splitPageOverlayFragment.p0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    splitPageOverlayFragment.C1().addMovement(motionEvent);
                    splitPageOverlayFragment.C1().computeCurrentVelocity(1000);
                    fAbs = Math.abs(splitPageOverlayFragment.C1().getYVelocity());
                    if (splitPageOverlayFragment.c1) {
                        if (fAbs > splitPageOverlayFragment.g1) {
                            if (splitPageOverlayFragment.C0) {
                                splitPageOverlayFragment.B1();
                            } else {
                                com.swiggy.gandalf.widgets.v2.h.g(linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(Math.min((long) ((Math.abs(linearLayoutCompat.getTranslationY()) / fAbs) * 1000.0f), 100L))).withEndAction(new c(recyclerView, fAbs, 0)).start();
                            }
                        } else if (linearLayoutCompat.getTranslationY() > linearLayoutCompat.getHeight() / 3) {
                            splitPageOverlayFragment.B1();
                        } else {
                            linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(150L).start();
                        }
                        splitPageOverlayFragment.c1 = false;
                        return true;
                    }
                }
                return false;
            default:
                in.swiggy.android.commonapp.navigator.e eVar2 = SplitPageOverlayFragment.W1;
                int action2 = motionEvent.getAction();
                if (action2 != 0) {
                    if (action2 != 1) {
                        if (action2 == 2) {
                            splitPageOverlayFragment.C0 = motionEvent.getRawY() < splitPageOverlayFragment.A0;
                            splitPageOverlayFragment.A0 = motionEvent.getRawY();
                            splitPageOverlayFragment.C1().addMovement(motionEvent);
                            if (!splitPageOverlayFragment.c1) {
                                splitPageOverlayFragment.p0 = motionEvent.getRawY();
                                splitPageOverlayFragment.c1 = true;
                            }
                            linearLayoutCompat.setTranslationY(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, motionEvent.getRawY() - splitPageOverlayFragment.p0)));
                            return true;
                        }
                    }
                    splitPageOverlayFragment.C1().addMovement(motionEvent);
                    if (!splitPageOverlayFragment.c1) {
                        if (splitPageOverlayFragment.e1) {
                            splitPageOverlayFragment.B1();
                        }
                        splitPageOverlayFragment.e1 = false;
                        return true;
                    }
                    splitPageOverlayFragment.C1().computeCurrentVelocity(1000);
                    float fAbs2 = Math.abs(splitPageOverlayFragment.C1().getYVelocity());
                    if (fAbs2 > splitPageOverlayFragment.g1) {
                        if (splitPageOverlayFragment.C0) {
                            linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(Math.min((long) ((Math.abs(linearLayoutCompat.getTranslationY()) / fAbs2) * 1000.0f), 100L)).setInterpolator(new DecelerateInterpolator()).start();
                        } else {
                            splitPageOverlayFragment.B1();
                        }
                    } else if (linearLayoutCompat.getTranslationY() > linearLayoutCompat.getHeight() / 3) {
                        splitPageOverlayFragment.B1();
                    } else {
                        linearLayoutCompat.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(150L).start();
                    }
                    splitPageOverlayFragment.c1 = false;
                    return true;
                }
                Float fValueOf = null;
                if (((h) splitPageOverlayFragment.u1()).Z3()) {
                    View view2 = (View) ((in.swiggy.android.instamartcommons.databinding.c) splitPageOverlayFragment.t1()).D.f6553c;
                    if (view2 != null) {
                        fValueOf = Float.valueOf(view2.getY());
                    }
                } else {
                    View view3 = (View) ((in.swiggy.android.instamartcommons.databinding.c) splitPageOverlayFragment.t1()).C.f6553c;
                    if (view3 != null) {
                        fValueOf = Float.valueOf(view3.getY());
                    }
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                }
                if (fFloatValue > motionEvent.getY()) {
                    splitPageOverlayFragment.e1 = true;
                }
                splitPageOverlayFragment.p0 = motionEvent.getRawY();
                splitPageOverlayFragment.c1 = false;
                splitPageOverlayFragment.C1().clear();
                splitPageOverlayFragment.C1().addMovement(motionEvent);
                return false;
        }
    }
}
