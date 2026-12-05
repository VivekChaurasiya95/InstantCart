package in.juspay.hypersmshandler;

import android.content.Context;
import androidx.annotation.Keep;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/juspay/hypersmshandler/SmsComponents;", "", LogCategory.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "smsEventInterface", "Lin/juspay/hypersmshandler/SmsEventInterface;", "getSmsEventInterface", "()Lin/juspay/hypersmshandler/SmsEventInterface;", "tracker", "Lin/juspay/hypersmshandler/Tracker;", "getTracker", "()Lin/juspay/hypersmshandler/Tracker;", "hyper-sms-handler_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SmsComponents {
    @NotNull
    Context getContext();

    @NotNull
    SmsEventInterface getSmsEventInterface();

    @NotNull
    Tracker getTracker();
}
