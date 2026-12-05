package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.splitinstall.internal.r;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static p f22833j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f22834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzo f22835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f22836i;

    public p(Context context, zzo zzoVar) {
        super(new com.google.android.play.core.appupdate.internal.l("SplitInstallListenerRegistry", 1), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.f22834g = new Handler(Looper.getMainLooper());
        this.f22836i = new LinkedHashSet();
        this.f22835h = zzoVar;
    }

    public static synchronized p b(Context context) {
        try {
            if (f22833j == null) {
                f22833j = new p(context, zzo.INSTANCE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22833j;
    }

    public final synchronized void c(b bVar) {
        try {
            Iterator it = new LinkedHashSet(this.f22836i).iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.feature.kycDownloader.k) it.next()).a(bVar);
            }
            synchronized (this) {
                Iterator it2 = new HashSet(this.f22812d).iterator();
                while (it2.hasNext()) {
                    ((com.google.android.play.core.listener.a) it2.next()).a(bVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
