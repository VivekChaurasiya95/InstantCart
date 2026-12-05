package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/MastheadPresentation;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "thumbnail", "duration", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", CollectionLinkProcessor.THEME, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getThumbnail", "getDuration", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MastheadPresentation extends Message {

    @NotNull
    public static final ProtoAdapter<MastheadPresentation> ADAPTER = new r6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MastheadPresentation.class), "type.googleapis.com/swiggy.presentation.food.v2.MastheadPresentation", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String duration;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final com.swiggy.gandalf.widgets.v2.ThemeType theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String thumbnail;

    public /* synthetic */ MastheadPresentation(String str, CreativeType creativeType, String str2, String str3, com.swiggy.gandalf.widgets.v2.ThemeType themeType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static MastheadPresentation a(MastheadPresentation mastheadPresentation, ByteString byteString) {
        String str = mastheadPresentation.creative_id;
        CreativeType creativeType = mastheadPresentation.creative_type;
        String str2 = mastheadPresentation.thumbnail;
        String str3 = mastheadPresentation.duration;
        com.swiggy.gandalf.widgets.v2.ThemeType themeType = mastheadPresentation.theme;
        mastheadPresentation.getClass();
        return new MastheadPresentation(str, creativeType, str2, str3, themeType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MastheadPresentation)) {
            return false;
        }
        MastheadPresentation mastheadPresentation = (MastheadPresentation) obj;
        return Intrinsics.e(unknownFields(), mastheadPresentation.unknownFields()) && Intrinsics.e(this.creative_id, mastheadPresentation.creative_id) && Intrinsics.e(this.creative_type, mastheadPresentation.creative_type) && Intrinsics.e(this.thumbnail, mastheadPresentation.thumbnail) && Intrinsics.e(this.duration, mastheadPresentation.duration) && Intrinsics.e(this.theme, mastheadPresentation.theme);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    @NotNull
    public final com.swiggy.gandalf.widgets.v2.ThemeType getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.theme.hashCode() + defpackage.w.b(defpackage.w.b((this.creative_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id)) * 37, 37, this.thumbnail), 37, this.duration);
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
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
        com.google.android.gms.internal.ads.a.v("duration=", Internal.sanitize(this.duration), arrayList);
        arrayList.add("theme=" + this.theme);
        return CollectionsKt.b0(arrayList, ", ", "MastheadPresentation{", "}", null, 56);
    }

    public MastheadPresentation() {
        this(null, null, null, null, null, null, 63, null);
    }

    public MastheadPresentation(@NotNull String str, @NotNull CreativeType creativeType, @NotNull String str2, @NotNull String str3, @NotNull com.swiggy.gandalf.widgets.v2.ThemeType themeType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative_id = str;
        this.creative_type = creativeType;
        this.thumbnail = str2;
        this.duration = str3;
        this.theme = themeType;
    }
}
