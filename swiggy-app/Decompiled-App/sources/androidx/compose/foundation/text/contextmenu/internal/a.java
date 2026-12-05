package androidx.compose.foundation.text.contextmenu.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import androidx.compose.foundation.text.o0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4600a;
    public final /* synthetic */ h b;

    public /* synthetic */ a(h hVar, int i2) {
        this.f4600a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4600a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                View view = hVar.f4612a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new c(0, function0));
                    }
                }
                return Unit.f87273a;
            case 1:
                ActionMode actionMode = hVar.f4618h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return Unit.f87273a;
            case 2:
                ActionMode actionMode2 = hVar.f4618h;
                if (actionMode2 != null) {
                    androidx.camera.core.impl.utils.executor.i.F(actionMode2);
                }
                return Unit.f87273a;
            default:
                hVar.f4615e.e();
                return new o0(hVar, 1);
        }
    }
}
