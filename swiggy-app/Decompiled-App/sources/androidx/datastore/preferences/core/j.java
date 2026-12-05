package androidx.datastore.preferences.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final Object a(androidx.datastore.core.f fVar, Function2 function2, ContinuationImpl continuationImpl) {
        return fVar.a(new PreferencesKt$edit$2(function2, null), continuationImpl);
    }
}
