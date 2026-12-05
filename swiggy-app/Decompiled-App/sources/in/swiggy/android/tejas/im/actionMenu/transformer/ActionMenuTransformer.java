package in.swiggy.android.tejas.im.actionMenu.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.im.v1.ActionMenu;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.actionMenu.ActionMenuItemEntity;
import in.swiggy.android.tejas.im.actionMenu.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/im/actionMenu/transformer/ActionMenuTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/utils/HomeConfigData;", "", "Lin/swiggy/android/tejas/im/actionMenu/a;", "<init>", "()V", "t", "transform", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/utils/HomeConfigData;)Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionMenuTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public List<a> transform(@NotNull HomeConfigData t) {
        a aVar;
        t.getClass();
        SuccessResponse.PageConfigs pageConfig = t.getPageConfig();
        if (Intrinsics.e(pageConfig, new SuccessResponse.PageConfigs(null, null, 3, null))) {
            return null;
        }
        List<Card> config_info = pageConfig.getConfig_info();
        ArrayList arrayList = new ArrayList();
        for (Card card : config_info) {
            AnyMessage card2 = card.getCard();
            if ((card2 != null ? (ActionMenu) card2.unpackOrNull(ActionMenu.ADAPTER) : null) != null) {
                AnyMessage card3 = card.getCard();
                card3.getClass();
                List<ActionMenu.Action> actions = ((ActionMenu) card3.unpack(ActionMenu.ADAPTER)).getActions();
                ArrayList arrayList2 = new ArrayList(b0.q(actions, 10));
                for (ActionMenu.Action action : actions) {
                    arrayList2.add(new ActionMenuItemEntity(action.getText(), action.getIcon(), action.getCta()));
                }
                aVar = new a(arrayList2);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
