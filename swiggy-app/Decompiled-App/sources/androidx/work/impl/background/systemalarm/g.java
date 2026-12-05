package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.utils.p;
import androidx.work.r;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12475a;
    public final h b;

    public /* synthetic */ g(h hVar, int i2) {
        this.f12475a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.work.impl.utils.taskexecutor.b bVar;
        g gVar;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.f12475a) {
            case 0:
                synchronized (this.b.f12482g) {
                    h hVar = this.b;
                    hVar.f12483h = (Intent) hVar.f12482g.get(0);
                    break;
                }
                Intent intent = this.b.f12483h;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.b.f12483h.getIntExtra("KEY_START_ID", 0);
                    r rVarE = r.e();
                    String str = h.f12476k;
                    rVarE.a(str, "Processing command " + this.b.f12483h + ", " + intExtra);
                    PowerManager.WakeLock wakeLockA = p.a(this.b.f12477a, action + " (" + intExtra + ")");
                    int i2 = 1;
                    try {
                        r.e().a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.acquire();
                        h hVar2 = this.b;
                        hVar2.f12481f.a(hVar2.f12483h, intExtra, hVar2);
                        r.e().a(str, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                        wakeLockA.release();
                        h hVar3 = this.b;
                        bVar = ((androidx.work.impl.utils.taskexecutor.c) hVar3.b).f12778d;
                        gVar = new g(hVar3, i2);
                    } catch (Throwable th) {
                        try {
                            r rVarE2 = r.e();
                            String str2 = h.f12476k;
                            rVarE2.d(str2, "Unexpected error in onHandleIntent", th);
                            r.e().a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            h hVar4 = this.b;
                            bVar = ((androidx.work.impl.utils.taskexecutor.c) hVar4.b).f12778d;
                            gVar = new g(hVar4, i2);
                        } catch (Throwable th2) {
                            r.e().a(h.f12476k, "Releasing operation wake lock (" + action + ") " + wakeLockA);
                            wakeLockA.release();
                            h hVar5 = this.b;
                            ((androidx.work.impl.utils.taskexecutor.c) hVar5.b).f12778d.execute(new g(hVar5, i2));
                            throw th2;
                        }
                    }
                    bVar.execute(gVar);
                    return;
                }
                return;
            default:
                h hVar6 = this.b;
                r rVarE3 = r.e();
                String str3 = h.f12476k;
                rVarE3.a(str3, "Checking if commands are complete.");
                h.b();
                synchronized (hVar6.f12482g) {
                    try {
                        if (hVar6.f12483h != null) {
                            r.e().a(str3, "Removing command " + hVar6.f12483h);
                            if (!((Intent) hVar6.f12482g.remove(0)).equals(hVar6.f12483h)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            hVar6.f12483h = null;
                        }
                        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) hVar6.b).f12776a;
                        b bVar2 = hVar6.f12481f;
                        synchronized (bVar2.f12455c) {
                            zIsEmpty = bVar2.b.isEmpty();
                            break;
                        }
                        if (zIsEmpty && hVar6.f12482g.isEmpty()) {
                            synchronized (rVar.f299d) {
                                zIsEmpty2 = rVar.b.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                r.e().a(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = hVar6.f12484i;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            } else if (!hVar6.f12482g.isEmpty()) {
                                hVar6.d();
                            }
                        } else if (!hVar6.f12482g.isEmpty()) {
                            hVar6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
