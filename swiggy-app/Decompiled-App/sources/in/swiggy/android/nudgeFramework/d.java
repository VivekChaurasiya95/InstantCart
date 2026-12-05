package in.swiggy.android.nudgeFramework;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import coil.f;
import com.facebook.appevents.j;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.l;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f60512i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.usecase.a f60513a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f60514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f60515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f60516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f60517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f60518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f60519h;

    public d(in.swiggy.android.nudgeFramework.usecase.a aVar, in.swiggy.android.nudgeFramework.usecase.a aVar2, in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences) {
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        this.f60513a = aVar;
        this.b = iFeatureFlags;
        f60512i = true;
        this.f60515d = LazyKt.lazy(new in.swiggy.android.instamart.utils.d(sharedPreferences, 1));
        q0 q0VarA = i.a(a.f60506a);
        this.f60516e = q0VarA;
        this.f60517f = q0VarA;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f60518g = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        this.f60519h = new f(this);
    }

    public final e a(e eVar) {
        boolean z = 1 - b().b <= 0;
        boolean z2 = 2 - b().f60510c <= 0;
        boolean zIsEmpty = b().f60511d.isEmpty();
        if (!(eVar instanceof b) || (!z && !z2 && zIsEmpty)) {
            return eVar;
        }
        ArrayList arrayList = new ArrayList();
        for (Nudge nudge : ((b) eVar).f60507a) {
            int i2 = c.f60508a[nudge.f60501g.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        p.j();
                        return null;
                    }
                    if (!b().f60511d.contains(nudge.f60496a)) {
                        arrayList.add(nudge);
                    }
                } else if (!z) {
                    arrayList.add(nudge);
                }
            } else if (!z2) {
                arrayList.add(nudge);
            }
        }
        return new b(arrayList);
    }

    public final in.swiggy.android.nudgeFramework.capping.a b() {
        return (in.swiggy.android.nudgeFramework.capping.a) this.f60515d.getF87262a();
    }

    public final void c() {
        if (j.O(this.b.getValue("smart_nudges_feature_enabled_v2"), false)) {
            n.w(this.f60518g, this.f60519h, null, new NudgesManager$getNudgesFromApi$1(this, null), 2);
        }
    }

    public final void d(String str) {
        Object next;
        str.getClass();
        e eVar = (e) this.f60517f.getValue();
        if (eVar instanceof b) {
            Iterator it = ((b) eVar).f60507a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Nudge) next).f60496a, str));
            Nudge nudge = (Nudge) next;
            NudgeTargetScreen nudgeTargetScreen = nudge != null ? nudge.f60501g : null;
            int i2 = nudgeTargetScreen == null ? -1 : c.f60508a[nudgeTargetScreen.ordinal()];
            if (i2 != -1) {
                if (i2 == 1) {
                    b().f60510c++;
                } else if (i2 == 2) {
                    in.swiggy.android.nudgeFramework.capping.a aVarB = b();
                    aVarB.b++;
                    SharedPreferences sharedPreferences = aVarB.f60509a;
                    String string = sharedPreferences.getString("SMART_NUDGES_HOME_CAPPING", null);
                    String strValueOf = String.valueOf(l.f87583a.a());
                    if (string != null) {
                        strValueOf = w.m(string, "---", strValueOf);
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("SMART_NUDGES_HOME_CAPPING", strValueOf);
                    editorEdit.apply();
                } else {
                    if (i2 != 3) {
                        p.j();
                        return;
                    }
                    in.swiggy.android.nudgeFramework.capping.a aVarB2 = b();
                    aVarB2.getClass();
                    nudge.getClass();
                    aVarB2.f60511d.add(nudge.f60496a);
                }
            }
        }
        this.f60516e.k(a(eVar));
    }

    public final void e() {
        this.f60514c = false;
    }
}
