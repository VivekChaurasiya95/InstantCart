package in.swiggy.android.widget.stacked.widget.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.camera.core.b0;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.r1;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.o1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.p1;
import androidx.compose.material.q1;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.m0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.compose.t0;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.android.widget.stacked.widget.compose.kit.StackedTabLoadState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f78557a = i0.c(4293519851L);
    public static final long b = i0.c(4294112247L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f78558c = 0;

    public static final void a(in.swiggy.android.widget.stacked.widget.compose.kit.q qVar, String str, y yVar, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.compose.factory.a aVar2;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2023487547);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            aVar2 = aVar;
            i3 |= i0Var.i(aVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            aVar2 = aVar;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            a0 a0VarZ = z(qVar.f78502j);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.w(n2.e(androidx.compose.ui.n.b, 1.0f), null, 3), androidx.compose.foundation.shape.g.b(qVar.p)), a0VarZ != null ? a0VarZ.f7017a : b, i0.b), qVar.f78504l, qVar.f78505m, qVar.n, qVar.o);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            if (qVar.f78498f) {
                i0Var.j0(219950271);
                kotlinx.collections.immutable.b bVar = qVar.f78496d;
                long jY = y(qVar.f78501i, i0Var);
                int i4 = i3 & 896;
                boolean z2 = i4 == 256;
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z2 || objU == w0Var) {
                    objU = new in.swiggy.android.widget.dish.compose.a(yVar, 24);
                    i0Var.t0(objU);
                }
                Function1 function1 = (Function1) objU;
                boolean z3 = i4 == 256;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.dish.compose.a(yVar, 25);
                    i0Var.t0(objU2);
                }
                z = true;
                r(bVar, str, jY, function1, (Function1) objU2, i0Var, i3 & 112);
            } else {
                z = true;
                i0Var.j0(206243187);
            }
            i0Var.s(false);
            k(qVar, str, yVar, aVar2, null, i0Var, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168));
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(qVar, str, yVar, aVar, i2, 27);
        }
    }

    public static final void b(String str, int i2, BusinessLine businessLine, ImageBucket imageBucket, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        ImageBucket imageBucket2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2008374627);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(businessLine.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.e(imageBucket.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            float f2 = i2;
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(f2);
            imageBucket2 = imageBucket;
            coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(iS, iS, 224, businessLine, str, true, false, false, false), imageBucket2, i0Var, (i4 >> 6) & 112), null, n2.o(qVar, f2), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
        } else {
            imageBucket2 = imageBucket;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(str, i2, businessLine, imageBucket2, qVar, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, TextStyleV2 textStyleV2, TextColor textColor, boolean z, androidx.compose.ui.q qVar, int i2, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        androidx.compose.ui.q qVar2;
        int i6;
        int i7;
        int i8;
        boolean z2;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        boolean z3;
        androidx.compose.ui.q qVar4;
        int i9;
        int i10;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(130288093);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i11 = i4 & 16;
        if (i11 == 0) {
            if ((i3 & 24576) == 0) {
                qVar2 = qVar;
                i5 |= i0Var.g(qVar2) ? 16384 : 8192;
            }
            if ((196608 & i3) == 0) {
                if (i0Var.e(1)) {
                    i10 = 131072;
                } else {
                    i10 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i10;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                if ((1572864 & i3) == 0) {
                    i7 = i2;
                    if (i0Var.e(i7)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i5 |= i8;
                }
                if ((599187 & i5) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i0Var.Z(i5 & 1, z2)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                        z3 = false;
                    } else {
                        z3 = false;
                        qVar4 = qVar2;
                    }
                    if (i6 != 0) {
                        i9 = 1;
                    } else {
                        i9 = i7;
                    }
                    if (z) {
                        i0Var.j0(-1237587629);
                        int i12 = i5 & 1022;
                        int i13 = i5 >> 3;
                        com.facebook.appevents.codeless.i.d(str, textStyleV2, textColor, qVar4, 1, i9, null, i0Var, (57344 & i13) | i12 | (i13 & 7168) | (i13 & 458752), 192);
                        i0Var.s(z3);
                    } else {
                        i0Var.j0(-1237341985);
                        int i14 = i5 >> 3;
                        int i15 = i9;
                        x.g(str, textStyleV2, textColor, qVar4, 1, null, i15, false, null, false, null, null, null, i0Var, (57344 & i14) | (i5 & 1022) | (i14 & 7168) | (i5 & 3670016), 0, 8096);
                        i9 = i15;
                        i0Var = i0Var;
                        i0Var.s(z3);
                    }
                    qVar3 = qVar4;
                    i7 = i9;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.compose.instamart.error.g(str, textStyleV2, textColor, z, qVar3, i7, i3, i4);
                }
            }
            i5 |= 1572864;
            i7 = i2;
            if ((599187 & i5) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i5 & 1, z2)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                    z3 = false;
                } else {
                    z3 = false;
                    qVar4 = qVar2;
                }
                if (i6 != 0) {
                    i9 = 1;
                } else {
                    i9 = i7;
                }
                if (z) {
                    i0Var.j0(-1237587629);
                    int i16 = i5 & 1022;
                    int i17 = i5 >> 3;
                    com.facebook.appevents.codeless.i.d(str, textStyleV2, textColor, qVar4, 1, i9, null, i0Var, (57344 & i17) | i16 | (i17 & 7168) | (i17 & 458752), 192);
                    i0Var.s(z3);
                } else {
                    i0Var.j0(-1237341985);
                    int i18 = i5 >> 3;
                    int i19 = i9;
                    x.g(str, textStyleV2, textColor, qVar4, 1, null, i19, false, null, false, null, null, null, i0Var, (57344 & i18) | (i5 & 1022) | (i18 & 7168) | (i5 & 3670016), 0, 8096);
                    i9 = i19;
                    i0Var = i0Var;
                    i0Var.s(z3);
                }
                qVar3 = qVar4;
                i7 = i9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.compose.instamart.error.g(str, textStyleV2, textColor, z, qVar3, i7, i3, i4);
            }
        }
        i5 |= 24576;
        qVar2 = qVar;
        if ((196608 & i3) == 0) {
            if (i0Var.e(1)) {
                i10 = 131072;
            } else {
                i10 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i10;
        }
        i6 = i4 & 64;
        if (i6 != 0) {
            if ((1572864 & i3) == 0) {
                i7 = i2;
                if (i0Var.e(i7)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i5 |= i8;
            }
            if ((599187 & i5) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i5 & 1, z2)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                    z3 = false;
                } else {
                    z3 = false;
                    qVar4 = qVar2;
                }
                if (i6 != 0) {
                    i9 = 1;
                } else {
                    i9 = i7;
                }
                if (z) {
                    i0Var.j0(-1237587629);
                    int i110 = i5 & 1022;
                    int i111 = i5 >> 3;
                    com.facebook.appevents.codeless.i.d(str, textStyleV2, textColor, qVar4, 1, i9, null, i0Var, (57344 & i111) | i110 | (i111 & 7168) | (i111 & 458752), 192);
                    i0Var.s(z3);
                } else {
                    i0Var.j0(-1237341985);
                    int i112 = i5 >> 3;
                    int i113 = i9;
                    x.g(str, textStyleV2, textColor, qVar4, 1, null, i113, false, null, false, null, null, null, i0Var, (57344 & i112) | (i5 & 1022) | (i112 & 7168) | (i5 & 3670016), 0, 8096);
                    i9 = i113;
                    i0Var = i0Var;
                    i0Var.s(z3);
                }
                qVar3 = qVar4;
                i7 = i9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.compose.instamart.error.g(str, textStyleV2, textColor, z, qVar3, i7, i3, i4);
            }
        }
        i5 |= 1572864;
        i7 = i2;
        if ((599187 & i5) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i5 & 1, z2)) {
            if (i11 != 0) {
                qVar4 = androidx.compose.ui.n.b;
                z3 = false;
            } else {
                z3 = false;
                qVar4 = qVar2;
            }
            if (i6 != 0) {
                i9 = 1;
            } else {
                i9 = i7;
            }
            if (z) {
                i0Var.j0(-1237587629);
                int i114 = i5 & 1022;
                int i115 = i5 >> 3;
                com.facebook.appevents.codeless.i.d(str, textStyleV2, textColor, qVar4, 1, i9, null, i0Var, (57344 & i115) | i114 | (i115 & 7168) | (i115 & 458752), 192);
                i0Var.s(z3);
            } else {
                i0Var.j0(-1237341985);
                int i116 = i5 >> 3;
                int i117 = i9;
                x.g(str, textStyleV2, textColor, qVar4, 1, null, i117, false, null, false, null, null, null, i0Var, (57344 & i116) | (i5 & 1022) | (i116 & 7168) | (i5 & 3670016), 0, 8096);
                i9 = i117;
                i0Var = i0Var;
                i0Var.s(z3);
            }
            qVar3 = qVar4;
            i7 = i9;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.error.g(str, textStyleV2, textColor, z, qVar3, i7, i3, i4);
        }
    }

    public static final void d(in.swiggy.android.widget.stacked.widget.compose.kit.e eVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(221445910);
        int i4 = (i0Var.g(eVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(androidx.compose.ui.n.b, 1.0f)), i0Var, 468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.d(qVarI, wVar.l1(), i0.b), function0), 16.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i3 = 1;
            x.g(eVar.f78445a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(eVar, function0, i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r14v3, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r14v5, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3, types: [androidx.compose.runtime.m] */
    public static final void e(in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        ?? r14;
        boolean z3;
        ?? r15;
        float f2;
        boolean z4;
        ?? r16;
        String str = gVar.o;
        function0.getClass();
        ?? r17 = (androidx.compose.runtime.i0) mVar;
        r17.l0(-743805725);
        int i3 = i2 | (r17.g(gVar) ? 4 : 2) | (r17.h(z) ? 32 : 16) | (r17.i(function0) ? 256 : 128) | (r17.g(qVar) ? Barcode.FORMAT_PDF417 : 1024) | (r17.h(z2) ? 16384 : 8192);
        if (r17.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) r17.k(i1.f8066h);
            boolean zG = r17.g(dVar);
            Object objU = r17.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = Integer.valueOf(dVar.S(28.0f));
                r17.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            boolean zG2 = r17.g(str) | r17.e(iIntValue);
            Object objU2 = r17.U();
            if (zG2 || objU2 == obj) {
                if (str != null) {
                    z3 = false;
                    objU2 = in.swiggy.android.widget.compose.kit.r.a(iIntValue, iIntValue, 248, null, str, false, false, false, false);
                } else {
                    z3 = false;
                    objU2 = null;
                }
                r17.t0(objU2);
                r15 = z3;
            } else {
                r15 = 0;
            }
            String str2 = (String) objU2;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(r17, in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_border_selected);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(r17, in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_border_unselected);
            long jN3 = in.swiggy.android.widget.griddishfirst.view.di.a.n(r17, in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_image_card_gradient);
            r17.j0(468356887);
            w wVar = (w) r17.k(in.swiggy.android.dls.compose.theme.i0.b);
            r17.s(r15);
            long jQ1 = wVar.Q1();
            if (!z) {
                jN = jN2;
            }
            y2 y2VarA = o1.a(jN, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, r15, null, 6), "squareTabBorder", r17, 432, 8);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            TextColor textColor = z ? gVar.f78466d : gVar.f78467e;
            TextStyleV2 textStyleV2 = z ? gVar.f78468f : gVar.f78469g;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(qVar, fVarB).then(z ? androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new a0(a0.f7009e), new a0(jN3)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), fVarB, 4) : androidx.compose.foundation.p.d(nVar, jQ1, fVarB)), 1.0f, ((a0) y2VarA.getValue()).f7017a, fVarB), function0);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r17, 48);
            int iHashCode = Long.hashCode(r17.T);
            androidx.compose.runtime.internal.k kVarM = r17.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r17, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            r17.n0();
            if (r17.S) {
                r17.l(function1);
            } else {
                r17.w0();
            }
            androidx.compose.runtime.j.r(r17, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r17, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r17, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r17, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r17, qVarD, androidx.compose.ui.node.f.f7794d);
            if (str2 == null || StringsKt.T(str2)) {
                f2 = 8.0f;
                z4 = false;
                r17.j0(-1624355261);
                r16 = r17;
            } else {
                r17.j0(-1569025376);
                f2 = 8.0f;
                coil.compose.l.a(str2, null, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.k(n2.o(nVar, 28.0f), 4.0f), androidx.compose.foundation.shape.g.b(4.0f)), null, null, androidx.compose.ui.layout.o.f7679a, null, r17, 1572912, 952);
                r16 = r17;
                z4 = false;
            }
            r16.s(z4);
            ?? r18 = r16;
            c(gVar.b, textStyleV2, textColor, z2, n2.u(0.0f, 142.0f, 1, androidx.compose.foundation.layout.k.n(nVar, f2, 10.0f, f2, 10.0f)), 2, r18, ((i3 >> 3) & 7168) | 1769472, 0);
            ?? r19 = r18;
            r19.s(true);
            r14 = r19;
        } else {
            r17.c0();
            r14 = r17;
        }
        y1 y1VarW = r14.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.x(gVar, z, function0, qVar, z2, i2);
        }
    }

    public static final void f(List list, String str, Function1 function1, Function1 function2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        str.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-541051381);
        int i3 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                } else if (Intrinsics.e(((in.swiggy.android.widget.stacked.widget.compose.kit.g) it.next()).f78464a, str)) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                i4 = 0;
            }
            Integer numValueOf = Integer.valueOf(i4);
            Integer numValueOf2 = Integer.valueOf(list.size());
            boolean zI = i0Var.i(list) | i0Var.g(d0VarA) | i0Var.e(i4);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new StackedWidgetContentKt$StackedImageSquareTabsRow$1$1(list, d0VarA, i4, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.i(numValueOf, numValueOf2, (Function2) objU, i0Var);
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new c0(false));
            boolean zI2 = i0Var.i(list) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                androidx.navigation.internal.f fVar = new androidx.navigation.internal.f(list, str, function2, function1, z, 8);
                i0Var.t0(fVar);
                objU2 = fVar;
            }
            androidx.compose.foundation.lazy.s.c(qVarE, d0VarA, c2VarC, hVar, null, null, false, null, (Function1) objU2, i0Var, 24582, 488);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(list, str, function1, function2, z, i2, 13);
        }
    }

    public static final void g(in.swiggy.android.widget.stacked.widget.compose.kit.e eVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        long jX;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-411582539);
        int i4 = i2 | (i0Var.g(eVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            a0 a0VarZ = z(eVar.f78448e);
            if (a0VarZ == null) {
                i0Var.j0(-393823073);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jX = wVar.X();
                i0Var.s(false);
            } else {
                i0Var.j0(-393825181);
                i0Var.s(false);
                jX = a0VarZ.f7017a;
            }
            IconColor iconColor = eVar.f78450g;
            if (iconColor == null) {
                iconColor = IconColor.TEXT_COLOR_BUTTON_SECONDARY;
            }
            IconColor iconColor2 = iconColor;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), androidx.compose.foundation.shape.g.b(12.0f)), jX, i0.b), function0), 14.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            x.g(eVar.f78445a, TextStyleV2.BODY1_NEUTRAL_BOLD, eVar.f78449f, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar;
            }
            i3 = 2;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n1.h(6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), iconColor2, false, i0Var, 432, 16);
            in.swiggy.android.dls.icon.compose.b bVar2 = androidx.transition.h.f12101d;
            if (bVar2 == null) {
                bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar2;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, null, iconColor2, false, i0Var, 48, 20);
            a1.x(i0Var, true, true, true);
        } else {
            i3 = 2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(eVar, function0, i2, i3);
        }
    }

    public static final void h(in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        boolean z3;
        int i5;
        androidx.compose.runtime.i0 i0Var;
        boolean z4;
        boolean z5;
        androidx.compose.ui.q qVar3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(2074918398);
        int i6 = i2 | (i0Var2.g(gVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128);
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 = i6 | 3072;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i6 | (i0Var2.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024);
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            i5 = i4 | 24576;
            z3 = z2;
        } else {
            z3 = z2;
            i5 = i4 | (i0Var2.h(z3) ? 16384 : 8192);
        }
        if (i0Var2.Z(i5 & 1, (i5 & 9363) != 9362)) {
            androidx.compose.ui.q qVarE = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVar4 = i7 != 0 ? qVarE : qVar2;
            boolean z6 = i8 != 0 ? false : z3;
            TextColor textColor = gVar.f78475m;
            boolean z7 = gVar.f78472j;
            long jY = y(textColor, i0Var2);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(30.0f);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(z7 ? 11.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.c(n2.g(qVar4, z7 ? 40.0f : 30.0f).then(z ? androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarE, fVarB), jY, fVarB) : qVarE), function0));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z7) {
                i0Var2.j0(1896176514);
                i(gVar, z, z6, i0Var2, ((i5 >> 6) & 896) | (i5 & 126));
                i0Var2.s(false);
                i0Var = i0Var2;
                qVar3 = qVar4;
                z5 = z6;
            } else {
                i0Var2.j0(1896371845);
                String str = gVar.b;
                TextStyleV2 textStyleV2 = z ? gVar.f78468f : gVar.f78469g;
                TextColor textColor2 = z ? gVar.f78466d : gVar.f78467e;
                if (z6) {
                    qVarE = n2.e(qVarE, 1.0f);
                }
                z5 = z6;
                qVar3 = qVar4;
                x.g(str, textStyleV2, textColor2, qVarE, 1, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8064);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            i0Var.s(true);
            qVar2 = qVar3;
            z4 = z5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.e(gVar, z, function0, qVar2, z4, i2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static final void i(in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Function1 function1;
        androidx.compose.ui.n nVar;
        Function0 function0;
        Function2 function2;
        ?? r4;
        androidx.compose.runtime.i0 i0Var2;
        in.swiggy.android.widget.stacked.widget.compose.kit.g gVar2 = gVar;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1044832475);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(gVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.h(z2) ? 256 : 128;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
            boolean zG = i0Var3.g(dVar);
            Object objU = i0Var3.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = Integer.valueOf(dVar.S(30.0f));
                i0Var3.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            String str = z ? gVar2.f78473k : gVar2.f78474l;
            boolean zG2 = i0Var3.g(str) | i0Var3.e(iIntValue);
            Object objU2 = i0Var3.U();
            if (zG2 || objU2 == obj) {
                objU2 = str != null ? in.swiggy.android.widget.compose.kit.r.a(iIntValue, iIntValue, 248, null, str, false, false, false, false) : null;
                i0Var3.t0(objU2);
            }
            String str2 = (String) objU2;
            TextColor textColor = z ? gVar2.f78466d : gVar2.f78467e;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = z2 ? n2.e(nVar2, 1.0f) : nVar2;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(1.0f, true, new b0(androidx.compose.ui.b.n, 5)), androidx.compose.ui.b.f6888k, i0Var3, 54);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function3);
            } else {
                i0Var3.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function8);
            if (str2 != null) {
                i0Var3.j0(1142322919);
                function1 = function7;
                nVar = nVar2;
                function2 = function4;
                function0 = function3;
                r4 = 0;
                coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(str2, ImageBucket.MODERATE_HIGH, i0Var3, 48), null, n2.o(nVar2, 30.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var3, 1573296, 952);
            } else {
                function1 = function7;
                nVar = nVar2;
                function0 = function3;
                function2 = function4;
                r4 = 0;
                i0Var3.j0(1091854795);
            }
            i0Var3.s(r4);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, r4);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, nVar);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var3, function6, i0Var3, function1);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function8);
            gVar2 = gVar;
            TextColor textColor2 = textColor;
            x.g(gVar2.b, z ? gVar2.f78468f : gVar2.f78469g, textColor2, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8104);
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            String str3 = gVar2.f78465c;
            String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            if (str4 == null) {
                i0Var4.j0(-558125798);
                i0Var2 = i0Var4;
            } else {
                i0Var4.j0(-558125797);
                x.g(str4, z ? gVar2.f78470h : gVar2.f78471i, textColor2, null, 1, null, 2, false, null, false, null, null, null, i0Var4, 1597440, 0, 8104);
                i0Var2 = i0Var4;
            }
            i0Var2.s(r4);
            i0Var2.s(true);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.h(i2, 2, gVar2, z, z2);
        }
    }

    public static final void j(final in.swiggy.android.widget.stacked.widget.compose.kit.c cVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-652480068);
        int i3 = (i0Var.g(cVar) ? 4 : 2) | i2;
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            if (cVar.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(cVar, i2, i4) { // from class: in.swiggy.android.widget.stacked.widget.compose.f

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f78350a;
                        public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.c b;

                        {
                            this.f78350a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f78350a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    v.j(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    v.j(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                a0 a0VarZ = z(cVar.f78428a);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.n(n2.e(androidx.compose.ui.n.b, 1.0f), cVar.f78429c, cVar.f78430d, cVar.f78431e, cVar.f78432f), cVar.b), a0VarZ != null ? a0VarZ.f7017a : a0.f7014j, i0.b), i0Var, 0);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(cVar, i2, i5) { // from class: in.swiggy.android.widget.stacked.widget.compose.f

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78350a;
                public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.c b;

                {
                    this.f78350a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f78350a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            v.j(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            v.j(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void k(in.swiggy.android.widget.stacked.widget.compose.kit.q qVar, String str, y yVar, in.swiggy.android.widget.compose.factory.a aVar, Float f2, androidx.compose.runtime.m mVar, int i2) {
        Float f3 = f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-246516335);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(f3) ? 16384 : 8192;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            kotlinx.collections.immutable.e eVar = qVar.f78500h;
            kotlinx.collections.immutable.e eVar2 = qVar.C;
            in.swiggy.android.widget.stacked.widget.compose.kit.d dVar = (in.swiggy.android.widget.stacked.widget.compose.kit.d) eVar.get(str);
            StackedTabLoadState stackedTabLoadState = (StackedTabLoadState) qVar.B.get(str);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (dVar != null) {
                i0Var.j0(426291717);
                q(qVar.f78495c, dVar, aVar, qVar.z, f2, i0Var, ((i4 >> 3) & 896) | (57344 & i4));
                f3 = f2;
                in.swiggy.android.widget.stacked.widget.compose.kit.e eVar3 = dVar.p;
                if (eVar3 == null) {
                    i0Var.j0(426597004);
                } else {
                    i0Var.j0(426597005);
                    boolean zG = ((i4 & 896) == 256) | i0Var.g(dVar);
                    Object objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new in.swiggy.android.widget.menu.filter.badge.compose.b(17, yVar, dVar);
                        i0Var.t0(objU);
                    }
                    n(eVar3, (Function0) objU, i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(false);
            } else {
                StackedTabLoadState stackedTabLoadState2 = StackedTabLoadState.LOADING;
                if (stackedTabLoadState == stackedTabLoadState2 && eVar2.get(str) != null) {
                    i0Var.j0(426984505);
                    androidx.transition.o.f((in.swiggy.android.widget.stacked.widget.compose.kit.a) p0.d(eVar2, str), i0Var, 0);
                    i0Var.s(false);
                } else if (stackedTabLoadState == stackedTabLoadState2) {
                    i0Var.j0(427185633);
                    p(f3, i0Var, (i4 >> 12) & 14);
                    i0Var.s(false);
                } else {
                    if (stackedTabLoadState == StackedTabLoadState.ERROR && qVar.D) {
                        i0Var.j0(427355420);
                        boolean z = ((i4 & 896) == 256) | ((i4 & 112) == 32);
                        Object objU2 = i0Var.U();
                        if (z || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.widget.deal.and.offer.compose.i(yVar, str, 4);
                            i0Var.t0(objU2);
                        }
                        in.swiggy.android.widget.list.label.di.a.c((Function0) objU2, i0Var, 0);
                    } else {
                        i0Var.j0(402083569);
                    }
                    i0Var.s(false);
                }
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(qVar, str, yVar, aVar, f3, i2, 24);
        }
    }

    public static final void l(h0 h0Var, float f2, float f3, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVarN;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(443434455);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new y(h0Var.t, h0Var.f69898k, h0Var.f69899l, 2);
                i0Var.t0(objU);
            }
            y yVar = (y) objU;
            androidx.compose.ui.unit.g gVar = Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()).m(), l2.b) ? null : new androidx.compose.ui.unit.g(x((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), f2, f3));
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            androidx.compose.foundation.layout.b bVar = com.moengage.core.internal.utils.a.q(i0Var).f3697f;
            float f4 = bVar.e().b;
            boolean z2 = i4 == 4;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new int[4];
                i0Var.t0(objU2);
            }
            int[] iArr = (int[]) objU2;
            boolean zD = (i4 == 4) | i0Var.d(f4) | i0Var.i(iArr);
            Object objU3 = i0Var.U();
            if (zD || objU3 == w0Var) {
                objU3 = new t0(f4, iArr, h0Var, 1);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = j1.b(qVarC, (Function1) objU3).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, null, 7));
            if (gVar == null || (qVarN = n2.n(qVarC, gVar.f8729a)) == null) {
                qVarN = qVarC;
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarN);
            if (((Boolean) i0Var.k(in.swiggy.android.widget.compose.kit.l.f69923a)).booleanValue()) {
                qVarC = n2.c(qVarC, 1.0f);
            }
            androidx.compose.ui.q qVarThen3 = qVarThen2.then(qVarC);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen3);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            aVar.b((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()).a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), new k0(null, null, 31), yVar, i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.b(h0Var, f2, f3, aVar, i2, 2);
        }
    }

    public static final void m(final List list, final float f2, final float f3, final float f4, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.ui.q qVarN;
        kotlinx.coroutines.flow.p0 p0Var;
        in.swiggy.android.widget.compose.kit.c2 c2Var;
        float f5 = f2;
        float f6 = f3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2087178787);
        in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
        int i3 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.d(f5) ? 32 : 16) | (i0Var.d(f6) ? 256 : 128) | (i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(aVar2) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            h0 h0Var = (h0) CollectionsKt.firstOrNull(list);
            androidx.compose.ui.unit.g gVar = null;
            if (h0Var != null && (p0Var = h0Var.f69889a) != null && (c2Var = (in.swiggy.android.widget.compose.kit.c2) p0Var.getValue()) != null && !Intrinsics.e(c2Var.m(), l2.b)) {
                gVar = new androidx.compose.ui.unit.g(x(c2Var, f5, f6));
            }
            androidx.compose.ui.q qVar2 = androidx.compose.ui.n.b;
            if (gVar != null && (qVarN = n2.n(qVar2, gVar.f8729a)) != null) {
                qVar2 = qVarN;
            }
            androidx.compose.ui.q qVarThen = qVar2.then(qVar);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(f4, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            i0Var.j0(974158025);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                l((h0) it.next(), f5, f6, aVar2, i0Var, (i3 & 1008) | ((i3 >> 3) & 7168));
                f5 = f2;
                f6 = f3;
                aVar2 = aVar;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(list, f2, f3, f4, aVar, qVar, i2) { // from class: in.swiggy.android.widget.stacked.widget.compose.p

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f78535a;
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f78536c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f78537d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f78538e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f78539f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    v.m(this.f78535a, this.b, this.f78536c, this.f78537d, this.f78538e, this.f78539f, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void n(in.swiggy.android.widget.stacked.widget.compose.kit.e eVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-728718892);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, eVar.f78451h, 7);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.widget.stacked.widget.compose.kit.c cVar = eVar.b;
            if (cVar == null) {
                i0Var.j0(-1329261817);
            } else {
                i0Var.j0(-1329261816);
                j(cVar, i0Var, 0);
            }
            i0Var.s(false);
            int i4 = u.b[eVar.f78447d.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-597065518);
                g(eVar, function0, i0Var, i3 & 126);
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw defpackage.w.y(-597067374, i0Var, false);
                }
                i0Var.j0(-597062579);
                d(eVar, function0, i0Var, i3 & 126);
                i0Var.s(false);
            }
            in.swiggy.android.widget.stacked.widget.compose.kit.c cVar2 = eVar.f78446c;
            if (cVar2 == null) {
                i0Var.j0(-1328985049);
            } else {
                i0Var.j0(-1328985048);
                j(cVar2, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(eVar, function0, i2, 0);
        }
    }

    public static final void o(in.swiggy.android.widget.stacked.widget.compose.kit.f fVar, BusinessLine businessLine, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.f fVar2;
        Function2 function2;
        Function1 function1;
        Function2 function3;
        boolean z;
        String str = fVar.b;
        androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2103175630);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(businessLine.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            float f2 = fVar.f78455e;
            String str2 = fVar.f78453c;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, f2, fVar.f78456f, fVar.f78457g, fVar.f78458h);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            int i4 = i3;
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar5 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar5, fVar4, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.foundation.layout.r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function9, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            Function0 function10 = function4;
            Function2 function11 = function6;
            Function2 function12 = function5;
            x.g(fVar.f78452a, fVar.f78461k, fVar.f78459i, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
            i0Var = i0Var;
            if (StringsKt.T(str) && (str2 == null || StringsKt.T(str2))) {
                i0Var.j0(1447240800);
                i0Var.s(false);
                function3 = function9;
                function10 = function10;
                function12 = function12;
                function11 = function11;
                fVar2 = fVar5;
                nVar = nVar2;
                function2 = function7;
                function1 = function8;
                z = true;
            } else {
                i0Var.j0(1466279357);
                nVar = nVar2;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fVar.f78463m, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                fVar2 = fVar5;
                i2 i2VarA2 = g2.a(fVar2, fVar3, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function10);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function12);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function11);
                function2 = function7;
                function1 = function8;
                androidx.activity.a.u(iHashCode4, i0Var, function2, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
                if (str2 == null) {
                    i0Var.j0(-1817024604);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1817024603);
                    b(str2, 16, businessLine, ImageBucket.MODERATE_LOW, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, ((i4 << 3) & 896) | 27696);
                    i0Var.s(false);
                }
                if (StringsKt.T(str)) {
                    function3 = r7;
                    i0Var.j0(-1836308959);
                } else {
                    i0Var.j0(-1816526867);
                    function3 = function9;
                    x.g(str, fVar.f78462l, fVar.f78460j, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
                    i0Var = i0Var;
                }
                i0Var.s(false);
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z);
            String str3 = fVar.f78454d;
            if (str3 == null || StringsKt.T(str3)) {
                i0Var.j0(-1032173194);
            } else {
                i0Var.j0(-1011838651);
                androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(nVar, function0);
                i0Var.j0(1043118094);
                z2 z2Var = e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var.getClass();
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarC, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i2 i2VarA3 = g2.a(fVar2, fVar3, i0Var, 48);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function10);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA3, function12);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function11);
                androidx.activity.a.u(iHashCode5, i0Var, function2, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function3);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                x.g(str3, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                i0Var = i0Var2;
                in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar;
                }
                IconColor iconColor = IconColor.COLOR_PRIMARY;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), iconColor, false, i0Var, 3120, 16);
                i0Var.s(z);
            }
            i0Var.s(false);
            i0Var.s(z);
            if (fVar.n) {
                i0Var.j0(1775346184);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), f78557a, i0.b), i0Var, 6);
            } else {
                i0Var.j0(1754112858);
            }
            i0Var.s(false);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(fVar, businessLine, function0, i2, 1);
        }
    }

    public static final void p(Float f2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1410382066);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(f2) ? 4 : 2) | i2 : i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("stacked-tab-shimmer", i0Var, 0), 0.35f, 0.85f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(900, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Reverse), "stacked-tab-shimmer-alpha", i0Var, 29112, 0);
            float fFloatValue = f2 != null ? f2.floatValue() : 270.0f;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.g(n2.e(nVar, 1.0f), fFloatValue), 16.0f, 12.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            i0Var.j0(1253762159);
            for (int i4 = 0; i4 < 4; i4++) {
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, com.google.android.gms.ads.y.j(n2.c(n2.s(nVar, 101.0f), 1.0f), ((Number) h0VarB.getValue()).floatValue()), i0Var, 468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, wVar.l1(), i0.b), i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(f2, i2, 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a3 A[EDGE_INSN: B:108:0x01a3->B:109:0x01a5 BREAK  A[LOOP:0: B:93:0x0131->B:206:?]] */
    /* JADX WARN: Code duplicated, block: B:110:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0216  */
    /* JADX WARN: Code duplicated, block: B:131:0x0220  */
    /* JADX WARN: Code duplicated, block: B:139:0x0240  */
    /* JADX WARN: Code duplicated, block: B:144:0x024d  */
    /* JADX WARN: Code duplicated, block: B:147:0x025b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0270 A[LOOP:5: B:148:0x026a->B:150:0x0270, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0293  */
    /* JADX WARN: Code duplicated, block: B:157:0x029d  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b2 A[LOOP:7: B:158:0x02ac->B:160:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:163:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x0300 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x0305  */
    /* JADX WARN: Code duplicated, block: B:175:0x0324  */
    /* JADX WARN: Code duplicated, block: B:178:0x0342  */
    /* JADX WARN: Code duplicated, block: B:179:0x0345  */
    /* JADX WARN: Code duplicated, block: B:182:0x035c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x035e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0381  */
    /* JADX WARN: Code duplicated, block: B:192:0x0389 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x038b  */
    /* JADX WARN: Code duplicated, block: B:196:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:214:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[LOOP:4: B:137:0x023a->B:218:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    public static final void q(final String str, final in.swiggy.android.widget.stacked.widget.compose.kit.d dVar, final in.swiggy.android.widget.compose.factory.a aVar, final boolean z, final Float f2, androidx.compose.runtime.m mVar, final int i2) {
        String str2;
        y1 y1VarW;
        Function2 function2;
        int i3;
        float f3;
        float f4;
        float f5;
        Float fValueOf;
        int i4;
        Float fValueOf2;
        boolean zG;
        Object objU;
        w0 w0Var;
        boolean z2;
        final d0 d0Var;
        m0 m0Var;
        Object objU2;
        u2 u2Var;
        boolean z3;
        boolean zG2;
        m0 m0Var2;
        Object stackedWidgetContentKt$StackedTabLazyRow$2$1;
        ArrayList arrayList;
        boolean z4;
        Object objU3;
        androidx.compose.ui.unit.g gVar;
        ArrayList<List> arrayList2;
        int i5;
        Iterator it;
        List list;
        Iterator it2;
        double dFloatValue;
        int size;
        float fMax;
        double dFloatValue2;
        int size2;
        Iterator it3;
        ArrayList arrayList3;
        Iterator it4;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarJ;
        e2 e2Var;
        Float fValueOf3;
        Float fValueOf4;
        h0 h0Var;
        kotlinx.coroutines.flow.p0 p0Var;
        in.swiggy.android.widget.compose.kit.c2 c2Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-319661967);
        int i6 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(dVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i6 |= i0Var.i(aVar) ? 256 : 128;
        }
        int i7 = i6 | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i2 & 24576) == 0) {
            i7 |= i0Var.g(f2) ? 16384 : 8192;
        }
        int i8 = i7;
        if (i0Var.Z(i8 & 1, (i8 & 9363) != 9362)) {
            final float f6 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
            int i9 = dVar.f78434c;
            String str3 = dVar.f78433a;
            float f7 = dVar.f78437f;
            kotlinx.collections.immutable.b bVar = dVar.b;
            if (i9 < 1) {
                i9 = 1;
            }
            ArrayList<List> arrayListM = CollectionsKt.M(bVar, i9);
            if (arrayListM.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i10 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.stacked.widget.compose.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i11 = i10;
                        int i12 = i2;
                        switch (i11) {
                            case 0:
                                ((Integer) obj2).getClass();
                                v.q(str, dVar, aVar, z, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                v.q(str, dVar, aVar, z, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                List list2 = (List) CollectionsKt.firstOrNull(arrayListM);
                in.swiggy.android.widget.griddishfirst.view.di.a aVarM = (list2 == null || (h0Var = (h0) CollectionsKt.firstOrNull(list2)) == null || (p0Var = h0Var.f69889a) == null || (c2Var = (in.swiggy.android.widget.compose.kit.c2) p0Var.getValue()) == null) ? null : c2Var.m();
                int i11 = dVar.f78435d;
                float f8 = dVar.f78436e;
                if (i11 < 1) {
                    i11 = 1;
                }
                boolean z5 = aVarM instanceof f2;
                float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (z5) {
                    float f9 = ((f2) aVarM).b;
                    if (f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i3 = (int) (1.0f / f9);
                        if (i3 < 1) {
                            i3 = 1;
                        }
                    } else if (aVarM instanceof k2) {
                        f3 = ((k2) aVarM).b;
                        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            i3 = (int) (1.0f / f3);
                            if (i3 < 1) {
                                i3 = 1;
                            }
                        } else {
                            i3 = i11;
                        }
                    } else {
                        i3 = i11;
                    }
                } else if (aVarM instanceof k2) {
                    f3 = ((k2) aVarM).b;
                    if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i3 = (int) (1.0f / f3);
                        if (i3 < 1) {
                            i3 = 1;
                        }
                    } else {
                        i3 = i11;
                    }
                } else {
                    i3 = i11;
                }
                float f10 = (f6 - dVar.f78438g) - dVar.f78442k;
                if (i3 < i11) {
                    f4 = f8 * i3;
                } else {
                    if (i3 == i11) {
                        int i12 = i3 - 1;
                        if (i12 < 0) {
                            i12 = 0;
                        }
                        f4 = (f8 * i12) + dVar.f78440i + dVar.f78444m;
                    }
                    if (f10 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f5 = 0.0f;
                    } else {
                        f5 = f10;
                    }
                    if (i9 >= 2 || bVar.isEmpty()) {
                        fValueOf = null;
                        break;
                    }
                    Iterator<E> it5 = bVar.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            fValueOf = null;
                            break;
                        }
                        if (!(((in.swiggy.android.widget.compose.kit.c2) ((h0) it5.next()).f69889a.getValue()).j() instanceof l2)) {
                            Iterator<E> it6 = bVar.iterator();
                            if (it6.hasNext()) {
                                float fW = w((in.swiggy.android.widget.compose.kit.c2) ((h0) it6.next()).f69889a.getValue(), f6, f5);
                                while (it6.hasNext()) {
                                    fW = Math.max(fW, w((in.swiggy.android.widget.compose.kit.c2) ((h0) it6.next()).f69889a.getValue(), f6, f5));
                                }
                                fValueOf4 = Float.valueOf(fW);
                            } else {
                                fValueOf4 = null;
                            }
                            if (fValueOf4 != null) {
                                fFloatValue = fValueOf4.floatValue();
                            }
                            fValueOf = Float.valueOf(((i9 - 1) * f7) + (fFloatValue * i9));
                            break;
                        }
                    }
                    if (fValueOf == null) {
                        i5 = 10;
                        arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListM, 10));
                        for (List list3 : arrayListM) {
                            int i13 = i9;
                            arrayList3 = new ArrayList(kotlin.collections.b0.q(list3, i5));
                            it4 = list3.iterator();
                            while (it4.hasNext()) {
                                aVarJ = ((in.swiggy.android.widget.compose.kit.c2) ((h0) it4.next()).f69889a.getValue()).j();
                                if (aVarJ instanceof e2) {
                                    e2Var = (e2) aVarJ;
                                } else {
                                    e2Var = null;
                                }
                                if (e2Var != null) {
                                    fValueOf3 = Float.valueOf(e2Var.b);
                                } else {
                                    fValueOf3 = null;
                                }
                                arrayList3.add(fValueOf3);
                            }
                            arrayList2.add(arrayList3);
                            i9 = i13;
                            i5 = 10;
                        }
                        i4 = i9;
                        if (!arrayList2.isEmpty()) {
                            loop3: for (List list4 : arrayList2) {
                                if ((list4 instanceof Collection) || !list4.isEmpty()) {
                                    it3 = list4.iterator();
                                    while (it3.hasNext()) {
                                        if (((Float) it3.next()) != null) {
                                            arrayList2 = null;
                                            break loop3;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList2 != null) {
                            it = arrayList2.iterator();
                            if (!it.hasNext()) {
                                list = (List) it.next();
                                dFloatValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                for (it2 = list.iterator(); it2.hasNext(); it2 = it2) {
                                    Float f11 = (Float) it2.next();
                                    f11.getClass();
                                    dFloatValue += (double) f11.floatValue();
                                    list = list;
                                }
                                List list5 = list;
                                float f12 = (float) dFloatValue;
                                size = list5.size() - 1;
                                if (size < 0) {
                                    size = 0;
                                }
                                fMax = (size * f7) + f12;
                                while (it.hasNext()) {
                                    List<Float> list6 = (List) it.next();
                                    dFloatValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                    for (Float f13 : list6) {
                                        f13.getClass();
                                        dFloatValue2 += (double) f13.floatValue();
                                        f7 = f7;
                                        it = it;
                                    }
                                    Iterator it7 = it;
                                    float f14 = f7;
                                    float f15 = (float) dFloatValue2;
                                    size2 = list6.size() - 1;
                                    if (size2 < 0) {
                                        size2 = 0;
                                    }
                                    fMax = Math.max(fMax, (f14 * size2) + f15);
                                    f7 = f14;
                                    it = it7;
                                }
                                fValueOf2 = Float.valueOf(fMax);
                            }
                        }
                        zG = i0Var.g(str3);
                        objU = i0Var.U();
                        w0Var = androidx.compose.runtime.l.f6605a;
                        if (!zG || objU == w0Var) {
                            z2 = false;
                            objU = new d0(0, 3, 0);
                            i0Var.t0(objU);
                        } else {
                            z2 = false;
                        }
                        d0Var = (d0) objU;
                        m0Var = (m0) i0Var.k(in.swiggy.android.widget.compose.kit.z.f70004a);
                        Object[] objArr = {str, str3};
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.widget.restaurant.commons.i(26);
                            i0Var.t0(objU2);
                        }
                        u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var, 48);
                        boolean zG3 = i0Var.g(m0Var);
                        if ((i8 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        zG2 = zG3 | z3 | i0Var.g(u2Var) | i0Var.i(arrayListM) | i0Var.g(d0Var);
                        Object objU4 = i0Var.U();
                        if (!zG2 || objU4 == w0Var) {
                            m0Var2 = m0Var;
                            arrayList = arrayListM;
                            stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                            str2 = str;
                            i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                        } else {
                            m0Var2 = m0Var;
                            stackedWidgetContentKt$StackedTabLazyRow$2$1 = objU4;
                            arrayList = arrayListM;
                            str2 = str;
                        }
                        androidx.compose.runtime.j.h(m0Var2, arrayList, str2, (Function2) stackedWidgetContentKt$StackedTabLazyRow$2$1, i0Var);
                        z4 = (i8 & 7168) != 2048 ? z2 : true;
                        objU3 = i0Var.U();
                        if (z4 || objU3 == w0Var) {
                            objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                            i0Var.t0(objU3);
                        }
                        final y2 y2Var = (y2) objU3;
                        final ArrayList arrayList4 = arrayList;
                        final float f16 = f5;
                        final Float f17 = fValueOf;
                        final int i14 = i4;
                        androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1755279085, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.stacked.widget.compose.l
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                final androidx.compose.ui.unit.g gVar2 = (androidx.compose.ui.unit.g) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(gVar2) ? 4 : 2;
                                }
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                                    Float f18 = f17;
                                    if (f18 != null) {
                                        qVarI = n2.g(qVarI, f18.floatValue());
                                    } else {
                                        Float f19 = f2;
                                        if (f19 != null) {
                                            qVarI = n2.i(f19.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI);
                                        }
                                    }
                                    androidx.compose.ui.q qVarThen = qVarE.then(qVarI);
                                    final in.swiggy.android.widget.stacked.widget.compose.kit.d dVar2 = dVar;
                                    c2 c2Var2 = new c2(dVar2.f78442k, dVar2.f78443l, dVar2.f78444m, dVar2.n);
                                    androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(dVar2.f78436e, true, new c0(false));
                                    int i15 = iIntValue;
                                    final ArrayList arrayList5 = arrayList4;
                                    boolean zI = i0Var2.i(arrayList5);
                                    final boolean z6 = z;
                                    boolean zH = zI | i0Var2.h(z6);
                                    final y2 y2Var2 = y2Var;
                                    boolean zG4 = zH | i0Var2.g(y2Var2) | ((i15 & 14) == 4);
                                    final int i16 = i14;
                                    boolean zE = zG4 | i0Var2.e(i16);
                                    final float f20 = f6;
                                    boolean zD = zE | i0Var2.d(f20);
                                    final float f21 = f16;
                                    boolean zD2 = zD | i0Var2.d(f21) | i0Var2.g(dVar2);
                                    final in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
                                    boolean zI2 = zD2 | i0Var2.i(aVar2);
                                    Object objU5 = i0Var2.U();
                                    if (zI2 || objU5 == androidx.compose.runtime.l.f6605a) {
                                        Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.stacked.widget.compose.m
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj4) {
                                                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj4;
                                                lVar.getClass();
                                                in.swiggy.android.widget.grid.open.item.v4.compose.a aVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.a(25);
                                                ArrayList arrayList6 = arrayList5;
                                                lVar.n(arrayList6.size(), new in.swiggy.android.widget.rig.compose.x(5, arrayList6, aVar3), new in.swiggy.android.accounts.components.ui.screen.s(7, arrayList6), new androidx.compose.runtime.internal.f(new t(arrayList6, z6, gVar2, i16, y2Var2, f20, f21, dVar2, aVar2), true, 2039820996));
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var2.t0(function1);
                                        objU5 = function1;
                                    }
                                    androidx.compose.foundation.lazy.s.c(qVarThen, d0Var, c2Var2, hVar, null, null, false, null, (Function1) objU5, i0Var2, 0, 488);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var);
                        if (fValueOf2 != null) {
                            gVar = new androidx.compose.ui.unit.g(fValueOf2.floatValue());
                        } else {
                            gVar = null;
                        }
                        fVarD.invoke(gVar, i0Var, 48);
                    } else {
                        i4 = i9;
                    }
                    fValueOf2 = null;
                    zG = i0Var.g(str3);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG) {
                        z2 = false;
                        objU = new d0(0, 3, 0);
                        i0Var.t0(objU);
                    } else {
                        z2 = false;
                        objU = new d0(0, 3, 0);
                        i0Var.t0(objU);
                    }
                    d0Var = (d0) objU;
                    m0Var = (m0) i0Var.k(in.swiggy.android.widget.compose.kit.z.f70004a);
                    Object[] objArr2 = {str, str3};
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.restaurant.commons.i(26);
                        i0Var.t0(objU2);
                    }
                    u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU2, i0Var, 48);
                    boolean zG4 = i0Var.g(m0Var);
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    zG2 = zG4 | z3 | i0Var.g(u2Var) | i0Var.i(arrayListM) | i0Var.g(d0Var);
                    Object objU5 = i0Var.U();
                    if (zG2) {
                        m0Var2 = m0Var;
                        arrayList = arrayListM;
                        stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                        str2 = str;
                        i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                    } else {
                        m0Var2 = m0Var;
                        arrayList = arrayListM;
                        stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                        str2 = str;
                        i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                    }
                    androidx.compose.runtime.j.h(m0Var2, arrayList, str2, (Function2) stackedWidgetContentKt$StackedTabLazyRow$2$1, i0Var);
                    if ((i8 & 7168) != 2048) {
                    }
                    objU3 = i0Var.U();
                    if (z4) {
                        objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                        i0Var.t0(objU3);
                    } else {
                        objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                        i0Var.t0(objU3);
                    }
                    final y2 y2Var2 = (y2) objU3;
                    final ArrayList arrayList5 = arrayList;
                    final float f18 = f5;
                    final Float f19 = fValueOf;
                    final int i15 = i4;
                    androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(-1755279085, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.stacked.widget.compose.l
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            final androidx.compose.ui.unit.g gVar2 = (androidx.compose.ui.unit.g) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(gVar2) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                                Float f110 = f19;
                                if (f110 != null) {
                                    qVarI = n2.g(qVarI, f110.floatValue());
                                } else {
                                    Float f111 = f2;
                                    if (f111 != null) {
                                        qVarI = n2.i(f111.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI);
                                    }
                                }
                                androidx.compose.ui.q qVarThen = qVarE.then(qVarI);
                                final in.swiggy.android.widget.stacked.widget.compose.kit.d dVar2 = dVar;
                                c2 c2Var2 = new c2(dVar2.f78442k, dVar2.f78443l, dVar2.f78444m, dVar2.n);
                                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(dVar2.f78436e, true, new c0(false));
                                int i16 = iIntValue;
                                final ArrayList arrayList6 = arrayList5;
                                boolean zI = i0Var2.i(arrayList6);
                                final boolean z6 = z;
                                boolean zH = zI | i0Var2.h(z6);
                                final y2 y2Var3 = y2Var2;
                                boolean zG5 = zH | i0Var2.g(y2Var3) | ((i16 & 14) == 4);
                                final int i17 = i15;
                                boolean zE = zG5 | i0Var2.e(i17);
                                final float f20 = f6;
                                boolean zD = zE | i0Var2.d(f20);
                                final float f21 = f18;
                                boolean zD2 = zD | i0Var2.d(f21) | i0Var2.g(dVar2);
                                final in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
                                boolean zI2 = zD2 | i0Var2.i(aVar2);
                                Object objU6 = i0Var2.U();
                                if (zI2 || objU6 == androidx.compose.runtime.l.f6605a) {
                                    Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.stacked.widget.compose.m
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj4;
                                            lVar.getClass();
                                            in.swiggy.android.widget.grid.open.item.v4.compose.a aVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.a(25);
                                            ArrayList arrayList7 = arrayList6;
                                            lVar.n(arrayList7.size(), new in.swiggy.android.widget.rig.compose.x(5, arrayList7, aVar3), new in.swiggy.android.accounts.components.ui.screen.s(7, arrayList7), new androidx.compose.runtime.internal.f(new t(arrayList7, z6, gVar2, i17, y2Var3, f20, f21, dVar2, aVar2), true, 2039820996));
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function1);
                                    objU6 = function1;
                                }
                                androidx.compose.foundation.lazy.s.c(qVarThen, d0Var, c2Var2, hVar, null, null, false, null, (Function1) objU6, i0Var2, 0, 488);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var);
                    if (fValueOf2 != null) {
                        gVar = new androidx.compose.ui.unit.g(fValueOf2.floatValue());
                    } else {
                        gVar = null;
                    }
                    fVarD2.invoke(gVar, i0Var, 48);
                }
                f10 -= f4;
                if (f10 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f5 = 0.0f;
                } else {
                    f5 = f10;
                }
                if (i9 >= 2) {
                    fValueOf = null;
                    break;
                } else {
                    fValueOf = null;
                    break;
                }
                if (fValueOf == null) {
                    i5 = 10;
                    arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayListM, 10));
                    while (r4.hasNext()) {
                        int i16 = i9;
                        arrayList3 = new ArrayList(kotlin.collections.b0.q(list3, i5));
                        it4 = list3.iterator();
                        while (it4.hasNext()) {
                            aVarJ = ((in.swiggy.android.widget.compose.kit.c2) ((h0) it4.next()).f69889a.getValue()).j();
                            if (aVarJ instanceof e2) {
                                e2Var = (e2) aVarJ;
                            } else {
                                e2Var = null;
                            }
                            if (e2Var != null) {
                                fValueOf3 = Float.valueOf(e2Var.b);
                            } else {
                                fValueOf3 = null;
                            }
                            arrayList3.add(fValueOf3);
                        }
                        arrayList2.add(arrayList3);
                        i9 = i16;
                        i5 = 10;
                    }
                    i4 = i9;
                    if (!arrayList2.isEmpty()) {
                        loop3: while (r0.hasNext()) {
                            if (list4 instanceof Collection) {
                            }
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                if (((Float) it3.next()) != null) {
                                    arrayList2 = null;
                                    break loop3;
                                }
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        it = arrayList2.iterator();
                        if (!it.hasNext()) {
                            list = (List) it.next();
                            dFloatValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            while (it2.hasNext()) {
                                Float f110 = (Float) it2.next();
                                f110.getClass();
                                dFloatValue += (double) f110.floatValue();
                                list = list;
                            }
                            List list7 = list;
                            float f111 = (float) dFloatValue;
                            size = list7.size() - 1;
                            if (size < 0) {
                                size = 0;
                            }
                            fMax = (size * f7) + f111;
                            while (it.hasNext()) {
                                List<Float> list8 = (List) it.next();
                                dFloatValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                while (r4.hasNext()) {
                                    f13.getClass();
                                    dFloatValue2 += (double) f13.floatValue();
                                    f7 = f7;
                                    it = it;
                                }
                                Iterator it8 = it;
                                float f112 = f7;
                                float f113 = (float) dFloatValue2;
                                size2 = list8.size() - 1;
                                if (size2 < 0) {
                                    size2 = 0;
                                }
                                fMax = Math.max(fMax, (f112 * size2) + f113);
                                f7 = f112;
                                it = it8;
                            }
                            fValueOf2 = Float.valueOf(fMax);
                        }
                    }
                    zG = i0Var.g(str3);
                    objU = i0Var.U();
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG) {
                        z2 = false;
                        objU = new d0(0, 3, 0);
                        i0Var.t0(objU);
                    } else {
                        z2 = false;
                        objU = new d0(0, 3, 0);
                        i0Var.t0(objU);
                    }
                    d0Var = (d0) objU;
                    m0Var = (m0) i0Var.k(in.swiggy.android.widget.compose.kit.z.f70004a);
                    Object[] objArr3 = {str, str3};
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.restaurant.commons.i(26);
                        i0Var.t0(objU2);
                    }
                    u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr3, (Function0) objU2, i0Var, 48);
                    boolean zG5 = i0Var.g(m0Var);
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    zG2 = zG5 | z3 | i0Var.g(u2Var) | i0Var.i(arrayListM) | i0Var.g(d0Var);
                    Object objU6 = i0Var.U();
                    if (zG2) {
                        m0Var2 = m0Var;
                        arrayList = arrayListM;
                        stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                        str2 = str;
                        i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                    } else {
                        m0Var2 = m0Var;
                        arrayList = arrayListM;
                        stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                        str2 = str;
                        i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                    }
                    androidx.compose.runtime.j.h(m0Var2, arrayList, str2, (Function2) stackedWidgetContentKt$StackedTabLazyRow$2$1, i0Var);
                    if ((i8 & 7168) != 2048) {
                    }
                    objU3 = i0Var.U();
                    if (z4) {
                        objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                        i0Var.t0(objU3);
                    } else {
                        objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                        i0Var.t0(objU3);
                    }
                    final y2 y2Var3 = (y2) objU3;
                    final ArrayList arrayList6 = arrayList;
                    final float f114 = f5;
                    final Float f115 = fValueOf;
                    final int i17 = i4;
                    androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(-1755279085, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.stacked.widget.compose.l
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            final androidx.compose.ui.unit.g gVar2 = (androidx.compose.ui.unit.g) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(gVar2) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                                Float f116 = f115;
                                if (f116 != null) {
                                    qVarI = n2.g(qVarI, f116.floatValue());
                                } else {
                                    Float f117 = f2;
                                    if (f117 != null) {
                                        qVarI = n2.i(f117.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI);
                                    }
                                }
                                androidx.compose.ui.q qVarThen = qVarE.then(qVarI);
                                final in.swiggy.android.widget.stacked.widget.compose.kit.d dVar2 = dVar;
                                c2 c2Var2 = new c2(dVar2.f78442k, dVar2.f78443l, dVar2.f78444m, dVar2.n);
                                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(dVar2.f78436e, true, new c0(false));
                                int i18 = iIntValue;
                                final ArrayList arrayList7 = arrayList6;
                                boolean zI = i0Var2.i(arrayList7);
                                final boolean z6 = z;
                                boolean zH = zI | i0Var2.h(z6);
                                final y2 y2Var4 = y2Var3;
                                boolean zG6 = zH | i0Var2.g(y2Var4) | ((i18 & 14) == 4);
                                final int i19 = i17;
                                boolean zE = zG6 | i0Var2.e(i19);
                                final float f20 = f6;
                                boolean zD = zE | i0Var2.d(f20);
                                final float f21 = f114;
                                boolean zD2 = zD | i0Var2.d(f21) | i0Var2.g(dVar2);
                                final in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
                                boolean zI2 = zD2 | i0Var2.i(aVar2);
                                Object objU7 = i0Var2.U();
                                if (zI2 || objU7 == androidx.compose.runtime.l.f6605a) {
                                    Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.stacked.widget.compose.m
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj4;
                                            lVar.getClass();
                                            in.swiggy.android.widget.grid.open.item.v4.compose.a aVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.a(25);
                                            ArrayList arrayList8 = arrayList7;
                                            lVar.n(arrayList8.size(), new in.swiggy.android.widget.rig.compose.x(5, arrayList8, aVar3), new in.swiggy.android.accounts.components.ui.screen.s(7, arrayList8), new androidx.compose.runtime.internal.f(new t(arrayList8, z6, gVar2, i19, y2Var4, f20, f21, dVar2, aVar2), true, 2039820996));
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function1);
                                    objU7 = function1;
                                }
                                androidx.compose.foundation.lazy.s.c(qVarThen, d0Var, c2Var2, hVar, null, null, false, null, (Function1) objU7, i0Var2, 0, 488);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var);
                    if (fValueOf2 != null) {
                        gVar = new androidx.compose.ui.unit.g(fValueOf2.floatValue());
                    } else {
                        gVar = null;
                    }
                    fVarD3.invoke(gVar, i0Var, 48);
                } else {
                    i4 = i9;
                }
                fValueOf2 = null;
                zG = i0Var.g(str3);
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (zG) {
                    z2 = false;
                    objU = new d0(0, 3, 0);
                    i0Var.t0(objU);
                } else {
                    z2 = false;
                    objU = new d0(0, 3, 0);
                    i0Var.t0(objU);
                }
                d0Var = (d0) objU;
                m0Var = (m0) i0Var.k(in.swiggy.android.widget.compose.kit.z.f70004a);
                Object[] objArr4 = {str, str3};
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.restaurant.commons.i(26);
                    i0Var.t0(objU2);
                }
                u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr4, (Function0) objU2, i0Var, 48);
                boolean zG6 = i0Var.g(m0Var);
                if ((i8 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                zG2 = zG6 | z3 | i0Var.g(u2Var) | i0Var.i(arrayListM) | i0Var.g(d0Var);
                Object objU7 = i0Var.U();
                if (zG2) {
                    m0Var2 = m0Var;
                    arrayList = arrayListM;
                    stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                    str2 = str;
                    i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                } else {
                    m0Var2 = m0Var;
                    arrayList = arrayListM;
                    stackedWidgetContentKt$StackedTabLazyRow$2$1 = new StackedWidgetContentKt$StackedTabLazyRow$2$1(m0Var2, str, arrayList, d0Var, u2Var, null);
                    str2 = str;
                    i0Var.t0(stackedWidgetContentKt$StackedTabLazyRow$2$1);
                }
                androidx.compose.runtime.j.h(m0Var2, arrayList, str2, (Function2) stackedWidgetContentKt$StackedTabLazyRow$2$1, i0Var);
                if ((i8 & 7168) != 2048) {
                }
                objU3 = i0Var.U();
                if (z4) {
                    objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                    i0Var.t0(objU3);
                } else {
                    objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.contextmenu.j(z, d0Var, 17));
                    i0Var.t0(objU3);
                }
                final y2 y2Var4 = (y2) objU3;
                final ArrayList arrayList7 = arrayList;
                final float f116 = f5;
                final Float f117 = fValueOf;
                final int i18 = i4;
                androidx.compose.runtime.internal.f fVarD4 = androidx.compose.runtime.internal.g.d(-1755279085, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.stacked.widget.compose.l
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        final androidx.compose.ui.unit.g gVar2 = (androidx.compose.ui.unit.g) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(gVar2) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
                            androidx.compose.ui.q qVarE = n2.e(qVarI, 1.0f);
                            Float f118 = f117;
                            if (f118 != null) {
                                qVarI = n2.g(qVarI, f118.floatValue());
                            } else {
                                Float f119 = f2;
                                if (f119 != null) {
                                    qVarI = n2.i(f119.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI);
                                }
                            }
                            androidx.compose.ui.q qVarThen = qVarE.then(qVarI);
                            final in.swiggy.android.widget.stacked.widget.compose.kit.d dVar2 = dVar;
                            c2 c2Var2 = new c2(dVar2.f78442k, dVar2.f78443l, dVar2.f78444m, dVar2.n);
                            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(dVar2.f78436e, true, new c0(false));
                            int i19 = iIntValue;
                            final ArrayList arrayList8 = arrayList7;
                            boolean zI = i0Var2.i(arrayList8);
                            final boolean z6 = z;
                            boolean zH = zI | i0Var2.h(z6);
                            final y2 y2Var5 = y2Var4;
                            boolean zG7 = zH | i0Var2.g(y2Var5) | ((i19 & 14) == 4);
                            final int i110 = i18;
                            boolean zE = zG7 | i0Var2.e(i110);
                            final float f20 = f6;
                            boolean zD = zE | i0Var2.d(f20);
                            final float f21 = f116;
                            boolean zD2 = zD | i0Var2.d(f21) | i0Var2.g(dVar2);
                            final in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
                            boolean zI2 = zD2 | i0Var2.i(aVar2);
                            Object objU8 = i0Var2.U();
                            if (zI2 || objU8 == androidx.compose.runtime.l.f6605a) {
                                Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.stacked.widget.compose.m
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj4;
                                        lVar.getClass();
                                        in.swiggy.android.widget.grid.open.item.v4.compose.a aVar3 = new in.swiggy.android.widget.grid.open.item.v4.compose.a(25);
                                        ArrayList arrayList9 = arrayList8;
                                        lVar.n(arrayList9.size(), new in.swiggy.android.widget.rig.compose.x(5, arrayList9, aVar3), new in.swiggy.android.accounts.components.ui.screen.s(7, arrayList9), new androidx.compose.runtime.internal.f(new t(arrayList9, z6, gVar2, i110, y2Var5, f20, f21, dVar2, aVar2), true, 2039820996));
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function1);
                                objU8 = function1;
                            }
                            androidx.compose.foundation.lazy.s.c(qVarThen, d0Var, c2Var2, hVar, null, null, false, null, (Function1) objU8, i0Var2, 0, 488);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var);
                if (fValueOf2 != null) {
                    gVar = new androidx.compose.ui.unit.g(fValueOf2.floatValue());
                } else {
                    gVar = null;
                }
                fVarD4.invoke(gVar, i0Var, 48);
            }
            y1VarW.f6839d = function2;
        }
        str2 = str;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i19 = 1;
            final String str4 = str2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.stacked.widget.compose.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i110 = i19;
                    int i111 = i2;
                    switch (i110) {
                        case 0:
                            ((Integer) obj2).getClass();
                            v.q(str4, dVar, aVar, z, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i111 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            v.q(str4, dVar, aVar, z, f2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i111 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void r(final List list, final String str, final long j2, final Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1721782892);
        int i3 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.f(j2) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            final androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(32.0f);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            final androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            final androidx.compose.foundation.l2 l2VarF = androidx.compose.foundation.f2.f(i0Var);
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.k.l(qVarE, 16.0f, 16.0f), null, false, androidx.compose.runtime.internal.g.d(-556405546, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.stacked.widget.compose.g
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final int i4 = androidx.compose.ui.unit.b.i(yVar.b);
                        final androidx.compose.ui.unit.d dVar2 = dVar;
                        final int iS = dVar2.S(5.0f);
                        final int iS2 = dVar2.S(8.0f);
                        androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.ui.n.b, 1.0f);
                        final List list2 = list;
                        boolean zI = i0Var2.i(list2);
                        final String str2 = str;
                        boolean zG = zI | i0Var2.g(str2);
                        final Function1 function3 = function1;
                        boolean zG2 = zG | i0Var2.g(function3) | i0Var2.e(i4) | i0Var2.e(iS) | i0Var2.e(iS2) | i0Var2.g(dVar2);
                        final androidx.compose.foundation.shape.f fVar = fVarB;
                        boolean zG3 = zG2 | i0Var2.g(fVar);
                        final long j3 = j2;
                        boolean zF = zG3 | i0Var2.f(j3);
                        final androidx.compose.foundation.l2 l2Var = l2VarF;
                        boolean zD = i0Var2.d(8.0f) | zF | i0Var2.g(l2Var);
                        final Function1 function4 = function2;
                        boolean zG4 = zD | i0Var2.g(function4);
                        Object objU = i0Var2.U();
                        if (zG4 || objU == androidx.compose.runtime.l.f6605a) {
                            Function2 function5 = new Function2() { // from class: in.swiggy.android.widget.stacked.widget.compose.j
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    b2 b2Var = (b2) obj4;
                                    androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj5;
                                    b2Var.getClass();
                                    final List list3 = list2;
                                    final String str3 = str2;
                                    final Function1 function6 = function3;
                                    List listN = b2Var.n("wrap", new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.page.section.navigator.compose.c(26, list3, str3, function6), true, 465651877));
                                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listN, 10));
                                    Iterator it = listN.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        arrayList.add(((y0) it.next()).R(androidx.compose.ui.unit.c.b(0, 0, 0, androidx.compose.ui.unit.b.h(bVar.f8722a), 7)));
                                    }
                                    int i5 = i4 - (iS * 2);
                                    if (i5 < 0) {
                                        i5 = 0;
                                    }
                                    int size = list3.size() - 1;
                                    if (size < 0) {
                                        size = 0;
                                    }
                                    int i6 = iS2 * size;
                                    Iterator it2 = arrayList.iterator();
                                    int i7 = 0;
                                    while (it2.hasNext()) {
                                        i7 += ((t1) it2.next()).f7711a;
                                    }
                                    int i8 = (i5 - i7) - i6;
                                    int size2 = 0;
                                    final boolean z = i8 < 0;
                                    if (!z && list3.size() > 1) {
                                        size2 = i8 / list3.size();
                                    }
                                    final int i9 = size2;
                                    final ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        arrayList2.add(new androidx.compose.ui.unit.g(dVar2.n0(((t1) it3.next()).f7711a + i9)));
                                    }
                                    final androidx.compose.foundation.shape.f fVar2 = fVar;
                                    final long j4 = j3;
                                    final androidx.compose.foundation.l2 l2Var2 = l2Var;
                                    final Function1 function7 = function4;
                                    t1 t1VarR = ((y0) CollectionsKt.U(b2Var.n(FirebaseAnalytics.Param.CONTENT, new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.android.widget.stacked.widget.compose.n
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj6, Object obj7) {
                                            char c2;
                                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj6;
                                            int iIntValue2 = ((Integer) obj7).intValue();
                                            boolean z2 = false;
                                            androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                                            if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                List list4 = list3;
                                                int size3 = list4.size();
                                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                                androidx.compose.ui.q qVarE3 = size3 > 1 ? n2.e(nVar, 1.0f) : n2.z(nVar, androidx.compose.ui.b.f6890m, 2);
                                                androidx.compose.foundation.shape.f fVar3 = fVar2;
                                                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarE3, fVar3), j4, fVar3);
                                                boolean z3 = z;
                                                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarD.then(z3 ? androidx.compose.foundation.f2.g(nVar, l2Var2, false) : nVar), 5.0f);
                                                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var3, 48);
                                                int iHashCode = Long.hashCode(i0Var3.T);
                                                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarK);
                                                androidx.compose.ui.node.g.N0.getClass();
                                                Function0 function0 = androidx.compose.ui.node.f.b;
                                                i0Var3.n0();
                                                if (i0Var3.S) {
                                                    i0Var3.l(function0);
                                                } else {
                                                    i0Var3.w0();
                                                }
                                                androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                                                androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                                androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                                                i0Var3.j0(1972334113);
                                                int i10 = 0;
                                                for (Object obj8 : list4) {
                                                    int i11 = i10 + 1;
                                                    if (i10 < 0) {
                                                        kotlin.collections.a0.p();
                                                        throw null;
                                                    }
                                                    in.swiggy.android.widget.stacked.widget.compose.kit.g gVar = (in.swiggy.android.widget.stacked.widget.compose.kit.g) obj8;
                                                    boolean zE = Intrinsics.e(gVar.f78464a, str3);
                                                    boolean z4 = i9 > 0 ? true : z2;
                                                    androidx.compose.ui.q qVarS = z3 ? nVar : n2.s(nVar, ((androidx.compose.ui.unit.g) arrayList2.get(i10)).f8729a);
                                                    String str4 = gVar.f78464a;
                                                    Function1 function8 = function7;
                                                    boolean zG5 = i0Var3.g(function8) | i0Var3.g(gVar);
                                                    Object objU2 = i0Var3.U();
                                                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                                                    if (zG5 || objU2 == w0Var) {
                                                        objU2 = new o(function8, gVar, 1);
                                                        i0Var3.t0(objU2);
                                                    }
                                                    androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.d0.c(qVarS, str4, null, (Function0) objU2, 6);
                                                    Function1 function9 = function6;
                                                    boolean zG6 = i0Var3.g(function9) | i0Var3.g(gVar);
                                                    Object objU3 = i0Var3.U();
                                                    if (zG6 || objU3 == w0Var) {
                                                        c2 = 2;
                                                        objU3 = new o(function9, gVar, 2);
                                                        i0Var3.t0(objU3);
                                                    } else {
                                                        c2 = 2;
                                                    }
                                                    v.h(gVar, zE, (Function0) objU3, qVarC, z4, i0Var3, 0, 0);
                                                    i10 = i11;
                                                    z2 = false;
                                                }
                                                i0Var3.s(z2);
                                                i0Var3.s(true);
                                            } else {
                                                i0Var3.c0();
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, true, -131258730)))).R(bVar.f8722a);
                                    return b2Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new p1(t1VarR, 13));
                                }
                            };
                            i0Var2.t0(function5);
                            objU = function5;
                        }
                        f0.b(qVarE2, (Function2) objU, i0Var2, 6, 0);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(list, str, j2, function1, function2, i2) { // from class: in.swiggy.android.widget.stacked.widget.compose.h

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f78398a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f78399c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f78400d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f78401e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    v.r(this.f78398a, this.b, this.f78399c, this.f78400d, this.f78401e, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void s(final String str, final BusinessLine businessLine, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-856453523);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(businessLine.ordinal()) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (str != null) {
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 != null) {
                    coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().widthPixels, -1, 240, businessLine, str2, false, false, false, false), ImageBucket.PASSIVE, i0Var, 48), null, qVar, null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, (i3 & 896) | 1572912, 952);
                }
                y1VarW.f6839d = function2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i4 = 0;
                function2 = new Function2(str, businessLine, qVar, i2, i4) { // from class: in.swiggy.android.widget.stacked.widget.compose.e

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f78347a;
                    public final /* synthetic */ String b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ BusinessLine f78348c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f78349d;

                    {
                        this.f78347a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f78347a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                v.s(this.b, this.f78348c, this.f78349d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                v.s(this.b, this.f78348c, this.f78349d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function2;
            }
            return;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(str, businessLine, qVar, i2, i5) { // from class: in.swiggy.android.widget.stacked.widget.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78347a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ BusinessLine f78348c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f78349d;

                {
                    this.f78347a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f78347a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            v.s(this.b, this.f78348c, this.f78349d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            v.s(this.b, this.f78348c, this.f78349d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void t(in.swiggy.android.widget.stacked.widget.compose.kit.q qVar, String str, y yVar, in.swiggy.android.widget.compose.factory.a aVar, BusinessLine businessLine, androidx.compose.runtime.m mVar, int i2) {
        BusinessLine businessLine2;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.ui.q qVarI;
        String str2 = str;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1860984000);
        int i3 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(str2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3 | (i0Var2.e(businessLine.ordinal()) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.ui.q qVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(qVar2, 1.0f);
            Float f2 = qVar.A;
            if (f2 != null && (qVarI = n2.i(f2.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar2)) != null) {
                qVar2 = qVarI;
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVar2);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z2 = qVar.f78498f;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2) {
                i0Var2.j0(-1086977044);
                int i5 = u.f78555a[qVar.f78497e.ordinal()];
                if (i5 == 1) {
                    z = false;
                    i0Var2.j0(-1086896196);
                    kotlinx.collections.immutable.b bVar = qVar.f78496d;
                    boolean z3 = qVar.G;
                    int i6 = i4 & 896;
                    boolean z4 = i6 == 256;
                    Object objU = i0Var2.U();
                    if (z4 || objU == w0Var) {
                        objU = new in.swiggy.android.widget.dish.compose.a(yVar, 26);
                        i0Var2.t0(objU);
                    }
                    Function1 function1 = (Function1) objU;
                    boolean z5 = i6 == 256;
                    Object objU2 = i0Var2.U();
                    if (z5 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.dish.compose.a(yVar, 27);
                        i0Var2.t0(objU2);
                    }
                    str2 = str;
                    f(bVar, str2, function1, (Function1) objU2, z3, i0Var2, i4 & 112);
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    if (i5 != 2) {
                        throw defpackage.w.y(1766051542, i0Var2, false);
                    }
                    i0Var2.j0(-1086291324);
                    kotlinx.collections.immutable.b bVar2 = qVar.f78496d;
                    long jY = y(qVar.f78501i, i0Var2);
                    int i7 = i4 & 896;
                    boolean z6 = i7 == 256;
                    Object objU3 = i0Var2.U();
                    if (z6 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.widget.dish.compose.a(yVar, 28);
                        i0Var2.t0(objU3);
                    }
                    Function1 function2 = (Function1) objU3;
                    boolean z7 = i7 == 256;
                    Object objU4 = i0Var2.U();
                    if (z7 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.widget.dish.compose.a(yVar, 29);
                        i0Var2.t0(objU4);
                    }
                    Function1 function3 = (Function1) objU4;
                    i0Var = i0Var2;
                    z = false;
                    r(bVar2, str2, jY, function2, function3, i0Var, i4 & 112);
                    i0Var.s(false);
                    str2 = str;
                }
            } else {
                i0Var = i0Var2;
                z = false;
                i0Var.j0(-1108942280);
            }
            i0Var.s(z);
            in.swiggy.android.widget.stacked.widget.compose.kit.f fVar = (in.swiggy.android.widget.stacked.widget.compose.kit.f) qVar.x.get(str2);
            if (fVar == null) {
                i0Var.j0(-1085641751);
                i0Var.s(z);
                businessLine2 = businessLine;
            } else {
                i0Var.j0(-1085641750);
                boolean z8 = ((i4 & 112) == 32 ? true : z) | ((i4 & 896) == 256 ? true : z);
                Object objU5 = i0Var.U();
                if (z8 || objU5 == w0Var) {
                    objU5 = new in.swiggy.android.widget.deal.and.offer.compose.i(yVar, str2, 5);
                    i0Var.t0(objU5);
                }
                businessLine2 = businessLine;
                o(fVar, businessLine2, (Function0) objU5, i0Var, (i4 >> 9) & 112);
                i0Var.s(z);
            }
            k(qVar, str2, yVar, aVar, qVar.A, i0Var, i4 & 8190);
            i0Var.s(true);
        } else {
            businessLine2 = businessLine;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(qVar, str, yVar, aVar, businessLine2, i2, 25);
        }
    }

    public static final void u(in.swiggy.android.widget.stacked.widget.compose.kit.p pVar, BusinessLine businessLine, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        Function1 function1;
        Function2 function2;
        androidx.compose.ui.n nVar;
        boolean z2;
        boolean z3;
        in.swiggy.android.widget.stacked.widget.compose.kit.p pVar2 = pVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(90349886);
        int i3 = i2 | (i0Var.g(pVar2) ? 4 : 2) | (i0Var.e(businessLine.ordinal()) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = pVar2.b;
            boolean z4 = str == null || StringsKt.T(str);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), pVar2.f78484c, pVar2.f78485d, pVar2.f78486e, pVar2.f78487f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            boolean z5 = z4;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            String str2 = pVar.f78494m;
            if (str2 == null) {
                i0Var.j0(-379924000);
                i0Var.s(false);
                function1 = function7;
                function2 = function4;
            } else {
                i0Var.j0(-379923999);
                int i4 = ((i3 << 3) & 896) | 27696;
                function1 = function7;
                function2 = function4;
                b(str2, 24, businessLine, ImageBucket.MODERATE_LOW, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, i4);
                i0Var.s(false);
            }
            int i5 = (i3 << 3) & 7168;
            c(pVar.f78483a, pVar.f78488g, pVar.f78489h, z, new androidx.compose.foundation.layout.r1(1.0f, true), 2, i0Var, 1769472 | i5, 0);
            i0Var = i0Var;
            if (z5) {
                nVar = r16;
                z2 = false;
                z3 = true;
                pVar2 = pVar;
                i0Var.j0(-395816118);
            } else {
                i0Var.j0(-379154362);
                androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(r16, function0);
                i0Var.j0(1043118094);
                z2 z2Var = e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var.getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarC, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                pVar2 = pVar;
                String str3 = pVar2.b;
                if (str3 == null) {
                    str3 = "";
                }
                c(str3, pVar2.n, pVar2.o, z, null, 0, i0Var, i5 | 196608, 80);
                i0Var = i0Var;
                in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar;
                }
                IconColor iconColor = pVar2.p;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                nVar = nVar2;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), iconColor, false, i0Var, 48, 16);
                z3 = true;
                i0Var.s(true);
                z2 = false;
            }
            i0Var.s(z2);
            i0Var.s(z3);
            String str4 = pVar2.f78490i;
            if (str4 == null) {
                i0Var.j0(1022756445);
                i0Var.s(z2);
            } else {
                i0Var.j0(1022756446);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                x.g(str4, pVar2.f78491j, pVar2.f78492k, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, pVar2.f78493l, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(z2);
            }
            i0Var.s(z3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(pVar2, businessLine, z, function0, i2, 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v28 */
    public static final void v(final in.swiggy.android.widget.stacked.widget.compose.kit.q qVar, final y yVar, final in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        Object next;
        long j2;
        boolean z;
        in.swiggy.android.widget.stacked.widget.compose.kit.q qVar2;
        ?? r5;
        androidx.compose.runtime.i0 i0Var2;
        y yVar2;
        qVar.getClass();
        yVar.getClass();
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-253154000);
        int i3 = i2 | (i0Var3.g(qVar) ? 4 : 2) | (i0Var3.g(yVar) ? 32 : 16) | (i0Var3.i(aVar) ? 256 : 128);
        if (i0Var3.Z(i3 & 1, (i3 & 147) != 146)) {
            kotlinx.coroutines.flow.p0 p0Var = qVar.f78499g;
            float f2 = qVar.o;
            float f3 = qVar.n;
            float f4 = qVar.f78505m;
            float f5 = qVar.f78504l;
            boolean z2 = qVar.f78503k;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            in.swiggy.android.widget.stacked.widget.compose.kit.p pVar = qVar.E;
            if (qVar.F) {
                i0Var3.j0(252073172);
                int i4 = i3 << 3;
                a(qVar, (String) y2VarCollectAsStateWithLifecycle.getValue(), yVar, aVar, i0Var3, (i4 & 7168) | (i3 & 14) | (i4 & 896));
                i0Var3.s(false);
                y1VarW = i0Var3.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(qVar, yVar, aVar, i2, i5) { // from class: in.swiggy.android.widget.stacked.widget.compose.d

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f78344a;
                    public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.q b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ y f78345c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f78346d;

                    {
                        this.f78344a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = this.f78344a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                v.v(this.b, this.f78345c, this.f78346d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                v.v(this.b, this.f78345c, this.f78346d, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var3.j0(245231410);
                i0Var3.s(false);
                i0Var3.j0(252336020);
                i0Var3.s(false);
                in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.widget.im.cross.sell.compose.i.cross_sell_color);
                in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.widget.im.cross.sell.compose.i.cross_sell_bg_color);
                i0Var3.j0(468356887);
                w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                wVar.Q1();
                androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(qVar.q, qVar.r, qVar.s, qVar.t);
                Iterator<E> it = qVar.f78496d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((in.swiggy.android.widget.stacked.widget.compose.kit.g) next).f78464a, (String) y2VarCollectAsStateWithLifecycle.getValue()));
                in.swiggy.android.widget.stacked.widget.compose.kit.g gVar = (in.swiggy.android.widget.stacked.widget.compose.kit.g) next;
                a0 a0VarZ = z(gVar != null ? gVar.p : null);
                a0 a0VarZ2 = z(qVar.f78502j);
                if (a0VarZ != null) {
                    j2 = a0VarZ.f7017a;
                } else if (a0VarZ2 != null) {
                    j2 = a0VarZ2.f7017a;
                } else {
                    j2 = z2 ? b : a0.f7014j;
                }
                boolean z3 = (a0VarZ == null && a0VarZ2 == null && !z2) ? false : true;
                c2 c2Var = z3 ? new c2(f5, f4, f3, f2) : androidx.compose.foundation.layout.k.a();
                c2 c2VarA = z3 ? androidx.compose.foundation.layout.k.a() : new c2(f5, f4, f3, f2);
                BusinessLine businessLine = qVar.y == ThemeColorMode.InstamartLight ? BusinessLine.Instamart : BusinessLine.Food;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.j(n2.w(n2.e(nVar, 1.0f), null, 3), c2Var), fVarC), j2, i0.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var3.j0(254727330);
                i0Var3.s(false);
                androidx.compose.ui.q qVarThen = qVarK.then(nVar);
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var3, 0);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var3, a0VarA, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var3, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var3, numValueOf, function5);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var3, function1);
                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD, function6);
                in.swiggy.android.widget.stacked.widget.compose.kit.c cVar = qVar.u;
                if (cVar == null) {
                    i0Var3.j0(-803640417);
                    i0Var3.s(false);
                    z = false;
                } else {
                    z = false;
                    i0Var3.j0(-803640416);
                    j(cVar, i0Var3, 0);
                    i0Var3.s(false);
                }
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarE);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD, function3);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, i0Var3, function5, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function6);
                s(qVar.w, businessLine, androidx.compose.foundation.layout.w.f3660a.b(nVar), i0Var3, 0);
                androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(n2.e(nVar, 1.0f), c2VarA);
                androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var3, 0);
                int iHashCode3 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarJ);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, a0VarA2, function3);
                androidx.compose.runtime.j.r(i0Var3, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var3, function5, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD3, function6);
                if (pVar != null) {
                    i0Var3.j0(2114555145);
                    BusinessLine businessLine2 = businessLine;
                    boolean z4 = qVar.G;
                    boolean z5 = (r7 & 112) == 32;
                    Object objU = i0Var3.U();
                    if (z5 || objU == androidx.compose.runtime.l.f6605a) {
                        yVar2 = yVar;
                        objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar2, 24);
                        i0Var3.t0(objU);
                    } else {
                        yVar2 = yVar;
                    }
                    u(pVar, businessLine2, z4, (Function0) objU, i0Var3, 0);
                    int i6 = i3 << 3;
                    t(qVar, (String) y2VarCollectAsStateWithLifecycle.getValue(), yVar2, aVar, businessLine2, i0Var3, (r7 & 14) | (i6 & 896) | (i6 & 7168));
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    i0Var4.s(false);
                    r5 = 0;
                    qVar2 = qVar;
                    i0Var2 = i0Var4;
                } else {
                    i0Var3.j0(2116664912);
                    int i7 = r7 << 3;
                    qVar2 = qVar;
                    t(qVar2, (String) y2VarCollectAsStateWithLifecycle.getValue(), yVar, aVar, businessLine, i0Var3, (r7 & 14) | (i7 & 896) | (i7 & 7168));
                    androidx.compose.runtime.i0 i0Var5 = i0Var3;
                    r5 = 0;
                    i0Var5.s(false);
                    i0Var2 = i0Var5;
                }
                i0Var2.s(true);
                i0Var2.s(true);
                in.swiggy.android.widget.stacked.widget.compose.kit.c cVar2 = qVar2.v;
                if (cVar2 == null) {
                    i0Var2.j0(-800568193);
                } else {
                    i0Var2.j0(-800568192);
                    j(cVar2, i0Var2, r5);
                }
                i0Var2.s(r5);
                i0Var2.s(true);
                i0Var = i0Var2;
            }
            y1VarW.f6839d = function2;
        }
        i0Var3.c0();
        i0Var = i0Var3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            function2 = new Function2(qVar, yVar, aVar, i2, i8) { // from class: in.swiggy.android.widget.stacked.widget.compose.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f78344a;
                public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ y f78345c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f78346d;

                {
                    this.f78344a = i8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f78344a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            v.v(this.b, this.f78345c, this.f78346d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            v.v(this.b, this.f78345c, this.f78346d, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final float w(in.swiggy.android.widget.compose.kit.c2 c2Var, float f2, float f3) {
        float fX = x(c2Var, f2, f3);
        in.swiggy.android.widget.griddishfirst.view.di.a aVarJ = c2Var.j();
        if (aVarJ instanceof e2) {
            return ((e2) aVarJ).b;
        }
        if (aVarJ instanceof in.swiggy.android.widget.compose.kit.i2) {
            return fX * ((in.swiggy.android.widget.compose.kit.i2) aVarJ).b;
        }
        if (aVarJ instanceof k2) {
            return f2 * ((k2) aVarJ).b;
        }
        return aVarJ instanceof f2 ? f3 * ((f2) aVarJ).b : f2;
    }

    public static final float x(in.swiggy.android.widget.compose.kit.c2 c2Var, float f2, float f3) {
        in.swiggy.android.widget.griddishfirst.view.di.a aVarM = c2Var.m();
        if (aVarM instanceof k2) {
            return f2 * ((k2) aVarM).b;
        }
        if (aVarM instanceof f2) {
            return f3 * ((f2) aVarM).b;
        }
        return aVarM instanceof e2 ? ((e2) aVarM).b : f2;
    }

    public static final long y(TextColor textColor, androidx.compose.runtime.m mVar) {
        switch (u.f78556c[textColor.ordinal()]) {
            case 1:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.j0(-321036155);
                i0Var.j0(468356887);
                return com.airbnb.lottie.compose.a.D(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            case 2:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.j0(-321033937);
                i0Var2.j0(468356887);
                return com.airbnb.lottie.compose.a.a(i0Var2, false, (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            case 3:
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                i0Var3.j0(-321031343);
                i0Var3.j0(468356887);
                w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                long jR0 = wVar.r0();
                i0Var3.s(false);
                return jR0;
            case 4:
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
                i0Var4.j0(-321028720);
                i0Var4.j0(468356887);
                w wVar2 = (w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var4.s(false);
                long jL1 = wVar2.l1();
                i0Var4.s(false);
                return jL1;
            case 5:
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
                i0Var5.j0(-321026162);
                i0Var5.j0(468356887);
                w wVar3 = (w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var5.s(false);
                long j2 = wVar3.j();
                i0Var5.s(false);
                return j2;
            case 6:
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
                i0Var6.j0(-321023567);
                i0Var6.j0(468356887);
                w wVar4 = (w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var6.s(false);
                long jB = wVar4.B();
                i0Var6.s(false);
                return jB;
            case 7:
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
                i0Var7.j0(-321021011);
                i0Var7.j0(468356887);
                w wVar5 = (w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var7.s(false);
                long jF = wVar5.f();
                i0Var7.s(false);
                return jF;
            default:
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
                i0Var8.j0(-321019505);
                i0Var8.j0(468356887);
                return com.airbnb.lottie.compose.a.a(i0Var8, false, (w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b), false);
        }
    }

    public static final a0 z(String str) {
        Object failure;
        if (str == null || StringsKt.T(str) || !kotlin.text.x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new a0(i0.b(Color.parseColor(StringsKt.u0(str).toString())));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (a0) (failure instanceof Result.Failure ? null : failure);
    }
}
