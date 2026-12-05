package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class fe {
    public final IFeatureFlags A;
    public final in.swiggy.android.mvvm.services.k B;
    public final in.swiggy.android.commonsui.utils.dls.j C;
    public final in.swiggy.android.dagger.g9 D;
    public final in.swiggy.android.repositories.interfaces.a E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f34928a;
    public final in.swiggy.android.widget.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.inject.a f34929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f34930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a2 f34931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dagger.g8 f34932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dagger.h8 f34933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dagger.u7 f34934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dagger.y7 f34935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dagger.x8 f34936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dagger.w8 f34937k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dagger.d8 f34938l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dagger.v8 f34939m;
    public final in.swiggy.android.dagger.x7 n;
    public final in.swiggy.android.dagger.a8 o;
    public final in.swiggy.android.dagger.w7 p;
    public final in.swiggy.android.dagger.c8 q;
    public final in.swiggy.android.dagger.r7 r;
    public final in.swiggy.android.widget.dish.compose.kit.t s;
    public final in.swiggy.android.dagger.s7 t;
    public final in.swiggy.android.dagger.f8 u;
    public final in.swiggy.android.dagger.p6 v;
    public final in.swiggy.android.dagger.q8 w;
    public final in.swiggy.android.dagger.z6 x;
    public final in.swiggy.android.dagger.i8 y;
    public final SharedPreferences z;

    public fe(MenuRoute menuRoute, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.dagger.o0 o0Var, in.swiggy.android.listingkit.interfaces.k kVar, a2 a2Var, in.swiggy.android.dagger.g8 g8Var, in.swiggy.android.dagger.h8 h8Var, in.swiggy.android.dagger.u7 u7Var, in.swiggy.android.dagger.y7 y7Var, in.swiggy.android.dagger.x8 x8Var, in.swiggy.android.dagger.w8 w8Var, in.swiggy.android.dagger.d8 d8Var, in.swiggy.android.dagger.v8 v8Var, in.swiggy.android.dagger.x7 x7Var, in.swiggy.android.dagger.a8 a8Var, in.swiggy.android.dagger.w7 w7Var, in.swiggy.android.dagger.c8 c8Var, in.swiggy.android.dagger.r7 r7Var, in.swiggy.android.widget.dish.compose.kit.t tVar, in.swiggy.android.dagger.s7 s7Var, in.swiggy.android.dagger.f8 f8Var, in.swiggy.android.dagger.p6 p6Var, in.swiggy.android.dagger.q8 q8Var, in.swiggy.android.dagger.z6 z6Var, in.swiggy.android.dagger.i8 i8Var, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.dagger.g9 g9Var, in.swiggy.android.repositories.interfaces.a aVar2) {
        menuRoute.getClass();
        o0Var.getClass();
        kVar.getClass();
        a2Var.getClass();
        g8Var.getClass();
        h8Var.getClass();
        u7Var.getClass();
        y7Var.getClass();
        x8Var.getClass();
        w8Var.getClass();
        d8Var.getClass();
        v8Var.getClass();
        x7Var.getClass();
        a8Var.getClass();
        w7Var.getClass();
        c8Var.getClass();
        r7Var.getClass();
        tVar.getClass();
        s7Var.getClass();
        f8Var.getClass();
        p6Var.getClass();
        q8Var.getClass();
        z6Var.getClass();
        i8Var.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        jVar.getClass();
        g9Var.getClass();
        aVar2.getClass();
        this.f34928a = menuRoute;
        this.b = aVar;
        this.f34929c = o0Var;
        this.f34930d = kVar;
        this.f34931e = a2Var;
        this.f34932f = g8Var;
        this.f34933g = h8Var;
        this.f34934h = u7Var;
        this.f34935i = y7Var;
        this.f34936j = x8Var;
        this.f34937k = w8Var;
        this.f34938l = d8Var;
        this.f34939m = v8Var;
        this.n = x7Var;
        this.o = a8Var;
        this.p = w7Var;
        this.q = c8Var;
        this.r = r7Var;
        this.s = tVar;
        this.t = s7Var;
        this.u = f8Var;
        this.v = p6Var;
        this.w = q8Var;
        this.x = z6Var;
        this.y = i8Var;
        this.z = sharedPreferences;
        this.A = iFeatureFlags;
        this.B = kVar2;
        this.C = jVar;
        this.D = g9Var;
        this.E = aVar2;
    }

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
    public final void a(MenuRoute menuRoute, androidx.compose.runtime.m mVar, int i2) {
        Object menuNavEntry$Content$7$1;
        pb pbVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1006660089);
        int i3 = i2 | (i0Var.i(menuRoute) ? 4 : 2) | (i0Var.i(this) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("MenuNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = this.f34929c;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new ge(aVar);
                i0Var.t0(objU);
            }
            pb pbVar2 = (pb) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(pb.class);
            boolean zG2 = i0Var.g(this.z) | i0Var.g(this.A) | i0Var.g(this.B) | i0Var.g(this.C) | i0Var.g(this.D);
            in.swiggy.android.repositories.interfaces.a aVar2 = this.E;
            boolean zG3 = zG2 | i0Var.g(aVar2);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = new ig(this.z, this.A, this.B, this.C, this.D, ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).Q().booleanValue(), new MenuNavEntry$Content$menuTooltipCoordinator$1$1(1, pbVar2, pb.class, "onCartFtueVisibilityChanged", "onCartFtueVisibilityChanged(Z)V", 0));
                i0Var.t0(objU2);
            }
            ig igVar = (ig) objU2;
            in.swiggy.android.widget.compose.kit.b2 b2Var = pbVar2.f35371c;
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(in.swiggy.android.compose.navigation.f.f33843a);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU3;
            androidx.activity.result.contract.k kVar = new androidx.activity.result.contract.k(i4);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new t6(9, h1Var);
                i0Var.t0(objU4);
            }
            androidx.activity.compose.r rVarA = com.google.common.util.concurrent.c.A(kVar, (Function1) objU4, i0Var, 48);
            boolean zG4 = i0Var.g(rVarA);
            Object objU5 = i0Var.U();
            if (zG4 || objU5 == w0Var) {
                objU5 = new xd(h1Var, rVarA);
                i0Var.t0(objU5);
            }
            xd xdVar = (xd) objU5;
            boolean zG5 = i0Var.g(this.f34931e);
            Object objU6 = i0Var.U();
            if (zG5 || objU6 == w0Var) {
                final int i5 = 0;
                objU6 = new Function1(this) { // from class: in.swiggy.android.compose.screen.host.yd
                    public final /* synthetic */ fe b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = i5;
                        fe feVar = this.b;
                        switch (i6) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                feVar.f34931e.f34619a.a(new y1(!zBooleanValue, false));
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.runtime.d0) obj).getClass();
                                feVar.f34931e.f34619a.a(new x1(feVar.f34928a.X));
                                return new j(2);
                        }
                    }
                };
                i0Var.t0(objU6);
            }
            Function1 function1 = (Function1) objU6;
            MenuRoute menuRoute2 = this.f34928a;
            boolean zG6 = i0Var.g(menuRoute2);
            Object objU7 = i0Var.U();
            if (zG6 || objU7 == w0Var) {
                menuRoute2.getClass();
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("compose_show_chrome", Boolean.valueOf(menuRoute2.X));
                String str = menuRoute2.Y;
                if (str != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        mapBuilder.put("deep_link", str);
                    }
                }
                MapBuilder mapBuilderB = mapBuilder.b();
                MapBuilder mapBuilder2 = new MapBuilder();
                String strD = s0.D(menuRoute2);
                if (strD != null) {
                    mapBuilder2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, strD);
                }
                String str2 = menuRoute2.f34497c;
                if (str2 != null) {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        mapBuilder2.put("brand_id", str2);
                    }
                }
                String str3 = menuRoute2.f34498d;
                if (str3 != null) {
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        mapBuilder2.put("slug", str3);
                    }
                }
                String str4 = menuRoute2.q;
                if (str4 != null) {
                    if (StringsKt.T(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        mapBuilder2.put("collection_id", str4);
                    }
                }
                mapBuilder2.put("is_sld", Boolean.valueOf(menuRoute2.f34499e));
                nd ndVar = new nd(mapBuilderB, mapBuilder2.b());
                i0Var.t0(ndVar);
                objU7 = ndVar;
            }
            nd ndVar2 = (nd) objU7;
            String str5 = menuRoute.c1;
            boolean zI = ((((i3 & 14) ^ 6) > 4 && i0Var.i(menuRoute)) || (i3 & 6) == 4) | i0Var.i(pbVar2);
            Object objU8 = i0Var.U();
            if (zI || objU8 == w0Var) {
                objU8 = new MenuNavEntry$Content$1$1(pbVar2, menuRoute, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.i(pbVar2, str5, (Function2) objU8, i0Var);
            boolean zI2 = i0Var.i(igVar) | i0Var.i(view);
            Object objU9 = i0Var.U();
            if (zI2 || objU9 == w0Var) {
                objU9 = new t7(13, igVar, view);
                i0Var.t0(objU9);
            }
            androidx.compose.runtime.j.d(view, igVar, (Function1) objU9, i0Var);
            boolean zI3 = i0Var.i(pbVar2) | i0Var.i(igVar);
            Object objU10 = i0Var.U();
            if (zI3 || objU10 == w0Var) {
                objU10 = new MenuNavEntry$Content$3$1(pbVar2, igVar, null);
                i0Var.t0(objU10);
            }
            androidx.compose.runtime.j.i(pbVar2, igVar, (Function2) objU10, i0Var);
            boolean zI4 = i0Var.i(pbVar2) | i0Var.i(igVar);
            Object objU11 = i0Var.U();
            if (zI4 || objU11 == w0Var) {
                objU11 = new MenuNavEntry$Content$4$1(pbVar2, igVar, null);
                i0Var.t0(objU11);
            }
            androidx.compose.runtime.j.i(pbVar2, igVar, (Function2) objU11, i0Var);
            Boolean boolValueOf = Boolean.valueOf(menuRoute2.X);
            boolean zI5 = i0Var.i(this);
            Object objU12 = i0Var.U();
            if (zI5 || objU12 == w0Var) {
                final int i6 = 1;
                objU12 = new Function1(this) { // from class: in.swiggy.android.compose.screen.host.yd
                    public final /* synthetic */ fe b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i7 = i6;
                        fe feVar = this.b;
                        switch (i7) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                feVar.f34931e.f34619a.a(new y1(!zBooleanValue, false));
                                return Unit.f87273a;
                            default:
                                ((androidx.compose.runtime.d0) obj).getClass();
                                feVar.f34931e.f34619a.a(new x1(feVar.f34928a.X));
                                return new j(2);
                        }
                    }
                };
                i0Var.t0(objU12);
            }
            androidx.compose.runtime.j.e(boolValueOf, (Function1) objU12, i0Var);
            boolean zI6 = i0Var.i(pbVar2) | i0Var.i(lifecycleOwner);
            Object objU13 = i0Var.U();
            if (zI6 || objU13 == w0Var) {
                objU13 = new t7(14, lifecycleOwner, pbVar2);
                i0Var.t0(objU13);
            }
            androidx.compose.runtime.j.d(lifecycleOwner, pbVar2, (Function1) objU13, i0Var);
            boolean zI7 = i0Var.i(b2Var) | i0Var.i(this) | i0Var.i(pbVar2) | i0Var.i(eVar);
            Object objU14 = i0Var.U();
            if (zI7 || objU14 == w0Var) {
                pbVar = pbVar2;
                menuNavEntry$Content$7$1 = new MenuNavEntry$Content$7$1(b2Var, this, pbVar, eVar, null);
                i0Var.t0(menuNavEntry$Content$7$1);
            } else {
                menuNavEntry$Content$7$1 = objU14;
                pbVar = pbVar2;
            }
            androidx.compose.runtime.j.i(b2Var, pbVar, (Function2) menuNavEntry$Content$7$1, i0Var);
            boolean zI8 = i0Var.i(pbVar) | i0Var.i(this);
            Object objU15 = i0Var.U();
            if (zI8 || objU15 == w0Var) {
                objU15 = new MenuNavEntry$Content$8$1(pbVar, this, null);
                i0Var.t0(objU15);
            }
            androidx.compose.runtime.j.g(i0Var, pbVar, (Function2) objU15);
            boolean zI9 = i0Var.i(pbVar) | i0Var.i(this);
            Object objU16 = i0Var.U();
            if (zI9 || objU16 == w0Var) {
                objU16 = new MenuNavEntry$Content$9$1(pbVar, this, null);
                i0Var.t0(objU16);
            }
            androidx.compose.runtime.j.i(pbVar, this.f34932f, (Function2) objU16, i0Var);
            boolean zI10 = i0Var.i(pbVar) | i0Var.i(this) | i0Var.i(xdVar);
            Object objU17 = i0Var.U();
            if (zI10 || objU17 == w0Var) {
                objU17 = new MenuNavEntry$Content$10$1(pbVar, this, xdVar, null);
                i0Var.t0(objU17);
            }
            androidx.compose.runtime.j.h(pbVar, this.f34933g, xdVar, (Function2) objU17, i0Var);
            boolean zI11 = i0Var.i(pbVar) | i0Var.i(this);
            Object objU18 = i0Var.U();
            if (zI11 || objU18 == w0Var) {
                objU18 = new MenuNavEntry$Content$11$1(pbVar, this, null);
                i0Var.t0(objU18);
            }
            androidx.compose.runtime.j.i(pbVar, this.f34934h, (Function2) objU18, i0Var);
            boolean zI12 = i0Var.i(pbVar) | i0Var.i(this);
            Object objU19 = i0Var.U();
            if (zI12 || objU19 == w0Var) {
                objU19 = new MenuNavEntry$Content$12$1(pbVar, this, null);
                i0Var.t0(objU19);
            }
            androidx.compose.runtime.j.i(pbVar, this.f34935i, (Function2) objU19, i0Var);
            boolean zI13 = i0Var.i(pbVar);
            Object objU20 = i0Var.U();
            if (zI13 || objU20 == w0Var) {
                objU20 = new la(pbVar, 16);
                i0Var.t0(objU20);
            }
            coil3.svg.internal.a.a(false, (Function0) objU20, i0Var, 0, 1);
            in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(121235760, new zd(pbVar, this, ndVar2, function1, igVar), i0Var), i0Var, 48, 1);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(this, menuRoute, i2, 7);
        }
    }
}
