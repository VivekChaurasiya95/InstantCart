package androidx.fragment.app;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10682a = 2;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10683c;

    public /* synthetic */ c(h hVar, c2 c2Var) {
        this.b = hVar;
        this.f10683c = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10682a;
        Object obj = this.f10683c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                c2 c2Var = (c2) obj;
                if (arrayList.contains(c2Var)) {
                    arrayList.remove(c2Var);
                    View view = c2Var.f10688c.mView;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = c2Var.f10687a;
                    view.getClass();
                    specialEffectsController$Operation$State.applyState(view);
                }
                break;
            case 1:
                x1.g((Rect) obj, (View) obj2);
                break;
            default:
                c2 c2Var2 = (c2) obj;
                c2Var2.getClass();
                ((h) obj2).a();
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Transition for operation " + c2Var2 + " has completed");
                }
                break;
        }
    }

    public /* synthetic */ c(x1 x1Var, View view, Rect rect) {
        this.b = view;
        this.f10683c = rect;
    }

    public /* synthetic */ c(ArrayList arrayList, c2 c2Var, k kVar) {
        this.b = arrayList;
        this.f10683c = c2Var;
    }
}
