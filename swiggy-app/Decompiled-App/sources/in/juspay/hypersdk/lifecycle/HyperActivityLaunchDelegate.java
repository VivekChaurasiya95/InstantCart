package in.juspay.hypersdk.lifecycle;

import android.content.Intent;
import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.ui.ActivityLaunchDelegate;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\"\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lin/juspay/hypersdk/lifecycle/HyperActivityLaunchDelegate;", "Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;", "juspayServices", "Lin/juspay/hypersdk/core/JuspayServices;", "(Lin/juspay/hypersdk/core/JuspayServices;)V", "startActivityQueue", "Ljava/util/Queue;", "Lin/juspay/hypersdk/lifecycle/HyperActivityLaunchDelegate$IntentQueueData;", "clearQueue", "", "fragmentAttached", "startActivityForResult", "intent", "Landroid/content/Intent;", "requestCode", "", "bundle", "Landroid/os/Bundle;", "IntentQueueData", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HyperActivityLaunchDelegate implements ActivityLaunchDelegate {

    @NotNull
    private final JuspayServices juspayServices;

    @NotNull
    private final Queue<IntentQueueData> startActivityQueue;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lin/juspay/hypersdk/lifecycle/HyperActivityLaunchDelegate$IntentQueueData;", "", "intent", "Landroid/content/Intent;", "requestCode", "", "bundle", "Landroid/os/Bundle;", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "getBundle", "()Landroid/os/Bundle;", "getIntent", "()Landroid/content/Intent;", "getRequestCode", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IntentQueueData {
        private final Bundle bundle;

        @NotNull
        private final Intent intent;
        private final int requestCode;

        public IntentQueueData(@NotNull Intent intent, int i2, Bundle bundle) {
            intent.getClass();
            this.intent = intent;
            this.requestCode = i2;
            this.bundle = bundle;
        }

        public static /* synthetic */ IntentQueueData copy$default(IntentQueueData intentQueueData, Intent intent, int i2, Bundle bundle, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                intent = intentQueueData.intent;
            }
            if ((i3 & 2) != 0) {
                i2 = intentQueueData.requestCode;
            }
            if ((i3 & 4) != 0) {
                bundle = intentQueueData.bundle;
            }
            return intentQueueData.copy(intent, i2, bundle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRequestCode() {
            return this.requestCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Bundle getBundle() {
            return this.bundle;
        }

        @NotNull
        public final IntentQueueData copy(@NotNull Intent intent, int requestCode, Bundle bundle) {
            intent.getClass();
            return new IntentQueueData(intent, requestCode, bundle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IntentQueueData)) {
                return false;
            }
            IntentQueueData intentQueueData = (IntentQueueData) other;
            return Intrinsics.e(this.intent, intentQueueData.intent) && this.requestCode == intentQueueData.requestCode && Intrinsics.e(this.bundle, intentQueueData.bundle);
        }

        public final Bundle getBundle() {
            return this.bundle;
        }

        @NotNull
        public final Intent getIntent() {
            return this.intent;
        }

        public final int getRequestCode() {
            return this.requestCode;
        }

        public int hashCode() {
            int iB = l.b(this.requestCode, this.intent.hashCode() * 31, 31);
            Bundle bundle = this.bundle;
            return iB + (bundle == null ? 0 : bundle.hashCode());
        }

        @NotNull
        public String toString() {
            return "IntentQueueData(intent=" + this.intent + ", requestCode=" + this.requestCode + ", bundle=" + this.bundle + ')';
        }
    }

    public HyperActivityLaunchDelegate(@NotNull JuspayServices juspayServices) {
        juspayServices.getClass();
        this.juspayServices = juspayServices;
        this.startActivityQueue = new ConcurrentLinkedQueue();
    }

    public final void clearQueue() {
        this.startActivityQueue.clear();
    }

    public final void fragmentAttached() {
        for (IntentQueueData intentQueueData : this.startActivityQueue) {
            startActivityForResult(intentQueueData.getIntent(), intentQueueData.getRequestCode(), intentQueueData.getBundle());
        }
    }

    @Override // in.juspay.hypersdk.ui.ActivityLaunchDelegate
    public void startActivityForResult(@NotNull Intent intent, int requestCode, Bundle bundle) {
        intent.getClass();
        HyperFragment fragment = this.juspayServices.getFragment();
        if (fragment == null || !fragment.isAdded()) {
            this.startActivityQueue.add(new IntentQueueData(intent, requestCode, bundle));
        } else {
            fragment.startActivityForResult(intent, requestCode, bundle);
        }
    }
}
