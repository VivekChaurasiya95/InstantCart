package in.swiggy.android.compose.screen.host;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.grouporder.states.InteractionType;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class oc implements in.swiggy.android.repositories.cart.interfaces.a {
    public boolean A;
    public boolean B;
    public mc C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35336a;
    public final in.swiggy.grouporder.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.grouporder.a f35337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.b f35338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f35339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f35340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ICartServiceProvider f35341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f35342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f35344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f35345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dagger.u8 f35346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35347m;
    public final kotlinx.coroutines.flow.e0 n;
    public kotlinx.coroutines.d0 o;
    public Function0 p;
    public Restaurant q;
    public kotlinx.coroutines.u1 r;
    public kotlinx.coroutines.u1 s;
    public in.swiggy.grouporder.data.models.b t;
    public String u;
    public boolean v;
    public boolean w;
    public final AtomicBoolean x;
    public boolean y;
    public long z;

    public oc(MenuRoute menuRoute, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar, in.swiggy.grouporder.data.usecase.b bVar, in.swiggy.grouporder.data.usecase.a aVar2, in.swiggy.grouporder.data.usecase.a aVar3, ICartServiceProvider iCartServiceProvider, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar4, in.swiggy.android.repositories.interfaces.a aVar5, in.swiggy.android.commons.utils.a aVar6, in.swiggy.grouporder.analytics.a aVar7, in.swiggy.android.dagger.u8 u8Var) {
        menuRoute.getClass();
        String str = menuRoute.w;
        mVar.getClass();
        aVar.getClass();
        bVar.getClass();
        iCartServiceProvider.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        u8Var.getClass();
        this.f35336a = menuRoute;
        this.b = mVar;
        this.f35337c = aVar;
        this.f35338d = bVar;
        this.f35339e = aVar2;
        this.f35340f = aVar3;
        this.f35341g = iCartServiceProvider;
        this.f35342h = aVar4;
        this.f35343i = aVar5;
        this.f35344j = aVar6;
        this.f35345k = aVar7;
        this.f35346l = u8Var;
        String str2 = menuRoute.v;
        boolean z = false;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new pc(str2, 223, false, false));
        this.f35347m = q0VarA;
        this.n = kotlinx.coroutines.flow.i.d(q0VarA);
        this.x = new AtomicBoolean(false);
        String strD = s0.D(menuRoute);
        str2 = (str2 == null || StringsKt.T(str2)) ? null : str2;
        aVar.a();
        aVar.f84376e = strD;
        aVar.f84377f = str2;
        aVar.f84378g = str;
        if (str2 != null && Intrinsics.e(mVar.t, str2)) {
            z = true;
        }
        if (z) {
            aVar.f84375d = mVar.f84533i;
        }
        mVar.n = str;
        q0VarA.l(null, pc.a((pc) q0VarA.getValue(), false, false, false, false, null, str2, 0, false, 223));
        if (z && Intrinsics.e(mVar.s, strD)) {
            aVar4.C();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00fa -> B:54:0x00fb). Please report as a decompilation issue!!! */
    public static final Object a(oc ocVar, boolean z, ContinuationImpl continuationImpl) {
        MenuGroupOrderController$fetchAndScheduleNext$1 menuGroupOrderController$fetchAndScheduleNext$1;
        Ref$BooleanRef ref$BooleanRef;
        Ref$BooleanRef ref$BooleanRef2;
        oc ocVar2;
        Ref$BooleanRef ref$BooleanRef3;
        Ref$BooleanRef ref$BooleanRef4;
        in.swiggy.grouporder.data.config.f fVar;
        in.swiggy.grouporder.m mVar = ocVar.b;
        if (continuationImpl instanceof MenuGroupOrderController$fetchAndScheduleNext$1) {
            menuGroupOrderController$fetchAndScheduleNext$1 = (MenuGroupOrderController$fetchAndScheduleNext$1) continuationImpl;
            int i2 = menuGroupOrderController$fetchAndScheduleNext$1.f34437g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuGroupOrderController$fetchAndScheduleNext$1.f34437g = i2 - Integer.MIN_VALUE;
            } else {
                menuGroupOrderController$fetchAndScheduleNext$1 = new MenuGroupOrderController$fetchAndScheduleNext$1(ocVar, continuationImpl);
            }
        } else {
            menuGroupOrderController$fetchAndScheduleNext$1 = new MenuGroupOrderController$fetchAndScheduleNext$1(ocVar, continuationImpl);
        }
        Object obj = menuGroupOrderController$fetchAndScheduleNext$1.f34435e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuGroupOrderController$fetchAndScheduleNext$1.f34437g;
        if (i3 == 0) {
            kotlin.l.b(obj);
            Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
            ref$BooleanRef5.f87424a = z;
            Ref$BooleanRef ref$BooleanRef6 = new Ref$BooleanRef();
            ref$BooleanRef6.f87424a = !z;
            ref$BooleanRef = ref$BooleanRef5;
            ref$BooleanRef2 = ref$BooleanRef6;
            if (ocVar.v || !((pc) ocVar.f35347m.getValue()).f35383c || !mVar.f84534j.b || !kotlinx.coroutines.n.t(menuGroupOrderController$fetchAndScheduleNext$1.getContext())) {
                return Unit.f87273a;
            }
            String strG = ocVar.g();
            if (strG == null) {
                return Unit.f87273a;
            }
            Ref$BooleanRef ref$BooleanRef7 = new Ref$BooleanRef();
            in.swiggy.grouporder.data.usecase.b bVar = ocVar.f35338d;
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) ocVar.f35343i).t();
            strT.getClass();
            kotlinx.coroutines.flow.g gVarB = bVar.b(new in.swiggy.grouporder.data.models.a(strG, strT));
            ocVar2 = ocVar;
            MenuGroupOrderController$fetchAndScheduleNext$2 menuGroupOrderController$fetchAndScheduleNext$2 = new MenuGroupOrderController$fetchAndScheduleNext$2(ocVar2, ref$BooleanRef, ref$BooleanRef7, ref$BooleanRef2, null);
            menuGroupOrderController$fetchAndScheduleNext$1.b = ref$BooleanRef;
            menuGroupOrderController$fetchAndScheduleNext$1.f34433c = ref$BooleanRef2;
            menuGroupOrderController$fetchAndScheduleNext$1.f34434d = ref$BooleanRef7;
            menuGroupOrderController$fetchAndScheduleNext$1.f34432a = z;
            menuGroupOrderController$fetchAndScheduleNext$1.f34437g = 1;
            if (kotlinx.coroutines.flow.i.h(gVarB, menuGroupOrderController$fetchAndScheduleNext$2, menuGroupOrderController$fetchAndScheduleNext$1) != coroutineSingletons) {
                ref$BooleanRef4 = ref$BooleanRef7;
                ref$BooleanRef3 = ref$BooleanRef2;
                if (ocVar2.v) {
                }
                return Unit.f87273a;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            z = menuGroupOrderController$fetchAndScheduleNext$1.f34432a;
            ref$BooleanRef4 = menuGroupOrderController$fetchAndScheduleNext$1.f34434d;
            ref$BooleanRef3 = menuGroupOrderController$fetchAndScheduleNext$1.f34433c;
            Ref$BooleanRef ref$BooleanRef8 = menuGroupOrderController$fetchAndScheduleNext$1.b;
            kotlin.l.b(obj);
            ref$BooleanRef = ref$BooleanRef8;
            ocVar2 = ocVar;
            if (ocVar2.v || !kotlinx.coroutines.n.t(menuGroupOrderController$fetchAndScheduleNext$1.getContext())) {
                return Unit.f87273a;
            }
            if (!ref$BooleanRef4.f87424a && ref$BooleanRef3.f87424a) {
                return Unit.f87273a;
            }
            in.swiggy.grouporder.data.config.u uVarE = mVar.e();
            int i4 = (uVarE == null || (fVar = uVarE.f84461a) == null) ? 10000 : fVar.f84420d;
            menuGroupOrderController$fetchAndScheduleNext$1.b = ref$BooleanRef;
            menuGroupOrderController$fetchAndScheduleNext$1.f34433c = ref$BooleanRef3;
            menuGroupOrderController$fetchAndScheduleNext$1.f34434d = null;
            menuGroupOrderController$fetchAndScheduleNext$1.f34432a = z;
            menuGroupOrderController$fetchAndScheduleNext$1.f34437g = 2;
            if (kotlinx.coroutines.n.l(i4, menuGroupOrderController$fetchAndScheduleNext$1) != coroutineSingletons) {
                ref$BooleanRef2 = ref$BooleanRef3;
            }
            return coroutineSingletons;
        }
        if (i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = menuGroupOrderController$fetchAndScheduleNext$1.f34432a;
        Ref$BooleanRef ref$BooleanRef9 = menuGroupOrderController$fetchAndScheduleNext$1.f34433c;
        Ref$BooleanRef ref$BooleanRef10 = menuGroupOrderController$fetchAndScheduleNext$1.b;
        kotlin.l.b(obj);
        ocVar2 = ocVar;
        ref$BooleanRef2 = ref$BooleanRef9;
        ref$BooleanRef = ref$BooleanRef10;
        ref$BooleanRef.f87424a = true;
        ref$BooleanRef2.f87424a = false;
        ocVar = ocVar2;
        if (ocVar.v) {
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    public static final Unit b(oc ocVar, in.swiggy.android.tejas.commons.error.s sVar) {
        String strB;
        in.swiggy.grouporder.data.config.s0 s0Var;
        String str;
        String str2;
        in.swiggy.grouporder.data.config.s0 s0Var2;
        in.swiggy.grouporder.data.config.s0 s0Var3;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = ocVar.f35342h;
        in.swiggy.grouporder.analytics.a aVar2 = ocVar.f35345k;
        in.swiggy.android.repositories.interfaces.a aVar3 = ocVar.f35343i;
        in.swiggy.grouporder.m mVar = ocVar.b;
        boolean z = sVar instanceof in.swiggy.android.tejas.commons.error.f;
        in.swiggy.android.tejas.commons.error.f fVar = z ? (in.swiggy.android.tejas.commons.error.f) sVar : null;
        Integer num = fVar != null ? new Integer(fVar.a()) : null;
        if ((num != null && num.intValue() == 86) || (num != null && num.intValue() == 87)) {
            String strB2 = fVar.b();
            if (strB2 == null) {
                strB2 = "";
            }
            if (StringsKt.T(strB2)) {
                strB2 = ocVar.h();
            }
            String str3 = strB2;
            String strB3 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).B();
            String str4 = strB3 == null ? "" : strB3;
            in.swiggy.android.dagger.u8 u8Var = ocVar.f35346l;
            u8Var.getClass();
            in.swiggy.android.dagger.u8.a(u8Var, InteractionType.ERROR, null, str4, null, str3, Boolean.FALSE, null, 74);
        } else {
            if ((num != null && num.intValue() == 94) || (num != null && num.intValue() == 88)) {
                String strB4 = fVar.b();
                String strH = strB4 != null ? strB4 : "";
                if (StringsKt.T(strH)) {
                    strH = ocVar.h();
                }
                o(ocVar, strH, true);
                in.swiggy.android.commons.utils.a aVar4 = ocVar.f35344j;
                ocVar.q(true);
                mVar.m();
                ocVar.f35337c.a();
                mVar.r.k(InteractionType.DELETE);
                Restaurant restaurant = ocVar.q;
                boolean z2 = (restaurant != null ? Intrinsics.e(restaurant.hideGroupOrder, Boolean.FALSE) : false) && mVar.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T() && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a());
                Restaurant restaurant2 = ocVar.q;
                boolean z3 = !(restaurant2 != null ? Intrinsics.e(restaurant2.hideGroupOrder, Boolean.TRUE) : false) && mVar.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).T() && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a());
                kotlinx.coroutines.flow.q0 q0Var = ocVar.f35347m;
                pc pcVar = new pc(null, 252, z2, z3);
                q0Var.getClass();
                q0Var.l(null, pcVar);
                Function0 function0 = ocVar.p;
                if (function0 != null) {
                    ((MenuComposeViewModel$1) function0).invoke();
                }
            } else if (num != null && num.intValue() == 89) {
                mVar.f84536l.f(true);
                in.swiggy.grouporder.data.models.b bVar = ocVar.t;
                if (bVar != null) {
                    String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).t();
                    strT.getClass();
                    aVar.N(bVar, strT);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - ocVar.z > 3000) {
                    ocVar.z = jCurrentTimeMillis;
                    in.swiggy.grouporder.data.config.u uVarE = mVar.e();
                    String str5 = (uVarE == null || (s0Var3 = uVarE.f84471l) == null) ? null : s0Var3.f84459a;
                    String str6 = str5 == null ? "" : str5;
                    Restaurant restaurant3 = ocVar.q;
                    str2 = restaurant3 != null ? restaurant3.mId : null;
                    aVar2.f(str2 != null ? str2 : "", str6);
                    ocVar.f35346l.b(str6, ocVar.j(), false, MenuGroupOrderToastStyle.CartLocked);
                }
            } else if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 8)) {
                in.swiggy.grouporder.data.config.u uVarE2 = mVar.e();
                String str7 = (uVarE2 == null || (s0Var2 = uVarE2.f84471l) == null) ? null : s0Var2.b;
                String str8 = str7 == null ? "" : str7;
                Restaurant restaurant4 = ocVar.q;
                str2 = restaurant4 != null ? restaurant4.mId : null;
                aVar2.f(str2 != null ? str2 : "", str8);
                ocVar.f35346l.b(str8, ocVar.j(), false, MenuGroupOrderToastStyle.ItemsReverted);
                in.swiggy.grouporder.data.models.b bVar2 = ocVar.t;
                if (bVar2 != null) {
                    String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).t();
                    strT2.getClass();
                    aVar.N(bVar2, strT2);
                }
            } else if ((num != null && num.intValue() == 5) || (num != null && num.intValue() == 6)) {
                Function0 function1 = ocVar.p;
                if (function1 != null) {
                    ((MenuComposeViewModel$1) function1).invoke();
                }
            } else {
                if (sVar instanceof in.swiggy.android.tejas.commons.error.r) {
                    strB = ((in.swiggy.android.tejas.commons.error.r) sVar).b();
                    if (strB == null) {
                        str = "";
                    } else {
                        str = strB;
                    }
                } else {
                    if (z) {
                        strB = ((in.swiggy.android.tejas.commons.error.f) sVar).b();
                        if (strB == null) {
                            str = "";
                        }
                    } else {
                        in.swiggy.grouporder.data.config.u uVarE3 = mVar.e();
                        strB = (uVarE3 == null || (s0Var = uVarE3.f84471l) == null) ? null : s0Var.f84460c;
                        if (strB == null) {
                            strB = "";
                        }
                    }
                    str = strB;
                }
                Restaurant restaurant5 = ocVar.q;
                str2 = restaurant5 != null ? restaurant5.mId : null;
                aVar2.f(str2 != null ? str2 : "", str);
                ocVar.f35346l.b(str, ocVar.j(), true, MenuGroupOrderToastStyle.Plain);
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    public static final void c(oc ocVar) {
        Object obj;
        in.swiggy.grouporder.m mVar = ocVar.b;
        Pair pairD = mVar.d();
        String str = mVar.t;
        if (str == null) {
            obj = pairD.f87263a;
            if (StringsKt.T((String) obj)) {
                obj = null;
            }
            str = (String) obj;
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                obj = pairD.f87263a;
                if (StringsKt.T((String) obj)) {
                    obj = null;
                }
                str = (String) obj;
            }
        }
        String str2 = str;
        if (str2 == null) {
            ocVar.q(true);
            ocVar.l();
        }
        ocVar.f35337c.f84377f = str2;
        kotlinx.coroutines.flow.q0 q0Var = ocVar.f35347m;
        q0Var.l(null, pc.a((pc) q0Var.getValue(), false, false, false, false, null, str2, 0, false, 223));
        Function0 function0 = ocVar.p;
        if (function0 != null) {
            ((MenuComposeViewModel$1) function0).invoke();
        }
    }

    public static final Unit d(oc ocVar, in.swiggy.android.tejas.commons.api.models.a aVar, boolean z) {
        Object next;
        in.swiggy.grouporder.data.models.b bVar;
        in.swiggy.grouporder.data.models.h userDetails;
        in.swiggy.android.repositories.interfaces.a aVar2 = ocVar.f35343i;
        in.swiggy.grouporder.m mVar = ocVar.b;
        in.swiggy.grouporder.data.models.b bVar2 = (in.swiggy.grouporder.data.models.b) aVar.getData();
        if (bVar2 == null) {
            return Unit.f87273a;
        }
        if (!aVar.h()) {
            return Unit.f87273a;
        }
        String sharedCartQr = bVar2.getSharedCartQr();
        if (sharedCartQr == null) {
            sharedCartQr = "";
        }
        mVar.getClass();
        mVar.o = sharedCartQr;
        String sharedCartDeeplink = bVar2.getSharedCartDeeplink();
        if (sharedCartDeeplink == null) {
            sharedCartDeeplink = "";
        }
        mVar.p = sharedCartDeeplink;
        String hostUserId = bVar2.getHostUserId();
        if (hostUserId == null) {
            hostUserId = "";
        }
        mVar.q = hostUserId;
        Iterator it = bVar2.getUserCartMap().values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.grouporder.data.models.g) next).getUserDetails().getCom.newrelic.agent.android.analytics.AnalyticsAttribute.USER_ID_ATTRIBUTE java.lang.String(), bVar2.getHostUserId()));
        in.swiggy.grouporder.data.models.g gVar = (in.swiggy.grouporder.data.models.g) next;
        String userFirstName = (gVar == null || (userDetails = gVar.getUserDetails()) == null) ? null : userDetails.getUserFirstName();
        if (userFirstName == null) {
            userFirstName = "";
        }
        mVar.n = userFirstName;
        if (z && (bVar = ocVar.t) != null) {
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t();
            strT.getClass();
            Pair pairH = _COROUTINE.a.h(strT, bVar, bVar2);
            Object obj = pairH.b;
            if (!StringsKt.T((CharSequence) obj)) {
                String strJ = defpackage.w.j(obj, ((Boolean) pairH.f87263a).booleanValue() ? "+ " : "- ");
                in.swiggy.grouporder.analytics.a aVar3 = ocVar.f35345k;
                Restaurant restaurant = ocVar.q;
                String str = restaurant != null ? restaurant.mId : null;
                aVar3.f(str != null ? str : "", (String) obj);
                ocVar.f35346l.b(strJ, ocVar.j(), true, MenuGroupOrderToastStyle.Plain);
            }
        }
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar4 = ocVar.f35342h;
        String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t();
        strT2.getClass();
        aVar4.N(bVar2, strT2);
        ocVar.t = bVar2;
        kotlinx.coroutines.flow.q0 q0Var = ocVar.f35347m;
        pc pcVar = (pc) q0Var.getValue();
        int iA0 = ocVar.i().getCart().a0();
        if (iA0 < 0) {
            iA0 = 0;
        }
        q0Var.l(null, pc.a(pcVar, false, false, false, false, null, null, iA0, false, 191));
        return Unit.f87273a;
    }

    public static void o(oc ocVar, String str, boolean z) {
        String strB = ocVar.b.n;
        if (strB == null && (strB = ocVar.f35336a.w) == null && (strB = ((in.swiggy.android.repositories.saveablecontexts.f) ocVar.f35343i).B()) == null) {
            strB = "";
        }
        in.swiggy.android.dagger.u8 u8Var = ocVar.f35346l;
        u8Var.getClass();
        in.swiggy.android.dagger.u8.a(u8Var, InteractionType.ERROR, null, strB, null, str, Boolean.valueOf(z), null, 74);
    }

    public final void e(in.swiggy.android.tejas.commons.oldapi.models.restaurant.c cVar, boolean z) {
        String strG = g();
        if (strG == null) {
            return;
        }
        in.swiggy.grouporder.a aVar = this.f35337c;
        aVar.f84377f = strG;
        aVar.f84373a.f(z);
        aVar.b.f(true);
        ObservableField observableField = aVar.f84374c;
        String title = cVar.getTitle();
        if (title == null) {
            title = "";
        }
        observableField.f(title);
        aVar.f84375d = cVar.getHostLocation();
        in.swiggy.grouporder.m mVar = this.b;
        mVar.t = strG;
        Restaurant restaurant = this.q;
        mVar.s = restaurant != null ? restaurant.mId : null;
        mVar.f84535k.f(z);
        mVar.f84534j.f(true);
        mVar.f84533i = cVar.getHostLocation();
        kotlinx.coroutines.flow.q0 q0Var = this.f35347m;
        pc pcVar = (pc) q0Var.getValue();
        String title2 = cVar.getTitle();
        pc pcVarA = pc.a(pcVar, false, true, true, z, title2 == null ? "" : title2, strG, 0, false, 65);
        q0Var.getClass();
        q0Var.l(null, pcVarA);
        aVar.f84380i = false;
        if (!this.v || mVar.i()) {
            return;
        }
        p();
    }

    public final void f(boolean z) {
        Restaurant restaurant = this.q;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        if (StringsKt.T(str)) {
            return;
        }
        if (z) {
            in.swiggy.grouporder.analytics.a aVar = this.f35345k;
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
            aVar2.d(aVar2.q("menu", "click-grp-order", "grp-order-button", "-", in.swiggy.grouporder.analytics.a.b(aVar, str)));
        }
        Restaurant restaurant2 = this.q;
        this.b.l(restaurant2 != null ? restaurant2.mName : null);
        lc lcVar = new lc(0, this, str);
        ICartServiceProvider iCartServiceProvider = this.f35341g;
        if (!ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) || iCartServiceProvider.getActiveCartEntries().isEmpty()) {
            lcVar.invoke();
            return;
        }
        lc lcVar2 = new lc(8, this, lcVar);
        in.swiggy.android.dagger.u8 u8Var = this.f35346l;
        in.swiggy.android.mvvm.services.k kVar = u8Var.f40394c;
        AppCompatActivity appCompatActivity = u8Var.b;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (appCompatActivity.isFinishing() || supportFragmentManager.isDestroyed() || supportFragmentManager.isStateSaved() || supportFragmentManager.findFragmentByTag("mro_cart_replace_dialog") != null) {
            return;
        }
        CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_title), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_body), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_positive), kVar.getString(in.swiggy.android.menupage.k.mro_replace_cart_negative), null, 960);
        customDialogV4N.Q = new com.google.android.material.internal.l(lcVar2, 20);
        in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, supportFragmentManager, "mro_cart_replace_dialog", false);
    }

    public final String g() {
        String str = ((pc) this.f35347m.getValue()).f35386f;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    public final String h() {
        in.swiggy.grouporder.data.config.o oVar;
        in.swiggy.grouporder.data.config.u uVarE = this.b.e();
        String str = (uVarE == null || (oVar = uVarE.f84464e) == null) ? null : oVar.b;
        return str == null ? "" : str;
    }

    public final ICartService i() {
        String strD;
        Restaurant restaurant = this.q;
        if ((restaurant == null || (strD = restaurant.mId) == null) && (strD = s0.D(this.f35336a)) == null) {
            strD = "";
        }
        return this.f35341g.getCartService(new CartServiceProviderContext(strD, null, 2, null));
    }

    public final long j() {
        in.swiggy.grouporder.data.config.f fVar;
        in.swiggy.grouporder.data.config.u uVarE = this.b.e();
        return (uVarE == null || (fVar = uVarE.f84461a) == null) ? 5000 : fVar.f84422f;
    }

    public final void k(boolean z) {
        if (z) {
            Restaurant restaurant = this.q;
            String str = restaurant != null ? restaurant.mId : null;
            if (str == null) {
                str = "";
            }
            in.swiggy.grouporder.analytics.a aVar = this.f35345k;
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
            aVar2.d(aVar2.i("menu", "click-grp-invite-button", "invite-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar, str), aVar.c()));
        }
        in.swiggy.android.dagger.u8 u8Var = this.f35346l;
        u8Var.getClass();
        in.swiggy.android.dagger.u8.a(u8Var, InteractionType.INVITE_MORE, null, null, null, null, null, null, 126);
    }

    public final void l() {
        in.swiggy.grouporder.m mVar = this.b;
        mVar.f84535k.f(false);
        mVar.f84534j.f(false);
        in.swiggy.grouporder.a aVar = this.f35337c;
        aVar.f84373a.f(false);
        aVar.b.f(false);
        aVar.f84374c.f("");
        kotlinx.coroutines.flow.q0 q0Var = this.f35347m;
        pc pcVarA = pc.a((pc) q0Var.getValue(), false, false, false, false, "", null, 0, false, 227);
        q0Var.getClass();
        q0Var.l(null, pcVarA);
    }

    public final void m() {
        Restaurant restaurant = this.q;
        if (restaurant != null && this.v && !((pc) this.f35347m.getValue()).f35383c && Intrinsics.e(restaurant.hideGroupOrder, Boolean.FALSE) && this.b.a(restaurant.mId)) {
            in.swiggy.grouporder.a aVar = this.f35337c;
            if (aVar.f84379h) {
                return;
            }
            aVar.f84379h = true;
            String str = restaurant.mId;
            if (str == null) {
                str = "";
            }
            MenuGroupOrderController$maybeShowCartNudge$1 menuGroupOrderController$maybeShowCartNudge$1 = new MenuGroupOrderController$maybeShowCartNudge$1(0, this, oc.class, "onInteractionRefresh", "onInteractionRefresh()V", 0);
            in.swiggy.android.dagger.u8 u8Var = this.f35346l;
            u8Var.getClass();
            in.swiggy.android.dagger.u8.a(u8Var, InteractionType.NUDGE_TO_MOVE_TO_GROUP_CART, null, null, str, null, null, menuGroupOrderController$maybeShowCartNudge$1, 54);
        }
    }

    public final void n() {
        String strD;
        String strG = g();
        if (strG == null) {
            return;
        }
        String str = this.f35337c.f84378g;
        MenuRoute menuRoute = this.f35336a;
        if (str == null && (str = menuRoute.w) == null) {
            return;
        }
        String str2 = str;
        Restaurant restaurant = this.q;
        if ((restaurant == null || (strD = restaurant.mId) == null) && (strD = s0.D(menuRoute)) == null) {
            return;
        }
        String str3 = strD;
        if (this.x.compareAndSet(false, true)) {
            MenuGroupOrderController$showJoinIfRequired$1 menuGroupOrderController$showJoinIfRequired$1 = new MenuGroupOrderController$showJoinIfRequired$1(0, this, oc.class, "onInteractionRefresh", "onInteractionRefresh()V", 0);
            in.swiggy.android.dagger.u8 u8Var = this.f35346l;
            u8Var.getClass();
            in.swiggy.android.dagger.u8.a(u8Var, InteractionType.JOIN, strG, str2, str3, null, null, menuGroupOrderController$showJoinIfRequired$1, 48);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        in.swiggy.grouporder.data.config.f fVar;
        if (this.v) {
            kotlinx.coroutines.flow.q0 q0Var = this.f35347m;
            if (((pc) q0Var.getValue()).f35383c) {
                pc pcVar = (pc) q0Var.getValue();
                int iA0 = i().getCart().a0();
                if (iA0 < 0) {
                    iA0 = 0;
                }
                pc pcVarA = pc.a(pcVar, false, false, false, false, null, null, iA0, false, 191);
                q0Var.getClass();
                q0Var.l(null, pcVarA);
                m();
                in.swiggy.grouporder.data.config.u uVarE = this.b.e();
                long j2 = (uVarE == null || (fVar = uVarE.f84461a) == null) ? 1500 : fVar.f84418a;
                kotlinx.coroutines.d0 d0Var = this.o;
                if (d0Var == null) {
                    return;
                }
                kotlinx.coroutines.u1 u1Var = this.s;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.s = kotlinx.coroutines.n.w(d0Var, null, null, new MenuGroupOrderController$updateGroupCart$1(this, j2, null), 3);
            }
        }
    }

    public final void p() {
        kotlinx.coroutines.u1 u1Var = this.r;
        if (u1Var == null || !u1Var.a()) {
            if (!this.w) {
                this.w = true;
                i().setOnCartChangedListener(this);
            }
            kotlinx.coroutines.d0 d0Var = this.o;
            this.r = d0Var != null ? kotlinx.coroutines.n.w(d0Var, null, null, new MenuGroupOrderController$startSynchronization$1(this, null), 3) : null;
        }
    }

    public final void q(boolean z) {
        kotlinx.coroutines.u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r = null;
        kotlinx.coroutines.u1 u1Var2 = this.s;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.s = null;
        if (this.w) {
            i().removeOnCartChangedListener(this);
            this.w = false;
        }
        if (z) {
            this.f35342h.C();
        }
    }
}
