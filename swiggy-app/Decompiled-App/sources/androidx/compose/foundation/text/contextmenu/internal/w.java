package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import androidx.compose.runtime.i0;
import androidx.compose.ui.graphics.a0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RemoteAction f4649a;

    public w(RemoteAction remoteAction) {
        this.f4649a = remoteAction;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2 = ((a0) obj).f7017a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
            x.f4650a.e(this.f4649a.getIcon(), i0Var, 48);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
