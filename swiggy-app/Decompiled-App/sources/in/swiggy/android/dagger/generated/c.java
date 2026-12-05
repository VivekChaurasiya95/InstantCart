package in.swiggy.android.dagger.generated;

import androidx.work.p;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;
import kotlinx.serialization.json.g;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39683a;

    public /* synthetic */ c(int i2) {
        this.f39683a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f39683a) {
            case 0:
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj;
                composeHostRoute.getClass();
                return Boolean.valueOf(composeHostRoute instanceof SearchRoute);
            case 1:
                ((in.swiggy.android.dash.alternativeselection.list.a) obj).getClass();
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.dash.alternativeselection.list.a) obj).getClass();
                return Unit.f87273a;
            case 3:
                ((Response) obj).getClass();
                return p.b();
            case 4:
                w.h("Error", ((Throwable) obj).getMessage());
                return Unit.f87273a;
            case 5:
                Throwable th = (Throwable) obj;
                w.i("ExpandedMapService", th.getMessage(), th);
                return Unit.f87273a;
            case 6:
                w.l("ExpandedMapViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 7:
                w.l("ExpandedMapViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 8:
                ((TimelineState) obj).getClass();
                return Unit.f87273a;
            case 9:
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                w.l("n", (Throwable) obj);
                return Unit.f87273a;
            case 12:
                return Unit.f87273a;
            case 13:
                w.l("n", (Throwable) obj);
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                String str = (String) obj;
                str.getClass();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                return x.i(lowerCase);
            case 18:
                g gVar = (g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                g gVar2 = (g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 20:
                w.l("DineoutRestaurantDetailViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 21:
                return Unit.f87273a;
            case 22:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 23:
                BottomBarEntity bottomBarEntity = (BottomBarEntity) obj;
                bottomBarEntity.getClass();
                String blIdentifier = bottomBarEntity.getData().getBlIdentifier();
                return blIdentifier == null ? "" : blIdentifier;
            case 24:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 25:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 26:
                w.l("DiscoveryViewModel", (Throwable) obj);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                fVar.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar));
            case 28:
                return Unit.f87273a;
            default:
                return Unit.f87273a;
        }
    }
}
