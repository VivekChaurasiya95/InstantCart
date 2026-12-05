package in.swiggy.android.accounts.components.ui.header;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.core.h0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.accounts.components.data.header.v;
import in.swiggy.android.accounts.components.data.header.w;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commonapp.search.compose.result.d0;
import in.swiggy.android.commonapp.search.compose.suggestion.x;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.b0;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.filters.i0;
import in.swiggy.android.compose.search.result.overlays.e0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29461a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29463d;

    public /* synthetic */ m(int i2, Object obj, Object obj2, Object obj3) {
        this.f29461a = i2;
        this.b = obj;
        this.f29462c = obj2;
        this.f29463d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29461a;
        c1 c1Var = c1.f36085a;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        int i3 = 0;
        Object obj = this.f29463d;
        Object obj2 = this.f29462c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.r) obj).f29386f.invoke();
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((v) obj).f29404d.invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((w) obj).f29408e.invoke();
                return Unit.f87273a;
            case 3:
                return new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) ((in.swiggy.android.accounts.fragmentservices.impl.f) obj3).T()).y, (String) obj2), false, 0, null, null, null, false, (HashMap) obj, 126, null);
            case 4:
                in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj2;
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
                SharedPreferences sharedPreferences = ((in.swiggy.android.accounts.fragmentservices.impl.f) obj3).B;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                com.google.android.play.core.splitinstall.l.X(sharedPreferences, bVar);
                in.swiggy.android.tejas.network.utils.i.r(appCompatActivity);
                return Unit.f87273a;
            case 5:
                return Double.valueOf((((Number) ((y2) obj2).getValue()).doubleValue() * ((Number) ((h0) obj3).getValue()).doubleValue()) / ((Number) ((y2) obj).getValue()).doubleValue());
            case 6:
                ClusterWidget clusterWidget = (ClusterWidget) obj3;
                Integer num = (Integer) obj2;
                in.swiggy.android.clusterwidget.g gVar = (in.swiggy.android.clusterwidget.g) obj;
                if (clusterWidget.getMeasuredHeight() != num.intValue()) {
                    int measuredHeight = clusterWidget.getMeasuredHeight();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, num.intValue());
                    valueAnimatorOfInt.setDuration(250L);
                    valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.clusterwidget.a(num, measuredHeight, clusterWidget, z ? 1 : 0));
                    valueAnimatorOfInt.setStartDelay(200L);
                    valueAnimatorOfInt.addListener(new in.swiggy.android.clusterwidget.b(i3, clusterWidget, gVar));
                    valueAnimatorOfInt.addListener(new androidx.camera.view.n(clusterWidget, z ? 1 : 0));
                    valueAnimatorOfInt.start();
                }
                return Unit.f87273a;
            case 7:
                ((kotlin.jvm.functions.c) obj3).invoke((String) obj2, (BusinessLine) obj, Boolean.TRUE);
                return Unit.f87273a;
            case 8:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj2;
                Function0 function0 = (Function0) obj;
                if (((in.swiggy.android.commonapp.search.compose.result.f) obj3).a()) {
                    ref$BooleanRef.f87424a = true;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                return Unit.f87273a;
            case 9:
                return Boolean.valueOf(!((Ref$BooleanRef) obj3).f87424a && ((Boolean) ((Function0) obj2).invoke()).booleanValue() && ((d0) obj).f31485f.a());
            case 10:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = (in.swiggy.android.commonapp.search.compose.result.overlays.f) obj3;
                in.swiggy.android.searchresults.categories.d dVar = (in.swiggy.android.searchresults.categories.d) obj;
                Object obj4 = ((Ref$ObjectRef) obj2).f87429a;
                if (obj4 == null) {
                    Intrinsics.l("popup");
                    throw null;
                }
                if (fVar.d((in.swiggy.android.compose.search.result.overlays.m) obj4)) {
                    dVar.a();
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar2 = (in.swiggy.android.commonapp.search.compose.result.overlays.f) obj3;
                in.swiggy.android.searchresults.categories.a aVar = (in.swiggy.android.searchresults.categories.a) obj;
                Object obj5 = ((Ref$ObjectRef) obj2).f87429a;
                if (obj5 == null) {
                    Intrinsics.l("popup");
                    throw null;
                }
                if (fVar2.d((in.swiggy.android.compose.search.result.overlays.m) obj5)) {
                    aVar.f63961c.invoke();
                }
                return Unit.f87273a;
            case 12:
                ((in.swiggy.android.commonapp.search.compose.suggestion.a) obj3).e((in.swiggy.android.tejas.feature.restaurant.model.a) obj2, (in.swiggy.android.commonapp.search.compose.suggestion.q) obj, false);
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.commonapp.search.compose.suggestion.a) obj3).f((in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a) obj2, (in.swiggy.android.commonapp.search.compose.suggestion.q) obj, false);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.commonapp.search.compose.suggestion.a aVar2 = ((x) obj3).f31811c;
                in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA = ((in.swiggy.android.tejas.feature.search.suggestions.model.f) obj2).a();
                aVar2.getClass();
                bVarA.getClass();
                aVar2.g(bVarA, (in.swiggy.android.commonapp.search.compose.suggestion.q) obj, SRPSourceScreen.ENTER);
                return Unit.f87273a;
            case 15:
                ((x) obj3).f31811c.c((in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) obj2, (in.swiggy.android.commonapp.search.compose.suggestion.q) obj);
                return Unit.f87273a;
            case 16:
                in.swiggy.android.compose.mrocart.x xVar = (in.swiggy.android.compose.mrocart.x) obj3;
                String str = (String) obj2;
                String str2 = ((in.swiggy.android.mrocrouton.a) obj).f57477a;
                xVar.getClass();
                str.getClass();
                String strF = in.swiggy.android.compose.mrocart.x.f(str, str2, false);
                in.swiggy.android.analytics.interfaces.a aVar3 = xVar.f33822g;
                aVar3.a(aVar3.f(9999, xVar.f33823h.f33785a, "impression-clear-cart-crouton", "impression-popup", strF));
                return Unit.f87273a;
            case 17:
                i0 i0Var = (i0) obj3;
                in.swiggy.android.compose.search.result.m mVar = (in.swiggy.android.compose.search.result.m) obj2;
                return Boolean.valueOf(i0Var == null ? mVar.n((in.swiggy.android.compose.search.result.h) obj) : mVar.C(i0Var));
            case 18:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                in.swiggy.android.compose.search.result.m mVar2 = (in.swiggy.android.compose.search.result.m) obj2;
                return Boolean.valueOf(ref$ObjectRef.f87429a != null && CollectionsKt.p0((List) mVar2.Y.getValue()) == ref$ObjectRef.f87429a && mVar2.o((b0) obj) && Intrinsics.e(((f1) mVar2.b.getValue()).b, c1Var));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.compose.search.result.m mVar3 = (in.swiggy.android.compose.search.result.m) obj2;
                b0 b0Var = (b0) obj;
                if (((Boolean) ((m) obj3).invoke()).booleanValue()) {
                    mVar3.getClass();
                    b0Var.getClass();
                    f1 f1Var = (f1) mVar3.b.getValue();
                    f0 f0Var = f1Var.f36101g;
                    if (f0Var != null && Intrinsics.e(f1Var.b, c1Var) && f0Var.f36592c == b0Var && !f0Var.f36595f && f0Var.f36594e != null) {
                        in.swiggy.android.compose.search.result.i iVar = mVar3.F;
                        if (iVar == null || iVar.f36886a != b0Var) {
                            iVar = null;
                        }
                        in.swiggy.android.compose.search.result.m.J(mVar3, f0Var, iVar != null ? iVar.b : null, 2);
                        if (iVar != null) {
                            mVar3.F = null;
                        }
                    }
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.compose.search.result.m mVar4 = (in.swiggy.android.compose.search.result.m) obj2;
                i0 i0Var2 = (i0) obj;
                if (((in.swiggy.android.commonapp.search.compose.result.filters.e) ((androidx.camera.core.imagecapture.k) obj3).f1368f) != null && mVar4.D(i0Var2)) {
                    in.swiggy.android.commonapp.search.compose.result.filters.l lVar = mVar4.f36925k;
                    if (lVar.a()) {
                        lVar.f31538c.f64476m.a();
                    }
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.compose.search.result.filters.b bVar2 = (in.swiggy.android.compose.search.result.filters.b) obj3;
                h1 h1Var = (h1) obj;
                if (((Boolean) ((Function0) ((h1) obj2).getValue()).invoke()).booleanValue()) {
                    ((Function1) h1Var.getValue()).invoke(bVar2);
                }
                return Unit.f87273a;
            case 22:
                return Boolean.valueOf(((Number) ((com.airbnb.lottie.compose.f) obj3).getValue()).floatValue() >= 1.0f && ((Boolean) ((h1) obj2).getValue()).booleanValue() && ((Boolean) ((Function0) ((h1) obj).getValue()).invoke()).booleanValue());
            case 23:
                h1 h1Var2 = (h1) obj2;
                h1 h1Var3 = (h1) obj;
                if (((Boolean) ((h1) obj3).getValue()).booleanValue() && ((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var3.getValue()).invoke();
                } else {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 24:
                View view = (View) obj3;
                in.swiggy.android.compose.search.result.overlays.p pVar = (in.swiggy.android.compose.search.result.overlays.p) obj;
                if (((Boolean) ((in.swiggy.android.commonapp.search.compose.result.r) obj2).invoke()).booleanValue()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                    pVar.f37107i.invoke();
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 25:
                View view2 = (View) obj3;
                Function0 function1 = (Function0) obj;
                if (((Boolean) ((Function0) obj2).invoke()).booleanValue()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                    function1.invoke();
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 26:
                return Boolean.valueOf(((Boolean) ((y2) obj3).getValue()).booleanValue() && ((Boolean) ((Function1) ((h1) obj).getValue()).invoke((r0) obj2)).booleanValue());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Boolean.valueOf(((Boolean) ((y2) obj3).getValue()).booleanValue() && ((e0) ((h1) obj).getValue()).f37026a == ((e0) obj2).f37026a);
            case 28:
                return Boolean.valueOf(((Boolean) ((y2) obj3).getValue()).booleanValue() && ((in.swiggy.android.compose.search.result.overlays.f0) ((h1) obj).getValue()) == ((in.swiggy.android.compose.search.result.overlays.f0) obj2));
            default:
                Function1 function2 = (Function1) obj2;
                Function0 function3 = (Function0) obj;
                in.swiggy.android.composer.feature.referral.data.p pVar2 = ((in.swiggy.android.composer.feature.referral.data.b0) obj3).f38152c;
                String strO = pVar2 != null ? pVar2.O() : null;
                if (Intrinsics.e(strO, "ReferralLink")) {
                    String strI = pVar2.I();
                    if (strI == null) {
                        strI = "";
                    }
                    function2.invoke(strI);
                } else if (Intrinsics.e(strO, "ContactAccess")) {
                    function3.invoke();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ m(Function0 function0, View view, Object obj, int i2) {
        this.f29461a = i2;
        this.f29462c = function0;
        this.b = view;
        this.f29463d = obj;
    }
}
