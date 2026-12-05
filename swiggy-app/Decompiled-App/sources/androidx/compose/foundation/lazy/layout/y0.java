package androidx.compose.foundation.lazy.layout;

import android.content.Context;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.q3;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.ag;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4092a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4096f;

    public /* synthetic */ y0(int i2, int i3, ConstraintLayout constraintLayout, ComposeView composeView, Function0 function0) {
        this.f4092a = 8;
        this.b = i2;
        this.f4093c = i3;
        this.f4094d = constraintLayout;
        this.f4095e = composeView;
        this.f4096f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String ctaText;
        int i2 = this.f4092a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 0;
        int i4 = this.f4093c;
        int i5 = this.b;
        Object obj3 = this.f4094d;
        Object obj4 = this.f4096f;
        Object obj5 = this.f4095e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                l0.a(this.f4094d, this.b, (z0) obj5, (androidx.compose.runtime.internal.f) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                androidx.compose.material.f0.l((q3) obj3, (androidx.compose.ui.q) obj5, (kotlin.jvm.functions.c) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 2:
                return LifecycleEffectKt.LifecycleEventEffect$lambda$2((Lifecycle.Event) obj3, (LifecycleOwner) obj5, (Function0) obj4, this.b, this.f4093c, (androidx.compose.runtime.m) obj, ((Integer) obj2).intValue());
            case 3:
                ((Integer) obj2).getClass();
                com.swiggy.android.dw.renderer.compose.view.y.f((com.swiggy.android.dw.renderer.compose.h) obj3, (com.swiggy.android.dw.schema.model.v2.g1) obj5, this.b, this.f4093c, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24577));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.t.j((androidx.compose.ui.q) obj3, (in.swiggy.android.accounts.components.data.header.t) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.screen.host.s0.w((androidx.compose.ui.graphics.m0) obj3, (androidx.compose.ui.q) obj5, (androidx.compose.ui.graphics.z0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                ag.c((androidx.compose.ui.q) obj3, (Function1) obj5, (androidx.compose.runtime.internal.f) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.landing.plan.savings.a.a((in.swiggy.android.tejas.feature.restaurant.model.t) obj3, (androidx.compose.ui.q) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 8:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj3;
                ComposeView composeView = (ComposeView) obj5;
                Function0 function0 = (Function0) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = i0Var.i(constraintLayout) | i0Var.i(composeView) | i0Var.g(function0);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new androidx.compose.foundation.i(26, constraintLayout, composeView, function0);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.feature.fingerprint.e.b(i5, i4, (Function1) objU, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 9:
                Nudge nudge = (Nudge) obj3;
                Function0 function1 = (Function0) obj5;
                in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str = nudge.f60498d;
                    String str2 = str == null ? "" : str;
                    NudgeCta nudgeCta = nudge.f60503i;
                    String str3 = (nudgeCta == null || (ctaText = nudgeCta.getCtaText()) == null) ? "" : ctaText;
                    boolean zI2 = i0Var2.i(oVar) | i0Var2.i(nudge);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.discovery.services.j(oVar, nudge, i3);
                        i0Var2.t0(objU2);
                    }
                    in.swiggy.android.widget.grid.meals.view.di.a.c(str2, str3, this.b, this.f4093c, function1, (Function0) objU2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.addbutton.n.f(this.b, (in.swiggy.android.dls.addbutton.g) obj3, (in.swiggy.android.dls.addbutton.w) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.addbutton.p.d((androidx.compose.ui.q) obj3, (ItemButtonSize) obj5, (String) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.dls.compose.tooltip.e.a((androidx.compose.ui.q) obj3, (androidx.compose.ui.layout.c0) obj5, (in.swiggy.android.dls.compose.tooltip.i) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart.discovery.landing.compose.screen.v0.e((String) obj3, (TextStyleV2) obj5, (TextColor) obj4, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.b.a((String) obj3, this.b, (in.swiggy.android.dls.imageloading.a) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.viewmodels.l.a((GridDishFirstBadgeSlotPosition) obj3, (Map) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.c((String) obj3, (in.swiggy.android.widget.grid.open.item.v4.compose.kit.y) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                com.facebook.appevents.iap.t.c((in.swiggy.android.widget.label.compose.f) obj3, (String) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.quick.item.compose.e.c(this.b, (Function0) obj3, (Function0) obj5, (Function0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.b.e((in.swiggy.android.widget.rdp.footer.compose.kit.a) obj3, this.b, (in.swiggy.android.widget.compose.kit.y) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i4 | 1));
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.c0.g((in.swiggy.android.widget.rig.compose.kit.s) obj3, (TextStyleV2) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1), this.f4093c);
                return Unit.f87273a;
            default:
                String str4 = (String) obj3;
                Context context = (Context) obj5;
                BusinessLine businessLine = (BusinessLine) obj4;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (str4 != null) {
                        i0Var3.j0(18378868);
                        coil.request.i iVar = new coil.request.i(context);
                        iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(this.b, this.f4093c, 240, businessLine, str4, false, false, false, false);
                        iVar.d(true);
                        coil.compose.l.a(iVar.b(), null, n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var3, 1573296, 952);
                    } else {
                        i0Var3.j0(-686752);
                    }
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ y0(int i2, Object obj, Object obj2, Object obj3, int i3, int i4) {
        this.f4092a = i4;
        this.b = i2;
        this.f4094d = obj;
        this.f4095e = obj2;
        this.f4096f = obj3;
        this.f4093c = i3;
    }

    public /* synthetic */ y0(com.swiggy.android.dw.renderer.compose.h hVar, com.swiggy.android.dw.schema.model.v2.g1 g1Var, int i2, int i3, androidx.compose.ui.q qVar, int i4) {
        this.f4092a = 3;
        this.f4094d = hVar;
        this.f4095e = g1Var;
        this.b = i2;
        this.f4093c = i3;
        this.f4096f = qVar;
    }

    public /* synthetic */ y0(Nudge nudge, int i2, int i3, Function0 function0, in.swiggy.android.discovery.services.o oVar) {
        this.f4092a = 9;
        this.f4094d = nudge;
        this.b = i2;
        this.f4093c = i3;
        this.f4095e = function0;
        this.f4096f = oVar;
    }

    public /* synthetic */ y0(Object obj, int i2, Object obj2, Object obj3, int i3, int i4) {
        this.f4092a = i4;
        this.f4094d = obj;
        this.b = i2;
        this.f4095e = obj2;
        this.f4096f = obj3;
        this.f4093c = i3;
    }

    public /* synthetic */ y0(Object obj, Object obj2, Object obj3, int i2, int i3, int i4) {
        this.f4092a = i4;
        this.f4094d = obj;
        this.f4095e = obj2;
        this.f4096f = obj3;
        this.b = i2;
        this.f4093c = i3;
    }

    public /* synthetic */ y0(String str, Context context, int i2, int i3, BusinessLine businessLine) {
        this.f4092a = 21;
        this.f4094d = str;
        this.f4095e = context;
        this.b = i2;
        this.f4093c = i3;
        this.f4096f = businessLine;
    }
}
