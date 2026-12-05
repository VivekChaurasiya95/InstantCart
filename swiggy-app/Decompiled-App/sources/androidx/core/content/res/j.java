package androidx.core.content.res;

import com.moengage.core.internal.model.t;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9732a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9733c;

    public /* synthetic */ j(Object obj, int i2, int i3) {
        this.f9732a = i3;
        this.f9733c = obj;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9732a;
        int i3 = this.b;
        Object obj = this.f9733c;
        switch (i2) {
            case 0:
                ((in.swiggy.android.feature.logout.a) obj).O(i3);
                break;
            default:
                com.moengage.core.internal.featureusage.c cVar = (com.moengage.core.internal.featureusage.c) obj;
                t tVar = cVar.f24107a;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.userattributes.f(cVar, 28), 7);
                try {
                    com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
                    com.moengage.core.internal.repository.local.c cVar2 = (com.moengage.core.internal.repository.local.c) com.moengage.core.internal.h.f(cVar.b, tVar).b.f7779c;
                    if (cVar2.m() != i3) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.userattributes.f(cVar, 29), 7);
                        cVar2.u(p0.c());
                    } else {
                        cVar.f24108c.putAll(cVar2.g());
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.featureusage.a(cVar, 0), 4);
                    return;
                }
                break;
        }
    }
}
