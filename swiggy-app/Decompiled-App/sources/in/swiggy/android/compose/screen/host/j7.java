package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j7 {
    public static final void a(final j1 j1Var, final androidx.compose.foundation.lazy.grid.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(916052290);
        int i3 = (i0Var.i(j1Var) ? 32 : 16) | i2 | (i0Var.g(yVar) ? 256 : 128);
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.compose.screen.host.usecase.b bVar = (in.swiggy.android.compose.screen.host.usecase.b) j1Var.a2.getF87262a();
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(bVar.f35742h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            in.swiggy.android.compose.screen.host.usecase.a aVar = (in.swiggy.android.compose.screen.host.usecase.a) y2VarCollectAsStateWithLifecycle.getValue();
            boolean z = (aVar == null || aVar.b) ? false : true;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i3 & 896) == 256) | i0Var.h(z) | i0Var.i(bVar);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var) {
                objU = new LandingCollectionScreenKt$LandingCollectionActionFloatingCta$1$1(z, bVar, yVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.h(yVar, bVar, boolValueOf, (Function2) objU, i0Var);
            in.swiggy.android.compose.screen.host.usecase.a aVar2 = (in.swiggy.android.compose.screen.host.usecase.a) y2VarCollectAsStateWithLifecycle.getValue();
            if (aVar2 != null) {
                in.swiggy.android.tejas.feature.restaurant.model.a aVar3 = aVar2.f35735a;
                in.swiggy.android.compose.screen.host.usecase.a aVar4 = (in.swiggy.android.compose.screen.host.usecase.a) y2VarCollectAsStateWithLifecycle.getValue();
                boolean z2 = aVar4 != null && aVar4.b;
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(1000, 0, null, 6);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU2);
                }
                androidx.compose.animation.f0 f0VarP = androidx.compose.animation.c0.p(w1VarI, (Function1) objU2);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU3);
                }
                androidx.compose.animation.o.d(z2, androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h), 1.0f)), f0VarP, androidx.compose.animation.c0.t((Function1) objU3), null, androidx.compose.runtime.internal.g.d(2028772378, new y6(i4, aVar3, bVar), i0Var), i0Var, 200064, 16);
                i0Var = i0Var;
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(j1Var, yVar, i2, i4) { // from class: in.swiggy.android.compose.screen.host.x6

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f35864a;
                        public final /* synthetic */ j1 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35865c;

                        {
                            this.f35864a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f35864a;
                            androidx.compose.foundation.lazy.grid.y yVar2 = this.f35865c;
                            j1 j1Var2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    j7.a(j1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                                default:
                                    j7.a(j1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(j1Var, yVar, i2, i5) { // from class: in.swiggy.android.compose.screen.host.x6

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f35864a;
                public final /* synthetic */ j1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35865c;

                {
                    this.f35864a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f35864a;
                    androidx.compose.foundation.lazy.grid.y yVar2 = this.f35865c;
                    j1 j1Var2 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            j7.a(j1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                        default:
                            j7.a(j1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void b(final Function0 function0, final boolean z, float f2, float f3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        float f4;
        int i4;
        float f5;
        int i5;
        boolean z2;
        final float f6;
        final float f7;
        androidx.compose.runtime.y1 y1VarW;
        float f8;
        float f9;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1568343280);
        int i7 = (i0Var.i(function0) ? 32 : 16) | i2 | (i0Var.h(z) ? 256 : 128);
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                f4 = f2;
                i7 |= i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i4 = i3 & 8;
            if (i4 != 0) {
                if ((i2 & 24576) == 0) {
                    f5 = f3;
                    if (i0Var.d(f5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i7 |= i5;
                }
                if ((i7 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i7 & 1, z2)) {
                    if (i8 != 0) {
                        f8 = 6.0f;
                    } else {
                        f8 = f4;
                    }
                    if (i4 != 0) {
                        f9 = 6.0f;
                    } else {
                        f9 = f5;
                    }
                    if (z) {
                        i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg;
                    } else {
                        i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg;
                    }
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.z2.m(androidx.compose.ui.n.b), androidx.compose.ui.b.f6879a), f8, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), function0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                    f6 = f8;
                    f7 = f9;
                } else {
                    i0Var.c0();
                    f6 = f4;
                    f7 = f5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            j7.b(function0, z, f6, f7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i7 |= 24576;
            f5 = f3;
            if ((i7 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i7 & 1, z2)) {
                if (i8 != 0) {
                    f8 = 6.0f;
                } else {
                    f8 = f4;
                }
                if (i4 != 0) {
                    f9 = 6.0f;
                } else {
                    f9 = f5;
                }
                if (z) {
                    i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg;
                } else {
                    i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.z2.m(androidx.compose.ui.n.b), androidx.compose.ui.b.f6879a), f8, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), function0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                f6 = f8;
                f7 = f9;
            } else {
                i0Var.c0();
                f6 = f4;
                f7 = f5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j7.b(function0, z, f6, f7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 3072;
        f4 = f2;
        i4 = i3 & 8;
        if (i4 != 0) {
            if ((i2 & 24576) == 0) {
                f5 = f3;
                if (i0Var.d(f5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i7 |= i5;
            }
            if ((i7 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i7 & 1, z2)) {
                if (i8 != 0) {
                    f8 = 6.0f;
                } else {
                    f8 = f4;
                }
                if (i4 != 0) {
                    f9 = 6.0f;
                } else {
                    f9 = f5;
                }
                if (z) {
                    i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg;
                } else {
                    i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.z2.m(androidx.compose.ui.n.b), androidx.compose.ui.b.f6879a), f8, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), function0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                f6 = f8;
                f7 = f9;
            } else {
                i0Var.c0();
                f6 = f4;
                f7 = f5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j7.b(function0, z, f6, f7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 24576;
        f5 = f3;
        if ((i7 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i7 & 1, z2)) {
            if (i8 != 0) {
                f8 = 6.0f;
            } else {
                f8 = f4;
            }
            if (i4 != 0) {
                f9 = 6.0f;
            } else {
                f9 = f5;
            }
            if (z) {
                i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg;
            } else {
                i6 = in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.z2.m(androidx.compose.ui.n.b), androidx.compose.ui.b.f6879a), f8, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), function0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            f6 = f8;
            f7 = f9;
        } else {
            i0Var.c0();
            f6 = f4;
            f7 = f5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j7.b(function0, z, f6, f7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final j1 j1Var, final androidx.compose.foundation.lazy.grid.y yVar, final float f2, final boolean z, final boolean z2, final boolean z3, final q0 q0Var, final f5 f5Var, final boolean z4, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        boolean z5;
        boolean z6;
        j1 j1Var2;
        boolean z7;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.w wVar;
        j1 j1Var3 = j1Var;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(736766851);
        int i3 = i2 | (i0Var.i(j1Var3) ? 32 : 16) | (i0Var.g(yVar) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192) | (i0Var.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.h(z3) ? 1048576 : 524288) | (i0Var.g(q0Var) ? 8388608 : 4194304) | (i0Var.g(f5Var) ? 67108864 : 33554432) | (i0Var.h(z4) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            e(j1Var3, i0Var, i3 & 126);
            a(j1Var3, yVar, i0Var, i3 & 1022);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z4) {
                i0Var.j0(1738887021);
                boolean zI = i0Var.i(j1Var3);
                Object objU = i0Var.U();
                if (zI || objU == w0Var2) {
                    w0Var = w0Var2;
                    nVar = nVar2;
                    wVar = wVar2;
                    objU = new LandingCollectionScreenKt$LandingCollectionChrome$1$1(0, j1Var3, j1.class, "aipAwareOnBackPressed", "aipAwareOnBackPressed()V", 0);
                    i0Var.t0(objU);
                } else {
                    nVar = nVar2;
                    wVar = wVar2;
                    w0Var = w0Var2;
                }
                Function0 function0 = (Function0) ((kotlin.reflect.f) objU);
                boolean zI2 = i0Var.i(j1Var3);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    LandingCollectionScreenKt$LandingCollectionChrome$2$1 landingCollectionScreenKt$LandingCollectionChrome$2$1 = new LandingCollectionScreenKt$LandingCollectionChrome$2$1(0, j1Var3, j1.class, "onAddressHeaderClicked", "onAddressHeaderClicked()V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$2$1);
                    objU2 = landingCollectionScreenKt$LandingCollectionChrome$2$1;
                }
                s0.f(f5Var, z3, function0, (Function0) ((kotlin.reflect.f) objU2), wVar.a(nVar, gVar), i0Var, ((r16 >> 24) & 14) | ((i3 >> 15) & 112));
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(j1Var, yVar, f2, z, z2, z3, q0Var, f5Var, z4, i2, i4) { // from class: in.swiggy.android.compose.screen.host.s6

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f35555a;
                    public final /* synthetic */ j1 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35556c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ float f35557d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ boolean f35558e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ boolean f35559f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ boolean f35560g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ q0 f35561h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    public final /* synthetic */ f5 f35562i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public final /* synthetic */ boolean f35563j;

                    {
                        this.f35555a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f35555a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(7);
                                j7.c(this.b, this.f35556c, this.f35557d, this.f35558e, this.f35559f, this.f35560g, this.f35561h, this.f35562i, this.f35563j, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(7);
                                j7.c(this.b, this.f35556c, this.f35557d, this.f35558e, this.f35559f, this.f35560g, this.f35561h, this.f35562i, this.f35563j, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(1719324223);
                i0Var.s(false);
                if (z3) {
                    i0Var.j0(1739242498);
                    boolean zI3 = i0Var.i(j1Var3);
                    Object objU3 = i0Var.U();
                    if (zI3 || objU3 == w0Var2) {
                        LandingCollectionScreenKt$LandingCollectionChrome$4$1 landingCollectionScreenKt$LandingCollectionChrome$4$1 = new LandingCollectionScreenKt$LandingCollectionChrome$4$1(0, j1Var3, j1.class, "aipAwareOnBackPressed", "aipAwareOnBackPressed()V", 0);
                        i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$4$1);
                        objU3 = landingCollectionScreenKt$LandingCollectionChrome$4$1;
                    }
                    b((Function0) ((kotlin.reflect.f) objU3), q0Var.f35427d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 6, 12);
                    z5 = false;
                } else {
                    j1Var3 = j1Var3;
                    z5 = false;
                    i0Var.j0(1719324223);
                }
                i0Var.s(z5);
                boolean z8 = q0Var.f35426c;
                boolean z9 = q0Var.f35427d;
                boolean zI4 = i0Var.i(j1Var3);
                Object objU4 = i0Var.U();
                if (zI4 || objU4 == w0Var2) {
                    j1 j1Var4 = j1Var3;
                    z6 = z8;
                    j1Var2 = j1Var4;
                    z7 = z9;
                    LandingCollectionScreenKt$LandingCollectionChrome$5$1 landingCollectionScreenKt$LandingCollectionChrome$5$1 = new LandingCollectionScreenKt$LandingCollectionChrome$5$1(0, j1Var2, j1.class, "onSearchPressed", "onSearchPressed()V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$5$1);
                    objU4 = landingCollectionScreenKt$LandingCollectionChrome$5$1;
                } else {
                    z7 = z9;
                    j1Var2 = j1Var3;
                    z6 = z8;
                }
                g(6, i0Var, (Function0) ((kotlin.reflect.f) objU4), z6, z7);
                androidx.compose.ui.q qVarA = wVar2.a(nVar2, gVar);
                boolean zI5 = i0Var.i(j1Var2);
                Object objU5 = i0Var.U();
                if (zI5 || objU5 == w0Var2) {
                    LandingCollectionScreenKt$LandingCollectionChrome$6$1 landingCollectionScreenKt$LandingCollectionChrome$6$1 = new LandingCollectionScreenKt$LandingCollectionChrome$6$1(0, j1Var2, j1.class, "aipAwareOnBackPressed", "aipAwareOnBackPressed()V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$6$1);
                    objU5 = landingCollectionScreenKt$LandingCollectionChrome$6$1;
                }
                kotlin.reflect.f fVar = (kotlin.reflect.f) objU5;
                boolean zI6 = i0Var.i(j1Var2);
                Object objU6 = i0Var.U();
                if (zI6 || objU6 == w0Var2) {
                    LandingCollectionScreenKt$LandingCollectionChrome$7$1 landingCollectionScreenKt$LandingCollectionChrome$7$1 = new LandingCollectionScreenKt$LandingCollectionChrome$7$1(0, j1Var2, j1.class, "onSearchPressed", "onSearchPressed()V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$7$1);
                    objU6 = landingCollectionScreenKt$LandingCollectionChrome$7$1;
                }
                kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU6;
                boolean zI7 = i0Var.i(j1Var2);
                Object objU7 = i0Var.U();
                if (zI7 || objU7 == w0Var2) {
                    LandingCollectionScreenKt$LandingCollectionChrome$8$1 landingCollectionScreenKt$LandingCollectionChrome$8$1 = new LandingCollectionScreenKt$LandingCollectionChrome$8$1(1, j1Var2, j1.class, "onToolbarAlphaChanged", "onToolbarAlphaChanged(F)V", 0);
                    i0Var.t0(landingCollectionScreenKt$LandingCollectionChrome$8$1);
                    objU7 = landingCollectionScreenKt$LandingCollectionChrome$8$1;
                }
                j(yVar, q0Var, qVarA, f2, z2, z, z3, (Function0) fVar, (Function0) fVar2, (Function1) ((kotlin.reflect.f) objU7), i0Var, ((i3 >> 6) & 14) | ((i3 >> 18) & 112) | (i3 & 7168) | ((i3 >> 3) & 57344) | (458752 & (i3 << 3)) | (3670016 & i3));
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(j1Var, yVar, f2, z, z2, z3, q0Var, f5Var, z4, i2, i5) { // from class: in.swiggy.android.compose.screen.host.s6

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f35555a;
                public final /* synthetic */ j1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35556c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f35557d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f35558e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f35559f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f35560g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ q0 f35561h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ f5 f35562i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ boolean f35563j;

                {
                    this.f35555a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f35555a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(7);
                            j7.c(this.b, this.f35556c, this.f35557d, this.f35558e, this.f35559f, this.f35560g, this.f35561h, this.f35562i, this.f35563j, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(7);
                            j7.c(this.b, this.f35556c, this.f35557d, this.f35558e, this.f35559f, this.f35560g, this.f35561h, this.f35562i, this.f35563j, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void d(j1 j1Var, androidx.compose.foundation.lazy.grid.y yVar, q7 q7Var, boolean z, boolean z2, boolean z3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        in.swiggy.android.widget.list.paging.c0 c0Var = j1Var.f35956a;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1046840572);
        int i3 = i2 | (i0Var2.i(j1Var) ? 4 : 2) | (i0Var2.g(yVar) ? 32 : 16) | (i0Var2.g(q7Var) ? 256 : 128) | (i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z2) ? 16384 : 8192) | (i0Var2.h(z3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(c0Var.A, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(c0Var.F, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            int i4 = i3 >> 3;
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p("idle");
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean z4 = (((i4 & 14) ^ 6) > 4 && i0Var2.g(yVar)) || (i4 & 6) == 4;
            Object objU2 = i0Var2.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new LandingCollectionScreenKt$rememberLazyGridScrollDirection$1$1(yVar, h1Var, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, yVar, (Function2) objU2);
            String str = (String) h1Var.getValue();
            boolean zG = i0Var2.g(j1Var) | ((458752 & i3) == 131072);
            Object objU3 = i0Var2.U();
            Object obj = objU3;
            if (zG || objU3 == w0Var) {
                LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(new Pair("compose_show_chrome", Boolean.valueOf(z3)));
                i3 i3Var = j1Var.n;
                String str2 = i3Var.z;
                if (str2 != null) {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        linkedHashMapI.put("deep_link", str2);
                    }
                }
                String str3 = i3Var.f35035e;
                if (str3 != null) {
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        linkedHashMapI.put("collection_id", str3);
                    }
                }
                String str4 = i3Var.f35034d;
                if (str4 != null) {
                    String str5 = StringsKt.T(str4) ? null : str4;
                    if (str5 != null) {
                        linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str5);
                    }
                }
                i0Var2.t0(linkedHashMapI);
                obj = linkedHashMapI;
            }
            Map map = (Map) obj;
            boolean zH = i0Var2.h(((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue()) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | i0Var2.g((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle.getValue());
            Object objU4 = i0Var2.U();
            if (zH || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.h(new e7(q7Var, z, z2, yVar, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle));
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            in.swiggy.android.perfmetrics.i.a(j1Var.U, map, (String) ((androidx.compose.runtime.y2) objU4).getValue(), str, null, i0Var3, 0, 16);
            i0Var = i0Var3;
        } else {
            i0Var2.c0();
            i0Var = i0Var2;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f7(j1Var, yVar, q7Var, z, z2, z3, i2);
        }
    }

    public static final void e(j1 j1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(925836861);
        int i3 = (i0Var.i(j1Var) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.compose.screen.host.model.b bVar = (in.swiggy.android.compose.screen.host.model.b) androidx.compose.runtime.t.d(((in.swiggy.android.compose.screen.host.usecase.c) j1Var.Z1.getF87262a()).f35754k, i0Var, 0).getValue();
            if (bVar == null) {
                i0Var.j0(-673855823);
            } else {
                i0Var.j0(-673855822);
                in.swiggy.android.commons.utils.c.o(bVar, androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h), 1.0f), i0Var, 0);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v0(j1Var, i2);
        }
    }

    public static final void f(j1 j1Var, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.internal.f fVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        Object landingCollectionScreenKt$LandingCollectionScreen$6$1;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1551769206);
        int i3 = i2 | (i0Var.i(j1Var) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | 384 | (i0Var.h(z) ? 2048 : 1024) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.foundation.lazy.grid.y yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
            boolean zG = ((458752 & i3) == 131072) | i0Var.g(yVarA);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new LandingCollectionScreenKt$LandingCollectionScreen$2$1(function1, yVarA, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(yVarA, function1, (Function2) objU2, i0Var);
            boolean zG2 = i0Var.g(yVarA) | i0Var.i(j1Var);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new LandingCollectionScreenKt$LandingCollectionScreen$3$1(yVarA, j1Var, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.i(yVarA, j1Var, (Function2) objU3, i0Var);
            boolean zG3 = i0Var.g(yVarA) | i0Var.i(j1Var);
            Object objU4 = i0Var.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = new LandingCollectionScreenKt$LandingCollectionScreen$4$1(yVarA, j1Var, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.i(yVarA, j1Var, (Function2) objU4, i0Var);
            boolean zI = i0Var.i(j1Var) | i0Var.i(d0Var) | i0Var.g(yVarA);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                objU5 = new LandingCollectionScreenKt$LandingCollectionScreen$5$1(j1Var, d0Var, yVarA, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.i(d0Var, j1Var, (Function2) objU5, i0Var);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle((kotlinx.coroutines.flow.p0) i0Var.k(r7.b), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            Object[] objArr = new Object[0];
            boolean zG4 = i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU6 = i0Var.U();
            if (zG4 || objU6 == w0Var) {
                objU6 = new r6(y2VarCollectAsStateWithLifecycle, 0);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU6, i0Var, 0);
            Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
            bool.getClass();
            boolean zG5 = i0Var.g(h1Var) | i0Var.g(y2VarCollectAsStateWithLifecycle) | i0Var.i(j1Var) | i0Var.g(yVarA);
            Object objU7 = i0Var.U();
            if (zG5 || objU7 == w0Var) {
                landingCollectionScreenKt$LandingCollectionScreen$6$1 = new LandingCollectionScreenKt$LandingCollectionScreen$6$1(j1Var, yVarA, h1Var, y2VarCollectAsStateWithLifecycle, null);
                i0Var.t0(landingCollectionScreenKt$LandingCollectionScreen$6$1);
            } else {
                landingCollectionScreenKt$LandingCollectionScreen$6$1 = objU7;
            }
            androidx.compose.runtime.j.i(bool, j1Var, (Function2) landingCollectionScreenKt$LandingCollectionScreen$6$1, i0Var);
            q7 q7Var = (q7) ((androidx.compose.runtime.w2) j1Var.d2).getValue();
            boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.w2) j1Var.e2).getValue()).booleanValue();
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(j1Var.g2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(j1Var.i2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z3 = ((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue() || ((Boolean) y2VarCollectAsStateWithLifecycle3.getValue()).booleanValue();
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(j1Var.p2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z4 = ((in.swiggy.android.widget.compose.kit.h0) y2VarCollectAsStateWithLifecycle4.getValue()) == null ? z2 : true;
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(j1Var.X, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(j1Var.r2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(j1Var.H2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(j1Var.S, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            Object objU8 = i0Var.U();
            if (objU8 == w0Var) {
                objU8 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU8;
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            float fD = androidx.compose.foundation.layout.z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3697f, i0Var).d();
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.action_bar_size);
            i3 i3Var = j1Var.n;
            ThemeColorMode themeColorMode = i3Var.f35043m;
            boolean z5 = themeColorMode == ThemeColorMode.GourmetDark ? true : z2;
            boolean z6 = i3Var.s;
            boolean z7 = (z6 || i3Var.t) ? z2 : true;
            boolean z8 = (!z || z6 || !((f5) y2VarCollectAsStateWithLifecycle8.getValue()).f34896a || ((q0) y2VarCollectAsStateWithLifecycle7.getValue()).f35429f) ? z2 : true;
            boolean z9 = z7;
            float f2 = z8 ? fD + 64.0f : fD + fJ;
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
            Integer numValueOf = Integer.valueOf(iS);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z10 = z3;
            Boolean boolValueOf2 = Boolean.valueOf(z8);
            boolean zI2 = i0Var.i(j1Var);
            if ((i3 & 7168) == 2048) {
                z2 = true;
            }
            boolean zE = zI2 | z2 | i0Var.e(iS);
            Object objU9 = i0Var.U();
            if (zE || objU9 == w0Var) {
                objU9 = new LandingCollectionScreenKt$LandingCollectionScreen$7$1(j1Var, z, iS, null);
                i0Var.t0(objU9);
            }
            androidx.compose.runtime.j.h(numValueOf, boolValueOf, boolValueOf2, (Function2) objU9, i0Var);
            c7 c7Var = new c7(j1Var, yVarA, q7Var, zBooleanValue, z10, z, y2VarCollectAsStateWithLifecycle6, aVar, z9, z5, iS, z8, f2, fD, fJ, z4, fVar, y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle3, h1Var2, y2VarCollectAsStateWithLifecycle7, y2VarCollectAsStateWithLifecycle8, y2VarCollectAsStateWithLifecycle5, 1);
            i0Var = i0Var;
            com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1876610559, c7Var, i0Var), i0Var, 48);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.a(j1Var, aVar, qVar2, z, fVar, function1, i2);
        }
    }

    public static final void g(int i2, androidx.compose.runtime.m mVar, Function0 function0, boolean z, boolean z2) {
        Function0 function1;
        androidx.compose.runtime.y1 y1VarW;
        v6 v6Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2071061363);
        int i3 = i2 | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                function1 = function0;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z2 ? in.swiggy.android.commonsui.ui.h.ic_search_button_with_ligth_bg : in.swiggy.android.commonsui.ui.h.ic_search_button_with_bg, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.search), n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.z2.m(androidx.compose.ui.n.b), androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), function1), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    v6Var = new v6(i2, 0, function0, z, z2);
                }
            }
            y1VarW.f6839d = v6Var;
        }
        function1 = function0;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            v6Var = new v6(i2, 1, function1, z, z2);
            y1VarW.f6839d = v6Var;
        }
    }

    public static final void h(int i2, String str, int i3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i4) {
        androidx.compose.ui.q qVar2;
        com.airbnb.lottie.compose.s qVar3;
        com.airbnb.lottie.j value;
        com.airbnb.lottie.compose.l lVar;
        androidx.compose.ui.n nVar;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1488643401);
        int i5 = i4 | (i0Var.e(i2) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.e(i3) ? 256 : 128) | 3072;
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, androidx.compose.foundation.p.d(k0Var, jQ1, u0Var));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            if (StringsKt.T(str)) {
                qVar3 = i3 != 0 ? new com.airbnb.lottie.compose.q(i3) : null;
            } else {
                qVar3 = new com.airbnb.lottie.compose.r(str);
            }
            if (qVar3 == null) {
                i0Var.j0(2623565);
                i0Var.s(false);
                value = null;
                lVar = null;
            } else {
                i0Var.j0(2623566);
                value = null;
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(qVar3, null, i0Var, 0, 62);
                i0Var.s(false);
                lVar = lVarG;
            }
            if (lVar != null) {
                value = lVar.getValue();
            }
            int i6 = i2 <= 0 ? Integer.MAX_VALUE : i2;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            com.airbnb.lottie.j jVar = value;
            Unit unit = Unit.f87273a;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new t6(0, h1Var);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU2, i0Var);
            com.airbnb.lottie.compose.l lVar2 = lVar;
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(jVar, ((Boolean) h1Var.getValue()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i6, i0Var, 956);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar2, 1.0f), 300.0f));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarM2, wVar2.Q1(), u0Var);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            if (jVar != null) {
                i0Var.j0(-1055084855);
                boolean zG = i0Var.g(fVarA);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    z = true;
                    objU3 = new p5(fVarA, 1);
                    i0Var.t0(objU3);
                } else {
                    z = true;
                }
                Function0 function6 = (Function0) objU3;
                nVar = nVar2;
                com.airbnb.lottie.compose.c.c(jVar, function6, k0Var, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                nVar = nVar2;
                z = true;
                if (lVar2 == null || !lVar2.d()) {
                    i0Var.j0(-1055075440);
                    androidx.compose.material.t2.a(null, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var, 0, 31);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1652338536);
                    i0Var.s(false);
                }
            }
            i0Var.s(z);
            i0Var.s(z);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u6(i2, str, i3, qVar2, i4);
        }
    }

    public static final void i(in.swiggy.android.widget.compose.kit.h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.compose.factory.a aVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(828716674);
        int i3 = (i0Var.g(h0Var) ? 4 : 2) | i2 | (i0Var.i(aVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(h0Var.t, null, null, 14);
                i0Var.t0(objU);
            }
            aVar2 = aVar;
            aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), new in.swiggy.android.widget.compose.kit.k0(null, null, 31), (in.swiggy.android.widget.compose.kit.y) objU, i0Var, 4096 | ((i3 << 6) & 7168));
        } else {
            aVar2 = aVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(h0Var, aVar2, i2, 5);
        }
    }

    public static final void j(final androidx.compose.foundation.lazy.grid.y yVar, final q0 q0Var, final androidx.compose.ui.q qVar, final float f2, final boolean z, final boolean z2, final boolean z3, final Function0 function0, final Function0 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        boolean z4;
        yVar.getClass();
        q0Var.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1814790187);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(q0Var) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.g(qVar) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            z4 = z2;
            i4 |= i0Var.h(z4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            z4 = z2;
        }
        int i5 = i4 | (i0Var.h(z3) ? 1048576 : 524288) | (i0Var.i(function0) ? 8388608 : 4194304) | (i0Var.i(function1) ? 67108864 : 33554432) | (i0Var.i(function2) ? 536870912 : 268435456);
        if (i0Var.Z(i5 & 1, (306783379 & i5) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            boolean z5 = ((i5 & 57344) == 16384) | ((i5 & 14) == 4);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z5 || objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(yVar, z, 7));
                i0Var.t0(objU);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var);
            Float fValueOf = Float.valueOf(((Number) y2Var.getValue()).floatValue());
            boolean zG = i0Var.g(h1VarW) | i0Var.g(y2Var);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new LandingCollectionScreenKt$ToolBar$2$1(h1VarW, y2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, fValueOf, (Function2) objU2);
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i6 = i5 >> 6;
            k(((Number) y2Var.getValue()).floatValue(), q0Var, f2, z4, z3, function0, function1, i0Var, (i5 & 112) | ((i5 >> 3) & 896) | (i6 & 7168) | (i6 & 57344) | (458752 & i6) | (i6 & 3670016));
            l(((Number) y2Var.getValue()).floatValue(), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.w6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j7.j(yVar, q0Var, qVar, f2, z, z2, z3, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static final void k(final float f2, final q0 q0Var, final float f3, final boolean z, final boolean z2, final Function0 function0, final Function0 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.n nVar;
        ?? r0;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(97649373);
        if ((i2 & 6) == 0) {
            i3 = (i0Var4.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var4.g(q0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var4.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var4.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var4.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var4.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var4.i(function1) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (i0Var4.Z(i4 & 1, (i4 & 599187) != 599186)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
            boolean z3 = (i4 & 14) == 4;
            Object objU = i0Var4.U();
            boolean z4 = z3;
            int i5 = 3;
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.swiggy.android.dw.renderer.compose.view.u(f2, i5);
                i0Var4.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU);
            i0Var4.j0(468356887);
            androidx.compose.runtime.v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
            i0Var4.s(false);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.z2.m(androidx.compose.foundation.p.d(qVarH, wVar.Q1(), androidx.compose.ui.graphics.i0.b)), f3);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z2) {
                i0Var4.j0(-893355681);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.commonsui.ui.h.ic_scrolled_back_nav, i0Var4, 0);
                i0Var4.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
                i0Var4.s(false);
                nVar = nVar2;
                r0 = 0;
                androidx.compose.foundation.p.a(cVarA0, null, n(androidx.compose.foundation.layout.k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), function0), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar2.B(), 5), i0Var4, 56, 56);
                i0Var2 = i0Var4;
            } else {
                nVar = nVar2;
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                r0 = 0;
                i0Var5.j0(-924075007);
                i0Var2 = i0Var5;
            }
            i0Var2.s(r0);
            m(q0Var, androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var2, (i4 >> 3) & 14);
            if (q0Var.f35426c) {
                i0Var2.j0(-892734348);
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.commonsui.ui.h.ic_search_dark : in.swiggy.android.commonsui.ui.h.ic_scrolled_search, i0Var2, r0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.commonsui.ui.n.search), n(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), function1), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 8, 120);
                i0Var3 = i0Var6;
            } else {
                i0Var2.j0(-924075007);
                i0Var3 = i0Var2;
            }
            i0Var3.s(r0);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var7 = i0Var4;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.a7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    j7.k(f2, q0Var, f3, z, z2, function0, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void l(float f2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1876055219);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            if (f2 == 1.0f) {
                i0Var.j0(-848309824);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.material.l.d(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), wVar.w1(), 1.0f, i0Var, 390, 8);
            } else {
                i0Var.j0(-881404401);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.p(f2, i2, 2);
        }
    }

    public static final void m(final q0 q0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final int i4;
        String str;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1103624926);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(q0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str2 = q0Var.f35425a;
            String str3 = q0Var.b;
            if (str2 == null && str3 == null) {
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.b7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    j7.m(q0Var, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    j7.m(q0Var, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str4 = q0Var.f35425a;
            if (str4 == null) {
                i0Var.j0(100569158);
                i0Var.s(false);
                str = str3;
                z = false;
            } else {
                i0Var.j0(100569159);
                str = str3;
                z = false;
                com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
                i0Var.s(false);
            }
            if (str == null) {
                i0Var.j0(100993982);
            } else {
                i0Var.j0(100993983);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                i0Var = i0Var2;
            }
            i0Var.s(z);
            i4 = 1;
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.b7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            j7.m(q0Var, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            j7.m(q0Var, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final androidx.compose.ui.q n(androidx.compose.ui.q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.ui.j.a(qVar, androidx.compose.ui.platform.t1.a(), new m0(function0, 3));
    }
}
