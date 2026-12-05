package in.swiggy.android.tejas.print.data;

import android.os.Parcel;
import android.os.Parcelable;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0012R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/print/data/ValidateDocumentResponse;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/print/data/ValidationStatus;", "validationStatus", "Lin/swiggy/android/tejas/print/data/ValidationStatus;", "getValidationStatus", "()Lin/swiggy/android/tejas/print/data/ValidationStatus;", "getValidationStatus$annotations", "()V", "Lin/swiggy/android/tejas/print/data/ValidationError;", "validationError", "Lin/swiggy/android/tejas/print/data/ValidationError;", "getValidationError", "()Lin/swiggy/android/tejas/print/data/ValidationError;", "getValidationError$annotations", "Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "documentMetaInfo", "Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "b", "()Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "getDocumentMetaInfo$annotations", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class ValidateDocumentResponse implements Parcelable {
    private final DocumentMetaInfo documentMetaInfo;
    private final ValidationError validationError;

    @NotNull
    private final ValidationStatus validationStatus;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<ValidateDocumentResponse> CREATOR = new c();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(9)), null, null};

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.print.data.ValidateDocumentResponse", aVar, 3);
            l1Var.k("validationStatus", false);
            l1Var.k("validationError", true);
            l1Var.k("documentMetaInfo", true);
            descriptor = l1Var;
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{ValidateDocumentResponse.$childSerializers[0].getF87262a(), com.facebook.appevents.j.x(ValidationError.a.INSTANCE), com.facebook.appevents.j.x(DocumentMetaInfo.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = ValidateDocumentResponse.$childSerializers;
            boolean z = true;
            int i2 = 0;
            ValidationStatus validationStatus = null;
            ValidationError validationError = null;
            DocumentMetaInfo documentMetaInfo = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    validationStatus = (ValidationStatus) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), validationStatus);
                    i2 |= 1;
                } else if (iO == 1) {
                    validationError = (ValidationError) aVarB.n(serialDescriptor, 1, ValidationError.a.INSTANCE, validationError);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    documentMetaInfo = (DocumentMetaInfo) aVarB.n(serialDescriptor, 2, DocumentMetaInfo.a.INSTANCE, documentMetaInfo);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new ValidateDocumentResponse(i2, validationStatus, validationError, documentMetaInfo);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) obj;
            validateDocumentResponse.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            ValidateDocumentResponse.c(validateDocumentResponse, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ValidateDocumentResponse(ValidationStatus.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ValidationError.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DocumentMetaInfo.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ValidateDocumentResponse[i2];
        }
    }

    public /* synthetic */ ValidateDocumentResponse(int i2, ValidationStatus validationStatus, ValidationError validationError, DocumentMetaInfo documentMetaInfo) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.validationStatus = validationStatus;
        if ((i2 & 2) == 0) {
            this.validationError = null;
        } else {
            this.validationError = validationError;
        }
        if ((i2 & 4) == 0) {
            this.documentMetaInfo = null;
        } else {
            this.documentMetaInfo = documentMetaInfo;
        }
    }

    public static final /* synthetic */ void c(ValidateDocumentResponse validateDocumentResponse, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, $childSerializers[0].getF87262a(), validateDocumentResponse.validationStatus);
        if (bVar.o(serialDescriptor) || validateDocumentResponse.validationError != null) {
            bVar.i(serialDescriptor, 1, ValidationError.a.INSTANCE, validateDocumentResponse.validationError);
        }
        if (!bVar.o(serialDescriptor) && validateDocumentResponse.documentMetaInfo == null) {
            return;
        }
        bVar.i(serialDescriptor, 2, DocumentMetaInfo.a.INSTANCE, validateDocumentResponse.documentMetaInfo);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DocumentMetaInfo getDocumentMetaInfo() {
        return this.documentMetaInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidateDocumentResponse)) {
            return false;
        }
        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) obj;
        return this.validationStatus == validateDocumentResponse.validationStatus && Intrinsics.e(this.validationError, validateDocumentResponse.validationError) && Intrinsics.e(this.documentMetaInfo, validateDocumentResponse.documentMetaInfo);
    }

    public final int hashCode() {
        int iHashCode = this.validationStatus.hashCode() * 31;
        ValidationError validationError = this.validationError;
        int iHashCode2 = (iHashCode + (validationError == null ? 0 : validationError.hashCode())) * 31;
        DocumentMetaInfo documentMetaInfo = this.documentMetaInfo;
        return iHashCode2 + (documentMetaInfo != null ? documentMetaInfo.hashCode() : 0);
    }

    public final String toString() {
        return "ValidateDocumentResponse(validationStatus=" + this.validationStatus + ", validationError=" + this.validationError + ", documentMetaInfo=" + this.documentMetaInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.validationStatus.writeToParcel(parcel, i2);
        ValidationError validationError = this.validationError;
        if (validationError == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            validationError.writeToParcel(parcel, i2);
        }
        DocumentMetaInfo documentMetaInfo = this.documentMetaInfo;
        if (documentMetaInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            documentMetaInfo.writeToParcel(parcel, i2);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.data.ValidateDocumentResponse$b, reason: from kotlin metadata */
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

    public ValidateDocumentResponse(ValidationStatus validationStatus, ValidationError validationError, DocumentMetaInfo documentMetaInfo) {
        validationStatus.getClass();
        this.validationStatus = validationStatus;
        this.validationError = validationError;
        this.documentMetaInfo = documentMetaInfo;
    }
}
