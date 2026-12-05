package in.juspay.hypersdk.lifecycle;

import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.ui.RequestPermissionDelegate;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ#\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lin/juspay/hypersdk/lifecycle/HyperRequestPermissionDelegate;", "Lin/juspay/hypersdk/ui/RequestPermissionDelegate;", "juspayServices", "Lin/juspay/hypersdk/core/JuspayServices;", "(Lin/juspay/hypersdk/core/JuspayServices;)V", "requestQueue", "Ljava/util/Queue;", "Lin/juspay/hypersdk/lifecycle/HyperRequestPermissionDelegate$RequestQueueData;", "clearQueue", "", "fragmentAttached", "requestPermission", "permissions", "", "", "permissionId", "", "([Ljava/lang/String;I)V", "RequestQueueData", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HyperRequestPermissionDelegate implements RequestPermissionDelegate {

    @NotNull
    private final JuspayServices juspayServices;

    @NotNull
    private final Queue<RequestQueueData> requestQueue;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lin/juspay/hypersdk/lifecycle/HyperRequestPermissionDelegate$RequestQueueData;", "", "requests", "", "", "requestCode", "", "([Ljava/lang/String;I)V", "getRequestCode", "()I", "getRequests", "()[Ljava/lang/String;", "[Ljava/lang/String;", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RequestQueueData {
        private final int requestCode;

        @NotNull
        private final String[] requests;

        public RequestQueueData(@NotNull String[] strArr, int i2) {
            strArr.getClass();
            this.requests = strArr;
            this.requestCode = i2;
        }

        public final int getRequestCode() {
            return this.requestCode;
        }

        @NotNull
        public final String[] getRequests() {
            return this.requests;
        }
    }

    public HyperRequestPermissionDelegate(@NotNull JuspayServices juspayServices) {
        juspayServices.getClass();
        this.juspayServices = juspayServices;
        this.requestQueue = new ConcurrentLinkedQueue();
    }

    public final void clearQueue() {
        this.requestQueue.clear();
    }

    public final void fragmentAttached() {
        for (RequestQueueData requestQueueData : this.requestQueue) {
            requestPermission(requestQueueData.getRequests(), requestQueueData.getRequestCode());
        }
    }

    @Override // in.juspay.hypersdk.ui.RequestPermissionDelegate
    public void requestPermission(@NotNull String[] permissions, int permissionId) {
        permissions.getClass();
        HyperFragment fragment = this.juspayServices.getFragment();
        if (fragment == null || !fragment.isAdded()) {
            this.requestQueue.add(new RequestQueueData(permissions, permissionId));
        } else {
            fragment.requestPermissions(permissions, permissionId);
        }
    }
}
