package androidx.emoji2.text;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends in.swiggy.android.discovery.viewmodels.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f10564c;

    public e(f fVar) {
        this.f10564c = fVar;
    }

    @Override // in.swiggy.android.discovery.viewmodels.l
    public final void C(Throwable th) {
        this.f10564c.f10565a.f(th);
    }

    @Override // in.swiggy.android.discovery.viewmodels.l
    public final void D(androidx.appcompat.view.f fVar) {
        f fVar2 = this.f10564c;
        fVar2.f10566c = fVar;
        androidx.appcompat.view.f fVar3 = fVar2.f10566c;
        i iVar = fVar2.f10565a;
        fVar2.b = new org.jose4j.jwa.e(fVar3, iVar.f10577g, iVar.f10579i, Build.VERSION.SDK_INT >= 34 ? n.a() : in.swiggy.android.widget.griddishfirst.view.di.a.z());
        i iVar2 = fVar2.f10565a;
        ArrayList arrayList = new ArrayList();
        iVar2.f10572a.writeLock().lock();
        try {
            iVar2.f10573c = 1;
            arrayList.addAll(iVar2.b);
            iVar2.b.clear();
            iVar2.f10572a.writeLock().unlock();
            iVar2.f10574d.post(new androidx.core.provider.a(arrayList, iVar2.f10573c, (Throwable) null));
        } catch (Throwable th) {
            iVar2.f10572a.writeLock().unlock();
            throw th;
        }
    }
}
