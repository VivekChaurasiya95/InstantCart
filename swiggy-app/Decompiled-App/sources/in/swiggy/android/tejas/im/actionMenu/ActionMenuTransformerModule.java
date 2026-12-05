package in.swiggy.android.tejas.im.actionMenu;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.actionMenu.transformer.ActionMenuTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/im/actionMenu/ActionMenuTransformerModule;", "", "Lin/swiggy/android/tejas/im/actionMenu/transformer/ActionMenuTransformer;", "transformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/utils/HomeConfigData;", "", "Lin/swiggy/android/tejas/im/actionMenu/a;", "bindsActionMenuTransformer", "(Lin/swiggy/android/tejas/im/actionMenu/transformer/ActionMenuTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ActionMenuTransformerModule {
    @NotNull
    c bindsActionMenuTransformer(@NotNull ActionMenuTransformer transformer);
}
