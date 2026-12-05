package in.swiggy.android.widget.list.paging;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f74666a;
    public final in.swiggy.android.widget.instamart.item.component.carousel.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f74667c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a0 f74672h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f74675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f74676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.h0 f74677m;
    public boolean n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f74668d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f74669e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f74670f = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74673i = true;
    public h o = new h();

    public f0(d0 d0Var, in.swiggy.android.widget.instamart.item.component.carousel.c cVar, Function0 function0) {
        this.f74666a = d0Var;
        this.b = cVar;
        this.f74667c = function0;
    }

    public static boolean g(f0 f0Var, in.swiggy.android.widget.compose.kit.h0 h0Var) {
        boolean z = h0Var != null;
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = f0Var.f74677m;
        if (h0Var2 == h0Var && f0Var.n == z) {
            return false;
        }
        if (h0Var2 != null) {
            h0Var2.v.invoke();
        }
        f0Var.f74677m = h0Var;
        f0Var.n = z;
        return true;
    }

    public final j0 a(WidgetListLoadSource widgetListLoadSource) {
        widgetListLoadSource.getClass();
        if (f() || !this.f74674j || this.f74673i) {
            return null;
        }
        a0 a0Var = this.f74672h;
        if (a0Var == null) {
            this.f74673i = true;
            this.o = h.a(this.o, null, new y(true), 1);
            return null;
        }
        if (!this.f74670f.contains(a0Var)) {
            this.f74676l = null;
            this.o = h.a(this.o, null, x.f74710a, 1);
            return new j0(new s(WidgetLoadType.Append, widgetListLoadSource, a0Var, this.f74671g), c());
        }
        this.f74672h = null;
        this.f74673i = true;
        this.o = h.a(this.o, null, new y(true), 1);
        return null;
    }

    public final j0 b(WidgetListLoadSource widgetListLoadSource) {
        widgetListLoadSource.getClass();
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f74677m;
        if (h0Var != null) {
            h0Var.v.invoke();
        }
        this.f74677m = null;
        this.n = false;
        this.f74671g++;
        this.f74670f.clear();
        this.f74672h = null;
        this.f74673i = true;
        this.f74674j = false;
        this.f74675k = 0;
        this.f74676l = null;
        this.o = new h(x.f74710a, new y(true));
        return new j0(new s(WidgetLoadType.Refresh, widgetListLoadSource, null, this.f74671g), c());
    }

    public final kotlinx.collections.immutable.b c() {
        ListBuilder listBuilderB = kotlin.collections.z.b();
        ArrayList arrayList = this.f74668d;
        listBuilderB.addAll(arrayList);
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f74677m;
        if (h0Var != null) {
            listBuilderB.add(h0Var);
        }
        h hVar = this.o;
        if (!(hVar.f74679a instanceof x)) {
            boolean z = hVar.b instanceof w;
            in.swiggy.android.widget.instamart.item.component.carousel.c cVar = this.b;
            if (z) {
                listBuilderB.add((in.swiggy.android.widget.compose.kit.h0) ((Lazy) cVar.f73929f).getF87262a());
            } else {
                boolean z2 = this.f74674j;
                if (z2 && !this.f74673i) {
                    listBuilderB.add((in.swiggy.android.widget.compose.kit.h0) ((Lazy) cVar.f73928e).getF87262a());
                } else if (z2 && this.f74673i && !arrayList.isEmpty() && ((Boolean) ((WidgetPager$pagingController$1) this.f74667c).invoke()).booleanValue() && !this.n) {
                    listBuilderB.add((in.swiggy.android.widget.compose.kit.h0) ((Lazy) cVar.f73930g).getF87262a());
                }
            }
        }
        return org.slf4j.helpers.g.j0(kotlin.collections.z.a(listBuilderB));
    }

    public final boolean d() {
        return this.f74674j && !this.f74673i;
    }

    public final boolean e(s sVar) {
        sVar.getClass();
        return sVar.f74703d == this.f74671g;
    }

    public final boolean f() {
        h hVar = this.o;
        return (hVar.f74679a instanceof x) || (hVar.b instanceof x);
    }
}
