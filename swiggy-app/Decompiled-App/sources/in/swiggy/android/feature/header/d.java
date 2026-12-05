package in.swiggy.android.feature.header;

import androidx.work.impl.model.p;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import in.swiggy.android.commonapp_kit.feature.header.f;
import in.swiggy.android.commonapp_kit.feature.header.g;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.pageviewmodels.n;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f48906a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f48907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f48908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f48910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f48911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f48912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f48913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BusinessLine f48914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f48915k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f48916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f48917m;
    public in.swiggy.android.tejas.feature.header.model.b n;
    public AnimationSequence o;
    public int p;

    public d(in.swiggy.android.commons.utils.a aVar, b bVar) {
        this.f48906a = aVar;
        this.b = bVar;
        q0 q0VarA = i.a(new in.swiggy.android.commonapp_kit.feature.header.b(null));
        this.f48907c = q0VarA;
        this.f48908d = i.d(q0VarA);
        this.f48914j = BusinessLine.Food;
        this.f48915k = new LinkedHashMap();
        this.f48916l = new LinkedHashSet();
        this.f48917m = new LinkedHashSet();
    }

    public static g k(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.a aVar) {
        in.swiggy.android.tejas.feature.header.model.b bVarC = dVar.c();
        if (bVarC == null) {
            return new in.swiggy.android.commonapp_kit.feature.header.b(aVar);
        }
        switch (c.f48905a[dVar.b().ordinal()]) {
            case 1:
                return !bVarC.b().isEmpty() ? new in.swiggy.android.commonapp_kit.feature.header.c(bVarC, dVar, aVar, true) : new in.swiggy.android.commonapp_kit.feature.header.d(bVarC, dVar, aVar, true);
            case 2:
            case 3:
            case 4:
                return new in.swiggy.android.commonapp_kit.feature.header.d(bVarC, dVar, aVar, true);
            case 5:
            case 6:
                return new in.swiggy.android.commonapp_kit.feature.header.c(bVarC, dVar, aVar, true);
            default:
                p.j();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(in.swiggy.android.tejas.feature.header.model.d dVar, ContinuationImpl continuationImpl) {
        HeaderWidgetStateMachine$canShowStory$1 headerWidgetStateMachine$canShowStory$1;
        in.swiggy.android.discovery.pmm.a aVar = in.swiggy.android.discovery.pmm.a.f42307a;
        if (continuationImpl instanceof HeaderWidgetStateMachine$canShowStory$1) {
            headerWidgetStateMachine$canShowStory$1 = (HeaderWidgetStateMachine$canShowStory$1) continuationImpl;
            int i2 = headerWidgetStateMachine$canShowStory$1.f48878c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetStateMachine$canShowStory$1.f48878c = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetStateMachine$canShowStory$1 = new HeaderWidgetStateMachine$canShowStory$1(this, continuationImpl);
            }
        } else {
            headerWidgetStateMachine$canShowStory$1 = new HeaderWidgetStateMachine$canShowStory$1(this, continuationImpl);
        }
        Object objA = headerWidgetStateMachine$canShowStory$1.f48877a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetStateMachine$canShowStory$1.f48878c;
        boolean z = true;
        if (i3 == 0) {
            l.b(objA);
            if (dVar.e() == null) {
                return Boolean.FALSE;
            }
            if (this.f48913i) {
                return Boolean.FALSE;
            }
            if (this.f48909e) {
                return Boolean.FALSE;
            }
            if (this.f48910f) {
                return Boolean.FALSE;
            }
            if (d()) {
                return Boolean.FALSE;
            }
            if (this.f48914j == BusinessLine.Food && !aVar.a(FoodPmmOrchestrator$PmmType.BL_STORY)) {
                return Boolean.FALSE;
            }
            if (!a0.j(AnimationSequence.STORY_LOGO, AnimationSequence.STORY_LOGO_ELONGATED, AnimationSequence.STORY_LOGO_ELONGATED_LOGO).contains(dVar.b())) {
                return Boolean.FALSE;
            }
            boolean z2 = n.f42264a;
            n.f42265c = true;
            b bVar = this.b;
            headerWidgetStateMachine$canShowStory$1.f48878c = 1;
            objA = bVar.a(dVar, headerWidgetStateMachine$canShowStory$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        if (!((Boolean) objA).booleanValue() || (this.f48914j == BusinessLine.Food && !in.swiggy.android.discovery.pmm.a.f(FoodPmmOrchestrator$PmmType.BL_STORY))) {
            z = false;
        }
        if (!z) {
            boolean z3 = n.f42264a;
            n.f42265c = false;
        }
        return Boolean.valueOf(z);
    }

    public final boolean b(in.swiggy.android.tejas.feature.header.model.d dVar) {
        in.swiggy.android.tejas.feature.header.model.b bVarC;
        in.swiggy.android.tejas.feature.header.model.b bVar = this.n;
        return bVar != null && (bVarC = dVar.c()) != null && dVar.b() == this.o && Intrinsics.e(bVarC.a(), bVar.a()) && Intrinsics.e(bVarC.b(), bVar.b());
    }

    public final boolean c() {
        return !com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) this.f48906a).a());
    }

    public final boolean d() {
        if (this.f48914j != BusinessLine.Dineout) {
            return false;
        }
        boolean z = n.f42264a;
        return n.f42267e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(BusinessLine businessLine, ContinuationImpl continuationImpl) {
        HeaderWidgetStateMachine$onBuSwitch$1 headerWidgetStateMachine$onBuSwitch$1;
        BusinessLine businessLine2;
        in.swiggy.android.tejas.feature.header.model.d dVar;
        if (continuationImpl instanceof HeaderWidgetStateMachine$onBuSwitch$1) {
            headerWidgetStateMachine$onBuSwitch$1 = (HeaderWidgetStateMachine$onBuSwitch$1) continuationImpl;
            int i2 = headerWidgetStateMachine$onBuSwitch$1.f48882e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetStateMachine$onBuSwitch$1.f48882e = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetStateMachine$onBuSwitch$1 = new HeaderWidgetStateMachine$onBuSwitch$1(this, continuationImpl);
            }
        } else {
            headerWidgetStateMachine$onBuSwitch$1 = new HeaderWidgetStateMachine$onBuSwitch$1(this, continuationImpl);
        }
        Object obj = headerWidgetStateMachine$onBuSwitch$1.f48880c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetStateMachine$onBuSwitch$1.f48882e;
        LinkedHashSet linkedHashSet = this.f48917m;
        in.swiggy.android.tejas.feature.header.model.d dVarB = null;
        if (i3 == 0) {
            l.b(obj);
            BusinessLine businessLine3 = this.f48914j;
            this.f48914j = businessLine;
            if (businessLine == businessLine3) {
                return Unit.f87273a;
            }
            if (((g) this.f48907c.getValue()) instanceof in.swiggy.android.commonapp_kit.feature.header.e) {
                f(CollapseReason.BU_SWITCH);
            }
            LinkedHashMap linkedHashMap = this.f48915k;
            if (linkedHashMap.containsKey(businessLine)) {
                a aVar = (a) linkedHashMap.get(businessLine);
                if (linkedHashSet.contains(businessLine)) {
                    i(businessLine);
                } else {
                    if ((aVar != null ? aVar.c() : null) != null) {
                        i(businessLine);
                        linkedHashSet.add(businessLine);
                    } else {
                        if (!c() && aVar != null) {
                            dVarB = aVar.b();
                        }
                        if (dVarB == null || !b(dVarB)) {
                            headerWidgetStateMachine$onBuSwitch$1.f48879a = businessLine;
                            headerWidgetStateMachine$onBuSwitch$1.b = dVarB;
                            headerWidgetStateMachine$onBuSwitch$1.f48882e = 1;
                            if (j(businessLine, false, headerWidgetStateMachine$onBuSwitch$1) == obj2) {
                                return obj2;
                            }
                            businessLine2 = businessLine;
                            dVar = dVarB;
                        } else {
                            i(businessLine);
                        }
                        linkedHashSet.add(businessLine);
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        dVar = headerWidgetStateMachine$onBuSwitch$1.b;
        businessLine2 = headerWidgetStateMachine$onBuSwitch$1.f48879a;
        l.b(obj);
        o(dVar);
        businessLine = businessLine2;
        linkedHashSet.add(businessLine);
        return Unit.f87273a;
    }

    public final void f(CollapseReason collapseReason) {
        collapseReason.getClass();
        g gVar = (g) this.f48907c.getValue();
        if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) {
            boolean z = n.f42264a;
            n.f42265c = false;
            if (this.f48914j == BusinessLine.Food) {
                in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.BL_STORY);
            }
            in.swiggy.android.commonapp_kit.feature.header.e eVar = (in.swiggy.android.commonapp_kit.feature.header.e) gVar;
            in.swiggy.android.tejas.feature.header.model.d dVarB = eVar.b();
            in.swiggy.android.tejas.feature.header.model.a aVarA = eVar.a();
            if (collapseReason == CollapseReason.USER_DISMISS || collapseReason == CollapseReason.AUTO_COLLAPSE) {
                this.b.b(dVarB);
            }
            in.swiggy.android.tejas.feature.header.model.b bVarC = dVarB.c();
            Object bVar = bVarC == null ? new in.swiggy.android.commonapp_kit.feature.header.b(aVarA) : new in.swiggy.android.commonapp_kit.feature.header.d(bVarC, dVarB, aVarA, false);
            q0 q0Var = this.f48907c;
            q0Var.getClass();
            q0Var.l(null, bVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (j(r11, r12, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (j(r11, false, r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        if (j(r11, false, r0) == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.g gVar, in.swiggy.android.tejas.feature.header.model.a aVar, BusinessLine businessLine, boolean z, ContinuationImpl continuationImpl) {
        HeaderWidgetStateMachine$processHeaderSection$1 headerWidgetStateMachine$processHeaderSection$1;
        if (continuationImpl instanceof HeaderWidgetStateMachine$processHeaderSection$1) {
            headerWidgetStateMachine$processHeaderSection$1 = (HeaderWidgetStateMachine$processHeaderSection$1) continuationImpl;
            int i2 = headerWidgetStateMachine$processHeaderSection$1.f48886e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetStateMachine$processHeaderSection$1.f48886e = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetStateMachine$processHeaderSection$1 = new HeaderWidgetStateMachine$processHeaderSection$1(this, continuationImpl);
            }
        } else {
            headerWidgetStateMachine$processHeaderSection$1 = new HeaderWidgetStateMachine$processHeaderSection$1(this, continuationImpl);
        }
        Object obj = headerWidgetStateMachine$processHeaderSection$1.f48884c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetStateMachine$processHeaderSection$1.f48886e;
        if (i3 == 0) {
            l.b(obj);
            this.f48915k.put(businessLine, new a(dVar, gVar, aVar));
            if (businessLine == this.f48914j) {
                if (gVar == null) {
                    boolean z2 = n.f42264a;
                    n.f42266d = false;
                }
                boolean zContains = this.f48917m.contains(businessLine);
                if (c()) {
                    dVar = null;
                }
                if (gVar != null) {
                    headerWidgetStateMachine$processHeaderSection$1.f48883a = businessLine;
                    headerWidgetStateMachine$processHeaderSection$1.b = dVar;
                    headerWidgetStateMachine$processHeaderSection$1.f48886e = 1;
                } else if (zContains) {
                    headerWidgetStateMachine$processHeaderSection$1.f48883a = businessLine;
                    headerWidgetStateMachine$processHeaderSection$1.b = dVar;
                    headerWidgetStateMachine$processHeaderSection$1.f48886e = 2;
                } else {
                    if (dVar == null || !b(dVar)) {
                        headerWidgetStateMachine$processHeaderSection$1.f48883a = businessLine;
                        headerWidgetStateMachine$processHeaderSection$1.b = dVar;
                        headerWidgetStateMachine$processHeaderSection$1.f48886e = 3;
                    } else {
                        i(businessLine);
                    }
                    this.f48917m.add(businessLine);
                }
                return obj2;
            }
        } else if (i3 == 1) {
            dVar = headerWidgetStateMachine$processHeaderSection$1.b;
            businessLine = headerWidgetStateMachine$processHeaderSection$1.f48883a;
            l.b(obj);
            o(dVar);
            this.f48917m.add(businessLine);
        } else if (i3 == 2) {
            dVar = headerWidgetStateMachine$processHeaderSection$1.b;
            businessLine = headerWidgetStateMachine$processHeaderSection$1.f48883a;
            l.b(obj);
            o(dVar);
            this.f48917m.add(businessLine);
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dVar = headerWidgetStateMachine$processHeaderSection$1.b;
            businessLine = headerWidgetStateMachine$processHeaderSection$1.f48883a;
            l.b(obj);
            o(dVar);
            this.f48917m.add(businessLine);
        }
        return Unit.f87273a;
    }

    public final Object h(kotlin.coroutines.d dVar) {
        g gVar = (g) this.f48907c.getValue();
        if (this.f48909e || this.f48910f || this.f48911g || d()) {
            return Unit.f87273a;
        }
        a aVar = (a) this.f48915k.get(this.f48914j);
        if ((aVar != null ? aVar.c() : null) == null) {
            return Unit.f87273a;
        }
        boolean z = gVar instanceof f;
        if (z && !((f) gVar).d()) {
            return Unit.f87273a;
        }
        if (!this.f48912h && z) {
            return Unit.f87273a;
        }
        this.f48912h = false;
        boolean z2 = n.f42264a;
        n.f42266d = true;
        Object objJ = j(this.f48914j, true, dVar);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
    }

    public final void i(BusinessLine businessLine) {
        g gVarK;
        in.swiggy.android.tejas.feature.header.model.b bVarC;
        a aVar = (a) this.f48915k.get(businessLine);
        if (aVar == null) {
            return;
        }
        in.swiggy.android.tejas.feature.header.model.d dVarB = c() ? null : aVar.b();
        in.swiggy.android.tejas.feature.header.model.g gVarC = aVar.c();
        in.swiggy.android.tejas.feature.header.model.a aVarA = aVar.a();
        if (gVarC != null) {
            gVarK = new f(gVarC, (dVarB == null || (bVarC = dVarB.c()) == null || StringsKt.T(bVarC.a())) ? null : bVarC, aVarA, true, this.p, dVarB != null ? dVarB.b() : null);
        } else {
            gVarK = dVarB != null ? k(dVarB, aVarA) : new in.swiggy.android.commonapp_kit.feature.header.b(aVarA);
        }
        q0 q0Var = this.f48907c;
        q0Var.getClass();
        q0Var.l(null, gVarK);
        n(dVarB, gVarK, businessLine);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(BusinessLine businessLine, boolean z, kotlin.coroutines.d dVar) {
        HeaderWidgetStateMachine$resolveAndEmitInitialState$1 headerWidgetStateMachine$resolveAndEmitInitialState$1;
        d dVar2;
        BusinessLine businessLine2;
        in.swiggy.android.tejas.feature.header.model.d dVar3;
        boolean z2;
        g gVar;
        if (dVar instanceof HeaderWidgetStateMachine$resolveAndEmitInitialState$1) {
            headerWidgetStateMachine$resolveAndEmitInitialState$1 = (HeaderWidgetStateMachine$resolveAndEmitInitialState$1) dVar;
            int i2 = headerWidgetStateMachine$resolveAndEmitInitialState$1.f48892g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetStateMachine$resolveAndEmitInitialState$1.f48892g = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetStateMachine$resolveAndEmitInitialState$1 = new HeaderWidgetStateMachine$resolveAndEmitInitialState$1(this, dVar);
            }
        } else {
            headerWidgetStateMachine$resolveAndEmitInitialState$1 = new HeaderWidgetStateMachine$resolveAndEmitInitialState$1(this, dVar);
        }
        HeaderWidgetStateMachine$resolveAndEmitInitialState$1 headerWidgetStateMachine$resolveAndEmitInitialState$2 = headerWidgetStateMachine$resolveAndEmitInitialState$1;
        Object objL = headerWidgetStateMachine$resolveAndEmitInitialState$2.f48890e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetStateMachine$resolveAndEmitInitialState$2.f48892g;
        if (i3 != 0) {
            if (i3 == 1) {
                z2 = headerWidgetStateMachine$resolveAndEmitInitialState$2.f48889d;
                dVar3 = headerWidgetStateMachine$resolveAndEmitInitialState$2.b;
                BusinessLine businessLine3 = headerWidgetStateMachine$resolveAndEmitInitialState$2.f48887a;
                l.b(objL);
                dVar2 = this;
                businessLine2 = businessLine3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gVar = headerWidgetStateMachine$resolveAndEmitInitialState$2.f48888c;
                l.b(objL);
                dVar2 = this;
            }
            dVar2.b.b(((in.swiggy.android.commonapp_kit.feature.header.e) gVar).b());
            return Unit.f87273a;
        }
        l.b(objL);
        a aVar = (a) this.f48915k.get(businessLine);
        if (aVar == null) {
            return Unit.f87273a;
        }
        in.swiggy.android.tejas.feature.header.model.d dVarB = c() ? null : aVar.b();
        in.swiggy.android.tejas.feature.header.model.g gVarC = aVar.c();
        in.swiggy.android.tejas.feature.header.model.a aVarA = aVar.a();
        headerWidgetStateMachine$resolveAndEmitInitialState$2.f48887a = businessLine;
        headerWidgetStateMachine$resolveAndEmitInitialState$2.b = dVarB;
        headerWidgetStateMachine$resolveAndEmitInitialState$2.f48889d = z;
        headerWidgetStateMachine$resolveAndEmitInitialState$2.f48892g = 1;
        in.swiggy.android.tejas.feature.header.model.d dVar4 = dVarB;
        dVar2 = this;
        objL = dVar2.l(dVar4, gVarC, aVarA, z, headerWidgetStateMachine$resolveAndEmitInitialState$2);
        if (objL != coroutineSingletons) {
            businessLine2 = businessLine;
            dVar3 = dVar4;
            z2 = z;
        }
        return coroutineSingletons;
        g gVar2 = (g) objL;
        dVar2.f48907c.k(gVar2);
        dVar2.n(dVar3, gVar2, businessLine2);
        if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.e) {
            headerWidgetStateMachine$resolveAndEmitInitialState$2.f48887a = null;
            headerWidgetStateMachine$resolveAndEmitInitialState$2.b = null;
            headerWidgetStateMachine$resolveAndEmitInitialState$2.f48888c = (in.swiggy.android.commonapp_kit.feature.header.e) gVar2;
            headerWidgetStateMachine$resolveAndEmitInitialState$2.f48889d = z2;
            headerWidgetStateMachine$resolveAndEmitInitialState$2.f48892g = 2;
            if (kotlinx.coroutines.n.l(500L, headerWidgetStateMachine$resolveAndEmitInitialState$2) != coroutineSingletons) {
                gVar = gVar2;
                dVar2.b.b(((in.swiggy.android.commonapp_kit.feature.header.e) gVar).b());
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object l(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.g gVar, in.swiggy.android.tejas.feature.header.model.a aVar, boolean z, ContinuationImpl continuationImpl) {
        HeaderWidgetStateMachine$resolveInitialState$1 headerWidgetStateMachine$resolveInitialState$1;
        Object objA;
        in.swiggy.android.tejas.feature.header.model.d dVar2;
        in.swiggy.android.tejas.feature.header.model.a aVar2;
        in.swiggy.android.tejas.feature.header.model.b bVarC;
        PeriodicFrequencyCapping periodicFrequencyCapping;
        if (continuationImpl instanceof HeaderWidgetStateMachine$resolveInitialState$1) {
            headerWidgetStateMachine$resolveInitialState$1 = (HeaderWidgetStateMachine$resolveInitialState$1) continuationImpl;
            int i2 = headerWidgetStateMachine$resolveInitialState$1.f48896e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                headerWidgetStateMachine$resolveInitialState$1.f48896e = i2 - Integer.MIN_VALUE;
            } else {
                headerWidgetStateMachine$resolveInitialState$1 = new HeaderWidgetStateMachine$resolveInitialState$1(this, continuationImpl);
            }
        } else {
            headerWidgetStateMachine$resolveInitialState$1 = new HeaderWidgetStateMachine$resolveInitialState$1(this, continuationImpl);
        }
        Object obj = headerWidgetStateMachine$resolveInitialState$1.f48894c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = headerWidgetStateMachine$resolveInitialState$1.f48896e;
        boolean z2 = false;
        if (i3 == 0) {
            l.b(obj);
            if (gVar != null) {
                if (dVar == null || (bVarC = dVar.c()) == null || StringsKt.T(bVarC.a())) {
                    bVarC = null;
                }
                if (this.f48909e || this.f48910f || this.f48911g || d()) {
                    this.f48912h = true;
                    return dVar != null ? k(dVar, aVar) : new in.swiggy.android.commonapp_kit.feature.header.b(aVar);
                }
                this.f48912h = false;
                AnimationSequence animationSequenceB = dVar != null ? dVar.b() : null;
                g gVar2 = (g) this.f48907c.getValue();
                if ((gVar2 instanceof f) && Intrinsics.e(((f) gVar2).e(), gVar)) {
                    z2 = true;
                }
                if (z || !z2) {
                    in.swiggy.android.tejas.feature.header.model.b bVar = bVarC;
                    int i4 = this.p + 1;
                    this.p = i4;
                    return new f(gVar, bVar, aVar, false, i4, animationSequenceB);
                }
                gVar2.getClass();
                f fVar = (f) gVar2;
                boolean zD = fVar.d();
                int iB = fVar.b();
                if (animationSequenceB == null) {
                    animationSequenceB = fVar.c();
                }
                return new f(gVar, bVarC, aVar, zD, iB, animationSequenceB);
            }
            if (dVar == null) {
                return new in.swiggy.android.commonapp_kit.feature.header.b(aVar);
            }
            headerWidgetStateMachine$resolveInitialState$1.f48893a = dVar;
            headerWidgetStateMachine$resolveInitialState$1.b = aVar;
            headerWidgetStateMachine$resolveInitialState$1.f48896e = 1;
            objA = a(dVar, headerWidgetStateMachine$resolveInitialState$1);
            if (objA == obj2) {
                return obj2;
            }
            dVar2 = dVar;
            aVar2 = aVar;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            in.swiggy.android.tejas.feature.header.model.a aVar3 = headerWidgetStateMachine$resolveInitialState$1.b;
            in.swiggy.android.tejas.feature.header.model.d dVar3 = headerWidgetStateMachine$resolveInitialState$1.f48893a;
            l.b(obj);
            aVar2 = aVar3;
            dVar2 = dVar3;
            objA = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            if (this.f48910f || d()) {
                return k(dVar2, aVar2);
            }
            in.swiggy.android.tejas.feature.header.model.b bVarC2 = dVar2.c();
            if (bVarC2 == null) {
                return new in.swiggy.android.commonapp_kit.feature.header.b(aVar2);
            }
            if (c.f48905a[dVar2.b().ordinal()] == 1) {
                return !bVarC2.b().isEmpty() ? new in.swiggy.android.commonapp_kit.feature.header.c(bVarC2, dVar2, aVar2, false) : new in.swiggy.android.commonapp_kit.feature.header.d(bVarC2, dVar2, aVar2, false);
            }
            return new in.swiggy.android.commonapp_kit.feature.header.d(bVarC2, dVar2, aVar2, false);
        }
        this.f48913i = true;
        b bVar2 = this.b;
        dVar2.getClass();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoD = dVar2.d();
        if (periodicFrequencyCappingInfoD != null && (periodicFrequencyCapping = periodicFrequencyCappingInfoD.getPeriodicFrequencyCapping()) != null) {
            String strF = dVar2.f();
            FrequencyCappingInfo frequencyCappingInfo = periodicFrequencyCappingInfoD.getFrequencyCappingInfo();
            String entityId = frequencyCappingInfo != null ? frequencyCappingInfo.getEntityId() : null;
            if (entityId == null) {
                entityId = "";
            }
            in.swiggy.android.cappingsdk.periodic.a aVar4 = new in.swiggy.android.cappingsdk.periodic.a(periodicFrequencyCapping.getFrequency(), periodicFrequencyCapping.getDurationDays(), strF, entityId);
            in.swiggy.android.cappingsdk.periodic.b bVar3 = bVar2.b;
            if (v.t(bVar3.f30968c, "enable_periodic_frequency_capping", "true")) {
                in.swiggy.android.cappingsdk.periodic.sdk.a aVar5 = bVar3.b;
                String strA = ((in.swiggy.android.repositories.saveablecontexts.f) bVar3.f30967a).A();
                strA.getClass();
                aVar5.b(in.swiggy.android.widget.instamart.grid.di.a.r(aVar4, strA));
            }
        }
        return new in.swiggy.android.commonapp_kit.feature.header.e(dVar2, aVar2);
    }

    public final void m() {
        a aVar = (a) this.f48915k.get(this.f48914j);
        if (aVar == null || aVar.c() == null) {
            return;
        }
        g gVar = (g) this.f48907c.getValue();
        if (!(gVar instanceof f) || ((f) gVar).d()) {
            return;
        }
        this.f48912h = true;
        boolean z = n.f42264a;
        n.f42266d = true;
        in.swiggy.android.tejas.feature.header.model.d dVarB = c() ? null : aVar.b();
        q0 q0Var = this.f48907c;
        in.swiggy.android.tejas.feature.header.model.a aVarA = aVar.a();
        g gVarK = dVarB != null ? k(dVarB, aVarA) : new in.swiggy.android.commonapp_kit.feature.header.b(aVarA);
        q0Var.getClass();
        q0Var.l(null, gVarK);
    }

    public final void n(in.swiggy.android.tejas.feature.header.model.d dVar, g gVar, BusinessLine businessLine) {
        if (dVar != null) {
            if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) || (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) || (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e)) {
                LinkedHashSet linkedHashSet = this.f48916l;
                if (linkedHashSet.contains(businessLine)) {
                    return;
                }
                linkedHashSet.add(businessLine);
                this.b.c(dVar, CappingMode.VIEW);
            }
        }
    }

    public final void o(in.swiggy.android.tejas.feature.header.model.d dVar) {
        this.n = dVar != null ? dVar.c() : null;
        this.o = dVar != null ? dVar.b() : null;
    }
}
