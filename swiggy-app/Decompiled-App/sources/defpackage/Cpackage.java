package defpackage;

import android.content.Context;
import com.bureau.checkRoot.VerifyRoot;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: renamed from: package, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Cpackage implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f90847a;
    public final a b;

    public Cpackage(l lVar, a aVar) {
        this.f90847a = lVar;
        this.b = aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        Context context = (Context) this.b.get();
        this.f90847a.getClass();
        context.getClass();
        return new VerifyRoot();
    }
}
