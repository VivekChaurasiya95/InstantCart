package in.swiggy.android.listingkit.utils;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55461a;
    public final Dimension b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dimension f55462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Padding f55463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f55464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f55466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f55467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f55469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55470k;

    /* JADX WARN: Multi-variable type inference failed */
    public c(in.swiggy.android.commons.utils.contextservice.c cVar, Dimension dimension, Dimension dimension2, Padding padding, float f2, boolean z, Integer num) {
        cVar.getClass();
        padding.getClass();
        this.f55461a = cVar;
        this.b = dimension;
        this.f55462c = dimension2;
        this.f55463d = padding;
        this.f55464e = f2;
        this.f55465f = z;
        this.f55466g = num;
        if (num != null && num.intValue() <= 0) {
            com.google.gson.internal.c.t("Maximum device width must be greater than zero.");
            throw null;
        }
        final Object[] objArr = 0 == true ? 1 : 0;
        this.f55467h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.utils.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = objArr;
                c cVar2 = this.b;
                switch (i2) {
                    case 0:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f55461a).b.d();
                        Integer num2 = cVar2.f55466g;
                        if (num2 != null) {
                            iD = Math.min(iD, num2.intValue());
                        }
                        return Integer.valueOf(iD);
                    case 1:
                        if (!cVar2.f55468i) {
                            cVar2.c();
                        }
                        Dimension dimension3 = cVar2.b;
                        return Integer.valueOf(dimension3 != null ? cVar2.a(dimension3) : -1);
                    default:
                        if (cVar2.f55468i) {
                            cVar2.d();
                        }
                        Dimension dimension4 = cVar2.f55462c;
                        return Integer.valueOf(dimension4 != null ? cVar2.a(dimension4) : -1);
                }
            }
        });
        final int i2 = 1;
        this.f55468i = ((dimension != null ? dimension.getType() : null) == DimensionType.TYPE_RELATIVE && dimension.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT) ? false : true;
        this.f55469j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.utils.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar2 = this.b;
                switch (i3) {
                    case 0:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f55461a).b.d();
                        Integer num2 = cVar2.f55466g;
                        if (num2 != null) {
                            iD = Math.min(iD, num2.intValue());
                        }
                        return Integer.valueOf(iD);
                    case 1:
                        if (!cVar2.f55468i) {
                            cVar2.c();
                        }
                        Dimension dimension3 = cVar2.b;
                        return Integer.valueOf(dimension3 != null ? cVar2.a(dimension3) : -1);
                    default:
                        if (cVar2.f55468i) {
                            cVar2.d();
                        }
                        Dimension dimension4 = cVar2.f55462c;
                        return Integer.valueOf(dimension4 != null ? cVar2.a(dimension4) : -1);
                }
            }
        });
        final int i3 = 2;
        this.f55470k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.listingkit.utils.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2.f55461a).b.d();
                        Integer num2 = cVar2.f55466g;
                        if (num2 != null) {
                            iD = Math.min(iD, num2.intValue());
                        }
                        return Integer.valueOf(iD);
                    case 1:
                        if (!cVar2.f55468i) {
                            cVar2.c();
                        }
                        Dimension dimension3 = cVar2.b;
                        return Integer.valueOf(dimension3 != null ? cVar2.a(dimension3) : -1);
                    default:
                        if (cVar2.f55468i) {
                            cVar2.d();
                        }
                        Dimension dimension4 = cVar2.f55462c;
                        return Integer.valueOf(dimension4 != null ? cVar2.a(dimension4) : -1);
                }
            }
        });
    }

    public final int a(Dimension dimension) {
        int i2 = b.f55460a[dimension.getType().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return 0;
            }
            return b(dimension.getValue());
        }
        DimensionReference reference = dimension.getReference();
        float value = dimension.getValue();
        int i3 = b.b[reference.ordinal()];
        Lazy lazy = this.f55467h;
        if (i3 == 1) {
            return (int) (((Number) lazy.getF87262a()).intValue() * value);
        }
        if (i3 == 2) {
            return (int) (((in.swiggy.android.commons.utils.contextservice.b) this.f55461a).b.c() * value);
        }
        if (i3 == 3) {
            return (int) (d() * value);
        }
        if (i3 == 4) {
            return (int) (c() * value);
        }
        if (i3 != 5) {
            return 0;
        }
        boolean z = this.f55465f;
        Padding padding = this.f55463d;
        if (!z) {
            return (int) (((((Number) lazy.getF87262a()).intValue() - b(padding.getLeft())) - b(padding.getRight())) * value);
        }
        return (int) ((((((Number) lazy.getF87262a()).intValue() - b(padding.getLeft())) - b(padding.getRight())) - (b(this.f55464e) * ((int) (1.0f / value)))) * value);
    }

    public final int b(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) this.f55461a).f31949a);
    }

    public final int c() {
        return ((Number) this.f55470k.getF87262a()).intValue();
    }

    public final int d() {
        return ((Number) this.f55469j.getF87262a()).intValue();
    }

    public /* synthetic */ c(in.swiggy.android.commons.utils.contextservice.c cVar, Dimension dimension, Dimension dimension2, Padding padding, float f2, boolean z, int i2) {
        this(cVar, dimension, dimension2, padding, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 32) != 0 ? false : z, (Integer) null);
    }
}
