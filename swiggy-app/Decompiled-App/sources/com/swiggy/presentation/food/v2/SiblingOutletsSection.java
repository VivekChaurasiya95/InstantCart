package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/presentation/food/v2/SiblingOutletsSection;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/SiblingOutletInfo;", "sibling_outlets", "", EntityTileTextContainer.TITLE, "see_more_title", "", "see_more_threshold", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSee_more_title", "I", "getSee_more_threshold", "()I", "Ljava/util/List;", "getSibling_outlets", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SiblingOutletsSection extends Message {

    @NotNull
    public static final ProtoAdapter<SiblingOutletsSection> ADAPTER = new eb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SiblingOutletsSection.class), "type.googleapis.com/swiggy.presentation.food.v2.SiblingOutletsSection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "seeMoreThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int see_more_threshold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "seeMoreTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String see_more_title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SiblingOutletInfo#ADAPTER", jsonName = "siblingOutlets", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<SiblingOutletInfo> sibling_outlets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public SiblingOutletsSection(List list, String str, String str2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? EmptyList.f87280a : list, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static SiblingOutletsSection a(SiblingOutletsSection siblingOutletsSection, List list, ByteString byteString) {
        String str = siblingOutletsSection.title;
        String str2 = siblingOutletsSection.see_more_title;
        int i2 = siblingOutletsSection.see_more_threshold;
        siblingOutletsSection.getClass();
        return new SiblingOutletsSection(list, str, str2, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SiblingOutletsSection)) {
            return false;
        }
        SiblingOutletsSection siblingOutletsSection = (SiblingOutletsSection) obj;
        return Intrinsics.e(unknownFields(), siblingOutletsSection.unknownFields()) && Intrinsics.e(this.sibling_outlets, siblingOutletsSection.sibling_outlets) && Intrinsics.e(this.title, siblingOutletsSection.title) && Intrinsics.e(this.see_more_title, siblingOutletsSection.see_more_title) && this.see_more_threshold == siblingOutletsSection.see_more_threshold;
    }

    public final int getSee_more_threshold() {
        return this.see_more_threshold;
    }

    @NotNull
    public final String getSee_more_title() {
        return this.see_more_title;
    }

    @NotNull
    public final List<SiblingOutletInfo> getSibling_outlets() {
        return this.sibling_outlets;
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
        int iHashCode = Integer.hashCode(this.see_more_threshold) + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.sibling_outlets), 37, this.title), 37, this.see_more_title);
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
        if (!this.sibling_outlets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("sibling_outlets=", arrayList, this.sibling_outlets);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("see_more_title=", Internal.sanitize(this.see_more_title), arrayList);
        com.appsflyer.internal.k.q(this.see_more_threshold, "see_more_threshold=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SiblingOutletsSection{", "}", null, 56);
    }

    public SiblingOutletsSection(@NotNull List<SiblingOutletInfo> list, @NotNull String str, @NotNull String str2, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.see_more_title = str2;
        this.see_more_threshold = i2;
        this.sibling_outlets = Internal.immutableCopyOf("sibling_outlets", list);
    }

    public SiblingOutletsSection() {
        this(null, null, null, 0, null, 31, null);
    }
}
