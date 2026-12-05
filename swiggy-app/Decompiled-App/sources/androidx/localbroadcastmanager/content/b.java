package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentFilter f10899a;
    public final BroadcastReceiver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10901d;

    public b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f10899a = intentFilter;
        this.b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.b);
        sb.append(" filter=");
        sb.append(this.f10899a);
        if (this.f10901d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
