package in.swiggy.android.controllerservices.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.databinding.ObservableLong;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f39082a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.disposables.a f39083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableLong f39084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final VoiceDirectionsControllerService$onDownloadComplete$1 f39085e;

    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.controllerservices.impl.VoiceDirectionsControllerService$onDownloadComplete$1] */
    public b(FragmentActivity fragmentActivity, in.swiggy.android.analytics.newrelic.b bVar) {
        fragmentActivity.getClass();
        bVar.getClass();
        this.f39082a = fragmentActivity;
        this.b = bVar;
        this.f39083c = new io.reactivex.disposables.a();
        this.f39084d = new ObservableLong();
        this.f39085e = new BroadcastReceiver() { // from class: in.swiggy.android.controllerservices.impl.VoiceDirectionsControllerService$onDownloadComplete$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                context.getClass();
                intent.getClass();
                this.f39078a.f39084d.e(intent.getLongExtra("extra_download_id", -1L));
            }
        };
    }

    public final boolean a() {
        Context applicationContext = this.f39082a.getApplicationContext();
        applicationContext.getClass();
        return androidx.compose.ui.graphics.b.a(applicationContext, "android.permission.RECORD_AUDIO") == 0;
    }
}
