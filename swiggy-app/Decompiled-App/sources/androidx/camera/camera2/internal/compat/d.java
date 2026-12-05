package androidx.camera.camera2.internal.compat;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.hardware.camera2.CameraCaptureSession;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.android.commonsui.ui.view.HorizontalTextLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f958a = 2;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f961e;

    public /* synthetic */ d(View view, int i2, long j2, View view2) {
        this.f960d = view;
        this.f959c = i2;
        this.b = j2;
        this.f961e = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f958a;
        long j2 = this.b;
        int i3 = this.f959c;
        Object obj = this.f961e;
        Object obj2 = this.f960d;
        switch (i2) {
            case 0:
                ((CameraCaptureSession.CaptureCallback) ((androidx.camera.camera2.internal.o) obj2).b).onCaptureSequenceCompleted((CameraCaptureSession) obj, i3, j2);
                break;
            case 1:
                HorizontalTextLayout horizontalTextLayout = (HorizontalTextLayout) obj2;
                int i4 = HorizontalTextLayout.f32462h;
                in.swiggy.android.commonsui.ui.view.m mVar = new in.swiggy.android.commonsui.ui.view.m(horizontalTextLayout, this.b, this.f959c, (in.swiggy.android.commonsui.ui.view.j) obj);
                if (!horizontalTextLayout.b.isEmpty()) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = horizontalTextLayout.b.iterator();
                    while (true) {
                        int i5 = 2;
                        if (!it.hasNext()) {
                            animatorSet.playTogether(arrayList);
                            horizontalTextLayout.f32466e.add(animatorSet);
                            animatorSet.addListener(new in.swiggy.android.clusterwidget.b(i5, horizontalTextLayout, mVar));
                            animatorSet.start();
                        } else {
                            DlsTextView dlsTextView = (DlsTextView) it.next();
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            objectAnimatorOfFloat.setDuration(300L);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView, "translationY", -horizontalTextLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.ai_search_text_translation_y));
                            objectAnimatorOfFloat2.setDuration(300L);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            arrayList.add(animatorSet2);
                        }
                    }
                } else {
                    mVar.invoke();
                }
                break;
            default:
                View view = (View) obj2;
                view.setAlpha(1.0f);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, i3);
                valueAnimatorOfInt.setDuration(j2);
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 18));
                valueAnimatorOfInt.addListener(new in.swiggy.android.clusterwidget.b(11, view, (View) obj));
                valueAnimatorOfInt.start();
                break;
        }
    }

    public /* synthetic */ d(androidx.camera.camera2.internal.o oVar, CameraCaptureSession cameraCaptureSession, int i2, long j2) {
        this.f960d = oVar;
        this.f961e = cameraCaptureSession;
        this.f959c = i2;
        this.b = j2;
    }

    public /* synthetic */ d(HorizontalTextLayout horizontalTextLayout, long j2, int i2, in.swiggy.android.commonsui.ui.view.j jVar) {
        this.f960d = horizontalTextLayout;
        this.b = j2;
        this.f959c = i2;
        this.f961e = jVar;
    }
}
