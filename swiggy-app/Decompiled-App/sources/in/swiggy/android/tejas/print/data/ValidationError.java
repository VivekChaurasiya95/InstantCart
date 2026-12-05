package in.swiggy.android.tejas.print.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0010R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/print/data/ValidationError;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/print/data/ValidationErrorCode;", CLConstants.FIELD_ERROR_CODE, "Lin/swiggy/android/tejas/print/data/ValidationErrorCode;", "getErrorCode", "()Lin/swiggy/android/tejas/print/data/ValidationErrorCode;", "getErrorCode$annotations", "()V", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle$annotations", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "getDescription$annotations", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class ValidationError implements Parcelable {
    private final String description;
    private final ValidationErrorCode errorCode;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<ValidationError> CREATOR = new c();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(10)), null, null};

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.print.data.ValidationError", aVar, 3);
            l1Var.k(CLConstants.FIELD_ERROR_CODE, false);
            l1Var.k(EntityTileTextContainer.TITLE, true);
            l1Var.k(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            KSerializer kSerializerX = com.facebook.appevents.j.x((KSerializer) ValidationError.$childSerializers[0].getF87262a());
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = ValidationError.$childSerializers;
            boolean z = true;
            int i2 = 0;
            ValidationErrorCode validationErrorCode = null;
            String str = null;
            String str2 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    validationErrorCode = (ValidationErrorCode) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), validationErrorCode);
                    i2 |= 1;
                } else if (iO == 1) {
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new ValidationError(i2, validationErrorCode, str, str2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            ValidationError validationError = (ValidationError) obj;
            validationError.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            ValidationError.c(validationError, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ValidationError(parcel.readInt() == 0 ? null : ValidationErrorCode.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ValidationError[i2];
        }
    }

    public /* synthetic */ ValidationError(int i2, ValidationErrorCode validationErrorCode, String str, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.errorCode = validationErrorCode;
        if ((i2 & 2) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i2 & 4) == 0) {
            this.description = "";
        } else {
            this.description = str2;
        }
    }

    public static final /* synthetic */ void c(ValidationError validationError, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.i(serialDescriptor, 0, $childSerializers[0].getF87262a(), validationError.errorCode);
        if (bVar.o(serialDescriptor) || !Intrinsics.e(validationError.title, "")) {
            bVar.i(serialDescriptor, 1, z1.f88597a, validationError.title);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(validationError.description, "")) {
            return;
        }
        bVar.i(serialDescriptor, 2, z1.f88597a, validationError.description);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidationError)) {
            return false;
        }
        ValidationError validationError = (ValidationError) obj;
        return this.errorCode == validationError.errorCode && Intrinsics.e(this.title, validationError.title) && Intrinsics.e(this.description, validationError.description);
    }

    public final int hashCode() {
        ValidationErrorCode validationErrorCode = this.errorCode;
        int iHashCode = (validationErrorCode == null ? 0 : validationErrorCode.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        ValidationErrorCode validationErrorCode = this.errorCode;
        String str = this.title;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("ValidationError(errorCode=");
        sb.append(validationErrorCode);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        return androidx.camera.camera2.internal.l.v(sb, str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        ValidationErrorCode validationErrorCode = this.errorCode;
        if (validationErrorCode == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            validationErrorCode.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.title);
        parcel.writeString(this.description);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.data.ValidationError$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public ValidationError(ValidationErrorCode validationErrorCode, String str, String str2) {
        this.errorCode = validationErrorCode;
        this.title = str;
        this.description = str2;
    }
}
