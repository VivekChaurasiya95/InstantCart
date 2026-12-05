package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollBar;", "Lcom/squareup/wire/Message;", "", "", "scroll_thumb_color", "scroll_track_color", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "", "indicator_animation", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "scroll_styling", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZLcom/swiggy/gandalf/widgets/v2/ScrollStyling;Lokio/ByteString;)V", "Ljava/lang/String;", "getScroll_thumb_color", "()Ljava/lang/String;", "getScroll_track_color", "I", "getWidth", "()I", "getHeight", "Z", "getIndicator_animation", "()Z", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "getScroll_styling", "()Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScrollBar extends Message {

    @NotNull
    public static final ProtoAdapter<ScrollBar> ADAPTER = new al(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScrollBar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ScrollBar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "indicatorAnimation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean indicator_animation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollStyling#ADAPTER", jsonName = "scrollStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ScrollStyling scroll_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollThumbColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String scroll_thumb_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollTrackColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String scroll_track_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int width;

    public /* synthetic */ ScrollBar(String str, String str2, int i2, int i3, boolean z, ScrollStyling scrollStyling, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? null : scrollStyling, (i4 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ScrollBar a(ScrollBar scrollBar, ScrollStyling scrollStyling, ByteString byteString) {
        String str = scrollBar.scroll_thumb_color;
        String str2 = scrollBar.scroll_track_color;
        int i2 = scrollBar.width;
        int i3 = scrollBar.height;
        boolean z = scrollBar.indicator_animation;
        scrollBar.getClass();
        return new ScrollBar(str, str2, i2, i3, z, scrollStyling, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScrollBar)) {
            return false;
        }
        ScrollBar scrollBar = (ScrollBar) obj;
        return Intrinsics.e(unknownFields(), scrollBar.unknownFields()) && Intrinsics.e(this.scroll_thumb_color, scrollBar.scroll_thumb_color) && Intrinsics.e(this.scroll_track_color, scrollBar.scroll_track_color) && this.width == scrollBar.width && this.height == scrollBar.height && this.indicator_animation == scrollBar.indicator_animation && Intrinsics.e(this.scroll_styling, scrollBar.scroll_styling);
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getIndicator_animation() {
        return this.indicator_animation;
    }

    public final ScrollStyling getScroll_styling() {
        return this.scroll_styling;
    }

    @NotNull
    public final String getScroll_thumb_color() {
        return this.scroll_thumb_color;
    }

    @NotNull
    public final String getScroll_track_color() {
        return this.scroll_track_color;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.width, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.scroll_thumb_color), 37, this.scroll_track_color), 37), 37), 37, this.indicator_animation);
        ScrollStyling scrollStyling = this.scroll_styling;
        int iHashCode = iC + (scrollStyling != null ? scrollStyling.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("scroll_thumb_color=", Internal.sanitize(this.scroll_thumb_color), arrayList);
        com.google.android.gms.internal.ads.a.v("scroll_track_color=", Internal.sanitize(this.scroll_track_color), arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        com.appsflyer.internal.k.y("indicator_animation=", arrayList, this.indicator_animation);
        ScrollStyling scrollStyling = this.scroll_styling;
        if (scrollStyling != null) {
            arrayList.add("scroll_styling=" + scrollStyling);
        }
        return CollectionsKt.b0(arrayList, ", ", "ScrollBar{", "}", null, 56);
    }

    public ScrollBar() {
        this(null, null, 0, 0, false, null, null, 127, null);
    }

    public ScrollBar(@NotNull String str, @NotNull String str2, int i2, int i3, boolean z, ScrollStyling scrollStyling, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.scroll_thumb_color = str;
        this.scroll_track_color = str2;
        this.width = i2;
        this.height = i3;
        this.indicator_animation = z;
        this.scroll_styling = scrollStyling;
    }
}
