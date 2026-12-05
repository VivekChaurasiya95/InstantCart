package in.swiggy.android.mvvm.viewmodels.settings;

import in.swiggy.android.tejas.f;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f58220a;

    public c(d dVar) {
        this.f58220a = dVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(m.f88127a, new SettingsActivityViewModel$onDeleteAccountDialogClicked$1$1$1((f) obj, this.f58220a, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
