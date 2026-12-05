package coil.util;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13417a;
    public final /* synthetic */ kotlinx.coroutines.m b;

    public /* synthetic */ b(kotlinx.coroutines.m mVar, int i2) {
        this.f13417a = i2;
        this.b = mVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        int i2 = this.f13417a;
        kotlinx.coroutines.m mVar = this.b;
        switch (i2) {
            case 0:
                kotlin.k kVar = Result.b;
                mVar.resumeWith(Unit.f87273a);
                break;
            default:
                kotlin.k kVar2 = Result.b;
                mVar.resumeWith(Unit.f87273a);
                break;
        }
    }
}
