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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PageScrollBar;", "Lcom/squareup/wire/Message;", "", "", "page_count", "", "text_color", "indicator_width", "indicator_height", "", "indicator_animation_enabled", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "scroll_styling", "has_scroll_styling", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;IIZLcom/swiggy/gandalf/widgets/v2/ScrollStyling;ZLokio/ByteString;)V", "I", "getPage_count", "()I", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "getIndicator_width", "getIndicator_height", "Z", "getIndicator_animation_enabled", "()Z", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "getScroll_styling", "()Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "getHas_scroll_styling", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageScrollBar extends Message {

    @NotNull
    public static final ProtoAdapter<PageScrollBar> ADAPTER = new gh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageScrollBar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PageScrollBar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasScrollStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean has_scroll_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "indicatorAnimationEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean indicator_animation_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "indicatorHeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int indicator_height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "indicatorWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int indicator_width;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "pageCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int page_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollStyling#ADAPTER", jsonName = "scrollStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ScrollStyling scroll_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    public /* synthetic */ PageScrollBar(int i2, String str, int i3, int i4, boolean z, ScrollStyling scrollStyling, boolean z2, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? null : scrollStyling, (i5 & 64) != 0 ? false : z2, (i5 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static PageScrollBar a(PageScrollBar pageScrollBar, ScrollStyling scrollStyling, ByteString byteString) {
        int i2 = pageScrollBar.page_count;
        String str = pageScrollBar.text_color;
        int i3 = pageScrollBar.indicator_width;
        int i4 = pageScrollBar.indicator_height;
        boolean z = pageScrollBar.indicator_animation_enabled;
        boolean z2 = pageScrollBar.has_scroll_styling;
        pageScrollBar.getClass();
        return new PageScrollBar(i2, str, i3, i4, z, scrollStyling, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageScrollBar)) {
            return false;
        }
        PageScrollBar pageScrollBar = (PageScrollBar) obj;
        return Intrinsics.e(unknownFields(), pageScrollBar.unknownFields()) && this.page_count == pageScrollBar.page_count && Intrinsics.e(this.text_color, pageScrollBar.text_color) && this.indicator_width == pageScrollBar.indicator_width && this.indicator_height == pageScrollBar.indicator_height && this.indicator_animation_enabled == pageScrollBar.indicator_animation_enabled && Intrinsics.e(this.scroll_styling, pageScrollBar.scroll_styling) && this.has_scroll_styling == pageScrollBar.has_scroll_styling;
    }

    public final boolean getHas_scroll_styling() {
        return this.has_scroll_styling;
    }

    public final boolean getIndicator_animation_enabled() {
        return this.indicator_animation_enabled;
    }

    public final int getIndicator_height() {
        return this.indicator_height;
    }

    public final int getIndicator_width() {
        return this.indicator_width;
    }

    public final int getPage_count() {
        return this.page_count;
    }

    public final ScrollStyling getScroll_styling() {
        return this.scroll_styling;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.indicator_height, androidx.camera.camera2.internal.l.b(this.indicator_width, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.page_count, unknownFields().hashCode() * 37, 37), 37, this.text_color), 37), 37), 37, this.indicator_animation_enabled);
        ScrollStyling scrollStyling = this.scroll_styling;
        int iHashCode = Boolean.hashCode(this.has_scroll_styling) + ((iC + (scrollStyling != null ? scrollStyling.hashCode() : 0)) * 37);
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
        com.appsflyer.internal.k.q(this.page_count, "page_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.appsflyer.internal.k.q(this.indicator_width, "indicator_width=", arrayList);
        com.appsflyer.internal.k.q(this.indicator_height, "indicator_height=", arrayList);
        com.appsflyer.internal.k.y("indicator_animation_enabled=", arrayList, this.indicator_animation_enabled);
        ScrollStyling scrollStyling = this.scroll_styling;
        if (scrollStyling != null) {
            arrayList.add("scroll_styling=" + scrollStyling);
        }
        com.appsflyer.internal.k.y("has_scroll_styling=", arrayList, this.has_scroll_styling);
        return CollectionsKt.b0(arrayList, ", ", "PageScrollBar{", "}", null, 56);
    }

    public PageScrollBar() {
        this(0, null, 0, 0, false, null, false, null, 255, null);
    }

    public PageScrollBar(int i2, @NotNull String str, int i3, int i4, boolean z, ScrollStyling scrollStyling, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.page_count = i2;
        this.text_color = str;
        this.indicator_width = i3;
        this.indicator_height = i4;
        this.indicator_animation_enabled = z;
        this.scroll_styling = scrollStyling;
        this.has_scroll_styling = z2;
    }
}
