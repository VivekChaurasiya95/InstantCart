package androidx.compose.animation.core;

import androidx.compose.material.q5;
import androidx.compose.runtime.y2;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.e9;
import in.swiggy.android.compose.screen.host.f9;
import in.swiggy.android.compose.screen.host.hc;
import in.swiggy.android.compose.screen.host.r2;
import in.swiggy.android.compose.screen.host.r5;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2566a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2568d;

    public /* synthetic */ i1(in.swiggy.address.ui.addAddress.b bVar, Function0 function0, int i2) {
        this.f2566a = 11;
        this.f2567c = bVar;
        this.f2568d = function0;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f2566a;
        int i3 = this.b;
        Object obj3 = this.f2568d;
        Object obj4 = this.f2567c;
        switch (i2) {
            case 0:
                ((Integer) obj2).intValue();
                ((q1) obj4).a(obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                androidx.compose.foundation.f2.c((androidx.compose.ui.q) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((androidx.compose.foundation.lazy.n) obj4).e(i3, obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((androidx.compose.foundation.lazy.grid.i) obj4).e(i3, obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                androidx.compose.foundation.lazy.layout.o0 o0Var = (androidx.compose.foundation.lazy.layout.o0) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o0Var.e(i3, obj3, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((androidx.compose.foundation.lazy.staggeredgrid.e) obj4).e(i3, obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((androidx.compose.foundation.pager.w) obj4).e(i3, obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                androidx.compose.foundation.text.f.a((androidx.compose.ui.text.h) obj4, (List) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).intValue();
                q5.a((androidx.compose.ui.text.b1) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                androidx.compose.runtime.j.a((androidx.compose.runtime.w1) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                ((com.swiggy.android.dw.renderer.compose.h) obj4).a((com.swiggy.android.dw.schema.model.v2.k0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.address.v5.ui.map.n.b((in.swiggy.address.ui.addAddress.b) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.t.i((in.swiggy.android.accounts.components.data.header.t) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.g((in.swiggy.dls.componentkit.basecrouton.models.o0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1), i3);
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.d((in.swiggy.dls.componentkit.basecrouton.models.i) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.b((in.swiggy.android.compose.instamart.print.viewmodel.b0) obj4, (in.swiggy.android.compose.instamart.print.viewmodel.k) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.m((ArrayList) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.screen.host.s0.a((in.swiggy.android.compose.screen.host.y) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).intValue();
                r2.b((ComposeHostRoute) obj4, (Set) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                r5.d((in.swiggy.android.contextualtriggerkit.models.a) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).intValue();
                e9.s((f9) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                hc.f((androidx.compose.foundation.lazy.d0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                k.a.h((in.swiggy.android.viewmodelfactoryutils.f) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.search.navigation.e) obj4).a((in.swiggy.android.compose.search.core.p0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.search.navigation.d0) obj4).a((in.swiggy.android.compose.search.core.p0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.search.navigation.j0) obj4).a((in.swiggy.android.compose.search.core.p0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.result.overlays.l.d((in.swiggy.android.compose.search.result.overlays.p) obj4, i3, (in.swiggy.android.commonapp.search.compose.result.r) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.deliveryInstructions.ui.a.d((y2) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 28:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.onboarding.compose.giftreveal.g.g((androidx.compose.ui.q) obj4, (in.swiggy.android.composer.feature.onboarding.compose.giftreveal.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.c.s((Function1) obj4, (in.swiggy.android.composer.feature.referral.data.a1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i1(int i2, androidx.compose.foundation.lazy.layout.o0 o0Var, Object obj) {
        this.f2566a = 4;
        this.f2567c = o0Var;
        this.b = i2;
        this.f2568d = obj;
    }

    public /* synthetic */ i1(int i2, int i3, int i4, Object obj, Object obj2) {
        this.f2566a = i4;
        this.f2567c = obj;
        this.b = i2;
        this.f2568d = obj2;
    }

    public /* synthetic */ i1(in.swiggy.dls.componentkit.basecrouton.models.o0 o0Var, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f2566a = 13;
        this.f2567c = o0Var;
        this.f2568d = qVar;
        this.b = i3;
    }

    public /* synthetic */ i1(Object obj, Object obj2, int i2, int i3) {
        this.f2566a = i3;
        this.f2567c = obj;
        this.f2568d = obj2;
        this.b = i2;
    }
}
