package androidx.compose.ui.text.font;

import android.content.Context;
import com.facebook.network.connectionclass.ConnectionQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements io.reactivex.n, in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f8412a;

    public /* synthetic */ a(Context context, boolean z) {
        this.f8412a = context;
    }

    public com.google.android.datatransport.runtime.k a() {
        Context context = this.f8412a;
        if (context == null) {
            kotlinx.io.a.e(Context.class.getCanonicalName(), " must be set");
            return null;
        }
        com.google.android.datatransport.runtime.k kVar = new com.google.android.datatransport.runtime.k();
        kVar.f16752a = com.google.android.datatransport.runtime.dagger.internal.a.a(com.google.android.datatransport.runtime.m.f16759a);
        int i2 = 1;
        com.google.android.datatransport.runtime.backends.d dVar = new com.google.android.datatransport.runtime.backends.d(context, 1);
        kVar.b = dVar;
        int i3 = 0;
        kVar.f16753c = com.google.android.datatransport.runtime.dagger.internal.a.a(new com.google.android.datatransport.runtime.backends.f(dVar, new com.google.android.datatransport.runtime.backends.d(dVar, 0), i3));
        com.google.android.datatransport.runtime.backends.d dVar2 = kVar.b;
        kVar.f16754d = new com.google.android.datatransport.runtime.scheduling.persistence.c(dVar2, 1);
        javax.inject.a aVarA = com.google.android.datatransport.runtime.dagger.internal.a.a(new com.google.android.datatransport.runtime.scheduling.persistence.c(dVar2, 0));
        kVar.f16755e = aVarA;
        javax.inject.a aVarA2 = com.google.android.datatransport.runtime.dagger.internal.a.a(new com.google.android.datatransport.runtime.backends.f(kVar.f16754d, aVarA, i2));
        kVar.f16756f = aVarA2;
        com.google.android.datatransport.runtime.scheduling.c cVar = new com.google.android.datatransport.runtime.scheduling.c();
        com.google.android.datatransport.runtime.backends.d dVar3 = kVar.b;
        com.google.android.datatransport.runtime.s sVar = new com.google.android.datatransport.runtime.s(dVar3, aVarA2, cVar, i2);
        javax.inject.a aVar = kVar.f16752a;
        javax.inject.a aVar2 = kVar.f16753c;
        kVar.f16757g = com.google.android.datatransport.runtime.dagger.internal.a.a(new com.google.android.datatransport.runtime.s(new com.google.android.datatransport.runtime.scheduling.b(aVar, aVar2, sVar, aVarA2, aVarA2), new com.google.android.datatransport.runtime.scheduling.jobscheduling.g(dVar3, aVar2, aVarA2, sVar, aVar, aVarA2, aVarA2), new com.google.android.datatransport.runtime.scheduling.jobscheduling.h(aVar, aVarA2, sVar, aVarA2), i3));
        return kVar;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a
    public NetworkQuality b() {
        ConnectionQuality connectionQualityC = com.bumptech.glide.manager.q.d().c(this.f8412a);
        int i2 = connectionQualityC == null ? -1 : in.swiggy.android.commons.utils.imageutil.a.f31979a[connectionQualityC.ordinal()];
        if (i2 == 1) {
            return NetworkQuality.POOR;
        }
        if (i2 == 2) {
            return NetworkQuality.MODERATE;
        }
        if (i2 == 3) {
            return NetworkQuality.GOOD;
        }
        if (i2 == 4) {
            return NetworkQuality.EXCELLENT;
        }
        if (i2 == 5) {
            return NetworkQuality.UNKNOWN;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // io.reactivex.n
    public void onNext(Object obj) {
        in.swiggy.android.analytics.gtm.c cVar = (in.swiggy.android.analytics.gtm.c) obj;
        Context context = this.f8412a;
        Iterator it = in.swiggy.android.apputils.x.b.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).trim().equals(cVar.f30021g.trim())) {
                String str = cVar.f30020f;
                String str2 = cVar.f30021g;
                String str3 = cVar.f30022h;
                String string = Long.toString(cVar.f30023i);
                String str4 = cVar.n;
                StringBuilder sb = new StringBuilder("ScreenName: ");
                sb.append(str);
                sb.append(" ObjectName: ");
                sb.append(str2);
                if (!str3.equals("-")) {
                    sb.append("  ObjectValue: ");
                    sb.append(str3);
                }
                if (!string.equals(Long.toString(9999L))) {
                    sb.append(" ObjectPosition: ");
                    sb.append(string);
                }
                if (!str4.equals("-")) {
                    sb.append(" Context: ");
                    sb.append(str4);
                }
                String string2 = sb.toString();
                if (context != null) {
                    try {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            in.swiggy.android.orderdetails.utils.b.a0(context, string2, 1);
                        }
                    } catch (RuntimeException e2) {
                        in.swiggy.android.commons.utils.w.h(in.swiggy.android.apputils.x.f30426a, e2.getMessage());
                    }
                }
                LinkedList linkedList = in.swiggy.android.apputils.x.f30427c;
                linkedList.add(0, string2);
                if (50 < linkedList.size()) {
                    linkedList.remove(linkedList.size() - 1);
                    return;
                }
                return;
            }
        }
    }

    @Override // io.reactivex.n
    public void onComplete() {
    }

    @Override // io.reactivex.n
    public void onError(Throwable th) {
    }

    @Override // io.reactivex.n
    public void onSubscribe(io.reactivex.disposables.b bVar) {
    }
}
