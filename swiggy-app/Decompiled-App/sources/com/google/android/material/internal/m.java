package com.google.android.material.internal;

import android.animation.Animator;
import android.os.Build;
import android.view.View;
import androidx.core.view.k2;
import androidx.core.view.m0;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.screenshotcapture.kit.c0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22198a;

    public /* synthetic */ m(int i2) {
        this.f22198a = i2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f22198a) {
            case 0:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = x0.f10008a;
                m0.c(view);
                break;
            case 1:
                view.getClass();
                Object tag = view.getTag(in.swiggy.android.commonapp.h.mixpanel_sensitive_target_tag);
                View view2 = tag instanceof View ? (View) tag : null;
                if (view2 != null) {
                    view2.post(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 6));
                }
                break;
            case 2:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                if (Build.VERSION.SDK_INT > 27) {
                    view.requestApplyInsets();
                } else {
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    k2 k2VarA = p0.a(view);
                    if (k2VarA == null) {
                        view.requestApplyInsets();
                    } else {
                        x0.d(view, k2VarA);
                    }
                }
                break;
            case 3:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
            case 4:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
            case 5:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
            case 6:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap3 = x0.f10008a;
                m0.c(view);
                break;
            case 7:
                view.getClass();
                break;
            default:
                view.getClass();
                if (view instanceof RecyclerView) {
                    in.swiggy.android.widget.clustercard.c.a((RecyclerView) view);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f22198a) {
            case 0:
                break;
            case 1:
                view.getClass();
                Object tag = view.getTag(in.swiggy.android.commonapp.h.mixpanel_sensitive_target_tag);
                View view2 = tag instanceof View ? (View) tag : null;
                if (view2 != null) {
                    in.swiggy.android.analytics.mixpanel.b.a(view2, "xml");
                    c0.a(view2);
                }
                break;
            case 2:
                view.getClass();
                break;
            case 3:
                view.getClass();
                break;
            case 4:
                view.getClass();
                break;
            case 5:
                view.getClass();
                break;
            case 6:
                view.getClass();
                break;
            case 7:
                view.getClass();
                Object tag2 = view.getTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag);
                Animator animator = tag2 instanceof Animator ? (Animator) tag2 : null;
                if (animator != null) {
                    animator.removeAllListeners();
                    animator.cancel();
                }
                view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag, null);
                view.removeOnAttachStateChangeListener(this);
                view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_detach_listener_added_tag, Boolean.FALSE);
                break;
            default:
                view.getClass();
                break;
        }
    }

    private final void a(View view) {
    }
}
