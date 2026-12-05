package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.mediapicker;

import com.appsflyer.internal.k;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/mediapicker/AndroidMediaUploadRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class AndroidMediaUploadRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f65775e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f65776a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f65777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65778d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/mediapicker/AndroidMediaUploadRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/mediapicker/AndroidMediaUploadRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AndroidMediaUploadRequestPayload$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f65775e = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(8)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(9)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(10)), null};
    }

    public AndroidMediaUploadRequestPayload(int i2, List list, List list2, List list3, boolean z) {
        this.f65776a = (i2 & 1) == 0 ? EmptyList.f87280a : list;
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list2;
        }
        if ((i2 & 4) == 0) {
            this.f65777c = null;
        } else {
            this.f65777c = list3;
        }
        if ((i2 & 8) == 0) {
            this.f65778d = false;
        } else {
            this.f65778d = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AndroidMediaUploadRequestPayload)) {
            return false;
        }
        AndroidMediaUploadRequestPayload androidMediaUploadRequestPayload = (AndroidMediaUploadRequestPayload) obj;
        return Intrinsics.e(this.f65776a, androidMediaUploadRequestPayload.f65776a) && Intrinsics.e(this.b, androidMediaUploadRequestPayload.b) && Intrinsics.e(this.f65777c, androidMediaUploadRequestPayload.f65777c) && this.f65778d == androidMediaUploadRequestPayload.f65778d;
    }

    public final int hashCode() {
        List list = this.f65776a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f65777c;
        return Boolean.hashCode(this.f65778d) + ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = k.n(this.f65776a, this.b, "AndroidMediaUploadRequestPayload(sources=", ", galleryMediaTypes=", ", fileTypes=");
        sbN.append(this.f65777c);
        sbN.append(", skipHalfCard=");
        sbN.append(this.f65778d);
        sbN.append(")");
        return sbN.toString();
    }
}
