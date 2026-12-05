package in.swiggy.android.discovery.contextualtrigger.triggers.usecase;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.facebook.appevents.codeless.i;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.discovery.contextualtrigger.triggers.f;
import in.swiggy.android.discovery.contextualtrigger.triggers.g;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.contextualtriggerkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.contextualtrigger.triggers.d f41761a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f41762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.contextualtrigger.triggers.c f41763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f41764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f41765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ContextualTriggerScreen f41767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f41768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f41769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f41770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f41771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f41772m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public boolean q;
    public in.swiggy.matchhours_kit.domain.a r;
    public ContextualTriggerState s;
    public final a t;
    public final b u;
    public final a v;

    public c(in.swiggy.android.discovery.contextualtrigger.triggers.d dVar, f fVar, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.discovery.contextualtrigger.triggers.c cVar, g gVar, in.swiggy.android.commonapp.navigator.d dVar2, in.swiggy.android.commons.utils.contextservice.c cVar2, ContextualTriggerScreen contextualTriggerScreen, Boolean bool) {
        dVar.getClass();
        fVar.getClass();
        bVar.getClass();
        cVar.getClass();
        gVar.getClass();
        dVar2.getClass();
        cVar2.getClass();
        contextualTriggerScreen.getClass();
        this.f41761a = dVar;
        this.b = fVar;
        this.f41762c = bVar;
        this.f41763d = cVar;
        this.f41764e = gVar;
        this.f41765f = dVar2;
        this.f41766g = cVar2;
        this.f41767h = contextualTriggerScreen;
        this.f41768i = bool;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f41769j = mutableLiveData;
        this.f41770k = mutableLiveData;
        this.f41771l = new ObservableBoolean(false);
        this.f41772m = new ObservableBoolean(true);
        this.n = new ObservableField();
        this.o = dVar.f41721f;
        this.p = dVar.f41722g;
        this.q = true;
        this.t = new a(this, 0);
        this.u = new b(this, 0);
        this.v = new a(this, 1);
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField a() {
        return this.n;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableBoolean b() {
        return this.f41772m;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function0 c() {
        return this.t;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void d() {
        f();
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void e(in.swiggy.matchhours.viewmodel.b bVar) {
        WeakReference weakReference;
        this.r = bVar;
        in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
        if (bVar != null) {
            cVar.getClass();
            weakReference = new WeakReference(bVar);
        } else {
            weakReference = null;
        }
        cVar.f41716h = weakReference;
        in.swiggy.matchhours_kit.domain.a aVar = this.r;
        if (aVar != null) {
            aVar.c(new b(this, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void f() {
        String str;
        List listA = this.f41764e.a();
        this.q = true;
        ContextualTriggerState contextualTriggerState = this.s;
        ContextualTriggerState contextualTriggerState2 = ContextualTriggerState.Hidden;
        String str2 = "";
        ObservableField observableField = this.n;
        f fVar = this.b;
        in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
        if (contextualTriggerState == contextualTriggerState2 && cVar.a(listA) && this.f41772m.b) {
            String strC = in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA);
            HashMap map = fVar.b;
            HashMap map2 = fVar.b;
            boolean z = map.get(strC) != null;
            if (!z) {
                String strC2 = in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA);
                map2.put(strC2 != null ? strC2 : "", cVar.b(listA));
            }
            cVar.f41715g = System.currentTimeMillis();
            ContextualTrigger contextualTrigger = (ContextualTrigger) map2.get(in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA));
            in.swiggy.android.contextualtriggerkit.models.a aVarI = contextualTrigger != null ? i.I(contextualTrigger, this.f41765f, this.f41766g) : null;
            observableField.f(aVarI);
            in.swiggy.android.notificationkit.processors.b.H(this, aVarI, z);
            return;
        }
        if (this.s == ContextualTriggerState.Shown) {
            in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) observableField.b;
            if (cVar.f41714f < (aVar != null ? aVar.o : 0L) || (aVar != null && aVar.o == -1000)) {
                Boolean bool = (Boolean) cVar.f41713e.f41757d.getValue();
                if (!(bool != null ? bool.booleanValue() : false)) {
                    in.swiggy.android.contextualtriggerkit.models.a aVar2 = (in.swiggy.android.contextualtriggerkit.models.a) observableField.b;
                    if (aVar2 != null && (str = aVar2.f39072l) != null) {
                        str2 = str;
                    }
                    if (!fVar.a(str2)) {
                        in.swiggy.matchhours_kit.domain.a aVar3 = this.r;
                        if (!Intrinsics.e(aVar3 != null ? Boolean.valueOf(aVar3.a()) : null, Boolean.TRUE)) {
                            cVar.f41715g = System.currentTimeMillis();
                            return;
                        }
                    }
                }
            }
            if (Intrinsics.e(this.f41768i, Boolean.TRUE)) {
                return;
            }
            in.swiggy.android.notificationkit.processors.b.s(this, true);
        }
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final MutableLiveData g() {
        return this.f41770k;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField h() {
        return this.o;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void i() {
        List listA = this.f41764e.a();
        ContextualTriggerState contextualTriggerState = this.s;
        if (contextualTriggerState != ContextualTriggerState.Hidden && contextualTriggerState != ContextualTriggerState.Dismissed) {
            if (contextualTriggerState == ContextualTriggerState.Shown && o() && !Intrinsics.e(this.f41768i, Boolean.TRUE)) {
                in.swiggy.android.notificationkit.processors.b.s(this, true);
                return;
            }
            return;
        }
        in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
        if (cVar.a(listA) && this.f41772m.b) {
            String strC = in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA);
            f fVar = this.b;
            HashMap map = fVar.b;
            HashMap map2 = fVar.b;
            boolean z = map.get(strC) != null;
            if (!z) {
                String strC2 = in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA);
                if (strC2 == null) {
                    strC2 = "";
                }
                map2.put(strC2, cVar.b(listA));
            }
            ContextualTrigger contextualTrigger = (ContextualTrigger) map2.get(in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA));
            in.swiggy.android.contextualtriggerkit.models.a aVarI = contextualTrigger != null ? i.I(contextualTrigger, this.f41765f, this.f41766g) : null;
            ObservableField observableField = this.n;
            in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) observableField.b;
            if (aVar == null) {
                observableField.f(aVarI);
            } else {
                if ((aVarI != null ? aVarI.hashCode() : 0) != aVar.hashCode()) {
                    observableField.f(aVarI);
                }
            }
            in.swiggy.android.notificationkit.processors.b.H(this, aVarI, z);
            cVar.f41715g = System.currentTimeMillis();
        }
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void init() {
        List listA = this.f41764e.a();
        in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
        ObservableField observableField = this.n;
        if (listA == null) {
            this.s = ContextualTriggerState.Hidden;
            cVar.f41714f = 0L;
            cVar.f41715g = 0L;
            if (observableField.b != null) {
                in.swiggy.android.notificationkit.processors.b.s(this, true);
                observableField.f(null);
                return;
            }
            return;
        }
        in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) observableField.b;
        String str = aVar != null ? aVar.f39072l : null;
        cVar.getClass();
        if (Intrinsics.e(str, in.swiggy.android.discovery.contextualtrigger.triggers.c.c(listA))) {
            return;
        }
        if (this.s == ContextualTriggerState.Shown) {
            String str2 = str == null ? "" : str;
            f fVar = this.b;
            fVar.getClass();
            fVar.b.put(str2, null);
            if (str == null) {
                str = "";
            }
            fVar.f41738a.put(str, Boolean.TRUE);
            in.swiggy.android.notificationkit.processors.b.s(this, true);
        }
        observableField.f(null);
        this.s = ContextualTriggerState.Hidden;
        cVar.f41714f = 0L;
        cVar.f41715g = 0L;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void j(ContextualTrigger contextualTrigger) {
        g gVar = this.f41764e;
        if (contextualTrigger != null) {
            gVar.b(z.c(contextualTrigger));
        } else {
            gVar.b(null);
        }
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function1 k() {
        return this.u;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final void l() {
        if (this.s == ContextualTriggerState.Shown && this.q) {
            this.q = false;
            in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
            cVar.f41714f = (System.currentTimeMillis() - cVar.f41715g) + cVar.f41714f;
            cVar.f41715g = System.currentTimeMillis();
        }
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final Function0 m() {
        return this.v;
    }

    @Override // in.swiggy.android.contextualtriggerkit.interfaces.a
    public final ObservableField n() {
        return this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o() {
        in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) this.n.b;
        if (aVar != null) {
            in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = this.f41763d;
            long jCurrentTimeMillis = (System.currentTimeMillis() + cVar.f41714f) - cVar.f41715g;
            long j2 = aVar.o;
            if (jCurrentTimeMillis >= j2 && j2 != -1000) {
                return true;
            }
            Boolean bool = (Boolean) cVar.f41713e.f41757d.getValue();
            if ((bool != null ? bool.booleanValue() : false) || this.b.a(aVar.f39072l)) {
                return true;
            }
            in.swiggy.matchhours_kit.domain.a aVar2 = this.r;
            if (Intrinsics.e(aVar2 != null ? Boolean.valueOf(aVar2.a()) : null, Boolean.TRUE)) {
                return true;
            }
        }
        return false;
    }

    public final void p(in.swiggy.android.contextualtriggerkit.models.a aVar, boolean z) {
        this.f41771l.f(true);
        if (this.f41767h == ContextualTriggerScreen.HOME) {
            z = true;
        }
        this.f41769j.setValue(new l(new in.swiggy.android.contextualtriggerkit.models.d(aVar, z)));
    }
}
