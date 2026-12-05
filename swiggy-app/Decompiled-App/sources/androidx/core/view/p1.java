package androidx.core.view;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f9983a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f9984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f9985d;

    public p1(j1 j1Var) {
        super(j1Var.f9954a);
        this.f9985d = new HashMap();
        this.f9983a = j1Var;
    }

    public final s1 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.f9985d;
        s1 s1Var = (s1) map.get(windowInsetsAnimation);
        if (s1Var == null) {
            s1Var = new s1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                s1Var.f9993a = new q1(windowInsetsAnimation);
            }
            map.put(windowInsetsAnimation, s1Var);
        }
        return s1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f9983a.e(a(windowInsetsAnimation));
        this.f9985d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f9983a.f(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f9984c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f9984c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            s1 s1VarA = a(windowInsetsAnimation);
            s1VarA.f9993a.e(windowInsetsAnimation.getFraction());
            this.f9984c.add(s1VarA);
        }
        return this.f9983a.g(k2.h(null, windowInsets), this.b).g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        androidx.compose.foundation.text.input.internal.n nVarI = this.f9983a.i(a(windowInsetsAnimation), new androidx.compose.foundation.text.input.internal.n(bounds));
        nVarI.getClass();
        n1.b();
        return o1.a(((androidx.core.graphics.c) nVarI.b).e(), ((androidx.core.graphics.c) nVarI.f4810c).e());
    }
}
