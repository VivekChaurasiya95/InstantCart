package com.facebook.shimmer;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/facebook/shimmer/ScreenIdleAndInViewportShimmerInterface;", "", "doOnShimmerAnimationStarted", "", "doOnShimmerViewInsideViewPort", "doOnShimmerViewOutsideViewPort", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ScreenIdleAndInViewportShimmerInterface {
    void doOnShimmerAnimationStarted();

    void doOnShimmerViewInsideViewPort();

    void doOnShimmerViewOutsideViewPort();
}
