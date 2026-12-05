package in.swiggy.android.swiggylynx.model.address.contacts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/contacts/ContactData;", "", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ContactData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64865a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64866c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/contacts/ContactData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/contacts/ContactData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return ContactData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContactData(int i2, String str, String str2, String str3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, ContactData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64865a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f64866c = null;
        } else {
            this.f64866c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContactData)) {
            return false;
        }
        ContactData contactData = (ContactData) obj;
        return Intrinsics.e(this.f64865a, contactData.f64865a) && Intrinsics.e(this.b, contactData.b) && Intrinsics.e(this.f64866c, contactData.f64866c);
    }

    public final int hashCode() {
        int iB = w.b(this.f64865a.hashCode() * 31, 31, this.b);
        String str = this.f64866c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.v(w.w("ContactData(name=", this.f64865a, ", number=", this.b, ", avatar="), this.f64866c, ")");
    }

    public ContactData(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f64865a = str;
        this.b = str2;
        this.f64866c = str3;
    }
}
