package androidx.room.coroutines;

import androidx.compose.foundation.w;
import androidx.work.impl.WorkDatabase_Impl;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class g implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.g f11762a;
    public final /* synthetic */ WorkDatabase_Impl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f11764d;

    public g(kotlinx.coroutines.flow.g gVar, WorkDatabase_Impl workDatabase_Impl, boolean z, w wVar) {
        this.f11762a = gVar;
        this.b = workDatabase_Impl;
        this.f11763c = z;
        this.f11764d = wVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        Object objCollect = this.f11762a.collect(new f(hVar, this.b, this.f11763c, this.f11764d), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}
