package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11080a;
    public final androidx.navigation.internal.h b = new androidx.navigation.internal.h(this, new n(this, 0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.font.a f11081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f11082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.fragment.app.r0 f11084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f11085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f11086h;

    /* JADX WARN: Multi-variable type inference failed */
    public q(Context context) {
        this.f11080a = context;
        this.f11081c = new androidx.compose.ui.text.font.a(context, 0 == true ? 1 : 0);
        for (Object obj : kotlin.sequences.q.c(new androidx.compose.foundation.text.v0(16), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f11082d = (Activity) obj;
                int i2 = 1;
                this.f11084f = new androidx.fragment.app.r0(this, i2);
                this.f11085g = true;
                t0 t0Var = this.b.r;
                t0Var.a(new d0(t0Var));
                this.b.r.a(new b(this.f11080a));
                this.f11086h = LazyKt.lazy(new n(this, i2));
            }
        }
        obj = null;
        this.f11082d = (Activity) obj;
        int i3 = 1;
        this.f11084f = new androidx.fragment.app.r0(this, i3);
        this.f11085g = true;
        t0 t0Var2 = this.b.r;
        t0Var2.a(new d0(t0Var2));
        this.b.r.a(new b(this.f11080a));
        this.f11086h = LazyKt.lazy(new n(this, i3));
    }

    public final int a() {
        kotlin.collections.r rVar = this.b.f11029f;
        int i2 = 0;
        if (rVar != null && rVar.isEmpty()) {
            return 0;
        }
        Iterator<E> it = rVar.iterator();
        while (it.hasNext()) {
            if (!(((l) it.next()).b instanceof c0) && (i2 = i2 + 1) < 0) {
                kotlin.collections.a0.o();
                throw null;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public final void b(int i2, Bundle bundle, h0 h0Var) {
        int i3;
        Bundle bundleG;
        a0 a0VarD;
        androidx.compose.ui.text.font.a aVar;
        String strW;
        boolean z;
        int i4;
        androidx.navigation.internal.h hVar = this.b;
        a0 a0Var = hVar.f11029f.isEmpty() ? hVar.f11026c : ((l) hVar.f11029f.last()).b;
        if (a0Var == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + FilenameUtils.EXTENSION_SEPARATOR);
        }
        f fVarC = a0Var.c(i2);
        if (fVarC != null) {
            if (h0Var == null) {
                h0Var = fVarC.b;
            }
            i3 = fVarC.f10952a;
            Bundle bundle2 = fVarC.f10953c;
            if (bundle2 != null) {
                kotlin.collections.p0.c();
                bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                bundleG.putAll(bundle2);
            }
            if (bundle != null) {
                if (bundleG == null) {
                    kotlin.collections.p0.c();
                    bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundleG.putAll(bundle);
            }
            if (i3 == 0 && h0Var != null) {
                z = h0Var.f10986d;
                i4 = h0Var.f10985c;
                if (i4 != -1) {
                    if (i4 != -1) {
                        hVar.m(i4, z, false);
                        return;
                    }
                    return;
                }
            }
            if (i3 != 0) {
                com.google.gson.internal.c.t("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
                return;
            }
            a0VarD = hVar.d(i3, null);
            if (a0VarD == null) {
                hVar.l(a0VarD, bundleG, h0Var);
                return;
            }
            int i5 = a0.f10942f;
            aVar = this.f11081c;
            strW = com.facebook.appevents.f.w(aVar, i3);
            if (fVarC == null) {
                retrofit2.b.b("Navigation action/destination ", strW, " cannot be found from the current destination ", a0Var);
                return;
            }
            StringBuilder sbV = defpackage.w.v("Navigation destination ", strW, " referenced from action ");
            sbV.append(com.facebook.appevents.f.w(aVar, i2));
            sbV.append(" cannot be found from the current destination ");
            sbV.append(a0Var);
            throw new IllegalArgumentException(sbV.toString().toString());
        }
        i3 = i2;
        bundleG = null;
        if (bundle != null) {
            if (bundleG == null) {
                kotlin.collections.p0.c();
                bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundleG.putAll(bundle);
        }
        if (i3 == 0) {
            z = h0Var.f10986d;
            i4 = h0Var.f10985c;
            if (i4 != -1) {
                if (i4 != -1) {
                    hVar.m(i4, z, false);
                    return;
                }
                return;
            }
        }
        if (i3 != 0) {
            com.google.gson.internal.c.t("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            return;
        }
        a0VarD = hVar.d(i3, null);
        if (a0VarD == null) {
            hVar.l(a0VarD, bundleG, h0Var);
            return;
        }
        int i6 = a0.f10942f;
        aVar = this.f11081c;
        strW = com.facebook.appevents.f.w(aVar, i3);
        if (fVarC == null) {
            retrofit2.b.b("Navigation action/destination ", strW, " cannot be found from the current destination ", a0Var);
            return;
        }
        StringBuilder sbV2 = defpackage.w.v("Navigation destination ", strW, " referenced from action ");
        sbV2.append(com.facebook.appevents.f.w(aVar, i2));
        sbV2.append(" cannot be found from the current destination ");
        sbV2.append(a0Var);
        throw new IllegalArgumentException(sbV2.toString().toString());
    }

    public final void c(b0 b0Var) {
        b(b0Var.b(), b0Var.a(), null);
    }

    public final boolean d() {
        Bundle bundleA;
        Intent intent;
        if (a() != 1) {
            return e();
        }
        Activity activity = this.f11082d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
        int i2 = 0;
        androidx.navigation.internal.h hVar = this.b;
        if (intArray == null) {
            a0 a0VarG = hVar.g();
            a0VarG.getClass();
            int i3 = a0VarG.b.f11041e;
            for (c0 c0Var = a0VarG.f10944c; c0Var != null; c0Var = c0Var.f10944c) {
                androidx.navigation.internal.j jVar = c0Var.b;
                if (c0Var.f10950g.b != i3) {
                    kotlin.collections.p0.c();
                    Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (activity != null && activity.getIntent() != null && activity.getIntent().getData() != null) {
                        Intent intent2 = activity.getIntent();
                        intent2.getClass();
                        bundleG.putParcelable("android-support-nav:controller:deepLinkIntent", intent2);
                        c0 c0VarJ = hVar.j();
                        Intent intent3 = activity.getIntent();
                        intent3.getClass();
                        z zVarK = c0VarJ.k(new com.facebook.applinks.c(7, intent3.getData(), intent3.getAction(), intent3.getType()), c0VarJ);
                        if ((zVarK != null ? zVarK.b : null) != null && (bundleA = zVarK.f11109a.a(zVarK.b)) != null) {
                            bundleG.putAll(bundleA);
                        }
                    }
                    androidx.camera.core.imagecapture.k kVar = new androidx.camera.core.imagecapture.k(this);
                    androidx.camera.core.imagecapture.k.G(kVar, jVar.f11041e);
                    kVar.F(bundleG);
                    kVar.n().f();
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                i3 = jVar.f11041e;
            }
        } else if (this.f11083e) {
            activity.getClass();
            Intent intent4 = activity.getIntent();
            Bundle extras2 = intent4.getExtras();
            extras2.getClass();
            int[] intArray2 = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
            intArray2.getClass();
            ArrayList arrayList = new ArrayList(intArray2.length);
            for (int i4 : intArray2) {
                arrayList.add(Integer.valueOf(i4));
            }
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            if (arrayList.size() >= 2) {
                int iIntValue = ((Number) kotlin.collections.f0.C(arrayList)).intValue();
                if (parcelableArrayList != null) {
                }
                a0 a0VarE = androidx.navigation.internal.h.e(iIntValue, hVar.h(), null, false);
                if (a0VarE instanceof c0) {
                    int i5 = c0.f10949h;
                    iIntValue = com.facebook.appevents.cloudbridge.c.n((c0) a0VarE).b.f11041e;
                }
                a0 a0VarG2 = hVar.g();
                if (a0VarG2 != null && iIntValue == a0VarG2.b.f11041e) {
                    androidx.camera.core.imagecapture.k kVar2 = new androidx.camera.core.imagecapture.k(this);
                    kotlin.collections.p0.c();
                    Bundle bundleG2 = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    bundleG2.putParcelable("android-support-nav:controller:deepLinkIntent", intent4);
                    Bundle bundle = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (bundle != null) {
                        bundleG2.putAll(bundle);
                    }
                    kVar2.F(bundleG2);
                    for (Object obj : arrayList) {
                        int i6 = i2 + 1;
                        if (i2 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        kVar2.d(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i2) : null);
                        i2 = i6;
                    }
                    kVar2.n().f();
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e() {
        androidx.navigation.internal.h hVar = this.b;
        if (hVar.f11029f.isEmpty()) {
            return false;
        }
        a0 a0VarG = hVar.g();
        a0VarG.getClass();
        return hVar.m(a0VarG.b.f11041e, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    public final boolean f(String str, boolean z, boolean z2) {
        boolean z3;
        Object objPrevious;
        boolean zC;
        boolean z4;
        str.getClass();
        androidx.navigation.internal.h hVar = this.b;
        hVar.getClass();
        str.getClass();
        str.getClass();
        kotlin.collections.r rVar = hVar.f11029f;
        if (rVar.isEmpty()) {
            zC = false;
            z3 = true;
        } else {
            ArrayList arrayList = new ArrayList();
            ListIterator listIterator = rVar.listIterator(rVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    z3 = true;
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                l lVar = (l) objPrevious;
                a0 a0Var = lVar.b;
                Bundle bundleA = lVar.f11055h.a();
                a0Var.getClass();
                androidx.navigation.internal.j jVar = a0Var.b;
                jVar.getClass();
                if (Intrinsics.e(jVar.f11042f, str)) {
                    z3 = true;
                    z4 = true;
                } else {
                    z zVarA = jVar.a(str);
                    if (jVar.f11038a.equals(zVarA != null ? zVarA.f11109a : null)) {
                        Bundle bundle = zVarA.b;
                        if (bundleA == null || bundle == null) {
                            z3 = true;
                        } else {
                            Set<String> setKeySet = bundle.keySet();
                            setKeySet.getClass();
                            Iterator<T> it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    str2.getClass();
                                    if (bundleA.containsKey(str2)) {
                                        j jVar2 = (j) zVarA.f11109a.d().get(str2);
                                        o0 o0VarA = jVar2 != null ? jVar2.a() : null;
                                        Object objA = o0VarA != null ? o0VarA.a(bundle, str2) : null;
                                        z3 = true;
                                        Object objA2 = o0VarA != null ? o0VarA.a(bundleA, str2) : null;
                                        if (o0VarA == null || o0VarA.g(objA, objA2)) {
                                        }
                                    } else {
                                        z3 = true;
                                    }
                                } else {
                                    z3 = true;
                                    z4 = true;
                                }
                            }
                        }
                    } else {
                        z3 = true;
                    }
                    z4 = false;
                }
                if (z || !z4) {
                    arrayList.add(hVar.r.b(lVar.b.f10943a));
                }
            } while (!z4);
            l lVar2 = (l) objPrevious;
            a0 a0Var2 = lVar2 != null ? lVar2.b : null;
            if (a0Var2 == null) {
                in.swiggy.android.nux.loginlimit.h.H("Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
                zC = false;
            } else {
                zC = hVar.c(arrayList, a0Var2, z, z2);
            }
        }
        if (zC && hVar.b()) {
            return z3;
        }
        return false;
    }
}
