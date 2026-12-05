package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import androidx.databinding.ObservableBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.datamodel.f f48449a;
    public in.swiggy.android.commonsui.utils.dls.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f48450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f48451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f48452e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f48454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f48455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f48456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f48457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f48458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f48459l;

    public f(in.swiggy.android.feature.dbbpopup.datamodel.f fVar) {
        this.f48449a = fVar;
        final int i2 = 0;
        this.f48454g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dbbpopup.view.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar2 = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar2.f48451d;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        Lazy lazy = fVar2.f48454g;
                        in.swiggy.android.commonsui.utils.dls.j jVar = fVar2.b;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(((Number) lazy.getF87262a()).intValue()), Integer.valueOf((int) (((double) ((Number) lazy.getF87262a()).intValue()) * 0.1d)), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = fVar2.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, Integer.valueOf(fVar2.f48455h), Integer.valueOf(fVar2.f48456i), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = fVar2.f48450c;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        in.swiggy.android.feature.dbbpopup.datamodel.h hVar = fVar.b;
        this.f48455h = hVar.f48330a;
        this.f48456i = hVar.b;
        final int i3 = 1;
        this.f48457j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dbbpopup.view.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar2.f48451d;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        Lazy lazy = fVar2.f48454g;
                        in.swiggy.android.commonsui.utils.dls.j jVar = fVar2.b;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(((Number) lazy.getF87262a()).intValue()), Integer.valueOf((int) (((double) ((Number) lazy.getF87262a()).intValue()) * 0.1d)), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = fVar2.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, Integer.valueOf(fVar2.f48455h), Integer.valueOf(fVar2.f48456i), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = fVar2.f48450c;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.f48458k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dbbpopup.view.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                f fVar2 = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar2.f48451d;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        Lazy lazy = fVar2.f48454g;
                        in.swiggy.android.commonsui.utils.dls.j jVar = fVar2.b;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(((Number) lazy.getF87262a()).intValue()), Integer.valueOf((int) (((double) ((Number) lazy.getF87262a()).intValue()) * 0.1d)), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = fVar2.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, Integer.valueOf(fVar2.f48455h), Integer.valueOf(fVar2.f48456i), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = fVar2.f48450c;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
        final int i5 = 3;
        this.f48459l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dbbpopup.view.viewmodel.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                f fVar2 = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = fVar2.f48451d;
                        if (cVar != null) {
                            return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 1:
                        Lazy lazy = fVar2.f48454g;
                        in.swiggy.android.commonsui.utils.dls.j jVar = fVar2.b;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(((Number) lazy.getF87262a()).intValue()), Integer.valueOf((int) (((double) ((Number) lazy.getF87262a()).intValue()) * 0.1d)), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = fVar2.b;
                        if (jVar2 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.b(jVar2, false, Integer.valueOf(fVar2.f48455h), Integer.valueOf(fVar2.f48456i), false, false, 505);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.i iVar = fVar2.f48450c;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                }
            }
        });
    }

    public final ObservableBoolean a() {
        return this.f48452e;
    }

    public final void b() {
        this.f48453f = true;
    }
}
