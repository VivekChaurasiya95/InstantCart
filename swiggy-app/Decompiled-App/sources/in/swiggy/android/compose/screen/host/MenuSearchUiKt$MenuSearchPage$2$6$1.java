package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuSearchUiKt$MenuSearchPage$2$6$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public final void e(String str) {
        str.getClass();
        pb pbVar = (pb) this.receiver;
        pbVar.getClass();
        MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) pbVar.U2.get(str);
        if (menuItemV2Entity == null) {
            return;
        }
        pbVar.p.d(pbVar.p.q("menu-pre-search", "click-image", menuItemV2Entity.getData().getMenuItem().mId, "", ""));
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pbVar), null, null, new MenuComposeViewModel$onPreSearchItemClick$1(pbVar, menuItemV2Entity, null), 3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((String) obj);
        return Unit.f87273a;
    }
}
