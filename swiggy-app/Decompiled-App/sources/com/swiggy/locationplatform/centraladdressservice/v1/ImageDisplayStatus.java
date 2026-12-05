package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "IMAGE_DISPLAY_STATUS_INVALID", "IMAGE_DISPLAY_STATUS_DISPLAYABLE", "IMAGE_DISPLAY_STATUS_DISCARDED", "Unrecognized", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_DISCARDED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_DISPLAYABLE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ImageDisplayStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ImageDisplayStatus> ADAPTER = new i0(kotlin.jvm.internal.q.a(ImageDisplayStatus.class), Syntax.PROTO_3, IMAGE_DISPLAY_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26920a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_DISCARDED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_DISPLAY_STATUS_DISCARDED extends ImageDisplayStatus {

        @NotNull
        public static final IMAGE_DISPLAY_STATUS_DISCARDED INSTANCE = new IMAGE_DISPLAY_STATUS_DISCARDED();

        private IMAGE_DISPLAY_STATUS_DISCARDED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_DISPLAY_STATUS_DISCARDED);
        }

        public final int hashCode() {
            return -614348764;
        }

        public final String toString() {
            return "IMAGE_DISPLAY_STATUS_DISCARDED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_DISPLAYABLE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_DISPLAY_STATUS_DISPLAYABLE extends ImageDisplayStatus {

        @NotNull
        public static final IMAGE_DISPLAY_STATUS_DISPLAYABLE INSTANCE = new IMAGE_DISPLAY_STATUS_DISPLAYABLE();

        private IMAGE_DISPLAY_STATUS_DISPLAYABLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_DISPLAY_STATUS_DISPLAYABLE);
        }

        public final int hashCode() {
            return -91759165;
        }

        public final String toString() {
            return "IMAGE_DISPLAY_STATUS_DISPLAYABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$IMAGE_DISPLAY_STATUS_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IMAGE_DISPLAY_STATUS_INVALID extends ImageDisplayStatus {

        @NotNull
        public static final IMAGE_DISPLAY_STATUS_INVALID INSTANCE = new IMAGE_DISPLAY_STATUS_INVALID();

        private IMAGE_DISPLAY_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IMAGE_DISPLAY_STATUS_INVALID);
        }

        public final int hashCode() {
            return -1365850594;
        }

        public final String toString() {
            return "IMAGE_DISPLAY_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ImageDisplayStatus;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ImageDisplayStatus {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.ImageDisplayStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26922a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ImageDisplayStatus(int i2) {
        this.f26920a = i2;
    }

    @NotNull
    public static final ImageDisplayStatus fromValue(int i2) {
        if (i2 == 0) {
            return IMAGE_DISPLAY_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : IMAGE_DISPLAY_STATUS_DISCARDED.INSTANCE;
        }
        return IMAGE_DISPLAY_STATUS_DISPLAYABLE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26922a() {
        return this.f26920a;
    }

    public /* synthetic */ ImageDisplayStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
