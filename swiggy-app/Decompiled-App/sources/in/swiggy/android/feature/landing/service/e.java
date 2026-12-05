package in.swiggy.android.feature.landing.service;

import android.widget.PopupWindow;
import androidx.compose.animation.core.g0;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.h;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.x;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.compose.RememberLifecycleOwnerKt;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49305a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f49307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f49308e;

    public /* synthetic */ e(Object obj, Object obj2, Serializable serializable, Map map, int i2) {
        this.f49305a = i2;
        this.b = obj;
        this.f49306c = obj2;
        this.f49307d = serializable;
        this.f49308e = map;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f49305a;
        Map map = this.f49308e;
        Serializable serializable = this.f49307d;
        Object obj5 = this.f49306c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                PopupWindow popupWindow = (PopupWindow) obj6;
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) obj5;
                String str = (String) serializable;
                HashMap map2 = (HashMap) map;
                HashMap map3 = (HashMap) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                Boolean bool = (Boolean) obj4;
                bool.getClass();
                if (!zBooleanValue && map3 != null) {
                    cVar.invoke(str, map2, bool);
                }
                popupWindow.dismiss();
                return Unit.f87273a;
            case 1:
                PopupWindow popupWindow2 = (PopupWindow) obj6;
                kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) obj5;
                String str2 = (String) serializable;
                HashMap map4 = (HashMap) map;
                HashMap map5 = (HashMap) obj2;
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                Boolean bool2 = (Boolean) obj4;
                bool2.getClass();
                if (!zBooleanValue2 && map5 != null) {
                    cVar2.invoke(str2, map4, bool2);
                }
                popupWindow2.dismiss();
                return Unit.f87273a;
            default:
                q1 q1Var = (q1) obj6;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj5;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) serializable;
                Object obj7 = (h) obj;
                androidx.navigation3.scene.b bVar = (androidx.navigation3.scene.b) obj2;
                m mVar = (m) obj3;
                ((Integer) obj4).getClass();
                LifecycleOwner lifecycleOwnerRememberLifecycleOwner = RememberLifecycleOwnerKt.rememberLifecycleOwner((Intrinsics.e(q1Var.f2630a.h(), ((w2) q1Var.f2632d).getValue()) && snapshotStateList.isEmpty()) ? Lifecycle.State.RESUMED : Lifecycle.State.STARTED, null, mVar, 0, 2);
                i0 i0Var = (i0) mVar;
                Object objU = i0Var.U();
                if (objU == l.f6605a) {
                    i0Var.t0(obj7);
                } else {
                    obj7 = objU;
                }
                ref$ObjectRef.f87429a = (h) obj7;
                w1 w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(lifecycleOwnerRememberLifecycleOwner);
                x xVar = androidx.navigation3.ui.b.f11171a;
                Object obj8 = ref$ObjectRef.f87429a;
                if (obj8 != null) {
                    j.b(new w1[]{w1VarA, xVar.a((h) obj8), androidx.navigation3.scene.h.f11146a.a(bVar), androidx.navigation3.scene.e.f11142a.a(p0.d(map, new androidx.navigation3.ui.a(bVar)))}, androidx.compose.runtime.internal.g.d(-1734941436, new g0(bVar, 16), i0Var), i0Var, 56);
                    return Unit.f87273a;
                }
                Intrinsics.l("animatedContentScope");
                throw null;
        }
    }
}
