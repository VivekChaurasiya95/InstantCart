package in.swiggy.dls.componentkit.restaurantlist.usecase;

import android.content.Context;
import androidx.work.impl.model.p;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.backendconfig.models.BackendConfigKt;
import com.bureau.base.models.BureauConfig;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import defpackage.Cextends;
import defpackage.b;
import defpackage.b2;
import defpackage.e;
import defpackage.verify$LPT9$LPT9;
import in.swiggy.android.dls.imageloading.f;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.localsearch.searchable.h;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlin.text.x;
import kotlin.time.Instant;
import kotlin.time.c;
import okio.e0;
import okio.internal.g;
import org.slf4j.helpers.NOPLogger;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f, in.swiggy.android.commonsui.swipeslider.a, c, org.slf4j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81928a;

    public /* synthetic */ a(boolean z) {
        this.f81928a = 0;
    }

    public static void B(MaxSaverPriceV2 maxSaverPriceV2, a0 a0Var, String str, String str2, String str3, boolean z, Function2 function2, Function2 function3, Function0 function0, Function0 function1) {
        if (a0Var == null) {
            function2.invoke(str, Boolean.FALSE);
            function1.invoke();
            return;
        }
        maxSaverPriceV2.setDataModel(a0.a(a0Var, z, false, null, 2039));
        if (a0Var.f83756h) {
            return;
        }
        if (z) {
            Boolean bool = Boolean.TRUE;
            function2.invoke(str3, bool);
            function0.invoke();
            function3.invoke(a0Var.f83759k, bool);
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        function2.invoke(str, bool2);
        function1.invoke();
        function3.invoke(str2, bool2);
    }

    public static b c() {
        b bVar = b2.E;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-65590296171907L));
        throw null;
    }

    public static boolean e(Context context, String str) {
        Deobfuscator$devicefingerprint$Release.getString(-66676922897795L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-66711282636163L);
        str.getClass();
        try {
            return androidx.compose.ui.graphics.b.a(context, str) == 0;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public static boolean f(Context context, List list) {
        Deobfuscator$devicefingerprint$Release.getString(-66578138649987L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-66612498388355L);
        list.getClass();
        context.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (androidx.compose.ui.graphics.b.a(context, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean g(e0 e0Var) {
        e0 e0Var2 = g.f88853d;
        return !x.p(e0Var.b(), ".class", true);
    }

    public static List i(h hVar, float f2) {
        in.swiggy.localsearch.text.c aVar;
        if (hVar == null) {
            return EmptyList.f87280a;
        }
        List<h> nestedProperties = hVar.getNestedProperties();
        List<in.swiggy.localsearch.text.c> properties = hVar.getProperties();
        ArrayList arrayList = new ArrayList(b0.q(properties, 10));
        for (in.swiggy.localsearch.text.c cVar : properties) {
            if (cVar instanceof in.swiggy.localsearch.text.b) {
                in.swiggy.localsearch.text.b bVar = (in.swiggy.localsearch.text.b) cVar;
                float f3 = bVar.b * f2;
                String str = bVar.f85076a;
                Set set = bVar.f85077c;
                str.getClass();
                set.getClass();
                aVar = new in.swiggy.localsearch.text.b(str, f3, set);
            } else {
                if (!(cVar instanceof in.swiggy.localsearch.text.a)) {
                    p.j();
                    return null;
                }
                in.swiggy.localsearch.text.a aVar2 = (in.swiggy.localsearch.text.a) cVar;
                float f4 = aVar2.b * f2;
                Number number = aVar2.f85075a;
                number.getClass();
                aVar = new in.swiggy.localsearch.text.a(number, f4);
            }
            arrayList.add(aVar);
        }
        ArrayList arrayList2 = new ArrayList();
        for (h hVar2 : nestedProperties) {
            f0.u(i(hVar2, hVar2.getWeight() * f2), arrayList2);
        }
        return CollectionsKt.j0(arrayList2, arrayList);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f81928a;
    }

    @Override // kotlin.time.c
    public Instant a() {
        j$.time.Instant instantNow = j$.time.Instant.now();
        instantNow.getClass();
        Instant instant = Instant.f87569c;
        return m.p(instantNow.getEpochSecond(), instantNow.getNano());
    }

    @Override // org.slf4j.a
    public org.slf4j.b b(String str) {
        return NOPLogger.f90821a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(BureauConfig bureauConfig, ContinuationImpl continuationImpl) {
        Cextends cextends;
        Unit unit;
        if (continuationImpl instanceof Cextends) {
            cextends = (Cextends) continuationImpl;
            int i2 = cextends.f27415c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cextends.f27415c = i2 - Integer.MIN_VALUE;
            } else {
                cextends = new Cextends(this, continuationImpl);
            }
        } else {
            cextends = new Cextends(this, continuationImpl);
        }
        Object obj = cextends.f27414a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cextends.f27415c;
        if (i3 == 0) {
            l.b(obj);
            synchronized (b2.B) {
                a aVar = b2.z;
                b bVar = new b();
                bVar.f12927c = "";
                bVar.f12928d = "";
                bVar.f12929e = "";
                bVar.f12930f = "";
                bVar.b = false;
                bVar.f12931g = "";
                bVar.f12926a = 0;
                aVar.getClass();
                Deobfuscator$devicefingerprint$Release.getString(-65667605583235L);
                b2.E = bVar;
                b bVarC = c();
                String string = UUID.randomUUID().toString();
                Deobfuscator$devicefingerprint$Release.getString(-65736325059971L);
                string.getClass();
                bVarC.f12930f = string;
                String string2 = UUID.randomUUID().toString();
                Deobfuscator$devicefingerprint$Release.getString(-65839404275075L);
                string2.getClass();
                c().f12927c = string2;
                c().f12931g = string2;
                c().b = false;
                BureauBackendConfig.INSTANCE.setBackendConfig(BackendConfigKt.getDefaultBackendConfig());
                b2.F = true;
                verify$LPT9$LPT9 verify_lpt9_lpt9 = verify$LPT9$LPT9.f91131a;
                Deobfuscator$devicefingerprint$Release.getString(-65701965321603L);
                verify_lpt9_lpt9.getClass();
                b2.G = verify_lpt9_lpt9;
                b2.D.clear();
                b2.A = new b2(bureauConfig.getCredentialId(), bureauConfig.getEnvironment(), bureauConfig.getApplication(), bureauConfig.getEnableSmartInsightFetch());
            }
            b2 b2Var = b2.A;
            if (b2Var != null) {
                cextends.f27415c = 1;
                if (b2Var.e(cextends) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-65942483490179L));
                return null;
            }
            l.b(obj);
        }
        synchronized (b2.B) {
            b2.z.getClass();
            b2.F = false;
            unit = Unit.f87273a;
        }
        return unit;
    }

    public Collection h() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f81928a;
    }

    public /* synthetic */ a(int i2) {
        this.f81928a = i2;
    }

    private final void A() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    private final void v() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void y() {
    }

    private final void z() {
    }

    @Override // in.swiggy.android.commonsui.swipeslider.a
    public void k() {
    }
}
