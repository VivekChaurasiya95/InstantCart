package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.w;
import com.bumptech.glide.load.engine.c0;
import com.moengage.core.internal.notifier.action.Action;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.bumptech.glide.load.resource.transcode.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6494a;
    public Object b;

    public p(int i2) {
        switch (i2) {
            case 2:
                this.b = Bitmap.CompressFormat.JPEG;
                this.f6494a = 100;
                break;
            default:
                this.f6494a = 1;
                this.b = Collections.singletonList(null);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fe A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0106 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:3:0x0018, B:5:0x002c, B:8:0x0042, B:10:0x004c, B:11:0x0060, B:13:0x006a, B:15:0x006e, B:17:0x0073, B:22:0x0089, B:23:0x00a0, B:25:0x00a4, B:26:0x00b7, B:28:0x00bb, B:29:0x00d1, B:34:0x00e8, B:35:0x00fe, B:37:0x0106), top: B:48:0x0018 }] */
    public void a(Context context, com.moengage.core.internal.model.i iVar) {
        com.moengage.core.internal.model.analytics.d dVar;
        long jCurrentTimeMillis;
        com.moengage.core.internal.model.analytics.d dVar2;
        int i2 = com.moengage.core.internal.inapp.a.f24128a;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        context.getClass();
        tVar.getClass();
        com.google.android.play.core.integrity.d dVar3 = com.moengage.analytics.internal.h.f23857e;
        com.moengage.analytics.internal.h hVarV = com.facebook.appevents.j.v(context, tVar);
        Context context2 = hVarV.f23858a;
        com.moengage.core.internal.model.t tVar2 = hVarV.b;
        int i3 = 7;
        int i4 = 0;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.f(hVarV, iVar), 7);
            if (!iVar.f24343e) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 7), 7);
            } else if ("EVENT_ACTION_USER_ATTRIBUTE".equals(iVar.f24340a)) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 8), 7);
            } else {
                boolean z = true;
                if (!com.moengage.core.internal.h.a(tVar2).f24510d) {
                    com.moengage.core.internal.model.analytics.d dVar4 = hVarV.f23860d;
                    if ((dVar4 != null ? dVar4.f24211d : 0L) + tVar2.b().f24496d.f24430a < System.currentTimeMillis()) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 9), 7);
                        hVarV.a(context2, null);
                    } else if (com.google.android.play.core.appupdate.b.b) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 10), 7);
                    } else {
                        dVar = hVarV.f23860d;
                        if (dVar == null) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 11), 7);
                            hVarV.a(context2, null);
                        } else {
                            if (dVar.f24211d + tVar2.b().f24496d.f24430a < System.currentTimeMillis()) {
                                z = false;
                            }
                            if (z) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new defpackage.h(hVarV, 27), 7);
                                hVarV.a(context2, null);
                            } else {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                dVar2 = hVarV.f23860d;
                                if (dVar2 != null) {
                                    dVar2.f24211d = jCurrentTimeMillis;
                                }
                            }
                        }
                    }
                } else if (com.google.android.play.core.appupdate.b.b) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 10), 7);
                } else {
                    dVar = hVarV.f23860d;
                    if (dVar == null) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.analytics.internal.d(hVarV, 11), 7);
                        hVarV.a(context2, null);
                    } else {
                        if (dVar.f24211d + tVar2.b().f24496d.f24430a < System.currentTimeMillis()) {
                            z = false;
                        }
                        if (z) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new defpackage.h(hVarV, 27), 7);
                            hVarV.a(context2, null);
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            dVar2 = hVarV.f23860d;
                            if (dVar2 != null) {
                                dVar2.f24211d = jCurrentTimeMillis;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new defpackage.h(hVarV, 28), 4);
        }
        LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.f(iVar, 2), 7);
        com.moengage.core.internal.notifier.action.c cVarD = com.moengage.core.internal.notifier.c.d(tVar);
        com.moengage.core.internal.model.t tVar3 = cVarD.f24476a;
        try {
            w wVar = new w(iVar, 17);
            com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
            wVar.invoke(aVar);
            com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(i3, cVarD, aVar), 7);
            cVarD.a(new com.moengage.core.internal.notifier.action.a(Action.EVENT_TRACKED, aVar));
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th2, null, new com.moengage.core.internal.notifier.action.b(cVarD, i4), 4);
        }
    }

    public boolean b(boolean z, Set set, Set set2, String str) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.b;
        set.getClass();
        set2.getClass();
        str.getClass();
        if (set2.contains(str)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigation.internal.i(str, 2, this), 7);
            return false;
        }
        int i2 = 1;
        if (!z) {
            return true;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(this, 12), 7);
        boolean zContains = set.contains(str);
        if (!zContains) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigation.internal.i(str, i2, this), 7);
        }
        return zContains;
    }

    @Override // com.bumptech.glide.load.resource.transcode.a
    public c0 h(c0 c0Var, com.bumptech.glide.load.g gVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) c0Var.get()).compress((Bitmap.CompressFormat) this.b, this.f6494a, byteArrayOutputStream);
        c0Var.c();
        return new com.bumptech.glide.load.resource.c(byteArrayOutputStream.toByteArray());
    }

    public /* synthetic */ p(Object obj, int i2) {
        this.b = obj;
        this.f6494a = i2;
    }
}
