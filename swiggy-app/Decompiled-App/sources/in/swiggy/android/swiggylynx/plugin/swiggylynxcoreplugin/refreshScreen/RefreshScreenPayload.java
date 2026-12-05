package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.refreshScreen;

import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "Params", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RefreshScreenPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65811a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Params f65812c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return RefreshScreenPayload$$serializer.INSTANCE;
        }
    }

    public RefreshScreenPayload(int i2, String str, String str2, Params params) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, RefreshScreenPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65811a = str;
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65812c = new Params();
        } else {
            this.f65812c = params;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefreshScreenPayload)) {
            return false;
        }
        RefreshScreenPayload refreshScreenPayload = (RefreshScreenPayload) obj;
        return Intrinsics.e(this.f65811a, refreshScreenPayload.f65811a) && Intrinsics.e(this.b, refreshScreenPayload.b) && Intrinsics.e(this.f65812c, refreshScreenPayload.f65812c);
    }

    public final int hashCode() {
        return this.f65812c.f65813a.hashCode() + w.b(this.f65811a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RefreshScreenPayload(type=", this.f65811a, ", link=", this.b, ", params=");
        sbW.append(this.f65812c);
        sbW.append(")");
        return sbW.toString();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload$Params;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @g
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f65813a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload$Params$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/refreshScreen/RefreshScreenPayload$Params;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            @NotNull
            public final KSerializer serializer() {
                return RefreshScreenPayload$Params$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Params(int i2, String str) {
            if ((i2 & 1) == 0) {
                this.f65813a = "";
            } else {
                this.f65813a = str;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Params) && Intrinsics.e(this.f65813a, ((Params) obj).f65813a);
        }

        public final int hashCode() {
            return this.f65813a.hashCode();
        }

        public final String toString() {
            return w.D("Params(restaurantId=", this.f65813a, ")");
        }

        public Params() {
            this.f65813a = "";
        }
    }
}
