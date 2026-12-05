package in.swiggy.android.dls.filterchip.active;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.f2;
import androidx.constraintlayout.widget.e;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.internal.k;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;
import in.swiggy.android.food.pmm.h;
import in.swiggy.android.food.pmm.i;
import in.swiggy.android.track.v4.service.l;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45028a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45030d;

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f45028a = i2;
        this.b = obj;
        this.f45029c = obj2;
        this.f45030d = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f45028a;
        Object obj = this.f45030d;
        Object obj2 = this.f45029c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ActiveChip.m((ActiveChip) obj3, (Ref$IntRef) obj2, (Ref$IntRef) obj, valueAnimator);
                break;
            case 1:
                FrameLayout frameLayout = (FrameLayout) obj2;
                RecyclerView recyclerView = (RecyclerView) obj;
                valueAnimator.getClass();
                if (((RatingSampleHalfCardFragment) obj3).isAdded() && frameLayout.isAttachedToWindow()) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    int iIntValue = ((Integer) animatedValue).intValue();
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    layoutParams.height = iIntValue;
                    frameLayout.setLayoutParams(layoutParams);
                    recyclerView.C0();
                    recyclerView.u0(0);
                    break;
                }
                break;
            case 2:
                FrameLayout frameLayout2 = (FrameLayout) obj2;
                RecyclerView recyclerView2 = (RecyclerView) obj;
                valueAnimator.getClass();
                if (((RatingBottomSheetDialogFragment) obj3).isAdded() && frameLayout2.isAttachedToWindow()) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    animatedValue2.getClass();
                    int iIntValue2 = ((Integer) animatedValue2).intValue();
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    layoutParams2.height = iIntValue2;
                    frameLayout2.setLayoutParams(layoutParams2);
                    recyclerView2.C0();
                    recyclerView2.u0(0);
                    break;
                }
                break;
            case 3:
                h hVar = (h) obj2;
                h hVar2 = (h) obj;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                int i3 = hVar.f51032a;
                int iB = kotlin.math.c.b(((hVar2.f51032a - i3) * fFloatValue) + i3);
                int i4 = hVar.b;
                ((i) obj3).b(h.a(hVar, iB, kotlin.math.c.b(((hVar2.b - i4) * fFloatValue) + i4), 12));
                break;
            case 4:
                e eVar = (e) obj2;
                in.swiggy.android.track.databinding.h hVar3 = (in.swiggy.android.track.databinding.h) obj;
                valueAnimator.getClass();
                if (!((l) obj3).p()) {
                    valueAnimator.cancel();
                } else {
                    eVar.setMargins(0, 0, 16, Integer.parseInt(valueAnimator.getAnimatedValue().toString()));
                    hVar3.B.f10142e.setLayoutParams(eVar);
                }
                break;
            default:
                f2.h0((f2) obj3, (String) obj2, (String) obj, ((Float) k.f(valueAnimator)).floatValue());
                break;
        }
    }
}
