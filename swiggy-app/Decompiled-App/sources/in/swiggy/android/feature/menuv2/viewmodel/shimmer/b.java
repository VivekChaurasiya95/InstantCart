package in.swiggy.android.feature.menuv2.viewmodel.shimmer;

import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a f49610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f49612f = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(this));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f49613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f49614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f49615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f49616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f49617k;

    public b(in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a aVar, int i2) {
        this.f49610d = aVar;
        this.f49611e = i2;
        final int i3 = 0;
        this.f49613g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.menuv2.viewmodel.shimmer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.IMAGE);
                    case 1:
                        if (!((Boolean) bVar.f49613g.getF87262a()).booleanValue()) {
                            return "";
                        }
                        String strC = bVar.f49610d.c();
                        int i5 = bVar.f49611e;
                        return g.m(i5, i5, 480, null, strC, false, true, false, false);
                    case 2:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.LOTTIE);
                    case 3:
                        return ((Boolean) bVar.f49615i.getF87262a()).booleanValue() ? bVar.f49610d.c() : "";
                    default:
                        return bVar.f49610d.b();
                }
            }
        });
        final int i4 = 1;
        this.f49614h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.menuv2.viewmodel.shimmer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.IMAGE);
                    case 1:
                        if (!((Boolean) bVar.f49613g.getF87262a()).booleanValue()) {
                            return "";
                        }
                        String strC = bVar.f49610d.c();
                        int i6 = bVar.f49611e;
                        return g.m(i6, i6, 480, null, strC, false, true, false, false);
                    case 2:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.LOTTIE);
                    case 3:
                        return ((Boolean) bVar.f49615i.getF87262a()).booleanValue() ? bVar.f49610d.c() : "";
                    default:
                        return bVar.f49610d.b();
                }
            }
        });
        final int i5 = 2;
        this.f49615i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.menuv2.viewmodel.shimmer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.IMAGE);
                    case 1:
                        if (!((Boolean) bVar.f49613g.getF87262a()).booleanValue()) {
                            return "";
                        }
                        String strC = bVar.f49610d.c();
                        int i7 = bVar.f49611e;
                        return g.m(i7, i7, 480, null, strC, false, true, false, false);
                    case 2:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.LOTTIE);
                    case 3:
                        return ((Boolean) bVar.f49615i.getF87262a()).booleanValue() ? bVar.f49610d.c() : "";
                    default:
                        return bVar.f49610d.b();
                }
            }
        });
        final int i6 = 3;
        this.f49616j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.menuv2.viewmodel.shimmer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.IMAGE);
                    case 1:
                        if (!((Boolean) bVar.f49613g.getF87262a()).booleanValue()) {
                            return "";
                        }
                        String strC = bVar.f49610d.c();
                        int i8 = bVar.f49611e;
                        return g.m(i8, i8, 480, null, strC, false, true, false, false);
                    case 2:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.LOTTIE);
                    case 3:
                        return ((Boolean) bVar.f49615i.getF87262a()).booleanValue() ? bVar.f49610d.c() : "";
                    default:
                        return bVar.f49610d.b();
                }
            }
        });
        final int i7 = 4;
        this.f49617k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.menuv2.viewmodel.shimmer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                b bVar = this.b;
                switch (i8) {
                    case 0:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.IMAGE);
                    case 1:
                        if (!((Boolean) bVar.f49613g.getF87262a()).booleanValue()) {
                            return "";
                        }
                        String strC = bVar.f49610d.c();
                        int i9 = bVar.f49611e;
                        return g.m(i9, i9, 480, null, strC, false, true, false, false);
                    case 2:
                        return Boolean.valueOf(bVar.f49610d.d() == CreativeType.LOTTIE);
                    case 3:
                        return ((Boolean) bVar.f49615i.getF87262a()).booleanValue() ? bVar.f49610d.c() : "";
                    default:
                        return bVar.f49610d.b();
                }
            }
        });
    }
}
