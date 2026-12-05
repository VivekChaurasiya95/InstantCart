package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.activity.f0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9950a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.graphics.c f9951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.graphics.c f9952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9953e;

    public g(ViewGroup viewGroup) {
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        this.f9951c = cVar;
        this.f9952d = cVar;
        Drawable background = viewGroup.getBackground();
        this.f9953e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        e eVar = new e(this, viewGroup.getContext(), viewGroup);
        this.f9950a = eVar;
        eVar.setWillNotDraw(true);
        f0 f0Var = new f0(this, 2);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(eVar, f0Var);
        x0.q(eVar, new f(this));
        viewGroup.addView(eVar, 0);
    }
}
