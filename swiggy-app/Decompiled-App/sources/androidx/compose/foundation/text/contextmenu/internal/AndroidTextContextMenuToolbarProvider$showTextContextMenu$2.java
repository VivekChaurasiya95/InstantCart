package androidx.compose.foundation.text.contextmenu.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2", f = "AndroidTextContextMenuToolbarProvider.android.kt", l = {182}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidTextContextMenuToolbarProvider$showTextContextMenu$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4598a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.e f4599c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidTextContextMenuToolbarProvider$showTextContextMenu$2(h hVar, androidx.compose.foundation.text.contextmenu.provider.e eVar, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.b = hVar;
        this.f4599c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new AndroidTextContextMenuToolbarProvider$showTextContextMenu$2(this.b, this.f4599c, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AndroidTextContextMenuToolbarProvider$showTextContextMenu$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        f fVar;
        h hVar = this.b;
        androidx.compose.runtime.snapshots.v vVar = hVar.f4615e;
        View view = hVar.f4612a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4598a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                g gVar = new g();
                androidx.compose.foundation.text.contextmenu.provider.e eVar = this.f4599c;
                f fVar2 = new f(gVar, new b(hVar, eVar, 0), new b(hVar, eVar, 1), view);
                Function1 function1 = hVar.b;
                if (function1 != null && (fVar = (f) function1.invoke(fVar2)) != null) {
                    fVar2 = fVar;
                }
                Looper looperMyLooper = Looper.myLooper();
                Handler handler = view.getHandler();
                if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                    androidx.camera.camera2.internal.compat.g gVar2 = hVar.f4619i;
                    if (gVar2 == null) {
                        gVar2 = new androidx.camera.camera2.internal.compat.g(9, hVar, fVar2, gVar);
                        hVar.f4619i = gVar2;
                    }
                    view.post(gVar2);
                } else {
                    ActionMode actionModeStartActionMode = view.startActionMode(new p(fVar2), 1);
                    if (actionModeStartActionMode == null) {
                        return Unit.f87273a;
                    }
                    hVar.f4618h = actionModeStartActionMode;
                }
                this.f4598a = 1;
                Object objL = gVar.f4611a.l(this);
                if (objL != coroutineSingletons) {
                    objL = Unit.f87273a;
                }
                if (objL == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            vVar.a();
            Looper looperMyLooper2 = Looper.myLooper();
            Handler handler2 = view.getHandler();
            if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                Runnable oVar = hVar.f4620j;
                if (oVar == null) {
                    oVar = new androidx.activity.o(hVar, 18);
                    hVar.f4620j = oVar;
                }
                view.post(oVar);
            } else {
                ActionMode actionMode = hVar.f4618h;
                if (actionMode != null) {
                    actionMode.finish();
                }
            }
            androidx.camera.camera2.internal.compat.g gVar3 = hVar.f4619i;
            if (gVar3 != null) {
                view.removeCallbacks(gVar3);
            }
            hVar.f4618h = null;
            return Unit.f87273a;
        } catch (Throwable th) {
            vVar.a();
            Looper looperMyLooper3 = Looper.myLooper();
            Handler handler3 = view.getHandler();
            if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                Runnable oVar2 = hVar.f4620j;
                if (oVar2 == null) {
                    oVar2 = new androidx.activity.o(hVar, 18);
                    hVar.f4620j = oVar2;
                }
                view.post(oVar2);
            } else {
                ActionMode actionMode2 = hVar.f4618h;
                if (actionMode2 != null) {
                    actionMode2.finish();
                }
            }
            androidx.camera.camera2.internal.compat.g gVar4 = hVar.f4619i;
            if (gVar4 != null) {
                view.removeCallbacks(gVar4);
            }
            hVar.f4618h = null;
            throw th;
        }
    }
}
