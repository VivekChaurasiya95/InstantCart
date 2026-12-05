package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.e2;
import com.google.android.gms.ads.internal.client.q;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.m;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbgk;
import in.swiggy.android.mvvm.home.e1;

/* JADX INFO: loaded from: classes4.dex */
public final class NativeAdView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f20248a;
    public final zzbgk b;

    public NativeAdView(Context context) {
        super(context);
        this.f20248a = c(context);
        this.b = d();
    }

    public static void b(NativeAdView nativeAdView, m mVar) {
        zzbgk zzbgkVar = nativeAdView.b;
        if (zzbgkVar == null) {
            return;
        }
        try {
            if (mVar instanceof e2) {
                zzbgkVar.zzdz(((e2) mVar).f20083a);
            } else if (mVar == null) {
                zzbgkVar.zzdz(null);
            } else {
                com.google.android.gms.ads.internal.util.client.e.b("Use MediaContent provided by NativeAd.getMediaContent");
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call setMediaContent on delegate", e2);
        }
    }

    public final View a(String str) {
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar != null) {
            try {
                com.google.android.gms.dynamic.a aVarZzb = zzbgkVar.zzb(str);
                if (aVarZzb != null) {
                    return (View) com.google.android.gms.dynamic.b.k(aVarZzb);
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.d("Unable to call getAssetView on delegate", e2);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
        super.bringChildToFront(this.f20248a);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f20248a;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    public final FrameLayout c(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        return frameLayout;
    }

    public final zzbgk d() {
        if (isInEditMode()) {
            return null;
        }
        r rVar = u.f20132e.b;
        FrameLayout frameLayout = this.f20248a;
        Context context = frameLayout.getContext();
        rVar.getClass();
        return (zzbgk) new q(rVar, this, frameLayout, context).d(context, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar != null) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlO)).booleanValue()) {
                try {
                    zzbgkVar.zzd(new com.google.android.gms.dynamic.b(motionEvent));
                } catch (RemoteException e2) {
                    com.google.android.gms.ads.internal.util.client.e.d("Unable to call handleTouchEvent on delegate", e2);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(View view, String str) {
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar == null) {
            return;
        }
        try {
            zzbgkVar.zzdx(str, new com.google.android.gms.dynamic.b(view));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call setAssetView on delegate", e2);
        }
    }

    public a getAdChoicesView() {
        a("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return a("3005");
    }

    public final View getBodyView() {
        return a("3004");
    }

    public final View getCallToActionView() {
        return a("3002");
    }

    public final View getHeadlineView() {
        return a("3001");
    }

    public final View getIconView() {
        return a("3003");
    }

    public final View getImageView() {
        return a("3008");
    }

    public final MediaView getMediaView() {
        View viewA = a("3010");
        if (viewA instanceof MediaView) {
            return (MediaView) viewA;
        }
        if (viewA == null) {
            return null;
        }
        com.google.android.gms.ads.internal.util.client.e.b("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return a("3007");
    }

    public final View getStarRatingView() {
        return a("3009");
    }

    public final View getStoreView() {
        return a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar == null) {
            return;
        }
        try {
            zzbgkVar.zze(new com.google.android.gms.dynamic.b(view), i2);
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call onVisibilityChanged on delegate", e2);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.f20248a);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f20248a == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(a aVar) {
        e(aVar, "3011");
    }

    public final void setAdvertiserView(View view) {
        e(view, "3005");
    }

    public final void setBodyView(View view) {
        e(view, "3004");
    }

    public final void setCallToActionView(View view) {
        e(view, "3002");
    }

    public final void setClickConfirmingView(View view) {
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar == null) {
            return;
        }
        try {
            zzbgkVar.zzdy(new com.google.android.gms.dynamic.b(view));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call setClickConfirmingView on delegate", e2);
        }
    }

    public final void setHeadlineView(View view) {
        e(view, "3001");
    }

    public final void setIconView(View view) {
        e(view, "3003");
    }

    public final void setImageView(View view) {
        e(view, "3008");
    }

    public final void setMediaView(MediaView mediaView) {
        e(mediaView, "3010");
        if (mediaView == null) {
            return;
        }
        com.google.android.exoplayer2.text.pgs.c cVar = new com.google.android.exoplayer2.text.pgs.c(this, 2);
        synchronized (mediaView) {
            mediaView.f20246e = cVar;
            if (mediaView.b) {
                b(this, mediaView.f20243a);
            }
        }
        e1 e1Var = new e1(this);
        synchronized (mediaView) {
            mediaView.f20247f = e1Var;
            if (mediaView.f20245d) {
                ImageView.ScaleType scaleType = mediaView.f20244c;
                zzbgk zzbgkVar = this.b;
                if (zzbgkVar != null && scaleType != null) {
                    try {
                        zzbgkVar.zzdA(new com.google.android.gms.dynamic.b(scaleType));
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.d("Unable to call setMediaViewImageScaleType on delegate", e2);
                    }
                }
            }
        }
    }

    public void setNativeAd(@NonNull NativeAd nativeAd) {
        zzbgk zzbgkVar = this.b;
        if (zzbgkVar == null) {
            return;
        }
        try {
            zzbgkVar.zzdB((com.google.android.gms.dynamic.a) nativeAd.zza());
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call setNativeAd on delegate", e2);
        }
    }

    public final void setPriceView(View view) {
        e(view, "3007");
    }

    public final void setStarRatingView(View view) {
        e(view, "3009");
    }

    public final void setStoreView(View view) {
        e(view, "3006");
    }

    public NativeAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20248a = c(context);
        this.b = d();
    }

    public NativeAdView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f20248a = c(context);
        this.b = d();
    }

    public NativeAdView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f20248a = c(context);
        this.b = d();
    }
}
