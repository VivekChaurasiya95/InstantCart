package androidx.compose.foundation.text;

import android.view.ActionMode;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5001a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o0(Object obj, int i2) {
        this.f5001a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f5001a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.foundation.text.selection.p0) obj).p();
                break;
            case 1:
                androidx.compose.foundation.text.contextmenu.internal.h hVar = (androidx.compose.foundation.text.contextmenu.internal.h) obj;
                androidx.compose.runtime.snapshots.v vVar = hVar.f4615e;
                androidx.activity.f0 f0Var = vVar.f6784h;
                if (f0Var != null) {
                    f0Var.d();
                }
                vVar.a();
                ActionMode actionMode = hVar.f4618h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                hVar.f4618h = null;
                break;
            default:
                androidx.compose.foundation.text.contextmenu.provider.b bVar = (androidx.compose.foundation.text.contextmenu.provider.b) ((w2) ((androidx.compose.foundation.text.contextmenu.provider.c) obj).f4676c).getValue();
                if (bVar != null) {
                    bVar.close();
                }
                break;
        }
    }
}
