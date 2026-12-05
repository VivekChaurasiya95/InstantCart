package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class j implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.q f10305a;

    public j(kotlinx.coroutines.flow.q qVar) {
        this.f10305a = qVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        Object objCollect = this.f10305a.collect(new androidx.compose.foundation.text.input.internal.a(hVar, 2), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}
