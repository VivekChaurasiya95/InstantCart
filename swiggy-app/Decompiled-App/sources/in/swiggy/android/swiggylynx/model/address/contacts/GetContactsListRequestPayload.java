package in.swiggy.android.swiggylynx.model.address.contacts;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.searchresults.aisearchloader.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class GetContactsListRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f64867h = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(9)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64868a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f64870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f64871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f64872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f64873g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/contacts/GetContactsListRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetContactsListRequestPayload$$serializer.INSTANCE;
        }
    }

    public GetContactsListRequestPayload(int i2, String str, String str2, boolean z, Integer num, List list, String str3, String str4) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, GetContactsListRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64868a = str;
        this.b = str2;
        this.f64869c = z;
        if ((i2 & 8) == 0) {
            this.f64870d = null;
        } else {
            this.f64870d = num;
        }
        if ((i2 & 16) == 0) {
            this.f64871e = null;
        } else {
            this.f64871e = list;
        }
        if ((i2 & 32) == 0) {
            this.f64872f = null;
        } else {
            this.f64872f = str3;
        }
        if ((i2 & 64) == 0) {
            this.f64873g = null;
        } else {
            this.f64873g = str4;
        }
    }
}
