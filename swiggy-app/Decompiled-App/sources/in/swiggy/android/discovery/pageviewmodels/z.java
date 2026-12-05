package in.swiggy.android.discovery.pageviewmodels;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.swiggy.android.discovery.usecases.j1;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42283a;

    public /* synthetic */ z(int i2) {
        this.f42283a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        boolean z = false;
        switch (this.f42283a) {
            case 0:
                return Unit.f87273a;
            case 1:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                fVar.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar));
            case 2:
                return Unit.f87273a;
            case 3:
                return Unit.f87273a;
            case 4:
                in.swiggy.android.commons.utils.w.l("SplitCardErrorViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 5:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                in.swiggy.android.commons.utils.w.l("DineoutRestaurantDetailViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                nVar.getClass();
                return new in.swiggy.android.tejas.oldapi.models.listing.e(nVar.e(), nVar.i(), nVar.g(), nVar.c(), nVar.d(), nVar.h() ? 1 : 0, 1, nVar.f());
            case 11:
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                eVar.getClass();
                arrow.core.d dVarR = com.payu.otpparser.d.R(eVar.e(), new z(13));
                int i2 = j1.f42860a[eVar.r().ordinal()];
                if (i2 == 1) {
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO;
                } else if (i2 == 2) {
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX;
                } else {
                    if (i2 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE;
                }
                return new in.swiggy.android.tejas.oldapi.models.listing.b(eVar.k(), eVar.j(), dVarR, str, 1, eVar.t(), Boolean.TRUE, Boolean.valueOf(eVar.b()), eVar.n());
            case 12:
                return Unit.f87273a;
            case 13:
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                dVar.getClass();
                return new in.swiggy.android.tejas.oldapi.models.listing.c(dVar.a().getTitle(), dVar.a().getId(), dVar.a().getSelected() ? 1 : 0, 1, null);
            case 14:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 15:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 16:
                in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) obj;
                uVar.getClass();
                return CollectionsKt.L(uVar.I);
            case 17:
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar2 = (in.swiggy.android.mxn.feature.dynamicwidget.e) obj;
                eVar2.getClass();
                Collection<m1> collectionValues = eVar2.f58776k.getDynamicWidgetConfig().getTemplatingConfig().values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator<T> it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((m1) it.next()) instanceof g1) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 18:
                in.swiggy.android.tejas.feature.listing.facets.model.i iVar = (in.swiggy.android.tejas.feature.listing.facets.model.i) obj;
                iVar.getClass();
                return Boolean.valueOf(iVar.b() == null);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.tejas.feature.listing.facets.model.i iVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.i) obj;
                iVar2.getClass();
                Integer numB = iVar2.b();
                if (numB != null) {
                    return numB;
                }
                return Integer.MAX_VALUE;
            case 20:
                in.swiggy.android.tejas.feature.listing.facets.model.i iVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.i) obj;
                iVar3.getClass();
                return Integer.valueOf(iVar3.a());
            case 21:
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                dVar2.getClass();
                return Boolean.valueOf(dVar2.a().getSelected());
            case 22:
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                nVar2.getClass();
                return Boolean.valueOf(nVar2.f());
            case 23:
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                dVar3.getClass();
                return Boolean.valueOf(dVar3.a().getSelected());
            case 24:
                in.swiggy.android.commons.utils.w.l("in.swiggy.android.discovery.viewmodels.i", (Throwable) obj);
                return Unit.f87273a;
            case 25:
                in.swiggy.android.commons.utils.w.l("FlipTextCommViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 26:
                in.swiggy.android.commons.utils.w.l("DODishFavoriteViewModelV1", (Throwable) obj);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.commons.utils.w.l("DishViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 28:
                in.swiggy.android.commons.utils.w.l("DishViewModelV4", (Throwable) obj);
                return Unit.f87273a;
            default:
                in.swiggy.android.commons.utils.w.l("DishViewModelV4", (Throwable) obj);
                return Unit.f87273a;
        }
    }
}
