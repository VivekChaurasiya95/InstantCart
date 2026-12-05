package androidx.navigation3.runtime;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.h1;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import in.swiggy.android.rive.j;
import in.swiggy.android.rive.n;
import in.swiggy.android.rive.o;
import in.swiggy.android.rive.q;
import in.swiggy.android.widget.primary.filters.compose.l;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11125a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11128e;

    public c(Set set, Object obj, Set set2, h1 h1Var) {
        this.b = set;
        this.f11127d = obj;
        this.f11126c = set2;
        this.f11128e = h1Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f11125a;
        Object obj = this.f11127d;
        Object obj2 = this.f11126c;
        Object obj3 = this.f11128e;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                boolean zRemove = ((Set) obj4).remove(obj);
                if (!((Set) obj2).contains(obj) && zRemove) {
                    List list = (List) ((h1) obj3).getValue();
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = CollectionsKt.n0(list).iterator();
                        while (it.hasNext()) {
                            ((h) it.next()).getOnPop$navigation3_runtime().invoke(obj);
                        }
                    } else {
                        int size = list.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                int i3 = size - 1;
                                ((h) list.get(size)).getOnPop$navigation3_runtime().invoke(obj);
                                if (i3 >= 0) {
                                    size = i3;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 1:
                in.swiggy.android.widget.background.layout.compose.kit.e eVar = (in.swiggy.android.widget.background.layout.compose.kit.e) obj2;
                RiveAnimationView riveAnimationView = (RiveAnimationView) obj;
                n nVar = (n) obj4;
                if (nVar != null) {
                    nVar.c();
                }
                j jVar = eVar.f69026l;
                if (jVar != null) {
                    jVar.b();
                }
                q qVar = eVar.f69025k;
                if (qVar != null) {
                    qVar.release();
                }
                riveAnimationView.removeEventListener((RiveFileController.RiveEventListener) obj3);
                riveAnimationView.getController().pause();
                o.g(riveAnimationView);
                break;
            default:
                in.swiggy.android.widget.primary.filters.compose.b bVar = (in.swiggy.android.widget.primary.filters.compose.b) obj4;
                if (bVar.f76283a && !bVar.b) {
                    ((Function1) ((h1) obj3).getValue()).invoke(l.o((d0) obj2, (List) ((h1) obj).getValue()));
                    break;
                }
                break;
        }
    }

    public c(n nVar, in.swiggy.android.widget.background.layout.compose.kit.e eVar, RiveAnimationView riveAnimationView, RiveFileController.RiveEventListener riveEventListener) {
        this.b = nVar;
        this.f11126c = eVar;
        this.f11127d = riveAnimationView;
        this.f11128e = riveEventListener;
    }

    public c(in.swiggy.android.widget.primary.filters.compose.b bVar, d0 d0Var, h1 h1Var, h1 h1Var2) {
        this.b = bVar;
        this.f11126c = d0Var;
        this.f11128e = h1Var;
        this.f11127d = h1Var2;
    }
}
