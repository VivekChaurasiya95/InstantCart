package in.swiggy.android.widget.list.paging;

import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements in.swiggy.android.widget.compose.kit.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f74643a;
    public final /* synthetic */ String b;

    public b0(c0 c0Var, String str) {
        this.f74643a = c0Var;
        this.b = str;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean a() {
        k0 k0Var;
        c0 c0Var = this.f74643a;
        f0 f0Var = c0Var.f74653j;
        ArrayList arrayList = f0Var.f74668d;
        String str = this.b;
        str.getClass();
        f fVar = (f) f0Var.f74669e.remove(str);
        if (fVar == null) {
            k0Var = null;
        } else {
            in.swiggy.android.widget.compose.kit.h0 h0Var = fVar.f74665a;
            Iterator it = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                if (arrayList.get(i2) != h0Var) {
                    ((in.swiggy.android.widget.compose.kit.h0) arrayList.get(i2)).v.invoke();
                }
                arrayList.set(i2, h0Var);
            } else {
                arrayList.add(kotlin.ranges.r.d(fVar.b, 0, arrayList.size()), h0Var);
            }
            k0Var = new k0(f0Var.c(), false);
        }
        if (k0Var == null) {
            return false;
        }
        c0Var.c(k0Var);
        return true;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean b() {
        f0 f0Var = this.f74643a.f74653j;
        f0Var.getClass();
        String str = this.b;
        str.getClass();
        f fVar = (f) f0Var.f74669e.remove(str);
        if (fVar == null) {
            return false;
        }
        fVar.f74665a.v.invoke();
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean c(boolean z) {
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        c0 c0Var = this.f74643a;
        f0 f0Var = c0Var.f74653j;
        LinkedHashMap linkedHashMap = f0Var.f74669e;
        String str = this.b;
        str.getClass();
        ArrayList arrayList = f0Var.f74668d;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                break;
            }
            i2++;
        }
        k0 k0Var = null;
        if (i2 >= 0) {
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) arrayList.get(i2);
            if (z) {
                f fVar = (f) linkedHashMap.putIfAbsent(str, new f(h0Var2, i2));
                if (fVar != null && h0Var2 != fVar.f74665a) {
                    h0Var2.v.invoke();
                }
            } else {
                h0Var2.v.invoke();
                f fVar2 = (f) linkedHashMap.remove(str);
                if (fVar2 != null && (h0Var = fVar2.f74665a) != null) {
                    in.swiggy.android.widget.compose.kit.h0 h0Var3 = h0Var != h0Var2 ? h0Var : null;
                    if (h0Var3 != null) {
                        h0Var3.v.invoke();
                    }
                }
            }
            arrayList.remove(i2);
            k0Var = new k0(f0Var.c(), false);
        }
        if (k0Var == null) {
            return false;
        }
        c0Var.c(k0Var);
        return true;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean d(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        boolean z;
        k0 k0Var;
        c0 c0Var = this.f74643a;
        f0 f0Var = c0Var.f74653j;
        f0Var.getClass();
        String str = this.b;
        str.getClass();
        ArrayList arrayList = f0Var.f74668d;
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it.next()).f69891d, str)) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        if (i3 < 0) {
            k0Var = null;
            z = false;
        } else {
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) arrayList.get(i3);
            f fVar = (f) f0Var.f74669e.putIfAbsent(str, new f(h0Var2, i3));
            if (fVar != null && h0Var2 != fVar.f74665a) {
                h0Var2.v.invoke();
            }
            p0 p0Var = h0Var.f69889a;
            z = false;
            arrayList.set(i3, new in.swiggy.android.widget.compose.kit.h0(p0Var, h0Var.t, h0Var.u, null, h0Var.f69890c, str, h0Var.f69892e, h0Var.f69893f, h0Var.f69894g, ((c2) p0Var.getValue()).l(), null, null, h0Var.v, null, null, null, 60424));
            k0Var = new k0(f0Var.c(), false);
        }
        if (k0Var == null) {
            return z;
        }
        c0Var.c(k0Var);
        return true;
    }
}
