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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "Lcom/squareup/wire/Message;", "", "", "start_color_hexcode", "end_color_hexcode", "mid_color_hexcode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getStart_color_hexcode", "()Ljava/lang/String;", "getEnd_color_hexcode", "getMid_color_hexcode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LeftToRightLinearGradient extends Message {

    @NotNull
    public static final ProtoAdapter<LeftToRightLinearGradient> ADAPTER = new ed(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LeftToRightLinearGradient.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LeftToRightLinearGradient", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gradient.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endColorHexcode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String end_color_hexcode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "midColorHexcode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String mid_color_hexcode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startColorHexcode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String start_color_hexcode;

    public /* synthetic */ LeftToRightLinearGradient(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static LeftToRightLinearGradient a(LeftToRightLinearGradient leftToRightLinearGradient, ByteString byteString) {
        String str = leftToRightLinearGradient.start_color_hexcode;
        String str2 = leftToRightLinearGradient.end_color_hexcode;
        String str3 = leftToRightLinearGradient.mid_color_hexcode;
        leftToRightLinearGradient.getClass();
        return new LeftToRightLinearGradient(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LeftToRightLinearGradient)) {
            return false;
        }
        LeftToRightLinearGradient leftToRightLinearGradient = (LeftToRightLinearGradient) obj;
        return Intrinsics.e(unknownFields(), leftToRightLinearGradient.unknownFields()) && Intrinsics.e(this.start_color_hexcode, leftToRightLinearGradient.start_color_hexcode) && Intrinsics.e(this.end_color_hexcode, leftToRightLinearGradient.end_color_hexcode) && Intrinsics.e(this.mid_color_hexcode, leftToRightLinearGradient.mid_color_hexcode);
    }

    @NotNull
    public final String getEnd_color_hexcode() {
        return this.end_color_hexcode;
    }

    @NotNull
    public final String getMid_color_hexcode() {
        return this.mid_color_hexcode;
    }

    @NotNull
    public final String getStart_color_hexcode() {
        return this.start_color_hexcode;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.mid_color_hexcode.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.start_color_hexcode), 37, this.end_color_hexcode);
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
        com.google.android.gms.internal.ads.a.v("start_color_hexcode=", Internal.sanitize(this.start_color_hexcode), arrayList);
        com.google.android.gms.internal.ads.a.v("end_color_hexcode=", Internal.sanitize(this.end_color_hexcode), arrayList);
        com.google.android.gms.internal.ads.a.v("mid_color_hexcode=", Internal.sanitize(this.mid_color_hexcode), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LeftToRightLinearGradient{", "}", null, 56);
    }

    public LeftToRightLinearGradient() {
        this(null, null, null, null, 15, null);
    }

    public LeftToRightLinearGradient(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_color_hexcode = str;
        this.end_color_hexcode = str2;
        this.mid_color_hexcode = str3;
    }
}
