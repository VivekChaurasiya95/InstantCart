package androidx.compose.runtime.internal;

import android.text.SpannableString;
import androidx.compose.animation.core.r1;
import androidx.compose.material.b3;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z1;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6570a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y1 f6572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f6573e;

    public f(Object obj, boolean z, int i2) {
        this.f6570a = i2;
        this.b = z;
        this.f6571c = obj;
    }

    public final Object a(SpannableString spannableString, Integer num, Integer num2, Float f2, Boolean bool, Object obj, Boolean bool2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 7) : g.a(1, 7);
        Object obj2 = this.f6571c;
        obj2.getClass();
        u.m(9, obj2);
        Object objD = ((kotlin.jvm.functions.i) obj2).d(spannableString, num, num2, f2, bool, obj, bool2, i0Var, Integer.valueOf(i2 | iA));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(this, spannableString, num, num2, f2, bool, obj, bool2, i2);
        }
        return objD;
    }

    public final Object b(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i2 | (i0Var.g(this) ? g.a(2, 0) : g.a(1, 0));
        Object obj = this.f6571c;
        obj.getClass();
        u.m(2, obj);
        Object objInvoke = ((Function2) obj).invoke(i0Var, Integer.valueOf(iA));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ComposableLambdaImpl$invoke$1(2, this, f.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objInvoke;
    }

    public final Object c(Object obj, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int i3 = 1;
        int iA = i0Var.g(this) ? g.a(2, 1) : g.a(1, 1);
        Object obj2 = this.f6571c;
        obj2.getClass();
        u.m(3, obj2);
        Object objInvoke = ((kotlin.jvm.functions.c) obj2).invoke(obj, i0Var, Integer.valueOf(iA | i2));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.u(this, obj, i2, i3);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.e
    public final /* bridge */ /* synthetic */ Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return i(obj, obj2, obj3, (androidx.compose.runtime.m) obj4, ((Number) obj5).intValue());
    }

    @Override // kotlin.jvm.functions.i
    public final /* bridge */ /* synthetic */ Object d(SpannableString spannableString, Integer num, Integer num2, Float f2, Boolean bool, Object obj, Boolean bool2, Object obj2, Integer num3) {
        return a(spannableString, num, num2, f2, bool, obj, bool2, (androidx.compose.runtime.m) obj2, num3.intValue());
    }

    public final Object e(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 6) : g.a(1, 6);
        Object obj5 = this.f6571c;
        obj5.getClass();
        u.m(8, obj5);
        Object objH = ((kotlin.jvm.functions.h) obj5).h(obj, bool, obj2, obj3, obj4, i0Var, Integer.valueOf(i2 | iA));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(this, obj, bool, obj2, obj3, obj4, i2);
        }
        return objH;
    }

    public final Object f(Object obj, Object obj2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 2) : g.a(1, 2);
        Object obj3 = this.f6571c;
        obj3.getClass();
        u.m(4, obj3);
        Object objInvoke = ((kotlin.jvm.functions.d) obj3).invoke(obj, obj2, i0Var, Integer.valueOf(iA | i2));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(this, obj, obj2, i2, 10);
        }
        return objInvoke;
    }

    public final Object g(Object obj, Object obj2, Float f2, Float f3, Integer num, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 5) : g.a(1, 5);
        Object obj3 = this.f6571c;
        obj3.getClass();
        u.m(7, obj3);
        Object objInvoke = ((kotlin.jvm.functions.g) obj3).invoke(obj, obj2, f2, f3, num, i0Var, Integer.valueOf(i2 | iA));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(this, obj, obj2, f2, f3, num, i2);
        }
        return objInvoke;
    }

    @Override // kotlin.jvm.functions.h
    public final /* bridge */ /* synthetic */ Object h(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, i0 i0Var, Integer num) {
        return e(obj, bool, obj2, obj3, obj4, i0Var, num.intValue());
    }

    public final Object i(Object obj, Object obj2, Object obj3, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 3) : g.a(1, 3);
        Object obj4 = this.f6571c;
        obj4.getClass();
        u.m(5, obj4);
        Object objC0 = ((kotlin.jvm.functions.e) obj4).c0(obj, obj2, obj3, i0Var, Integer.valueOf(iA | i2));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(i2, 0, this, obj, obj2, obj3);
        }
        return objC0;
    }

    @Override // kotlin.jvm.functions.g
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return g(obj, obj2, (Float) obj3, (Float) obj4, (Integer) obj5, (androidx.compose.runtime.m) obj6, ((Number) obj7).intValue());
    }

    public final Object j(Object obj, Object obj2, Object obj3, Object obj4, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(this.f6570a);
        k(i0Var);
        int iA = i0Var.g(this) ? g.a(2, 4) : g.a(1, 4);
        Object obj5 = this.f6571c;
        obj5.getClass();
        u.m(6, obj5);
        Object objZ = ((kotlin.jvm.functions.f) obj5).z(obj, obj2, obj3, obj4, i0Var, Integer.valueOf(iA | i2));
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(this, obj, obj2, obj3, obj4, i2);
        }
        return objZ;
    }

    public final void k(androidx.compose.runtime.m mVar) {
        y1 y1VarE;
        if (!this.b || (y1VarE = ((i0) mVar).E()) == null) {
            return;
        }
        y1VarE.b |= 1;
        y1 y1Var = this.f6572d;
        if (y1Var == null || !y1Var.a() || y1Var == y1VarE || Intrinsics.e(y1Var.f6838c, y1VarE.f6838c)) {
            this.f6572d = y1VarE;
            return;
        }
        ArrayList arrayList = this.f6573e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f6573e = arrayList2;
            arrayList2.add(y1VarE);
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            y1 y1Var2 = (y1) arrayList.get(i2);
            if (y1Var2 == null || !y1Var2.a() || y1Var2 == y1VarE || Intrinsics.e(y1Var2.f6838c, y1VarE.f6838c)) {
                arrayList.set(i2, y1VarE);
                return;
            }
        }
        arrayList.add(y1VarE);
    }

    public final void l(kotlin.f fVar) {
        if (Intrinsics.e(this.f6571c, fVar)) {
            return;
        }
        boolean z = this.f6571c == null;
        this.f6571c = fVar;
        if (z || !this.b) {
            return;
        }
        y1 y1Var = this.f6572d;
        if (y1Var != null) {
            z1 z1Var = y1Var.f6837a;
            if (z1Var != null) {
                z1Var.c(y1Var, null);
            }
            this.f6572d = null;
        }
        ArrayList arrayList = this.f6573e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                y1 y1Var2 = (y1) arrayList.get(i2);
                z1 z1Var2 = y1Var2.f6837a;
                if (z1Var2 != null) {
                    z1Var2.c(y1Var2, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // kotlin.jvm.functions.f
    public final /* bridge */ /* synthetic */ Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return j(obj, obj2, obj3, obj4, (androidx.compose.runtime.m) obj5, ((Number) obj6).intValue());
    }

    @Override // kotlin.jvm.functions.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (androidx.compose.runtime.m) obj2, ((Number) obj3).intValue());
    }

    @Override // kotlin.jvm.functions.d
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return f(obj, obj2, (androidx.compose.runtime.m) obj3, ((Number) obj4).intValue());
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return b((androidx.compose.runtime.m) obj, ((Number) obj2).intValue());
    }
}
