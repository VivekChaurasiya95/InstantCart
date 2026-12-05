package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Card;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageOverlay;", "page_overlays", "", "error", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "Ljava/util/List;", "getPage_overlays", "()Ljava/util/List;", "Overlay", "OverlayName", "PageOverlay", "PageName", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverlayResponse extends Message {

    @NotNull
    public static final ProtoAdapter<OverlayResponse> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OverlayResponse.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OverlayResponse", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/overlays.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String error;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OverlayResponse$PageOverlay#ADAPTER", jsonName = "pageOverlays", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<PageOverlay> page_overlays;

    public OverlayResponse(List list, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static OverlayResponse a(OverlayResponse overlayResponse, List list, ByteString byteString) {
        String str = overlayResponse.error;
        overlayResponse.getClass();
        return new OverlayResponse(list, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OverlayResponse)) {
            return false;
        }
        OverlayResponse overlayResponse = (OverlayResponse) obj;
        return Intrinsics.e(unknownFields(), overlayResponse.unknownFields()) && Intrinsics.e(this.page_overlays, overlayResponse.page_overlays) && Intrinsics.e(this.error, overlayResponse.error);
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final List<PageOverlay> getPage_overlays() {
        return this.page_overlays;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.error.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.page_overlays);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.page_overlays.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("page_overlays=", arrayList, this.page_overlays);
        }
        com.google.android.gms.internal.ads.a.v("error=", Internal.sanitize(this.error), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OverlayResponse{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OVERLAY_NAME_INVALID", "OVERLAY_NAME_TRACK", "OVERLAY_NAME_GROUP_CART", "OVERLAY_NAME_PRE_SEARCH_OVERLAY", "OVERLAY_NAME_FEEDBACK", "Unrecognized", "Companion", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_FEEDBACK;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_GROUP_CART;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_PRE_SEARCH_OVERLAY;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_TRACK;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$Unrecognized;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class OverlayName implements WireEnum {

        @NotNull
        public static final ProtoAdapter<OverlayName> ADAPTER = new f0(kotlin.jvm.internal.q.a(OverlayName.class), Syntax.PROTO_3, OVERLAY_NAME_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27157a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static OverlayName a(int i2) {
                if (i2 == 0) {
                    return OVERLAY_NAME_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return OVERLAY_NAME_TRACK.INSTANCE;
                }
                if (i2 == 2) {
                    return OVERLAY_NAME_GROUP_CART.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : OVERLAY_NAME_FEEDBACK.INSTANCE;
                }
                return OVERLAY_NAME_PRE_SEARCH_OVERLAY.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_FEEDBACK;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OVERLAY_NAME_FEEDBACK extends OverlayName {

            @NotNull
            public static final OVERLAY_NAME_FEEDBACK INSTANCE = new OVERLAY_NAME_FEEDBACK();

            private OVERLAY_NAME_FEEDBACK() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OVERLAY_NAME_FEEDBACK);
            }

            public final int hashCode() {
                return 1412588414;
            }

            public final String toString() {
                return "OVERLAY_NAME_FEEDBACK";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_GROUP_CART;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OVERLAY_NAME_GROUP_CART extends OverlayName {

            @NotNull
            public static final OVERLAY_NAME_GROUP_CART INSTANCE = new OVERLAY_NAME_GROUP_CART();

            private OVERLAY_NAME_GROUP_CART() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OVERLAY_NAME_GROUP_CART);
            }

            public final int hashCode() {
                return 948616889;
            }

            public final String toString() {
                return "OVERLAY_NAME_GROUP_CART";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OVERLAY_NAME_INVALID extends OverlayName {

            @NotNull
            public static final OVERLAY_NAME_INVALID INSTANCE = new OVERLAY_NAME_INVALID();

            private OVERLAY_NAME_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OVERLAY_NAME_INVALID);
            }

            public final int hashCode() {
                return -2144890178;
            }

            public final String toString() {
                return "OVERLAY_NAME_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_PRE_SEARCH_OVERLAY;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OVERLAY_NAME_PRE_SEARCH_OVERLAY extends OverlayName {

            @NotNull
            public static final OVERLAY_NAME_PRE_SEARCH_OVERLAY INSTANCE = new OVERLAY_NAME_PRE_SEARCH_OVERLAY();

            private OVERLAY_NAME_PRE_SEARCH_OVERLAY() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OVERLAY_NAME_PRE_SEARCH_OVERLAY);
            }

            public final int hashCode() {
                return 222645902;
            }

            public final String toString() {
                return "OVERLAY_NAME_PRE_SEARCH_OVERLAY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$OVERLAY_NAME_TRACK;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class OVERLAY_NAME_TRACK extends OverlayName {

            @NotNull
            public static final OVERLAY_NAME_TRACK INSTANCE = new OVERLAY_NAME_TRACK();

            private OVERLAY_NAME_TRACK() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof OVERLAY_NAME_TRACK);
            }

            public final int hashCode() {
                return 1599085522;
            }

            public final String toString() {
                return "OVERLAY_NAME_TRACK";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName$Unrecognized;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "", "value", "<init>", "(I)V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends OverlayName {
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

            @Override // com.swiggy.sf.foundation.gateway.v1.OverlayResponse.OverlayName, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27111a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private OverlayName(int i2) {
            this.f27157a = i2;
        }

        @NotNull
        public static final OverlayName fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27111a() {
            return this.f27157a;
        }

        public /* synthetic */ OverlayName(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PAGE_NAME_INVALID", "PAGE_NAME_HOME", "Unrecognized", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$PAGE_NAME_HOME;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$PAGE_NAME_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$Unrecognized;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class PageName implements WireEnum {

        @NotNull
        public static final ProtoAdapter<PageName> ADAPTER = new g0(kotlin.jvm.internal.q.a(PageName.class), Syntax.PROTO_3, PAGE_NAME_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27158a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$PAGE_NAME_HOME;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PAGE_NAME_HOME extends PageName {

            @NotNull
            public static final PAGE_NAME_HOME INSTANCE = new PAGE_NAME_HOME();

            private PAGE_NAME_HOME() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PAGE_NAME_HOME);
            }

            public final int hashCode() {
                return -1161965282;
            }

            public final String toString() {
                return "PAGE_NAME_HOME";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$PAGE_NAME_INVALID;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "<init>", "()V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class PAGE_NAME_INVALID extends PageName {

            @NotNull
            public static final PAGE_NAME_INVALID INSTANCE = new PAGE_NAME_INVALID();

            private PAGE_NAME_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PAGE_NAME_INVALID);
            }

            public final int hashCode() {
                return -2099135176;
            }

            public final String toString() {
                return "PAGE_NAME_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName$Unrecognized;", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "", "value", "<init>", "(I)V", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends PageName {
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

            @Override // com.swiggy.sf.foundation.gateway.v1.OverlayResponse.PageName, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27111a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private PageName(int i2) {
            this.f27158a = i2;
        }

        @NotNull
        public static final PageName fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : PAGE_NAME_HOME.INSTANCE;
            }
            return PAGE_NAME_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27111a() {
            return this.f27158a;
        }

        public /* synthetic */ PageName(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageOverlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "page", "", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$Overlay;", "overlays", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "getPage", "()Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$PageName;", "Ljava/util/List;", "getOverlays", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PageOverlay extends Message {

        @NotNull
        public static final ProtoAdapter<PageOverlay> ADAPTER = new h0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageOverlay.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OverlayResponse.PageOverlay", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/overlays.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OverlayResponse$Overlay#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<Overlay> overlays;

        @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OverlayResponse$PageName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final PageName page;

        public PageOverlay(PageName pageName, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? PageName.PAGE_NAME_INVALID.INSTANCE : pageName, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static PageOverlay a(PageOverlay pageOverlay, List list, ByteString byteString) {
            PageName pageName = pageOverlay.page;
            pageOverlay.getClass();
            return new PageOverlay(pageName, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PageOverlay)) {
                return false;
            }
            PageOverlay pageOverlay = (PageOverlay) obj;
            return Intrinsics.e(unknownFields(), pageOverlay.unknownFields()) && Intrinsics.e(this.page, pageOverlay.page) && Intrinsics.e(this.overlays, pageOverlay.overlays);
        }

        @NotNull
        public final List<Overlay> getOverlays() {
            return this.overlays;
        }

        @NotNull
        public final PageName getPage() {
            return this.page;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.overlays.hashCode() + ((this.page.hashCode() + (unknownFields().hashCode() * 37)) * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("page=" + this.page);
            if (!this.overlays.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("overlays=", arrayList, this.overlays);
            }
            return CollectionsKt.b0(arrayList, ", ", "PageOverlay{", "}", null, 56);
        }

        public PageOverlay() {
            this(null, null, null, 7, null);
        }

        public PageOverlay(@NotNull PageName pageName, @NotNull List<Overlay> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.page = pageName;
            this.overlays = Internal.immutableCopyOf("overlays", list);
        }
    }

    public OverlayResponse(@NotNull List<PageOverlay> list, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.error = str;
        this.page_overlays = Internal.immutableCopyOf("page_overlays", list);
    }

    public OverlayResponse() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$Overlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "name", "", HexAttribute.HEX_ATTR_THREAD_PRI, "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "cards", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;ILjava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "getName", "()Lcom/swiggy/sf/foundation/gateway/v1/OverlayResponse$OverlayName;", "I", "getPriority", "()I", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Overlay extends Message {

        @NotNull
        public static final ProtoAdapter<Overlay> ADAPTER = new e0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Overlay.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OverlayResponse.Overlay", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/overlays.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<Card> cards;

        @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.OverlayResponse$OverlayName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final OverlayName name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int priority;

        public Overlay(OverlayName overlayName, int i2, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? OverlayName.OVERLAY_NAME_INVALID.INSTANCE : overlayName, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Overlay a(Overlay overlay, List list, ByteString byteString) {
            OverlayName overlayName = overlay.name;
            int i2 = overlay.priority;
            overlay.getClass();
            return new Overlay(overlayName, i2, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Overlay)) {
                return false;
            }
            Overlay overlay = (Overlay) obj;
            return Intrinsics.e(unknownFields(), overlay.unknownFields()) && Intrinsics.e(this.name, overlay.name) && this.priority == overlay.priority && Intrinsics.e(this.cards, overlay.cards);
        }

        @NotNull
        public final List<Card> getCards() {
            return this.cards;
        }

        @NotNull
        public final OverlayName getName() {
            return this.name;
        }

        public final int getPriority() {
            return this.priority;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.cards.hashCode() + androidx.camera.camera2.internal.l.b(this.priority, (this.name.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("name=" + this.name);
            com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
            if (!this.cards.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
            }
            return CollectionsKt.b0(arrayList, ", ", "Overlay{", "}", null, 56);
        }

        public Overlay() {
            this(null, 0, null, null, 15, null);
        }

        public Overlay(@NotNull OverlayName overlayName, int i2, @NotNull List<Card> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.name = overlayName;
            this.priority = i2;
            this.cards = Internal.immutableCopyOf("cards", list);
        }
    }
}
