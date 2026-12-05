package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 extends d2 implements e2 {
    public static final Method C;
    public f.b B;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                C = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // androidx.appcompat.widget.e2
    public final void d(androidx.appcompat.view.menu.n nVar, androidx.appcompat.view.menu.p pVar) {
        f.b bVar = this.B;
        if (bVar != null) {
            bVar.d(nVar, pVar);
        }
    }

    @Override // androidx.appcompat.widget.e2
    public final void n(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        f.b bVar = this.B;
        if (bVar != null) {
            bVar.n(nVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.d2
    public final r1 q(Context context, boolean z) {
        h2 h2Var = new h2(context, z);
        h2Var.setHoverListener(this);
        return h2Var;
    }
}
