package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class w1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10810a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f10811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f10812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10814f;

    public w1(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.b = i2;
        this.f10811c = arrayList;
        this.f10812d = arrayList2;
        this.f10813e = arrayList3;
        this.f10814f = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10810a;
        Object obj = this.f10814f;
        switch (i2) {
            case 0:
                for (int i3 = 0; i3 < this.b; i3++) {
                    View view = (View) ((ArrayList) this.f10811c).get(i3);
                    String str = (String) ((ArrayList) this.f10812d).get(i3);
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    androidx.core.view.o0.n(view, str);
                    androidx.core.view.o0.n((View) ((ArrayList) this.f10813e).get(i3), (String) ((ArrayList) obj).get(i3));
                }
                break;
            default:
                ((androidx.recyclerview.widget.d) obj).f11410c.execute(new androidx.recyclerview.widget.g(3, this, androidx.recyclerview.widget.t.c(new androidx.recyclerview.widget.c(this))));
                break;
        }
    }

    public w1(androidx.recyclerview.widget.d dVar, List list, List list2, int i2, Runnable runnable) {
        this.f10814f = dVar;
        this.f10811c = list;
        this.f10812d = list2;
        this.b = i2;
        this.f10813e = runnable;
    }
}
