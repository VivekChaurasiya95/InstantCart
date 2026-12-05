package in.swiggy.android.compose.search.result.overlays;

import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37159a;

    public /* synthetic */ x(int i2) {
        this.f37159a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f37159a) {
            case 0:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                try {
                    h0Var.a();
                    break;
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l("ContextualTrigger", th);
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.k(b0Var, 1);
                return Unit.f87273a;
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 5:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 7:
                ((Float) obj).floatValue();
                return Unit.f87273a;
            case 8:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((a1) obj).getClass();
                return Unit.f87273a;
            case 10:
                androidx.constraintlayout.compose.q qVar = (androidx.constraintlayout.compose.q) obj;
                qVar.getClass();
                androidx.constraintlayout.compose.f fVar = new androidx.constraintlayout.compose.f(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, 1);
                androidx.constraintlayout.compose.f fVar2 = new androidx.constraintlayout.compose.f("illustration_title", 0);
                androidx.constraintlayout.compose.f fVar3 = new androidx.constraintlayout.compose.f("illustration_title", 1);
                androidx.constraintlayout.compose.f fVar4 = new androidx.constraintlayout.compose.f("illustration_description", 1);
                androidx.constraintlayout.compose.g gVarA = qVar.a(0.1f);
                androidx.constraintlayout.compose.g gVarA2 = qVar.a(0.9f);
                androidx.constraintlayout.compose.g gVarA3 = qVar.a(0.125f);
                androidx.constraintlayout.compose.g gVarA4 = qVar.a(0.875f);
                x xVar = new x(11);
                androidx.constraintlayout.compose.c cVar = new androidx.constraintlayout.compose.c(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
                xVar.invoke(cVar);
                ArrayList arrayList = qVar.f8920a;
                arrayList.addAll(cVar.b);
                androidx.constraintlayout.compose.c cVar2 = new androidx.constraintlayout.compose.c("illustration_title");
                androidx.constraintlayout.compose.k.b(cVar2.f8908d, gVarA, 6);
                androidx.constraintlayout.compose.k.b(cVar2.f8910f, gVarA2, 6);
                androidx.constraintlayout.compose.u.a(cVar2.f8909e, fVar, 48.0f, 4);
                cVar2.b(androidx.constraintlayout.compose.r.a());
                cVar2.a(androidx.constraintlayout.compose.r.b());
                arrayList.addAll(cVar2.b);
                androidx.constraintlayout.compose.c cVar3 = new androidx.constraintlayout.compose.c("illustration_description");
                androidx.constraintlayout.compose.k.b(cVar3.f8908d, gVarA3, 6);
                androidx.constraintlayout.compose.k.b(cVar3.f8910f, gVarA4, 6);
                androidx.constraintlayout.compose.u.a(cVar3.f8909e, fVar3, 16.0f, 4);
                cVar3.b(androidx.constraintlayout.compose.r.a());
                cVar3.a(androidx.constraintlayout.compose.r.b());
                arrayList.addAll(cVar3.b);
                androidx.constraintlayout.compose.c cVar4 = new androidx.constraintlayout.compose.c("illustration_action_layout");
                androidx.constraintlayout.compose.d dVar = cVar4.f8907c;
                androidx.constraintlayout.compose.k.b(cVar4.f8908d, dVar.b, 6);
                androidx.constraintlayout.compose.k.b(cVar4.f8910f, dVar.f8914d, 6);
                androidx.constraintlayout.compose.u.a(cVar4.f8909e, fVar4, 24.0f, 4);
                androidx.constraintlayout.compose.u.a(cVar4.f8911g, dVar.f8915e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                cVar4.b(androidx.constraintlayout.compose.r.a());
                cVar4.a(androidx.constraintlayout.compose.r.b());
                arrayList.addAll(cVar4.b);
                androidx.constraintlayout.compose.c cVar5 = new androidx.constraintlayout.compose.c("progress_bar_layout");
                androidx.constraintlayout.compose.d dVar2 = cVar5.f8907c;
                androidx.constraintlayout.compose.k.b(cVar5.f8908d, dVar2.b, 6);
                androidx.constraintlayout.compose.k.b(cVar5.f8910f, dVar2.f8914d, 6);
                androidx.constraintlayout.compose.u.a(cVar5.f8909e, fVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                androidx.constraintlayout.compose.u.a(cVar5.f8911g, fVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                cVar5.b(androidx.constraintlayout.compose.r.a());
                cVar5.a(androidx.constraintlayout.compose.r.a());
                arrayList.addAll(cVar5.b);
                return Unit.f87273a;
            case 11:
                androidx.constraintlayout.compose.c cVar6 = (androidx.constraintlayout.compose.c) obj;
                cVar6.getClass();
                androidx.constraintlayout.compose.e eVar = cVar6.f8908d;
                androidx.constraintlayout.compose.d dVar3 = cVar6.f8907c;
                androidx.constraintlayout.compose.k.b(eVar, dVar3.b, 6);
                androidx.constraintlayout.compose.k.b(cVar6.f8910f, dVar3.f8914d, 6);
                androidx.constraintlayout.compose.u.a(cVar6.f8909e, dVar3.f8913c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                cVar6.b(androidx.constraintlayout.compose.r.c(280.0f));
                cVar6.a(androidx.constraintlayout.compose.r.c(200.0f));
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.z.a(b0Var2);
                return Unit.f87273a;
            case 13:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 14:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, "");
                androidx.compose.ui.semantics.y.j(b0Var3, false);
                return Unit.f87273a;
            case 15:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 16:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 17:
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.z.a(b0Var4);
                return Unit.f87273a;
            case 18:
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                androidx.compose.ui.semantics.z.a(b0Var5);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.ui.semantics.b0 b0Var6 = (androidx.compose.ui.semantics.b0) obj;
                b0Var6.getClass();
                androidx.compose.ui.semantics.z.a(b0Var6);
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.semantics.b0 b0Var7 = (androidx.compose.ui.semantics.b0) obj;
                b0Var7.getClass();
                androidx.compose.ui.semantics.y.h(b0Var7, "");
                androidx.compose.ui.semantics.y.j(b0Var7, false);
                return Unit.f87273a;
            case 21:
                androidx.compose.ui.semantics.b0 b0Var8 = (androidx.compose.ui.semantics.b0) obj;
                b0Var8.getClass();
                androidx.compose.ui.semantics.y.h(b0Var8, "otp field");
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.semantics.b0 b0Var9 = (androidx.compose.ui.semantics.b0) obj;
                b0Var9.getClass();
                androidx.compose.ui.semantics.z.a(b0Var9);
                return Unit.f87273a;
            case 23:
                androidx.compose.ui.semantics.b0 b0Var10 = (androidx.compose.ui.semantics.b0) obj;
                b0Var10.getClass();
                androidx.compose.ui.semantics.z.a(b0Var10);
                return Unit.f87273a;
            case 24:
                androidx.compose.ui.semantics.b0 b0Var11 = (androidx.compose.ui.semantics.b0) obj;
                b0Var11.getClass();
                androidx.compose.ui.semantics.z.a(b0Var11);
                return Unit.f87273a;
            case 25:
                androidx.compose.ui.semantics.b0 b0Var12 = (androidx.compose.ui.semantics.b0) obj;
                b0Var12.getClass();
                androidx.compose.ui.semantics.z.a(b0Var12);
                return Unit.f87273a;
            case 26:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.ui.semantics.b0 b0Var13 = (androidx.compose.ui.semantics.b0) obj;
                b0Var13.getClass();
                androidx.compose.ui.semantics.y.h(b0Var13, "Rive Animation");
                return Unit.f87273a;
            case 28:
                ((View) obj).getClass();
                return Unit.f87273a;
            default:
                androidx.compose.ui.semantics.b0 b0Var14 = (androidx.compose.ui.semantics.b0) obj;
                b0Var14.getClass();
                androidx.compose.ui.semantics.z.a(b0Var14);
                return Unit.f87273a;
        }
    }
}
