package androidx.emoji2.text;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.google.android.gms.internal.time.zzax;
import com.google.android.gms.internal.time.zzbm;
import com.google.android.gms.internal.time.zzbt;
import com.google.android.gms.internal.time.zzbw;
import com.google.android.gms.internal.time.zzby;
import com.google.android.gms.internal.time.zzca;
import com.google.android.gms.internal.time.zzcb;
import com.google.android.gms.internal.time.zzs;
import com.google.android.gms.tasks.Task;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements h, com.google.android.gms.tasks.c, in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10583a;

    public l(Context context) {
        this.f10583a = context.getApplicationContext();
    }

    @Override // androidx.emoji2.text.h
    public void a(in.swiggy.android.discovery.viewmodels.l lVar) {
        a aVar = new a("EmojiCompatInitializer", 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), aVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new androidx.camera.camera2.internal.compat.g(10, this, lVar, threadPoolExecutor));
    }

    @Override // in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a
    public NetworkQuality b() {
        Object systemService = this.f10583a.getApplicationContext().getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null) {
            return NetworkQuality.UNKNOWN;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return NetworkQuality.UNKNOWN;
        }
        int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
        if (linkDownstreamBandwidthKbps >= 10000) {
            return NetworkQuality.EXCELLENT;
        }
        if (linkDownstreamBandwidthKbps >= 5000) {
            return NetworkQuality.GOOD;
        }
        if (linkDownstreamBandwidthKbps >= 2000) {
            return NetworkQuality.MODERATE;
        }
        return linkDownstreamBandwidthKbps > 0 ? NetworkQuality.POOR : NetworkQuality.UNKNOWN;
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        if (!task.r()) {
            return zzca.zza(task);
        }
        zzby zzbyVar = new zzby((zzax) task.n());
        Context context = this.f10583a;
        return com.bumptech.glide.d.J(new zzbm(new zzbt(zzbyVar, new zzs(androidx.compose.ui.graphics.b.d(context), zzcb.zza("TrustedTimeClientAdapter"))), zzbw.zza(context)));
    }

    public /* synthetic */ l(Context context, boolean z) {
        this.f10583a = context;
    }
}
