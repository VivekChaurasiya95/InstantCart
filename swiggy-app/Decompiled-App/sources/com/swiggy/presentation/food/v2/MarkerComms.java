package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/MarkerComms;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/TextMessage;", "message", "Lcom/swiggy/presentation/food/v2/Icon;", "icon", "Lcom/swiggy/presentation/food/v2/CustomBackground;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/presentation/food/v2/Icon;Lcom/swiggy/presentation/food/v2/CustomBackground;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/TextMessage;", "getMessage", "()Lcom/swiggy/presentation/food/v2/TextMessage;", "Lcom/swiggy/presentation/food/v2/Icon;", "getIcon", "()Lcom/swiggy/presentation/food/v2/Icon;", "Lcom/swiggy/presentation/food/v2/CustomBackground;", "getBackground", "()Lcom/swiggy/presentation/food/v2/CustomBackground;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MarkerComms extends Message {

    @NotNull
    public static final ProtoAdapter<MarkerComms> ADAPTER = new m6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MarkerComms.class), "type.googleapis.com/swiggy.presentation.food.v2.MarkerComms", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/communications.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CustomBackground#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final CustomBackground background;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Icon icon;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextMessage message;

    public /* synthetic */ MarkerComms(TextMessage textMessage, Icon icon, CustomBackground customBackground, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textMessage, (i2 & 2) != 0 ? null : icon, (i2 & 4) != 0 ? null : customBackground, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkerComms)) {
            return false;
        }
        MarkerComms markerComms = (MarkerComms) obj;
        return Intrinsics.e(unknownFields(), markerComms.unknownFields()) && Intrinsics.e(this.message, markerComms.message) && Intrinsics.e(this.icon, markerComms.icon) && Intrinsics.e(this.background, markerComms.background);
    }

    public final CustomBackground getBackground() {
        return this.background;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final TextMessage getMessage() {
        return this.message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextMessage textMessage = this.message;
        int iHashCode2 = (iHashCode + (textMessage != null ? textMessage.hashCode() : 0)) * 37;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 37;
        CustomBackground customBackground = this.background;
        int iHashCode4 = iHashCode3 + (customBackground != null ? customBackground.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextMessage textMessage = this.message;
        if (textMessage != null) {
            arrayList.add("message=" + textMessage);
        }
        Icon icon = this.icon;
        if (icon != null) {
            arrayList.add("icon=" + icon);
        }
        CustomBackground customBackground = this.background;
        if (customBackground != null) {
            arrayList.add("background=" + customBackground);
        }
        return CollectionsKt.b0(arrayList, ", ", "MarkerComms{", "}", null, 56);
    }

    public MarkerComms() {
        this(null, null, null, null, 15, null);
    }

    public MarkerComms(TextMessage textMessage, Icon icon, CustomBackground customBackground, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message = textMessage;
        this.icon = icon;
        this.background = customBackground;
    }
}
