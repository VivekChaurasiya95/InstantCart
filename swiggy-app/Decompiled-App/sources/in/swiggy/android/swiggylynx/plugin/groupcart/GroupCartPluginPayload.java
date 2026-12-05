package in.swiggy.android.swiggylynx.plugin.groupcart;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u0000 \n2\u00020\u0001:\u0002\u000b\nR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/groupcart/GroupCartPluginPayload;", "Lcom/swiggy/lynx/model/request/f;", "", "a", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", AnalyticsAttribute.USER_ID_ATTRIBUTE, "b", "groupCartId", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GroupCartPluginPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AnalyticsAttribute.USER_ID_ATTRIBUTE)
    private final String userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("groupCartId")
    private final String groupCartId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/groupcart/GroupCartPluginPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/groupcart/GroupCartPluginPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GroupCartPluginPayload$$serializer.INSTANCE;
        }
    }

    public GroupCartPluginPayload(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.userId = null;
        } else {
            this.userId = str;
        }
        if ((i2 & 2) == 0) {
            this.groupCartId = null;
        } else {
            this.groupCartId = str2;
        }
    }

    public static final /* synthetic */ void b(GroupCartPluginPayload groupCartPluginPayload, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        f.write$Self(groupCartPluginPayload, bVar, serialDescriptor);
        if (bVar.o(serialDescriptor) || groupCartPluginPayload.userId != null) {
            bVar.i(serialDescriptor, 0, z1.f88597a, groupCartPluginPayload.userId);
        }
        if (!bVar.o(serialDescriptor) && groupCartPluginPayload.groupCartId == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, z1.f88597a, groupCartPluginPayload.groupCartId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGroupCartId() {
        return this.groupCartId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupCartPluginPayload)) {
            return false;
        }
        GroupCartPluginPayload groupCartPluginPayload = (GroupCartPluginPayload) obj;
        return Intrinsics.e(this.userId, groupCartPluginPayload.userId) && Intrinsics.e(this.groupCartId, groupCartPluginPayload.groupCartId);
    }

    public final int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupCartId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("GroupCartPluginPayload(userId=", this.userId, ", groupCartId=", this.groupCartId, ")");
    }

    public GroupCartPluginPayload() {
        this.userId = null;
        this.groupCartId = null;
    }
}
