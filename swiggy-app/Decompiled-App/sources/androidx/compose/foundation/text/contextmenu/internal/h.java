package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import android.view.View;
import androidx.compose.foundation.t1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements androidx.compose.foundation.text.contextmenu.provider.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4612a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f4613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t1 f4614d = new t1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.v f4615e = new androidx.compose.runtime.snapshots.v(new a(this, 0));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f4616f = new a(this, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4617g = new a(this, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionMode f4618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.camera2.internal.compat.g f4619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f4620j;

    public h(View view, Function1 function1, Function0 function0) {
        this.f4612a = view;
        this.b = function1;
        this.f4613c = function0;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.f
    public final Object a(androidx.compose.foundation.text.contextmenu.provider.e eVar, SuspendLambda suspendLambda) {
        Object objB = t1.b(this.f4614d, new AndroidTextContextMenuToolbarProvider$showTextContextMenu$2(this, eVar, null), suspendLambda);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }
}
