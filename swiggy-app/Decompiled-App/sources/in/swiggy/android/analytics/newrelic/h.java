package in.swiggy.android.analytics.newrelic;

import androidx.compose.animation.core.l0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.text.x0;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30095a;

    public /* synthetic */ h(int i2) {
        this.f30095a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.f30095a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 1:
                w.l("b", (Throwable) obj);
                return Unit.f87273a;
            case 2:
                w.l("b", (Throwable) obj);
                return Unit.f87273a;
            case 3:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 4:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("DELETE FROM TempStorage WHERE ts <= ?");
                try {
                    cVarU1.b(1, 604800000L);
                    cVarU1.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar));
                } finally {
                    cVarU1.close();
                }
            case 5:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                gVar2.f88614a = true;
                gVar2.f88616d = false;
                return Unit.f87273a;
            case 6:
                androidx.activity.a.z(obj);
                int i2 = BaseFragment.Z;
                throw null;
            case 7:
                androidx.activity.a.z(obj);
                int i3 = BaseMvvmActivity.u;
                throw null;
            case 8:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                gVar3.getClass();
                gVar3.f88615c = true;
                return Unit.f87273a;
            case 9:
                kotlinx.serialization.json.g gVar4 = (kotlinx.serialization.json.g) obj;
                gVar4.getClass();
                gVar4.f88615c = true;
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return LandingCollectionDeeplinkProcessor.json$lambda$0((kotlinx.serialization.json.g) obj);
            case 12:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 13:
                l0 l0Var = (l0) obj;
                l0Var.getClass();
                l0Var.f2591a = r.ERROR_CODE_BAD_REQUEST;
                Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                l0Var.a(0, fValueOf);
                Float fValueOf2 = Float.valueOf(4.0f);
                l0Var.a(50, fValueOf2);
                Float fValueOf3 = Float.valueOf(-4.0f);
                l0Var.a(150, fValueOf3);
                l0Var.a(200, fValueOf);
                l0Var.a(AnalyticsEvent.EVENT_TYPE_LIMIT, fValueOf2);
                l0Var.a(AnalyticsEvent.EVENT_TYPE_LIMIT, fValueOf3);
                l0Var.a(r.ERROR_CODE_BAD_REQUEST, fValueOf);
                return Unit.f87273a;
            case 14:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 15:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 16:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 17:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 18:
                kotlinx.serialization.json.g gVar5 = (kotlinx.serialization.json.g) obj;
                gVar5.getClass();
                gVar5.f88615c = true;
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 20:
                w.l("LandingViewCartViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 21:
                kotlinx.serialization.json.g gVar6 = (kotlinx.serialization.json.g) obj;
                gVar6.getClass();
                gVar6.f88615c = true;
                return Unit.f87273a;
            case 22:
                kotlinx.serialization.json.g gVar7 = (kotlinx.serialization.json.g) obj;
                gVar7.getClass();
                gVar7.f88615c = true;
                gVar7.f88614a = true;
                return Unit.f87273a;
            case 23:
                kotlinx.serialization.json.g gVar8 = (kotlinx.serialization.json.g) obj;
                gVar8.getClass();
                gVar8.f88615c = true;
                gVar8.f88614a = true;
                return Unit.f87273a;
            case 24:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 25:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 26:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 28:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            default:
                w.l("HomeActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
        }
    }
}
