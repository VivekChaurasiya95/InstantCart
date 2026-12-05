package in.swiggy.android.feature.menuv2.viewmodel;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49588a;

    public /* synthetic */ c(ViewCartLynxActivity viewCartLynxActivity) {
        this.f49588a = 20;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        boolean z = false;
        switch (this.f49588a) {
            case 0:
                w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, (Throwable) obj);
                return Unit.f87273a;
            case 1:
                w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, (Throwable) obj);
                return Unit.f87273a;
            case 2:
                w.l("MenuItemFullDetailsViewModelV2", (Throwable) obj);
                return Unit.f87273a;
            case 3:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 4:
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj;
                eVar.getClass();
                if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 5:
                w.l("SearchFragmentViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 6:
                ((Integer) obj).getClass();
                return Boolean.FALSE;
            case 7:
                n nVar = (n) obj;
                nVar.getClass();
                return Boolean.valueOf(nVar.f());
            case 8:
                ((Throwable) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 10:
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar = (in.swiggy.android.widgetviewmodels.search.presearchquery.b) obj;
                bVar.getClass();
                return bVar.z;
            case 11:
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar2 = (in.swiggy.android.widgetviewmodels.search.presearchquery.b) obj;
                bVar2.getClass();
                return bVar2.f79575a.getQuery();
            case 12:
                w.l("SearchBarViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 13:
                String str = (String) obj;
                in.swiggy.android.commonapp.navigator.e eVar2 = VoiceSearchHalfCardFragment.m2;
                str.getClass();
                String strEncode = Uri.encode(str);
                strEncode.getClass();
                return strEncode;
            case 14:
                w.l("WebviewViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 15:
                Exception exc = (Exception) obj;
                exc.getClass();
                w.l("WebviewViewModel", exc);
                return Unit.f87273a;
            case 16:
                Context context = (Context) obj;
                context.getClass();
                return new AppCompatImageView(context);
            case 17:
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                ((Boolean) obj).getClass();
                ObservableField observableField = ViewCartLynxActivity.x1;
                return Unit.f87273a;
            case 21:
                Exception exc2 = (Exception) obj;
                in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
                exc2.getClass();
                if (LynxActivity.Companion.getClass().isAnonymousClass()) {
                    name = in.swiggy.android.swiggylynx.ui.h.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.swiggylynx.ui.h.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, exc2);
                return Unit.f87273a;
            case 22:
                l lVar = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar2 = CartLynxFragment.j3;
                lVar.getClass();
                String str2 = (String) CollectionsKt.firstOrNull(lVar.i().getImages());
                return str2 == null ? "" : str2;
            case 23:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                in.swiggy.android.commonapp.navigator.a aVar3 = CartLynxFragment.j3;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 24:
                l lVar2 = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar4 = CartLynxFragment.j3;
                lVar2.getClass();
                return lVar2.i().getName();
            case 25:
                l lVar3 = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar5 = CartLynxFragment.j3;
                lVar3.getClass();
                return lVar3.i().getCategory();
            case 26:
                l lVar4 = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar6 = CartLynxFragment.j3;
                lVar4.getClass();
                return String.valueOf(lVar4.i().getPrice().getDiscounted());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                l lVar5 = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar7 = CartLynxFragment.j3;
                lVar5.getClass();
                return lVar5.e();
            case 28:
                l lVar6 = (l) obj;
                in.swiggy.android.commonapp.navigator.a aVar8 = CartLynxFragment.j3;
                lVar6.getClass();
                return lVar6.i().getSpinId();
            default:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(int i2) {
        this.f49588a = i2;
    }
}
