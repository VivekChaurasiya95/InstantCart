package defpackage;

import android.content.Context;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class key implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f87261a;

    public key(a aVar) {
        this.f87261a = aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        return new c0((Context) this.f87261a.get());
    }
}
