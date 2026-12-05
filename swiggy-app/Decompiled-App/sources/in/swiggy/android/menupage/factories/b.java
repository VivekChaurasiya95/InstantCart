package in.swiggy.android.menupage.factories;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.d0;
import in.swiggy.android.dish.dishviewmodels.v;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.viewmodelfactoryutils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f56235a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.menupage.factories.providers.a f56237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f56238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f56239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f56240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f56241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f56242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f56243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f56244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.b f56245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.b f56246m;
    public final dagger.b n;
    public final dagger.b o;
    public final ICartServiceProvider p;
    public final Lazy q;
    public final Lazy r;

    public b(in.swiggy.android.listingkit.interfaces.e eVar, h1 h1Var, String str, in.swiggy.android.menupage.factories.providers.a aVar, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, dagger.b bVar8, dagger.b bVar9, ICartServiceProvider iCartServiceProvider) {
        eVar.getClass();
        h1Var.getClass();
        str.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        iCartServiceProvider.getClass();
        this.f56235a = eVar;
        this.b = h1Var;
        this.f56236c = str;
        this.f56237d = aVar;
        this.f56238e = aVar2;
        this.f56239f = bVar;
        this.f56240g = iFeatureFlags;
        this.f56241h = bVar2;
        this.f56242i = bVar3;
        this.f56243j = bVar4;
        this.f56244k = bVar5;
        this.f56245l = bVar6;
        this.f56246m = bVar7;
        this.n = bVar8;
        this.o = bVar9;
        this.p = iCartServiceProvider;
        final int i2 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.factories.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar10 = this.b;
                switch (i3) {
                    case 0:
                        d0 d0Var = new d0((v) bVar10.r.getF87262a());
                        bVar10.n.injectMembers(d0Var);
                        return d0Var;
                    default:
                        v vVar = new v(bVar10.p);
                        bVar10.o.injectMembers(vVar);
                        return vVar;
                }
            }
        });
        final int i3 = 1;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.factories.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar10 = this.b;
                switch (i4) {
                    case 0:
                        d0 d0Var = new d0((v) bVar10.r.getF87262a());
                        bVar10.n.injectMembers(d0Var);
                        return d0Var;
                    default:
                        v vVar = new v(bVar10.p);
                        bVar10.o.injectMembers(vVar);
                        return vVar;
                }
            }
        });
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.menu.carousel.model.c.class), q.a(in.swiggy.android.tejas.feature.menu.reorder.model.b.class)});
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r40v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */

    public final String d(List list, in.swiggy.android.tejas.feature.menu.header.model.d dVar, int i2, boolean z, AnalyticsData analyticsData) {
        in.swiggy.android.menu.category.h hVar;
        if (!(list instanceof ArrayList) || dVar == null) {
            hVar = null;
        } else {
            hVar = new in.swiggy.android.menu.category.h(in.swiggy.android.tejas.feature.menu.header.model.c.a(dVar.a(), null, i2, null, 1019), null, false, z, analyticsData, null, null, 398);
            this.f56241h.injectMembers(hVar);
            ((ArrayList) list).add(hVar);
        }
        if (hVar != null) {
            return hVar.u;
        }
        return null;
    }
}
