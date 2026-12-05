package in.swiggy.android.screenshotcapture.internal.recording;

import android.app.Activity;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.screenshotcapture.kit.m;
import kotlin.jvm.internal.PropertyReference0;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f63119a;

    public f(h hVar) {
        this.f63119a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Activity activity;
        h hVar = this.f63119a;
        CaptureTrigger captureTrigger = CaptureTrigger.EVENT;
        if (hVar.f63125f && ((Boolean) hVar.f63122c.invoke()).booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - hVar.f63127h >= ((in.swiggy.android.screenshotcapture.kit.a) ((PropertyReference0) hVar.f63123d).get()).v && (activity = hVar.f63126g) != null) {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    activity = null;
                }
                if (activity != null) {
                    hVar.f63127h = jCurrentTimeMillis;
                    Object obj = hVar.f63121a.get();
                    obj.getClass();
                    String str = (String) ((ScreenshotRecordingManager$ensureRecorder$1) hVar.b).invoke(hVar.f63126g);
                    boolean z = hVar.f63130k;
                    hVar.f63130k = false;
                    ((in.swiggy.android.screenshotcapture.internal.b) ((m) obj)).b(new in.swiggy.android.screenshotcapture.kit.b(str, captureTrigger, activity, z), null);
                }
            }
        }
        h hVar2 = this.f63119a;
        hVar2.f63124e.postDelayed(this, ((in.swiggy.android.screenshotcapture.kit.a) ((PropertyReference0) hVar2.f63123d).get()).u);
    }
}
