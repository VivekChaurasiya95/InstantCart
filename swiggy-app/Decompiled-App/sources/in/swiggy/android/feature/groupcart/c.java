package in.swiggy.android.feature.groupcart;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.home.viewmodel.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.componentkit.basecrouton.models.o;
import in.swiggy.dls.componentkit.basecrouton.models.p;
import in.swiggy.dls.componentkit.basecrouton.models.v;
import in.swiggy.grouporder.data.config.f;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.m;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public boolean A;
    public final q0 B;
    public final q0 C;
    public final a D;
    public final a E;
    public final Lazy F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f48857a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.overlays.groupOrderCrouton.store.a f48858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f48859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f48860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f48861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f48862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f48863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CoroutineContext f48864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CoroutineContext f48865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f48866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f48867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f48868m;
    public in.swiggy.android.overlays.groupOrderCrouton.ui.e n;
    public final Lazy o;
    public in.swiggy.android.overlays.groupOrderCrouton.store.c p;
    public boolean q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final MutableLiveData t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public String y;
    public final ObservableField z;

    /* JADX WARN: Type inference failed for: r3v14, types: [in.swiggy.android.feature.groupcart.a] */
    /* JADX WARN: Type inference failed for: r3v15, types: [in.swiggy.android.feature.groupcart.a] */
    public c(dagger.a aVar, m mVar, in.swiggy.android.overlays.groupOrderCrouton.store.a aVar2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar3, e eVar, in.swiggy.android.mvvm.home.viewmodel.b bVar, j jVar, i iVar, in.swiggy.android.croutonFramework.a aVar4) {
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
        aVar.getClass();
        mVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        dVar2.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar4.getClass();
        this.f48857a = aVar;
        this.b = mVar;
        this.f48858c = aVar2;
        this.f48859d = kVar;
        this.f48860e = cVar;
        this.f48861f = aVar3;
        this.f48862g = eVar;
        this.f48863h = bVar;
        this.f48864i = dVar;
        this.f48865j = dVar2;
        this.f48866k = jVar;
        this.f48867l = iVar;
        this.f48868m = aVar4;
        final int i2 = 0;
        this.n = new in.swiggy.android.overlays.groupOrderCrouton.ui.e("", false, false, false);
        final int i3 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.groupcart.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVarB;
                List listSplit$default;
                String str;
                List listSplit$default2;
                String str2;
                int i4 = i3;
                String strA = null;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        m mVar2 = cVar2.b;
                        if (mVar2.o.length() == 0) {
                            n.w(n.a(cVar2.f48864i), null, null, new GroupCartCroutonViewModel$onCheckoutClick$1$1(cVar2, null), 3);
                        }
                        u uVarE = mVar2.e();
                        if (uVarE != null && (fVarB = uVarE.b()) != null) {
                            strA = fVarB.a();
                        }
                        String str3 = mVar2.t;
                        if (strA != null && str3 != null) {
                            cVar2.f48862g.invoke(x.t(strA, "<group_cart_id>", str3, false));
                        }
                        return Unit.f87273a;
                    case 1:
                        return new ObservableField(cVar2.f48859d.f(com.bumptech.glide.d.Q()));
                    case 2:
                        try {
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar3 = cVar2.p;
                            String link = cVar3 != null ? cVar3.a().getLink() : null;
                            String str4 = "";
                            if (link != null) {
                                try {
                                    listSplit$default = StringsKt__StringsKt.split$default(link, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                                } catch (Exception e2) {
                                    w.l("GroupCartCroutonViewModel", e2);
                                }
                            } else {
                                listSplit$default = null;
                            }
                            if (listSplit$default != null && (str = (String) CollectionsKt.d0(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null)) != null && (str2 = (String) listSplit$default2.get(0)) != null) {
                                str4 = str2;
                            }
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar4 = cVar2.p;
                            String strB = cVar4 != null ? cVar4.b() : null;
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar5 = cVar2.p;
                            strA = cVar5 != null ? cVar5.c() : null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("swiggy://menu?restaurant_id=" + strA);
                            com.facebook.appevents.j.i(sb, strB, "group_cart_id");
                            com.facebook.appevents.j.i(sb, str4, "host_name");
                            cVar2.f48862g.invoke(sb.toString());
                            break;
                        } catch (Exception e3) {
                            w.l("GroupCartCroutonViewModel", e3);
                        }
                        return Unit.f87273a;
                    default:
                        return new in.swiggy.android.overlays.groupOrderCrouton.ui.b(cVar2.r, cVar2.s, cVar2.t, cVar2.u, cVar2.v, cVar2.D, cVar2.E, (ObservableField) cVar2.o.getF87262a(), cVar2.x, cVar2.w);
                }
            }
        });
        this.r = new MutableLiveData();
        this.s = new MutableLiveData();
        this.t = new MutableLiveData();
        this.u = new MutableLiveData();
        this.v = new MutableLiveData();
        this.w = new MutableLiveData();
        this.x = new MutableLiveData();
        this.z = new ObservableField();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.B = q0VarA;
        this.C = q0VarA;
        this.D = new Function0(this) { // from class: in.swiggy.android.feature.groupcart.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVarB;
                List listSplit$default;
                String str;
                List listSplit$default2;
                String str2;
                int i4 = i2;
                String strA = null;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        m mVar2 = cVar2.b;
                        if (mVar2.o.length() == 0) {
                            n.w(n.a(cVar2.f48864i), null, null, new GroupCartCroutonViewModel$onCheckoutClick$1$1(cVar2, null), 3);
                        }
                        u uVarE = mVar2.e();
                        if (uVarE != null && (fVarB = uVarE.b()) != null) {
                            strA = fVarB.a();
                        }
                        String str3 = mVar2.t;
                        if (strA != null && str3 != null) {
                            cVar2.f48862g.invoke(x.t(strA, "<group_cart_id>", str3, false));
                        }
                        return Unit.f87273a;
                    case 1:
                        return new ObservableField(cVar2.f48859d.f(com.bumptech.glide.d.Q()));
                    case 2:
                        try {
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar3 = cVar2.p;
                            String link = cVar3 != null ? cVar3.a().getLink() : null;
                            String str4 = "";
                            if (link != null) {
                                try {
                                    listSplit$default = StringsKt__StringsKt.split$default(link, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                                } catch (Exception e2) {
                                    w.l("GroupCartCroutonViewModel", e2);
                                }
                            } else {
                                listSplit$default = null;
                            }
                            if (listSplit$default != null && (str = (String) CollectionsKt.d0(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null)) != null && (str2 = (String) listSplit$default2.get(0)) != null) {
                                str4 = str2;
                            }
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar4 = cVar2.p;
                            String strB = cVar4 != null ? cVar4.b() : null;
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar5 = cVar2.p;
                            strA = cVar5 != null ? cVar5.c() : null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("swiggy://menu?restaurant_id=" + strA);
                            com.facebook.appevents.j.i(sb, strB, "group_cart_id");
                            com.facebook.appevents.j.i(sb, str4, "host_name");
                            cVar2.f48862g.invoke(sb.toString());
                            break;
                        } catch (Exception e3) {
                            w.l("GroupCartCroutonViewModel", e3);
                        }
                        return Unit.f87273a;
                    default:
                        return new in.swiggy.android.overlays.groupOrderCrouton.ui.b(cVar2.r, cVar2.s, cVar2.t, cVar2.u, cVar2.v, cVar2.D, cVar2.E, (ObservableField) cVar2.o.getF87262a(), cVar2.x, cVar2.w);
                }
            }
        };
        final int i4 = 2;
        this.E = new Function0(this) { // from class: in.swiggy.android.feature.groupcart.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVarB;
                List listSplit$default;
                String str;
                List listSplit$default2;
                String str2;
                int i5 = i4;
                String strA = null;
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        m mVar2 = cVar2.b;
                        if (mVar2.o.length() == 0) {
                            n.w(n.a(cVar2.f48864i), null, null, new GroupCartCroutonViewModel$onCheckoutClick$1$1(cVar2, null), 3);
                        }
                        u uVarE = mVar2.e();
                        if (uVarE != null && (fVarB = uVarE.b()) != null) {
                            strA = fVarB.a();
                        }
                        String str3 = mVar2.t;
                        if (strA != null && str3 != null) {
                            cVar2.f48862g.invoke(x.t(strA, "<group_cart_id>", str3, false));
                        }
                        return Unit.f87273a;
                    case 1:
                        return new ObservableField(cVar2.f48859d.f(com.bumptech.glide.d.Q()));
                    case 2:
                        try {
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar3 = cVar2.p;
                            String link = cVar3 != null ? cVar3.a().getLink() : null;
                            String str4 = "";
                            if (link != null) {
                                try {
                                    listSplit$default = StringsKt__StringsKt.split$default(link, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                                } catch (Exception e2) {
                                    w.l("GroupCartCroutonViewModel", e2);
                                }
                            } else {
                                listSplit$default = null;
                            }
                            if (listSplit$default != null && (str = (String) CollectionsKt.d0(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null)) != null && (str2 = (String) listSplit$default2.get(0)) != null) {
                                str4 = str2;
                            }
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar4 = cVar2.p;
                            String strB = cVar4 != null ? cVar4.b() : null;
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar5 = cVar2.p;
                            strA = cVar5 != null ? cVar5.c() : null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("swiggy://menu?restaurant_id=" + strA);
                            com.facebook.appevents.j.i(sb, strB, "group_cart_id");
                            com.facebook.appevents.j.i(sb, str4, "host_name");
                            cVar2.f48862g.invoke(sb.toString());
                            break;
                        } catch (Exception e3) {
                            w.l("GroupCartCroutonViewModel", e3);
                        }
                        return Unit.f87273a;
                    default:
                        return new in.swiggy.android.overlays.groupOrderCrouton.ui.b(cVar2.r, cVar2.s, cVar2.t, cVar2.u, cVar2.v, cVar2.D, cVar2.E, (ObservableField) cVar2.o.getF87262a(), cVar2.x, cVar2.w);
                }
            }
        };
        final int i5 = 3;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.groupcart.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                f fVarB;
                List listSplit$default;
                String str;
                List listSplit$default2;
                String str2;
                int i6 = i5;
                String strA = null;
                c cVar2 = this.b;
                switch (i6) {
                    case 0:
                        m mVar2 = cVar2.b;
                        if (mVar2.o.length() == 0) {
                            n.w(n.a(cVar2.f48864i), null, null, new GroupCartCroutonViewModel$onCheckoutClick$1$1(cVar2, null), 3);
                        }
                        u uVarE = mVar2.e();
                        if (uVarE != null && (fVarB = uVarE.b()) != null) {
                            strA = fVarB.a();
                        }
                        String str3 = mVar2.t;
                        if (strA != null && str3 != null) {
                            cVar2.f48862g.invoke(x.t(strA, "<group_cart_id>", str3, false));
                        }
                        return Unit.f87273a;
                    case 1:
                        return new ObservableField(cVar2.f48859d.f(com.bumptech.glide.d.Q()));
                    case 2:
                        try {
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar3 = cVar2.p;
                            String link = cVar3 != null ? cVar3.a().getLink() : null;
                            String str4 = "";
                            if (link != null) {
                                try {
                                    listSplit$default = StringsKt__StringsKt.split$default(link, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                                } catch (Exception e2) {
                                    w.l("GroupCartCroutonViewModel", e2);
                                }
                            } else {
                                listSplit$default = null;
                            }
                            if (listSplit$default != null && (str = (String) CollectionsKt.d0(listSplit$default)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null)) != null && (str2 = (String) listSplit$default2.get(0)) != null) {
                                str4 = str2;
                            }
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar4 = cVar2.p;
                            String strB = cVar4 != null ? cVar4.b() : null;
                            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar5 = cVar2.p;
                            strA = cVar5 != null ? cVar5.c() : null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("swiggy://menu?restaurant_id=" + strA);
                            com.facebook.appevents.j.i(sb, strB, "group_cart_id");
                            com.facebook.appevents.j.i(sb, str4, "host_name");
                            cVar2.f48862g.invoke(sb.toString());
                            break;
                        } catch (Exception e3) {
                            w.l("GroupCartCroutonViewModel", e3);
                        }
                        return Unit.f87273a;
                    default:
                        return new in.swiggy.android.overlays.groupOrderCrouton.ui.b(cVar2.r, cVar2.s, cVar2.t, cVar2.u, cVar2.v, cVar2.D, cVar2.E, (ObservableField) cVar2.o.getF87262a(), cVar2.x, cVar2.w);
                }
            }
        });
    }

    public final in.swiggy.android.overlays.groupOrderCrouton.ui.b a() {
        return (in.swiggy.android.overlays.groupOrderCrouton.ui.b) this.F.getF87262a();
    }

    public final void b() {
        boolean z = Intrinsics.e(this.w.getValue(), Boolean.TRUE) && this.A;
        this.z.f(null);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(z);
        q0 q0Var = this.B;
        q0Var.getClass();
        q0Var.l(null, aVar);
        this.A = false;
    }

    public final boolean c() {
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.C.getValue();
        cVar.getClass();
        return cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        in.swiggy.android.overlays.groupOrderCrouton.store.c cVar;
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA;
        if (!this.n.f61381a) {
            b();
            return;
        }
        in.swiggy.android.overlays.groupOrderCrouton.store.c cVar2 = this.p;
        if (((cVar2 == null || cVar2.d().intValue() != 0) && ((cVar = this.p) == null || cVar.d().intValue() != 94)) || this.q || !this.n.f61381a) {
            return;
        }
        Boolean bool = (Boolean) this.w.getValue();
        boolean zE = Intrinsics.e(bool, Boolean.TRUE);
        in.swiggy.android.croutonFramework.a aVar = this.f48868m;
        if (zE) {
            in.swiggy.android.overlays.groupOrderCrouton.ui.b bVarA = a();
            in.swiggy.android.overlays.groupOrderCrouton.ui.a aVar2 = (in.swiggy.android.overlays.groupOrderCrouton.ui.a) a().c().getValue();
            if (aVar2 == null) {
                iVarA = null;
            } else {
                iVarA = aVar.a(new p(aVar2.d(), aVar2.c(), aVar2.b(), Integer.valueOf(in.swiggy.android.grouporder.c.group_order_placed_success), Integer.valueOf(com.bumptech.glide.d.Q()), aVar2.a(), bVarA.e(), v.f80159c));
            }
        } else if (Intrinsics.e(bool, Boolean.FALSE)) {
            String str = this.y;
            if (str == null || StringsKt.T(str)) {
                eVar = null;
            } else {
                String str2 = this.y;
                if (str2 == null) {
                    str2 = "";
                }
                eVar = new in.swiggy.android.dls.imageloading.e(str2, j.b(this.f48866k, false, null, null, false, false, 511), i.c(this.f48867l, 0, false, null, false, 31));
            }
            String str3 = (String) a().f().getValue();
            String str4 = str3 == null ? "" : str3;
            String str5 = (String) a().g().getValue();
            String str6 = str5 == null ? "" : str5;
            String str7 = (String) a().d().getValue();
            String str8 = str7 == null ? "" : str7;
            Function0 function0E = a().e();
            Function0 function0B = a().b();
            String str9 = (String) a().a().getValue();
            iVarA = aVar.a(new o(str4, str6, str8, eVar, Integer.valueOf(com.bumptech.glide.d.Q()), function0E, function0B, str9 == null ? "" : str9));
        } else {
            if (bool != null) {
                androidx.work.impl.model.p.j();
                return;
            }
            iVarA = null;
        }
        q0 q0Var = this.B;
        if (iVarA != null) {
            this.z.f(iVarA);
            q0Var.getClass();
            q0Var.l(null, in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a);
        } else {
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar3 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var.getClass();
            q0Var.l(null, aVar3);
        }
    }
}
