package in.swiggy.android.commonsui.view.video;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/commonsui/view/video/IExoPlayerEventHandler;", "", "handleOnClickEvent", "", "data", "Lin/swiggy/android/commonsui/view/video/GenericEventData;", "handleImpressionEvent", "onScreenViewed", "screenName", "", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IExoPlayerEventHandler {
    void handleImpressionEvent(GenericEventData data);

    void handleOnClickEvent(GenericEventData data);

    void onScreenViewed(GenericEventData data);

    void onScreenViewed(String screenName);
}
