package androidx.compose.foundation.lazy.grid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.text.d1;
import androidx.compose.foundation.text.selection.l0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.o0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.platform.u2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.y0;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3837a;

    public /* synthetic */ o(int i2) {
        this.f3837a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02de  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iOffsetByCodePoints;
        y0 y0VarB;
        s0 s0Var;
        String str;
        Object objInvoke = null;
        pVar = null;
        androidx.compose.ui.text.p pVar = null;
        int i2 = 0;
        switch (this.f3837a) {
            case 0:
                return Unit.f87273a;
            case 1:
                List list = (List) obj;
                return new y(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 2:
                ((Integer) obj).intValue();
                return EmptyList.f87280a;
            case 3:
                ((Integer) obj).getClass();
                p pVar2 = z.f3892a;
                return -1;
            case 4:
                return Unit.f87273a;
            case 5:
                List list2 = (List) obj;
                return new androidx.compose.foundation.lazy.staggeredgrid.w((int[]) list2.get(0), (int[]) list2.get(1));
            case 6:
                List list3 = (List) obj;
                Object obj2 = list3.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list3.get(1);
                obj3.getClass();
                return new androidx.compose.foundation.pager.c(((Float) obj3).floatValue(), iIntValue, new androidx.compose.foundation.pager.b(list3, i2));
            case 7:
                return Unit.f87273a;
            case 8:
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8258e;
                Unit unit = Unit.f87273a;
                ((b0) obj).a(a0Var, unit);
                return unit;
            case 9:
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                l0 l0Var = (l0) obj;
                String str2 = l0Var.f5178g.b;
                long j2 = l0Var.f5177f;
                int i3 = a1.f8308c;
                int i4 = (int) (j2 & 4294967295L);
                if (i4 > 0) {
                    androidx.emoji2.text.i iVarF = d1.f();
                    if (iVarF != null) {
                        int iB = iVarF.b(i4 - 1, str2);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i4 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str2, i4, -1);
                        }
                    } else if (i4 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str2, i4, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new androidx.compose.ui.text.input.d(((int) (l0Var.f5177f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 12:
                l0 l0Var2 = (l0) obj;
                int iE = l0Var2.e();
                if (iE == -1) {
                    return null;
                }
                long jH = l0Var2.h();
                int i5 = a1.f8308c;
                return new androidx.compose.ui.text.input.d(0, iE - ((int) (jH & 4294967295L)));
            case 13:
                l0 l0Var3 = (l0) obj;
                Integer numG = l0Var3.g();
                if (numG == null) {
                    return null;
                }
                int iIntValue2 = numG.intValue();
                long jH2 = l0Var3.h();
                int i6 = a1.f8308c;
                return new androidx.compose.ui.text.input.d(((int) (4294967295L & jH2)) - iIntValue2, 0);
            case 14:
                l0 l0Var4 = (l0) obj;
                Integer numF = l0Var4.f();
                if (numF == null) {
                    return null;
                }
                int iIntValue3 = numF.intValue();
                long jH3 = l0Var4.h();
                int i7 = a1.f8308c;
                return new androidx.compose.ui.text.input.d(0, iIntValue3 - ((int) (4294967295L & jH3)));
            case 15:
                l0 l0Var5 = (l0) obj;
                Integer numD = l0Var5.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue4 = numD.intValue();
                long jH4 = l0Var5.h();
                int i8 = a1.f8308c;
                return new androidx.compose.ui.text.input.d(((int) (4294967295L & jH4)) - iIntValue4, 0);
            case 16:
                l0 l0Var6 = (l0) obj;
                Integer numC = l0Var6.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue5 = numC.intValue();
                long jH5 = l0Var6.h();
                int i9 = a1.f8308c;
                return new androidx.compose.ui.text.input.d(0, iIntValue5 - ((int) (4294967295L & jH5)));
            case 17:
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) obj;
                Object obj4 = fVar.f8400a;
                if (!(obj4 instanceof androidx.compose.ui.text.v) || (y0VarB = ((androidx.compose.ui.text.v) obj4).b()) == null || (y0VarB.f8706a == null && y0VarB.b == null && y0VarB.f8707c == null && y0VarB.f8708d == null)) {
                    return kotlin.collections.a0.e(fVar);
                }
                Object obj5 = fVar.f8400a;
                obj5.getClass();
                y0 y0VarB2 = ((androidx.compose.ui.text.v) obj5).b();
                if (y0VarB2 == null || (s0Var = y0VarB2.f8706a) == null) {
                    s0Var = new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                }
                return kotlin.collections.a0.e(fVar, new androidx.compose.ui.text.f(s0Var, fVar.b, fVar.f8401c));
            case 18:
                androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.B;
                Unit unit2 = Unit.f87273a;
                ((b0) obj).a(a0Var2, unit2);
                return unit2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                while (i2 < size) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i2);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                    i2++;
                }
                return arrayList;
            case 20:
                return Boolean.TRUE;
            case 21:
                return Unit.f87273a;
            case 22:
                h0 h0Var = (h0) obj;
                androidx.work.impl.model.z zVar = h0Var.f7814a.b;
                long jY = zVar.y();
                zVar.k().save();
                try {
                    ((androidx.appcompat.app.v) zVar.b).g(-3.4028235E38f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.MAX_VALUE, Float.MAX_VALUE, 1);
                    h0Var.a();
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVar, jY);
                }
            case 23:
                androidx.compose.animation.core.l0 l0Var7 = (androidx.compose.animation.core.l0) obj;
                l0Var7.f2591a = 6000;
                Float fValueOf = Float.valueOf(90.0f);
                l0Var7.a(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, fValueOf).b = androidx.compose.material3.tokens.b.f6198a;
                l0Var7.a(1500, fValueOf);
                Float fValueOf2 = Float.valueOf(180.0f);
                l0Var7.a(1800, fValueOf2);
                l0Var7.a(3000, fValueOf2);
                Float fValueOf3 = Float.valueOf(270.0f);
                l0Var7.a(3300, fValueOf3);
                l0Var7.a(4500, fValueOf3);
                Float fValueOf4 = Float.valueOf(360.0f);
                l0Var7.a(4800, fValueOf4);
                l0Var7.a(6000, fValueOf4);
                return Unit.f87273a;
            case 24:
                return Unit.f87273a;
            case 25:
                androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) obj;
                androidx.compose.runtime.x xVar = o0.f6624a;
                kVar.getClass();
                View view = ((u2) androidx.compose.runtime.t.u(kVar, xVar)).f8148a;
                while (view != null) {
                    Object tag = view.getTag(androidx.navigationevent.s.view_tree_navigation_event_dispatcher_owner);
                    if (tag != null) {
                        return tag;
                    }
                    ViewParent viewParentI0 = com.google.android.play.core.appupdate.b.i0(view);
                    view = viewParentI0 instanceof View ? (View) viewParentI0 : null;
                }
                return null;
            case 26:
                h1 h1Var = (h1) obj;
                if (!(h1Var instanceof androidx.compose.runtime.snapshots.o)) {
                    com.google.gson.internal.c.t("Failed requirement.");
                    return null;
                }
                androidx.compose.runtime.snapshots.o oVar = (androidx.compose.runtime.snapshots.o) h1Var;
                if (oVar.getValue() != null) {
                    Object value = oVar.getValue();
                    value.getClass();
                    objInvoke = ((Function1) androidx.compose.ui.text.input.y.f8539d.f12623c).invoke(value);
                }
                w0 w0VarE = oVar.e();
                w0VarE.getClass();
                return androidx.compose.runtime.t.o(objInvoke, w0VarE);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new androidx.compose.runtime.saveable.d((Map) obj);
            case 28:
                androidx.compose.ui.text.z zVar2 = (androidx.compose.ui.text.z) obj;
                StringBuilder sb = new StringBuilder("[");
                sb.append(zVar2.b);
                sb.append(", ");
                return defpackage.w.o(sb, zVar2.f8710c, ')');
            default:
                obj.getClass();
                List list4 = (List) obj;
                Object obj6 = list4.get(0);
                Boolean bool = obj6 != null ? (Boolean) obj6 : null;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                Object obj7 = list4.get(1);
                androidx.work.impl.model.e eVar = androidx.compose.ui.text.s.f8629c;
                if (!Intrinsics.e(obj7, Boolean.FALSE) && obj7 != null) {
                    pVar = (androidx.compose.ui.text.p) ((Function1) eVar.f12623c).invoke(obj7);
                }
                pVar.getClass();
                return new f0(pVar.f8565a, zBooleanValue);
        }
    }
}
