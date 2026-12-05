package in.swiggy.swiggylytics.core.threading;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.models.Event;
import io.reactivex.functions.a;

/* JADX INFO: loaded from: classes3.dex */
public class SwiggyLyticsEventHandler extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f85681a;
    public SwiggylyticsCore b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f85682c;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        this.f85681a = new Handler(getLooper()) { // from class: in.swiggy.swiggylytics.core.threading.SwiggyLyticsEventHandler.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Object obj = message.obj;
                if (obj instanceof Event) {
                    SwiggyLyticsEventHandler.this.b.z((Event) obj);
                }
            }
        };
        try {
            this.f85682c.run();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
