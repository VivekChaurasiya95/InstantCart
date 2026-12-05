package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.module;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer.CategoryParentTypeMapperDataTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/module/DigitalMenuTransformerModule;", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/transformer/CategoryParentTypeMapperDataTransformer;", "categoryParentTypeMapperDataTransformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/CategoryParentTypeMapper;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperEntity;", "bindsCategoryParentTypeMapperDataTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/transformer/CategoryParentTypeMapperDataTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DigitalMenuTransformerModule {
    @NotNull
    c bindsCategoryParentTypeMapperDataTransformer(@NotNull CategoryParentTypeMapperDataTransformer categoryParentTypeMapperDataTransformer);
}
