package androidx.datastore.preferences.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.datastore.core.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.datastore.core.f f10381a;

    public c(androidx.datastore.core.f fVar) {
        this.f10381a = fVar;
    }

    @Override // androidx.datastore.core.f
    public final Object a(Function2 function2, ContinuationImpl continuationImpl) {
        return this.f10381a.a(new PreferenceDataStore$updateData$2(function2, null), continuationImpl);
    }

    @Override // androidx.datastore.core.f
    public final kotlinx.coroutines.flow.g getData() {
        return this.f10381a.getData();
    }
}
