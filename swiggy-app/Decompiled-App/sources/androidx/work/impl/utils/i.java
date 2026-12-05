package androidx.work.impl.utils;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f12758a = null;
    public final /* synthetic */ androidx.work.impl.utils.taskexecutor.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.moengage.core.internal.utils.a f12760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f12761e;

    public i(androidx.work.impl.utils.taskexecutor.a aVar, Object obj, com.moengage.core.internal.utils.a aVar2, MediatorLiveData mediatorLiveData) {
        this.b = aVar;
        this.f12759c = obj;
        this.f12760d = aVar2;
        this.f12761e = mediatorLiveData;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.b.a(new androidx.camera.core.impl.utils.futures.j(this, obj, false, 5));
    }
}
