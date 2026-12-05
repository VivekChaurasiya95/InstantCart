package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.e2;
import com.google.android.gms.ads.m;
import com.google.android.gms.internal.ads.zzbgk;
import com.google.android.gms.internal.ads.zzbha;
import in.swiggy.android.mvvm.home.e1;

/* JADX INFO: loaded from: classes4.dex */
public class MediaView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f20243a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView.ScaleType f20244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.exoplayer2.text.pgs.c f20246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e1 f20247f;

    public MediaView(Context context) {
        super(context);
    }

    public m getMediaContent() {
        return this.f20243a;
    }

    public void setImageScaleType(@NonNull ImageView.ScaleType scaleType) {
        zzbgk zzbgkVar;
        this.f20245d = true;
        this.f20244c = scaleType;
        e1 e1Var = this.f20247f;
        if (e1Var == null || (zzbgkVar = ((NativeAdView) e1Var.f57568a).b) == null || scaleType == null) {
            return;
        }
        try {
            zzbgkVar.zzdA(new com.google.android.gms.dynamic.b(scaleType));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("Unable to call setMediaViewImageScaleType on delegate", e2);
        }
    }

    public void setMediaContent(m mVar) {
        boolean zZzl;
        boolean zZzr;
        this.b = true;
        this.f20243a = mVar;
        com.google.android.exoplayer2.text.pgs.c cVar = this.f20246e;
        if (cVar != null) {
            NativeAdView.b((NativeAdView) cVar.b, mVar);
        }
        if (mVar == null) {
            return;
        }
        try {
            zzbha zzbhaVar = ((e2) mVar).b;
            if (zzbhaVar != null) {
                boolean zZzk = false;
                try {
                    zZzl = ((e2) mVar).f20083a.zzl();
                } catch (RemoteException e2) {
                    com.google.android.gms.ads.internal.util.client.e.d("", e2);
                    zZzl = false;
                }
                if (!zZzl) {
                    try {
                        zZzk = ((e2) mVar).f20083a.zzk();
                    } catch (RemoteException e3) {
                        com.google.android.gms.ads.internal.util.client.e.d("", e3);
                    }
                    if (zZzk) {
                        zZzr = zzbhaVar.zzr(new com.google.android.gms.dynamic.b(this));
                    }
                    removeAllViews();
                }
                zZzr = zzbhaVar.zzs(new com.google.android.gms.dynamic.b(this));
                if (zZzr) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException e4) {
            removeAllViews();
            com.google.android.gms.ads.internal.util.client.e.d("", e4);
        }
    }

    public MediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MediaView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public MediaView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }
}
