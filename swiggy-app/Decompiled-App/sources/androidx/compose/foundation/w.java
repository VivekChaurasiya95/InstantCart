package androidx.compose.foundation;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.runtime.Recomposer$State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.onboarding.GiftIntrigueLaunchSource;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.swiggylytics.core.interfaces.IEventManager;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.models.Batch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5318a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i2) {
        this.f5318a = i2;
        this.b = obj;
    }

    private final Object a(Object obj) throws JSONException {
        in.swiggy.android.overlays.imRatingCrouton.ui.b bVar;
        in.swiggy.android.overlays.imRatingCrouton.ui.a aVar = (in.swiggy.android.overlays.imRatingCrouton.ui.a) this.b;
        int iIntValue = ((Integer) obj).intValue();
        aVar.f61392j.f(iIntValue);
        if (aVar.f61391i != iIntValue) {
            List list = (List) aVar.f61387e.getValue();
            String strA = (list == null || (bVar = (in.swiggy.android.overlays.imRatingCrouton.ui.b) CollectionsKt.W(iIntValue, list)) == null) ? null : bVar.a();
            aVar.f61391i = iIntValue;
            if (strA != null) {
                in.swiggy.android.overlays.imRatingCrouton.util.a.g(aVar.f61385c, aVar.f61390h, strA, null);
            }
        }
        return Unit.f87273a;
    }

    private final Object b(Object obj) {
        in.swiggy.android.overlays.trackCrouton.ui.b bVar;
        ObservableField observableFieldB;
        in.swiggy.android.overlays.trackCrouton.ui.a aVar = (in.swiggy.android.overlays.trackCrouton.ui.a) this.b;
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        int i2 = aVar.f61567l;
        LinkedHashMap linkedHashMap = aVar.f61561f;
        LinkedHashMap linkedHashMap2 = aVar.z;
        if (i2 != iIntValue) {
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                in.swiggy.android.commons.utils.p.c((kotlinx.coroutines.g1) ((Map.Entry) it.next()).getValue());
            }
            linkedHashMap2.clear();
            int i3 = aVar.f61567l;
            in.swiggy.android.overlays.trackCrouton.ui.b bVar2 = (in.swiggy.android.overlays.trackCrouton.ui.b) CollectionsKt.W(i3, CollectionsKt.E0(linkedHashMap.values()));
            boolean z = false;
            if (((bVar2 == null || (observableFieldB = bVar2.b()) == null) ? false : Intrinsics.e(observableFieldB.b, Boolean.TRUE)) && (bVar = (in.swiggy.android.overlays.trackCrouton.ui.b) CollectionsKt.W(i3, CollectionsKt.E0(linkedHashMap.values()))) != null) {
                z = true;
                aVar.c(bVar.a(), true);
            }
            aVar.f61568m.setValue(num);
            if (!z) {
                aVar.f61567l = iIntValue;
            }
            if (!z) {
                aVar.x.invoke(num, CollectionsKt.R(linkedHashMap.keySet(), iIntValue));
            }
            aVar.f();
        }
        return Unit.f87273a;
    }

    private final Object c(Object obj) {
        IEventManager iEventManager = (IEventManager) this.b;
        Batch batch = (Batch) obj;
        batch.getClass();
        iEventManager.b(batch.f85615a);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:376:0x0964  */
    /* JADX WARN: Code duplicated, block: B:389:0x09bb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        androidx.compose.ui.graphics.q qVar;
        int i3;
        androidx.compose.ui.graphics.k0 k0Var;
        androidx.compose.ui.graphics.k0 k0Var2;
        boolean z;
        long j2;
        androidx.compose.ui.graphics.y yVar;
        androidx.compose.ui.graphics.drawscope.b bVar;
        androidx.work.impl.model.z zVar;
        float f2;
        float f3;
        long jY;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        FragmentActivity activity;
        String name;
        int i4 = 15;
        int i5 = 2;
        switch (this.f5318a) {
            case 0:
                a0 a0Var = (a0) this.b;
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                if (dVar.l0() * a0Var.r < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || androidx.compose.ui.geometry.e.c(dVar.f6924a.h()) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return dVar.b(new androidx.activity.m0(8));
                }
                final float fMin = Math.min(androidx.compose.ui.unit.g.c(a0Var.r, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 1.0f : (float) Math.ceil(dVar.l0() * a0Var.r), (float) Math.ceil(androidx.compose.ui.geometry.e.c(dVar.f6924a.h()) / 2.0f));
                final float f4 = fMin / 2.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) - fMin)) << 32);
                float f5 = fMin * 2.0f;
                boolean z2 = f5 > androidx.compose.ui.geometry.e.c(dVar.f6924a.h());
                androidx.compose.ui.graphics.i0 i0VarA = a0Var.t.a(dVar.f6924a.h(), dVar.f6924a.getLayoutDirection(), dVar);
                if (!(i0VarA instanceof androidx.compose.ui.graphics.o0)) {
                    if (!(i0VarA instanceof androidx.compose.ui.graphics.q0)) {
                        boolean z3 = z2;
                        if (!(i0VarA instanceof androidx.compose.ui.graphics.p0)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        final androidx.compose.ui.graphics.w wVar = a0Var.s;
                        final long j3 = z3 ? 0L : jFloatToRawIntBits;
                        final long jH = z3 ? dVar.f6924a.h() : jFloatToRawIntBits2;
                        final androidx.compose.ui.graphics.drawscope.e hVar = z3 ? androidx.compose.ui.graphics.drawscope.g.f7088a : new androidx.compose.ui.graphics.drawscope.h(fMin, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30);
                        return dVar.b(new Function1() { // from class: androidx.compose.foundation.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj2;
                                h0Var.a();
                                androidx.compose.ui.graphics.drawscope.d.A(h0Var, wVar, j3, jH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                                return Unit.f87273a;
                            }
                        });
                    }
                    final androidx.compose.ui.graphics.w wVar2 = a0Var.s;
                    androidx.compose.ui.geometry.d dVar2 = ((androidx.compose.ui.graphics.q0) i0VarA).f7216c;
                    if (com.bumptech.glide.d.f0(dVar2)) {
                        final long j4 = dVar2.f6999e;
                        final androidx.compose.ui.graphics.drawscope.h hVar2 = new androidx.compose.ui.graphics.drawscope.h(fMin, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30);
                        final boolean z4 = z2;
                        return dVar.b(new Function1() { // from class: androidx.compose.foundation.x
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) throws Throwable {
                                long j5;
                                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj2;
                                h0Var.a();
                                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var.f7814a;
                                boolean z5 = z4;
                                androidx.compose.ui.graphics.w wVar3 = wVar2;
                                long j6 = j4;
                                if (z5) {
                                    androidx.compose.ui.graphics.drawscope.d.X(h0Var, wVar3, 0L, 0L, j6, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
                                    float f6 = f4;
                                    if (fIntBitsToFloat < f6) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar2.h() >> 32));
                                        float f7 = fMin;
                                        float f8 = fIntBitsToFloat2 - f7;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) - f7;
                                        androidx.work.impl.model.z zVar2 = bVar2.b;
                                        long jY2 = zVar2.y();
                                        zVar2.k().save();
                                        try {
                                            ((androidx.appcompat.app.v) zVar2.b).g(f7, f7, f8, fIntBitsToFloat3, 0);
                                            j5 = jY2;
                                            try {
                                                androidx.compose.ui.graphics.drawscope.d.X(h0Var, wVar3, 0L, 0L, j6, null, 246);
                                                defpackage.w.C(zVar2, j5);
                                            } catch (Throwable th) {
                                                th = th;
                                                defpackage.w.C(zVar2, j5);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j5 = jY2;
                                        }
                                    } else {
                                        androidx.compose.ui.graphics.drawscope.d.X(h0Var, wVar3, jFloatToRawIntBits, jFloatToRawIntBits2, p.p(j6, f6), hVar2, 208);
                                    }
                                }
                                return Unit.f87273a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    if (a0Var.q == null) {
                        a0Var.q = new u();
                    }
                    u uVar = a0Var.q;
                    uVar.getClass();
                    androidx.compose.ui.graphics.l lVarG = uVar.g();
                    lVarG.l();
                    androidx.compose.ui.graphics.l.d(lVarG, dVar2);
                    if (z5) {
                        i2 = 0;
                    } else {
                        androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                        androidx.compose.ui.graphics.l.d(lVarA, new androidx.compose.ui.geometry.d(fMin, fMin, dVar2.b() - fMin, dVar2.a() - fMin, p.p(dVar2.f6999e, fMin), p.p(dVar2.f7000f, fMin), p.p(dVar2.f7001g, fMin), p.p(dVar2.f7002h, fMin)));
                        i2 = 0;
                        lVarG.j(lVarG, lVarA, 0);
                    }
                    return dVar.b(new y(i2, lVarG, wVar2));
                }
                androidx.compose.ui.graphics.w wVar3 = a0Var.s;
                androidx.compose.ui.graphics.o0 o0Var = (androidx.compose.ui.graphics.o0) i0VarA;
                androidx.compose.ui.graphics.l lVar = o0Var.f7199c;
                if (z2) {
                    return dVar.b(new androidx.activity.compose.i(3, o0Var, wVar3));
                }
                if (wVar3 instanceof androidx.compose.ui.graphics.b1) {
                    qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.c(1.0f, ((androidx.compose.ui.graphics.b1) wVar3).f7023a, 14), 5);
                    i3 = 1;
                } else {
                    qVar = null;
                    i3 = 0;
                }
                androidx.compose.ui.geometry.c cVarG = lVar.g();
                float f6 = cVarG.b;
                float f7 = cVarG.f6993a;
                if (a0Var.q == null) {
                    a0Var.q = new u();
                }
                u uVar2 = a0Var.q;
                uVar2.getClass();
                androidx.compose.ui.graphics.l lVarG2 = uVar2.g();
                lVarG2.l();
                androidx.compose.ui.graphics.l.c(lVarG2, cVarG);
                lVarG2.j(lVarG2, lVar, 0);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                long jCeil = (((long) ((int) Math.ceil(cVarG.f6995d - f6))) & 4294967295L) | (((long) ((int) Math.ceil(cVarG.f6994c - f7))) << 32);
                u uVar3 = a0Var.q;
                uVar3.getClass();
                androidx.compose.ui.graphics.i iVarF = uVar3.f5310a;
                androidx.compose.ui.graphics.y yVar2 = uVar3.b;
                if (iVarF != null) {
                    Bitmap.Config config = iVarF.f7116a.getConfig();
                    config.getClass();
                    k0Var = new androidx.compose.ui.graphics.k0(androidx.compose.ui.autofill.s.f(config));
                } else {
                    k0Var = null;
                }
                if (k0Var != null && k0Var.f7124a == 0) {
                    z = true;
                } else {
                    if (iVarF != null) {
                        Bitmap.Config config2 = iVarF.f7116a.getConfig();
                        config2.getClass();
                        k0Var2 = new androidx.compose.ui.graphics.k0(androidx.compose.ui.autofill.s.f(config2));
                    } else {
                        k0Var2 = null;
                    }
                    if (k0Var2 != null && i3 == k0Var2.f7124a) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                try {
                    try {
                        if (iVarF != null && yVar2 != null) {
                            j2 = jCeil;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32));
                            Bitmap bitmap = iVarF.f7116a;
                            if (fIntBitsToFloat <= bitmap.getWidth()) {
                                yVar = yVar2;
                                if (Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L)) > bitmap.getHeight() || !z) {
                                }
                            }
                            bVar = uVar3.f5311c;
                            if (bVar == null) {
                                bVar = new androidx.compose.ui.graphics.drawscope.b();
                                uVar3.f5311c = bVar;
                            }
                            zVar = bVar.b;
                            androidx.compose.ui.graphics.drawscope.a aVar = bVar.f7083a;
                            long jG0 = com.facebook.appevents.cloudbridge.c.g0(j2);
                            LayoutDirection layoutDirection = dVar.f6924a.getLayoutDirection();
                            androidx.compose.ui.graphics.drawscope.b bVar2 = bVar;
                            androidx.compose.ui.unit.d dVar3 = aVar.f7080a;
                            androidx.compose.ui.graphics.q qVar2 = qVar;
                            LayoutDirection layoutDirection2 = aVar.b;
                            androidx.compose.ui.graphics.y yVar3 = aVar.f7081c;
                            long j5 = aVar.f7082d;
                            aVar.f7080a = dVar;
                            aVar.b = layoutDirection;
                            aVar.f7081c = yVar;
                            aVar.f7082d = jG0;
                            androidx.compose.ui.graphics.c cVar = (androidx.compose.ui.graphics.c) yVar;
                            cVar.save();
                            androidx.compose.ui.graphics.drawscope.d.j(bVar2, androidx.compose.ui.graphics.a0.b, 0L, jG0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 58);
                            f2 = -f7;
                            f3 = -f6;
                            ((androidx.appcompat.app.v) zVar.b).B(f2, f3);
                            androidx.compose.ui.graphics.drawscope.d.i0(bVar2, o0Var.f7199c, wVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 52);
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (bVar2.h() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (bVar2.h() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (bVar2.h() & 4294967295L));
                            long jE0 = bVar2.E0();
                            androidx.compose.ui.graphics.i iVar = iVarF;
                            jY = zVar.y();
                            zVar.k().save();
                            ((androidx.appcompat.app.v) zVar.b).x(fIntBitsToFloat2, fIntBitsToFloat3, jE0);
                            androidx.compose.ui.graphics.drawscope.d.i0(bVar2, lVarG2, wVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 28);
                            zVar.k().a();
                            zVar.T(jY);
                            ((androidx.appcompat.app.v) zVar.b).B(-f2, -f3);
                            cVar.a();
                            aVar.f7080a = dVar3;
                            aVar.b = layoutDirection2;
                            aVar.f7081c = yVar3;
                            aVar.f7082d = j5;
                            iVar.f7116a.prepareToDraw();
                            ref$ObjectRef.f87429a = iVar;
                            return dVar.b(new z(cVarG, ref$ObjectRef, j2, qVar2, 0));
                        }
                        j2 = jCeil;
                        ((androidx.appcompat.app.v) zVar.b).x(fIntBitsToFloat2, fIntBitsToFloat3, jE0);
                        androidx.compose.ui.graphics.drawscope.d.i0(bVar2, lVarG2, wVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 28);
                        zVar.k().a();
                        zVar.T(jY);
                        ((androidx.appcompat.app.v) zVar.b).B(-f2, -f3);
                        cVar.a();
                        aVar.f7080a = dVar3;
                        aVar.b = layoutDirection2;
                        aVar.f7081c = yVar3;
                        aVar.f7082d = j5;
                        iVar.f7116a.prepareToDraw();
                        ref$ObjectRef.f87429a = iVar;
                        return dVar.b(new z(cVarG, ref$ObjectRef, j2, qVar2, 0));
                    } catch (Throwable th) {
                        zVar.k().a();
                        zVar.T(jY);
                        throw th;
                    }
                    androidx.compose.ui.graphics.drawscope.d.i0(bVar2, o0Var.f7199c, wVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 52);
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (bVar2.h() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (bVar2.h() >> 32));
                    float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (bVar2.h() & 4294967295L));
                    long jE1 = bVar2.E0();
                    androidx.compose.ui.graphics.i iVar2 = iVarF;
                    jY = zVar.y();
                    zVar.k().save();
                } catch (Throwable th2) {
                    ((androidx.appcompat.app.v) zVar.b).B(-f2, -f3);
                    throw th2;
                }
                iVarF = com.google.android.play.core.appupdate.b.F((int) (j2 >> 32), (int) (j2 & 4294967295L), i3, 24);
                uVar3.f5310a = iVarF;
                androidx.compose.ui.graphics.c cVarA = com.facebook.appevents.internal.e.a(iVarF);
                uVar3.b = cVarA;
                yVar = cVarA;
                bVar = uVar3.f5311c;
                if (bVar == null) {
                    bVar = new androidx.compose.ui.graphics.drawscope.b();
                    uVar3.f5311c = bVar;
                }
                zVar = bVar.b;
                androidx.compose.ui.graphics.drawscope.a aVar2 = bVar.f7083a;
                long jG1 = com.facebook.appevents.cloudbridge.c.g0(j2);
                LayoutDirection layoutDirection3 = dVar.f6924a.getLayoutDirection();
                androidx.compose.ui.graphics.drawscope.b bVar3 = bVar;
                androidx.compose.ui.unit.d dVar4 = aVar2.f7080a;
                androidx.compose.ui.graphics.q qVar3 = qVar;
                LayoutDirection layoutDirection4 = aVar2.b;
                androidx.compose.ui.graphics.y yVar4 = aVar2.f7081c;
                long j6 = aVar2.f7082d;
                aVar2.f7080a = dVar;
                aVar2.b = layoutDirection3;
                aVar2.f7081c = yVar;
                aVar2.f7082d = jG1;
                androidx.compose.ui.graphics.c cVar2 = (androidx.compose.ui.graphics.c) yVar;
                cVar2.save();
                androidx.compose.ui.graphics.drawscope.d.j(bVar3, androidx.compose.ui.graphics.a0.b, 0L, jG1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 58);
                f2 = -f7;
                f3 = -f6;
                ((androidx.appcompat.app.v) zVar.b).B(f2, f3);
                break;
            case 1:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                androidx.compose.ui.semantics.y.h(b0Var, (String) this.b);
                androidx.compose.ui.semantics.y.l(b0Var, 5);
                return Unit.f87273a;
            case 2:
                androidx.compose.foundation.text.i2 i2Var = (androidx.compose.foundation.text.i2) this.b;
                float fFloatValue = ((Float) obj).floatValue();
                androidx.compose.runtime.q2 q2Var = i2Var.f4769a;
                float fI = q2Var.i() + fFloatValue;
                androidx.compose.runtime.q2 q2Var2 = i2Var.b;
                if (fI > q2Var2.i()) {
                    fFloatValue = q2Var2.i() - q2Var.i();
                } else if (fI < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = -q2Var.i();
                }
                q2Var.j(q2Var.i() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 3:
                androidx.compose.foundation.text.contextmenu.modifier.c cVar3 = (androidx.compose.foundation.text.contextmenu.modifier.c) this.b;
                cVar3.q.invoke((androidx.compose.foundation.text.contextmenu.builder.a) obj, androidx.compose.ui.node.c0.a(cVar3, AndroidCompositionLocals_androidKt.b));
                return Unit.f87273a;
            case 4:
                return new androidx.compose.foundation.text.o0((androidx.compose.foundation.text.contextmenu.provider.c) this.b, i5);
            case 5:
                ArrayList arrayList = (ArrayList) this.b;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    s1Var.f((androidx.compose.ui.layout.t1) arrayList.get(i6), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            case 6:
                ((androidx.compose.runtime.s) this.b).d(obj);
                return Unit.f87273a;
            case 7:
                androidx.compose.runtime.d2 d2Var = (androidx.compose.runtime.d2) this.b;
                Throwable th3 = (Throwable) obj;
                CancellationException cancellationExceptionA = kotlinx.coroutines.f.a("Recomposer effect job completed", th3);
                synchronized (d2Var.f6430c) {
                    try {
                        kotlinx.coroutines.g1 g1Var = d2Var.f6431d;
                        if (g1Var != null) {
                            d2Var.u.k(Recomposer$State.ShuttingDown);
                            g1Var.e(cancellationExceptionA);
                            d2Var.r = null;
                            g1Var.E(new androidx.activity.compose.i(25, d2Var, th3));
                        } else {
                            d2Var.f6432e = cancellationExceptionA;
                            d2Var.u.k(Recomposer$State.ShutDown);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return Unit.f87273a;
            case 8:
                androidx.compose.runtime.k2 k2Var = (androidx.compose.runtime.k2) this.b;
                kotlinx.coroutines.channels.p pVar = k2Var.f6602f;
                pVar.getClass();
                if (!Intrinsics.e(k2Var.f6602f, pVar)) {
                    androidx.compose.runtime.s1.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                androidx.collection.q0 q0Var = k2Var.f6601e;
                Object obj2 = k2Var.f6599c;
                if (q0Var != null) {
                    if (obj2 != null) {
                        androidx.compose.runtime.s1.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    q0Var.a(obj);
                } else if (obj2 == null) {
                    k2Var.f6599c = obj;
                } else {
                    androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
                    androidx.collection.q0 q0Var3 = new androidx.collection.q0();
                    q0Var3.a(obj2);
                    q0Var3.a(obj);
                    k2Var.f6601e = q0Var3;
                    k2Var.f6599c = null;
                }
                return Unit.f87273a;
            case 9:
                androidx.compose.runtime.snapshots.v vVar = (androidx.compose.runtime.snapshots.v) this.b;
                synchronized (vVar.f6783g) {
                    androidx.compose.runtime.snapshots.u uVar4 = vVar.f6785i;
                    uVar4.getClass();
                    Object obj3 = uVar4.b;
                    obj3.getClass();
                    int i7 = uVar4.f6768d;
                    androidx.collection.h0 h0Var = uVar4.f6767c;
                    if (h0Var == null) {
                        h0Var = new androidx.collection.h0();
                        uVar4.f6767c = h0Var;
                        uVar4.f6770f.m(obj3, h0Var);
                    }
                    uVar4.b(obj, i7, obj3, h0Var);
                }
                return Unit.f87273a;
            case 10:
                androidx.compose.ui.text.font.e0 e0Var = (androidx.compose.ui.text.font.e0) obj;
                return ((androidx.compose.ui.text.font.k) this.b).a(new androidx.compose.ui.text.font.e0(null, e0Var.b, e0Var.f8425c, e0Var.f8426d, e0Var.f8427e)).getValue();
            case 11:
                androidx.navigation.fragment.g gVar = (androidx.navigation.fragment.g) this.b;
                androidx.navigation.l lVar2 = (androidx.navigation.l) obj;
                lVar2.getClass();
                return new androidx.activity.f(1, gVar, lVar2);
            case 12:
                androidx.navigation.x xVar = (androidx.navigation.x) this.b;
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(!xVar.d().contains(str));
            case 13:
                Callable callable = (Callable) this.b;
                ((androidx.sqlite.a) obj).getClass();
                return callable.call();
            case 14:
                androidx.room.s sVar = (androidx.room.s) this.b;
                androidx.sqlite.db.framework.b bVar4 = (androidx.sqlite.db.framework.b) obj;
                bVar4.getClass();
                sVar.f11844g = bVar4;
                return Unit.f87273a;
            case 15:
                androidx.room.u uVar5 = (androidx.room.u) this.b;
                androidx.room.c cVar4 = (androidx.room.c) obj;
                cVar4.getClass();
                return uVar5.g(cVar4);
            case 16:
                com.moengage.core.internal.executor.h hVar3 = (com.moengage.core.internal.executor.h) this.b;
                com.moengage.core.internal.executor.e eVar = (com.moengage.core.internal.executor.e) obj;
                eVar.getClass();
                com.moengage.core.internal.logger.g.a(hVar3.f24090a, 0, null, null, new com.moengage.core.internal.data.reports.l(i5, hVar3, eVar), 7);
                hVar3.b.remove(eVar.f24085a);
                return Unit.f87273a;
            case 17:
                com.moengage.core.internal.model.i iVar3 = (com.moengage.core.internal.model.i) this.b;
                com.moengage.core.internal.collection.impl.a aVar3 = (com.moengage.core.internal.collection.impl.a) obj;
                aVar3.getClass();
                String str2 = iVar3.f24340a;
                str2.getClass();
                LinkedHashMap linkedHashMap = aVar3.f24003a;
                linkedHashMap.put(EntityTileTextContainer.EVENT_NAME, str2);
                kotlinx.serialization.json.z zVar2 = iVar3.b;
                zVar2.getClass();
                linkedHashMap.put("eventAttributes", zVar2);
                try {
                    kotlinx.serialization.json.z zVarA = com.moengage.analytics.internal.events.d.a(zVar2);
                    kotlinx.serialization.json.r rVar = com.moengage.core.internal.utils.g.f24609a;
                    rVar.getClass();
                    jSONObject = new JSONObject(rVar.d(kotlinx.serialization.json.z.Companion.serializer(), zVarA));
                    break;
                } catch (Throwable th5) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th5, null, new com.moengage.analytics.internal.d(15), 4);
                    jSONObject = new JSONObject();
                }
                linkedHashMap.put("eventAttributeTransformed", jSONObject);
                linkedHashMap.put("eventFormattedAttribute", com.moengage.analytics.internal.events.d.a(zVar2));
                linkedHashMap.put("isInteractive", Boolean.valueOf(iVar3.f24343e));
                String str3 = iVar3.f24341c;
                kotlinx.serialization.json.r rVar2 = com.moengage.core.internal.utils.g.f24609a;
                rVar2.getClass();
                Object objB = rVar2.b(str3, kotlinx.serialization.json.z.Companion.serializer());
                objB.getClass();
                linkedHashMap.put("datapoint", objB);
                return Unit.f87273a;
            case 18:
                com.moengage.core.internal.model.analytics.d dVar5 = (com.moengage.core.internal.model.analytics.d) this.b;
                com.moengage.core.internal.collection.impl.a aVar4 = (com.moengage.core.internal.collection.impl.a) obj;
                aVar4.getClass();
                String str4 = dVar5.f24209a;
                str4.getClass();
                LinkedHashMap linkedHashMap2 = aVar4.f24003a;
                linkedHashMap2.put("sessionId", str4);
                String str5 = dVar5.b;
                str5.getClass();
                linkedHashMap2.put("startTime", str5);
                com.moengage.core.internal.model.analytics.c cVar5 = dVar5.f24210c;
                if (cVar5 == null) {
                    jSONObject2 = null;
                } else {
                    try {
                        jSONObject2 = new JSONObject(kotlinx.serialization.json.s.a(new androidx.compose.foundation.text.v0(21)).d(com.moengage.core.internal.model.analytics.c.Companion.serializer(), cVar5));
                    } catch (Throwable th6) {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th6, null, new com.moengage.campaigns.core.internal.ulink.e(27), 4);
                        jSONObject2 = null;
                    }
                }
                if (jSONObject2 != null) {
                    linkedHashMap2.put("source", jSONObject2);
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                BaseFragment baseFragment = (BaseFragment) this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i8 = BaseFragment.Z;
                if (zBooleanValue) {
                    com.facebook.appevents.internal.e.E(baseFragment.getF30397e(), baseFragment.getView());
                }
                return Unit.f87273a;
            case 20:
                BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) this.b;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i9 = BaseMvvmActivity.u;
                if (zBooleanValue2) {
                    ((InputMethodManager) baseMvvmActivity.getSystemService("input_method")).toggleSoftInput(2, 0);
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.config.c cVar6 = (in.swiggy.android.config.c) this.b;
                Boolean bool = (Boolean) obj;
                Iterator it = cVar6.f39046g.iterator();
                if (!it.hasNext()) {
                    Map<String, FirebaseRemoteConfigValue> all = cVar6.f39045f.getAll();
                    all.getClass();
                    cVar6.f39047h = all;
                    return Unit.f87273a;
                }
                if (it.next() != null) {
                    defpackage.e.c();
                    return null;
                }
                bool.getClass();
                throw null;
            case 22:
                in.swiggy.android.dls.compose.inputfield.model.r rVar3 = (in.swiggy.android.dls.compose.inputfield.model.r) this.b;
                androidx.compose.ui.text.input.y yVar5 = (androidx.compose.ui.text.input.y) obj;
                yVar5.getClass();
                rVar3.f44425e.invoke(yVar5);
                return Unit.f87273a;
            case 23:
                TnsApiWorker tnsApiWorker = (TnsApiWorker) this.b;
                List list = (List) obj;
                if (!list.isEmpty()) {
                    tnsApiWorker.f48804l.a("found_suspicious_libs_event", kotlin.collections.p0.e(new Pair("suspicious_libs", list.toString())));
                }
                return Unit.f87273a;
            case 24:
                com.facebook.applinks.c cVar7 = (com.facebook.applinks.c) this.b;
                in.swiggy.android.nux.onboarding.services.interfaces.a aVar5 = (in.swiggy.android.nux.onboarding.services.interfaces.a) cVar7.f16241c;
                in.swiggy.android.nux.onboarding.services.c cVar8 = (in.swiggy.android.nux.onboarding.services.c) cVar7.b;
                in.swiggy.android.nux.onboarding.d0 d0Var = (in.swiggy.android.nux.onboarding.d0) obj;
                d0Var.getClass();
                if (d0Var instanceof in.swiggy.android.nux.onboarding.q) {
                    in.swiggy.android.nux.onboarding.q qVar4 = (in.swiggy.android.nux.onboarding.q) d0Var;
                    String str6 = qVar4.f60891a;
                    boolean z6 = qVar4.b;
                    cVar8.getClass();
                    cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.phoneNumberFragmentV3), in.swiggy.android.nux.f.action_phoneNumberFragmentV3_to_OTPFragmentV3, com.facebook.appevents.cloudbridge.c.g(new Pair("phoneNumber", str6), new Pair("international_number", Boolean.valueOf(z6)), new Pair("skipSmsTrigger", Boolean.TRUE)));
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.s) {
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(cVar8.f60895a).b.m(in.swiggy.android.nux.f.phoneNumberFragmentV3, false, false);
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.j) {
                    cVar8.getClass();
                    cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.giftIntrigueFragment), in.swiggy.android.nux.f.action_giftIntrigueFragment_to_giftRevealFragment, com.facebook.appevents.cloudbridge.c.g(new Pair("relaunch_home", Boolean.TRUE), new Pair("comingFrom", "GiftIntrigueFragment")));
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.o) {
                    in.swiggy.android.nux.onboarding.o oVar = (in.swiggy.android.nux.onboarding.o) d0Var;
                    boolean z7 = oVar.f60888a;
                    dagger.a aVar6 = cVar8.f60901h;
                    if (aVar6 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    Object obj4 = aVar6.get();
                    obj4.getClass();
                    if (!com.facebook.appevents.internal.e.L((IFeatureFlags) obj4)) {
                        cVar8.f(Integer.valueOf(oVar.b), oVar.f60889c, com.facebook.appevents.cloudbridge.c.g(new Pair("IS_SIGNUP_FLOW", Boolean.valueOf(z7))));
                    } else if (z7) {
                        cVar8.c(GiftIntrigueLaunchSource.SIGNUP);
                    } else {
                        cVar8.a();
                    }
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.p) {
                    dagger.a aVar7 = cVar8.f60901h;
                    if (aVar7 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    Object obj5 = aVar7.get();
                    obj5.getClass();
                    if (com.facebook.appevents.internal.e.L((IFeatureFlags) obj5)) {
                        cVar8.a();
                    } else {
                        cVar8.getClass();
                        cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.giftRevealFragment), in.swiggy.android.nux.f.action_giftRevealFragment_to_notificationPermissionFragment, new Bundle(0));
                    }
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.i) {
                    cVar8.c(GiftIntrigueLaunchSource.NOTIFICATION_PERMISSION);
                } else if (d0Var instanceof in.swiggy.android.nux.onboarding.r) {
                    cVar8.getClass();
                    cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.sharedLoginFragment), in.swiggy.android.nux.f.action_sharedLoginFragment_to_phoneNumberFragmentV3, com.facebook.appevents.cloudbridge.c.g(new Pair("can_navigate_up", Boolean.TRUE)));
                } else {
                    if (d0Var instanceof in.swiggy.android.nux.onboarding.w) {
                        cVar8.getClass();
                        throw null;
                    }
                    if (d0Var instanceof in.swiggy.android.nux.onboarding.a0) {
                        in.swiggy.android.nux.onboarding.a0 a0Var2 = (in.swiggy.android.nux.onboarding.a0) d0Var;
                        Function0 function0 = a0Var2.f60871a;
                        Function0 function1 = a0Var2.b;
                        cVar8.getClass();
                        in.swiggy.android.widget.grid.rxcards.view.di.b.H(cVar8.f60895a.requireContext()).startSmsRetriever().g(new in.swiggy.android.menupage.provider.c(new androidx.compose.material.b2(i4, function0), 20)).d(new com.phonepe.intent.sdk.api.c(11, function1, cVar8));
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.b0) {
                        aVar5.a(((in.swiggy.android.nux.onboarding.b0) d0Var).f60873a);
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.c0) {
                        aVar5.h(null);
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.u) {
                        cVar8.f60895a.requireActivity().onBackPressed();
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.e) {
                        cVar8.getClass();
                        try {
                            cVar8.f60895a.requireActivity().finishAffinity();
                        } catch (Exception e2) {
                            if (cVar8.getClass().isAnonymousClass()) {
                                name = cVar8.getClass().getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = cVar8.getClass().getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(0, 23);
                                }
                            }
                            in.swiggy.android.commons.utils.w.l(name, e2);
                        }
                        break;
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.v) {
                        in.swiggy.android.nux.onboarding.v vVar2 = (in.swiggy.android.nux.onboarding.v) d0Var;
                        in.swiggy.android.tejas.commons.api.models.a aVar8 = vVar2.f60912a;
                        in.swiggy.android.repositories.interfaces.a aVar9 = vVar2.b;
                        String str7 = vVar2.f60913c;
                        boolean z8 = vVar2.f60916f;
                        boolean z9 = vVar2.f60917g;
                        boolean z10 = vVar2.f60919i;
                        cVar8.getClass();
                        in.swiggy.android.worker.a aVar10 = cVar8.f60897d;
                        if (aVar10 == null) {
                            Intrinsics.l("fetchIFetchUserProfileWorkerHelper");
                            throw null;
                        }
                        Fragment fragment = cVar8.f60895a;
                        Context contextRequireContext = fragment.requireContext();
                        contextRequireContext.getClass();
                        in.swiggy.android.commons.ozone.a aVar11 = cVar8.f60899f;
                        if (aVar11 == null) {
                            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                            throw null;
                        }
                        dagger.a aVar12 = cVar8.f60900g;
                        if (aVar12 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        in.swiggy.android.worker.a.a(aVar10, contextRequireContext, aVar9, aVar8, aVar11, aVar12);
                        com.google.android.gms.ads.y.R();
                        ((in.swiggy.android.repositories.saveablecontexts.f) aVar9).q0();
                        Context context = fragment.getF30397e();
                        if (context != null && com.facebook.appevents.j.O(cVar8.b().getString("android_fingerprint_logging_enabled", "true"), false)) {
                            String string = cVar8.b().getString("integrity_decrypt_key", "");
                            if (string == null) {
                                string = "";
                            }
                            String string2 = cVar8.b().getString("integrity_verify_key", "");
                            String str8 = string2 != null ? string2 : "";
                            if (cVar8.b == null) {
                                Intrinsics.l("worker");
                                throw null;
                            }
                            in.swiggy.android.feature.home.bookinghud.f.e0(context, string, str8);
                        }
                        in.swiggy.android.tejas.oldapi.network.responses.m0 m0Var = (in.swiggy.android.tejas.oldapi.network.responses.m0) aVar8.getData();
                        String str9 = m0Var != null ? m0Var.mCustomerId : null;
                        if (str9 == null || StringsKt.T(str9)) {
                            cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.otpFragmentV3), in.swiggy.android.nux.f.action_otpFragmentV3_to_signUpFragmentV3, com.facebook.appevents.cloudbridge.c.g(new Pair("phoneNumber", str7)));
                        } else if (!z8) {
                            boolean zE = Intrinsics.e(cVar8.b().getString("android_enable_abuse_breach_feature", "true"), "true");
                            if (m0Var != null && m0Var.mSwiggyOneAbuseBreach && zE) {
                                String str10 = m0Var.mSwiggyOneDeviceLimit;
                                str10.getClass();
                                Context context2 = fragment.getF30397e();
                                if (context2 != null) {
                                    if (cVar8.f60898e == null) {
                                        Intrinsics.l("navigation");
                                        throw null;
                                    }
                                    int i10 = LoginLimitErrorActivity.J;
                                    in.swiggy.android.feature.egregiouscart.d.a0(21, context2, "onBoarding", str10);
                                }
                            } else if (com.facebook.appevents.f.b) {
                                cVar8.d();
                            } else if (z9) {
                                cVar8.e(z10);
                            } else {
                                cVar8.e(true);
                            }
                        } else if (com.facebook.appevents.f.b) {
                            cVar8.d();
                        } else {
                            cVar8.e(true);
                        }
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.f) {
                        Fragment fragment2 = cVar8.f60895a;
                        com.facebook.appevents.internal.e.E(fragment2.requireContext(), fragment2.getView());
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.g) {
                        String str11 = ((in.swiggy.android.nux.onboarding.g) d0Var).f60880a;
                        Fragment fragment3 = cVar8.f60895a;
                        str11.getClass();
                        try {
                            Context contextRequireContext2 = fragment3.requireContext();
                            contextRequireContext2.getClass();
                            Intent intentO = in.swiggy.android.dodineoutwidgets.di.a.o(contextRequireContext2, str11);
                            FragmentActivity activity2 = fragment3.getActivity();
                            if (activity2 != null) {
                                activity2.startActivity(intentO);
                            }
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("LoginSignupServices", e3);
                        }
                        break;
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.n) {
                        cVar8.e(((in.swiggy.android.nux.onboarding.n) d0Var).f60887e);
                    } else if ((d0Var instanceof in.swiggy.android.nux.onboarding.k) || (d0Var instanceof in.swiggy.android.nux.onboarding.l)) {
                        cVar8.d();
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.h) {
                        if (cVar8.f60895a.getF30397e() != null && cVar8.f60898e == null) {
                            Intrinsics.l("navigation");
                            throw null;
                        }
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.x) {
                        Fragment fragment4 = cVar8.f60895a;
                        if (fragment4 != null && (activity = fragment4.getActivity()) != null) {
                            activity.setResult(-1);
                            activity.finish();
                        }
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.z) {
                        Fragment fragment5 = cVar8.f60895a;
                        Context context3 = fragment5.getF30397e();
                        if (context3 != null && com.google.android.gms.common.c.f20694d.c(context3, com.google.android.gms.common.d.f20695a) == 0 && (fragment5 instanceof in.swiggy.android.nux.onboarding.utility.a)) {
                            ((in.swiggy.android.nux.onboarding.utility.a) fragment5).Z(fragment5.getActivity());
                        }
                    } else if (d0Var instanceof in.swiggy.android.nux.onboarding.m) {
                        cVar8.getClass();
                    } else {
                        if (!(d0Var instanceof in.swiggy.android.nux.onboarding.t)) {
                            if (d0Var instanceof in.swiggy.android.nux.onboarding.y) {
                                cVar8.getClass();
                                throw null;
                            }
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        String strA = ((in.swiggy.android.nux.onboarding.t) d0Var).a();
                        cVar8.getClass();
                        cVar8.f(Integer.valueOf(in.swiggy.android.nux.f.otpFragmentV3), in.swiggy.android.nux.f.action_otpFragmentV3_to_signUpFragmentV3, com.facebook.appevents.cloudbridge.c.g(new Pair("phoneNumber", strA)));
                    }
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.nux.onboarding.utility.c cVar9 = (in.swiggy.android.nux.onboarding.utility.c) this.b;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                try {
                    androidx.activity.result.b bVar5 = cVar9.b;
                    if (bVar5 != null) {
                        bVar5.a(new androidx.activity.result.i(pendingIntent).d());
                    }
                    in.swiggy.android.nux.services.b bVar6 = cVar9.f60910c;
                    if (bVar6 != null) {
                        bVar6.invoke(Boolean.TRUE);
                    }
                    break;
                } catch (Exception unused) {
                    in.swiggy.android.commons.utils.w.h("PhoneNumberHintDelegate", "Launching the PendingIntent failed");
                    in.swiggy.android.nux.services.b bVar7 = cVar9.f60910c;
                    if (bVar7 != null) {
                        bVar7.invoke(Boolean.FALSE);
                    }
                }
                return Unit.f87273a;
            case 26:
                return a(obj);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return b(obj);
            case 28:
                return c(obj);
            default:
                ((ILogger) this.b).b((Throwable) obj);
                return Unit.f87273a;
        }
    }
}
