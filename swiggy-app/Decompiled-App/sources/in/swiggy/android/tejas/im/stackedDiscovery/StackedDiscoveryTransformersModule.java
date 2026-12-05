package in.swiggy.android.tejas.im.stackedDiscovery;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/im/stackedDiscovery/StackedDiscoveryTransformersModule;", "", "Lin/swiggy/android/tejas/im/stackedDiscovery/c;", "stackedDiscoveryTransformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/StackedDiscoveryWidget;", "Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryWidgetEntity;", "bindStackedDiscoveryTransformer", "(Lin/swiggy/android/tejas/im/stackedDiscovery/c;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/im/stackedDiscovery/b;", "stackedItemEntityTransformer", "Lcom/swiggy/im/v1/StackedDiscoveryEntity;", "Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryItemEntity;", "bindStackedDiscoveryItemTransformer", "(Lin/swiggy/android/tejas/im/stackedDiscovery/b;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/im/stackedDiscovery/a;", "creativeAssetTransformer", "Lcom/swiggy/im/v1/CreativeAsset;", "Lin/swiggy/android/tejas/im/stackedDiscovery/data/a;", "bindCreativeAssetTransformer", "(Lin/swiggy/android/tejas/im/stackedDiscovery/a;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface StackedDiscoveryTransformersModule {
    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindCreativeAssetTransformer(@NotNull a creativeAssetTransformer);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindStackedDiscoveryItemTransformer(@NotNull b stackedItemEntityTransformer);

    @NotNull
    in.swiggy.android.tejas.commons.transformers.c bindStackedDiscoveryTransformer(@NotNull c stackedDiscoveryTransformer);
}
