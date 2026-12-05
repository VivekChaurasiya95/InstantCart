package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.a1;
import androidx.collection.c1;
import androidx.core.view.d2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f10942f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10943a;
    public final androidx.navigation.internal.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f10944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f10945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f10946e;

    static {
        new LinkedHashMap();
    }

    public a0(s0 s0Var) {
        LinkedHashMap linkedHashMap = t0.b;
        this.f10943a = com.facebook.appevents.j.w(s0Var.getClass());
        this.b = new androidx.navigation.internal.j(this);
        this.f10946e = new a1(0);
    }

    public final Bundle a(Bundle bundle) {
        LinkedHashMap linkedHashMap = this.b.f11040d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        kotlin.collections.p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((j) entry.getValue()).c(bundleG, (String) entry.getKey());
        }
        if (bundle != null) {
            bundleG.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                j jVar = (j) entry2.getValue();
                jVar.getClass();
                if (!jVar.d(bundleG, str)) {
                    d2.m(defpackage.w.v("Wrong argument type for '", str, "' in argument savedState. "), jVar.a().b(), " expected.");
                    return null;
                }
            }
        }
        return bundleG;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public final int[] b(a0 a0Var) {
        kotlin.collections.r rVar = new kotlin.collections.r();
        while (true) {
            androidx.navigation.internal.j jVar = this.b;
            c0 c0Var = this.f10944c;
            if ((a0Var != null ? a0Var.f10944c : null) != null) {
                c0 c0Var2 = a0Var.f10944c;
                c0Var2.getClass();
                if (c0Var2.j(jVar.f11041e) != this) {
                    if (c0Var != null || c0Var.f10950g.b != jVar.f11041e) {
                        rVar.addFirst(this);
                    }
                    if (!Intrinsics.e(c0Var, a0Var) || c0Var == null) {
                        break;
                    }
                    this = c0Var;
                } else {
                    rVar.addFirst(this);
                    break;
                }
            } else {
                if (c0Var != null) {
                    rVar.addFirst(this);
                } else {
                    rVar.addFirst(this);
                }
                if (!Intrinsics.e(c0Var, a0Var)) {
                    break;
                }
                this = c0Var;
            }
        }
        List listE0 = CollectionsKt.E0(rVar);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listE0, 10));
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((a0) it.next()).b.f11041e));
        }
        return CollectionsKt.D0(arrayList);
    }

    public final f c(int i2) {
        a1 a1Var = this.f10946e;
        f fVar = a1Var.e() == 0 ? null : (f) a1Var.b(i2);
        if (fVar != null) {
            return fVar;
        }
        c0 c0Var = this.f10944c;
        if (c0Var != null) {
            return c0Var.c(i2);
        }
        return null;
    }

    public final Map d() {
        return kotlin.collections.p0.o(this.b.f11040d);
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof a0)) {
                androidx.navigation.internal.j jVar = this.b;
                ArrayList arrayList = jVar.f11039c;
                a0 a0Var = (a0) obj;
                a1 a1Var = a0Var.f10946e;
                androidx.navigation.internal.j jVar2 = a0Var.b;
                boolean zE = Intrinsics.e(arrayList, jVar2.f11039c);
                a1 a1Var2 = this.f10946e;
                if (a1Var2.e() != a1Var.e()) {
                    z = false;
                    break;
                }
                Iterator it = kotlin.sequences.q.b(new c1(a1Var2)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!Intrinsics.e(a1Var2.b(iIntValue), a1Var.b(iIntValue))) {
                        z = false;
                        break;
                    }
                }
                if (d().size() != a0Var.d().size()) {
                    z2 = false;
                    break;
                }
                Iterator it2 = kotlin.collections.r0.t(d()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!a0Var.d().containsKey(entry.getKey()) || !Intrinsics.e(a0Var.d().get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (jVar.f11041e != jVar2.f11041e || !Intrinsics.e(jVar.f11042f, jVar2.f11042f) || !zE || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public z f(com.facebook.applinks.c cVar) {
        androidx.navigation.internal.j jVar = this.b;
        LinkedHashMap linkedHashMap = jVar.f11040d;
        ArrayList<x> arrayList = jVar.f11039c;
        if (arrayList.isEmpty()) {
            return null;
        }
        z zVar = null;
        for (x xVar : arrayList) {
            Uri uri = (Uri) cVar.b;
            if (xVar.m(cVar)) {
                Bundle bundleE = uri != null ? xVar.e(uri, linkedHashMap) : null;
                int iB = xVar.b(uri);
                String str = (String) cVar.f16241c;
                boolean z = str != null && str.equals(xVar.c());
                String str2 = (String) cVar.f16242d;
                int iJ = str2 != null ? xVar.j(str2) : -1;
                if (bundleE == null) {
                    if (z || iJ > -1) {
                        if (in.swiggy.android.menu.header.s.C(linkedHashMap, new u(1, xVar.f(uri, linkedHashMap))).isEmpty()) {
                        }
                    }
                }
                z zVar2 = new z(jVar.f11038a, bundleE, xVar.l(), iB, z, iJ);
                if (zVar == null || zVar2.compareTo(zVar) > 0) {
                    zVar = zVar2;
                }
            }
        }
        return zVar;
    }

    public void h(Context context, AttributeSet attributeSet) {
        String strValueOf;
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, androidx.navigation.common.a.Navigator);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(androidx.navigation.common.a.Navigator_route);
        int i2 = 0;
        androidx.navigation.internal.j jVar = this.b;
        if (string == null) {
            jVar.f11041e = 0;
            jVar.b = null;
        } else {
            jVar.getClass();
            if (StringsKt.T(string)) {
                com.google.gson.internal.c.t("Cannot have an empty route");
                return;
            }
            String strConcat = "android-app://androidx.navigation/".concat(string);
            v vVar = new v();
            vVar.e(strConcat);
            ArrayList arrayListC = in.swiggy.android.menu.header.s.C(jVar.f11040d, new androidx.compose.foundation.w(vVar.a(), 12));
            if (!arrayListC.isEmpty()) {
                StringBuilder sbV = defpackage.w.v("Cannot set route \"", string, "\" for destination ");
                sbV.append(jVar.f11038a);
                sbV.append(". Following required arguments are missing: ");
                sbV.append(arrayListC);
                throw new IllegalArgumentException(sbV.toString().toString());
            }
            jVar.f11043g = LazyKt.lazy(new androidx.navigation.internal.i(strConcat, i2));
            jVar.f11041e = strConcat.hashCode();
            jVar.b = null;
        }
        jVar.f11042f = string;
        if (typedArrayObtainAttributes.hasValue(androidx.navigation.common.a.Navigator_android_id)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(androidx.navigation.common.a.Navigator_android_id, 0);
            jVar.f11041e = resourceId;
            jVar.b = null;
            if (resourceId <= 16777215) {
                strValueOf = String.valueOf(resourceId);
            } else {
                try {
                    strValueOf = context.getResources().getResourceName(resourceId);
                    strValueOf.getClass();
                } catch (Resources.NotFoundException unused) {
                    strValueOf = String.valueOf(resourceId);
                }
            }
            jVar.b = strValueOf;
        }
        this.f10945d = typedArrayObtainAttributes.getText(androidx.navigation.common.a.Navigator_android_label);
        typedArrayObtainAttributes.recycle();
    }

    public int hashCode() {
        androidx.navigation.internal.j jVar = this.b;
        int i2 = jVar.f11041e * 31;
        String str = jVar.f11042f;
        int iHashCode = i2 + (str != null ? str.hashCode() : 0);
        for (x xVar : jVar.f11039c) {
            int i3 = iHashCode * 31;
            String strK = xVar.k();
            int iHashCode2 = (i3 + (strK != null ? strK.hashCode() : 0)) * 31;
            String strC = xVar.c();
            int iHashCode3 = (iHashCode2 + (strC != null ? strC.hashCode() : 0)) * 31;
            String strI = xVar.i();
            iHashCode = iHashCode3 + (strI != null ? strI.hashCode() : 0);
        }
        a1 a1Var = this.f10946e;
        a1Var.getClass();
        int i4 = 0;
        while (true) {
            if (!(i4 < a1Var.e())) {
                break;
            }
            int i5 = i4 + 1;
            f fVar = (f) a1Var.f(i4);
            int i6 = ((iHashCode * 31) + fVar.f10952a) * 31;
            h0 h0Var = fVar.b;
            iHashCode = i6 + (h0Var != null ? h0Var.hashCode() : 0);
            Bundle bundle = fVar.f10953c;
            if (bundle != null) {
                iHashCode = com.facebook.appevents.codeless.i.r(bundle) + (iHashCode * 31);
            }
            i4 = i5;
        }
        for (String str2 : d().keySet()) {
            int iB = defpackage.w.b(iHashCode * 31, 31, str2);
            Object obj = d().get(str2);
            iHashCode = iB + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        androidx.navigation.internal.j jVar = this.b;
        String str = jVar.b;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(jVar.f11041e));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = jVar.f11042f;
        if (str2 != null && !StringsKt.T(str2)) {
            sb.append(" route=");
            sb.append(jVar.f11042f);
        }
        if (this.f10945d != null) {
            sb.append(" label=");
            sb.append(this.f10945d);
        }
        return sb.toString();
    }
}
