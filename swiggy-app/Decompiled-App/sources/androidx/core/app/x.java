package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9683f;

    public x(int i2) {
        this.f9682e = i2;
        switch (i2) {
            case 1:
                this.f9683f = new ArrayList();
                break;
        }
    }

    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        switch (this.f9682e) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle((Notification.Builder) aVar.f1042d).setBigContentTitle(this.b).bigText((CharSequence) this.f9683f);
                if (this.f9667d) {
                    bigTextStyleBigText.setSummaryText(this.f9666c);
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) aVar.f1042d).setBigContentTitle(this.b);
                if (this.f9667d) {
                    bigContentTitle.setSummaryText(this.f9666c);
                }
                Iterator it = ((ArrayList) this.f9683f).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }

    @Override // androidx.core.app.s0
    public final String d() {
        switch (this.f9682e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // androidx.core.app.s0
    public final void e(Bundle bundle) {
        switch (this.f9682e) {
            case 0:
                super.e(bundle);
                this.f9683f = bundle.getCharSequence("android.bigText");
                break;
            default:
                super.e(bundle);
                ArrayList arrayList = (ArrayList) this.f9683f;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                }
                break;
        }
    }

    public void f(String str) {
        this.f9683f = z.d(str);
    }

    public /* synthetic */ x(boolean z) {
        this.f9682e = 0;
    }
}
