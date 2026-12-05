package in.swiggy.android.widget.quick.item.compose.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.android.widget.quick.item.compose.kit.j;
import in.swiggy.android.widget.quick.item.compose.kit.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f76518a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f76519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f76520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f76521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f76522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f76523g;

    public h(IFeatureFlags iFeatureFlags, b2 b2Var) {
        iFeatureFlags.getClass();
        b2Var.getClass();
        this.f76518a = iFeatureFlags;
        this.b = b2Var;
        this.f76519c = LazyKt.lazy(new QuickItemEmptyStateComposeViewModel$config$2(0, this, h.class, "resolveConfig", "resolveConfig()Lin/swiggy/android/widget/quick/item/compose/factory/QuickItemEmptyStateComposeViewModel$QuickItemEmptyStateConfig;", 0));
        final int i2 = 0;
        this.f76520d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.quick.item.compose.factory.e
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                final h hVar = this.b;
                switch (i3) {
                    case 0:
                        Lazy lazy = hVar.f76519c;
                        return kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new k(new j(((g) lazy.getF87262a()).getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String(), ((g) lazy.getF87262a()).getSubtitle(), ((g) lazy.getF87262a()).getCtaText(), ((g) lazy.getF87262a()).getImageId(), com.bumptech.glide.d.Q()))));
                    default:
                        return new h0((p0) hVar.f76520d.getF87262a(), new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.factory.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                                bVar.getClass();
                                if (bVar.equals(in.swiggy.android.widget.quick.item.compose.kit.f.f76537a)) {
                                    h hVar2 = hVar;
                                    b2 b2Var2 = hVar2.b;
                                    b2Var2.f69854a.a(new n1(((g) hVar2.f76519c.getF87262a()).getCtaDeeplink()));
                                }
                                return Unit.f87273a;
                            }
                        }, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
                }
            }
        });
        final int i3 = 1;
        this.f76521e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.quick.item.compose.factory.e
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                final h hVar = this.b;
                switch (i4) {
                    case 0:
                        Lazy lazy = hVar.f76519c;
                        return kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new k(new j(((g) lazy.getF87262a()).getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String(), ((g) lazy.getF87262a()).getSubtitle(), ((g) lazy.getF87262a()).getCtaText(), ((g) lazy.getF87262a()).getImageId(), com.bumptech.glide.d.Q()))));
                    default:
                        return new h0((p0) hVar.f76520d.getF87262a(), new Function1() { // from class: in.swiggy.android.widget.quick.item.compose.factory.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                                bVar.getClass();
                                if (bVar.equals(in.swiggy.android.widget.quick.item.compose.kit.f.f76537a)) {
                                    h hVar2 = hVar;
                                    b2 b2Var2 = hVar2.b;
                                    b2Var2.f69854a.a(new n1(((g) hVar2.f76519c.getF87262a()).getCtaDeeplink()));
                                }
                                return Unit.f87273a;
                            }
                        }, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
                }
            }
        });
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f76522f = q0VarA;
        this.f76523g = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static g a(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            g gVar = (g) in.swiggy.android.tejas.commons.utils.a.a().a(str, g.class);
            if (gVar != null) {
                boolean zF = gVar.f();
                failure = gVar;
                if (!zF) {
                    failure = null;
                }
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (g) (failure instanceof Result.Failure ? null : failure);
    }
}
