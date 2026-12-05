package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AggregatedBLResponse;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;", "skeleton_response", "preferred_tab_response", "", "selected_tab", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;", "getSkeleton_response", "()Lcom/swiggy/gandalf/widgets/v2/BaseResponseWrapper;", "getPreferred_tab_response", "Ljava/lang/String;", "getSelected_tab", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AggregatedBLResponse extends Message {

    @NotNull
    public static final ProtoAdapter<AggregatedBLResponse> ADAPTER = new n(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AggregatedBLResponse.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AggregatedBLResponse", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BaseResponseWrapper#ADAPTER", jsonName = "preferredTabResponse", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final BaseResponseWrapper preferred_tab_response;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTab", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String selected_tab;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BaseResponseWrapper#ADAPTER", jsonName = "skeletonResponse", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final BaseResponseWrapper skeleton_response;

    public /* synthetic */ AggregatedBLResponse(BaseResponseWrapper baseResponseWrapper, BaseResponseWrapper baseResponseWrapper2, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : baseResponseWrapper, (i2 & 2) != 0 ? null : baseResponseWrapper2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static AggregatedBLResponse a(AggregatedBLResponse aggregatedBLResponse, BaseResponseWrapper baseResponseWrapper, BaseResponseWrapper baseResponseWrapper2, ByteString byteString) {
        String str = aggregatedBLResponse.selected_tab;
        aggregatedBLResponse.getClass();
        return new AggregatedBLResponse(baseResponseWrapper, baseResponseWrapper2, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AggregatedBLResponse)) {
            return false;
        }
        AggregatedBLResponse aggregatedBLResponse = (AggregatedBLResponse) obj;
        return Intrinsics.e(unknownFields(), aggregatedBLResponse.unknownFields()) && Intrinsics.e(this.skeleton_response, aggregatedBLResponse.skeleton_response) && Intrinsics.e(this.preferred_tab_response, aggregatedBLResponse.preferred_tab_response) && Intrinsics.e(this.selected_tab, aggregatedBLResponse.selected_tab);
    }

    public final BaseResponseWrapper getPreferred_tab_response() {
        return this.preferred_tab_response;
    }

    @NotNull
    public final String getSelected_tab() {
        return this.selected_tab;
    }

    public final BaseResponseWrapper getSkeleton_response() {
        return this.skeleton_response;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        BaseResponseWrapper baseResponseWrapper = this.skeleton_response;
        int iHashCode2 = (iHashCode + (baseResponseWrapper != null ? baseResponseWrapper.hashCode() : 0)) * 37;
        BaseResponseWrapper baseResponseWrapper2 = this.preferred_tab_response;
        int iHashCode3 = this.selected_tab.hashCode() + ((iHashCode2 + (baseResponseWrapper2 != null ? baseResponseWrapper2.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        BaseResponseWrapper baseResponseWrapper = this.skeleton_response;
        if (baseResponseWrapper != null) {
            arrayList.add("skeleton_response=" + baseResponseWrapper);
        }
        BaseResponseWrapper baseResponseWrapper2 = this.preferred_tab_response;
        if (baseResponseWrapper2 != null) {
            arrayList.add("preferred_tab_response=" + baseResponseWrapper2);
        }
        com.google.android.gms.internal.ads.a.v("selected_tab=", Internal.sanitize(this.selected_tab), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AggregatedBLResponse{", "}", null, 56);
    }

    public AggregatedBLResponse() {
        this(null, null, null, null, 15, null);
    }

    public AggregatedBLResponse(BaseResponseWrapper baseResponseWrapper, BaseResponseWrapper baseResponseWrapper2, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.skeleton_response = baseResponseWrapper;
        this.preferred_tab_response = baseResponseWrapper2;
        this.selected_tab = str;
    }
}
