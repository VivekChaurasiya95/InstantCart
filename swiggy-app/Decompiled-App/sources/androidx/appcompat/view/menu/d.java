package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.p0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f435a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f435a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i2 = this.f435a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                ArrayList arrayList = hVar.f459h;
                if (hVar.a() && arrayList.size() > 0 && !((g) arrayList.get(0)).f452a.x) {
                    View view = hVar.o;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((g) it.next()).f452a.m();
                        }
                    } else {
                        hVar.dismiss();
                    }
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) obj;
                i2 i2Var = e0Var.f442h;
                if (e0Var.a() && !i2Var.x) {
                    View view2 = e0Var.f447m;
                    if (view2 != null && view2.isShown()) {
                        i2Var.m();
                    } else {
                        e0Var.dismiss();
                    }
                    break;
                }
                break;
            case 2:
                p0 p0Var = (p0) obj;
                if (!p0Var.getInternalPopup().a()) {
                    p0Var.f774f.j(p0Var.getTextDirection(), p0Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = p0Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 3:
                n0 n0Var = (n0) obj;
                p0 p0Var2 = n0Var.F;
                if (p0Var2.isAttachedToWindow() && p0Var2.getGlobalVisibleRect(n0Var.D)) {
                    n0Var.s();
                    n0Var.m();
                } else {
                    n0Var.dismiss();
                }
                break;
            default:
                PopupWindow popupWindow = in.swiggy.android.g.b;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                ((View) obj).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
        }
    }
}
