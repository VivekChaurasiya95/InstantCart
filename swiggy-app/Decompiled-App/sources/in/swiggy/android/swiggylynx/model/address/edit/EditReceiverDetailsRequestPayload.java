package in.swiggy.android.swiggylynx.model.address.edit;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/EditReceiverDetailsRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class EditReceiverDetailsRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64890a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f64895g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/EditReceiverDetailsRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/edit/EditReceiverDetailsRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return EditReceiverDetailsRequestPayload$$serializer.INSTANCE;
        }
    }

    public EditReceiverDetailsRequestPayload(int i2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, EditReceiverDetailsRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64890a = str;
        this.b = str2;
        this.f64891c = str3;
        this.f64892d = str4;
        this.f64893e = str5;
        if ((i2 & 32) == 0) {
            this.f64894f = null;
        } else {
            this.f64894f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f64895g = true;
        } else {
            this.f64895g = z;
        }
    }
}
