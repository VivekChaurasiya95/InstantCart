package androidx.room.driver;

import androidx.room.c0;
import androidx.room.coroutines.n;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c0, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f11787a;

    public d(f fVar) {
        this.f11787a = fVar;
    }

    @Override // androidx.room.n
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        return this.f11787a.b(str, function1, continuationImpl);
    }

    @Override // androidx.room.coroutines.n
    public final androidx.sqlite.a d() {
        return this.f11787a.f11789a;
    }
}
