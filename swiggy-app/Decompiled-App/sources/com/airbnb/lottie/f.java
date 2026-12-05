package com.airbnb.lottie;

import android.graphics.Matrix;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.logging.Level;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14285a;

    public /* synthetic */ f(DLSLottieAnimationView dLSLottieAnimationView) {
        this.f14285a = 2;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.f14285a) {
            case 0:
                f fVar = LottieAnimationView.n;
                Matrix matrix = com.airbnb.lottie.utils.k.f14569a;
                if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
                    com.airbnb.lottie.utils.d.c("Unable to load composition.", th);
                } else {
                    kotlinx.io.a.l("Unable to parse composition", th);
                }
                break;
            case 1:
                break;
            case 2:
                DLSLottieAnimationView.p.log(Level.SEVERE, th.getMessage());
                break;
            case 3:
                in.swiggy.android.commons.utils.w.l("AssetPreCacheWorker", th);
                break;
            case 4:
                in.swiggy.android.commons.utils.w.l("SplashAssetPreFetcher", th);
                break;
            default:
                OrderTrackingStatusCardView.setExpressLottieVisibiltiy$lambda$0(th);
                break;
        }
    }

    public /* synthetic */ f(int i2) {
        this.f14285a = i2;
    }
}
