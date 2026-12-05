package com.bumptech.glide.request.target;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.x0;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import com.google.android.material.snackbar.l;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15591a;

    public /* synthetic */ g(int i2) {
        this.f15591a = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i2 = 1;
        int height = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.f15591a) {
            case 0:
                if (message.what != 1) {
                    return false;
                }
                h hVar = (h) message.obj;
                hVar.f15593d.n(hVar);
                return true;
            default:
                int i3 = message.what;
                int i4 = 3;
                if (i3 != 0) {
                    if (i3 != 1) {
                        return false;
                    }
                    l lVar = (l) message.obj;
                    int i5 = message.arg1;
                    com.google.android.material.snackbar.k kVar = lVar.f22417c;
                    AccessibilityManager accessibilityManager = lVar.o;
                    if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || kVar.getVisibility() != 0) {
                        lVar.f();
                        return true;
                    }
                    if (kVar.getAnimationMode() == 1) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.a.f21828a);
                        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.snackbar.c(lVar, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0));
                        valueAnimatorOfFloat.setDuration(75L);
                        valueAnimatorOfFloat.addListener(new com.google.android.material.snackbar.b(lVar, i5, i2));
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                    ValueAnimator valueAnimator = new ValueAnimator();
                    com.google.android.material.snackbar.k kVar2 = lVar.f22417c;
                    int height2 = kVar2.getHeight();
                    ViewGroup.LayoutParams layoutParams = kVar2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        height2 += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height2);
                    valueAnimator.setInterpolator(com.google.android.material.animation.a.b);
                    valueAnimator.setDuration(250L);
                    valueAnimator.addListener(new com.google.android.material.snackbar.b(lVar, i5, i4));
                    valueAnimator.addUpdateListener(new com.google.android.material.snackbar.c(lVar, i4, objArr == true ? 1 : 0));
                    valueAnimator.start();
                    return true;
                }
                l lVar2 = (l) message.obj;
                com.google.android.material.snackbar.k kVar3 = lVar2.f22417c;
                ViewGroup viewGroup = lVar2.f22416a;
                kVar3.setOnAttachStateChangeListener(new com.google.android.material.snackbar.h(lVar2));
                if (kVar3.getParent() == null) {
                    ViewGroup.LayoutParams layoutParams2 = kVar3.getLayoutParams();
                    if (layoutParams2 instanceof androidx.coordinatorlayout.widget.e) {
                        androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) layoutParams2;
                        BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                        com.google.android.exoplayer2.text.pgs.c cVar = baseTransientBottomBar$Behavior.f22398h;
                        cVar.getClass();
                        cVar.b = lVar2.p;
                        baseTransientBottomBar$Behavior.b = new com.google.android.gms.dynamic.d(lVar2, i4);
                        eVar.b(baseTransientBottomBar$Behavior);
                        if (lVar2.f22420f == null) {
                            eVar.f9572g = 80;
                        }
                    }
                    View view = lVar2.f22420f;
                    if (view != null) {
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        int i6 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        height = (viewGroup.getHeight() + iArr2[1]) - i6;
                    }
                    lVar2.n = height;
                    lVar2.j();
                    kVar3.setVisibility(4);
                    viewGroup.addView(kVar3);
                }
                WeakHashMap weakHashMap = x0.f10008a;
                if (kVar3.isLaidOut()) {
                    lVar2.i();
                    return true;
                }
                kVar3.setOnLayoutChangeListener(new com.google.android.exoplayer2.text.cea.i(lVar2, 7));
                return true;
        }
    }
}
