package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.q1;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.lazy.layout.m1;
import androidx.compose.foundation.lazy.layout.o0;
import androidx.compose.foundation.text.p2;
import androidx.compose.material.f0;
import androidx.compose.material.p3;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.y2;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.model.v2.g1;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.compose.instamart.print.viewmodel.b0;
import in.swiggy.android.compose.screen.host.e9;
import in.swiggy.android.compose.screen.host.g9;
import in.swiggy.android.compose.screen.host.h9;
import in.swiggy.android.compose.screen.host.l8;
import in.swiggy.android.compose.screen.host.r5;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2734a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2737e;

    public /* synthetic */ c(e eVar, q1 q1Var, x xVar, int i2, int i3) {
        this.f2734a = 0;
        this.f2735c = eVar;
        this.f2736d = q1Var;
        this.f2737e = xVar;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f2734a;
        int i3 = this.b;
        Object obj3 = this.f2737e;
        Object obj4 = this.f2736d;
        Object obj5 = this.f2735c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                ((e) obj5).a((q1) obj4, (x) obj3, this.b, (androidx.compose.runtime.m) obj, iT);
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                androidx.compose.foundation.contextmenu.l.b((androidx.compose.ui.q) obj5, (androidx.compose.foundation.contextmenu.d) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1), this.b);
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                androidx.compose.foundation.contextmenu.l.a((androidx.compose.foundation.contextmenu.d) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(1);
                androidx.compose.foundation.lazy.layout.r.b((o0) obj5, this.f2736d, this.b, this.f2737e, (androidx.compose.runtime.m) obj, iT2);
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                ((m1) obj5).e(obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                ((p2) obj5).b((Object[]) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).intValue();
                androidx.compose.foundation.text.contextmenu.internal.o.c((androidx.compose.foundation.text.contextmenu.data.g) obj5, (androidx.compose.foundation.text.contextmenu.provider.e) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                com.facebook.internal.x.i((androidx.compose.ui.q) obj5, (v1) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                k.a.g((androidx.compose.foundation.text.selection.l) obj5, (androidx.compose.ui.c) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                f0.g((p3) obj5, (androidx.compose.ui.q) obj4, (kotlin.jvm.functions.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                ((androidx.compose.runtime.internal.f) obj5).f(obj4, obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3) | 1);
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                ((androidx.compose.runtime.saveable.d) obj5).e(obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 12:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$1((LifecycleOwner) obj5, (LifecycleResumePauseEffectScope) obj4, (Function1) obj3, this.b, (androidx.compose.runtime.m) obj, iIntValue);
            case 13:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffectImpl$lambda$1((LifecycleOwner) obj5, (LifecycleStartStopEffectScope) obj4, (Function1) obj3, this.b, (androidx.compose.runtime.m) obj, iIntValue2);
            case 14:
                ((Integer) obj2).getClass();
                com.swiggy.android.dw.renderer.compose.view.a.b((com.swiggy.android.dw.schema.model.v2.r) obj5, (com.swiggy.android.dw.schema.model.v2.w) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                com.swiggy.android.dw.renderer.compose.view.y.g((g1) obj5, (com.swiggy.android.dw.renderer.compose.view.o) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).intValue();
                in.swiggy.address.formV2.ui.j.a((in.swiggy.address.formV2.ui.l) obj5, (l2) obj4, (g0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.n((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                com.google.android.gms.ads.y.a((ArrowPosition) obj5, (Function1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.i((androidx.compose.ui.q) obj5, (ItemBackground) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.address.searchLocation.ui.common.h.c((androidx.compose.ui.q) obj5, (in.swiggy.address.searchLocation.sources.data.i) obj4, (in.swiggy.address.searchLocation.actionHandler.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.address.ui.editaddressV2.b.d((String) obj5, (Integer) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.unserviceable.restaurant.di.b.a((androidx.compose.ui.q) obj5, (in.swiggy.android.accounts.components.data.footer.c) obj4, (Haptic) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.cartcrouton.c.j((in.swiggy.dls.componentkit.basecrouton.models.i) obj5, (String) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1), this.b);
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.compose.instamart.error.i.a((String) obj5, this.b, (in.swiggy.android.dls.imageloading.a) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT3);
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.q.j((b0) obj5, (in.swiggy.android.compose.instamart.print.viewmodel.k) obj4, (l2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                r5.b((in.swiggy.android.contextualtriggerkit.models.a) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(1);
                l8.b((List) obj5, this.b, (y2) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT4);
                return Unit.f87273a;
            case 28:
                ((Integer) obj2).getClass();
                e9.c((g9) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                e9.i((h9) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(o0 o0Var, Object obj, int i2, Object obj2, int i3) {
        this.f2734a = 3;
        this.f2735c = o0Var;
        this.f2736d = obj;
        this.b = i2;
        this.f2737e = obj2;
    }

    public /* synthetic */ c(Object obj, int i2, Object obj2, androidx.compose.ui.q qVar, int i3, int i4) {
        this.f2734a = i4;
        this.f2735c = obj;
        this.b = i2;
        this.f2736d = obj2;
        this.f2737e = qVar;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f2734a = i3;
        this.f2735c = obj;
        this.f2736d = obj2;
        this.f2737e = obj3;
        this.b = i2;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i2, int i3, int i4) {
        this.f2734a = i4;
        this.f2735c = obj;
        this.f2736d = obj2;
        this.f2737e = obj3;
        this.b = i3;
    }
}
