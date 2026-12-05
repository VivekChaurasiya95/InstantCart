package in.swiggy.android.screenshotcapture.internal.recording;

import android.app.Activity;
import in.swiggy.android.screenshotcapture.kit.CaptureTrigger;
import in.swiggy.android.screenshotcapture.kit.m;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63117a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f63118c;

    public /* synthetic */ e(h hVar, Object obj, int i2) {
        this.f63117a = i2;
        this.b = hVar;
        this.f63118c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f63117a) {
            case 0:
                h hVar = this.b;
                Activity activity = (Activity) this.f63118c;
                if (hVar.f63125f && !hVar.f63128i) {
                    m mVar = (m) hVar.f63121a.get();
                    String str = (String) ((ScreenshotRecordingManager$ensureRecorder$1) hVar.b).invoke(hVar.f63126g);
                    CaptureTrigger captureTrigger = CaptureTrigger.LIFECYCLE;
                    boolean z = hVar.f63130k;
                    hVar.f63130k = false;
                    ((in.swiggy.android.screenshotcapture.internal.b) mVar).b(new in.swiggy.android.screenshotcapture.kit.b(str, captureTrigger, activity, z), new in.swiggy.android.nux.login.b(hVar, 17));
                    break;
                }
                break;
            default:
                h hVar2 = this.b;
                in.swiggy.android.screenshotcapture.kit.f fVar = (in.swiggy.android.screenshotcapture.kit.f) this.f63118c;
                if (hVar2.f63125f && (fVar instanceof in.swiggy.android.screenshotcapture.kit.e)) {
                    hVar2.f63128i = true;
                    hVar2.f63127h = System.currentTimeMillis();
                }
                break;
        }
    }
}
