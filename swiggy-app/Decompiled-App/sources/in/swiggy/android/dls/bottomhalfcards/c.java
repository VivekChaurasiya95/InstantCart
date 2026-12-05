package in.swiggy.android.dls.bottomhalfcards;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.m;
import in.swiggy.android.feature.dbbpopup.view.viewmodel.o;
import in.swiggy.dls.componentkit.databinding.l2;
import in.swiggy.dls.componentkit.databinding.y1;
import in.swiggy.dls.componentkit.reels.ReelView;
import in.swiggy.dls.componentkit.snackbar.datamodels.SnackbarItem;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43995a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f43996c;

    public /* synthetic */ c(DlsBottomHalfCard dlsBottomHalfCard, View view) {
        this.f43995a = 1;
        this.b = dlsBottomHalfCard;
        this.f43996c = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f43995a;
        Object obj = this.b;
        Object obj2 = this.f43996c;
        switch (i2) {
            case 0:
                k kVar = (k) obj2;
                DlsBottomHalfCard dlsBottomHalfCard = (DlsBottomHalfCard) obj;
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                Rect rect = new Rect();
                kVar.f44016d.getGlobalVisibleRect(rect);
                if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) || !dlsBottomHalfCard.W || !dlsBottomHalfCard.isCancelable()) {
                    return false;
                }
                dlsBottomHalfCard.dismiss();
                return true;
            case 1:
                DlsBottomHalfCard dlsBottomHalfCard2 = (DlsBottomHalfCard) obj;
                View view2 = (View) obj2;
                if (motionEvent.getAction() != 0 || !dlsBottomHalfCard2.W || !dlsBottomHalfCard2.isCancelable()) {
                    return false;
                }
                Rect rect2 = new Rect();
                view2.getHitRect(rect2);
                if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
                dlsBottomHalfCard2.dismiss();
                return true;
            case 2:
                ((Function0) obj2).invoke();
                in.swiggy.android.feature.dbbpopup.view.adapter.e eVar = ((m) obj).z;
                motionEvent.getClass();
                return eVar.a(motionEvent);
            case 3:
                ((Function0) obj2).invoke();
                in.swiggy.android.feature.dbbpopup.view.adapter.e eVar2 = ((o) obj).u;
                motionEvent.getClass();
                return eVar2.a(motionEvent);
            case 4:
                ReelView reelView = (ReelView) obj2;
                in.swiggy.dls.componentkit.reels.e eVar3 = (in.swiggy.dls.componentkit.reels.e) obj;
                int i3 = ReelView.o;
                motionEvent.getClass();
                int[] iArr = new int[2];
                y1 y1Var = reelView.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String;
                y1Var.n.getLocationInWindow(iArr);
                int i4 = iArr[0];
                int i5 = iArr[1];
                SeekBar seekBar = y1Var.n;
                int width = seekBar.getWidth() + i4;
                int height = seekBar.getHeight() + i5;
                int i6 = (int) (24.0f * reelView.getResources().getDisplayMetrics().density);
                int i7 = i5 - i6;
                int i8 = height + i6;
                int[] iArr2 = new int[2];
                y1Var.s.getLocationInWindow(iArr2);
                int iB = kotlin.math.c.b(motionEvent.getX() + iArr2[0]);
                int iB2 = kotlin.math.c.b(motionEvent.getY() + iArr2[1]);
                if (i4 <= iB && iB <= width && i7 <= iB2 && iB2 <= i8) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action != 2) {
                                if (action == 3 && reelView.f81665j) {
                                    eVar3.t.invoke();
                                    reelView.f81665j = false;
                                }
                            } else if (reelView.f81665j) {
                                int[] iArr3 = new int[2];
                                seekBar.getLocationOnScreen(iArr3);
                                seekBar.setProgress((int) r.c(((motionEvent.getRawX() - iArr3[0]) / seekBar.getWidth()) * 100.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100.0f));
                            }
                        } else if (reelView.f81665j) {
                            int[] iArr4 = new int[2];
                            seekBar.getLocationOnScreen(iArr4);
                            eVar3.r.invoke(Integer.valueOf((int) r.c(((motionEvent.getRawX() - iArr4[0]) / seekBar.getWidth()) * 100.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100.0f)));
                            eVar3.t.invoke();
                            reelView.f81665j = false;
                        }
                    } else if (!reelView.f81665j) {
                        reelView.f81665j = true;
                        eVar3.s.invoke();
                    }
                } else if (motionEvent.getAction() == 1) {
                    eVar3.v.invoke();
                }
                return true;
            default:
                l2 l2Var = ((SnackbarItem) obj2).f82049a;
                Function0 function0 = (Function0) obj;
                int i9 = SnackbarItem.f82048d;
                if (motionEvent.getAction() == 0) {
                    l2Var.f80572a.setScaleX(0.95f);
                    l2Var.f80572a.setScaleY(0.95f);
                } else {
                    if (motionEvent.getAction() != 1) {
                        return false;
                    }
                    l2Var.f80572a.setScaleX(1.0f);
                    l2Var.f80572a.setScaleY(1.0f);
                    view.performClick();
                    function0.invoke();
                }
                return true;
        }
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f43995a = i2;
        this.f43996c = obj;
        this.b = obj2;
    }
}
