package com.google.android.exoplayer2.video;

import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.util.x;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.newrelic.agent.android.sessionReplay.capture.ViewDrawInterceptor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.HorizontalTextLayout;
import in.swiggy.android.compose.screen.host.eg;
import in.swiggy.android.compose.screen.host.ig;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19840a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19842d;

    public /* synthetic */ s(long j2, TooltipHighlightFragment tooltipHighlightFragment, View view) {
        this.f19840a = 5;
        this.b = j2;
        this.f19841c = tooltipHighlightFragment;
        this.f19842d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = 0;
        switch (this.f19840a) {
            case 0:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.f19841c;
                Object obj = this.f19842d;
                long j2 = this.b;
                b0 b0Var = (b0) aVar.f73123c;
                int i3 = x.f19759a;
                e0 e0Var = b0Var.f17084a;
                v vVar = e0Var.r;
                com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                vVar.i(aVarG, 26, new androidx.camera.core.impl.utils.futures.h(j2, aVarG, obj, 3));
                if (e0Var.R == obj) {
                    e0Var.f17199l.f(26, new coil.request.f(14));
                }
                break;
            case 1:
                ((CrashlyticsCore) this.f19841c).lambda$log$2(this.b, (String) this.f19842d);
                break;
            case 2:
                ((ViewDrawInterceptor) this.f19841c).lambda$Intercept$0(this.b, (View[]) this.f19842d);
                break;
            case 3:
                HorizontalTextLayout horizontalTextLayout = (HorizontalTextLayout) this.f19841c;
                DlsTextView dlsTextView = (DlsTextView) this.f19842d;
                long j3 = this.b;
                boolean z = horizontalTextLayout.f32467f;
                ArrayList arrayList = horizontalTextLayout.f32466e;
                if (!z) {
                    dlsTextView.setVisibility(0);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView, "alpha", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    objectAnimatorOfFloat.setDuration(j3);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView, "translationY", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat2.setDuration(j3);
                    arrayList.add(objectAnimatorOfFloat);
                    arrayList.add(objectAnimatorOfFloat2);
                    objectAnimatorOfFloat.start();
                    objectAnimatorOfFloat2.start();
                    break;
                }
                break;
            case 4:
                ig igVar = (ig) this.f19841c;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) this.f19842d;
                long j4 = this.b;
                View view = igVar.f35080l;
                if (view != null && view.isShown() && view.hasWindowFocus() && !igVar.q && igVar.p == j4 && igVar.d(toolTipTargetData.b) != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    in.swiggy.android.instamart_tooltip_kit.u.f54447g = false;
                    SharedPreferences sharedPreferences = igVar.f35070a;
                    IFeatureFlags iFeatureFlags = igVar.b;
                    eg egVar = new eg(igVar, i2);
                    sharedPreferences.getClass();
                    iFeatureFlags.getClass();
                    in.swiggy.android.instamart_tooltip_kit.u.C(toolTipTargetData, egVar, sharedPreferences, iFeatureFlags);
                }
                break;
            case 5:
                long j5 = this.b;
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) this.f19841c;
                View view2 = (View) this.f19842d;
                if (j5 == tooltipHighlightFragment.Y && view2 == tooltipHighlightFragment.getView() && tooltipHighlightFragment.isAdded() && !tooltipHighlightFragment.X && tooltipHighlightFragment.W != null) {
                    tooltipHighlightFragment.X = true;
                    tooltipHighlightFragment.y1();
                    break;
                }
                break;
            default:
                OfferFlippingView.a((OfferFlippingView) this.f19841c, (Ref$ObjectRef) this.f19842d, this.b);
                break;
        }
    }

    public /* synthetic */ s(long j2, Object obj, Object obj2, int i2) {
        this.f19840a = i2;
        this.f19841c = obj;
        this.f19842d = obj2;
        this.b = j2;
    }

    public /* synthetic */ s(Object obj, long j2, Serializable serializable, int i2) {
        this.f19840a = i2;
        this.f19841c = obj;
        this.b = j2;
        this.f19842d = serializable;
    }
}
