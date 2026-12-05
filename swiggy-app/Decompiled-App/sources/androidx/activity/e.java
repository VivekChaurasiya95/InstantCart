package androidx.activity;

import android.app.ActivityManager;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Bundle;
import androidx.camera.camera2.internal.t2;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u0;
import androidx.compose.foundation.k1;
import androidx.compose.foundation.m1;
import androidx.compose.foundation.n2;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.text.y0;
import androidx.compose.foundation.w1;
import androidx.compose.material.b1;
import androidx.compose.material.c1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w2;
import coil3.size.Scale;
import com.caverock.androidsvg.j2;
import com.caverock.androidsvg.s0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f160a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x014f A[PHI: r6 r7
  0x014f: PHI (r6v4 int) = (r6v3 int), (r6v3 int), (r6v10 int), (r6v10 int) binds: [B:49:0x00e5, B:50:0x00e7, B:70:0x0137, B:73:0x0141] A[DONT_GENERATE, DONT_INLINE]
  0x014f: PHI (r7v6 int) = (r7v5 int), (r7v5 int), (r7v10 int), (r7v10 int) binds: [B:49:0x00e5, B:50:0x00e7, B:70:0x0137, B:73:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0153  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x016f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0184  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        androidx.compose.ui.autofill.c cVar;
        int largeMemoryClass;
        Throwable th;
        in.swiggy.android.mndutils.n nVar;
        float fD;
        float fC;
        s0 s0Var;
        s0 s0Var2;
        String str;
        coil3.j gVar;
        float fMax;
        int i2 = this.f160a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = ComponentActivity.f114h;
                ((ComponentActivity) obj).reportFullyDrawn();
                return Unit.f87273a;
            case 1:
                return Float.valueOf(androidx.compose.animation.core.r.i(((kotlinx.coroutines.d0) obj).getCoroutineContext()));
            case 2:
                u0 u0Var = (u0) obj;
                q1 q1Var = u0Var.f2677f;
                u0Var.f2678g = q1Var != null ? ((Number) q1Var.f2640l.getValue()).longValue() : 0L;
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) ((w2) ((k1) obj).u).getValue();
                return new androidx.compose.ui.geometry.b(c0Var != null ? c0Var.e0(0L) : 9205357640488583168L);
            case 4:
                r1 r1Var = (r1) obj;
                if (r1Var.b1() <= r1Var.a1()) {
                    return null;
                }
                ((m1) ((w2) r1Var.w).getValue()).getClass();
                return Float.valueOf(r1Var.c1() + r1Var.b1());
            case 5:
                n2 n2Var = (n2) obj;
                androidx.compose.foundation.f fVar = (androidx.compose.foundation.f) androidx.compose.ui.node.c0.a(n2Var, w1.f5319a);
                n2Var.A = fVar;
                n2Var.B = fVar != null ? new androidx.compose.foundation.e(fVar.f3032a, fVar.b, fVar.f3033c, fVar.f3034d) : null;
                return Unit.f87273a;
            case 6:
                return new androidx.compose.foundation.lazy.grid.y((androidx.compose.foundation.lazy.layout.l) obj, 0, 0);
            case 7:
                androidx.compose.foundation.selection.j jVar = (androidx.compose.foundation.selection.j) obj;
                jVar.O.invoke(Boolean.valueOf(!jVar.N));
                return Unit.f87273a;
            case 8:
                return (androidx.compose.ui.text.h) obj;
            case 9:
                androidx.compose.ui.text.font.h0 h0Var = ((y0) obj).v;
                if (h0Var == null) {
                    throw defpackage.w.x("Font resolution state is not set.");
                }
                h0Var.getValue();
                return Unit.f87273a;
            case 10:
                return new androidx.compose.ui.unit.k(((androidx.compose.ui.unit.l) obj).b());
            case 11:
                return ((androidx.compose.foundation.text.contextmenu.provider.e) obj).G();
            case 12:
                ((androidx.compose.foundation.text.contextmenu.data.g) obj).close();
                return Unit.f87273a;
            case 13:
                return androidx.compose.foundation.text.contextmenu.internal.x.b((RemoteAction) obj);
            case 14:
                androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j((androidx.compose.foundation.text.input.internal.g) obj);
                if (!f0VarJ.u) {
                    androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) androidx.compose.ui.node.i0.a(f0VarJ);
                    if (androidx.compose.ui.platform.u.f() && (cVar = uVar.N) != null) {
                        cVar.c(f0VarJ);
                    }
                }
                return Unit.f87273a;
            case 15:
                androidx.compose.foundation.text.modifiers.m mVar = (androidx.compose.foundation.text.modifiers.m) obj;
                mVar.A = null;
                androidx.compose.ui.node.c0.e(mVar);
                androidx.compose.ui.node.c0.d(mVar);
                androidx.compose.ui.node.k.f(mVar);
                return Boolean.TRUE;
            case 16:
                androidx.compose.ui.unit.d dVarA = ((c1) obj).a();
                androidx.compose.animation.core.w1 w1Var = b1.f5454a;
                return Float.valueOf(dVarA.v0(400.0f));
            case 17:
                return Float.valueOf(((androidx.compose.ui.unit.d) obj).v0(125.0f));
            case 18:
                androidx.compose.ui.node.k.f((androidx.compose.material.ripple.a) obj);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ((androidx.compose.runtime.i0) obj).o();
            case 20:
                androidx.savedstate.g gVar2 = ((androidx.compose.runtime.saveable.i) obj).f6684c;
                if (gVar2 != null) {
                    p0.c();
                    Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    gVar2.b(bundleG);
                    if (!bundleG.isEmpty()) {
                        return bundleG;
                    }
                }
                return null;
            case 21:
                androidx.compose.ui.text.platform.style.d dVar = (androidx.compose.ui.text.platform.style.d) obj;
                h1 h1Var = dVar.f8612c;
                if (((androidx.compose.ui.geometry.e) ((w2) h1Var).getValue()).f7003a == 9205357640488583168L || androidx.compose.ui.geometry.e.e(((androidx.compose.ui.geometry.e) ((w2) h1Var).getValue()).f7003a)) {
                    return null;
                }
                return dVar.f8611a.b(((androidx.compose.ui.geometry.e) ((w2) h1Var).getValue()).f7003a);
            case 22:
                ((androidx.activity.compose.g) obj).invoke();
                return Unit.f87273a;
            case 23:
                ComposeHostRoute[] composeHostRouteArr = (ComposeHostRoute[]) obj;
                ComposeHostRoute[] composeHostRouteArr2 = (ComposeHostRoute[]) Arrays.copyOf(composeHostRouteArr, composeHostRouteArr.length);
                Object[] objArrCopyOf = Arrays.copyOf(composeHostRouteArr2, composeHostRouteArr2.length);
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(kotlin.collections.x.S(objArrCopyOf));
                return new androidx.navigation3.runtime.f(snapshotStateList);
            case 24:
                return ((in.swiggy.android.web.intentChooser.a) obj).l(":memory:");
            case 25:
                return kotlin.collections.z.c((Pair) obj);
            case 26:
                Context context = (Context) ((org.jose4j.jwa.e) obj).b;
                double d2 = 0.2d;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d2 = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE > d2 || d2 > 1.0d) {
                    com.google.gson.internal.c.t("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                coil.memory.f fVar2 = new coil.memory.f(1);
                try {
                    Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService2;
                    largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new coil3.memory.d(new androidx.camera.core.streamsharing.h((long) (d2 * ((long) largeMemoryClass) * FileUtils.ONE_MB), fVar2), fVar2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return coil3.decode.c.b((coil3.decode.c) obj);
            case 28:
                return (coil3.disk.h) ((coil3.o) obj).f13767a.f13694e.getF87262a();
            default:
                coil3.svg.f fVar3 = (coil3.svg.f) obj;
                coil3.decode.n nVar2 = fVar3.f13861a;
                boolean z = fVar3.f13865f;
                coil3.request.l lVar = fVar3.b;
                BufferedSource bufferedSourceSource = nVar2.source();
                try {
                    fVar3.f13862c.getClass();
                    nVar = new in.swiggy.android.mndutils.n(new j2().f(bufferedSourceSource.v1()));
                    try {
                        bufferedSourceSource.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        bufferedSourceSource.close();
                    } catch (Throwable th4) {
                        kotlin.e.a(th3, th4);
                    }
                    th = th3;
                    nVar = null;
                    break;
                }
                if (th != null) {
                    throw th;
                }
                com.caverock.androidsvg.q1 q1Var2 = (com.caverock.androidsvg.q1) nVar.b;
                s0 s0Var3 = q1Var2.f15804a;
                if (s0Var3 != null) {
                    t2 t2Var = s0Var3.o;
                    RectF rectFH = t2Var == null ? null : t2Var.h();
                    coil3.svg.d dVar2 = rectFH != null ? new coil3.svg.d(rectFH.left, rectFH.top, rectFH.right, rectFH.bottom) : null;
                    if (!fVar3.f13864e || dVar2 == null) {
                        fD = q1Var2.d();
                        fC = q1Var2.c();
                    } else {
                        fD = dVar2.f13855c - dVar2.f13854a;
                        fC = dVar2.f13856d - dVar2.b;
                    }
                    coil3.size.f fVar4 = lVar.b;
                    Scale scale = lVar.f13831c;
                    if (Intrinsics.e(fVar4, coil3.size.f.f13848c)) {
                        float fFloatValue = ((Number) fVar3.f13863d.invoke(lVar.f13830a)).floatValue();
                        if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fD *= fFloatValue;
                        }
                        if (fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fC *= fFloatValue;
                        }
                    }
                    int iB = fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? kotlin.math.c.b(fD) : 512;
                    int iB2 = fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? kotlin.math.c.b(fC) : 512;
                    coil3.size.f fVar5 = lVar.b;
                    androidx.core.view.accessibility.d dVar3 = coil3.request.g.b;
                    long jI = in.swiggy.android.menu.header.s.i(iB, iB2, fVar5, scale, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar3));
                    int i4 = (int) (jI >> 32);
                    int i5 = (int) (jI & 4294967295L);
                    if (fD <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        s0Var = q1Var2.f15804a;
                        if (s0Var != null) {
                            s0Var.r = j2.t("100%");
                            s0Var2 = q1Var2.f15804a;
                            if (s0Var2 != null) {
                                s0Var2.s = j2.t("100%");
                                str = (String) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.svg.b.f13852a);
                                if (str != null) {
                                    com.caverock.androidsvg.q qVar = new com.caverock.androidsvg.q();
                                    qVar.a(str);
                                    nVar.f57224c = qVar;
                                }
                                gVar = new coil3.svg.g(q1Var2, (com.caverock.androidsvg.q) nVar.f57224c, i4, i5);
                                if (z) {
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                    gVar.c(new Canvas(bitmapCreateBitmap));
                                    gVar = new coil3.a(bitmapCreateBitmap);
                                }
                                return new coil3.decode.f(gVar, z);
                            }
                            com.google.gson.internal.c.t("SVG document is empty");
                        } else {
                            com.google.gson.internal.c.t("SVG document is empty");
                        }
                    } else {
                        float f2 = i4;
                        float f3 = i5;
                        coil3.size.f fVar6 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar3);
                        float f4 = f2 / fD;
                        float f5 = f3 / fC;
                        int i6 = coil3.decode.g.f13541a[scale.ordinal()];
                        if (i6 == 1) {
                            fMax = Math.max(f4, f5);
                        } else if (i6 == 2) {
                            fMax = Math.min(f4, f5);
                        } else {
                            androidx.work.impl.model.p.j();
                        }
                        coil3.size.c cVar2 = fVar6.f13849a;
                        if (cVar2 instanceof coil3.size.a) {
                            float f6 = ((coil3.size.a) cVar2).f13846a / fD;
                            if (fMax > f6) {
                                fMax = f6;
                            }
                        }
                        coil3.size.c cVar3 = fVar6.b;
                        if (cVar3 instanceof coil3.size.a) {
                            float f7 = ((coil3.size.a) cVar3).f13846a / fC;
                            if (fMax > f7) {
                                fMax = f7;
                            }
                        }
                        i4 = (int) (fMax * fD);
                        i5 = (int) (fMax * fC);
                        if (dVar2 == null) {
                            float f8 = fD - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            float f9 = fC - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            s0 s0Var4 = q1Var2.f15804a;
                            if (s0Var4 != null) {
                                s0Var4.o = new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8, f9);
                                s0Var = q1Var2.f15804a;
                                if (s0Var != null) {
                                    s0Var.r = j2.t("100%");
                                    s0Var2 = q1Var2.f15804a;
                                    if (s0Var2 != null) {
                                        s0Var2.s = j2.t("100%");
                                        str = (String) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.svg.b.f13852a);
                                        if (str != null) {
                                            com.caverock.androidsvg.q qVar2 = new com.caverock.androidsvg.q();
                                            qVar2.a(str);
                                            nVar.f57224c = qVar2;
                                        }
                                        gVar = new coil3.svg.g(q1Var2, (com.caverock.androidsvg.q) nVar.f57224c, i4, i5);
                                        if (z) {
                                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                            gVar.c(new Canvas(bitmapCreateBitmap2));
                                            gVar = new coil3.a(bitmapCreateBitmap2);
                                        }
                                        return new coil3.decode.f(gVar, z);
                                    }
                                    com.google.gson.internal.c.t("SVG document is empty");
                                } else {
                                    com.google.gson.internal.c.t("SVG document is empty");
                                }
                            } else {
                                com.google.gson.internal.c.t("SVG document is empty");
                            }
                        } else {
                            s0Var = q1Var2.f15804a;
                            if (s0Var != null) {
                                s0Var.r = j2.t("100%");
                                s0Var2 = q1Var2.f15804a;
                                if (s0Var2 != null) {
                                    s0Var2.s = j2.t("100%");
                                    str = (String) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.svg.b.f13852a);
                                    if (str != null) {
                                        com.caverock.androidsvg.q qVar3 = new com.caverock.androidsvg.q();
                                        qVar3.a(str);
                                        nVar.f57224c = qVar3;
                                    }
                                    gVar = new coil3.svg.g(q1Var2, (com.caverock.androidsvg.q) nVar.f57224c, i4, i5);
                                    if (z) {
                                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                        gVar.c(new Canvas(bitmapCreateBitmap3));
                                        gVar = new coil3.a(bitmapCreateBitmap3);
                                    }
                                    return new coil3.decode.f(gVar, z);
                                }
                                com.google.gson.internal.c.t("SVG document is empty");
                            } else {
                                com.google.gson.internal.c.t("SVG document is empty");
                            }
                        }
                    }
                } else {
                    com.google.gson.internal.c.t("SVG document is empty");
                }
                return null;
        }
    }
}
