package in.swiggy.android.dosplitbill.presentation.ui;

import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.z;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.matchhours_kit.state.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.g;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47305a;

    public /* synthetic */ b(int i2) {
        this.f47305a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CardGrid cardGrid;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        switch (this.f47305a) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                z.a(b0Var);
                return Unit.f87273a;
            case 1:
                Contact contact = (Contact) obj;
                contact.getClass();
                return contact.f47278a;
            case 2:
                Contact contact2 = (Contact) obj;
                contact2.getClass();
                return contact2.f47278a;
            case 3:
                VoucherItem voucherItem = (VoucherItem) obj;
                voucherItem.getClass();
                return voucherItem.getVoucherId();
            case 4:
                List list = (List) obj;
                list.getClass();
                List listS0 = CollectionsKt.s0(new androidx.camera.core.streamsharing.a(new in.swiggy.android.feature.address.a(z ? 1 : 0), 7), list);
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listS0, 10));
                Iterator it = listS0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((in.swiggy.koordinates.core.a) it.next()).f85041a);
                }
                return arrayList;
            case 5:
                return Unit.f87273a;
            case 6:
                return Unit.f87273a;
            case 7:
                GridEntity gridEntity = (GridEntity) obj;
                gridEntity.getClass();
                return gridEntity.getData().getWidgetItem();
            case 8:
                GridMealsSection gridMealsSection = (GridMealsSection) obj;
                gridMealsSection.getClass();
                return CollectionsKt.L(gridMealsSection.getItems());
            case 9:
                ((ContextualTriggerState) obj).getClass();
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                g gVar = (g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 13:
                g gVar2 = (g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 14:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 15:
                w.l("FileStorageActivityViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 16:
                String str = ((Variation) obj).mId;
                return str == null ? "" : str;
            case 17:
                ((in.swiggy.android.feature.filters.viewmodel.a) obj).getClass();
                return Unit.f87273a;
            case 18:
                in.swiggy.android.tejas.oldapi.models.listing.c cVar = (in.swiggy.android.tejas.oldapi.models.listing.c) obj;
                cVar.getClass();
                if (cVar.g() && cVar.h()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.tejas.oldapi.models.listing.e eVar = (in.swiggy.android.tejas.oldapi.models.listing.e) obj;
                eVar.getClass();
                if (eVar.h() && eVar.i()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 20:
                ((Map) obj).getClass();
                return Boolean.TRUE;
            case 21:
                return Unit.f87273a;
            case 22:
                return Unit.f87273a;
            case 23:
                return Unit.f87273a;
            case 24:
                return Boolean.valueOf(((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.pagination.viewmodels.e);
            case 25:
                f fVar = (f) obj;
                fVar.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar));
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((String) obj).getClass();
                return Unit.f87273a;
            case 28:
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                aVar.getClass();
                in.swiggy.android.mxn.grid.basevm.d dVar = aVar instanceof in.swiggy.android.mxn.grid.basevm.d ? (in.swiggy.android.mxn.grid.basevm.d) aVar : null;
                GridWidgetItem widgetItem = (dVar == null || (cardGrid = dVar.G) == null) ? null : cardGrid.getWidgetItem();
                if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                    return (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
                }
                return null;
            default:
                w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, (Throwable) obj);
                return Unit.f87273a;
        }
    }
}
