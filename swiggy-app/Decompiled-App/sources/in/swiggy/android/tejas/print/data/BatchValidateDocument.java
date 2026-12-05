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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u0005R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/print/data/BatchValidateDocument;", "Landroid/os/Parcelable;", "", "docId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getDocId$annotations", "()V", "Lin/swiggy/android/tejas/print/data/ValidationStatus;", "validationStatus", "Lin/swiggy/android/tejas/print/data/ValidationStatus;", "f", "()Lin/swiggy/android/tejas/print/data/ValidationStatus;", "getValidationStatus$annotations", "Lin/swiggy/android/tejas/print/data/ValidationError;", "validationError", "Lin/swiggy/android/tejas/print/data/ValidationError;", "e", "()Lin/swiggy/android/tejas/print/data/ValidationError;", "getValidationError$annotations", "Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "documentMetaInfo", "Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "c", "()Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "getDocumentMetaInfo$annotations", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class BatchValidateDocument implements Parcelable {

    @NotNull
    private final String docId;
    private final DocumentMetaInfo documentMetaInfo;
    private final ValidationError validationError;

    @NotNull
    private final ValidationStatus validationStatus;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<BatchValidateDocument> CREATOR = new c();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(4)), null, null};

    public static final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.print.data.BatchValidateDocument", aVar, 4);
            l1Var.k("docId", false);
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
            return new KSerializer[]{z1.f88597a, BatchValidateDocument.$childSerializers[1].getF87262a(), com.facebook.appevents.j.x(ValidationError.a.INSTANCE), com.facebook.appevents.j.x(DocumentMetaInfo.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = BatchValidateDocument.$childSerializers;
            boolean z = true;
            int i2 = 0;
            String strM = null;
            ValidationStatus validationStatus = null;
            ValidationError validationError = null;
            DocumentMetaInfo documentMetaInfo = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iO == 1) {
                    validationStatus = (ValidationStatus) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), validationStatus);
                    i2 |= 2;
                } else if (iO == 2) {
                    validationError = (ValidationError) aVarB.n(serialDescriptor, 2, ValidationError.a.INSTANCE, validationError);
                    i2 |= 4;
                } else {
                    if (iO != 3) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    documentMetaInfo = (DocumentMetaInfo) aVarB.n(serialDescriptor, 3, DocumentMetaInfo.a.INSTANCE, documentMetaInfo);
                    i2 |= 8;
                }
            }
            aVarB.c(serialDescriptor);
            return new BatchValidateDocument(i2, strM, validationStatus, validationError, documentMetaInfo);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            BatchValidateDocument batchValidateDocument = (BatchValidateDocument) obj;
            batchValidateDocument.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            BatchValidateDocument.h(batchValidateDocument, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BatchValidateDocument(parcel.readString(), ValidationStatus.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ValidationError.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DocumentMetaInfo.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new BatchValidateDocument[i2];
        }
    }

    public /* synthetic */ BatchValidateDocument(int i2, String str, ValidationStatus validationStatus, ValidationError validationError, DocumentMetaInfo documentMetaInfo) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.docId = str;
        this.validationStatus = validationStatus;
        if ((i2 & 4) == 0) {
            this.validationError = null;
        } else {
            this.validationError = validationError;
        }
        if ((i2 & 8) == 0) {
            this.documentMetaInfo = null;
        } else {
            this.documentMetaInfo = documentMetaInfo;
        }
    }

    public static final /* synthetic */ void h(BatchValidateDocument batchValidateDocument, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        bVar.z(serialDescriptor, 0, batchValidateDocument.docId);
        bVar.C(serialDescriptor, 1, lazyArr[1].getF87262a(), batchValidateDocument.validationStatus);
        if (bVar.o(serialDescriptor) || batchValidateDocument.validationError != null) {
            bVar.i(serialDescriptor, 2, ValidationError.a.INSTANCE, batchValidateDocument.validationError);
        }
        if (!bVar.o(serialDescriptor) && batchValidateDocument.documentMetaInfo == null) {
            return;
        }
        bVar.i(serialDescriptor, 3, DocumentMetaInfo.a.INSTANCE, batchValidateDocument.documentMetaInfo);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DocumentMetaInfo getDocumentMetaInfo() {
        return this.documentMetaInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ValidationError getValidationError() {
        return this.validationError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchValidateDocument)) {
            return false;
        }
        BatchValidateDocument batchValidateDocument = (BatchValidateDocument) obj;
        return Intrinsics.e(this.docId, batchValidateDocument.docId) && this.validationStatus == batchValidateDocument.validationStatus && Intrinsics.e(this.validationError, batchValidateDocument.validationError) && Intrinsics.e(this.documentMetaInfo, batchValidateDocument.documentMetaInfo);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ValidationStatus getValidationStatus() {
        return this.validationStatus;
    }

    public final ValidateDocumentResponse g() {
        return new ValidateDocumentResponse(this.validationStatus, this.validationError, this.documentMetaInfo);
    }

    public final int hashCode() {
        int iHashCode = (this.validationStatus.hashCode() + (this.docId.hashCode() * 31)) * 31;
        ValidationError validationError = this.validationError;
        int iHashCode2 = (iHashCode + (validationError == null ? 0 : validationError.hashCode())) * 31;
        DocumentMetaInfo documentMetaInfo = this.documentMetaInfo;
        return iHashCode2 + (documentMetaInfo != null ? documentMetaInfo.hashCode() : 0);
    }

    public final String toString() {
        return "BatchValidateDocument(docId=" + this.docId + ", validationStatus=" + this.validationStatus + ", validationError=" + this.validationError + ", documentMetaInfo=" + this.documentMetaInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.docId);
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

    /* JADX INFO: renamed from: in.swiggy.android.tejas.print.data.BatchValidateDocument$b, reason: from kotlin metadata */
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

    public BatchValidateDocument(String str, ValidationStatus validationStatus, ValidationError validationError, DocumentMetaInfo documentMetaInfo) {
        str.getClass();
        validationStatus.getClass();
        this.docId = str;
        this.validationStatus = validationStatus;
        this.validationError = validationError;
        this.documentMetaInfo = documentMetaInfo;
    }
}
