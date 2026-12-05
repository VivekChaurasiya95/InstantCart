package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.a1;
import androidx.collection.d1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends a0 implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f10949h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.cloudmessaging.l f10950g;

    public c0(d0 d0Var) {
        super(d0Var);
        this.f10950g = new com.google.android.gms.cloudmessaging.l(this);
    }

    @Override // androidx.navigation.a0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof c0) && super.equals(obj)) {
            com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
            int iE = ((a1) lVar.f20559d).e();
            com.google.android.gms.cloudmessaging.l lVar2 = ((c0) obj).f10950g;
            if (iE == ((a1) lVar2.f20559d).e() && lVar.b == lVar2.b) {
                a1 a1Var = (a1) lVar.f20559d;
                a1Var.getClass();
                for (a0 a0Var : kotlin.sequences.q.b(new d1(a1Var, 0))) {
                    if (!a0Var.equals(((a1) lVar2.f20559d).b(a0Var.b.f11041e))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.navigation.a0
    public final z f(com.facebook.applinks.c cVar) {
        z zVarF = super.f(cVar);
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        lVar.getClass();
        return lVar.e(zVarF, cVar, false, (c0) lVar.f20558c);
    }

    @Override // androidx.navigation.a0
    public final void h(Context context, AttributeSet attributeSet) {
        String strValueOf;
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.a.NavGraphNavigator);
        typedArrayObtainAttributes.getClass();
        int resourceId = typedArrayObtainAttributes.getResourceId(androidx.navigation.common.a.NavGraphNavigator_startDestination, 0);
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        lVar.h(resourceId);
        int i2 = lVar.b;
        if (i2 <= 16777215) {
            strValueOf = String.valueOf(i2);
        } else {
            try {
                strValueOf = context.getResources().getResourceName(i2);
                strValueOf.getClass();
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(i2);
            }
        }
        lVar.f20560e = strValueOf;
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.navigation.a0
    public final int hashCode() {
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        int iC = lVar.b;
        a1 a1Var = (a1) lVar.f20559d;
        int iE = a1Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            iC = (((iC * 31) + a1Var.c(i2)) * 31) + ((a0) a1Var.f(i2)).hashCode();
        }
        return iC;
    }

    public final void i(a0 a0Var) {
        a0Var.getClass();
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        a1 a1Var = (a1) lVar.f20559d;
        c0 c0Var = (c0) lVar.f20558c;
        androidx.navigation.internal.j jVar = c0Var.b;
        androidx.navigation.internal.j jVar2 = a0Var.b;
        int i2 = jVar2.f11041e;
        String str = jVar2.f11042f;
        if (i2 == 0 && str == null) {
            com.google.gson.internal.c.t("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
            return;
        }
        String str2 = jVar.f11042f;
        if (str2 != null && Intrinsics.e(str, str2)) {
            kotlinx.io.a.k("Destination ", a0Var, " cannot have the same route as graph ", c0Var);
            return;
        }
        if (i2 == jVar.f11041e) {
            kotlinx.io.a.k("Destination ", a0Var, " cannot have the same id as graph ", c0Var);
            return;
        }
        a0 a0Var2 = (a0) a1Var.b(i2);
        if (a0Var2 == a0Var) {
            return;
        }
        if (a0Var.f10944c != null) {
            defpackage.e.f("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
            return;
        }
        if (a0Var2 != null) {
            a0Var2.f10944c = null;
        }
        a0Var.f10944c = c0Var;
        a1Var.d(jVar2.f11041e, a0Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        lVar.getClass();
        return new androidx.navigation.internal.k(lVar);
    }

    public final a0 j(int i2) {
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        return lVar.c(i2, (c0) lVar.f20558c, null, false);
    }

    public final z k(com.facebook.applinks.c cVar, a0 a0Var) {
        return this.f10950g.e(super.f(cVar), cVar, true, a0Var);
    }

    public final z l(String str, boolean z, a0 a0Var) {
        z zVarL;
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        lVar.getClass();
        c0 c0Var = (c0) lVar.f20558c;
        z zVarA = c0Var.b.a(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = c0Var.iterator();
        while (true) {
            androidx.navigation.internal.k kVar = (androidx.navigation.internal.k) it;
            zVarL = null;
            if (!kVar.hasNext()) {
                break;
            }
            a0 a0Var2 = (a0) kVar.next();
            if (!Intrinsics.e(a0Var2, a0Var)) {
                if (a0Var2 instanceof c0) {
                    zVarL = ((c0) a0Var2).l(str, false, c0Var);
                } else {
                    a0Var2.getClass();
                    zVarL = a0Var2.b.a(str);
                }
            }
            if (zVarL != null) {
                arrayList.add(zVarL);
            }
        }
        z zVar = (z) CollectionsKt.e0(arrayList);
        c0 c0Var2 = c0Var.f10944c;
        if (c0Var2 != null && z && !c0Var2.equals(a0Var)) {
            zVarL = c0Var2.l(str, true, c0Var);
        }
        return (z) CollectionsKt.e0(kotlin.collections.x.v(new z[]{zVarA, zVar, zVarL}));
    }

    @Override // androidx.navigation.a0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        com.google.android.gms.cloudmessaging.l lVar = this.f10950g;
        lVar.getClass();
        lVar.getClass();
        a0 a0VarJ = j(lVar.b);
        sb.append(" startDestination=");
        if (a0VarJ == null) {
            String str = (String) lVar.f20560e;
            if (str != null) {
                sb.append(str);
            } else {
                sb.append("0x" + Integer.toHexString(lVar.b));
            }
        } else {
            sb.append("{");
            sb.append(a0VarJ.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
