package in.swiggy.android.menu.footer;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.GsonBuilder;
import defpackage.e;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.compose.superbutton.j;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.s;
import in.swiggy.android.dls.compose.superbutton.t;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.menu.d;
import in.swiggy.android.menupage.viewmodel.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupOrderCartItem;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.grouporder.data.config.j0;
import in.swiggy.grouporder.data.config.s0;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.data.models.f;
import in.swiggy.grouporder.m;
import in.swiggy.grouporder.states.InteractionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.repositories.cart.interfaces.a {
    public final ObservableField A;
    public f B;
    public final q0 C;
    public Long D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final in.swiggy.android.composer.dls.superbutton.a H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f55791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.grouporder.a f55792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f55793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.b f55795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f55796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.grouporder.data.usecase.a f55797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ICartService f55798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f55799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f55800m;
    public final in.swiggy.android.menupage.viewmodel.f n;
    public final in.swiggy.android.lottieloader.b o;
    public final in.swiggy.android.lottieloader.b p;
    public final i q;
    public final dagger.a r;
    public in.swiggy.grouporder.data.models.b s;
    public boolean t;
    public boolean u;
    public u1 v;
    public u1 w;
    public u1 x;
    public u1 y;
    public final ObservableField z;

    public b(m mVar, in.swiggy.grouporder.a aVar, in.swiggy.grouporder.analytics.a aVar2, in.swiggy.android.menu.impl.a aVar3, in.swiggy.grouporder.data.usecase.b bVar, in.swiggy.grouporder.data.usecase.a aVar4, in.swiggy.grouporder.data.usecase.a aVar5, ICartService iCartService, k kVar, in.swiggy.android.repositories.interfaces.a aVar6, in.swiggy.android.menupage.viewmodel.f fVar, in.swiggy.android.lottieloader.b bVar2, in.swiggy.android.lottieloader.b bVar3, i iVar, dagger.a aVar7) {
        j0 j0Var;
        String str;
        j0 j0Var2;
        j0 j0Var3;
        j0 j0Var4;
        String str2;
        j0 j0Var5;
        String str3;
        mVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        aVar4.getClass();
        aVar5.getClass();
        iCartService.getClass();
        aVar6.getClass();
        this.f55791d = mVar;
        this.f55792e = aVar;
        this.f55793f = aVar2;
        this.f55794g = aVar3;
        this.f55795h = bVar;
        this.f55796i = aVar4;
        this.f55797j = aVar5;
        this.f55798k = iCartService;
        this.f55799l = kVar;
        this.f55800m = aVar6;
        this.n = fVar;
        this.o = bVar2;
        this.p = bVar3;
        this.q = iVar;
        this.r = aVar7;
        u uVarE = mVar.e();
        String str4 = "";
        this.z = new ObservableField((uVarE == null || (j0Var5 = uVarE.f84469j) == null || (str3 = j0Var5.f84433d) == null) ? "" : str3);
        u uVarE2 = mVar.e();
        this.A = new ObservableField((uVarE2 == null || (j0Var4 = uVarE2.f84469j) == null || (str2 = j0Var4.b) == null) ? "" : str2);
        this.C = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        final int i2 = 0;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.footer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.grouporder.data.config.f fVar2;
                int i3;
                in.swiggy.grouporder.data.config.f fVar3;
                in.swiggy.grouporder.data.config.f fVar4;
                int i4 = i2;
                b bVar4 = this.b;
                switch (i4) {
                    case 0:
                        u uVarE3 = bVar4.f55791d.e();
                        i3 = (uVarE3 != null && (fVar2 = uVarE3.f84461a) != null) ? fVar2.f84420d : 10000;
                        break;
                    case 1:
                        u uVarE4 = bVar4.f55791d.e();
                        i3 = (uVarE4 != null && (fVar3 = uVarE4.f84461a) != null) ? fVar3.f84422f : 5000;
                        break;
                    default:
                        u uVarE5 = bVar4.f55791d.e();
                        i3 = (uVarE5 != null && (fVar4 = uVarE5.f84461a) != null) ? fVar4.f84418a : 1500;
                        break;
                }
                return Long.valueOf(i3);
            }
        });
        final int i3 = 1;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.footer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.grouporder.data.config.f fVar2;
                int i4;
                in.swiggy.grouporder.data.config.f fVar3;
                in.swiggy.grouporder.data.config.f fVar4;
                int i5 = i3;
                b bVar4 = this.b;
                switch (i5) {
                    case 0:
                        u uVarE3 = bVar4.f55791d.e();
                        i4 = (uVarE3 != null && (fVar2 = uVarE3.f84461a) != null) ? fVar2.f84420d : 10000;
                        break;
                    case 1:
                        u uVarE4 = bVar4.f55791d.e();
                        i4 = (uVarE4 != null && (fVar3 = uVarE4.f84461a) != null) ? fVar3.f84422f : 5000;
                        break;
                    default:
                        u uVarE5 = bVar4.f55791d.e();
                        i4 = (uVarE5 != null && (fVar4 = uVarE5.f84461a) != null) ? fVar4.f84418a : 1500;
                        break;
                }
                return Long.valueOf(i4);
            }
        });
        final int i4 = 2;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.footer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.grouporder.data.config.f fVar2;
                int i5;
                in.swiggy.grouporder.data.config.f fVar3;
                in.swiggy.grouporder.data.config.f fVar4;
                int i6 = i4;
                b bVar4 = this.b;
                switch (i6) {
                    case 0:
                        u uVarE3 = bVar4.f55791d.e();
                        i5 = (uVarE3 != null && (fVar2 = uVarE3.f84461a) != null) ? fVar2.f84420d : 10000;
                        break;
                    case 1:
                        u uVarE4 = bVar4.f55791d.e();
                        i5 = (uVarE4 != null && (fVar3 = uVarE4.f84461a) != null) ? fVar3.f84422f : 5000;
                        break;
                    default:
                        u uVarE5 = bVar4.f55791d.e();
                        i5 = (uVarE5 != null && (fVar4 = uVarE5.f84461a) != null) ? fVar4.f84418a : 1500;
                        break;
                }
                return Long.valueOf(i5);
            }
        });
        u uVarE3 = mVar.e();
        String str5 = (uVarE3 == null || (j0Var3 = uVarE3.f84469j) == null || (str5 = j0Var3.f84431a) == null) ? "" : str5;
        u uVarE4 = mVar.e();
        String str6 = (uVarE4 == null || (j0Var2 = uVarE4.f84469j) == null || (str6 = j0Var2.f84431a) == null) ? "" : str6;
        o oVar = new o(null);
        in.swiggy.android.dls.icon.compose.b bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_ic_forward_arrow_20dp);
        IconColor iconColor = IconColor.COLOR_BACKGROUND_PRIMARY;
        u uVarE5 = mVar.e();
        if (uVarE5 != null && (j0Var = uVarE5.f84469j) != null && (str = j0Var.f84431a) != null) {
            str4 = str;
        }
        this.H = new in.swiggy.android.composer.dls.superbutton.a(str5, str6, oVar, j.b, new s(new t(bVar4, iconColor, str4)), null, new GroupCartMenuCroutonViewModel$buttonState$1(0, this, b.class, "navigateToIntermediateCart", "navigateToIntermediateCart()V", 0), 1280);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0136  */
    /* JADX WARN: Code duplicated, block: B:80:0x013a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x014a  */
    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ba, code lost:
    
        if (r0 == r14) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        if (r1 == r14) goto L114;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object R3(b bVar, in.swiggy.android.tejas.commons.error.s sVar, ContinuationImpl continuationImpl) {
        GroupCartMenuCroutonViewModel$handleFailure$1 groupCartMenuCroutonViewModel$handleFailure$1;
        s0 s0Var;
        String str;
        s0 s0Var2;
        String str2;
        s0 s0Var3;
        String strB;
        u1 u1Var;
        u1 u1Var2;
        String str3;
        u uVarE;
        String str4;
        u uVarE2;
        String str5;
        s0 s0Var4;
        String str6;
        s0 s0Var5;
        Lazy lazy = bVar.F;
        dagger.a aVar = bVar.r;
        i iVar = bVar.q;
        k kVar = bVar.f55799l;
        in.swiggy.android.menu.impl.a aVar2 = bVar.f55794g;
        in.swiggy.grouporder.analytics.a aVar3 = bVar.f55793f;
        in.swiggy.grouporder.a aVar4 = bVar.f55792e;
        m mVar = bVar.f55791d;
        if (continuationImpl instanceof GroupCartMenuCroutonViewModel$handleFailure$1) {
            groupCartMenuCroutonViewModel$handleFailure$1 = (GroupCartMenuCroutonViewModel$handleFailure$1) continuationImpl;
            int i2 = groupCartMenuCroutonViewModel$handleFailure$1.f55763c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                groupCartMenuCroutonViewModel$handleFailure$1.f55763c = i2 - Integer.MIN_VALUE;
            } else {
                groupCartMenuCroutonViewModel$handleFailure$1 = new GroupCartMenuCroutonViewModel$handleFailure$1(bVar, continuationImpl);
            }
        } else {
            groupCartMenuCroutonViewModel$handleFailure$1 = new GroupCartMenuCroutonViewModel$handleFailure$1(bVar, continuationImpl);
        }
        GroupCartMenuCroutonViewModel$handleFailure$1 groupCartMenuCroutonViewModel$handleFailure$2 = groupCartMenuCroutonViewModel$handleFailure$1;
        Object obj = groupCartMenuCroutonViewModel$handleFailure$2.f55762a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = groupCartMenuCroutonViewModel$handleFailure$2.f55763c;
        if (i3 == 0) {
            l.b(obj);
            if (sVar instanceof in.swiggy.android.tejas.commons.error.f) {
                in.swiggy.android.tejas.commons.error.f fVar = (in.swiggy.android.tejas.commons.error.f) sVar;
                int iA = fVar.a();
                if (iA == 1 || iA == 8) {
                    String str7 = aVar4.f84376e;
                    if (str7 == null) {
                        str7 = "";
                    }
                    u uVarE3 = mVar.e();
                    if (uVarE3 == null || (s0Var3 = uVarE3.f84471l) == null || (str = s0Var3.b) == null) {
                        str = "";
                    }
                    aVar3.f(str7, str);
                    u uVarE4 = mVar.e();
                    aVar2.n((uVarE4 == null || (s0Var2 = uVarE4.f84471l) == null || (str2 = s0Var2.b) == null) ? "" : str2, kVar.s(g.dimen_140dp), new Integer(in.swiggy.dls.componentkit.f.dls_ck_minus_12dp), ((Number) lazy.getF87262a()).longValue(), false);
                    groupCartMenuCroutonViewModel$handleFailure$2.f55763c = 2;
                    in.swiggy.grouporder.data.models.b bVar2 = bVar.s;
                    if (bVar2 == null || (objZ3 = bVar.Z3(bVar2, false, groupCartMenuCroutonViewModel$handleFailure$2)) != obj2) {
                        Object objZ3 = Unit.f87273a;
                    }
                } else if (iA == 94) {
                    String str8 = mVar.n;
                    strB = fVar.b();
                    if (strB == null) {
                        strB = "";
                    }
                    aVar2.l(str8 != null ? str8 : "", strB, true);
                    u1Var = bVar.y;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    u1Var2 = bVar.x;
                    if (u1Var2 != null) {
                        u1Var2.e(null);
                    }
                    bVar.f55798k.wipe();
                    mVar.m();
                    aVar4.a();
                    mVar.r.k(InteractionType.DELETE);
                    iVar.invoke();
                } else if (iA != 5 && iA != 6) {
                    switch (iA) {
                        case 86:
                            String strE = ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e();
                            String strB2 = fVar.b();
                            aVar2.l(strE, strB2 != null ? strB2 : "", false);
                            break;
                        case 87:
                            String strE2 = ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e();
                            String strB3 = fVar.b();
                            aVar2.l(strE2, strB3 != null ? strB3 : "", false);
                            break;
                        case 88:
                            String str9 = mVar.n;
                            strB = fVar.b();
                            if (strB == null) {
                                strB = "";
                            }
                            aVar2.l(str9 != null ? str9 : "", strB, true);
                            u1Var = bVar.y;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            u1Var2 = bVar.x;
                            if (u1Var2 != null) {
                                u1Var2.e(null);
                            }
                            bVar.f55798k.wipe();
                            mVar.m();
                            aVar4.a();
                            mVar.r.k(InteractionType.DELETE);
                            iVar.invoke();
                            break;
                        case 89:
                            mVar.f84536l.f(true);
                            groupCartMenuCroutonViewModel$handleFailure$2.f55763c = 1;
                            in.swiggy.grouporder.data.models.b bVar3 = bVar.s;
                            if (bVar3 == null || (objZ3 = bVar.Z3(bVar3, false, groupCartMenuCroutonViewModel$handleFailure$2)) != obj2) {
                                Object objZ4 = Unit.f87273a;
                            }
                            break;
                        default:
                            bVar.X3(fVar.b());
                            break;
                    }
                } else {
                    iVar.invoke();
                }
                return obj2;
            }
            if (sVar instanceof r) {
                bVar.X3(((r) sVar).b());
            } else {
                u uVarE5 = mVar.e();
                bVar.X3((uVarE5 == null || (s0Var = uVarE5.f84471l) == null) ? null : s0Var.f84460c);
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    l.b(obj);
                    return Unit.f87273a;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            if (bVar.D != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l2 = bVar.D;
                l2.getClass();
                if (jCurrentTimeMillis - l2.longValue() > 3000) {
                    str3 = aVar4.f84376e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    uVarE = mVar.e();
                    if (uVarE != null || (s0Var5 = uVarE.f84471l) == null || (str4 = s0Var5.f84459a) == null) {
                        str4 = "";
                    }
                    aVar3.f(str3, str4);
                    uVarE2 = mVar.e();
                    if (uVarE2 != null || (s0Var4 = uVarE2.f84471l) == null || (str6 = s0Var4.f84459a) == null) {
                        str5 = "";
                    } else {
                        str5 = str6;
                    }
                    aVar2.n(str5, kVar.s(g.dimen_140dp), Integer.valueOf(d.cart_lock), ((Number) lazy.getF87262a()).longValue(), false);
                    bVar.D = Long.valueOf(System.currentTimeMillis());
                }
            } else {
                str3 = aVar4.f84376e;
                if (str3 == null) {
                    str3 = "";
                }
                uVarE = mVar.e();
                if (uVarE != null) {
                    str4 = "";
                } else {
                    str4 = "";
                }
                aVar3.f(str3, str4);
                uVarE2 = mVar.e();
                if (uVarE2 != null) {
                    str5 = "";
                } else {
                    str5 = "";
                }
                aVar2.n(str5, kVar.s(g.dimen_140dp), Integer.valueOf(d.cart_lock), ((Number) lazy.getF87262a()).longValue(), false);
                bVar.D = Long.valueOf(System.currentTimeMillis());
            }
        }
        return Unit.f87273a;
    }

    public static final void S3(b bVar, long j2) {
        u1 u1Var = bVar.y;
        if (u1Var != null) {
            u1Var.e(null);
        }
        n.w(ViewModelKt.getViewModelScope(bVar), null, null, new GroupCartMenuCroutonViewModel$pollGroupCart$1(j2, bVar, null), 3);
    }

    public static final void T3(b bVar) {
        String str;
        j0 j0Var;
        u uVarE = bVar.f55791d.e();
        if (uVarE == null || (j0Var = uVarE.f84469j) == null || (str = j0Var.f84432c) == null) {
            str = "";
        }
        bVar.z.f(x.t(str, "<item_count>", String.valueOf(bVar.f55798k.getCart().a0()), false));
    }

    public final void U3() {
        ICartService iCartService = this.f55798k;
        iCartService.removeOnCartChangedListener(this);
        this.t = true;
        n.j(ViewModelKt.getViewModelScope(this).getCoroutineContext());
        this.u = true;
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.C;
        q0Var.getClass();
        q0Var.l(null, bool);
        if (this.f55792e.b.b) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            cart.getClass();
            in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cart;
            in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
            String str = aVar2.H;
            String str2 = aVar2.J;
            LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap3 = aVar2.f62738a;
            linkedHashMap3.getClass();
            Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it = linkedHashMap3.entrySet().iterator();
            while (it.hasNext()) {
                LinkedHashMap<String, MenuItemInCart> value = it.next().getValue();
                value.getClass();
                for (Map.Entry<String, MenuItemInCart> entry : value.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap2, linkedHashMap, aVar);
            in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
            if (aVar3 != null) {
                m0 m0Var = aVar3.p;
            }
            this.o.getClass();
            in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap2, linkedHashMap, aVar);
            iCartService.wipe();
            in.swiggy.android.repositories.cart.data.a aVar4 = aVar.f62754a;
            aVar4.H = str;
            aVar4.J = str2;
            in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap2, linkedHashMap, aVar);
            this.p.getClass();
            iCartService.save();
        }
    }

    public final q0 V3() {
        return this.C;
    }

    public final Object W3(in.swiggy.android.tejas.commons.api.models.a aVar, boolean z, SuspendLambda suspendLambda) {
        String sharedCartQr;
        String sharedCartDeeplink;
        String hostUserId;
        Map userCartMap;
        if (!aVar.h() || aVar.getData() == null) {
            return Unit.f87273a;
        }
        in.swiggy.grouporder.data.models.b bVar = (in.swiggy.grouporder.data.models.b) aVar.getData();
        String userFirstName = "";
        if (bVar == null || (sharedCartQr = bVar.getSharedCartQr()) == null) {
            sharedCartQr = "";
        }
        m mVar = this.f55791d;
        mVar.getClass();
        mVar.o = sharedCartQr;
        in.swiggy.grouporder.data.models.b bVar2 = (in.swiggy.grouporder.data.models.b) aVar.getData();
        if (bVar2 == null || (sharedCartDeeplink = bVar2.getSharedCartDeeplink()) == null) {
            sharedCartDeeplink = "";
        }
        mVar.p = sharedCartDeeplink;
        in.swiggy.grouporder.data.models.b bVar3 = (in.swiggy.grouporder.data.models.b) aVar.getData();
        if (bVar3 == null || (hostUserId = bVar3.getHostUserId()) == null) {
            hostUserId = "";
        }
        mVar.q = hostUserId;
        in.swiggy.grouporder.data.models.b bVar4 = (in.swiggy.grouporder.data.models.b) aVar.getData();
        if (bVar4 != null && (userCartMap = bVar4.getUserCartMap()) != null) {
            for (Map.Entry entry : userCartMap.entrySet()) {
                if (Intrinsics.e(((in.swiggy.grouporder.data.models.g) entry.getValue()).getUserDetails().getCom.newrelic.agent.android.analytics.AnalyticsAttribute.USER_ID_ATTRIBUTE java.lang.String(), mVar.q)) {
                    userFirstName = ((in.swiggy.grouporder.data.models.g) entry.getValue()).getUserDetails().getUserFirstName();
                }
            }
        }
        mVar.n = userFirstName;
        Object data = aVar.getData();
        data.getClass();
        Object objZ3 = Z3((in.swiggy.grouporder.data.models.b) data, z, suspendLambda);
        return objZ3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objZ3 : Unit.f87273a;
    }

    public final void X3(String str) {
        String str2 = this.f55792e.f84376e;
        if (str2 == null) {
            str2 = "";
        }
        this.f55793f.f(str2, str == null ? "" : str);
        this.f55794g.n(str == null ? "" : str, this.f55799l.s(g.dimen_140dp), null, ((Number) this.F.getF87262a()).longValue(), true);
    }

    public final void Y3(long j2) {
        if (this.t) {
            return;
        }
        u1 u1Var = this.x;
        if (u1Var != null) {
            u1Var.e(null);
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new GroupCartMenuCroutonViewModel$updateCart$1(j2, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x026d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [in.swiggy.android.tejas.commons.oldapi.models.menu.Variants, in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final Object Z3(in.swiggy.grouporder.data.models.b bVar, boolean z, ContinuationImpl continuationImpl) {
        GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1 groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1;
        in.swiggy.grouporder.data.models.b bVar2;
        boolean z2;
        Unit unit;
        MenuItem menuItem;
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list;
        in.swiggy.grouporder.data.models.b bVar3;
        boolean z3;
        in.swiggy.grouporder.data.models.b bVar4;
        if (continuationImpl instanceof GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1) {
            groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1 = (GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1) continuationImpl;
            int i2 = groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55789e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55789e = i2 - Integer.MIN_VALUE;
            } else {
                groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1 = new GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1(this, continuationImpl);
            }
        } else {
            groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1 = new GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1(this, continuationImpl);
        }
        Object obj = groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55787c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55789e;
        ?? r6 = 0;
        if (i3 == 0) {
            l.b(obj);
            in.swiggy.grouporder.data.models.g gVar = (in.swiggy.grouporder.data.models.g) bVar.getUserCartMap().get(((in.swiggy.android.repositories.saveablecontexts.f) this.f55800m).t());
            if (gVar != null) {
                List userCart = gVar.getUserCart();
                ICartService iCartService = this.f55798k;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
                in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
                GsonBuilder gsonBuilder = new GsonBuilder();
                in.swiggy.android.commons.shared.a aVar2 = new in.swiggy.android.commons.shared.a();
                Class cls = Boolean.TYPE;
                gsonBuilder.registerTypeAdapter(cls, aVar2);
                gsonBuilder.registerTypeAdapter(cls, aVar2);
                gsonBuilder.serializeNulls().setLenient();
                gsonBuilder.create();
                groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55786a = bVar;
                groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.b = z;
                groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55789e = 1;
                if (aVar == null) {
                    unit = Unit.f87273a;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
                    String str = aVar3.H;
                    String str2 = aVar3.J;
                    LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap3 = aVar3.f62738a;
                    linkedHashMap3.getClass();
                    Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it = linkedHashMap3.entrySet().iterator();
                    while (it.hasNext()) {
                        LinkedHashMap<String, MenuItemInCart> value = it.next().getValue();
                        value.getClass();
                        for (Map.Entry<String, MenuItemInCart> entry : value.entrySet()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap2, linkedHashMap, aVar);
                    in.swiggy.android.repositories.cart.data.a aVar4 = aVar.f62754a;
                    if (aVar4 != null) {
                        m0 m0Var = aVar4.p;
                    }
                    this.o.getClass();
                    iCartService.wipe();
                    in.swiggy.android.repositories.cart.data.a aVar5 = aVar.f62754a;
                    aVar5.H = str;
                    aVar5.J = str2;
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    if (userCart != null) {
                        Iterator it2 = userCart.iterator();
                        while (it2.hasNext()) {
                            GroupOrderCartItem groupOrderCartItem = (GroupOrderCartItem) it2.next();
                            if (!Intrinsics.e(groupOrderCartItem.getRewardType(), in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
                                MenuItemInCart menuItemInCart = new MenuItemInCart();
                                MenuItem menuItem2 = new MenuItem();
                                ArrayList arrayList = new ArrayList();
                                menuItem2.mName = groupOrderCartItem.getName();
                                Iterator it3 = it2;
                                ICartService iCartService2 = iCartService;
                                String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(groupOrderCartItem.a(menuItem2.mAddonGroups), String.valueOf(groupOrderCartItem.getMenuItemId()), groupOrderCartItem.o(r6, r6));
                                if (linkedHashMap.containsKey(strA)) {
                                    MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap.get(strA);
                                    if (menuItemInCart2 == null || (menuItem = menuItemInCart2.m()) == null) {
                                        menuItem = new MenuItem();
                                    }
                                    menuItem2 = menuItem;
                                    MenuItemInCart menuItemInCart3 = (MenuItemInCart) linkedHashMap.get(strA);
                                    if (menuItemInCart3 != null && (list = menuItemInCart3.comboInfoContainer) != null) {
                                        arrayList.addAll(list);
                                    }
                                }
                                menuItem2.mAddonGroups = groupOrderCartItem.getMValidAddons();
                                menuItem2.mVariants = groupOrderCartItem.getMValidVariants();
                                menuItem2.mVariantsV2 = groupOrderCartItem.getMValidVariantsV2();
                                menuItem2.mId = String.valueOf(groupOrderCartItem.getMenuItemId());
                                menuItem2.mRewardType = groupOrderCartItem.getRewardType();
                                menuItem2.isStrikeThrough = Boolean.valueOf(groupOrderCartItem.getMIsStrikeThrough());
                                menuItem2.defaultVariantCombinationFinalPrice = new Double(groupOrderCartItem.getAddonsPrice() + groupOrderCartItem.getVariantsPrice());
                                menuItemInCart.A(groupOrderCartItem.getMSubtotal());
                                menuItemInCart.B(groupOrderCartItem.getMSubtotalDiscount());
                                if (groupOrderCartItem.getMBasePrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                    menuItem2.D(groupOrderCartItem.getMBasePrice());
                                }
                                if (groupOrderCartItem.getMFinalPrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                    menuItem2.mFinalPrice = new Double(groupOrderCartItem.getMFinalPrice());
                                }
                                menuItemInCart.v(menuItem2);
                                menuItemInCart.u(groupOrderCartItem.getMFinalPrice());
                                Integer quantity = groupOrderCartItem.getQuantity();
                                int iIntValue = quantity != null ? quantity.intValue() : 0;
                                if (arrayList.isEmpty() || iIntValue <= 0) {
                                    Integer quantity2 = groupOrderCartItem.getQuantity();
                                    if (quantity2 != null) {
                                        aVar.updateCompoundMenuItem(menuItemInCart.m(), quantity2.intValue(), groupOrderCartItem.a(menuItem2.mAddonGroups), groupOrderCartItem.o(menuItem2.mVariants, menuItem2.mVariantsV2), "", menuItemInCart.k());
                                        linkedHashMap4 = linkedHashMap4;
                                        iCartService = iCartService2;
                                        r6 = 0;
                                        it2 = it3;
                                    }
                                } else {
                                    in.swiggy.android.widget.griddishfirst.view.di.a.m(linkedHashMap2, linkedHashMap4, groupOrderCartItem, arrayList, menuItem2);
                                }
                                it2 = it3;
                                iCartService = iCartService2;
                                r6 = 0;
                            }
                        }
                    }
                    in.swiggy.android.widget.griddishfirst.view.di.a.T(linkedHashMap4, linkedHashMap2, aVar);
                    iCartService.save();
                    this.p.getClass();
                    unit = Unit.f87273a;
                }
                if (unit == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bVar3 = bVar;
                z3 = z;
            } else {
                bVar2 = bVar;
                z2 = z;
            }
            bVar4 = this.s;
            if (bVar4 != null) {
                d0 viewModelScope = ViewModelKt.getViewModelScope(this);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1(this, bVar4, bVar2, z2, null), 2);
            }
            this.s = bVar2;
            return Unit.f87273a;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.b;
        bVar3 = groupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1.f55786a;
        l.b(obj);
        z2 = z3;
        bVar2 = bVar3;
        bVar4 = this.s;
        if (bVar4 != null) {
            d0 viewModelScope2 = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            n.w(viewModelScope2, kotlinx.coroutines.scheduling.d.f88225a, null, new GroupCartMenuCroutonViewModel$showItemsUpdatedInGroupCartToast$1(this, bVar4, bVar2, z2, null), 2);
        }
        this.s = bVar2;
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f55791d.i()) {
            return;
        }
        this.t = false;
        u1 u1Var = this.w;
        if (u1Var != null) {
            u1Var.e(null);
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new GroupCartMenuCroutonViewModel$getGroupCartOnce$1(this, null), 3);
        this.f55798k.setOnCartChangedListener(this);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        Y3(((Number) this.G.getF87262a()).longValue());
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        n.h(ViewModelKt.getViewModelScope(this), null);
        U3();
    }
}
