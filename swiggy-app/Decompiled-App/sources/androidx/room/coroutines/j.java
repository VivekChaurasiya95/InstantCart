package androidx.room.coroutines;

import androidx.room.c0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements c0, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11774a;

    public j(m mVar) {
        this.f11774a = mVar;
    }

    @Override // androidx.room.n
    public final Object b(String str, Function1 function1, ContinuationImpl continuationImpl) {
        return this.f11774a.b(str, function1, continuationImpl);
    }

    @Override // androidx.room.coroutines.n
    public final androidx.sqlite.a d() {
        return this.f11774a.f11777a;
    }
}
