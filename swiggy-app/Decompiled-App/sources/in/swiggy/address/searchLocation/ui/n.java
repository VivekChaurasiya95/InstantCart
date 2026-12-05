package in.swiggy.address.searchLocation.ui;

import android.content.Context;
import androidx.compose.animation.c0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n {
    /* JADX WARN: Code duplicated, block: B:100:0x0195  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:121:0x0204  */
    /* JADX WARN: Code duplicated, block: B:124:0x020e  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x0128  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e  */
    /* JADX WARN: Code duplicated, block: B:94:0x016b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    public static final void a(final androidx.compose.ui.q qVar, final in.swiggy.address.searchLocation.sources.data.j jVar, final int i2, final in.swiggy.koordinates.core.e eVar, final in.swiggy.address.searchLocation.actionHandler.a aVar, final boolean z, boolean z2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        in.swiggy.address.searchLocation.actionHandler.a aVar2;
        y1 y1VarW;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        ItemBackground itemBackground;
        boolean z5;
        Object objU;
        ItemBackground itemBackground2;
        ItemBackground itemBackground3;
        ItemBackground itemBackground4;
        boolean z6;
        final in.swiggy.address.searchLocation.sources.data.j jVar2 = jVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-428814704);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(qVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(jVar2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.i(eVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= (i3 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= i0Var2.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i7 = i4 & 64;
        if (i7 == 0) {
            if ((1572864 & i3) == 0) {
                z3 = z2;
                i5 |= i0Var2.h(z3) ? 1048576 : 524288;
            }
            i6 = i5;
            if ((599187 & i6) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (i0Var2.Z(i6 & 1, z4)) {
                if (i7 != 0) {
                    z3 = false;
                }
                if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.d) {
                    i0Var2.j0(-1585803177);
                    if (i2 == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    in.swiggy.android.notificationkit.processors.b.c(qVar, z, z6, ((in.swiggy.address.searchLocation.sources.data.d) jVar2).f28562c, i0Var2, ((i6 >> 12) & 112) | (i6 & 14));
                    qVar2 = qVar;
                    i0Var2.s(false);
                    aVar2 = aVar;
                } else {
                    qVar2 = qVar;
                    if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.f) {
                        i0Var2.j0(-1585508925);
                        itemBackground4 = ((in.swiggy.address.searchLocation.sources.data.f) jVar2).f28571i;
                        if (z3) {
                            itemBackground4 = ItemBackground.ALL_ROUNDED;
                        }
                        final ItemBackground itemBackground5 = itemBackground4;
                        final int i8 = 0;
                        final boolean z7 = z3;
                        i0Var = i0Var2;
                        in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground5, androidx.compose.runtime.internal.g.d(967582825, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.c
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i9 = i8;
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                in.swiggy.address.searchLocation.actionHandler.a aVar3 = aVar;
                                ItemBackground itemBackground6 = itemBackground5;
                                boolean z8 = z7;
                                in.swiggy.koordinates.core.e eVar2 = eVar;
                                in.swiggy.address.searchLocation.sources.data.j jVar3 = jVar;
                                switch (i9) {
                                    case 0:
                                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        ((v) obj).getClass();
                                        i0 i0Var3 = (i0) mVar2;
                                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            in.swiggy.address.searchLocation.sources.data.f fVar = (in.swiggy.address.searchLocation.sources.data.f) jVar3;
                                            String str = fVar.f28567e;
                                            String str2 = fVar.f28568f;
                                            boolean z9 = fVar.f28566d;
                                            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                            String strC = in.swiggy.address.searchLocation.ui.utils.a.c(fVar.f28569g, eVar2);
                                            in.swiggy.android.dls.icon.compose.b bVar = fVar.f28570h;
                                            boolean z10 = z8 ? false : fVar.f28572j;
                                            float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground6);
                                            float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground6);
                                            in.swiggy.address.searchLocation.sources.data.a aVar4 = fVar.f28573k;
                                            int i10 = fVar.f28574l;
                                            boolean zI = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                            Object objU2 = i0Var3.U();
                                            if (zI || objU2 == w0Var) {
                                                objU2 = new h(aVar3, jVar3, 0);
                                                i0Var3.t0(objU2);
                                            }
                                            Function0 function0 = (Function0) objU2;
                                            boolean zI2 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                            Object objU3 = i0Var3.U();
                                            if (zI2 || objU3 == w0Var) {
                                                objU3 = new h(aVar3, jVar3, 1);
                                                i0Var3.t0(objU3);
                                            }
                                            Function0 function1 = (Function0) objU3;
                                            boolean zI3 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                            Object objU4 = i0Var3.U();
                                            if (zI3 || objU4 == w0Var) {
                                                objU4 = new h(aVar3, jVar3, 2);
                                                i0Var3.t0(objU4);
                                            }
                                            Function0 function2 = (Function0) objU4;
                                            boolean zI4 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                            Object objU5 = i0Var3.U();
                                            if (zI4 || objU5 == w0Var) {
                                                objU5 = new h(aVar3, jVar3, 3);
                                                i0Var3.t0(objU5);
                                            }
                                            Function0 function3 = (Function0) objU5;
                                            boolean zI5 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                            Object objU6 = i0Var3.U();
                                            if (zI5 || objU6 == w0Var) {
                                                objU6 = new h(aVar3, jVar3, 4);
                                                i0Var3.t0(objU6);
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.b(str, str2, z9, strC, bVar, z10, fB, f2, function0, i10, aVar4, function1, function2, function3, (Function0) objU6, i0Var3, 0, 0, 0);
                                        } else {
                                            i0Var3.c0();
                                        }
                                        break;
                                    default:
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                                        int iIntValue2 = ((Integer) obj3).intValue();
                                        ((v) obj).getClass();
                                        i0 i0Var4 = (i0) mVar3;
                                        if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            in.swiggy.address.searchLocation.sources.data.g gVar = (in.swiggy.address.searchLocation.sources.data.g) jVar3;
                                            String str3 = gVar.f28576d;
                                            String str4 = gVar.f28577e;
                                            List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                            String strC2 = in.swiggy.address.searchLocation.ui.utils.a.c(gVar.f28578f, eVar2);
                                            in.swiggy.android.dls.icon.compose.b bVar2 = gVar.f28580h;
                                            boolean z11 = z8 ? false : gVar.f28582j;
                                            float fB2 = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground6);
                                            float f3 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground6);
                                            boolean zI6 = i0Var4.i(aVar3) | i0Var4.g(jVar3);
                                            Object objU7 = i0Var4.U();
                                            if (zI6 || objU7 == w0Var) {
                                                objU7 = new h(aVar3, jVar3, 5);
                                                i0Var4.t0(objU7);
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.b(str3, str4, false, strC2, bVar2, z11, fB2, f3, (Function0) objU7, 3, null, null, null, null, null, i0Var4, 805306752, 6, 30720);
                                        } else {
                                            i0Var4.c0();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, (i6 & 14) | 384);
                        i0Var.s(false);
                        aVar2 = aVar;
                        jVar2 = jVar;
                    } else {
                        i0Var = i0Var2;
                        if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.g) {
                            i0Var.j0(-1583854393);
                            itemBackground3 = ((in.swiggy.address.searchLocation.sources.data.g) jVar2).f28581i;
                            if (z3) {
                                itemBackground3 = ItemBackground.ALL_ROUNDED;
                            }
                            final ItemBackground itemBackground6 = itemBackground3;
                            final int i9 = 1;
                            final boolean z8 = z3;
                            kotlin.jvm.functions.c cVar = new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.c
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    int i10 = i9;
                                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                                    in.swiggy.address.searchLocation.actionHandler.a aVar3 = aVar;
                                    ItemBackground itemBackground7 = itemBackground6;
                                    boolean z9 = z8;
                                    in.swiggy.koordinates.core.e eVar2 = eVar;
                                    in.swiggy.address.searchLocation.sources.data.j jVar3 = jVar2;
                                    switch (i10) {
                                        case 0:
                                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                            int iIntValue = ((Integer) obj3).intValue();
                                            ((v) obj).getClass();
                                            i0 i0Var3 = (i0) mVar2;
                                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                in.swiggy.address.searchLocation.sources.data.f fVar = (in.swiggy.address.searchLocation.sources.data.f) jVar3;
                                                String str = fVar.f28567e;
                                                String str2 = fVar.f28568f;
                                                boolean z10 = fVar.f28566d;
                                                List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                                String strC = in.swiggy.address.searchLocation.ui.utils.a.c(fVar.f28569g, eVar2);
                                                in.swiggy.android.dls.icon.compose.b bVar = fVar.f28570h;
                                                boolean z11 = z9 ? false : fVar.f28572j;
                                                float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground7);
                                                float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground7);
                                                in.swiggy.address.searchLocation.sources.data.a aVar4 = fVar.f28573k;
                                                int i11 = fVar.f28574l;
                                                boolean zI = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                                Object objU2 = i0Var3.U();
                                                if (zI || objU2 == w0Var) {
                                                    objU2 = new h(aVar3, jVar3, 0);
                                                    i0Var3.t0(objU2);
                                                }
                                                Function0 function0 = (Function0) objU2;
                                                boolean zI2 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                                Object objU3 = i0Var3.U();
                                                if (zI2 || objU3 == w0Var) {
                                                    objU3 = new h(aVar3, jVar3, 1);
                                                    i0Var3.t0(objU3);
                                                }
                                                Function0 function1 = (Function0) objU3;
                                                boolean zI3 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                                Object objU4 = i0Var3.U();
                                                if (zI3 || objU4 == w0Var) {
                                                    objU4 = new h(aVar3, jVar3, 2);
                                                    i0Var3.t0(objU4);
                                                }
                                                Function0 function2 = (Function0) objU4;
                                                boolean zI4 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                                Object objU5 = i0Var3.U();
                                                if (zI4 || objU5 == w0Var) {
                                                    objU5 = new h(aVar3, jVar3, 3);
                                                    i0Var3.t0(objU5);
                                                }
                                                Function0 function3 = (Function0) objU5;
                                                boolean zI5 = i0Var3.i(aVar3) | i0Var3.g(jVar3);
                                                Object objU6 = i0Var3.U();
                                                if (zI5 || objU6 == w0Var) {
                                                    objU6 = new h(aVar3, jVar3, 4);
                                                    i0Var3.t0(objU6);
                                                }
                                                in.swiggy.android.instamart_widgets.di.b.b(str, str2, z10, strC, bVar, z11, fB, f2, function0, i11, aVar4, function1, function2, function3, (Function0) objU6, i0Var3, 0, 0, 0);
                                            } else {
                                                i0Var3.c0();
                                            }
                                            break;
                                        default:
                                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                                            int iIntValue2 = ((Integer) obj3).intValue();
                                            ((v) obj).getClass();
                                            i0 i0Var4 = (i0) mVar3;
                                            if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                in.swiggy.address.searchLocation.sources.data.g gVar = (in.swiggy.address.searchLocation.sources.data.g) jVar3;
                                                String str3 = gVar.f28576d;
                                                String str4 = gVar.f28577e;
                                                List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                                String strC2 = in.swiggy.address.searchLocation.ui.utils.a.c(gVar.f28578f, eVar2);
                                                in.swiggy.android.dls.icon.compose.b bVar2 = gVar.f28580h;
                                                boolean z12 = z9 ? false : gVar.f28582j;
                                                float fB2 = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground7);
                                                float f3 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground7);
                                                boolean zI6 = i0Var4.i(aVar3) | i0Var4.g(jVar3);
                                                Object objU7 = i0Var4.U();
                                                if (zI6 || objU7 == w0Var) {
                                                    objU7 = new h(aVar3, jVar3, 5);
                                                    i0Var4.t0(objU7);
                                                }
                                                in.swiggy.android.instamart_widgets.di.b.b(str3, str4, false, strC2, bVar2, z12, fB2, f3, (Function0) objU7, 3, null, null, null, null, null, i0Var4, 805306752, 6, 30720);
                                            } else {
                                                i0Var4.c0();
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            jVar2 = jVar2;
                            aVar2 = aVar;
                            in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground6, androidx.compose.runtime.internal.g.d(-69533752, cVar, i0Var), i0Var, (i6 & 14) | 384);
                            i0Var.s(false);
                        } else {
                            aVar2 = aVar;
                            jVar2 = jVar2;
                            if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.h) {
                                i0Var.j0(-1582763999);
                                itemBackground2 = ((in.swiggy.address.searchLocation.sources.data.h) jVar2).f28588h;
                                if (z3) {
                                    itemBackground2 = ItemBackground.ALL_ROUNDED;
                                }
                                in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground2, androidx.compose.runtime.internal.g.d(-1106650329, new d(jVar2, z3, itemBackground2, aVar2), i0Var), i0Var, (i6 & 14) | 384);
                                i0Var.s(false);
                            } else if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.k) {
                                i0Var.j0(-1581756406);
                                in.swiggy.address.searchLocation.sources.data.k kVar = (in.swiggy.address.searchLocation.sources.data.k) jVar2;
                                itemBackground = kVar.f28598d;
                                if (z3) {
                                    itemBackground = ItemBackground.ALL_ROUNDED;
                                }
                                ItemBackground itemBackground7 = itemBackground;
                                if ((57344 & i6) != 16384 || ((i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 && i0Var.i(aVar2))) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                objU = i0Var.U();
                                if (z5 || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new coil3.disk.a(aVar2, 12);
                                    i0Var.t0(objU);
                                }
                                i0Var2 = i0Var;
                                in.swiggy.android.nux.fragments.b.k(qVar2, kVar, itemBackground7, (Function1) objU, i0Var2, i6 & 126);
                                i0Var2.s(false);
                            } else {
                                i0Var2 = i0Var;
                                if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.i) {
                                    throw w.y(225943030, i0Var2, false);
                                }
                                i0Var2.j0(-1581392683);
                                in.swiggy.address.searchLocation.ui.common.h.c(androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), (in.swiggy.address.searchLocation.sources.data.i) jVar2, aVar2, i0Var2, (i6 & 112) | ((i6 >> 6) & 896));
                                i0Var2.s(false);
                            }
                        }
                    }
                    i0Var2 = i0Var;
                }
            } else {
                aVar2 = aVar;
                i0Var2.c0();
            }
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                final in.swiggy.address.searchLocation.sources.data.j jVar3 = jVar2;
                final in.swiggy.address.searchLocation.actionHandler.a aVar3 = aVar2;
                final boolean z9 = z3;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        n.a(qVar, jVar3, i2, eVar, aVar3, z, z9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 1572864;
        z3 = z2;
        i6 = i5;
        if ((599187 & i6) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (i0Var2.Z(i6 & 1, z4)) {
            if (i7 != 0) {
                z3 = false;
            }
            if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.d) {
                i0Var2.j0(-1585803177);
                if (i2 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                in.swiggy.android.notificationkit.processors.b.c(qVar, z, z6, ((in.swiggy.address.searchLocation.sources.data.d) jVar2).f28562c, i0Var2, ((i6 >> 12) & 112) | (i6 & 14));
                qVar2 = qVar;
                i0Var2.s(false);
                aVar2 = aVar;
            } else {
                qVar2 = qVar;
                if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.f) {
                    i0Var2.j0(-1585508925);
                    itemBackground4 = ((in.swiggy.address.searchLocation.sources.data.f) jVar2).f28571i;
                    if (z3) {
                        itemBackground4 = ItemBackground.ALL_ROUNDED;
                    }
                    final ItemBackground itemBackground8 = itemBackground4;
                    final int i10 = 0;
                    final boolean z10 = z3;
                    i0Var = i0Var2;
                    in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground8, androidx.compose.runtime.internal.g.d(967582825, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.c
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            int i11 = i10;
                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                            in.swiggy.address.searchLocation.actionHandler.a aVar4 = aVar;
                            ItemBackground itemBackground9 = itemBackground8;
                            boolean z11 = z10;
                            in.swiggy.koordinates.core.e eVar2 = eVar;
                            in.swiggy.address.searchLocation.sources.data.j jVar4 = jVar;
                            switch (i11) {
                                case 0:
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    ((v) obj).getClass();
                                    i0 i0Var3 = (i0) mVar2;
                                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        in.swiggy.address.searchLocation.sources.data.f fVar = (in.swiggy.address.searchLocation.sources.data.f) jVar4;
                                        String str = fVar.f28567e;
                                        String str2 = fVar.f28568f;
                                        boolean z12 = fVar.f28566d;
                                        List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                        String strC = in.swiggy.address.searchLocation.ui.utils.a.c(fVar.f28569g, eVar2);
                                        in.swiggy.android.dls.icon.compose.b bVar = fVar.f28570h;
                                        boolean z13 = z11 ? false : fVar.f28572j;
                                        float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground9);
                                        float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground9);
                                        in.swiggy.address.searchLocation.sources.data.a aVar5 = fVar.f28573k;
                                        int i12 = fVar.f28574l;
                                        boolean zI = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                        Object objU2 = i0Var3.U();
                                        if (zI || objU2 == w0Var) {
                                            objU2 = new h(aVar4, jVar4, 0);
                                            i0Var3.t0(objU2);
                                        }
                                        Function0 function0 = (Function0) objU2;
                                        boolean zI2 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                        Object objU3 = i0Var3.U();
                                        if (zI2 || objU3 == w0Var) {
                                            objU3 = new h(aVar4, jVar4, 1);
                                            i0Var3.t0(objU3);
                                        }
                                        Function0 function1 = (Function0) objU3;
                                        boolean zI3 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                        Object objU4 = i0Var3.U();
                                        if (zI3 || objU4 == w0Var) {
                                            objU4 = new h(aVar4, jVar4, 2);
                                            i0Var3.t0(objU4);
                                        }
                                        Function0 function2 = (Function0) objU4;
                                        boolean zI4 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                        Object objU5 = i0Var3.U();
                                        if (zI4 || objU5 == w0Var) {
                                            objU5 = new h(aVar4, jVar4, 3);
                                            i0Var3.t0(objU5);
                                        }
                                        Function0 function3 = (Function0) objU5;
                                        boolean zI5 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                        Object objU6 = i0Var3.U();
                                        if (zI5 || objU6 == w0Var) {
                                            objU6 = new h(aVar4, jVar4, 4);
                                            i0Var3.t0(objU6);
                                        }
                                        in.swiggy.android.instamart_widgets.di.b.b(str, str2, z12, strC, bVar, z13, fB, f2, function0, i12, aVar5, function1, function2, function3, (Function0) objU6, i0Var3, 0, 0, 0);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                                    int iIntValue2 = ((Integer) obj3).intValue();
                                    ((v) obj).getClass();
                                    i0 i0Var4 = (i0) mVar3;
                                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                        in.swiggy.address.searchLocation.sources.data.g gVar = (in.swiggy.address.searchLocation.sources.data.g) jVar4;
                                        String str3 = gVar.f28576d;
                                        String str4 = gVar.f28577e;
                                        List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                        String strC2 = in.swiggy.address.searchLocation.ui.utils.a.c(gVar.f28578f, eVar2);
                                        in.swiggy.android.dls.icon.compose.b bVar2 = gVar.f28580h;
                                        boolean z14 = z11 ? false : gVar.f28582j;
                                        float fB2 = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground9);
                                        float f3 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground9);
                                        boolean zI6 = i0Var4.i(aVar4) | i0Var4.g(jVar4);
                                        Object objU7 = i0Var4.U();
                                        if (zI6 || objU7 == w0Var) {
                                            objU7 = new h(aVar4, jVar4, 5);
                                            i0Var4.t0(objU7);
                                        }
                                        in.swiggy.android.instamart_widgets.di.b.b(str3, str4, false, strC2, bVar2, z14, fB2, f3, (Function0) objU7, 3, null, null, null, null, null, i0Var4, 805306752, 6, 30720);
                                    } else {
                                        i0Var4.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, (i6 & 14) | 384);
                    i0Var.s(false);
                    aVar2 = aVar;
                    jVar2 = jVar;
                } else {
                    i0Var = i0Var2;
                    if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.g) {
                        i0Var.j0(-1583854393);
                        itemBackground3 = ((in.swiggy.address.searchLocation.sources.data.g) jVar2).f28581i;
                        if (z3) {
                            itemBackground3 = ItemBackground.ALL_ROUNDED;
                        }
                        final ItemBackground itemBackground9 = itemBackground3;
                        final int i11 = 1;
                        final boolean z11 = z3;
                        kotlin.jvm.functions.c cVar2 = new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.c
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                int i12 = i11;
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                in.swiggy.address.searchLocation.actionHandler.a aVar4 = aVar;
                                ItemBackground itemBackground10 = itemBackground9;
                                boolean z12 = z11;
                                in.swiggy.koordinates.core.e eVar2 = eVar;
                                in.swiggy.address.searchLocation.sources.data.j jVar4 = jVar2;
                                switch (i12) {
                                    case 0:
                                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        ((v) obj).getClass();
                                        i0 i0Var3 = (i0) mVar2;
                                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            in.swiggy.address.searchLocation.sources.data.f fVar = (in.swiggy.address.searchLocation.sources.data.f) jVar4;
                                            String str = fVar.f28567e;
                                            String str2 = fVar.f28568f;
                                            boolean z13 = fVar.f28566d;
                                            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                            String strC = in.swiggy.address.searchLocation.ui.utils.a.c(fVar.f28569g, eVar2);
                                            in.swiggy.android.dls.icon.compose.b bVar = fVar.f28570h;
                                            boolean z14 = z12 ? false : fVar.f28572j;
                                            float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground10);
                                            float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground10);
                                            in.swiggy.address.searchLocation.sources.data.a aVar5 = fVar.f28573k;
                                            int i13 = fVar.f28574l;
                                            boolean zI = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                            Object objU2 = i0Var3.U();
                                            if (zI || objU2 == w0Var) {
                                                objU2 = new h(aVar4, jVar4, 0);
                                                i0Var3.t0(objU2);
                                            }
                                            Function0 function0 = (Function0) objU2;
                                            boolean zI2 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                            Object objU3 = i0Var3.U();
                                            if (zI2 || objU3 == w0Var) {
                                                objU3 = new h(aVar4, jVar4, 1);
                                                i0Var3.t0(objU3);
                                            }
                                            Function0 function1 = (Function0) objU3;
                                            boolean zI3 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                            Object objU4 = i0Var3.U();
                                            if (zI3 || objU4 == w0Var) {
                                                objU4 = new h(aVar4, jVar4, 2);
                                                i0Var3.t0(objU4);
                                            }
                                            Function0 function2 = (Function0) objU4;
                                            boolean zI4 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                            Object objU5 = i0Var3.U();
                                            if (zI4 || objU5 == w0Var) {
                                                objU5 = new h(aVar4, jVar4, 3);
                                                i0Var3.t0(objU5);
                                            }
                                            Function0 function3 = (Function0) objU5;
                                            boolean zI5 = i0Var3.i(aVar4) | i0Var3.g(jVar4);
                                            Object objU6 = i0Var3.U();
                                            if (zI5 || objU6 == w0Var) {
                                                objU6 = new h(aVar4, jVar4, 4);
                                                i0Var3.t0(objU6);
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.b(str, str2, z13, strC, bVar, z14, fB, f2, function0, i13, aVar5, function1, function2, function3, (Function0) objU6, i0Var3, 0, 0, 0);
                                        } else {
                                            i0Var3.c0();
                                        }
                                        break;
                                    default:
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                                        int iIntValue2 = ((Integer) obj3).intValue();
                                        ((v) obj).getClass();
                                        i0 i0Var4 = (i0) mVar3;
                                        if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            in.swiggy.address.searchLocation.sources.data.g gVar = (in.swiggy.address.searchLocation.sources.data.g) jVar4;
                                            String str3 = gVar.f28576d;
                                            String str4 = gVar.f28577e;
                                            List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                                            String strC2 = in.swiggy.address.searchLocation.ui.utils.a.c(gVar.f28578f, eVar2);
                                            in.swiggy.android.dls.icon.compose.b bVar2 = gVar.f28580h;
                                            boolean z15 = z12 ? false : gVar.f28582j;
                                            float fB2 = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground10);
                                            float f3 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground10);
                                            boolean zI6 = i0Var4.i(aVar4) | i0Var4.g(jVar4);
                                            Object objU7 = i0Var4.U();
                                            if (zI6 || objU7 == w0Var) {
                                                objU7 = new h(aVar4, jVar4, 5);
                                                i0Var4.t0(objU7);
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.b(str3, str4, false, strC2, bVar2, z15, fB2, f3, (Function0) objU7, 3, null, null, null, null, null, i0Var4, 805306752, 6, 30720);
                                        } else {
                                            i0Var4.c0();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        jVar2 = jVar2;
                        aVar2 = aVar;
                        in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground9, androidx.compose.runtime.internal.g.d(-69533752, cVar2, i0Var), i0Var, (i6 & 14) | 384);
                        i0Var.s(false);
                    } else {
                        aVar2 = aVar;
                        jVar2 = jVar2;
                        if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.h) {
                            i0Var.j0(-1582763999);
                            itemBackground2 = ((in.swiggy.address.searchLocation.sources.data.h) jVar2).f28588h;
                            if (z3) {
                                itemBackground2 = ItemBackground.ALL_ROUNDED;
                            }
                            in.swiggy.android.feature.fingerprint.e.i(qVar2, itemBackground2, androidx.compose.runtime.internal.g.d(-1106650329, new d(jVar2, z3, itemBackground2, aVar2), i0Var), i0Var, (i6 & 14) | 384);
                            i0Var.s(false);
                        } else if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.k) {
                            i0Var.j0(-1581756406);
                            in.swiggy.address.searchLocation.sources.data.k kVar2 = (in.swiggy.address.searchLocation.sources.data.k) jVar2;
                            itemBackground = kVar2.f28598d;
                            if (z3) {
                                itemBackground = ItemBackground.ALL_ROUNDED;
                            }
                            ItemBackground itemBackground10 = itemBackground;
                            if ((57344 & i6) != 16384) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            objU = i0Var.U();
                            if (z5) {
                                objU = new coil3.disk.a(aVar2, 12);
                                i0Var.t0(objU);
                            } else {
                                objU = new coil3.disk.a(aVar2, 12);
                                i0Var.t0(objU);
                            }
                            i0Var2 = i0Var;
                            in.swiggy.android.nux.fragments.b.k(qVar2, kVar2, itemBackground10, (Function1) objU, i0Var2, i6 & 126);
                            i0Var2.s(false);
                        } else {
                            i0Var2 = i0Var;
                            if (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.i) {
                                throw w.y(225943030, i0Var2, false);
                            }
                            i0Var2.j0(-1581392683);
                            in.swiggy.address.searchLocation.ui.common.h.c(androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), (in.swiggy.address.searchLocation.sources.data.i) jVar2, aVar2, i0Var2, (i6 & 112) | ((i6 >> 6) & 896));
                            i0Var2.s(false);
                        }
                    }
                }
                i0Var2 = i0Var;
            }
        } else {
            aVar2 = aVar;
            i0Var2.c0();
        }
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            final in.swiggy.address.searchLocation.sources.data.j jVar4 = jVar2;
            final in.swiggy.address.searchLocation.actionHandler.a aVar4 = aVar2;
            final boolean z12 = z3;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.searchLocation.ui.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    n.a(qVar, jVar4, i2, eVar, aVar4, z, z12, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final List list, final in.swiggy.address.searchLocation.actionHandler.a aVar, final String str, final boolean z, final in.swiggy.address.ui.addAddress.b bVar, final boolean z2, final boolean z3, final boolean z4, final in.swiggy.koordinates.core.e eVar, final boolean z5, final in.swiggy.address.searchLocation.sources.data.c cVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        boolean z6;
        long jK1;
        long jC;
        list.getClass();
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        cVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2025851496);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.i(aVar) ? 32 : 16) | (i0Var2.g(str) ? 256 : 128) | (i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(bVar) ? 16384 : 8192) | (i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.h(z3) ? 1048576 : 524288) | (i0Var2.h(z4) ? 8388608 : 4194304) | (i0Var2.i(eVar) ? 67108864 : 33554432) | (i0Var2.h(z5) ? 536870912 : 268435456);
        boolean z7 = true;
        if (i0Var2.Z(i3 & 1, ((i3 & 306783379) == 306783378 && ((i0Var2.g(cVar) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            final d0 d0VarA = g0.a(0, 0, i0Var2, 3);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU);
            }
            final kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
            final Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int iS = dVar.S(160.0f);
            int iS2 = dVar.S(170.0f);
            Integer numValueOf = Integer.valueOf(iS);
            Integer numValueOf2 = Integer.valueOf(iS2);
            boolean zI = i0Var2.i(context) | i0Var2.e(iS) | i0Var2.e(iS2);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new SearchLocationScreenKt$SearchLocationScreen$1$1(context, iS, iS2, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.i(numValueOf, numValueOf2, (Function2) objU2, i0Var2);
            final boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
            if (zF) {
                i0Var2.j0(1223146903);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                z6 = false;
                i0Var2.s(false);
                jK1 = wVar.K1();
                i0Var2.s(false);
            } else {
                z6 = false;
                i0Var2.j0(1223147757);
                i0Var2.s(false);
                jK1 = a0.f7009e;
            }
            long j2 = jK1;
            if (zF) {
                i0Var2.j0(1223150199);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(z6);
                long jK2 = wVar2.K1();
                i0Var2.s(z6);
                jC = jK2;
            } else {
                i0Var2.j0(1223150873);
                i0Var2.s(z6);
                jC = androidx.compose.ui.graphics.i0.c(4293980405L);
            }
            final m0 m0VarX = com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new a0(j2)), new Pair(Float.valueOf(0.09f), new a0(j2)), new Pair(Float.valueOf(0.28f), new a0(jC)), new Pair(Float.valueOf(1.0f), new a0(jC))});
            boolean zI2 = i0Var2.i(d0Var);
            if ((i3 & 112) != 32 && !i0Var2.i(aVar)) {
                z7 = false;
            }
            boolean zI3 = zI2 | z7 | i0Var2.i(context);
            Object objU3 = i0Var2.U();
            if (zI3 || objU3 == w0Var) {
                objU3 = new Function2() { // from class: in.swiggy.address.searchLocation.ui.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Lifecycle.Event event = (Lifecycle.Event) obj2;
                        ((LifecycleOwner) obj).getClass();
                        event.getClass();
                        if (event == Lifecycle.Event.ON_RESUME) {
                            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.internal.m.f88127a, null, new SearchLocationScreenKt$SearchLocationScreen$2$1$1(aVar, context, null), 2);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            in.swiggy.address.v5.utils.e.a(null, (Function2) objU3, i0Var2, 0);
            i0Var = i0Var2;
            z2.a(n2.f3607c, null, false, androidx.compose.runtime.internal.g.d(-1568389570, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.e
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    y yVar = (y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    int i4 = 0;
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z8 = androidx.compose.ui.unit.g.b(yVar.d(), 600.0f) >= 0;
                        float f2 = z8 ? 48.0f : 16.0f;
                        float f3 = z8 ? 48.0f : 12.0f;
                        androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(n2.f3607c, m0VarX, null, 6);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var3, 48);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarC);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function0);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.e(androidx.compose.ui.n.b, 1.0f), 2.0f);
                        in.swiggy.address.searchLocation.actionHandler.a aVar2 = aVar;
                        boolean zI4 = i0Var3.i(aVar2);
                        Object objU4 = i0Var3.U();
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zI4 || objU4 == w0Var2) {
                            objU4 = new SearchLocationScreenKt$SearchLocationScreen$3$1$1$1(0, aVar2, in.swiggy.address.searchLocation.actionHandler.a.class, "onBackPressed", "onBackPressed()V", 0);
                            i0Var3.t0(objU4);
                        }
                        Function0 function1 = (Function0) ((kotlin.reflect.f) objU4);
                        boolean zI5 = i0Var3.i(aVar2);
                        Object objU5 = i0Var3.U();
                        if (zI5 || objU5 == w0Var2) {
                            objU5 = new SearchLocationScreenKt$SearchLocationScreen$3$1$2$1(0, aVar2, in.swiggy.address.searchLocation.actionHandler.a.class, "onSearchClick", "onSearchClick()V", 0);
                            i0Var3.t0(objU5);
                        }
                        Function0 function2 = (Function0) ((kotlin.reflect.f) objU5);
                        boolean zI6 = i0Var3.i(aVar2);
                        Object objU6 = i0Var3.U();
                        if (zI6 || objU6 == w0Var2) {
                            objU6 = new SearchLocationScreenKt$SearchLocationScreen$3$1$3$1(1, aVar2, in.swiggy.address.searchLocation.actionHandler.a.class, "onSearch", "onSearch(Ljava/lang/String;)V", 0);
                            i0Var3.t0(objU6);
                        }
                        d0 d0Var2 = d0VarA;
                        boolean z9 = z3;
                        String str2 = str;
                        boolean z10 = z8;
                        in.swiggy.address.searchLocation.ui.common.h.a(qVarL, d0Var2, function1, z9, str2, z4, function2, (Function1) ((kotlin.reflect.f) objU6), z2, f2, f3, z10, i0Var3, 6);
                        androidx.compose.ui.q qVarE = n2.e(new r1(1.0f, true), 1.0f);
                        in.swiggy.koordinates.core.e eVar2 = eVar;
                        List list2 = list;
                        in.swiggy.address.ui.addAddress.b bVar2 = bVar;
                        n.c(qVarE, eVar2, d0Var2, list2, aVar2, bVar2, str2, cVar, z10, f2, i0Var3, 0);
                        i0Var3.s(true);
                        boolean zI7 = i0Var3.i(aVar2);
                        Object objU7 = i0Var3.U();
                        if (zI7 || objU7 == w0Var2) {
                            objU7 = new j(aVar2, 0);
                            i0Var3.t0(objU7);
                        }
                        Function0 function3 = (Function0) objU7;
                        boolean zI8 = i0Var3.i(aVar2);
                        Object objU8 = i0Var3.U();
                        if (zI8 || objU8 == w0Var2) {
                            objU8 = new j(aVar2, 1);
                            i0Var3.t0(objU8);
                        }
                        in.swiggy.android.widget.grid.meals.view.di.a.e(z, bVar2, function3, (Function0) objU8, i0Var3, 0);
                        androidx.compose.animation.o.d(z5, null, c0.e(null, 3), c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-1054002922, new k(zF, i4), i0Var3), i0Var3, 200064, 18);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 3078, 6);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(list, aVar, str, z, bVar, z2, z3, z4, eVar, z5, cVar, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r21v1, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r21v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r21v3, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    public static final void c(androidx.compose.ui.q qVar, final in.swiggy.koordinates.core.e eVar, d0 d0Var, List list, final in.swiggy.address.searchLocation.actionHandler.a aVar, final in.swiggy.address.ui.addAddress.b bVar, String str, final in.swiggy.address.searchLocation.sources.data.c cVar, final boolean z, final float f2, androidx.compose.runtime.m mVar, int i2) {
        ?? r21;
        String id;
        ?? arrayList;
        int i3;
        ?? r12 = (i0) mVar;
        r12.l0(1428770732);
        int i4 = i2 | (r12.g(qVar) ? 4 : 2) | (r12.i(eVar) ? 32 : 16) | (r12.g(d0Var) ? 256 : 128) | (r12.i(list) ? Barcode.FORMAT_PDF417 : 1024) | (r12.g(aVar) ? 16384 : 8192) | (r12.g(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (r12.g(str) ? 1048576 : 524288) | (r12.g(cVar) ? 8388608 : 4194304) | (r12.h(z) ? 67108864 : 33554432) | (r12.d(f2) ? 536870912 : 268435456);
        if (r12.Z(i4 & 1, (i4 & 306783379) != 306783378)) {
            h1 h1VarN = in.swiggy.android.nux.loginlimit.h.N(r12);
            int i5 = 2;
            boolean zH = ((i4 & 3670016) == 1048576) | r12.h(((Boolean) h1VarN.getValue()).booleanValue());
            Object objU = r12.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zH || objU == obj) {
                objU = t.h(new com.moengage.pushbase.internal.action.b(13, str, h1VarN));
                r12.t0(objU);
            }
            final y2 y2Var = (y2) objU;
            boolean zG = r12.g(list);
            Object objU2 = r12.U();
            if (zG || objU2 == obj) {
                list.getClass();
                HashSet hashSet = new HashSet(list.size() * 2);
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                int i6 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i7 = i6 + 1;
                    String str2 = null;
                    if (i6 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Iterator it2 = it;
                    in.swiggy.address.searchLocation.sources.data.j jVar = (in.swiggy.address.searchLocation.sources.data.j) next;
                    String str3 = jVar.f28596a;
                    if (jVar instanceof in.swiggy.address.searchLocation.sources.data.f) {
                        id = ((in.swiggy.address.searchLocation.sources.data.f) jVar).f28565c;
                    } else if (jVar instanceof in.swiggy.address.searchLocation.sources.data.g) {
                        id = ((in.swiggy.address.searchLocation.sources.data.g) jVar).f28575c.getPlaceId();
                    } else if (jVar instanceof in.swiggy.address.searchLocation.sources.data.h) {
                        in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar2 = ((in.swiggy.address.searchLocation.sources.data.h) jVar).f28583c;
                        String placeId = aVar2.getPlaceId();
                        id = placeId == null ? aVar2.getId() : placeId;
                    } else {
                        id = null;
                    }
                    if (id != null && !StringsKt.T(id)) {
                        str2 = id;
                    }
                    if (str2 == null) {
                        str2 = (String) jVar.b.getF87262a();
                    }
                    String strM = w.m(str3, ":", str2);
                    String str4 = strM;
                    int i8 = 1;
                    while (!hashSet.add(str4)) {
                        HashSet hashSet2 = hashSet;
                        String strI = androidx.compose.ui.unit.a.i(i8, strM, "~");
                        i8++;
                        str4 = strI;
                        hashSet = hashSet2;
                    }
                    arrayList2.add(new in.swiggy.address.searchLocation.sources.data.e(i6, jVar, str4));
                    hashSet = hashSet;
                    i6 = i7;
                    it = it2;
                }
                r12.t0(arrayList2);
                objU2 = arrayList2;
            }
            final List list3 = (List) objU2;
            int i9 = i4 & 234881024;
            boolean zG2 = r12.g(list3) | (i9 == 67108864);
            Object objU3 = r12.U();
            ?? r2 = objU3;
            if (zG2 || objU3 == obj) {
                if (z) {
                    arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < list3.size()) {
                        in.swiggy.address.searchLocation.sources.data.e eVar2 = (in.swiggy.address.searchLocation.sources.data.e) list3.get(i10);
                        in.swiggy.address.searchLocation.sources.data.j jVar2 = eVar2.b;
                        if ((jVar2 instanceof in.swiggy.address.searchLocation.sources.data.f) || (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.g) || (jVar2 instanceof in.swiggy.address.searchLocation.sources.data.h)) {
                            ArrayList arrayList3 = new ArrayList();
                            while (true) {
                                if (i10 < list3.size()) {
                                    in.swiggy.address.searchLocation.sources.data.j jVar3 = ((in.swiggy.address.searchLocation.sources.data.e) list3.get(i10)).b;
                                    if ((jVar3 instanceof in.swiggy.address.searchLocation.sources.data.f) || (jVar3 instanceof in.swiggy.address.searchLocation.sources.data.g) || (jVar3 instanceof in.swiggy.address.searchLocation.sources.data.h)) {
                                        i3 = i5;
                                        if (arrayList3.size() >= i3) {
                                            break;
                                        }
                                        arrayList3.add(list3.get(i10));
                                        i10++;
                                        i5 = i3;
                                    }
                                }
                                i3 = i5;
                                break;
                            }
                            arrayList.add(new o(arrayList3));
                            i5 = i3;
                        } else {
                            arrayList.add(new q(eVar2));
                            i10++;
                        }
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                ?? r3 = arrayList;
                r12.t0(r3);
                r2 = r3;
            }
            final List list4 = (List) r2;
            c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 120.0f, 7);
            boolean zG3 = r12.g(y2Var) | ((i4 & 1879048192) == 536870912) | ((i4 & 29360128) == 8388608) | ((i4 & 458752) == 131072) | (i9 == 67108864) | ((i4 & 57344) == 16384) | r12.i(list4) | r12.i(eVar) | r12.i(list3);
            Object objU4 = r12.U();
            if (zG3 || objU4 == obj) {
                Function1 function1 = new Function1() { // from class: in.swiggy.address.searchLocation.ui.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj2;
                        lVar.getClass();
                        final y2 y2Var2 = y2Var;
                        final float f3 = f2;
                        final in.swiggy.address.searchLocation.sources.data.c cVar2 = cVar;
                        final in.swiggy.address.ui.addAddress.b bVar2 = bVar;
                        final boolean z2 = z;
                        final in.swiggy.address.searchLocation.actionHandler.a aVar3 = aVar;
                        androidx.compose.foundation.lazy.l.m(lVar, null, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.b
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                ((androidx.compose.foundation.lazy.d) obj3).getClass();
                                i0 i0Var = (i0) mVar2;
                                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    Boolean bool = (Boolean) y2Var2.getValue();
                                    bool.getClass();
                                    final float f4 = f3;
                                    final in.swiggy.address.searchLocation.sources.data.c cVar3 = cVar2;
                                    final in.swiggy.address.ui.addAddress.b bVar3 = bVar2;
                                    final boolean z3 = z2;
                                    final in.swiggy.address.searchLocation.actionHandler.a aVar4 = aVar3;
                                    androidx.compose.animation.f.b(bool, null, null, null, null, null, androidx.compose.runtime.internal.g.d(-442069676, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.searchLocation.ui.g
                                        @Override // kotlin.jvm.functions.d
                                        public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                            boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj8;
                                            ((Integer) obj9).getClass();
                                            ((androidx.compose.animation.h) obj6).getClass();
                                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                            if (zBooleanValue) {
                                                i0 i0Var2 = (i0) mVar3;
                                                i0Var2.j0(-1327941151);
                                                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                                                in.swiggy.address.searchLocation.actionHandler.a aVar5 = aVar4;
                                                boolean zI = i0Var2.i(aVar5);
                                                Object objU5 = i0Var2.U();
                                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                                if (zI || objU5 == w0Var) {
                                                    SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$1$1 searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$1$1 = new SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$1$1(0, aVar5, in.swiggy.address.searchLocation.actionHandler.a.class, "onUseCurrentLocationClick", "onUseCurrentLocationClick()V", 0);
                                                    i0Var2.t0(searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$1$1);
                                                    objU5 = searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$1$1;
                                                }
                                                Function0 function0 = (Function0) ((kotlin.reflect.f) objU5);
                                                boolean zI2 = i0Var2.i(aVar5);
                                                Object objU6 = i0Var2.U();
                                                if (zI2 || objU6 == w0Var) {
                                                    SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$2$1 searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$2$1 = new SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$2$1(0, aVar5, in.swiggy.address.searchLocation.actionHandler.a.class, "onAddAddressClick", "onAddAddressClick()V", 0);
                                                    i0Var2.t0(searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$2$1);
                                                    objU6 = searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$2$1;
                                                }
                                                Function0 function2 = (Function0) ((kotlin.reflect.f) objU6);
                                                boolean zI3 = i0Var2.i(aVar5);
                                                Object objU7 = i0Var2.U();
                                                if (zI3 || objU7 == w0Var) {
                                                    SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1 searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1 = new SearchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1(0, aVar5, in.swiggy.address.searchLocation.actionHandler.a.class, "onRequestAddressClick", "onRequestAddressClick()V", 0);
                                                    i0Var2.t0(searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1);
                                                    objU7 = searchLocationScreenKt$SearchLocationScreenListing$1$1$1$1$3$1;
                                                }
                                                in.swiggy.address.searchLocation.ui.headerButton.h.c(qVarM, cVar3, bVar3, z3, function0, function2, (Function0) ((kotlin.reflect.f) objU7), i0Var2, 0);
                                                i0Var2.s(false);
                                            } else {
                                                i0 i0Var3 = (i0) mVar3;
                                                i0Var3.j0(-1327271086);
                                                n1.a(i0Var3, n2.e(n2.g(nVar, 1.0f), 1.0f));
                                                i0Var3.s(false);
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, i0Var), i0Var, 1572864, 62);
                                } else {
                                    i0Var.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, -1570129609), 3);
                        in.swiggy.koordinates.core.e eVar3 = eVar;
                        if (z2) {
                            com.mixpanel.android.sessionreplay.models.a aVar4 = new com.mixpanel.android.sessionreplay.models.a(16);
                            com.mixpanel.android.sessionreplay.models.a aVar5 = new com.mixpanel.android.sessionreplay.models.a(17);
                            List list5 = list4;
                            lVar.n(list5.size(), new s0(5, aVar4, list5), new s0(6, aVar5, list5), new androidx.compose.runtime.internal.f(new m(list5, f3, eVar3, aVar3, y2Var2, 0), true, 802480018));
                        } else {
                            com.mixpanel.android.sessionreplay.models.a aVar6 = new com.mixpanel.android.sessionreplay.models.a(18);
                            com.mixpanel.android.sessionreplay.models.a aVar7 = new com.mixpanel.android.sessionreplay.models.a(19);
                            List list6 = list3;
                            lVar.n(list6.size(), new s0(7, aVar6, list6), new s0(8, aVar7, list6), new androidx.compose.runtime.internal.f(new m(list6, f3, eVar3, aVar3, y2Var2, 1), true, 802480018));
                        }
                        return Unit.f87273a;
                    }
                };
                r12.t0(function1);
                objU4 = function1;
            }
            ?? r22 = r12;
            androidx.compose.foundation.lazy.s.a(qVar, d0Var, c2VarC, null, null, null, false, null, (Function1) objU4, r22, (i4 & 14) | 384 | ((i4 >> 3) & 112), 504);
            r21 = r22;
        } else {
            ?? r23 = r12;
            r23.c0();
            r21 = r23;
        }
        y1 y1VarW = r21.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.staggeredgrid.b(qVar, eVar, d0Var, list, aVar, bVar, str, cVar, z, f2, i2);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, o oVar, in.swiggy.koordinates.core.e eVar, in.swiggy.address.searchLocation.actionHandler.a aVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        ArrayList arrayList = oVar.f28857a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1949475735);
        in.swiggy.koordinates.core.e eVar2 = eVar;
        boolean z2 = z;
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.i(oVar) ? 32 : 16) | (i0Var.i(eVar2) ? 256 : 128) | (i0Var.g(aVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1432581614);
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                nVar = androidx.compose.ui.n.b;
                if (!zHasNext) {
                    break;
                }
                in.swiggy.address.searchLocation.sources.data.e eVar3 = (in.swiggy.address.searchLocation.sources.data.e) it.next();
                int i4 = i3 << 3;
                a(j2.a(nVar, 1.0f), eVar3.b, eVar3.f28563a, eVar2, aVar, z2, true, i0Var, (i4 & 7168) | 1572864 | (57344 & i4) | (i4 & 458752), 0);
                eVar2 = eVar;
                z2 = z;
            }
            i0Var.s(false);
            i0Var.j0(-1432568354);
            int size = 2 - arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                n1.a(i0Var, j2.a(nVar, 1.0f));
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(qVar, oVar, eVar, aVar, z, i2, 2);
        }
    }
}
