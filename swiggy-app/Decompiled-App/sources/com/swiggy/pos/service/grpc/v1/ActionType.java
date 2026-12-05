package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0011\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0010\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ACTION_TYPE_INVALID", "ACTION_TYPE_CANCEL_ORDER", "ACTION_TYPE_CANCEL_POPUP", "ACTION_TYPE_SIMILAR_OPTIONS", "ACTION_TYPE_GO_TO_HOME", "ACTION_TYPE_CALL_RESTAURANT", "ACTION_TYPE_EDIT_ORDER", "ACTION_TYPE_DISMISS_CANCEL_ORDER", "ACTION_TYPE_HELP_CONTACT_US", "ACTION_TYPE_DOMINOS_RECIEVED", "ACTION_TYPE_DOMINOS_NOT_RECIEVED", "ACTION_TYPE_PAY_ON_DELIVERY", "ACTION_TYPE_MAP_VIEW", "ACTION_TYPE_IMAGE_VIEW", "ACTION_TYPE_DISMISS", "Unrecognized", "Companion", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CALL_RESTAURANT;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CANCEL_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CANCEL_POPUP;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DISMISS;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DISMISS_CANCEL_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DOMINOS_NOT_RECIEVED;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DOMINOS_RECIEVED;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_EDIT_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_GO_TO_HOME;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_HELP_CONTACT_US;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_IMAGE_VIEW;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_MAP_VIEW;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_PAY_ON_DELIVERY;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_SIMILAR_OPTIONS;", "Lcom/swiggy/pos/service/grpc/v1/ActionType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ActionType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ActionType> ADAPTER = new b(kotlin.jvm.internal.q.a(ActionType.class), Syntax.PROTO_3, ACTION_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27028a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CALL_RESTAURANT;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_CALL_RESTAURANT extends ActionType {

        @NotNull
        public static final ACTION_TYPE_CALL_RESTAURANT INSTANCE = new ACTION_TYPE_CALL_RESTAURANT();

        private ACTION_TYPE_CALL_RESTAURANT() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_CALL_RESTAURANT);
        }

        public final int hashCode() {
            return 1324022055;
        }

        public final String toString() {
            return "ACTION_TYPE_CALL_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CANCEL_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_CANCEL_ORDER extends ActionType {

        @NotNull
        public static final ACTION_TYPE_CANCEL_ORDER INSTANCE = new ACTION_TYPE_CANCEL_ORDER();

        private ACTION_TYPE_CANCEL_ORDER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_CANCEL_ORDER);
        }

        public final int hashCode() {
            return -353203104;
        }

        public final String toString() {
            return "ACTION_TYPE_CANCEL_ORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_CANCEL_POPUP;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_CANCEL_POPUP extends ActionType {

        @NotNull
        public static final ACTION_TYPE_CANCEL_POPUP INSTANCE = new ACTION_TYPE_CANCEL_POPUP();

        private ACTION_TYPE_CANCEL_POPUP() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_CANCEL_POPUP);
        }

        public final int hashCode() {
            return -352356930;
        }

        public final String toString() {
            return "ACTION_TYPE_CANCEL_POPUP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DISMISS;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_DISMISS extends ActionType {

        @NotNull
        public static final ACTION_TYPE_DISMISS INSTANCE = new ACTION_TYPE_DISMISS();

        private ACTION_TYPE_DISMISS() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_DISMISS);
        }

        public final int hashCode() {
            return 528751827;
        }

        public final String toString() {
            return "ACTION_TYPE_DISMISS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DISMISS_CANCEL_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_DISMISS_CANCEL_ORDER extends ActionType {

        @NotNull
        public static final ACTION_TYPE_DISMISS_CANCEL_ORDER INSTANCE = new ACTION_TYPE_DISMISS_CANCEL_ORDER();

        private ACTION_TYPE_DISMISS_CANCEL_ORDER() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_DISMISS_CANCEL_ORDER);
        }

        public final int hashCode() {
            return -1913271019;
        }

        public final String toString() {
            return "ACTION_TYPE_DISMISS_CANCEL_ORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DOMINOS_NOT_RECIEVED;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_DOMINOS_NOT_RECIEVED extends ActionType {

        @NotNull
        public static final ACTION_TYPE_DOMINOS_NOT_RECIEVED INSTANCE = new ACTION_TYPE_DOMINOS_NOT_RECIEVED();

        private ACTION_TYPE_DOMINOS_NOT_RECIEVED() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_DOMINOS_NOT_RECIEVED);
        }

        public final int hashCode() {
            return -1868074880;
        }

        public final String toString() {
            return "ACTION_TYPE_DOMINOS_NOT_RECIEVED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_DOMINOS_RECIEVED;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_DOMINOS_RECIEVED extends ActionType {

        @NotNull
        public static final ACTION_TYPE_DOMINOS_RECIEVED INSTANCE = new ACTION_TYPE_DOMINOS_RECIEVED();

        private ACTION_TYPE_DOMINOS_RECIEVED() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_DOMINOS_RECIEVED);
        }

        public final int hashCode() {
            return 1656508916;
        }

        public final String toString() {
            return "ACTION_TYPE_DOMINOS_RECIEVED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_EDIT_ORDER;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_EDIT_ORDER extends ActionType {

        @NotNull
        public static final ACTION_TYPE_EDIT_ORDER INSTANCE = new ACTION_TYPE_EDIT_ORDER();

        private ACTION_TYPE_EDIT_ORDER() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_EDIT_ORDER);
        }

        public final int hashCode() {
            return 651969968;
        }

        public final String toString() {
            return "ACTION_TYPE_EDIT_ORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_GO_TO_HOME;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_GO_TO_HOME extends ActionType {

        @NotNull
        public static final ACTION_TYPE_GO_TO_HOME INSTANCE = new ACTION_TYPE_GO_TO_HOME();

        private ACTION_TYPE_GO_TO_HOME() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_GO_TO_HOME);
        }

        public final int hashCode() {
            return 1095324867;
        }

        public final String toString() {
            return "ACTION_TYPE_GO_TO_HOME";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_HELP_CONTACT_US;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_HELP_CONTACT_US extends ActionType {

        @NotNull
        public static final ACTION_TYPE_HELP_CONTACT_US INSTANCE = new ACTION_TYPE_HELP_CONTACT_US();

        private ACTION_TYPE_HELP_CONTACT_US() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_HELP_CONTACT_US);
        }

        public final int hashCode() {
            return 678318180;
        }

        public final String toString() {
            return "ACTION_TYPE_HELP_CONTACT_US";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_IMAGE_VIEW;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_IMAGE_VIEW extends ActionType {

        @NotNull
        public static final ACTION_TYPE_IMAGE_VIEW INSTANCE = new ACTION_TYPE_IMAGE_VIEW();

        private ACTION_TYPE_IMAGE_VIEW() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_IMAGE_VIEW);
        }

        public final int hashCode() {
            return 339010592;
        }

        public final String toString() {
            return "ACTION_TYPE_IMAGE_VIEW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_INVALID extends ActionType {

        @NotNull
        public static final ACTION_TYPE_INVALID INSTANCE = new ACTION_TYPE_INVALID();

        private ACTION_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_INVALID);
        }

        public final int hashCode() {
            return 816864320;
        }

        public final String toString() {
            return "ACTION_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_MAP_VIEW;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_MAP_VIEW extends ActionType {

        @NotNull
        public static final ACTION_TYPE_MAP_VIEW INSTANCE = new ACTION_TYPE_MAP_VIEW();

        private ACTION_TYPE_MAP_VIEW() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_MAP_VIEW);
        }

        public final int hashCode() {
            return -862120321;
        }

        public final String toString() {
            return "ACTION_TYPE_MAP_VIEW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_PAY_ON_DELIVERY;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_PAY_ON_DELIVERY extends ActionType {

        @NotNull
        public static final ACTION_TYPE_PAY_ON_DELIVERY INSTANCE = new ACTION_TYPE_PAY_ON_DELIVERY();

        private ACTION_TYPE_PAY_ON_DELIVERY() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_PAY_ON_DELIVERY);
        }

        public final int hashCode() {
            return 1607944838;
        }

        public final String toString() {
            return "ACTION_TYPE_PAY_ON_DELIVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$ACTION_TYPE_SIMILAR_OPTIONS;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ACTION_TYPE_SIMILAR_OPTIONS extends ActionType {

        @NotNull
        public static final ACTION_TYPE_SIMILAR_OPTIONS INSTANCE = new ACTION_TYPE_SIMILAR_OPTIONS();

        private ACTION_TYPE_SIMILAR_OPTIONS() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ACTION_TYPE_SIMILAR_OPTIONS);
        }

        public final int hashCode() {
            return 70485363;
        }

        public final String toString() {
            return "ACTION_TYPE_SIMILAR_OPTIONS";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ActionType a(int i2) {
            switch (i2) {
                case 0:
                    return ACTION_TYPE_INVALID.INSTANCE;
                case 1:
                    return ACTION_TYPE_CANCEL_ORDER.INSTANCE;
                case 2:
                    return ACTION_TYPE_CANCEL_POPUP.INSTANCE;
                case 3:
                    return ACTION_TYPE_SIMILAR_OPTIONS.INSTANCE;
                case 4:
                    return ACTION_TYPE_GO_TO_HOME.INSTANCE;
                case 5:
                    return ACTION_TYPE_CALL_RESTAURANT.INSTANCE;
                case 6:
                    return ACTION_TYPE_EDIT_ORDER.INSTANCE;
                case 7:
                    return ACTION_TYPE_DISMISS_CANCEL_ORDER.INSTANCE;
                case 8:
                    return ACTION_TYPE_HELP_CONTACT_US.INSTANCE;
                case 9:
                    return ACTION_TYPE_DOMINOS_RECIEVED.INSTANCE;
                case 10:
                    return ACTION_TYPE_DOMINOS_NOT_RECIEVED.INSTANCE;
                case 11:
                    return ACTION_TYPE_PAY_ON_DELIVERY.INSTANCE;
                case 12:
                    return ACTION_TYPE_MAP_VIEW.INSTANCE;
                case 13:
                    return ACTION_TYPE_IMAGE_VIEW.INSTANCE;
                case 14:
                    return ACTION_TYPE_DISMISS.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ActionType {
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

        @Override // com.swiggy.pos.service.grpc.v1.ActionType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27028a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ActionType(int i2) {
        this.f27028a = i2;
    }

    @NotNull
    public static final ActionType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27028a() {
        return this.f27028a;
    }

    public /* synthetic */ ActionType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
