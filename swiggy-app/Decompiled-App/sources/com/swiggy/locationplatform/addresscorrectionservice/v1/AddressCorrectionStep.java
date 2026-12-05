package com.swiggy.locationplatform.addresscorrectionservice.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDRESS_CORRECTION_STEP_INVALID", "ADDRESS_CORRECTION_STEP_DO_NOTHING", "ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK", "ADDRESS_CORRECTION_STEP_NUDGE_USER", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_DO_NOTHING;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_INVALID;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_NUDGE_USER;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$Unrecognized;", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddressCorrectionStep implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddressCorrectionStep> ADAPTER = new a(q.a(AddressCorrectionStep.class), Syntax.PROTO_3, ADDRESS_CORRECTION_STEP_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26913a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_DO_NOTHING;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CORRECTION_STEP_DO_NOTHING extends AddressCorrectionStep {

        @NotNull
        public static final ADDRESS_CORRECTION_STEP_DO_NOTHING INSTANCE = new ADDRESS_CORRECTION_STEP_DO_NOTHING();

        private ADDRESS_CORRECTION_STEP_DO_NOTHING() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CORRECTION_STEP_DO_NOTHING);
        }

        public final int hashCode() {
            return 1073950471;
        }

        public final String toString() {
            return "ADDRESS_CORRECTION_STEP_DO_NOTHING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_INVALID;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CORRECTION_STEP_INVALID extends AddressCorrectionStep {

        @NotNull
        public static final ADDRESS_CORRECTION_STEP_INVALID INSTANCE = new ADDRESS_CORRECTION_STEP_INVALID();

        private ADDRESS_CORRECTION_STEP_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CORRECTION_STEP_INVALID);
        }

        public final int hashCode() {
            return -794508919;
        }

        public final String toString() {
            return "ADDRESS_CORRECTION_STEP_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_NUDGE_USER;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CORRECTION_STEP_NUDGE_USER extends AddressCorrectionStep {

        @NotNull
        public static final ADDRESS_CORRECTION_STEP_NUDGE_USER INSTANCE = new ADDRESS_CORRECTION_STEP_NUDGE_USER();

        private ADDRESS_CORRECTION_STEP_NUDGE_USER() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CORRECTION_STEP_NUDGE_USER);
        }

        public final int hashCode() {
            return -855542883;
        }

        public final String toString() {
            return "ADDRESS_CORRECTION_STEP_NUDGE_USER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK extends AddressCorrectionStep {

        @NotNull
        public static final ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK INSTANCE = new ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK();

        private ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK);
        }

        public final int hashCode() {
            return 1179372212;
        }

        public final String toString() {
            return "ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AddressCorrectionStep a(int i2) {
            if (i2 == 0) {
                return ADDRESS_CORRECTION_STEP_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ADDRESS_CORRECTION_STEP_DO_NOTHING.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : ADDRESS_CORRECTION_STEP_NUDGE_USER.INSTANCE;
            }
            return ADDRESS_CORRECTION_STEP_REQUEST_VISITOR_FEEDBACK.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep$Unrecognized;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/AddressCorrectionStep;", "", "value", "<init>", "(I)V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddressCorrectionStep {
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

        @Override // com.swiggy.locationplatform.addresscorrectionservice.v1.AddressCorrectionStep, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26913a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddressCorrectionStep(int i2) {
        this.f26913a = i2;
    }

    @NotNull
    public static final AddressCorrectionStep fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26913a() {
        return this.f26913a;
    }

    public /* synthetic */ AddressCorrectionStep(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
