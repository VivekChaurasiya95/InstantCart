package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u000267B\u0095\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b'\u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b+\u0010\u001dR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0016\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010(\u001a\u0004\b5\u0010*¨\u00068"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "Lcom/squareup/wire/Message;", "", "", "active_color", "inactive_color", "", "active_size", "inactive_medium_size", "inactive_small_size", "", "dot_spacing", "window_size", "", "show_count", "text_color", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "scroll_styling", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "dot_type", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "type", "use_color_alpha", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIFIZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;ZLokio/ByteString;)V", "Ljava/lang/String;", "getActive_color", "()Ljava/lang/String;", "getInactive_color", "I", "getActive_size", "()I", "getInactive_medium_size", "getInactive_small_size", "F", "getDot_spacing", "()F", "getWindow_size", "Z", "getShow_count", "()Z", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "getScroll_styling", "()Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "getDot_type", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "getUse_color_alpha", "DotType", "DotScrollBarType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DotScrollBar extends Message {

    @NotNull
    public static final ProtoAdapter<DotScrollBar> ADAPTER = new v5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DotScrollBar.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DotScrollBar", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "activeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String active_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "activeSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int active_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "dotSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float dot_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar$DotType#ADAPTER", jsonName = "dotType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final DotType dot_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inactiveColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String inactive_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inactiveMediumSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int inactive_medium_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inactiveSmallSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int inactive_small_size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollStyling#ADAPTER", jsonName = "scrollStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final ScrollStyling scroll_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean show_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar$DotScrollBarType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final DotScrollBarType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "useColorAlpha", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean use_color_alpha;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "windowSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int window_size;

    public /* synthetic */ DotScrollBar(String str, String str2, int i2, int i3, int i4, float f2, int i5, boolean z, String str3, ScrollStyling scrollStyling, DotType dotType, DotScrollBarType dotScrollBarType, boolean z2, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? 0 : i3, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? false : z, (i6 & 256) == 0 ? str3 : "", (i6 & 512) != 0 ? null : scrollStyling, (i6 & 1024) != 0 ? DotType.DOT_TYPE_INVALID.INSTANCE : dotType, (i6 & Barcode.FORMAT_PDF417) != 0 ? DotScrollBarType.DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE : dotScrollBarType, (i6 & 4096) == 0 ? z2 : false, (i6 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static DotScrollBar a(DotScrollBar dotScrollBar, ScrollStyling scrollStyling, ByteString byteString) {
        String str = dotScrollBar.active_color;
        String str2 = dotScrollBar.inactive_color;
        int i2 = dotScrollBar.active_size;
        int i3 = dotScrollBar.inactive_medium_size;
        int i4 = dotScrollBar.inactive_small_size;
        float f2 = dotScrollBar.dot_spacing;
        int i5 = dotScrollBar.window_size;
        boolean z = dotScrollBar.show_count;
        String str3 = dotScrollBar.text_color;
        DotType dotType = dotScrollBar.dot_type;
        DotScrollBarType dotScrollBarType = dotScrollBar.type;
        boolean z2 = dotScrollBar.use_color_alpha;
        dotScrollBar.getClass();
        return new DotScrollBar(str, str2, i2, i3, i4, f2, i5, z, str3, scrollStyling, dotType, dotScrollBarType, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DotScrollBar)) {
            return false;
        }
        DotScrollBar dotScrollBar = (DotScrollBar) obj;
        return Intrinsics.e(unknownFields(), dotScrollBar.unknownFields()) && Intrinsics.e(this.active_color, dotScrollBar.active_color) && Intrinsics.e(this.inactive_color, dotScrollBar.inactive_color) && this.active_size == dotScrollBar.active_size && this.inactive_medium_size == dotScrollBar.inactive_medium_size && this.inactive_small_size == dotScrollBar.inactive_small_size && this.dot_spacing == dotScrollBar.dot_spacing && this.window_size == dotScrollBar.window_size && this.show_count == dotScrollBar.show_count && Intrinsics.e(this.text_color, dotScrollBar.text_color) && Intrinsics.e(this.scroll_styling, dotScrollBar.scroll_styling) && Intrinsics.e(this.dot_type, dotScrollBar.dot_type) && Intrinsics.e(this.type, dotScrollBar.type) && this.use_color_alpha == dotScrollBar.use_color_alpha;
    }

    @NotNull
    public final String getActive_color() {
        return this.active_color;
    }

    public final int getActive_size() {
        return this.active_size;
    }

    public final float getDot_spacing() {
        return this.dot_spacing;
    }

    @NotNull
    public final DotType getDot_type() {
        return this.dot_type;
    }

    @NotNull
    public final String getInactive_color() {
        return this.inactive_color;
    }

    public final int getInactive_medium_size() {
        return this.inactive_medium_size;
    }

    public final int getInactive_small_size() {
        return this.inactive_small_size;
    }

    public final ScrollStyling getScroll_styling() {
        return this.scroll_styling;
    }

    public final boolean getShow_count() {
        return this.show_count;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final DotScrollBarType getType() {
        return this.type;
    }

    public final boolean getUse_color_alpha() {
        return this.use_color_alpha;
    }

    public final int getWindow_size() {
        return this.window_size;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.window_size, androidx.appcompat.widget.a1.c(this.dot_spacing, androidx.camera.camera2.internal.l.b(this.inactive_small_size, androidx.camera.camera2.internal.l.b(this.inactive_medium_size, androidx.camera.camera2.internal.l.b(this.active_size, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.active_color), 37, this.inactive_color), 37), 37), 37), 37), 37), 37, this.show_count), 37, this.text_color);
        ScrollStyling scrollStyling = this.scroll_styling;
        int iHashCode = Boolean.hashCode(this.use_color_alpha) + ((this.type.hashCode() + ((this.dot_type.hashCode() + ((iB + (scrollStyling != null ? scrollStyling.hashCode() : 0)) * 37)) * 37)) * 37);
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
        com.google.android.gms.internal.ads.a.v("active_color=", Internal.sanitize(this.active_color), arrayList);
        com.google.android.gms.internal.ads.a.v("inactive_color=", Internal.sanitize(this.inactive_color), arrayList);
        com.appsflyer.internal.k.q(this.active_size, "active_size=", arrayList);
        com.appsflyer.internal.k.q(this.inactive_medium_size, "inactive_medium_size=", arrayList);
        com.appsflyer.internal.k.q(this.inactive_small_size, "inactive_small_size=", arrayList);
        com.google.android.gms.internal.ads.a.p("dot_spacing=", this.dot_spacing, arrayList);
        com.appsflyer.internal.k.q(this.window_size, "window_size=", arrayList);
        com.appsflyer.internal.k.y("show_count=", arrayList, this.show_count);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        ScrollStyling scrollStyling = this.scroll_styling;
        if (scrollStyling != null) {
            arrayList.add("scroll_styling=" + scrollStyling);
        }
        arrayList.add("dot_type=" + this.dot_type);
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.y("use_color_alpha=", arrayList, this.use_color_alpha);
        return CollectionsKt.b0(arrayList, ", ", "DotScrollBar{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DOT_SCROLL_BAR_TYPE_INVALID", "DOT_SCROLL_BAR_TYPE_WORM", "DOT_SCROLL_BAR_TYPE_EXPANDING", "DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE", "DOT_SCROLL_BAR_TYPE_VERTICAL", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_EXPANDING;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_WORM;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DotScrollBarType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DotScrollBarType> ADAPTER = new w5(kotlin.jvm.internal.q.a(DotScrollBarType.class), Syntax.PROTO_3, DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26714a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static DotScrollBarType a(int i2) {
                if (i2 == 0) {
                    return DOT_SCROLL_BAR_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return DOT_SCROLL_BAR_TYPE_WORM.INSTANCE;
                }
                if (i2 == 2) {
                    return DOT_SCROLL_BAR_TYPE_EXPANDING.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : DOT_SCROLL_BAR_TYPE_VERTICAL.INSTANCE;
                }
                return DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_EXPANDING;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_SCROLL_BAR_TYPE_EXPANDING extends DotScrollBarType {

            @NotNull
            public static final DOT_SCROLL_BAR_TYPE_EXPANDING INSTANCE = new DOT_SCROLL_BAR_TYPE_EXPANDING();

            private DOT_SCROLL_BAR_TYPE_EXPANDING() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_SCROLL_BAR_TYPE_EXPANDING);
            }

            public final int hashCode() {
                return -220687294;
            }

            public final String toString() {
                return "DOT_SCROLL_BAR_TYPE_EXPANDING";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE extends DotScrollBarType {

            @NotNull
            public static final DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE INSTANCE = new DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE();

            private DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE);
            }

            public final int hashCode() {
                return 1688342168;
            }

            public final String toString() {
                return "DOT_SCROLL_BAR_TYPE_EXPANDING_WITH_FADE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_SCROLL_BAR_TYPE_INVALID extends DotScrollBarType {

            @NotNull
            public static final DOT_SCROLL_BAR_TYPE_INVALID INSTANCE = new DOT_SCROLL_BAR_TYPE_INVALID();

            private DOT_SCROLL_BAR_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_SCROLL_BAR_TYPE_INVALID);
            }

            public final int hashCode() {
                return 507024817;
            }

            public final String toString() {
                return "DOT_SCROLL_BAR_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_SCROLL_BAR_TYPE_VERTICAL extends DotScrollBarType {

            @NotNull
            public static final DOT_SCROLL_BAR_TYPE_VERTICAL INSTANCE = new DOT_SCROLL_BAR_TYPE_VERTICAL();

            private DOT_SCROLL_BAR_TYPE_VERTICAL() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_SCROLL_BAR_TYPE_VERTICAL);
            }

            public final int hashCode() {
                return 224934620;
            }

            public final String toString() {
                return "DOT_SCROLL_BAR_TYPE_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$DOT_SCROLL_BAR_TYPE_WORM;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_SCROLL_BAR_TYPE_WORM extends DotScrollBarType {

            @NotNull
            public static final DOT_SCROLL_BAR_TYPE_WORM INSTANCE = new DOT_SCROLL_BAR_TYPE_WORM();

            private DOT_SCROLL_BAR_TYPE_WORM() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_SCROLL_BAR_TYPE_WORM);
            }

            public final int hashCode() {
                return -1262205575;
            }

            public final String toString() {
                return "DOT_SCROLL_BAR_TYPE_WORM";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotScrollBarType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DotScrollBarType {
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

            @Override // com.swiggy.gandalf.widgets.v2.DotScrollBar.DotScrollBarType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26648a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DotScrollBarType(int i2) {
            this.f26714a = i2;
        }

        @NotNull
        public static final DotScrollBarType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26648a() {
            return this.f26714a;
        }

        public /* synthetic */ DotScrollBarType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DOT_TYPE_INVALID", "DOT_TYPE_DEFAULT", "DOT_TYPE_SEEK_BAR", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_SEEK_BAR;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DotType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DotType> ADAPTER = new x5(kotlin.jvm.internal.q.a(DotType.class), Syntax.PROTO_3, DOT_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26715a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_TYPE_DEFAULT extends DotType {

            @NotNull
            public static final DOT_TYPE_DEFAULT INSTANCE = new DOT_TYPE_DEFAULT();

            private DOT_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return -469181013;
            }

            public final String toString() {
                return "DOT_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_TYPE_INVALID extends DotType {

            @NotNull
            public static final DOT_TYPE_INVALID INSTANCE = new DOT_TYPE_INVALID();

            private DOT_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_TYPE_INVALID);
            }

            public final int hashCode() {
                return -54199967;
            }

            public final String toString() {
                return "DOT_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$DOT_TYPE_SEEK_BAR;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DOT_TYPE_SEEK_BAR extends DotType {

            @NotNull
            public static final DOT_TYPE_SEEK_BAR INSTANCE = new DOT_TYPE_SEEK_BAR();

            private DOT_TYPE_SEEK_BAR() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DOT_TYPE_SEEK_BAR);
            }

            public final int hashCode() {
                return -1306464414;
            }

            public final String toString() {
                return "DOT_TYPE_SEEK_BAR";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar$DotType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DotType {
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

            @Override // com.swiggy.gandalf.widgets.v2.DotScrollBar.DotType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26648a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DotType(int i2) {
            this.f26715a = i2;
        }

        @NotNull
        public static final DotType fromValue(int i2) {
            if (i2 == 0) {
                return DOT_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : DOT_TYPE_SEEK_BAR.INSTANCE;
            }
            return DOT_TYPE_DEFAULT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26648a() {
            return this.f26715a;
        }

        public /* synthetic */ DotType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DotScrollBar() {
        this(null, null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, false, null, null, null, null, false, null, 16383, null);
    }

    public DotScrollBar(@NotNull String str, @NotNull String str2, int i2, int i3, int i4, float f2, int i5, boolean z, @NotNull String str3, ScrollStyling scrollStyling, @NotNull DotType dotType, @NotNull DotScrollBarType dotScrollBarType, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.active_color = str;
        this.inactive_color = str2;
        this.active_size = i2;
        this.inactive_medium_size = i3;
        this.inactive_small_size = i4;
        this.dot_spacing = f2;
        this.window_size = i5;
        this.show_count = z;
        this.text_color = str3;
        this.scroll_styling = scrollStyling;
        this.dot_type = dotType;
        this.type = dotScrollBarType;
        this.use_color_alpha = z2;
    }
}
