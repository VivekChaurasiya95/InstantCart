package com.mixpanel.android.sessionreplay;

import android.view.View;
import androidx.camera.camera2.internal.w1;
import com.newrelic.agent.android.sessionReplay.SessionReplayActivityLifecycleCallbacks;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements curtains.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23625a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f23625a = i2;
        this.b = obj;
    }

    @Override // curtains.e
    public final void a(View view, boolean z) {
        int i2 = this.f23625a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                view.getClass();
                if (z) {
                    synchronized (hVar) {
                        hVar.d(view);
                    }
                    return;
                } else {
                    synchronized (hVar) {
                        hVar.b(view);
                    }
                    return;
                }
            case 1:
                ((SessionReplayActivityLifecycleCallbacks) obj).lambda$onActivityResumed$0(view, z);
                return;
            default:
                in.swiggy.android.screenshotcapture.internal.recording.h hVar2 = (in.swiggy.android.screenshotcapture.internal.recording.h) obj;
                view.getClass();
                hVar2.f63124e.post(new w1(view, z, hVar2, 7));
                return;
        }
    }
}
