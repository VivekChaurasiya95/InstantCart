package in.swiggy.android.mxn.bindingadapters;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f58300a = new WeakHashMap();

    public static void a(RecyclerView recyclerView, e eVar) {
        recyclerView.getClass();
        WeakHashMap weakHashMap = f58300a;
        WeakReference weakReference = (WeakReference) weakHashMap.get(recyclerView);
        if ((weakReference != null ? (e) weakReference.get() : null) == eVar) {
            weakHashMap.remove(recyclerView);
        }
    }

    public static Pair b(View view) {
        Pair pairB;
        Object tag = view.getTag(in.swiggy.android.mxn.k.sensor_listener_tag);
        e eVar = tag instanceof e ? (e) tag : null;
        if (eVar != null) {
            return new Pair(view, eVar);
        }
        if (view instanceof ViewGroup) {
            Iterator it = new a1((ViewGroup) view).iterator();
            do {
                b1 b1Var = (b1) it;
                if (b1Var.hasNext()) {
                    pairB = b((View) b1Var.next());
                }
            } while (pairB == null);
            return pairB;
        }
        return null;
    }

    public static void c(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        if (z) {
            d(recyclerView);
        } else {
            recyclerView.post(new in.swiggy.android.commonsui.bindingadapters.a(recyclerView, 4));
        }
    }

    public static void d(RecyclerView recyclerView) {
        e eVar;
        Pair pairB;
        int iWidth;
        e eVar2;
        if (recyclerView.getChildCount() != 0) {
            Rect rect = new Rect();
            Iterator it = new a1(recyclerView).iterator();
            int i2 = 0;
            eVar = null;
            while (true) {
                b1 b1Var = (b1) it;
                if (!b1Var.hasNext()) {
                    break;
                }
                View view = (View) b1Var.next();
                if (view.getVisibility() == 0 && (pairB = b(view)) != null) {
                    View view2 = (View) pairB.f87263a;
                    e eVar3 = (e) pairB.b;
                    if (view2.getGlobalVisibleRect(rect) && (iWidth = rect.width() * rect.height()) > i2) {
                        eVar = eVar3;
                        i2 = iWidth;
                    }
                }
            }
        } else {
            eVar = null;
        }
        WeakHashMap weakHashMap = f58300a;
        if (eVar == null) {
            WeakReference weakReference = (WeakReference) weakHashMap.remove(recyclerView);
            eVar2 = weakReference != null ? (e) weakReference.get() : null;
            if (eVar2 != null) {
                eVar2.b();
                return;
            }
            return;
        }
        WeakReference weakReference2 = (WeakReference) weakHashMap.get(recyclerView);
        eVar2 = weakReference2 != null ? (e) weakReference2.get() : null;
        if (eVar2 != eVar) {
            if (eVar2 != null) {
                eVar2.b();
            }
            weakHashMap.put(recyclerView, new WeakReference(eVar));
        }
        if (eVar.f58311i) {
            return;
        }
        eVar.f58311i = true;
        eVar.b.registerListener(eVar, eVar.f58305c, 2);
        eVar.c();
    }
}
