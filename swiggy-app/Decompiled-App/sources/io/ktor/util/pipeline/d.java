package io.ktor.util.pipeline;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f86292a;

    public d(Object obj) {
        obj.getClass();
        this.f86292a = obj;
    }

    public abstract Object a(Object obj, ContinuationImpl continuationImpl);

    public abstract Object b();

    public abstract Object c(kotlin.coroutines.d dVar);

    public abstract Object d(Object obj, kotlin.coroutines.d dVar);
}
