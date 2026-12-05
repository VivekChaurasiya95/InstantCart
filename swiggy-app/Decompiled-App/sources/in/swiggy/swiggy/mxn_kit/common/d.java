package in.swiggy.swiggy.mxn_kit.common;

import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridLayout f85374a;
    public final Dimension b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dimension f85375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f85377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f85378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f85379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f85380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f85381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f85382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f85383k;

    /* JADX WARN: Multi-variable type inference failed */
    public d(GridLayout gridLayout, Dimension dimension, Dimension dimension2, int i2, float f2) {
        gridLayout.getClass();
        dimension.getClass();
        dimension2.getClass();
        this.f85374a = gridLayout;
        this.b = dimension;
        this.f85375c = dimension2;
        this.f85376d = i2;
        this.f85377e = f2;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.f85379g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggy.mxn_kit.common.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iB;
                int i3 = objArr;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        iB = dVar.b(dVar.f85374a.getItemSpacing());
                        break;
                    case 1:
                        iB = dVar.b(dVar.f85374a.getLineSpacing());
                        break;
                    case 2:
                        if (!dVar.f85381i) {
                            dVar.d();
                        }
                        iB = dVar.a(dVar.b);
                        break;
                    default:
                        if (dVar.f85381i) {
                            dVar.e();
                        }
                        iB = dVar.a(dVar.f85375c);
                        break;
                }
                return Integer.valueOf(iB);
            }
        });
        final int i3 = 1;
        this.f85380h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggy.mxn_kit.common.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iB;
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        iB = dVar.b(dVar.f85374a.getItemSpacing());
                        break;
                    case 1:
                        iB = dVar.b(dVar.f85374a.getLineSpacing());
                        break;
                    case 2:
                        if (!dVar.f85381i) {
                            dVar.d();
                        }
                        iB = dVar.a(dVar.b);
                        break;
                    default:
                        if (dVar.f85381i) {
                            dVar.e();
                        }
                        iB = dVar.a(dVar.f85375c);
                        break;
                }
                return Integer.valueOf(iB);
            }
        });
        this.f85381i = (dimension.getType() == DimensionType.TYPE_RELATIVE && dimension.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT) ? false : true;
        final int i4 = 2;
        this.f85382j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggy.mxn_kit.common.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iB;
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        iB = dVar.b(dVar.f85374a.getItemSpacing());
                        break;
                    case 1:
                        iB = dVar.b(dVar.f85374a.getLineSpacing());
                        break;
                    case 2:
                        if (!dVar.f85381i) {
                            dVar.d();
                        }
                        iB = dVar.a(dVar.b);
                        break;
                    default:
                        if (dVar.f85381i) {
                            dVar.e();
                        }
                        iB = dVar.a(dVar.f85375c);
                        break;
                }
                return Integer.valueOf(iB);
            }
        });
        final int i5 = 3;
        this.f85383k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.swiggy.mxn_kit.common.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iB;
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        iB = dVar.b(dVar.f85374a.getItemSpacing());
                        break;
                    case 1:
                        iB = dVar.b(dVar.f85374a.getLineSpacing());
                        break;
                    case 2:
                        if (!dVar.f85381i) {
                            dVar.d();
                        }
                        iB = dVar.a(dVar.b);
                        break;
                    default:
                        if (dVar.f85381i) {
                            dVar.e();
                        }
                        iB = dVar.a(dVar.f85375c);
                        break;
                }
                return Integer.valueOf(iB);
            }
        });
    }

    public final int a(Dimension dimension) {
        int iD;
        float f2;
        int iB;
        int i2 = c.f85373a[dimension.getType().ordinal()];
        int i3 = this.f85376d;
        int i4 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                return 0;
            }
            return b(dimension.getValue()) - i3;
        }
        DimensionReference reference = dimension.getReference();
        float value = dimension.getValue();
        int i5 = c.b[reference.ordinal()];
        if (i5 == 1) {
            iD = ((in.swiggy.android.commons.utils.contextservice.b) c()).b.d();
        } else if (i5 == 2) {
            iD = ((in.swiggy.android.commons.utils.contextservice.b) c()).b.c();
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    iD = d();
                } else if (i5 == 5) {
                    int i6 = (int) (1.0f / value);
                    int iD2 = ((in.swiggy.android.commons.utils.contextservice.b) c()).b.d();
                    GridLayout gridLayout = this.f85374a;
                    int iB2 = ((iD2 - b(gridLayout.getWidgetPadding().getLeft())) - b(gridLayout.getContainerStyle().getContainerPadding().getLeft())) - b(this.f85377e);
                    int columns = gridLayout.getColumns();
                    Lazy lazy = this.f85379g;
                    if (i6 < columns) {
                        iB = ((Number) lazy.getF87262a()).intValue() * i6;
                    } else {
                        if (i6 == gridLayout.getColumns()) {
                            iB = b(gridLayout.getContainerStyle().getContainerPadding().getRight()) + b(gridLayout.getWidgetPadding().getRight()) + ((i6 - 1) * ((Number) lazy.getF87262a()).intValue());
                        }
                        f2 = iB2;
                        i4 = (int) (f2 * value);
                    }
                    iB2 -= iB;
                    f2 = iB2;
                    i4 = (int) (f2 * value);
                }
                return i4 - ((int) (dimension.getValue() * i3));
            }
            iD = e();
        }
        f2 = iD;
        i4 = (int) (f2 * value);
        return i4 - ((int) (dimension.getValue() * i3));
    }

    public final int b(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) c()).f31949a);
    }

    public final in.swiggy.android.commons.utils.contextservice.c c() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f85378f;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final int d() {
        return ((Number) this.f85383k.getF87262a()).intValue();
    }

    public final int e() {
        return ((Number) this.f85382j.getF87262a()).intValue();
    }

    public final void f(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f85378f = cVar;
    }

    public /* synthetic */ d(GridLayout gridLayout, Dimension dimension, Dimension dimension2, float f2, int i2) {
        this(gridLayout, dimension, dimension2, 0, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2);
    }
}
