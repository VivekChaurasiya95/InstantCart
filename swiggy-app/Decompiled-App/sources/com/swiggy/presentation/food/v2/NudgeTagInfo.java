package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/NudgeTagInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "text_color", "background_color", "separator_color", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label$FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getText_color", "getBackground_color", "getSeparator_color", "Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/Label$FontName;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NudgeTagInfo extends Message {

    @NotNull
    public static final ProtoAdapter<NudgeTagInfo> ADAPTER = new s7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeTagInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.NudgeTagInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final Label.FontName font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "separatorColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String separator_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ NudgeTagInfo(String str, String str2, String str3, String str4, Label.FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? Label.FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static NudgeTagInfo a(NudgeTagInfo nudgeTagInfo, ByteString byteString) {
        String str = nudgeTagInfo.title;
        String str2 = nudgeTagInfo.text_color;
        String str3 = nudgeTagInfo.background_color;
        String str4 = nudgeTagInfo.separator_color;
        Label.FontName fontName = nudgeTagInfo.font_name;
        nudgeTagInfo.getClass();
        return new NudgeTagInfo(str, str2, str3, str4, fontName, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NudgeTagInfo)) {
            return false;
        }
        NudgeTagInfo nudgeTagInfo = (NudgeTagInfo) obj;
        return Intrinsics.e(unknownFields(), nudgeTagInfo.unknownFields()) && Intrinsics.e(this.title, nudgeTagInfo.title) && Intrinsics.e(this.text_color, nudgeTagInfo.text_color) && Intrinsics.e(this.background_color, nudgeTagInfo.background_color) && Intrinsics.e(this.separator_color, nudgeTagInfo.separator_color) && Intrinsics.e(this.font_name, nudgeTagInfo.font_name);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final Label.FontName getFont_name() {
        return this.font_name;
    }

    @NotNull
    public final String getSeparator_color() {
        return this.separator_color;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.font_name.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.text_color), 37, this.background_color), 37, this.separator_color);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("separator_color=", Internal.sanitize(this.separator_color), arrayList);
        arrayList.add("font_name=" + this.font_name);
        return CollectionsKt.b0(arrayList, ", ", "NudgeTagInfo{", "}", null, 56);
    }

    public NudgeTagInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public NudgeTagInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Label.FontName fontName, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.text_color = str2;
        this.background_color = str3;
        this.separator_color = str4;
        this.font_name = fontName;
    }
}
