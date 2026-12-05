package defpackage;

import android.content.Context;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class check implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12956a;

    public check(a aVar) {
        this.f12956a = aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        return new w0((Context) this.f12956a.get());
    }
}
