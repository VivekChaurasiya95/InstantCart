package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "IMAGE_VALIDATION_STATUS_INVALID", "IMAGE_VALIDATION_STATUS_PENDING", "IMAGE_VALIDATION_STATUS_APPROVED", "IMAGE_VALIDATION_STATUS_REJECTED", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_APPROVED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_PENDING;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_REJECTED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ImageValidationStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ImageValidationStatus> ADAPTER = new k0(kotlin.jvm.internal.q.a(ImageValidationStatus.class), Syntax.PROTO_3, IMAGE_VALIDATION_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26921a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ImageValidationStatus a(int i2) {
            if (i2 == 0) {
                return IMAGE_VALIDATION_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return IMAGE_VALIDATION_STATUS_PENDING.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : IMAGE_VALIDATION_STATUS_REJECTED.INSTANCE;
            }
            return IMAGE_VALIDATION_STATUS_APPROVED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_APPROVED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VALIDATION_STATUS_APPROVED extends ImageValidationStatus {

        @NotNull
        public static final IMAGE_VALIDATION_STATUS_APPROVED INSTANCE = new IMAGE_VALIDATION_STATUS_APPROVED();

        private IMAGE_VALIDATION_STATUS_APPROVED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VALIDATION_STATUS_APPROVED);
        }

        public final int hashCode() {
            return 1382401356;
        }

        public final String toString() {
            return "IMAGE_VALIDATION_STATUS_APPROVED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VALIDATION_STATUS_INVALID extends ImageValidationStatus {

        @NotNull
        public static final IMAGE_VALIDATION_STATUS_INVALID INSTANCE = new IMAGE_VALIDATION_STATUS_INVALID();

        private IMAGE_VALIDATION_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VALIDATION_STATUS_INVALID);
        }

        public final int hashCode() {
            return 719218850;
        }

        public final String toString() {
            return "IMAGE_VALIDATION_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_PENDING;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VALIDATION_STATUS_PENDING extends ImageValidationStatus {

        @NotNull
        public static final IMAGE_VALIDATION_STATUS_PENDING INSTANCE = new IMAGE_VALIDATION_STATUS_PENDING();

        private IMAGE_VALIDATION_STATUS_PENDING() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VALIDATION_STATUS_PENDING);
        }

        public final int hashCode() {
            return -1923153854;
        }

        public final String toString() {
            return "IMAGE_VALIDATION_STATUS_PENDING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$IMAGE_VALIDATION_STATUS_REJECTED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_VALIDATION_STATUS_REJECTED extends ImageValidationStatus {

        @NotNull
        public static final IMAGE_VALIDATION_STATUS_REJECTED INSTANCE = new IMAGE_VALIDATION_STATUS_REJECTED();

        private IMAGE_VALIDATION_STATUS_REJECTED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_VALIDATION_STATUS_REJECTED);
        }

        public final int hashCode() {
            return -411340013;
        }

        public final String toString() {
            return "IMAGE_VALIDATION_STATUS_REJECTED";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageValidationStatus;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ImageValidationStatus {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.ImageValidationStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26921a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ImageValidationStatus(int i2) {
        this.f26921a = i2;
    }

    @NotNull
    public static final ImageValidationStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26921a() {
        return this.f26921a;
    }

    public /* synthetic */ ImageValidationStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
